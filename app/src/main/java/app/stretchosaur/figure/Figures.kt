package app.stretchosaur.figure

import app.stretchosaur.model.PoseId
import kotlin.math.acos
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

object Figures {

    private const val ARM = 12f
    private const val LEG = 15f
    private const val NECK = 3f
    private const val HEAD_GAP = 6f
    private const val FLOOR = 88.5f
    private val STAND_HIP = P(50f, 59.5f)
    private val STAND_SHOULDER = P(50f, 36.5f)
    private val RIGHT_SHOULDER = P(44f, 37.5f)
    private val LEFT_SHOULDER = P(56f, 37.5f)

    fun of(id: PoseId): Figure = when (id) {
        PoseId.NeckSide -> neckSide()
        PoseId.NeckForward -> neckForward()
        PoseId.ShoulderRolls -> shoulderRolls()
        PoseId.CrossBodyShoulder -> crossBodyShoulder()
        PoseId.SideBend -> sideBend()
        PoseId.ChestOpener -> chestOpener()
        PoseId.WristStretch -> wristStretch()
        PoseId.ChairFigureFour -> chairFigureFour()
        PoseId.SeatedTwist -> seatedTwist()
        PoseId.SeatedForwardFold -> seatedForwardFold()
        PoseId.CatCow -> catCow()
        PoseId.ChildsPose -> childsPose()
        PoseId.ThreadTheNeedle -> threadTheNeedle()
        PoseId.LowLunge -> lowLunge()
        PoseId.Sphinx -> sphinx()
        PoseId.StandingForwardFold -> standingForwardFold()
        PoseId.FullBodyStretch -> fullBodyStretch()
        PoseId.ReclinedFigureFour -> reclinedFigureFour()
        PoseId.KneesToChest -> kneesToChest()
        PoseId.ReclinedTwist -> reclinedTwist()
        PoseId.LyingStill -> lyingStill()
        PoseId.NeckRotation -> neckRotation()
        PoseId.LyingHamstring -> lyingHamstring()
        PoseId.DownwardDog -> downwardDog()
        PoseId.Cobra -> cobra()
        PoseId.Butterfly -> butterfly()
        PoseId.LegsUpWall -> legsUpWall()
        PoseId.StandingReach -> standingReach()
    }

    private fun P.go(degrees: Float, length: Float): P {
        val r = Math.toRadians(degrees.toDouble())
        return P(x + length * cos(r).toFloat(), y + length * sin(r).toFloat())
    }

    private fun dist(a: P, b: P): Float = hypot(b.x - a.x, b.y - a.y)

    private fun limb(from: P, to: P, upper: Float, lower: Float, bendToward: P): List<P> {
        val d = dist(from, to)
        val base = atan2(to.y - from.y, to.x - from.x)
        if (d >= upper + lower) {
            val mid = P(from.x + upper * cos(base), from.y + upper * sin(base))
            val end = P(from.x + (upper + lower) * cos(base), from.y + (upper + lower) * sin(base))
            return listOf(from, mid, end)
        }
        val c = ((upper * upper + d * d - lower * lower) / (2 * upper * d)).coerceIn(-1f, 1f)
        val off = acos(c)
        val a = P(from.x + upper * cos(base + off), from.y + upper * sin(base + off))
        val b = P(from.x + upper * cos(base - off), from.y + upper * sin(base - off))
        val mid = if (dist(a, bendToward) < dist(b, bendToward)) a else b
        return listOf(from, mid, to)
    }

    private fun arm(from: P, to: P, bendToward: P) = limb(from, to, ARM, ARM, bendToward)

    private fun leg(from: P, to: P, bendToward: P) = limb(from, to, LEG, LEG, bendToward)

    private fun spine(vararg fromHipToShoulder: P, neckAngle: Float): List<P> {
        val shoulder = fromHipToShoulder.last()
        return listOf(shoulder.go(neckAngle, NECK)) + fromHipToShoulder.reversed()
    }

    private fun body(spine: List<P>, headAngle: Float, armA: List<P>, armB: List<P>, legA: List<P>, legB: List<P>) =
        Body(spine.first().go(headAngle, HEAD_GAP), spine, armA, armB, legA, legB)

