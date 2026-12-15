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
        const val USER_AGENT = "YatraDarshanAndroid/2.0 (https://yatradarshan.app; travel-guide-app)"
        private const val DELIMITER = "\n|||\n"
        private const val MIN_DESIRED_GALLERY = 6
        private const val MAX_GALLERY = 10

        private val EXCLUDED_TOKENS = listOf(
            "map", "locator", "location", "flag", "logo", "icon", "emblem", "coat_of_arms",
            "seal", "diagram", "plan", "chart", "commons", "stub", "signature", "stamp",
            "district", "relief", "blank", "outline", "symbol", "wikidata", "ambox",
            "question_book", "edit-clear", "disambig", "folder", "nuvola", "crystal",
            "arrow", "compass", "route", "topo", "elevation", "banner_text", "poster",
            "brochure", "book_cover", "manuscript", "newspaper", "plaque", "signboard",
            "ticket", "coin", "currency", "portrait_of", "statue_head"
        )

        fun createSharedOkHttpClient(): OkHttpClient {
            return OkHttpClient.Builder()
                .connectTimeout(12, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .addInterceptor { chain ->
                    val request = chain.request().newBuilder()
                        .header("User-Agent", USER_AGENT)
                        .header("Accept", "application/json, image/jpeg, image/png, image/webp, */*")
                        .build()
                    chain.proceed(request)
                }
                .build()
        }
    }

    private val client: OkHttpClient = createSharedOkHttpClient()
    private val memoryCache = ConcurrentHashMap<String, List<ResolvedPhoto>>()
    private val inFlightLocks = ConcurrentHashMap<String, Mutex>()

    suspend fun preloadCachedIntoMemory(): Map<String, List<ResolvedPhoto>> =
        withContext(Dispatchers.IO) {
            val rows = runCatching { cacheDao.getAllCachedPhotos() }.getOrDefault(emptyList())
            rows.forEach { row ->
                val photos = deserialize(row.urlsSerialized)
                if (photos.isNotEmpty()) {
                    memoryCache[row.placeId] = photos
                }
            }
            memoryCache.toMap()
        }

    fun getCachedImmediately(placeId: String): List<ResolvedPhoto> =
        memoryCache[placeId].orEmpty()

    /**
     * Fetches the primary hero thumbnail quickly via Wikipedia Page Summary API,
     * falling back to full gallery fetch if needed.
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
                    val decoded = deserialize(dbRow.urlsSerialized)
                    if (decoded.isNotEmpty()) {
                        memoryCache[place.id] = decoded
                        return@withContext decoded
                    }
                }

                val summaryPhoto = fetchWikipediaSummaryThumbnail(place.wikiTitle)
                if (summaryPhoto != null) {
                    val list = listOf(summaryPhoto)
                    memoryCache[place.id] = list
                    return@withContext list
                }

                val commons = fetchWikimediaCommonsPhotos(place.commonsQuery, limit = 6)
                if (commons.isNotEmpty()) {
                    memoryCache[place.id] = commons
                    saveToCache(place.id, commons)
                }
                commons
            }
        }

    /**
     * Fetches 6 to 10 verified, relevant high-resolution images for the Place Detail gallery
     * from Wikipedia REST media-list + Wikimedia Commons search API.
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

                // 1. Primary Wikipedia page summary lead photo (highest relevance)
                fetchWikipediaSummaryThumbnail(place.wikiTitle)?.let { photo ->
                    collected.putIfAbsent(normalizeKey(photo.url), photo)
                }

                // 2. Wikipedia REST page media-list (curated encyclopedia photos of this exact place)
                fetchWikipediaMediaList(place.wikiTitle).forEach { photo ->
                    if (collected.size < MAX_GALLERY) {
                        collected.putIfAbsent(normalizeKey(photo.url), photo)
                    }
                }

                // 3. Wikimedia Commons Search API to guarantee 6–10 rich verified photos
                if (collected.size < 8) {
                    fetchWikimediaCommonsPhotos(place.commonsQuery, limit = 18).forEach { photo ->
                        if (collected.size < MAX_GALLERY) {
                            collected.putIfAbsent(normalizeKey(photo.url), photo)
                        }
                    }
                }

                // 4. Broad fallback Commons query with country name if still < 5
                if (collected.size < 5) {
                    val broadQuery = "${place.name.en} ${place.country.label.en}"
                    fetchWikimediaCommonsPhotos(broadQuery, limit = 14).forEach { photo ->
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

    private fun fetchWikipediaSummaryThumbnail(wikiTitle: String): ResolvedPhoto? {
        val encoded = URLEncoder.encode(wikiTitle.replace(" ", "_"), "UTF-8")
            .replace("+", "%20")
        val url = "https://en.wikipedia.org/api/rest_v1/page/summary/$encoded"
        val body = executeGet(url) ?: return null
        return runCatching {
            val json = JSONObject(body)
            val thumbUrl = json.optJSONObject("thumbnail")?.optString("source").orEmpty()
            val originalUrl = json.optJSONObject("originalimage")?.optString("source").orEmpty()
            val chosen = when {
                thumbUrl.isNotBlank() && isValidPhotoUrl(thumbUrl) -> upscaleWikimediaThumb(thumbUrl, 960)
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

                val srcset = item.optJSONArray("srcset")
                var chosenUrl = ""
                if (srcset != null && srcset.length() > 0) {
                    // Prefer highest scale thumbnail in srcset (typically 2x ~640–960px)
                    val best = srcset.optJSONObject(srcset.length() - 1)
                    val src = best?.optString("src").orEmpty()
                    if (src.isNotBlank()) {
                        chosenUrl = if (src.startsWith("//")) "https:$src" else src
                        chosenUrl = upscaleWikimediaThumb(chosenUrl, 960)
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

    private fun fetchWikimediaCommonsPhotos(query: String, limit: Int): List<ResolvedPhoto> {
        val encoded = URLEncoder.encode(query, "UTF-8")
        val url = "https://commons.wikimedia.org/w/api.php" +
            "?action=query&generator=search&gsrnamespace=6" +
            "&gsrsearch=$encoded&gsrlimit=$limit" +
            "&prop=imageinfo&iiprop=url|mime|size&iiurlwidth=960&format=json"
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
                if (mime != "image/jpeg" && mime != "image/png") continue
                if (width < 450 || height < 300) continue
                // Skip overly vertical narrow strips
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

    private fun isRelevantFilename(raw: String): Boolean {
        val lower = raw.lowercase()
        if (lower.endsWith(".svg") || lower.endsWith(".tif") || lower.endsWith(".tiff") ||
            lower.endsWith(".ogv") || lower.endsWith(".webm") || lower.endsWith(".pdf") ||
            lower.endsWith(".gif")
        ) {
            return false
        }
        return EXCLUDED_TOKENS.none { lower.contains(it) }
    }

    private fun isValidPhotoUrl(url: String): Boolean {
        val lower = url.lowercase()
        if (!lower.startsWith("https://")) return false
        if (lower.contains(".svg") || lower.contains(".pdf") || lower.contains(".tif") ||
            lower.contains(".ogv") || lower.contains(".webm")
        ) {
            return false
        }
        return EXCLUDED_TOKENS.none { lower.contains(it) }
    }

    private fun upscaleWikimediaThumb(url: String, targetWidth: Int): String {
        val regex = Regex("/(\\d+)px-")
        return if (regex.containsMatchIn(url)) {
            regex.replace(url, "/${targetWidth}px-")
        } else {
            url
        }
    }

    private fun normalizeKey(url: String): String {
        // Deduplicate same Commons file even if thumb width differs
        val fileSegment = url.substringAfterLast("/").substringAfter("px-").lowercase()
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
