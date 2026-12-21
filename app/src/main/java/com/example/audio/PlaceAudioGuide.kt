package com.example.audio

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import com.example.data.model.AppLanguage
import com.example.data.model.BilingualUi
import com.example.data.model.TouristPlace
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.concurrent.atomic.AtomicInteger

enum class AudioGuideStatus {
    IDLE,
    INITIALIZING,
    SPEAKING,
    UNAVAILABLE
}

data class AudioGuideState(
    val status: AudioGuideStatus = AudioGuideStatus.IDLE,
    val language: AppLanguage = AppLanguage.ENGLISH
)

/**
 * Pure narration builder combining place name, location, long overview, and history
 * in the currently selected language (English or Hindi).
 */
fun buildPlaceNarrationText(place: TouristPlace, language: AppLanguage): String {
    val cleanOverview = place.overview.get(language).replace(Regex("\\s+"), " ").trim()
    val cleanHistory = place.historyAndOrigin.get(language).replace(Regex("\\s+"), " ").trim()
    val name = place.name.get(language).trim()
    val region = place.region.get(language).trim()
    val country = place.country.label.get(language).trim()

    return when (language) {
        AppLanguage.ENGLISH -> buildString {
            append("$name. $region, $country. ")
            append("${BilingualUi.overviewSection.en}. $cleanOverview ")
            append("${BilingualUi.historySection.en}. $cleanHistory")
        }.trim()

        AppLanguage.HINDI -> buildString {
            append("$name। $region, $country। ")
            append("${BilingualUi.overviewSection.hi}। $cleanOverview ")
            append("${BilingualUi.historySection.hi}। $cleanHistory")
        }.trim()
    }
}

/**
 * Splits long text into natural sentence-bounded chunks below [TextToSpeech.getMaxSpeechInputLength]
 * so long-form guides read smoothly from start to finish without truncation.
 */
fun chunkNarrationText(text: String, maxChunkLength: Int = 3500): List<String> {
    val normalized = text.replace(Regex("\\s+"), " ").trim()
    if (normalized.isEmpty()) return emptyList()
    if (normalized.length <= maxChunkLength) return listOf(normalized)

    val chunks = mutableListOf<String>()
    var start = 0
    while (start < normalized.length) {
        val tentativeEnd = (start + maxChunkLength).coerceAtMost(normalized.length)
        if (tentativeEnd == normalized.length) {
            val tail = normalized.substring(start).trim()
            if (tail.isNotEmpty()) chunks.add(tail)
            break
        }

        // Prefer natural sentence boundaries (Hindi danda, period, exclamation, question mark)
        val searchSlice = normalized.substring(start, tentativeEnd)
        val boundaryOffset = listOf(
            searchSlice.lastIndexOf("। "),
            searchSlice.lastIndexOf(". "),
            searchSlice.lastIndexOf("! "),
            searchSlice.lastIndexOf("? "),
            searchSlice.lastIndexOf(", ")
        ).maxOrNull() ?: -1

        val splitIndex = when {
            boundaryOffset > maxChunkLength / 3 -> start + boundaryOffset + 1
            else -> {
                val spaceOffset = searchSlice.lastIndexOf(' ')
                if (spaceOffset > 0) start + spaceOffset else tentativeEnd
            }
        }

        val piece = normalized.substring(start, splitIndex).trim()
        if (piece.isNotEmpty()) chunks.add(piece)
        start = splitIndex
        while (start < normalized.length && normalized[start].isWhitespace()) {
            start++
        }
    }
    return chunks
}

/**
 * Manages Android's built-in TextToSpeech engine lifecycle for PlaceDetailScreen.
 * Supports smooth toggling (Play -> Stop), instant language switching (en-IN/en-US <-> hi-IN),
 * chunked long-form playback, and safe teardown on screen exit.
 */
