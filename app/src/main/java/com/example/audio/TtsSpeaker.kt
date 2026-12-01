package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import com.example.data.model.LanguageTrack
import java.util.Locale

class TtsSpeaker(
    context: Context,
    private val onUnavailable: (String) -> Unit = {},
) {
    private var tts: TextToSpeech? = null
    private var isReady: Boolean = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            isReady = status == TextToSpeech.SUCCESS
        }
    }

    fun speak(text: String, language: LanguageTrack) {
        val engine = tts
        if (!isReady || engine == null) {
            onUnavailable("Audio pelafalan sedang disiapkan atau tidak tersedia di perangkat ini.")
            return
        }

        val locale = when (language) {
            LanguageTrack.JAPANESE -> Locale.JAPANESE
            LanguageTrack.KOREAN -> Locale.KOREAN
        }
        val result = engine.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            onUnavailable("Paket suara ${language.displayName} belum terpasang di sistem perangkat.")
            return
        }
        engine.setSpeechRate(0.9f)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "soralingo_tts_${text.hashCode()}")
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
