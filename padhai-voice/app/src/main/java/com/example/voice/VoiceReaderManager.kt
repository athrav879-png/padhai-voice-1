package com.example.voice

import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

enum class VoiceStatus {
  INITIALIZING,
  READY,
  PLAYING,
  PAUSED,
  FINISHED,
  UNAVAILABLE,
}

enum class VoiceQueueMode {
  CHAPTER_SECTIONS,
  QA_ITEMS,
}

data class VoiceItem(
  val id: String,
  val text: String,
)

data class VoiceUiState(
  val status: VoiceStatus = VoiceStatus.INITIALIZING,
  val mode: VoiceQueueMode = VoiceQueueMode.CHAPTER_SECTIONS,
  val activeIndex: Int = -1,
  val activeItemId: String? = null,
  val totalItems: Int = 0,
  val speechRate: Float = 1.0f,
  val isHindiVoiceInstalled: Boolean = true,
) {
  val isSpeaking: Boolean
    get() = status == VoiceStatus.PLAYING
}

class VoiceReaderManager(
  context: Context,
  initialSpeed: Float,
) : TextToSpeech.OnInitListener {

  private val mainHandler = Handler(Looper.getMainLooper())
  private var tts: TextToSpeech? = null
  private var isEngineReady = false
  private var isReleased = false
  private var currentQueue: List<VoiceItem> = emptyList()
  private var currentSessionToken: Long = 0L

  private val _state = MutableStateFlow(VoiceUiState(speechRate = initialSpeed))
  val state: StateFlow<VoiceUiState> = _state.asStateFlow()

  private val hindiIndiaLocale: Locale =
    Locale.Builder().setLanguage("hi").setRegion("IN").build()
  private val hindiBaseLocale: Locale =
    Locale.Builder().setLanguage("hi").build()

  init {
    try {
      tts = TextToSpeech(context.applicationContext, this)
    } catch (_: Exception) {
      _state.update { it.copy(status = VoiceStatus.UNAVAILABLE, isHindiVoiceInstalled = false) }
    }
  }

  override fun onInit(status: Int) {
    if (isReleased) return
    mainHandler.post {
      if (status == TextToSpeech.SUCCESS) {
        val engine = tts ?: run {
          _state.update { it.copy(status = VoiceStatus.UNAVAILABLE, isHindiVoiceInstalled = false) }
          return@post
        }
        val hindiReady = applyPureHindiVoice(engine)
        engine.setSpeechRate(_state.value.speechRate)
        engine.setPitch(1.0f)
        attachProgressListener(engine)
        isEngineReady = true
        _state.update {
          it.copy(
            status = VoiceStatus.READY,
            isHindiVoiceInstalled = hindiReady,
          )
        }
      } else {
        _state.update { it.copy(status = VoiceStatus.UNAVAILABLE, isHindiVoiceInstalled = false) }
      }
    }
  }

  private fun applyPureHindiVoice(engine: TextToSpeech): Boolean {
    val result = engine.setLanguage(hindiIndiaLocale)
    val baseSupported = result != TextToSpeech.LANG_MISSING_DATA &&
      result != TextToSpeech.LANG_NOT_SUPPORTED
    if (!baseSupported) {
      engine.setLanguage(hindiBaseLocale)
    }

    // Explicitly pick the best Hindi voice so the engine never silently stays on English.
    val matchingVoices = try {
      engine.voices.orEmpty().filter { voice ->
        voice.locale.language.equals("hi", ignoreCase = true)
      }
    } catch (_: Exception) {
      emptyList()
    }

    val bestVoice = matchingVoices
      .sortedWith(
        compareByDescending<android.speech.tts.Voice> {
          it.locale.country.equals("IN", ignoreCase = true)
        }
          .thenBy { it.isNetworkConnectionRequired }
          .thenByDescending { it.quality },
      )
      .firstOrNull()

    if (bestVoice != null) {
      engine.voice = bestVoice
      return true
    }
    return baseSupported
  }

  private fun attachProgressListener(engine: TextToSpeech) {
    engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
      override fun onStart(utteranceId: String?) {
        // State is already updated before speak() for crisp UI response
      }

      override fun onDone(utteranceId: String?) {
        val parsed = parseUtteranceId(utteranceId) ?: return
        mainHandler.post {
          if (parsed.token != currentSessionToken) return@post
          if (_state.value.status != VoiceStatus.PLAYING) return@post
          val nextIndex = parsed.index + 1
          if (nextIndex < currentQueue.size) {
            speakIndex(nextIndex)
          } else {
            _state.update {
              it.copy(
                status = VoiceStatus.FINISHED,
                activeIndex = -1,
                activeItemId = null,
              )
            }
          }
        }
      }

      @Deprecated("Deprecated in Java")
      override fun onError(utteranceId: String?) {
        val parsed = parseUtteranceId(utteranceId)
        mainHandler.post {
          if (parsed != null && parsed.token != currentSessionToken) return@post
          _state.update { it.copy(status = VoiceStatus.READY, activeItemId = null) }
        }
      }

      override fun onError(utteranceId: String?, errorCode: Int) {
        val parsed = parseUtteranceId(utteranceId)
        mainHandler.post {
          if (parsed != null && parsed.token != currentSessionToken) return@post
          _state.update { it.copy(status = VoiceStatus.READY, activeItemId = null) }
        }
      }
    })
  }

  fun startQueue(
    items: List<VoiceItem>,
    mode: VoiceQueueMode,
    startIndex: Int = 0,
  ) {
    if (items.isEmpty()) return
    currentQueue = items
    val clampedIndex = startIndex.coerceIn(0, items.lastIndex)
    _state.update {
      it.copy(
        mode = mode,
        totalItems = items.size,
        activeIndex = clampedIndex,
        activeItemId = items[clampedIndex].id,
      )
    }
    if (!isEngineReady) {
      if (_state.value.status != VoiceStatus.INITIALIZING) {
        _state.update { it.copy(status = VoiceStatus.UNAVAILABLE) }
      }
      return
    }
    speakIndex(clampedIndex)
  }

  fun togglePlayPause(fallbackItems: List<VoiceItem>, mode: VoiceQueueMode) {
    when (_state.value.status) {
      VoiceStatus.PLAYING -> pause()
      VoiceStatus.PAUSED -> {
        val resumeIndex = if (_state.value.activeIndex in currentQueue.indices && _state.value.mode == mode) {
          _state.value.activeIndex
        } else {
          0
        }
        if (currentQueue.isEmpty() || _state.value.mode != mode) {
          startQueue(fallbackItems, mode, 0)
        } else {
          speakIndex(resumeIndex)
        }
      }
      VoiceStatus.READY, VoiceStatus.FINISHED -> {
        startQueue(fallbackItems, mode, 0)
      }
      VoiceStatus.INITIALIZING, VoiceStatus.UNAVAILABLE -> {
        // Ignore gracefully while initializing or unavailable
      }
    }
  }

  fun pause() {
    currentSessionToken++
    tts?.stop()
    if (_state.value.status == VoiceStatus.PLAYING) {
      _state.update { it.copy(status = VoiceStatus.PAUSED) }
    }
  }

  fun stop() {
    currentSessionToken++
    tts?.stop()
    if (_state.value.status != VoiceStatus.UNAVAILABLE && _state.value.status != VoiceStatus.INITIALIZING) {
      _state.update {
        it.copy(
          status = VoiceStatus.READY,
          activeIndex = -1,
          activeItemId = null,
        )
      }
    }
  }

  fun next() {
    if (currentQueue.isEmpty() || !isEngineReady) return
    val target = (_state.value.activeIndex + 1).coerceAtMost(currentQueue.lastIndex)
    speakIndex(target)
  }

  fun previous() {
    if (currentQueue.isEmpty() || !isEngineReady) return
    val target = (_state.value.activeIndex - 1).coerceAtLeast(0)
    speakIndex(target)
  }

  fun cycleSpeed(): Float {
    val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f)
    val current = _state.value.speechRate
    val currentIdx = speeds.indexOfFirst { kotlin.math.abs(it - current) < 0.05f }
    val nextSpeed = speeds[(currentIdx + 1) % speeds.size]
    _state.update { it.copy(speechRate = nextSpeed) }
    tts?.setSpeechRate(nextSpeed)
    if (_state.value.status == VoiceStatus.PLAYING && _state.value.activeIndex in currentQueue.indices) {
      speakIndex(_state.value.activeIndex)
    }
    return nextSpeed
  }

  private fun speakIndex(index: Int) {
    val engine = tts ?: return
    val item = currentQueue.getOrNull(index) ?: return
    val token = ++currentSessionToken
    val params = Bundle()
    val utteranceId = "${token}_${index}"
    _state.update {
      it.copy(
        status = VoiceStatus.PLAYING,
        activeIndex = index,
        activeItemId = item.id,
        totalItems = currentQueue.size,
      )
    }
    engine.setSpeechRate(_state.value.speechRate)
    engine.speak(item.text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
  }

  private data class UtteranceTag(val token: Long, val index: Int)

  private fun parseUtteranceId(id: String?): UtteranceTag? {
    if (id.isNullOrBlank()) return null
    val parts = id.split("_")
    if (parts.size != 2) return null
    val token = parts[0].toLongOrNull() ?: return null
    val index = parts[1].toIntOrNull() ?: return null
    return UtteranceTag(token, index)
  }

  fun release() {
    isReleased = true
    currentSessionToken++
    mainHandler.removeCallbacksAndMessages(null)
    tts?.stop()
    tts?.shutdown()
    tts = null
  }
}