    private fun arc(cx: Float, cy: Float, r: Float, from: Float, to: Float, steps: Int): List<P> =
        (0..steps).map { i -> P(cx, cy).go(from + (to - from) * i / steps, r) }

    private fun armFrom(spinePoint: P, joint: P, to: P, bendToward: P) = listOf(spinePoint) + arm(joint, to, bendToward)

    private fun legFrom(spinePoint: P, joint: P, to: P, bendToward: P) = listOf(spinePoint) + leg(joint, to, bendToward)

    private fun standingFront(
        headAngle: Float,
        neckAngle: Float = -90f,
        armA: List<P>? = null,
        armB: List<P>? = null
    ): Body = body(
        spine(STAND_HIP, STAND_SHOULDER, neckAngle = neckAngle), headAngle,
        armA ?: armFrom(STAND_SHOULDER, RIGHT_SHOULDER, P(42f, 61f), P(39f, 49f)),
        armB ?: armFrom(STAND_SHOULDER, LEFT_SHOULDER, P(58f, 61f), P(61f, 49f)),
        legFrom(STAND_HIP, P(46.5f, 60f), P(45f, FLOOR), P(43f, 74f)),
        legFrom(STAND_HIP, P(53.5f, 60f), P(55f, FLOOR), P(57f, 74f))
    )

    private fun standingSide(headAngle: Float, armA: List<P>? = null, armB: List<P>? = null): Body {
        val sh = STAND_SHOULDER
        return body(
            spine(STAND_HIP, sh, neckAngle = -90f), headAngle,
            armA ?: arm(sh, P(sh.x + 2f, sh.y + 21.5f), P(sh.x + 6f, sh.y + 11f)),
            armB ?: arm(sh, P(sh.x + 0.5f, sh.y + 21.5f), P(sh.x + 4.5f, sh.y + 11f)),
            leg(STAND_HIP, P(52f, FLOOR), P(56f, 74f)),
            leg(STAND_HIP, P(48.5f, FLOOR), P(52.5f, 74f))
        )
    }

    private fun neckSide(): Figure {
        val path = arc(48.3f, 34f, 14f, -72f, -122f, 10)
        return Figure(
            listOf(standingFront(headAngle = -132f, neckAngle = -125f)),
            props = listOf(path.dropLast(1)),
            arrows = listOf(path[path.size - 2] to path.last())
        )
    }

    private fun neckForward(): Figure {
        val sh = STAND_SHOULDER
        return Figure(
            listOf(
                standingSide(
                    headAngle = 45f,
                    armA = listOf(sh, P(48.8f, 48.4f), P(47.8f, 60.4f)),
                    armB = listOf(sh, P(49.6f, 48.5f), P(49.2f, 60.5f))
                )
            )
        )
    }

    private fun shoulderRolls(): Figure {
        val path = arc(59f, 37.5f, 6.5f, 30f, -270f, 16)
        return Figure(
            listOf(standingSide(headAngle = -90f)),
            props = listOf(path.dropLast(1)),
            arrows = listOf(path[path.size - 2] to path.last())
        )
    }

    private fun crossBodyShoulder(): Figure = Figure(
        listOf(
            standingFront(
                headAngle = -90f,
                armA = listOf(STAND_SHOULDER, RIGHT_SHOULDER, P(55.5f, 41.5f), P(67.5f, 43f)),
                armB = listOf(STAND_SHOULDER, LEFT_SHOULDER, P(61f, 48.5f), P(56.5f, 43.5f))
            )
        ),
        arrows = listOf(P(76f, 47f) to P(69f, 47f))
    )

    private fun sideBend(): Figure {
        val hip = STAND_HIP
        val mid = hip.go(-82f, 12f)
        val shoulder = mid.go(-62f, 11f)
        val s = spine(hip, mid, shoulder, neckAngle = -55f)
        return Figure(
            listOf(
                body(
                    s, -50f,
                    armFrom(shoulder, shoulder.go(-152f, 5.5f), P(71f, 19f), P(48f, 21f)),
                    armFrom(shoulder, shoulder.go(28f, 5.5f), P(64f, 60f), P(68f, 50f)),
                    legFrom(hip, P(46.5f, 60f), P(44f, FLOOR), P(42f, 74f)),
                    legFrom(hip, P(53.5f, 60f), P(56f, FLOOR), P(58f, 74f))
                )
            )
        )
    }

