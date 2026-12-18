package app.stretchosaur.model

enum class PoseId {
    NeckSide, NeckForward, ShoulderRolls, CrossBodyShoulder, SideBend, ChestOpener,
    WristStretch, ChairFigureFour, SeatedTwist, SeatedForwardFold, CatCow, ChildsPose, ThreadTheNeedle,
    LowLunge, Sphinx, StandingForwardFold, FullBodyStretch, ReclinedFigureFour, KneesToChest,
    ReclinedTwist, LyingStill, NeckRotation, LyingHamstring, DownwardDog, Cobra, Butterfly,
    LegsUpWall, StandingReach
}

data class Pose(
    val id: PoseId,
    val name: String,
    val cue: String,
    val description: String,
    val goodFor: String,
    val watchOut: String,
    val easier: String,
    val twoSided: Boolean
)

data class Routine(
    val name: String,
    val purpose: String,
    val holdSeconds: Int,
    val poses: List<Pose>
)

const val GET_READY_SECONDS = 5
const val SWITCH_SECONDS = 5

fun Routine.totalSeconds(): Int = poses.sumOf { pose ->
    if (pose.twoSided) {
        GET_READY_SECONDS + holdSeconds + SWITCH_SECONDS + holdSeconds
    } else {
        GET_READY_SECONDS + holdSeconds
    }
}

fun Routine.minutesLabel(): Int = maxOf(1, (totalSeconds() + 30) / 60)
