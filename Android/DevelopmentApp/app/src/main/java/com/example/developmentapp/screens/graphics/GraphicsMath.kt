package com.example.developmentapp.screens.graphics

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

/*
 * The algorithms behind the course illustrations. The figures use the same code that the
 * lessons describe. No Android classes here, so everything can be unit tested.
 * Matrices are written for column vectors: v' = M * v, and (A * B) applies B first.
 */

data class V3(val x: Float, val y: Float, val z: Float) {
    operator fun plus(o: V3) = V3(x + o.x, y + o.y, z + o.z)
    operator fun minus(o: V3) = V3(x - o.x, y - o.y, z - o.z)
    operator fun times(s: Float) = V3(x * s, y * s, z * s)
    operator fun times(o: V3) = V3(x * o.x, y * o.y, z * o.z)
    operator fun unaryMinus() = V3(-x, -y, -z)
    infix fun dot(o: V3) = x * o.x + y * o.y + z * o.z
    infix fun cross(o: V3) = V3(y * o.z - z * o.y, z * o.x - x * o.z, x * o.y - y * o.x)
    val length get() = sqrt(this dot this)
    fun normalized(): V3 { val l = length; return if (l < 1e-8f) this else this * (1f / l) }
}

fun reflect(d: V3, n: V3) = d - n * (2f * (d dot n))

data class V4(val x: Float, val y: Float, val z: Float, val w: Float) {
    /** The perspective division: clip space to normalized device coordinates. */
    fun divided() = V3(x / w, y / w, z / w)
}

class M4(val m: FloatArray) {
    operator fun get(r: Int, c: Int) = m[r * 4 + c]
    operator fun times(o: M4) = M4(FloatArray(16) { i ->
        val r = i / 4; val c = i % 4
        (0..3).fold(0f) { a, k -> a + this[r, k] * o[k, c] }
    })
    operator fun times(v: V4) = V4(
        m[0] * v.x + m[1] * v.y + m[2] * v.z + m[3] * v.w,
        m[4] * v.x + m[5] * v.y + m[6] * v.z + m[7] * v.w,
        m[8] * v.x + m[9] * v.y + m[10] * v.z + m[11] * v.w,
        m[12] * v.x + m[13] * v.y + m[14] * v.z + m[15] * v.w
    )
    fun point(p: V3): V3 { val r = this * V4(p.x, p.y, p.z, 1f); return V3(r.x, r.y, r.z) }
    fun dir(p: V3): V3 { val r = this * V4(p.x, p.y, p.z, 0f); return V3(r.x, r.y, r.z) }

    companion object {
        fun of(vararg v: Float) = M4(v)
        val identity = of(1f, 0f, 0f, 0f, 0f, 1f, 0f, 0f, 0f, 0f, 1f, 0f, 0f, 0f, 0f, 1f)
        fun translate(x: Float, y: Float, z: Float = 0f) =
            of(1f, 0f, 0f, x, 0f, 1f, 0f, y, 0f, 0f, 1f, z, 0f, 0f, 0f, 1f)
        fun scale(x: Float, y: Float, z: Float = 1f) =
            of(x, 0f, 0f, 0f, 0f, y, 0f, 0f, 0f, 0f, z, 0f, 0f, 0f, 0f, 1f)
        fun rotX(a: Float): M4 { val c = cos(a); val s = sin(a)
            return of(1f, 0f, 0f, 0f, 0f, c, -s, 0f, 0f, s, c, 0f, 0f, 0f, 0f, 1f) }
        fun rotY(a: Float): M4 { val c = cos(a); val s = sin(a)
            return of(c, 0f, s, 0f, 0f, 1f, 0f, 0f, -s, 0f, c, 0f, 0f, 0f, 0f, 1f) }
        fun rotZ(a: Float): M4 { val c = cos(a); val s = sin(a)
            return of(c, -s, 0f, 0f, s, c, 0f, 0f, 0f, 0f, 1f, 0f, 0f, 0f, 0f, 1f) }
        /** Right-handed view space: the camera looks along -z. */
        fun lookAt(eye: V3, target: V3, up: V3 = V3(0f, 1f, 0f)): M4 {
            val f = (target - eye).normalized()
            val r = (f cross up).normalized()
            val u = r cross f
            return of(r.x, r.y, r.z, -(r dot eye), u.x, u.y, u.z, -(u dot eye),
                -f.x, -f.y, -f.z, f dot eye, 0f, 0f, 0f, 1f)
        }
        /** Direct3D-style depth: near = 0, far = 1. */
        fun perspective(fovY: Float, aspect: Float, near: Float, far: Float): M4 {
            val f = 1f / tan(fovY / 2)
            return of(f / aspect, 0f, 0f, 0f, 0f, f, 0f, 0f,
                0f, 0f, far / (near - far), near * far / (near - far), 0f, 0f, -1f, 0f)
        }
        fun ortho(halfHeight: Float, aspect: Float, near: Float, far: Float) = of(
            1f / (halfHeight * aspect), 0f, 0f, 0f, 0f, 1f / halfHeight, 0f, 0f,
            0f, 0f, 1f / (near - far), near / (near - far), 0f, 0f, 0f, 1f)
    }
}

