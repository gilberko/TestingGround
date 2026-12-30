package com.example.developmentapp.screens.graphics

import android.graphics.Bitmap
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/** One palette for all figures of the course. */
object Pal {
    val green = Color(0xFF00FF41)
    val white = Color(0xFFE8E8E8)
    val gray = Color(0xFF8A8A8A)
    val dim = Color(0xFF3A3A3A)
    val panel = Color(0xFF101418)
    val red = Color(0xFFFF5C5C)
    val blue = Color(0xFF4FA8FF)
    val yellow = Color(0xFFFFD54A)
    val orange = Color(0xFFFF9F43)
    val purple = Color(0xFFC08CFF)
    val cyan = Color(0xFF4DE1E1)
}

enum class At { Left, Center, Right }

/**
 * Drawing in figure units: every figure is 320 units wide, whatever the screen size.
 * Text is measured in the same units, so labels keep their place next to the drawing.
 */
class Fig(val d: DrawScope, private val tm: TextMeasurer, val s: Float, val h: Float) {
    private fun o(x: Float, y: Float) = Offset(x * s, y * s)
    private fun dash(on: Boolean) = if (on) PathEffect.dashPathEffect(floatArrayOf(4 * s, 3 * s)) else null

    fun line(x1: Number, y1: Number, x2: Number, y2: Number, c: Color = Pal.white, w: Number = 1.5f, dashed: Boolean = false) =
        d.drawLine(c, o(x1.toFloat(), y1.toFloat()), o(x2.toFloat(), y2.toFloat()), w.toFloat() * s,
            if (dashed) StrokeCap.Butt else StrokeCap.Round, dash(dashed))

    fun arrow(x1: Number, y1: Number, x2: Number, y2: Number, c: Color = Pal.white, w: Number = 1.5f, dashed: Boolean = false) {
        line(x1, y1, x2, y2, c, w, dashed)
        val a = atan2(y2.toFloat() - y1.toFloat(), x2.toFloat() - x1.toFloat())
        val n = 4f + w.toFloat() * 1.6f
        for (k in listOf(2.6f, -2.6f)) line(x2, y2, x2.toFloat() + n * cos(a + k), y2.toFloat() + n * sin(a + k), c, w)
    }

    fun rect(x: Number, y: Number, w: Number, h: Number, c: Color, stroke: Float = 0f, r: Float = 0f, dashed: Boolean = false) =
        d.drawRoundRect(c, o(x.toFloat(), y.toFloat()), Size(w.toFloat() * s, h.toFloat() * s), CornerRadius(r * s),
            if (stroke > 0) Stroke(stroke * s, pathEffect = dash(dashed)) else Fill)

    fun gradient(x: Number, y: Number, w: Number, h: Number, a: Color, b: Color, vertical: Boolean = true) {
        val p = o(x.toFloat(), y.toFloat()); val z = Size(w.toFloat() * s, h.toFloat() * s)
        d.drawRect(if (vertical) Brush.verticalGradient(listOf(a, b), p.y, p.y + z.height)
            else Brush.horizontalGradient(listOf(a, b), p.x, p.x + z.width), p, z)
    }

    fun circle(x: Number, y: Number, r: Number, c: Color, stroke: Float = 0f) =
        d.drawCircle(c, r.toFloat() * s, o(x.toFloat(), y.toFloat()), style = if (stroke > 0) Stroke(stroke * s) else Fill)

    fun oval(x: Number, y: Number, w: Number, h: Number, c: Color, stroke: Float = 0f) =
        d.drawOval(c, o(x.toFloat(), y.toFloat()), Size(w.toFloat() * s, h.toFloat() * s), style = if (stroke > 0) Stroke(stroke * s) else Fill)

    /** Points as x, y, x, y, ... */
    fun poly(c: Color, vararg p: Number, stroke: Float = 0f, closed: Boolean = true) =
        poly(p.toList().chunked(2).map { it[0].toFloat() to it[1].toFloat() }, c, stroke, closed)

    fun poly(p: List<Pair<Float, Float>>, c: Color, stroke: Float = 0f, closed: Boolean = true) {
        if (p.isEmpty()) return
        val path = Path().apply {
            moveTo(p[0].first * s, p[0].second * s)
            for (i in 1 until p.size) lineTo(p[i].first * s, p[i].second * s)
            if (closed) close()
        }
        d.drawPath(path, c, style = if (stroke > 0) Stroke(stroke * s, join = StrokeJoin.Round, cap = StrokeCap.Round) else Fill)
    }

    fun curve(c: Color, w: Float = 1.5f, n: Int = 60, f: (Float) -> Pair<Float, Float>) =
        poly((0..n).map { f(it / n.toFloat()) }, c, w, closed = false)