    private fun chestOpener(): Figure {
        val hip = STAND_HIP
        val mid = hip.go(-93f, 13f)
        val shoulder = mid.go(-82f, 10f)
        val s = spine(hip, mid, shoulder, neckAngle = -88f)
        return Figure(
            listOf(
                body(
                    s, -95f,
                    arm(shoulder, P(shoulder.x - 13f, shoulder.y + 19f), P(shoulder.x - 9f, shoulder.y + 12f)),
                    arm(shoulder, P(shoulder.x - 11.5f, shoulder.y + 20f), P(shoulder.x - 7.5f, shoulder.y + 13f)),
                    leg(hip, P(52f, FLOOR), P(56f, 74f)),
                    leg(hip, P(48.5f, FLOOR), P(52.5f, 74f))
                )
            )
        )
    }

    private fun wristStretch(): Figure {
        val shoulder = STAND_SHOULDER
        val wrist = shoulder.go(0f, 22f)
        return Figure(
            listOf(
                standingSide(
                    headAngle = -88f,
                    armA = listOf(shoulder, wrist, P(wrist.x + 0.5f, wrist.y + 6f)),
                    armB = arm(shoulder, P(wrist.x - 1f, wrist.y + 5.5f), P(56f, 56f))
                )
            )
        )
    }

    private fun chairFigureFour(): Figure {
        val chair = listOf(
            listOf(P(33f, 48f), P(33f, 90f)),
            listOf(P(33f, 75.5f), P(50f, 75.5f), P(50f, 90f))
        )
        val hip = P(40f, 73f)
        val shoulder = hip.go(-80f, 23f)
        val s = spine(hip, shoulder, neckAngle = -80f)
        return Figure(
            listOf(
                body(
                    s, -80f,
                    arm(shoulder, P(46.5f, 70.5f), P(50f, 61f)),
                    arm(shoulder, P(48f, 71f), P(51.5f, 61.5f)),
                    listOf(hip, P(55f, 73f), P(55f, FLOOR)),
                    listOf(hip, P(45f, 66f), P(60f, 70f))
                )
            ),
            props = chair
        )
    }

    private fun seatedTwist(): Figure {
        val hip = P(50f, 85f)
        val shoulder = P(50f, 62f)
        val s = spine(hip, shoulder, neckAngle = -100f)
        val turn = arc(50f, 70f, 12f, 20f, 160f, 12).map { P(it.x, 70f + (it.y - 70f) * 0.35f) }
        return Figure(
            listOf(
                body(
                    s, -118f,
                    armFrom(shoulder, P(45f, 63f), P(41f, 84f), P(35f, 72f)),
                    armFrom(shoulder, P(55f, 63f), P(38f, 81.5f), P(52f, 76f)),
                    listOf(hip, P(46.5f, 85f), P(35f, 83.5f), P(49f, FLOOR)),
                    listOf(hip, P(53.5f, 85f), P(65f, 83.5f), P(51f, FLOOR))
                )
            ),
            props = listOf(turn.dropLast(1)),
            arrows = listOf(turn[turn.size - 2] to turn.last())
        )
    }

    private fun seatedForwardFold(): Figure {
        val hip = P(35f, 86f)
        val shoulder = P(50.9f, 69.1f)
        val s = listOf(P(53f, 67f), shoulder, P(44f, 76f), hip)
        return Figure(
            listOf(
                Body(
                    P(58f, 63f), s,
                    listOf(shoulder, P(60f, 76f), P(66f, 84f)),
                    listOf(shoulder, P(59f, 77f), P(64.5f, 84.5f)),
                    listOf(hip, P(50f, 87f), P(65f, 86f)),
                    listOf(hip, P(50f, 88.5f), P(65f, 87.5f))
                )
            )
        )
    }

