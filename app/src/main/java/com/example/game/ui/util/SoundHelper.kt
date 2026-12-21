package com.example.game.util

import android.media.AudioManager
import android.media.ToneGenerator

class SoundHelper {
    private val toneGen = try {
        ToneGenerator(AudioManager.STREAM_MUSIC, 80)
    } catch (e: Exception) {
        null
    }

    fun playClick(enabled: Boolean) {
        if (enabled) toneGen?.startTone(ToneGenerator.TONE_PROP_BEEP, 60)
    }

    fun playCorrect(enabled: Boolean) {
        if (enabled) toneGen?.startTone(ToneGenerator.TONE_PROP_ACK, 120)
    }

    fun playError(enabled: Boolean) {
        if (enabled) toneGen?.startTone(ToneGenerator.TONE_PROP_NACK, 200)
    }

    fun playWin(enabled: Boolean) {
        if (enabled) toneGen?.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 400)
    }

    fun release() {
        toneGen?.release()
    }
}