    fun image(b: ImageBitmap, x: Number, y: Number, w: Number, h: Number, smooth: Boolean = false) =
        d.drawImage(b, IntOffset.Zero, IntSize(b.width, b.height),
            IntOffset((x.toFloat() * s).roundToInt(), (y.toFloat() * s).roundToInt()),
            IntSize((w.toFloat() * s).roundToInt(), (h.toFloat() * s).roundToInt()),
            filterQuality = if (smooth) FilterQuality.Medium else FilterQuality.None)

    /** x is the left, center or right of the text, y is its vertical middle. Lines are split at \n. */
    fun text(x: Number, y: Number, t: String, c: Color = Pal.white, size: Float = 10f, at: At = At.Center,
             bold: Boolean = false, mono: Boolean = false) {
        val style = with(d) {
            TextStyle(color = c, fontSize = (size * s).toSp(), lineHeight = (size * 1.22f * s).toSp(),
                fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
                fontFamily = if (mono) FontFamily.Monospace else FontFamily.SansSerif,
                textAlign = when (at) { At.Left -> TextAlign.Left; At.Center -> TextAlign.Center; At.Right -> TextAlign.Right })
        }
        val l = tm.measure(t, style, softWrap = false)
        val dx = when (at) { At.Left -> 0f; At.Center -> l.size.width / 2f; At.Right -> l.size.width.toFloat() }
        d.drawText(l, topLeft = Offset(x.toFloat() * s - dx, y.toFloat() * s - l.size.height / 2f))
    }

    fun box(x: Number, y: Number, w: Number, h: Number, label: String, c: Color = Pal.green, size: Float = 10f,
            filled: Boolean = true, dashed: Boolean = false) {
        if (filled) rect(x, y, w, h, c.copy(alpha = 0.16f), r = 4f)
        rect(x, y, w, h, c, 1.2f, 4f, dashed)
        text(x.toFloat() + w.toFloat() / 2, y.toFloat() + h.toFloat() / 2, label, Pal.white, size)
    }

    /** A grid of cells; color returns null for an empty cell. */
    fun cells(x: Number, y: Number, cell: Number, cols: Int, rows: Int, lines: Color? = Pal.dim, color: (Int, Int) -> Color?) {
        val k = cell.toFloat()
        for (r in 0 until rows) for (c in 0 until cols) color(c, r)?.let { rect(x.toFloat() + c * k, y.toFloat() + r * k, k, k, it) }
        if (lines != null) {
            for (c in 0..cols) line(x.toFloat() + c * k, y, x.toFloat() + c * k, y.toFloat() + rows * k, lines, 0.6f)
            for (r in 0..rows) line(x, y.toFloat() + r * k, x.toFloat() + cols * k, y.toFloat() + r * k, lines, 0.6f)
        }
    }

    fun clip(x: Number, y: Number, w: Number, h: Number, body: Fig.() -> Unit) =
        d.clipRect(x.toFloat() * s, y.toFloat() * s, (x.toFloat() + w.toFloat()) * s, (y.toFloat() + h.toFloat()) * s) { body() }
}

/** An image computed pixel by pixel, like a software renderer does. f returns ARGB. */
inline fun pixelImage(w: Int, h: Int, f: (Int, Int) -> Int): ImageBitmap {
    val px = IntArray(w * h)
    for (y in 0 until h) for (x in 0 until w) px[y * w + x] = f(x, y)
    return Bitmap.createBitmap(px, w, h, Bitmap.Config.ARGB_8888).asImageBitmap()
}

/** A lit sphere filling the image; outside is transparent. normal may change the normal, base gives the color. */
fun sphereImage(size: Int, light: V3, ambient: Float = 0.12f, diffuse: Float = 0.85f, specular: Float = 0.5f,
                shininess: Float = 40f, blinn: Boolean = true, normal: (V3) -> V3 = { it },
                base: (V3) -> V3 = { V3(0.25f, 0.55f, 0.95f) }): ImageBitmap {
    val l = light.normalized(); val v = V3(0f, 0f, 1f)
    return pixelImage(size, size) { px, py ->
        val x = (px + 0.5f) / size * 2 - 1; val y = 1 - (py + 0.5f) / size * 2
        val r2 = x * x + y * y
        if (r2 > 1f) 0 else {
            val n0 = V3(x, y, kotlin.math.sqrt(1 - r2))
            argb(shade(normal(n0), l, v, base(n0), ambient, diffuse, specular, shininess, blinn))
        }
    }
}

/** Small sprites are written as text; each character is a palette entry, '.' is transparent. */
fun spriteImage(rows: List<String>, pal: Map<Char, Color>): ImageBitmap =
    pixelImage(rows[0].length, rows.size) { x, y ->
        pal[rows[y][x]]?.let { argb(V3(it.red, it.green, it.blue), it.alpha) } ?: 0
    }
