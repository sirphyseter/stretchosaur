package app.stretchosaur

import app.stretchosaur.figure.Body
import app.stretchosaur.figure.Figures
import app.stretchosaur.figure.P
import app.stretchosaur.figure.HEAD_RADIUS
import app.stretchosaur.model.PoseId
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.hypot

class FiguresTest {

    private fun length(line: List<P>): Float =
        line.zipWithNext { a, b -> hypot(b.x - a.x, b.y - a.y) }.sum()

    private fun reach(limb: List<P>): List<P> = if (limb.size == 4) limb.drop(1) else limb

    private fun limbs(body: Body) = listOf(body.armA, body.armB, body.legA, body.legB)

    private fun allPoints(id: PoseId): List<P> {
        val figure = Figures.of(id)
        val bodyPoints = figure.bodies.flatMap { body ->
            listOf(
                P(body.head.x - HEAD_RADIUS, body.head.y - HEAD_RADIUS),
                P(body.head.x + HEAD_RADIUS, body.head.y + HEAD_RADIUS)
            ) + body.spine + limbs(body).flatten()
        }
        return bodyPoints + figure.props.flatten() + figure.arrows.flatMap { listOf(it.first, it.second) }
    }

    @Test
    fun every_pose_has_a_figure_with_at_least_one_body() {
        PoseId.values().forEach { id ->
            assertTrue("$id has no body", Figures.of(id).bodies.isNotEmpty())
        }
    }

    @Test
    fun all_points_are_inside_the_box() {
        PoseId.values().forEach { id ->
            allPoints(id).forEach { p ->
                assertTrue("$id point $p outside the box", p.x in 3f..97f && p.y in 3f..97f)
            }
        }
    }

    @Test
    fun limb_lengths_are_consistent() {
        PoseId.values().forEach { id ->
            Figures.of(id).bodies.forEach { body ->
                assertTrue("$id spine too long", length(body.spine) <= 32f)
                assertTrue("$id spine too short", length(body.spine) >= 8f)
                listOf(body.armA, body.armB).forEach { arm ->
                    assertTrue("$id arm has ${arm.size} points", arm.size in 2..4)
                    assertTrue("$id arm too long: ${length(reach(arm))}", length(reach(arm)) <= 29f)
                    assertTrue("$id arm too short: ${length(reach(arm))}", length(reach(arm)) >= 8f)
                }
                listOf(body.legA, body.legB).forEach { leg ->
                    assertTrue("$id leg has ${leg.size} points", leg.size in 2..4)
                    assertTrue("$id leg too long: ${length(reach(leg))}", length(reach(leg)) <= 36f)
                    assertTrue("$id leg too short: ${length(reach(leg))}", length(reach(leg)) >= 8f)
                }
            }
        }
    }

    @Test
    fun shoulder_and_hip_points_stay_close_to_the_spine() {
        PoseId.values().forEach { id ->
            Figures.of(id).bodies.forEach { body ->
                limbs(body).filter { it.size == 4 }.forEach { limb ->
                    assertTrue("$id joint too far from the spine", length(limb.take(2)) <= 7f)
                }
            }
        }
    }

    @Test
    fun limbs_start_on_the_spine() {
        PoseId.values().forEach { id ->
            Figures.of(id).bodies.forEach { body ->
                limbs(body).forEach { limb ->
                    assertTrue("$id limb does not start on the spine", limb.first() in body.spine)
                }
            }
        }
    }

    @Test
    fun head_sits_on_the_neck() {
        PoseId.values().forEach { id ->
            Figures.of(id).bodies.forEach { body ->
                val neck = body.spine.first()
                val gap = hypot(body.head.x - neck.x, body.head.y - neck.y)
                assertTrue("$id head is $gap away from the neck", gap in HEAD_RADIUS..HEAD_RADIUS + 3f)
            }
        }
    }

    @Test
    fun nothing_drawn_below_the_ground_line() {
        PoseId.values().forEach { id ->
            val ground = Figures.of(id).ground ?: return@forEach
            allPoints(id).forEach { p ->
                assertTrue("$id point $p below the ground at $ground", p.y <= ground + 0.01f)
            }
        }
    }
}
