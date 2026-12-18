package app.stretchosaur.session

import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper

class Beeper {

    private val handler = Handler(Looper.getMainLooper())
    private var generator: ToneGenerator? = try {
        ToneGenerator(AudioManager.STREAM_MUSIC, VOLUME)
    } catch (e: RuntimeException) {
        null
    }

    fun play(beep: Beep) {
        tone()
        if (beep == Beep.Double) {
            handler.postDelayed({ tone() }, DOUBLE_GAP_MS)
        }
    }

    fun release() {
        handler.removeCallbacksAndMessages(null)
        generator?.let {
            try {
                it.release()
            } catch (e: RuntimeException) {
            }
        }
        generator = null
    }

    private fun tone() {
        val current = generator ?: return
        try {
            current.startTone(ToneGenerator.TONE_PROP_BEEP, TONE_MS)
        } catch (e: RuntimeException) {
        }
    }

    private companion object {
        const val VOLUME = 40
        const val TONE_MS = 150
        const val DOUBLE_GAP_MS = 250L
    }
}
