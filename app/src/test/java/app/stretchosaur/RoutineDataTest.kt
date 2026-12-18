package app.stretchosaur

import app.stretchosaur.data.Poses
import app.stretchosaur.data.Routines
import app.stretchosaur.model.PoseId
import app.stretchosaur.model.PoseId.*
import app.stretchosaur.model.minutesLabel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RoutineDataTest {

    private fun sentences(text: String) = text.count { it == '.' }

    @Test
    fun every_pose_id_has_exactly_one_pose() {
        assertEquals(PoseId.values().toList(), Poses.all.map { it.id })
        PoseId.values().forEach { assertEquals(it, Poses.get(it).id) }
    }

    @Test
    fun two_sided_flags_match_spec() {
        val expected = setOf(
            NeckSide, CrossBodyShoulder, SideBend, WristStretch, ChairFigureFour,
            SeatedTwist, ThreadTheNeedle, LowLunge, ReclinedFigureFour, ReclinedTwist,
            NeckRotation, LyingHamstring
        )
        assertEquals(expected, Poses.all.filter { it.twoSided }.map { it.id }.toSet())
    }

    @Test
    fun two_sided_descriptions_name_left_first() {
        Poses.all.filter { it.twoSided }.forEach { pose ->
            val d = pose.description.lowercase()
            val left = d.indexOf("left")
            val right = d.indexOf("right")
            assertTrue("${pose.id} must mention left", left >= 0)
            assertTrue("${pose.id} must name left before right", right < 0 || left < right)
        }
    }

    @Test
    fun texts_are_filled_and_cue_is_short() {
        Poses.all.forEach { pose ->
            val fields = listOf(pose.name, pose.cue, pose.description, pose.goodFor, pose.watchOut, pose.easier)
            fields.forEach {
                assertTrue("${pose.id} has a blank field", it.isNotBlank())
                assertFalse("${pose.id} has an exclamation mark", it.contains('!'))
            }
            assertTrue("${pose.id} cue too long", pose.cue.length <= 60)
            assertTrue("${pose.id} description sentences", sentences(pose.description) in 2..4)
            listOf(pose.goodFor, pose.watchOut, pose.easier).forEach {
                assertEquals("${pose.id} needs one sentence: $it", 1, sentences(it))
                assertTrue("${pose.id} must end with a full stop: $it", it.endsWith("."))
            }
        }
        Routines.all.forEach {
            assertTrue(it.name.isNotBlank())
            assertTrue(it.purpose.isNotBlank())
            assertFalse(it.purpose.contains('!'))
        }
    }

    @Test
    fun routines_in_order() {
        assertEquals(
            listOf(
                "Evening wind-down", "Short evening", "In bed", "Morning wake-up",
                "Desk break", "Neck & shoulders", "Hips & lower back",
                "Gentle yoga", "Morning yoga", "Slow evening yoga"
            ),
            Routines.all.map { it.name }
        )
    }

    @Test
    fun routine_sequences() {
        val expected = mapOf(
            "Evening wind-down" to listOf(NeckSide, CatCow, ChildsPose, SeatedTwist, SeatedForwardFold, LyingHamstring, ReclinedFigureFour, KneesToChest, ReclinedTwist, LyingStill),
            "Short evening" to listOf(NeckSide, ChildsPose, KneesToChest, ReclinedTwist, LyingStill),
            "In bed" to listOf(FullBodyStretch, KneesToChest, LyingHamstring, ReclinedFigureFour, ReclinedTwist, LyingStill),
            "Morning wake-up" to listOf(CatCow, LowLunge, StandingForwardFold, SideBend, ChestOpener),
            "Desk break" to listOf(NeckRotation, NeckForward, ShoulderRolls, ChestOpener, WristStretch, ChairFigureFour),
            "Neck & shoulders" to listOf(NeckSide, NeckRotation, NeckForward, ShoulderRolls, CrossBodyShoulder, ThreadTheNeedle),
            "Hips & lower back" to listOf(CatCow, LowLunge, Sphinx, LyingHamstring, ReclinedFigureFour, KneesToChest, ReclinedTwist, ChildsPose),
            "Gentle yoga" to listOf(StandingReach, StandingForwardFold, CatCow, DownwardDog, LowLunge, Cobra, ChildsPose, SeatedTwist, LyingStill),
            "Morning yoga" to listOf(StandingReach, SideBend, StandingForwardFold, DownwardDog, LowLunge, Cobra, ChildsPose),
            "Slow evening yoga" to listOf(Butterfly, ChildsPose, ThreadTheNeedle, Sphinx, ReclinedTwist, LegsUpWall, LyingStill)
        )
        Routines.all.forEach { assertEquals(it.name, expected[it.name], it.poses.map { p -> p.id }) }
    }

    @Test
    fun every_pose_is_used_in_a_routine() {
        val used = Routines.all.flatMap { it.poses }.map { it.id }.toSet()
        assertEquals(PoseId.values().toSet(), used)
    }

    @Test
    fun hold_times() {
        Routines.all.forEach {
            assertEquals(it.name, if (it.name == "Slow evening yoga") 45 else 30, it.holdSeconds)
        }
    }

    @Test
    fun minute_labels() {
        val expected = mapOf(
            "Evening wind-down" to 9, "Short evening" to 4, "In bed" to 5, "Morning wake-up" to 4,
            "Desk break" to 5, "Neck & shoulders" to 6, "Hips & lower back" to 7,
            "Gentle yoga" to 6, "Morning yoga" to 5, "Slow evening yoga" to 8
        )
        Routines.all.forEach { assertEquals(it.name, expected[it.name], it.minutesLabel()) }
    }

    @Test
    fun purposes() {
        val expected = mapOf(
            "Evening wind-down" to "For slowing down on the mat before bed",
            "Short evening" to "When ten minutes is too much",
            "In bed" to "Already lying down, nothing to set up",
            "Morning wake-up" to "Gently getting going",
            "Desk break" to "Sitting or standing, no mat",
            "Neck & shoulders" to "When everything up top feels tight",
            "Hips & lower back" to "After a long time sitting",
            "Gentle yoga" to "A slow sequence from standing to lying down",
            "Morning yoga" to "Waking up the whole body",
            "Slow evening yoga" to "Long, quiet holds close to the floor"
        )
        Routines.all.forEach { assertEquals(expected[it.name], it.purpose) }
    }
}
