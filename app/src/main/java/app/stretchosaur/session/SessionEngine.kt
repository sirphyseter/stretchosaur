package app.stretchosaur.session

import app.stretchosaur.model.GET_READY_SECONDS
import app.stretchosaur.model.Pose
import app.stretchosaur.model.Routine
import app.stretchosaur.model.SWITCH_SECONDS

enum class Phase { GetReady, Hold, SwitchSides }

enum class Side { None, Left, Right }

enum class Beep { Single, Double }

data class SessionState(
    val stepIndex: Int,
    val stepCount: Int,
    val pose: Pose,
    val nextPose: Pose?,
    val phase: Phase,
    val side: Side,
    val remainingMs: Long,
    val progress: Float,
    val paused: Boolean,
    val finished: Boolean
)

private class Segment(
    val stepIndex: Int,
    val phase: Phase,
    val side: Side,
    val durationMs: Long,
    val beepAtEnd: Beep?
)

class SessionEngine(private val routine: Routine) {

    private val segments: List<Segment>
    private val startOffsetsMs: List<Long>
    private val firstSegmentOfStep: List<Int>
    private val totalMs: Long

    private var index = 0
    private var remainingMs: Long
    private var paused = false

    init {
        require(routine.poses.isNotEmpty())
        val holdMs = routine.holdSeconds * 1000L
        val readyMs = GET_READY_SECONDS * 1000L
        val switchMs = SWITCH_SECONDS * 1000L
        val built = mutableListOf<Segment>()
        val firsts = mutableListOf<Int>()
        routine.poses.forEachIndexed { step, pose ->
            firsts += built.size
            if (pose.twoSided) {
                built += Segment(step, Phase.GetReady, Side.Left, readyMs, null)
                built += Segment(step, Phase.Hold, Side.Left, holdMs, Beep.Single)
                built += Segment(step, Phase.SwitchSides, Side.Right, switchMs, null)
                built += Segment(step, Phase.Hold, Side.Right, holdMs, Beep.Double)
            } else {
                built += Segment(step, Phase.GetReady, Side.None, readyMs, null)
                built += Segment(step, Phase.Hold, Side.None, holdMs, Beep.Double)
            }
        }
        segments = built
        firstSegmentOfStep = firsts
        val offsets = mutableListOf<Long>()
        var sum = 0L
        for (segment in built) {
            offsets += sum
            sum += segment.durationMs
        }
        startOffsetsMs = offsets
        totalMs = sum
        remainingMs = built[0].durationMs
    }

    val state: SessionState
        get() {
            val finished = index >= segments.size
            val segment = segments[if (finished) segments.size - 1 else index]
            val step = segment.stepIndex
            val elapsed = if (finished) totalMs else startOffsetsMs[index] + segment.durationMs - remainingMs
            return SessionState(
                stepIndex = step,
                stepCount = routine.poses.size,
                pose = routine.poses[step],
                nextPose = routine.poses.getOrNull(step + 1),
                phase = segment.phase,
                side = segment.side,
                remainingMs = if (finished) 0L else remainingMs,
                progress = (elapsed.toFloat() / totalMs).coerceIn(0f, 1f),
                paused = paused,
                finished = finished
            )
        }

    fun advance(elapsedMs: Long): List<Beep> {
        if (paused || index >= segments.size || elapsedMs <= 0L) return emptyList()
        val beeps = mutableListOf<Beep>()
        var left = elapsedMs
        while (index < segments.size && left >= remainingMs) {
            left -= remainingMs
            segments[index].beepAtEnd?.let { beeps += it }
            index++
            if (index < segments.size) remainingMs = segments[index].durationMs
        }
        if (index < segments.size) remainingMs -= left else remainingMs = 0L
        return beeps
    }

    fun pause() {
        paused = true
    }

    fun resume() {
        paused = false
    }

    fun next(): List<Beep> {
        if (index >= segments.size) return emptyList()
        val nextStep = segments[index].stepIndex + 1
        if (nextStep >= routine.poses.size) {
            index = segments.size
            remainingMs = 0L
        } else {
            index = firstSegmentOfStep[nextStep]
            remainingMs = segments[index].durationMs
        }
        return emptyList()
    }
}
