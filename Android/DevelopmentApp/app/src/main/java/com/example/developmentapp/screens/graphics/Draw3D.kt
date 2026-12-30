package com.example.developmentapp.screens.graphics

import android.graphics.Bitmap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import kotlin.math.PI
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/** Maps 3D points to figure units: matrix, perspective division, viewport. */
class View3(private val mvp: M4, private val cx: Float, private val cy: Float, private val half: Float) {
    operator fun invoke(p: V3): Pair<Float, Float> { val n = (mvp * V4(p.x, p.y, p.z, 1f)).divided(); return cx + n.x * half to cy - n.y * half }
    fun depth(p: V3) = (mvp * V4(p.x, p.y, p.z, 1f)).divided().z
}

fun Color.shaded(f: Float) = Color(red * f, green * f, blue * f, alpha)

/** Flat-shaded faces, far ones first (painter's algorithm). Back faces are left out. */
fun Fig.solid(faces: List<List<V3>>, view: View3, color: (Int) -> Color, light: V3 = V3(.4f, .8f, .6f), outline: Color? = null) {
    val l = light.normalized()
    faces.indices.map { i -> Triple(i, faces[i].map { view(it) }, faces[i].map { view.depth(it) }.average()) }.sortedByDescending { it.third }.forEach { (i, q, _) ->
        val e = edge(q[0].first, q[0].second, q[1].first, q[1].second, q[2].first, q[2].second)
        if (e < 0) {
            val f = faces[i]; val n = ((f[1] - f[0]) cross (f[2] - f[0])).normalized()
            poly(q, color(i).shaded(.3f + .7f * max(0f, n dot l)))
            if (outline != null) poly(q, outline, 1f)
        }
    }
}

fun Fig.wire(edges: List<Pair<V3, V3>>, view: View3, c: Color, w: Float = 1.4f) =
    edges.forEach { (a, b) -> val p = view(a); val q = view(b); line(p.first, p.second, q.first, q.second, c, w) }

fun Fig.arrow3(a: V3, b: V3, view: View3, c: Color, w: Float = 1.5f) { val p = view(a); val q = view(b); arrow(p.first, p.second, q.first, q.second, c, w) }

fun cubeFaces(m: M4 = M4.identity) = Cube.faces.map { f -> f.map { m.point(Cube.corners[it]) } }
fun cubeEdges(m: M4 = M4.identity) = Cube.edges.map { (a, b) -> m.point(Cube.corners[a]) to m.point(Cube.corners[b]) }

class Vtx(val clip: V4, val world: V3, val normal: V3, val u: Float, val v: Float)
class Frag(val x: Int, val y: Int, val depth: Float, val world: V3, val normal: V3, val u: Float, val v: Float)

/** A small software rasterizer with a depth buffer: the pipeline of Lesson 6 without a GPU. */
class SoftRaster(val w: Int, val h: Int, clear: Int = 0) {
    val color = IntArray(w * h) { clear }
    val depth = FloatArray(w * h) { 1f }

    fun triangle(a: Vtx, b: Vtx, c: Vtx, cull: Boolean = true, shader: (Frag) -> Int) {
        if (a.clip.w <= 0 || b.clip.w <= 0 || c.clip.w <= 0) return
        fun scr(v: Vtx): V3 { val n = v.clip.divided(); return V3((n.x + 1) * w / 2, (1 - n.y) * h / 2, n.z) }
        val p = scr(a); val q = scr(b); val r = scr(c)
        if (cull && edge(p.x, p.y, q.x, q.y, r.x, r.y) >= 0) return
        val (x0, x1) = minMax3(p.x, q.x, r.x); val (y0, y1) = minMax3(p.y, q.y, r.y)
        for (y in max(0, floor(y0).toInt())..min(h - 1, ceil(y1).toInt())) for (x in max(0, floor(x0).toInt())..min(w - 1, ceil(x1).toInt())) {
            val k = barycentric(p, q, r, x + .5f, y + .5f) ?: continue
            val z = p.z * k.x + q.z * k.y + r.z * k.z
            if (z < 0 || z >= depth[y * w + x]) continue
            // perspective-correct weights
            val ia = k.x / a.clip.w; val ib = k.y / b.clip.w; val ic = k.z / c.clip.w; val s = 1 / (ia + ib + ic)
            val wa = ia * s; val wb = ib * s; val wc = ic * s
            val out = shader(Frag(x, y, z, a.world * wa + b.world * wb + c.world * wc, a.normal * wa + b.normal * wb + c.normal * wc,
                a.u * wa + b.u * wb + c.u * wc, a.v * wa + b.v * wb + c.v * wc))
            if (out ushr 24 != 0) { color[y * w + x] = out; depth[y * w + x] = z }
        }
    }

    /** A flat polygon with one normal and texture coordinates for four corners. */
    fun quad(vp: M4, p: List<V3>, uv: List<Pair<Float, Float>> = listOf(0f to 1f, 1f to 1f, 1f to 0f, 0f to 0f), cull: Boolean = true, shader: (Frag) -> Int) {
        val n = ((p[1] - p[0]) cross (p[2] - p[0])).normalized()
        val v = p.indices.map { Vtx(vp * V4(p[it].x, p[it].y, p[it].z, 1f), p[it], n, uv[it].first, uv[it].second) }
        triangle(v[0], v[1], v[2], cull, shader); triangle(v[0], v[2], v[3], cull, shader)
    }

    fun image(): ImageBitmap = Bitmap.createBitmap(color, w, h, Bitmap.Config.ARGB_8888).asImageBitmap()
    fun depthImage(lo: Float, hi: Float): ImageBitmap = Bitmap.createBitmap(IntArray(w * h) { val d = depth[it]; if (d >= 1f) 0xFF101010.toInt() else { val g = 1 - sat((d - lo) / (hi - lo)) * .85f; argb(V3(g, g, g)) } }, w, h, Bitmap.Config.ARGB_8888).asImageBitmap()
}

/** Triangles of a sphere, counter-clockwise from the outside. For a unit sphere, the position is also the normal. */
fun sphereTriangles(rings: Int, segments: Int): List<List<V3>> {
    fun p(r: Int, s: Int): V3 { val t = PI.toFloat() * r / rings; val a = 2 * PI.toFloat() * s / segments; return V3(sin(t) * cos(a), cos(t), sin(t) * sin(a)) }
    val out = ArrayList<List<V3>>()
    for (r in 0 until rings) for (s in 0 until segments) {
        val a = p(r, s); val b = p(r + 1, s); val c = p(r + 1, s + 1); val d = p(r, s + 1)
        if (r < rings - 1) out += listOf(a, c, b)
        if (r > 0) out += listOf(a, d, c)
    }
    return out
}