data class Quat(val w: Float, val x: Float, val y: Float, val z: Float) {
    operator fun times(q: Quat) = Quat(
        w * q.w - x * q.x - y * q.y - z * q.z,
        w * q.x + x * q.w + y * q.z - z * q.y,
        w * q.y - x * q.z + y * q.w + z * q.x,
        w * q.z + x * q.y - y * q.x + z * q.w)
    fun conjugate() = Quat(w, -x, -y, -z)
    fun rotate(v: V3): V3 { val r = this * Quat(0f, v.x, v.y, v.z) * conjugate(); return V3(r.x, r.y, r.z) }
    infix fun dot(q: Quat) = w * q.w + x * q.x + y * q.y + z * q.z

    companion object {
        fun axisAngle(axis: V3, a: Float): Quat {
            val n = axis.normalized(); val s = sin(a / 2)
            return Quat(cos(a / 2), n.x * s, n.y * s, n.z * s)
        }
        fun slerp(a: Quat, b0: Quat, t: Float): Quat {
            var b = b0; var d = a dot b
            if (d < 0) { b = Quat(-b.w, -b.x, -b.y, -b.z); d = -d }
            if (d > 0.9995f) return mix(a, b, 1 - t, t)
            val th = acos(d)
            return mix(a, b, sin((1 - t) * th) / sin(th), sin(t * th) / sin(th))
        }
        private fun mix(a: Quat, b: Quat, p: Float, q: Float): Quat {
            val r = Quat(a.w * p + b.w * q, a.x * p + b.x * q, a.y * p + b.y * q, a.z * p + b.z * q)
            val l = 1f / sqrt(r dot r)
            return Quat(r.w * l, r.x * l, r.y * l, r.z * l)
        }
    }
}

fun lerp(a: Float, b: Float, t: Float) = a + (b - a) * t
fun lerp(a: V3, b: V3, t: Float) = a + (b - a) * t
fun rad(deg: Float) = deg * PI.toFloat() / 180f
fun sat(v: Float) = v.coerceIn(0f, 1f)
fun smooth(t: Float) = t * t * (3 - 2 * t)

/** Bresenham's line for all directions, integers only. */
fun bresenham(x0: Int, y0: Int, x1: Int, y1: Int): List<Pair<Int, Int>> {
    val dx = abs(x1 - x0); val sx = if (x0 < x1) 1 else -1
    val dy = -abs(y1 - y0); val sy = if (y0 < y1) 1 else -1
    var err = dx + dy; var x = x0; var y = y0
    val out = ArrayList<Pair<Int, Int>>()
    while (true) {
        out += x to y
        if (x == x1 && y == y1) return out
        val e2 = 2 * err
        if (e2 >= dy) { err += dy; x += sx }
        if (e2 <= dx) { err += dx; y += sy }
    }
}

