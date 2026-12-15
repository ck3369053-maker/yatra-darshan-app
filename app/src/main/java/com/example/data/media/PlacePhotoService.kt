package com.example.data.media

import com.example.data.local.PlacePhotoCacheDao
import com.example.data.local.PlacePhotoCacheEntity
import com.example.data.model.ResolvedPhoto
import com.example.data.model.TouristPlace
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit

class PlacePhotoService(
    private val cacheDao: PlacePhotoCacheDao
) {
    companion object {
        const val USER_AGENT =
            "YatraDarshanAndroid/2.1 (https://github.com/yatradarshan; support@yatradarshan.app) OkHttp/4.12"
        private const val DELIMITER = "\n|||\n"
        private const val MIN_DESIRED_GALLERY = 6
        private const val MAX_GALLERY = 10

        // Match only non-photographic / graphic filename tokens (checked on filename ONLY, never URL path)
        private val EXCLUDED_FILENAME_REGEX = Regex(
            pattern = "(^|[\\s_\\-.])(map|locator|location_map|relief_map|flag|logo|emblem|coat_of_arms|" +
                "seal|diagram|floorplan|floor_plan|chart|stub|signature|stamp|blank|outline|symbol|" +
                "wikidata|wikimedia|commons-logo|ambox|question_book|edit-clear|disambig|nuvola|" +
                "crystal_clear|arrow|compass|topo|elevation|poster|brochure|book_cover|newspaper|" +
                "plaque|signboard|ticket|coin|currency|portrait|headshot|icon)([\\s_\\-.]|$)",
            option = RegexOption.IGNORE_CASE
        )

        private val EXCLUDED_EXTENSIONS = listOf(
            ".svg", ".tif", ".tiff", ".ogv", ".webm", ".pdf", ".gif", ".djvu", ".ogg", ".mp3", ".wav"
        )

        @Volatile
        private var sharedClient: OkHttpClient? = null

        fun createSharedOkHttpClient(): OkHttpClient {
            return sharedClient ?: synchronized(this) {
                sharedClient ?: OkHttpClient.Builder()
                    .connectTimeout(15, TimeUnit.SECONDS)
                    .readTimeout(20, TimeUnit.SECONDS)
                    .followRedirects(true)
                    .followSslRedirects(true)
                    .addInterceptor { chain ->
                        val request = chain.request().newBuilder()
                            .header("User-Agent", USER_AGENT)
                            .header("Accept", "application/json, image/jpeg, image/png, image/webp, */*")
                            .build()
                        chain.proceed(request)
                    }
                    .build()
                    .also { sharedClient = it }
            }
        }

        internal fun isRelevantFilename(rawTitleOrName: String): Boolean {
            val fileName = rawTitleOrName
                .substringAfterLast("/")
                .removePrefix("File:")
                .removePrefix("file:")
                .substringAfter("px-")
                .trim()
            if (fileName.isBlank()) return false
            val lower = fileName.lowercase()
            if (EXCLUDED_EXTENSIONS.any { lower.endsWith(it) || lower.contains("$it.") }) {
                return false
            }
            return !EXCLUDED_FILENAME_REGEX.containsMatchIn(lower)
        }

        internal fun isValidPhotoUrl(url: String): Boolean {
            val trimmed = url.trim()
            if (!trimmed.startsWith("https://")) return false
            val pathWithoutQuery = trimmed.substringBefore("?").lowercase()
            if (EXCLUDED_EXTENSIONS.any { pathWithoutQuery.endsWith(it) }) {
                return false
            }
            // Extract just the image filename segment so "upload.wikimedia.org/wikipedia/commons/..." is never rejected
            val fileSegment = pathWithoutQuery.substringAfterLast("/")
            return isRelevantFilename(fileSegment)
        }
    }

    private val client: OkHttpClient = createSharedOkHttpClient()
    private val memoryCache = ConcurrentHashMap<String, List<ResolvedPhoto>>()
    private val inFlightLocks = ConcurrentHashMap<String, Mutex>()

    suspend fun preloadCachedIntoMemory(): Map<String, List<ResolvedPhoto>> =
        withContext(Dispatchers.IO) {
            val rows = runCatching { cacheDao.getAllCachedPhotos() }.getOrDefault(emptyList())
            rows.forEach { row ->
                val photos = deserialize(row.urlsSerialized).filter { isValidPhotoUrl(it.url) }
                if (photos.isNotEmpty()) {
                    memoryCache[row.placeId] = photos
                }
            }
            memoryCache.toMap()
        }

    fun getCachedImmediately(placeId: String): List<ResolvedPhoto> =
        memoryCache[placeId].orEmpty()

    /**
     * Quickly resolves the primary hero photo for cards via Wikipedia Action API pageimages
     * (handles redirects and guarantees a valid thumbnail URL), falling back to Wikipedia REST
     * summary and Wikimedia Commons search.
     */
    suspend fun fetchHeroPhoto(place: TouristPlace): List<ResolvedPhoto> =
        withContext(Dispatchers.IO) {
            val cached = memoryCache[place.id]
            if (!cached.isNullOrEmpty()) return@withContext cached

            val lock = inFlightLocks.computeIfAbsent(place.id) { Mutex() }
            lock.withLock {
                memoryCache[place.id]?.takeIf { it.isNotEmpty() }?.let { return@withContext it }

                val dbRow = runCatching { cacheDao.getCachedPhotos(place.id) }.getOrNull()
                if (dbRow != null) {
                    val decoded = deserialize(dbRow.urlsSerialized).filter { isValidPhotoUrl(it.url) }
                    if (decoded.isNotEmpty()) {
                        memoryCache[place.id] = decoded
                        return@withContext decoded
                    }
                }

                // 1. Wikipedia Action API pageimages (most reliable, follows redirects, exact valid thumb)
                val leadPhoto = fetchWikipediaPageImage(place.wikiTitle, thumbSize = 800)
                    ?: fetchWikipediaSummaryThumbnail(place.wikiTitle)

                if (leadPhoto != null) {
                    val list = listOf(leadPhoto)
                    memoryCache[place.id] = list
                    saveToCache(place.id, list)
                    return@withContext list
                }

                // 2. Fallback to Wikimedia Commons search
                val commons = fetchWikimediaCommonsPhotos(place.commonsQuery, limit = 6, thumbWidth = 800)
                if (commons.isNotEmpty()) {
                    memoryCache[place.id] = commons
                    saveToCache(place.id, commons)
                    return@withContext commons
                }

                // 3. Broad query fallback
                val broad = fetchWikimediaCommonsPhotos(
                    "${place.name.en} ${place.country.label.en}",
                    limit = 6,
                    thumbWidth = 800
                )
                if (broad.isNotEmpty()) {
                    memoryCache[place.id] = broad
                    saveToCache(place.id, broad)
                }
                broad
            }
        }

    /**
     * Resolves 6 to 10 verified, relevant high-resolution images for the Place Detail gallery
     * from Wikipedia pageimages + REST media-list + Wikimedia Commons search API.
     */
    suspend fun fetchFullGallery(place: TouristPlace): List<ResolvedPhoto> =
        withContext(Dispatchers.IO) {
            val existing = memoryCache[place.id]
            if (existing != null && existing.size >= MIN_DESIRED_GALLERY) {
                return@withContext existing
            }

            val lock = inFlightLocks.computeIfAbsent("${place.id}_full") { Mutex() }
            lock.withLock {
                val rechecked = memoryCache[place.id]
                if (rechecked != null && rechecked.size >= MIN_DESIRED_GALLERY) {
                    return@withContext rechecked
                }

                val collected = LinkedHashMap<String, ResolvedPhoto>()

                // 1. Primary lead photo from Wikipedia pageimages (exact valid Wikimedia thumb)
                (fetchWikipediaPageImage(place.wikiTitle, thumbSize = 960)
                    ?: fetchWikipediaSummaryThumbnail(place.wikiTitle))?.let { photo ->
                    collected.putIfAbsent(normalizeKey(photo.url), photo)
                }

                // 2. Wikipedia REST page media-list (curated article images)
                fetchWikipediaMediaList(place.wikiTitle).forEach { photo ->
                    if (collected.size < MAX_GALLERY) {
                        collected.putIfAbsent(normalizeKey(photo.url), photo)
                    }
                }

                // 3. Wikimedia Commons Search API to guarantee 6–10 verified photos
                if (collected.size < 8) {
                    fetchWikimediaCommonsPhotos(place.commonsQuery, limit = 18, thumbWidth = 960).forEach { photo ->
                        if (collected.size < MAX_GALLERY) {
                            collected.putIfAbsent(normalizeKey(photo.url), photo)
                        }
                    }
                }

                // 4. Secondary fallback with destination name + country
                if (collected.size < 6) {
                    fetchWikimediaCommonsPhotos(
                        "${place.name.en} ${place.country.label.en}",
                        limit = 16,
                        thumbWidth = 960
                    ).forEach { photo ->
                        if (collected.size < MAX_GALLERY) {
                            collected.putIfAbsent(normalizeKey(photo.url), photo)
                        }
                    }
                }

                // 5. Regional fallback if place name has very few Commons uploads
                if (collected.size < 5) {
                    fetchWikimediaCommonsPhotos(
                        "${place.region.en} ${place.country.label.en}",
                        limit = 12,
                        thumbWidth = 960
                    ).forEach { photo ->
                        if (collected.size < MAX_GALLERY) {
                            collected.putIfAbsent(normalizeKey(photo.url), photo)
                        }
                    }
                }

                val result = collected.values.toList()
                if (result.isNotEmpty()) {
                    memoryCache[place.id] = result
                    saveToCache(place.id, result)
                }
                result
            }
        }

    private fun fetchWikipediaPageImage(wikiTitle: String, thumbSize: Int): ResolvedPhoto? {
        val encoded = URLEncoder.encode(wikiTitle.replace(" ", "_"), "UTF-8")
        val url = "https://en.wikipedia.org/w/api.php" +
            "?action=query&titles=$encoded&redirects=1" +
            "&prop=pageimages&piprop=thumbnail|original&pithumbsize=$thumbSize&format=json"
        val body = executeGet(url) ?: return null
        return runCatching {
            val json = JSONObject(body)
            val pages = json.optJSONObject("query")?.optJSONObject("pages") ?: return@runCatching null
            val keys = pages.keys()
            while (keys.hasNext()) {
                val page = pages.optJSONObject(keys.next()) ?: continue
                val title = page.optString("title", wikiTitle.replace("_", " "))
                val thumbUrl = page.optJSONObject("thumbnail")?.optString("source").orEmpty()
                val originalObj = page.optJSONObject("original")
                val originalUrl = originalObj?.optString("source").orEmpty()
                val originalWidth = originalObj?.optInt("width", 0) ?: 0

                val chosen = when {
                    thumbUrl.isNotBlank() && isValidPhotoUrl(thumbUrl) -> thumbUrl
                    originalUrl.isNotBlank() && originalWidth in 300..2400 && isValidPhotoUrl(originalUrl) -> originalUrl
                    else -> ""
                }
                if (chosen.isNotBlank()) {
                    return@runCatching ResolvedPhoto(url = chosen, caption = title)
                }
            }
            null
        }.getOrNull()
    }

    private fun fetchWikipediaSummaryThumbnail(wikiTitle: String): ResolvedPhoto? {
        val encoded = URLEncoder.encode(wikiTitle.replace(" ", "_"), "UTF-8")
            .replace("+", "%20")
        val url = "https://en.wikipedia.org/api/rest_v1/page/summary/$encoded"
        val body = executeGet(url) ?: return null
        return runCatching {
            val json = JSONObject(body)
            val thumbUrl = json.optJSONObject("thumbnail")?.optString("source").orEmpty()
            val originalObj = json.optJSONObject("originalimage")
            val originalUrl = originalObj?.optString("source").orEmpty()
            val originalWidth = originalObj?.optInt("width", 0) ?: 0

            // Never mutate thumb px-width blindly; prefer exact Wikimedia-provided URL
            val chosen = when {
                originalUrl.isNotBlank() && originalWidth in 400..1800 && isValidPhotoUrl(originalUrl) -> originalUrl
                thumbUrl.isNotBlank() && isValidPhotoUrl(thumbUrl) -> thumbUrl
                originalUrl.isNotBlank() && isValidPhotoUrl(originalUrl) -> originalUrl
                else -> ""
            }
            if (chosen.isNotBlank()) {
                val title = json.optString("title", wikiTitle.replace("_", " "))
                ResolvedPhoto(url = chosen, caption = title)
            } else {
                null
            }
        }.getOrNull()
    }

    private fun fetchWikipediaMediaList(wikiTitle: String): List<ResolvedPhoto> {
        val encoded = URLEncoder.encode(wikiTitle.replace(" ", "_"), "UTF-8")
            .replace("+", "%20")
        val url = "https://en.wikipedia.org/api/rest_v1/page/media-list/$encoded"
        val body = executeGet(url) ?: return emptyList()
        val results = mutableListOf<ResolvedPhoto>()
        runCatching {
            val json = JSONObject(body)
            val items = json.optJSONArray("items") ?: return@runCatching
            for (i in 0 until items.length()) {
                val item = items.optJSONObject(i) ?: continue
                if (item.optString("type") != "image") continue
                val title = item.optString("title", "")
                if (!isRelevantFilename(title)) continue

                var chosenUrl = ""
                val srcset = item.optJSONArray("srcset")
                if (srcset != null && srcset.length() > 0) {
                    // Use exact highest-resolution srcset URL served by Wikimedia without mutating width
                    val best = srcset.optJSONObject(srcset.length() - 1)
                    val src = best?.optString("src").orEmpty()
                    if (src.isNotBlank()) {
                        chosenUrl = if (src.startsWith("//")) "https:$src" else src
                    }
                }
                if (chosenUrl.isBlank()) {
                    val original = item.optJSONObject("original")?.optString("source").orEmpty()
                    if (original.isNotBlank()) {
                        chosenUrl = if (original.startsWith("//")) "https:$original" else original
                    }
                }
                if (chosenUrl.isNotBlank() && isValidPhotoUrl(chosenUrl)) {
                    val rawCaption = item.optJSONObject("caption")?.optString("text").orEmpty()
                        .ifBlank { cleanFileCaption(title) }
                    results.add(ResolvedPhoto(url = chosenUrl, caption = rawCaption))
                }
            }
        }
        return results
    }

    private fun fetchWikimediaCommonsPhotos(
        query: String,
        limit: Int,
        thumbWidth: Int
    ): List<ResolvedPhoto> {
        val encoded = URLEncoder.encode(query, "UTF-8")
        val url = "https://commons.wikimedia.org/w/api.php" +
            "?action=query&generator=search&gsrnamespace=6" +
            "&gsrsearch=$encoded&gsrlimit=$limit" +
            "&prop=imageinfo&iiprop=url|mime|size&iiurlwidth=$thumbWidth&format=json"
        val body = executeGet(url) ?: return emptyList()
        val results = mutableListOf<ResolvedPhoto>()
        runCatching {
            val json = JSONObject(body)
            val pages = json.optJSONObject("query")?.optJSONObject("pages") ?: return@runCatching
            val keys = pages.keys()
            val ordered = mutableListOf<Pair<Int, ResolvedPhoto>>()
            while (keys.hasNext()) {
                val key = keys.next()
                val page = pages.optJSONObject(key) ?: continue
                val index = page.optInt("index", 999)
                val title = page.optString("title", "")
                if (!isRelevantFilename(title)) continue

                val imageInfoArr = page.optJSONArray("imageinfo") ?: continue
                val info = imageInfoArr.optJSONObject(0) ?: continue
                val mime = info.optString("mime", "").lowercase()
                val width = info.optInt("width", 0)
                val height = info.optInt("height", 0)
                if (mime != "image/jpeg" && mime != "image/png" && mime != "image/webp") continue
                if (width < 400 || height < 260) continue
                if (height > width * 2) continue

                val thumbUrl = info.optString("thumburl", "").ifBlank { info.optString("url", "") }
                if (thumbUrl.isNotBlank() && isValidPhotoUrl(thumbUrl)) {
                    ordered.add(index to ResolvedPhoto(url = thumbUrl, caption = cleanFileCaption(title)))
                }
            }
            ordered.sortedBy { it.first }.forEach { results.add(it.second) }
        }
        return results
    }

    private fun executeGet(url: String): String? {
        return runCatching {
            val req = Request.Builder().url(url).get().build()
            client.newCall(req).execute().use { resp ->
                if (resp.isSuccessful) resp.body?.string() else null
            }
        }.getOrNull()
    }

    private fun normalizeKey(url: String): String {
        val fileSegment = url.substringBefore("?")
            .substringAfterLast("/")
            .substringAfter("px-")
            .lowercase()
        return fileSegment.ifBlank { url.lowercase() }
    }

    private fun cleanFileCaption(title: String): String {
        return title
            .removePrefix("File:")
            .substringBeforeLast(".")
            .replace("_", " ")
            .replace(Regex("\\s+"), " ")
            .trim()
            .take(80)
    }

    private suspend fun saveToCache(placeId: String, photos: List<ResolvedPhoto>) {
        val serialized = photos.joinToString(DELIMITER) { "${it.url}:::${it.caption}" }
        runCatching {
            cacheDao.upsertCache(PlacePhotoCacheEntity(placeId = placeId, urlsSerialized = serialized))
        }
    }

    private fun deserialize(raw: String): List<ResolvedPhoto> {
        if (raw.isBlank()) return emptyList()
        return raw.split(DELIMITER).mapNotNull { entry ->
            val parts = entry.split(":::", limit = 2)
            val url = parts.getOrNull(0)?.trim().orEmpty()
            val caption = parts.getOrNull(1)?.trim().orEmpty()
            if (url.startsWith("https://")) ResolvedPhoto(url, caption) else null
        }
    }
}
