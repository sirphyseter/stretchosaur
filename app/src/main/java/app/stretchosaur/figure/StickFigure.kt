package app.stretchosaur.figure

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.min
import kotlin.math.sin

private const val BODY_STROKE = 3f
private const val DETAIL_STROKE = 1.8f
private const val GROUND_STROKE = 1.2f
private const val ARROW_HEAD = 3.5f
private const val ARROW_HEAD_ANGLE = 2.5f

@Composable
fun StickFigure(figure: Figure, modifier: Modifier = Modifier) {
    val bodyColor = MaterialTheme.colorScheme.onSurface
    val detailColor = MaterialTheme.colorScheme.onSurfaceVariant
    val groundColor = MaterialTheme.colorScheme.outlineVariant
    Canvas(modifier = modifier.aspectRatio(1f)) {
        val unit = min(size.width, size.height) / 100f
        val origin = Offset((size.width - 100f * unit) / 2f, (size.height - 100f * unit) / 2f)
        fun at(p: P) = Offset(origin.x + p.x * unit, origin.y + p.y * unit)

        figure.ground?.let { y ->
            line(listOf(P(4f, y), P(96f, y)), ::at, groundColor, GROUND_STROKE * unit)
        }
        figure.props.forEach { line(it, ::at, detailColor, DETAIL_STROKE * unit) }
        figure.arrows.forEach { (from, to) ->
            val angle = atan2(to.y - from.y, to.x - from.x)
            line(listOf(from, to), ::at, detailColor, DETAIL_STROKE * unit)
            listOf(angle + ARROW_HEAD_ANGLE, angle - ARROW_HEAD_ANGLE).forEach { a ->
                val tip = P(to.x + ARROW_HEAD * cos(a), to.y + ARROW_HEAD * sin(a))
                line(listOf(to, tip), ::at, detailColor, DETAIL_STROKE * unit)
            }
        }
        figure.bodies.forEach { body ->
            val neck = body.spine.first()
            val gap = hypot(neck.x - body.head.x, neck.y - body.head.y)
            val chin = P(
                body.head.x + (neck.x - body.head.x) / gap * HEAD_RADIUS,
                body.head.y + (neck.y - body.head.y) / gap * HEAD_RADIUS
            )
            listOf(body.legB, body.armB, body.spine, listOf(neck, chin), body.legA, body.armA).forEach {
                line(it, ::at, bodyColor, BODY_STROKE * unit)
            }
            drawCircle(
                color = bodyColor,
                radius = HEAD_RADIUS * unit,
                center = at(body.head),
                style = Stroke(width = BODY_STROKE * unit)
            )
        }
    }
}

private fun DrawScope.line(points: List<P>, at: (P) -> Offset, color: Color, width: Float) {
    if (points.size < 2) return
    val path = Path()
    val first = at(points.first())
    path.moveTo(first.x, first.y)
    points.drop(1).forEach {
        val o = at(it)
        path.lineTo(o.x, o.y)
    }
    drawPath(path, color, style = Stroke(width = width, cap = StrokeCap.Round, join = StrokeJoin.Round))
}
