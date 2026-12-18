package app.stretchosaur.figure

data class P(val x: Float, val y: Float)

data class Body(
    val head: P,
    val spine: List<P>,
    val armA: List<P>,
    val armB: List<P>,
    val legA: List<P>,
    val legB: List<P>
)

data class Figure(
    val bodies: List<Body>,
    val props: List<List<P>> = emptyList(),
    val arrows: List<Pair<P, P>> = emptyList(),
    val ground: Float? = 90f
)

const val HEAD_RADIUS = 5f
