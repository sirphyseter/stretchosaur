package app.stretchosaur

import app.stretchosaur.session.Beep
import app.stretchosaur.session.Phase
import app.stretchosaur.model.Pose
import app.stretchosaur.model.PoseId
import app.stretchosaur.model.Routine
import app.stretchosaur.session.Side
import app.stretchosaur.model.minutesLabel
import app.stretchosaur.model.totalSeconds
import app.stretchosaur.session.SessionEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SessionEngineTest {

    private fun pose(id: PoseId, twoSided: Boolean) = Pose(
        id = id,
        name = id.name,
        cue = "cue",
        description = "description",
        goodFor = "good for",
        watchOut = "watch out",
        easier = "easier",
        twoSided = twoSided
    )

    private fun oneSided(hold: Int) =
        Routine("One", "purpose", hold, listOf(pose(PoseId.CatCow, false)))

    private fun twoSided(hold: Int) =
        Routine("Two", "purpose", hold, listOf(pose(PoseId.NeckSide, true)))

    private fun mixed(hold: Int) = Routine(
        "Mixed", "purpose", hold,
        listOf(pose(PoseId.NeckSide, true), pose(PoseId.CatCow, false))
    )

    private fun three(hold: Int) = Routine(
        "Three", "purpose", hold,
        listOf(
            pose(PoseId.CatCow, false),
            pose(PoseId.NeckSide, true),
            pose(PoseId.ChildsPose, false)
        )
    )

    @Test
    fun starts_in_get_ready_with_five_seconds() {
        val engine = SessionEngine(oneSided(45))
        val s = engine.state
        assertEquals(Phase.GetReady, s.phase)
        assertEquals(5000L, s.remainingMs)
        assertEquals(0, s.stepIndex)
        assertEquals(1, s.stepCount)
        assertEquals(Side.None, s.side)
        assertNull(s.nextPose)
        assertFalse(s.paused)
        assertFalse(s.finished)
        assertEquals(0f, s.progress, 0.0001f)
    }

    @Test
    fun get_ready_side_is_left_for_two_sided_poses() {
        assertEquals(Side.Left, SessionEngine(twoSided(45)).state.side)
    }

    @Test
    fun next_pose_is_reported() {
        val engine = SessionEngine(mixed(45))
        assertEquals(PoseId.CatCow, engine.state.nextPose?.id)
    }

    @Test
    fun one_sided_pose_double_beeps_at_end() {
        val engine = SessionEngine(oneSided(45))
        assertEquals(emptyList<Beep>(), engine.advance(5000))
        assertEquals(Phase.Hold, engine.state.phase)
        assertEquals(45000L, engine.state.remainingMs)
        assertEquals(Side.None, engine.state.side)
        assertEquals(listOf(Beep.Double), engine.advance(45000))
        assertTrue(engine.state.finished)
    }

    @Test
    fun two_sided_pose_single_then_double() {
        val engine = SessionEngine(twoSided(45))
        val beeps = mutableListOf<Beep>()
        beeps += engine.advance(5000)
        assertEquals(Phase.Hold, engine.state.phase)
        assertEquals(Side.Left, engine.state.side)
        beeps += engine.advance(45000)
        assertEquals(Phase.SwitchSides, engine.state.phase)
        assertEquals(Side.Right, engine.state.side)
        assertEquals(5000L, engine.state.remainingMs)
        beeps += engine.advance(5000)
        assertEquals(Phase.Hold, engine.state.phase)
        assertEquals(Side.Right, engine.state.side)
        assertEquals(45000L, engine.state.remainingMs)
        beeps += engine.advance(45000)
        assertEquals(listOf(Beep.Single, Beep.Double), beeps)
        assertTrue(engine.state.finished)
    }

    @Test
    fun huge_jump_crosses_phases_and_reports_each_beep_once() {
        val engine = SessionEngine(mixed(45))
        val beeps = engine.advance(1_000_000)
        assertEquals(listOf(Beep.Single, Beep.Double, Beep.Double), beeps)
        assertTrue(engine.state.finished)
        assertEquals(0L, engine.state.remainingMs)
    }

    @Test
    fun advance_crossing_a_step_boundary_lands_in_next_get_ready() {
        val engine = SessionEngine(mixed(45))
        val beeps = engine.advance(5000 + 45000 + 5000 + 45000 + 2000)
        assertEquals(listOf(Beep.Single, Beep.Double), beeps)
        assertEquals(1, engine.state.stepIndex)
        assertEquals(Phase.GetReady, engine.state.phase)
        assertEquals(3000L, engine.state.remainingMs)
    }

    @Test
    fun advance_while_paused_does_nothing() {
        val engine = SessionEngine(oneSided(45))
        engine.pause()
        val before = engine.state
        assertEquals(emptyList<Beep>(), engine.advance(100_000))
        assertEquals(before, engine.state)
        assertTrue(engine.state.paused)
    }

    @Test
    fun pause_during_get_ready_holds_time() {
        val engine = SessionEngine(oneSided(45))
        engine.advance(2000)
        engine.pause()
        engine.advance(10_000)
        assertEquals(Phase.GetReady, engine.state.phase)
        assertEquals(3000L, engine.state.remainingMs)
        engine.resume()
        assertFalse(engine.state.paused)
        engine.advance(3000)
        assertEquals(Phase.Hold, engine.state.phase)
    }

    @Test
    fun next_from_get_ready() {
        val engine = SessionEngine(three(45))
        engine.advance(2000)
        val beeps = engine.next()
        assertEquals(1, engine.state.stepIndex)
        assertEquals(Phase.GetReady, engine.state.phase)
        assertEquals(5000L, engine.state.remainingMs)
        assertEquals(Side.Left, engine.state.side)
        assertEquals(emptyList<Beep>(), beeps)
        assertEquals(emptyList<Beep>(), engine.advance(0))
    }

    @Test
    fun next_from_hold() {
        val engine = SessionEngine(three(45))
        engine.advance(20_000)
        engine.next()
        assertEquals(1, engine.state.stepIndex)
        assertEquals(Phase.GetReady, engine.state.phase)
        assertEquals(5000L, engine.state.remainingMs)
    }

    @Test
    fun next_from_switch_sides() {
        val engine = SessionEngine(three(45))
        engine.advance(5000 + 45000)
        assertEquals(1, engine.state.stepIndex)
        engine.advance(5000 + 45000)
        assertEquals(Phase.SwitchSides, engine.state.phase)
        assertEquals(1, engine.state.stepIndex)
        val beeps = engine.next()
        assertEquals(2, engine.state.stepIndex)
        assertEquals(Phase.GetReady, engine.state.phase)
        assertEquals(5000L, engine.state.remainingMs)
        assertEquals(emptyList<Beep>(), beeps)
        assertEquals(emptyList<Beep>(), engine.advance(0))
    }

    @Test
    fun next_on_last_pose_finishes() {
        val engine = SessionEngine(oneSided(45))
        engine.advance(1000)
        val beeps = engine.next()
        assertTrue(engine.state.finished)
        assertEquals(0L, engine.state.remainingMs)
        assertEquals(emptyList<Beep>(), beeps)
        assertEquals(emptyList<Beep>(), engine.advance(0))
        assertEquals(1f, engine.state.progress, 0.0001f)
    }

    @Test
    fun next_keeps_paused_flag() {
        val engine = SessionEngine(three(45))
        engine.pause()
        engine.next()
        assertTrue(engine.state.paused)
        assertEquals(1, engine.state.stepIndex)
        engine.resume()
        engine.next()
        assertFalse(engine.state.paused)
    }

    @Test
    fun nothing_happens_after_finish() {
        val engine = SessionEngine(oneSided(45))
        engine.advance(1_000_000)
        val before = engine.state
        assertEquals(emptyList<Beep>(), engine.advance(5000))
        assertEquals(emptyList<Beep>(), engine.next())
        assertEquals(before, engine.state)
    }

    @Test
    fun total_seconds() {
        val routine = Routine(
            "R", "p", 45,
            listOf(pose(PoseId.CatCow, false), pose(PoseId.NeckSide, true))
        )
        assertEquals(150, routine.totalSeconds())
        assertEquals(3, routine.minutesLabel())
        val short = Routine("S", "p", 15, listOf(pose(PoseId.CatCow, false)))
        assertEquals(20, short.totalSeconds())
        assertEquals(1, short.minutesLabel())
    }

    @Test
    fun progress_runs_from_zero_to_one_and_counts_skips() {
        val routine = three(45)
        val total = routine.totalSeconds() * 1000f
        val engine = SessionEngine(routine)
        assertEquals(0f, engine.state.progress, 0.0001f)
        engine.advance(10_000)
        assertEquals(10_000f / total, engine.state.progress, 0.0001f)
        engine.next()
        assertEquals(50_000f / total, engine.state.progress, 0.0001f)
        engine.advance(5000)
        assertEquals(55_000f / total, engine.state.progress, 0.0001f)
        engine.advance(1_000_000)
        assertEquals(1f, engine.state.progress, 0.0001f)
    }
}