/** Midpoint circle: one eighth is computed, the rest is mirrored. */
fun midpointCircle(cx: Int, cy: Int, r: Int): Set<Pair<Int, Int>> {
    val out = LinkedHashSet<Pair<Int, Int>>()
    var x = r; var y = 0; var d = 1 - r
    while (y <= x) {
        for ((a, b) in listOf(x to y, y to x)) for (sx in listOf(1, -1)) for (sy in listOf(1, -1))
            out += (cx + sx * a) to (cy + sy * b)
        y++
        if (d < 0) d += 2 * y + 1 else { x--; d += 2 * (y - x) + 1 }
    }
    return out
}

/** Twice the signed area of a, b, p. The sign tells the side of the edge a-b. */
fun edge(ax: Float, ay: Float, bx: Float, by: Float, px: Float, py: Float) =
    (bx - ax) * (py - ay) - (by - ay) * (px - ax)

/** Barycentric weights of p in the triangle, or null when p is outside. Works for both windings. */
fun barycentric(a: V3, b: V3, c: V3, px: Float, py: Float): V3? {
    val area = edge(a.x, a.y, b.x, b.y, c.x, c.y)
    if (abs(area) < 1e-6f) return null
    val u = edge(b.x, b.y, c.x, c.y, px, py) / area
    val v = edge(c.x, c.y, a.x, a.y, px, py) / area
    val w = edge(a.x, a.y, b.x, b.y, px, py) / area
    return if (u >= 0 && v >= 0 && w >= 0) V3(u, v, w) else null
}

fun hash(x: Int, y: Int, s: Int = 0): Float {
    var h = x * 374761393 + y * 668265263 + s * 1442695041
    h = (h xor (h ushr 13)) * 1274126177
    return ((h xor (h ushr 16)) and 0xFFFFFF) / 16777216f
}

fun argb(c: V3, a: Float = 1f): Int {
    fun b(v: Float) = (sat(v) * 255f + 0.5f).toInt()
    return (b(a) shl 24) or (b(c.x) shl 16) or (b(c.y) shl 8) or b(c.z)
}
fun gamma(c: V3) = V3(max(c.x, 0f).pow(1 / 2.2f), max(c.y, 0f).pow(1 / 2.2f), max(c.z, 0f).pow(1 / 2.2f))

/** Ambient + Lambert diffuse + Blinn-Phong or Phong specular. n, l and v are unit vectors. */
fun shade(n: V3, l: V3, v: V3, base: V3, ambient: Float, diffuse: Float, specular: Float,
          shininess: Float, blinn: Boolean = true): V3 {
    val nl = max(0f, n dot l)
    val s = if (nl <= 0f) 0f
        else if (blinn) max(0f, n dot (l + v).normalized()).pow(shininess)
        else max(0f, reflect(-l, n) dot v).pow(shininess)
    return base * (ambient + diffuse * nl) + V3(1f, 1f, 1f) * (specular * s)
}

/** Distance along the ray (unit direction) to the sphere, or null. */
fun raySphere(o: V3, d: V3, c: V3, r: Float): Float? {
    val oc = o - c; val b = oc dot d; val disc = b * b - ((oc dot oc) - r * r)
    if (disc < 0) return null
    val s = sqrt(disc)
    return if (-b - s > 1e-3f) -b - s else if (-b + s > 1e-3f) -b + s else null
}

