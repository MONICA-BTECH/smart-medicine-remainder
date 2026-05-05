package com.example.smarthealthassistant

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.*

object VoiceHelper {

    private var tts: TextToSpeech? = null

    fun speak(context: Context, text: String) {

        if (tts == null) {
            tts = TextToSpeech(context) {
                if (it == TextToSpeech.SUCCESS) {
                    tts?.language = Locale.US
                    tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            }
        } else {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }
}