    private fun catCow(): Figure {
        val catHip = P(20f, 73.5f)
        val catShoulder = P(41f, 66f)
        val cat = body(
            spine(catHip, P(30.5f, 63.5f), catShoulder, neckAngle = 60f), 95f,
            arm(catShoulder, P(42f, FLOOR), P(45f, 77f)),
            arm(catShoulder, P(40.5f, FLOOR), P(43.5f, 77f)),
            listOf(catHip, P(20f, FLOOR), P(5f, FLOOR)),
            listOf(catHip, P(21.5f, FLOOR), P(6.5f, FLOOR))
        )
        val cowHip = P(62f, 72f)
        val cowShoulder = P(86f, 67f)
        val cow = body(
            spine(cowHip, P(74f, 74.5f), cowShoulder, neckAngle = -50f), -60f,
            arm(cowShoulder, P(87f, FLOOR), P(90f, 77f)),
            arm(cowShoulder, P(85.5f, FLOOR), P(88.5f, 77f)),
            listOf(cowHip, P(62f, FLOOR), P(47f, FLOOR)),
            listOf(cowHip, P(63.5f, FLOOR), P(48.5f, FLOOR))
        )
        return Figure(
            listOf(cat, cow),
            arrows = listOf(P(30.5f, 57f) to P(30.5f, 49f), P(74f, 79f) to P(74f, 85f))
        )
    }

    private fun childsPose(): Figure {
        val hip = P(16f, 78.5f)
        val shoulder = P(39f, 84f)
        val s = spine(hip, P(27.5f, 79.5f), shoulder, neckAngle = -15f)
        return Figure(
            listOf(
                body(
                    s, -12f,
                    listOf(shoulder, P(50.5f, 87.5f), P(62.5f, 87.5f)),
                    listOf(shoulder, P(51f, FLOOR), P(63f, FLOOR)),
                    listOf(hip, P(27f, FLOOR), P(12f, FLOOR)),
                    listOf(hip, P(28.5f, FLOOR), P(13.5f, FLOOR))
                )
            )
        )
    }

    private fun threadTheNeedle(): Figure {
        val hip = P(25f, 73.5f)
        val shoulder = P(46f, 79f)
        val s = spine(hip, shoulder, neckAngle = 30f)
        return Figure(
            listOf(
                body(
                    s, 10f,
                    listOf(shoulder, P(44f, 72.5f), P(44f, 80.5f), P(44f, FLOOR)),
                    listOf(shoulder, P(47f, 85f), P(58.5f, 87.5f), P(70.5f, 87.5f)),
                    listOf(hip, P(25f, FLOOR), P(10f, FLOOR)),
                    listOf(hip, P(26.5f, FLOOR), P(11.5f, FLOOR))
                )
            )
        )
    }

    private fun lowLunge(): Figure {
        val hip = P(40f, 78.5f)
        val shoulder = P(41f, 55.5f)
        val s = spine(hip, shoulder, neckAngle = -88f)
        return Figure(
            listOf(
                body(
                    s, -88f,
                    arm(shoulder, P(50.5f, 75f), P(47f, 66f)),
                    arm(shoulder, P(49f, 75.5f), P(45.5f, 66.5f)),
                    leg(hip, P(54f, FLOOR), P(56f, 70f)),
                    leg(hip, P(13.8f, FLOOR), P(28f, 92f))
                )
            )
        )
    }

    private fun sphinx(): Figure {
        val hip = P(40f, 86.5f)
        val shoulder = P(64f, 76.5f)
        val s = spine(hip, P(52f, 84.5f), shoulder, neckAngle = -40f)
        return Figure(
            listOf(
                body(
                    s, -40f,
                    listOf(shoulder, P(64f, FLOOR), P(76f, FLOOR)),
                    listOf(shoulder, P(65.5f, FLOOR), P(77.5f, FLOOR)),
                    listOf(hip, P(25f, 87.5f), P(10f, FLOOR)),
                    listOf(hip, P(25f, 86f), P(10f, 87f))
                )
            )
        )
    }