/** The unit cube: 8 corners, 12 edges, 6 faces that are counter-clockwise from the outside. */
object Cube {
    val corners = listOf(V3(-1f, -1f, -1f), V3(1f, -1f, -1f), V3(1f, 1f, -1f), V3(-1f, 1f, -1f),
        V3(-1f, -1f, 1f), V3(1f, -1f, 1f), V3(1f, 1f, 1f), V3(-1f, 1f, 1f))
    val edges = listOf(0 to 1, 1 to 2, 2 to 3, 3 to 0, 4 to 5, 5 to 6, 6 to 7, 7 to 4, 0 to 4, 1 to 5, 2 to 6, 3 to 7)
    val faces = listOf(listOf(4, 5, 6, 7), listOf(1, 0, 3, 2), listOf(5, 1, 2, 6),
        listOf(0, 4, 7, 3), listOf(7, 6, 2, 3), listOf(0, 1, 5, 4))
}

/** Two-bone inverse kinematics: elbow and hand positions for a target. */
fun twoBoneIk(sx: Float, sy: Float, l1: Float, l2: Float, tx: Float, ty: Float): FloatArray {
    val dx = tx - sx; val dy = ty - sy
    val dist = sqrt(dx * dx + dy * dy).coerceIn(abs(l1 - l2) + 0.01f, l1 + l2 - 0.01f)
    val base = kotlin.math.atan2(dy, dx)
    val a = acos(((l1 * l1 + dist * dist - l2 * l2) / (2 * l1 * dist)).coerceIn(-1f, 1f))
    val ex = sx + l1 * cos(base - a); val ey = sy + l1 * sin(base - a)
    return floatArrayOf(ex, ey, sx + dist * cos(base), sy + dist * sin(base))
}

/** Verlet cloth: positions and previous positions, plus distance constraints. */
class Cloth(val cols: Int, val rows: Int, val gap: Float, ox: Float, oy: Float) {
    val x = FloatArray(cols * rows) { ox + (it % cols) * gap }
    val y = FloatArray(cols * rows) { oy + (it / cols) * gap }
    private val px = x.copyOf(); private val py = y.copyOf()
    private fun pinned(i: Int) = i < cols && (i % 4 == 0 || i == cols - 1)
    fun step(wind: Float, iterations: Int = 8) {
        for (i in x.indices) if (!pinned(i)) {
            val nx = x[i] + (x[i] - px[i]) * 0.985f + wind * (0.6f + 0.4f * hash(i, 3))
            val ny = y[i] + (y[i] - py[i]) * 0.985f + 0.12f
            px[i] = x[i]; py[i] = y[i]; x[i] = nx; y[i] = ny
        }
        repeat(iterations) {
            for (r in 0 until rows) for (c in 0 until cols) {
                val i = r * cols + c
                if (c + 1 < cols) fix(i, i + 1)
                if (r + 1 < rows) fix(i, i + cols)
            }
        }
    }
    private fun fix(a: Int, b: Int) {
        val dx = x[b] - x[a]; val dy = y[b] - y[a]
        val d = max(1e-4f, sqrt(dx * dx + dy * dy)); val k = (d - gap) / d
        val pa = pinned(a); val pb = pinned(b)
        if (pa && pb) return
        val fa = if (pa) 0f else if (pb) 1f else 0.5f
        x[a] += dx * k * fa; y[a] += dy * k * fa
        x[b] -= dx * k * (1 - fa); y[b] -= dy * k * (1 - fa)
    }
    fun maxStretch(): Float {
        var m = 0f
        for (r in 0 until rows) for (c in 0 until cols - 1) {
            val i = r * cols + c
            m = max(m, sqrt((x[i + 1] - x[i]).pow(2) + (y[i + 1] - y[i]).pow(2)) / gap)
        }
        return m
    }
}

/** ACES-style filmic curve (Narkowicz fit) and Reinhard, for the tone mapping figures. */
fun aces(x: Float) = sat(x * (2.51f * x + 0.03f) / (x * (2.43f * x + 0.59f) + 0.14f))
fun reinhard(x: Float) = x / (1 + x)

fun minMax3(a: Float, b: Float, c: Float) = min(a, min(b, c)) to max(a, max(b, c))
