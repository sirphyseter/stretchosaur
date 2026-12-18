package app.stretchosaur.data

import app.stretchosaur.model.PoseId
import app.stretchosaur.model.PoseId.*
import app.stretchosaur.model.Routine

object Routines {
    private const val HOLD_SECONDS = 30
    private const val SLOW_HOLD_SECONDS = 45

    private fun routine(name: String, purpose: String, holdSeconds: Int, vararg ids: PoseId) =
        Routine(name, purpose, holdSeconds, ids.map { Poses.get(it) })

    val all: List<Routine> = listOf(
        routine(
            "Evening wind-down", "For slowing down on the mat before bed", HOLD_SECONDS,
            NeckSide, CatCow, ChildsPose, SeatedTwist, SeatedForwardFold, LyingHamstring,
            ReclinedFigureFour, KneesToChest, ReclinedTwist, LyingStill
        ),
        routine(
            "Short evening", "When ten minutes is too much", HOLD_SECONDS,
            NeckSide, ChildsPose, KneesToChest, ReclinedTwist, LyingStill
        ),
        routine(
            "In bed", "Already lying down, nothing to set up", HOLD_SECONDS,
            FullBodyStretch, KneesToChest, LyingHamstring, ReclinedFigureFour, ReclinedTwist, LyingStill
        ),
        routine(
            "Morning wake-up", "Gently getting going", HOLD_SECONDS,
            CatCow, LowLunge, StandingForwardFold, SideBend, ChestOpener
        ),
        routine(
            "Desk break", "Sitting or standing, no mat", HOLD_SECONDS,
            NeckRotation, NeckForward, ShoulderRolls, ChestOpener, WristStretch, ChairFigureFour
        ),
        routine(
            "Neck & shoulders", "When everything up top feels tight", HOLD_SECONDS,
            NeckSide, NeckRotation, NeckForward, ShoulderRolls, CrossBodyShoulder, ThreadTheNeedle
        ),
        routine(
            "Hips & lower back", "After a long time sitting", HOLD_SECONDS,
            CatCow, LowLunge, Sphinx, LyingHamstring, ReclinedFigureFour, KneesToChest, ReclinedTwist, ChildsPose
        ),
        routine(
            "Gentle yoga", "A slow sequence from standing to lying down", HOLD_SECONDS,
            StandingReach, StandingForwardFold, CatCow, DownwardDog, LowLunge, Cobra, ChildsPose,
            SeatedTwist, LyingStill
        ),
        routine(
            "Morning yoga", "Waking up the whole body", HOLD_SECONDS,
            StandingReach, SideBend, StandingForwardFold, DownwardDog, LowLunge, Cobra, ChildsPose
        ),
        routine(
            "Slow evening yoga", "Long, quiet holds close to the floor", SLOW_HOLD_SECONDS,
            Butterfly, ChildsPose, ThreadTheNeedle, Sphinx, ReclinedTwist, LegsUpWall, LyingStill
        )
    )
}