    private fun standingForwardFold(): Figure {
        val hip = P(42f, 58.8f)
        val mid = hip.go(12f, 11f)
        val shoulder = mid.go(78f, 12f)
        val s = spine(hip, mid, shoulder, neckAngle = 100f)
        return Figure(
            listOf(
                body(
                    s, 110f,
                    listOf(shoulder, P(shoulder.x + 1.5f, 81f), P(shoulder.x + 2.5f, FLOOR)),
                    listOf(shoulder, P(shoulder.x + 0.5f, 81f), P(shoulder.x + 1f, FLOOR)),
                    leg(hip, P(43f, FLOOR), P(46f, 74f)),
                    leg(hip, P(41.5f, FLOOR), P(44.5f, 74f))
                )
            )
        )
    }

    private fun fullBodyStretch(): Figure {
        val shoulder = P(31f, 86f)
        val hip = P(54f, 86f)
        val s = spine(hip, shoulder, neckAngle = 180f)
        return Figure(
            listOf(
                body(
                    s, -160f,
                    listOf(shoulder, P(19f, FLOOR), P(7f, FLOOR)),
                    listOf(shoulder, P(19f, 87f), P(7f, 87f)),
                    listOf(hip, P(69f, 87f), P(84f, FLOOR)),
                    listOf(hip, P(69f, 86f), P(84f, 87f))
                )
            ),
            arrows = listOf(P(12f, 77f) to P(4f, 77f), P(80f, 77f) to P(90f, 77f))
        )
    }

    private fun reclinedFigureFour(): Figure {
        val neck = P(30f, 85f)
        val shoulder = P(33f, 85.1f)
        val hip = P(56f, 86f)
        val s = listOf(neck, shoulder, hip)
        return Figure(
            listOf(
                Body(
                    P(24f, 84f), s,
                    listOf(shoulder, P(40f, 77f), P(49f, 73f)),
                    listOf(shoulder, P(40f, 78.5f), P(48.5f, 75f)),
                    listOf(hip, P(50f, 70f), P(64f, 67f)),
                    listOf(hip, P(69f, 73f), P(52f, 71f))
                )
            )
        )
    }

    private fun kneesToChest(): Figure {
        val neck = P(30f, 85f)
        val shoulder = P(33f, 85.1f)
        val hip = P(56f, 86f)
        val s = listOf(neck, shoulder, hip)
        return Figure(
            listOf(
                Body(
                    P(24f, 84f), s,
                    listOf(shoulder, P(40f, 76f), P(50f, 69f)),
                    listOf(shoulder, P(41.5f, 77f), P(51.5f, 71f)),
                    listOf(hip, P(48f, 70f), P(62f, 66f)),
                    listOf(hip, P(50f, 71f), P(64f, 68f))
                )
            )
        )
    }

    private fun reclinedTwist(): Figure {
        val shoulder = P(28f, 50f)
        val hip = P(51f, 50f)
        val s = spine(hip, shoulder, neckAngle = 180f)
        val mat = listOf(P(8f, 22f), P(92f, 22f), P(92f, 78f), P(8f, 78f), P(8f, 22f))
        return Figure(
            listOf(
                body(
                    s, -150f,
                    listOf(shoulder, P(28f, 38f), P(28f, 26f)),
                    listOf(shoulder, P(28f, 62f), P(28f, 74f)),
                    listOf(hip, P(55f, 64.5f), P(70f, 67f)),
                    listOf(hip, P(58f, 63f), P(72.5f, 65f))
                )
            ),
            props = listOf(mat),
            ground = null
        )
    }

    private fun lyingStill(): Figure {
        val shoulder = P(28f, 85.5f)
        val hip = P(51f, 85.5f)
        val s = spine(hip, shoulder, neckAngle = 180f)
        return Figure(
            listOf(
                body(
                    s, -160f,
                    listOf(shoulder, P(39.5f, 88f), P(51f, FLOOR)),
                    listOf(shoulder, P(39.5f, 87f), P(51f, 87.5f)),
                    listOf(hip, P(66f, 87.5f), P(81f, FLOOR)),
                    listOf(hip, P(66f, 86.5f), P(81f, 87.5f))
                )
            )
        )
    }