class PlaceAudioGuideController(
    context: Context,
    private val onFeedbackMessage: (String) -> Unit = {}
) {
    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val sessionCounter = AtomicInteger(0)

    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var isShutDown = false
    private var activeSessionId = -1
    private var lastUtteranceId: String? = null
    private var pendingPlayback: Pair<TouristPlace, AppLanguage>? = null
    private var desiredLanguage: AppLanguage = AppLanguage.ENGLISH
    private var hindiFallbackWarned = false

    private val _state = MutableStateFlow(AudioGuideState())
    val state: StateFlow<AudioGuideState> = _state.asStateFlow()

    init {
        initEngine()
    }

    private fun initEngine() {
        if (isShutDown) return
        _state.value = _state.value.copy(status = AudioGuideStatus.INITIALIZING)
        tts = TextToSpeech(appContext) { status ->
            mainHandler.post {
                if (isShutDown) {
                    tts?.shutdown()
                    tts = null
                    return@post
                }
                if (status == TextToSpeech.SUCCESS) {
                    isInitialized = true
                    tts?.setSpeechRate(0.95f)
                    tts?.setPitch(1.0f)
                    attachProgressListener()
                    applyLanguage(desiredLanguage, warnIfMissing = false)
                    _state.value = _state.value.copy(
                        status = AudioGuideStatus.IDLE,
                        language = desiredLanguage
                    )
                    val pending = pendingPlayback
                    pendingPlayback = null
                    if (pending != null) {
                        speakInternal(pending.first, pending.second)
                    }
                } else {
                    isInitialized = false
                    pendingPlayback = null
                    _state.value = _state.value.copy(status = AudioGuideStatus.UNAVAILABLE)
                    Log.w(TAG, "TextToSpeech init failed with status=$status")
                }
            }
        }
    }

    private fun attachProgressListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                if (!matchesActiveSession(utteranceId)) return
                mainHandler.post {
                    if (!isShutDown && matchesActiveSession(utteranceId)) {
                        _state.value = _state.value.copy(status = AudioGuideStatus.SPEAKING)
                    }
                }
            }

            override fun onDone(utteranceId: String?) {
                if (utteranceId == null || utteranceId != lastUtteranceId) return
                mainHandler.post {
                    if (!isShutDown && utteranceId == lastUtteranceId) {
                        _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
                    }
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                if (!matchesActiveSession(utteranceId)) return
                mainHandler.post {
                    if (!isShutDown && matchesActiveSession(utteranceId)) {
                        _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
                    }
                }
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                if (!matchesActiveSession(utteranceId)) return
                mainHandler.post {
                    if (!isShutDown && matchesActiveSession(utteranceId)) {
                        Log.w(TAG, "TTS utterance error code=$errorCode")
                        _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
                    }
                }
            }

            override fun onStop(utteranceId: String?, interrupted: Boolean) {
                if (!matchesActiveSession(utteranceId)) return
                mainHandler.post {
                    if (!isShutDown && matchesActiveSession(utteranceId)) {
                        _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
                    }
                }
            }
        })
    }

    private fun matchesActiveSession(utteranceId: String?): Boolean {
        val id = utteranceId ?: return false
        return id.startsWith("yatra_${activeSessionId}_")
    }

    private fun applyLanguage(language: AppLanguage, warnIfMissing: Boolean) {
        val engine = tts ?: return
        when (language) {
            AppLanguage.HINDI -> {
                val hiIn = Locale.Builder().setLanguage("hi").setRegion("IN").build()
                val result = engine.setLanguage(hiIn)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    val hiFallback = engine.setLanguage(Locale.Builder().setLanguage("hi").build())
                    if ((hiFallback == TextToSpeech.LANG_MISSING_DATA ||
                            hiFallback == TextToSpeech.LANG_NOT_SUPPORTED) &&
                        warnIfMissing && !hindiFallbackWarned
                    ) {
                        hindiFallbackWarned = true
                        onFeedbackMessage(BilingualUi.audioHindiFallback.get(language))
                    }
                }
            }

            AppLanguage.ENGLISH -> {
                val enIn = Locale.Builder().setLanguage("en").setRegion("IN").build()
                val result = engine.setLanguage(enIn)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    engine.setLanguage(Locale.US)
                }
            }
        }
    }

    fun onLanguageChanged(newLanguage: AppLanguage) {
        if (desiredLanguage == newLanguage && _state.value.language == newLanguage) return
        desiredLanguage = newLanguage
        if (_state.value.status == AudioGuideStatus.SPEAKING || pendingPlayback != null) {
            stop()
        }
        if (isInitialized) {
            applyLanguage(newLanguage, warnIfMissing = false)
            _state.value = _state.value.copy(language = newLanguage)
        } else {
            _state.value = _state.value.copy(language = newLanguage)
        }
    }

    fun togglePlayback(place: TouristPlace, language: AppLanguage) {
        desiredLanguage = language
        when (_state.value.status) {
            AudioGuideStatus.SPEAKING -> stop()
            AudioGuideStatus.INITIALIZING -> {
                pendingPlayback = place to language
            }
            AudioGuideStatus.UNAVAILABLE -> {
                onFeedbackMessage(BilingualUi.audioUnavailable.get(language))
                isShutDown = false
                pendingPlayback = place to language
                initEngine()
            }
            AudioGuideStatus.IDLE -> {
                if (!isInitialized || tts == null) {
                    pendingPlayback = place to language
                    initEngine()
                } else {
                    speakInternal(place, language)
                }
            }
        }
    }

    private fun speakInternal(place: TouristPlace, language: AppLanguage) {
        val engine = tts ?: return
        applyLanguage(language, warnIfMissing = true)

        val script = buildPlaceNarrationText(place, language)
        val maxLen = runCatching { TextToSpeech.getMaxSpeechInputLength() }
            .getOrDefault(3500)
            .coerceIn(500, 3800)
        val chunks = chunkNarrationText(script, maxChunkLength = maxLen - 200)
        if (chunks.isEmpty()) {
            _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
            return
        }

        val sessionId = sessionCounter.incrementAndGet()
        activeSessionId = sessionId
        lastUtteranceId = "yatra_${sessionId}_${chunks.lastIndex}"
        _state.value = AudioGuideState(
            status = AudioGuideStatus.SPEAKING,
            language = language
        )

        chunks.forEachIndexed { index, chunk ->
            val queueMode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            val utteranceId = "yatra_${sessionId}_$index"
            val result = engine.speak(chunk, queueMode, null, utteranceId)
            if (result == TextToSpeech.ERROR) {
                Log.w(TAG, "TTS speak failed on chunk $index")
                _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
                return
            }
        }
    }

    fun stop() {
        pendingPlayback = null
        activeSessionId = sessionCounter.incrementAndGet()
        lastUtteranceId = null
        runCatching { tts?.stop() }
        if (_state.value.status != AudioGuideStatus.UNAVAILABLE &&
            _state.value.status != AudioGuideStatus.INITIALIZING
        ) {
            _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
        } else if (_state.value.status == AudioGuideStatus.INITIALIZING) {
            _state.value = _state.value.copy(status = AudioGuideStatus.IDLE)
        }
    }

    fun shutdown() {
        isShutDown = true
        pendingPlayback = null
        activeSessionId = sessionCounter.incrementAndGet()
        lastUtteranceId = null
        mainHandler.removeCallbacksAndMessages(null)
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
        isInitialized = false
    }

    private companion object {
        const val TAG = "PlaceAudioGuide"
    }
}
