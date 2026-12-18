package app.stretchosaur.session

import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.stretchosaur.model.Routine
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class SessionViewModel : ViewModel() {

    private val beeper = Beeper()
    private var engine: SessionEngine? = null
    private var ticker: Job? = null

    private val _state = MutableStateFlow<SessionState?>(null)
    val state: StateFlow<SessionState?> = _state.asStateFlow()

    private val _routine = MutableStateFlow<Routine?>(null)
    val routine: StateFlow<Routine?> = _routine.asStateFlow()

    fun start(routine: Routine) {
        stopTicker()
        val created = SessionEngine(routine)
        engine = created
        _routine.value = routine
        _state.value = created.state
        startTicker()
    }

    fun togglePause() {
        val current = engine ?: return
        if (current.state.finished) return
        if (current.state.paused) resume() else pause()
    }

    fun pause() {
        val current = engine ?: return
        stopTicker()
        current.pause()
        _state.value = current.state
    }

    fun next() {
        val current = engine ?: return
        current.next()
        publish(current)
    }

    fun end() {
        stopTicker()
        engine = null
        _state.value = null
        _routine.value = null
    }

    override fun onCleared() {
        stopTicker()
        beeper.release()
    }

    private fun resume() {
        val current = engine ?: return
        current.resume()
        _state.value = current.state
        startTicker()
    }

    private fun publish(current: SessionEngine) {
        val snapshot = current.state
        _state.value = snapshot
        if (snapshot.finished) stopTicker()
    }

    private fun stopTicker() {
        ticker?.cancel()
        ticker = null
    }

    private fun startTicker() {
        stopTicker()
        val current = engine ?: return
        if (current.state.finished || current.state.paused) return
        ticker = viewModelScope.launch {
            var last = SystemClock.elapsedRealtime()
            while (isActive) {
                delay(TICK_MS)
                val now = SystemClock.elapsedRealtime()
                val beeps = current.advance(now - last)
                last = now
                beeps.forEach { beeper.play(it) }
                publish(current)
            }
        }
    }

    private companion object {
        const val TICK_MS = 100L
    }
}
