package com.example.sentinel_ip.util

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator

object ThreatAudioHelper {

    fun playCriticalThreatCue(context: Context) {
        try {
            val toneGenerator = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 80)
            toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP2, 300)
        } catch (_: Exception) {}
    }
}