    private fun neckRotation(): Figure {
        val path = arc(50f, 27.5f, 10f, -130f, -40f, 10)
        return Figure(
            listOf(standingFront(headAngle = -90f)),
            props = listOf(path.dropLast(1), listOf(P(55f, 28f), P(58f, 28.8f))),
            arrows = listOf(path[path.size - 2] to path.last())
        )
    }

    private fun lyingHamstring(): Figure {
        val neck = P(30f, 85f)
        val shoulder = P(33f, 85.1f)
        val hip = P(56f, 86f)
        return Figure(
            listOf(
                Body(
                    P(24f, 84f), listOf(neck, shoulder, hip),
                    listOf(shoulder, P(43f, 78.5f), P(53f, 73f)),
                    listOf(shoulder, P(44f, 80f), P(54.5f, 75f)),
                    listOf(hip, P(54f, 71f), P(52f, 56f)),
                    listOf(hip, P(67f, 75f), P(74f, FLOOR))
                )
            )
        )
    }

    private fun downwardDog(): Figure {
        val hip = P(52f, 58f)
        val shoulder = P(31.5f, 74f)
        val s = spine(hip, shoulder, neckAngle = 142f)
        return Figure(
            listOf(
                body(
                    s, 100f,
                    listOf(shoulder, P(22f, 81.3f), P(12.5f, FLOOR)),
                    listOf(shoulder, P(23.3f, 81.8f), P(14.3f, FLOOR)),
                    listOf(hip, P(58.5f, 73.3f), P(65f, FLOOR)),
                    listOf(hip, P(60f, 73.3f), P(66.5f, FLOOR))
                )
            )
        )
    }

    private fun cobra(): Figure {
        val hip = P(40f, 86.5f)
        val shoulder = P(60f, 70f)
        val s = spine(hip, P(51f, 82f), shoulder, neckAngle = -55f)
        return Figure(
            listOf(
                body(
                    s, -55f,
                    listOf(shoulder, P(58.5f, 79.5f), P(62f, FLOOR)),
                    listOf(shoulder, P(60f, 79.5f), P(63.5f, FLOOR)),
                    listOf(hip, P(25f, 87.5f), P(10f, FLOOR)),
                    listOf(hip, P(25f, 86f), P(10f, 87f))
                )
            )
        )
    }

    private fun butterfly(): Figure {
        val hip = P(50f, 80.5f)
        val shoulder = P(50f, 57.5f)
        val s = spine(hip, shoulder, neckAngle = -90f)
        return Figure(
            listOf(
                body(
                    s, -90f,
                    listOf(shoulder, P(44f, 58.5f), P(41f, 70.5f), P(48f, 83.5f)),
                    listOf(shoulder, P(56f, 58.5f), P(59f, 70.5f), P(52f, 83.5f)),
                    listOf(hip, P(46f, 80.5f), P(33f, 85f), P(48.5f, 87f)),
                    listOf(hip, P(54f, 80.5f), P(67f, 85f), P(51.5f, 87f))
                )
            )
        )
    }

    private fun legsUpWall(): Figure {
        val shoulder = P(43f, 86f)
        val hip = P(66f, 86f)
        val s = spine(hip, shoulder, neckAngle = 180f)
        return Figure(
            listOf(
                body(
                    s, -160f,
                    listOf(shoulder, P(54f, 88f), P(64f, FLOOR)),
                    listOf(shoulder, P(54f, 87f), P(64f, 87.5f)),
                    listOf(hip, P(69f, 71f), P(71f, 56f)),
                    listOf(hip, P(67.5f, 71f), P(69.5f, 56f))
                )
            ),
            props = listOf(listOf(P(75.5f, 38f), P(75.5f, 90f)))
        )
    }

    private fun standingReach(): Figure = Figure(
        listOf(
            standingFront(
                headAngle = -90f,
                armA = armFrom(STAND_SHOULDER, RIGHT_SHOULDER, P(40f, 14.5f), P(38f, 26f)),
                armB = armFrom(STAND_SHOULDER, LEFT_SHOULDER, P(60f, 14.5f), P(62f, 26f))
            )
        )
    )
}
