package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sin

internal val lesson02 = Lesson(2, "Basic 2D Graphics", "Lines, circles, polygons, clipping, blending and curves", listOf(
    LessonTab("Coordinates") { l2Coordinates() },
    LessonTab("Lines") { l2Lines() },
    LessonTab("Circles") { l2Circles() },
    LessonTab("Polygons") { l2Polygons() },
    LessonTab("Clipping") { l2Clipping() },
    LessonTab("Blending and AA") { l2Blending() },
    LessonTab("Curves") { l2Curves() },
    LessonTab("Transforms") { l2Transforms() },
    LessonTab("Summary") { summary(
        "Screen coordinates normally start at the top left and y grows **downward**. Pixel (x, y) covers a square; its center is at (x + 0.5, y + 0.5).",
        "**Rasterization** converts a mathematical shape into a set of pixels.",
        "**Bresenham's algorithm** draws a line with integer additions only: it keeps an error value and decides at each step if the other coordinate must change.",
        "Circles use the same idea plus symmetry: one eighth is calculated and seven are mirrored.",
        "Polygons are filled row by row (**scanline fill**) or, on a GPU, by testing pixels against the edges of triangles.",
        "**Clipping** removes what is outside of the allowed area, before memory is damaged or time is wasted.",
        "**Alpha blending** depends on the order. **Anti-aliasing** uses the covered part of a pixel as its alpha.",
        "**Bézier curves** are repeated linear interpolation between control points. They are the base of fonts and vector art.",
        "Translation, rotation and scaling change coordinates before rasterization. The order matters.") }
))

private fun LazyListScope.l2Coordinates() {
    section("Screen Coordinate Systems") {
        P("In mathematics, y grows upward. On most screens, the **origin** (0, 0) is the top left corner and **y grows downward**. The reason is historical: televisions and text terminals work from top to bottom, and the first byte of the framebuffer is the top left pixel.")
        Figure("The same point (4, 3) in mathematical coordinates and in screen coordinates.", 150) {
            fun axes(x0: Int, down: Boolean) {
                val y0 = if (down) 24 else 124; val k = if (down) 1 else -1
                for (i in 0..6) { line(x0 + i * 17, y0, x0 + i * 17, y0 + k * 100, Pal.dim, .6f); line(x0, y0 + k * i * 16.6f, x0 + 102, y0 + k * i * 16.6f, Pal.dim, .6f) }
                arrow(x0, y0, x0 + 116, y0, Pal.red); arrow(x0, y0, x0, y0 + k * 112, Pal.green)
                text(x0 + 122, y0, "x", Pal.red); text(x0 - 8, y0 + k * 108, "y", Pal.green)
                circle(x0 + 68, y0 + k * 50, 4, Pal.yellow); text(x0 + 74, y0 + k * 50 - 9, "(4, 3)", Pal.yellow, 10f, At.Left)
            }
            axes(24, false); axes(184, true); text(74, 142, "mathematics", Pal.gray); text(240, 10, "screen", Pal.gray)
        }
        P("Two consequences are easy to forget. A positive rotation angle looks **clockwise** on the screen. And formulas copied from a mathematics book produce images that are upside down.")
        P("APIs do not agree with each other. OpenGL puts the window origin at the bottom left, Direct3D and Vulkan at the top left. Check this first when an image is mirrored vertically.")
    }
    section("Pixels Are Areas, Coordinates Are Points") {
        P("Pixel (2, 1) is not a point. It covers the square from (2, 1) to (3, 2), and its **center** is (2.5, 1.5). Most modern APIs decide the color of a pixel at its center.")
        Figure("Whole numbers lie on the borders between pixels, the centers at + 0.5.", 104) {
            cells(40, 14, 24, 10, 3) { c, r -> if (c == 2 && r == 1) Pal.green.copy(alpha = .5f) else null }
            for (r in 0..2) for (c in 0..9) circle(52 + c * 24, 26 + r * 24, 1.5f, Pal.gray)
            circle(100, 50, 3, Pal.yellow); arrow(150, 97, 103, 54, Pal.yellow, 1f); text(154, 97, "center (2.5, 1.5) of pixel (2, 1)", Pal.yellow, 10f, At.Left)
            for (c in 0..10 step 2) text(40 + c * 24, 7, "$c", Pal.gray, 8f)
        }
        Practice("A line with a width of 1 at x = 10.0 lies exactly between two pixel columns. With anti-aliasing it becomes two columns wide and half as strong. Move it to x = 10.5 and it is sharp. This is the usual reason for blurry thin lines in user interfaces.")
    }
    section("Drawing One Pixel") {
        P("Drawing one pixel is the base operation: check the bounds, calculate the address, write the color. All other algorithms in this lesson only decide **which** pixels to write.")
        Code("canvas.h", """
            struct Canvas {
                uint32_t* pixels; int width, height, stride;   // stride in pixels

                void set(int x, int y, uint32_t color) {
                    if (x < 0 || y < 0 || x >= width || y >= height) return;
                    pixels[y * stride + x] = color;
                }
            };
        """)
        Practice("Calling an operating system function for every pixel, such as SetPixel in Windows GDI, is very slow, because of the call and the checks for each one. Write into a memory buffer, then copy the complete buffer once.")
    }
}

private fun LazyListScope.l2Lines() {
    section("From a Line to Pixels") {
        P("A mathematical line is infinitely thin and has infinitely many points. The screen has a grid. **Rasterization** means choosing the pixels that represent the shape best.")
        val steps = floatState(6f); val dy = floatState(5f)
        val pts = remember(dy.floatValue.roundToInt()) { bresenham(0, 0, 14, dy.floatValue.roundToInt()) }
        val n = steps.floatValue.roundToInt().coerceIn(1, pts.size)
        TryIt("move the step slider and watch how each pixel is chosen. The number is the error value of the algorithm.")
        val y1 = dy.floatValue.roundToInt()
        Figure("Bresenham's algorithm for a line from (0, 0) to (14, $y1). Yellow is the mathematical line.", 212) {
            cells(10, 8, 20, 15, 9) { c, r -> val i = pts.indexOf(c to r); if (i in 0 until n) (if (i == n - 1) Pal.yellow.copy(alpha = .55f) else Pal.green.copy(alpha = .55f)) else null }
            line(20, 18, 20 + 14 * 20, 18 + y1 * 20, Pal.yellow, 1.6f)
            var err = 14 - y1; val (px, py) = pts[n - 1]
            var x = 0; var y = 0
            repeat(n - 1) { val e2 = 2 * err; if (e2 >= -y1) { err -= y1; x++ }; if (e2 <= 14) { err += 14; y++ } }
            text(10, 201, "pixel $n of ${pts.size}:  ($px, $py)    error = $err", Pal.white, 11f, At.Left, mono = true)
        }
        LabeledSlider("Step", steps, 1f..15f, 13) { "%.0f".format(it) }
        LabeledSlider("End y", dy, 0f..8f, 7) { "%.0f".format(it) }
    }
    section("The Simple Solution") {
        P("For a line that is more wide than high, go through all x values and calculate y = y0 + slope * (x - x0), then round it. This works, but it needs floating-point numbers and rounding for each pixel. On the computers of the 1960s to the 1980s, that was very expensive.")
        P("There is also a trap: for steep lines you must go through y instead of x, or the line gets holes.")
    }
    section("Bresenham's Line Drawing Algorithm") {
        P("Jack Bresenham developed his algorithm at IBM in 1962 for a pen plotter, a machine that draws on paper and can only move in small fixed steps. The idea: we never need the exact y value. We only need to know **when** to move to the next row.")
        P("An integer called **error** records how far the chosen pixels are from the true line. Each step in x changes it by dy, each step in y changes it back by dx. The sign tells which step to take. Only additions and comparisons are necessary.")
        Code("line.cpp", """
            void drawLine(Canvas& c, int x0, int y0, int x1, int y1, uint32_t color) {
                int dx =  abs(x1 - x0), sx = x0 < x1 ? 1 : -1;
                int dy = -abs(y1 - y0), sy = y0 < y1 ? 1 : -1;
                int err = dx + dy;                    // error of the current pixel

                for (;;) {
                    c.set(x0, y0, color);
                    if (x0 == x1 && y0 == y1) break;
                    int e2 = 2 * err;
                    if (e2 >= dy) { err += dy; x0 += sx; }   // step in x
                    if (e2 <= dx) { err += dx; y0 += sy; }   // step in y
                }
            }
        """)
        Practice("GPUs do not run this loop. A thick line is normally converted into two triangles. Bresenham is still used in small devices, in simple software renderers and for grid questions, such as \"can this unit see that tile?\" in a strategy game.")
    }
}

private fun LazyListScope.l2Circles() {
    section("Drawing Circles") {
        P("A circle with radius r contains the points where x² + y² = r². You could go through all angles and use sine and cosine, but then it is hard to know how many steps are needed: too few leave holes, too many draw the same pixel again.")
        P("The **midpoint algorithm** uses the same idea as Bresenham's line. In one eighth of the circle, y grows by one in each step and x stays the same or shrinks by one. An integer tells which pixel is closer to the true circle.")
        P("The other seven eighths come from **symmetry**: if (x, y) is on the circle, then (-x, y), (x, -y), (y, x) and the others are too.")
        Figure("A circle with radius 9. Yellow pixels are calculated, green ones are mirrored.", 212) {
            val all = midpointCircle(10, 10, 9)
            cells(12, 6, 9.5f, 21, 21) { c, r -> if ((c to r) !in all) null else if (c - 10 >= r - 10 && r >= 10) Pal.yellow else Pal.green.copy(alpha = .7f) }
            circle(12 + 10.5f * 9.5f, 6 + 10.5f * 9.5f, 9 * 9.5f, Pal.white, 1f)
            text(224, 60, "( x,  y)  ( y,  x)\n(-x,  y)  (-y,  x)\n( x, -y)  ( y, -x)\n(-x, -y)  (-y, -x)", Pal.white, 9f, At.Left, mono = true)
            text(224, 116, "1 calculated,\n8 pixels drawn", Pal.yellow, 10f, At.Left)
        }
        Code("circle.cpp", """
            void drawCircle(Canvas& c, int cx, int cy, int r, uint32_t color) {
                int x = r, y = 0, d = 1 - r;      // d < 0: the midpoint is inside
                while (y <= x) {
                    c.set(cx + x, cy + y, color); c.set(cx - x, cy + y, color);
                    c.set(cx + x, cy - y, color); c.set(cx - x, cy - y, color);
                    c.set(cx + y, cy + x, color); c.set(cx - y, cy + x, color);
                    c.set(cx + y, cy - x, color); c.set(cx - y, cy - x, color);
                    ++y;
                    if (d < 0) d += 2 * y + 1;
                    else { --x; d += 2 * (y - x) + 1; }
                }
            }
        """)
    }
    section("Ellipses") {
        P("An **ellipse** is a circle that is stretched in one direction: (x/a)² + (y/b)² = 1. It has less symmetry, only four parts, because x and y cannot be exchanged. The algorithm is split at the point where the slope changes from flat to steep.")
        Figure("Another way: test the center of every pixel against the formula. This is simple, fills the shape and can run in parallel.", 126) {
            cells(20, 8, 10, 28, 11) { c, r ->
                val v = ((c - 13.5f) / 13f).let { it * it } + ((r - 5f) / 5f).let { it * it }
                if (v <= 1) Pal.blue.copy(alpha = .6f) else null
            }
            oval(30, 13, 260, 100, Pal.yellow, 1.4f)
        }
        P("This second method is how modern GPUs draw circles in user interfaces: two triangles cover the area, and a small program calculates for each pixel how far it is from the edge. The distance also gives perfect anti-aliasing.")
    }
}

private val STAR = List(10) { i -> val a = rad(i * 36f - 90f); val r = if (i % 2 == 0) 10.3f else 4.4f; (11f + r * cos(a)) to (11.2f + r * sin(a)) }
private fun crossings(poly: List<Pair<Float, Float>>, y: Float): List<Float> = poly.indices.mapNotNull { i ->
    val (x0, y0) = poly[i]; val (x1, y1) = poly[(i + 1) % poly.size]
    if ((y0 <= y) != (y1 <= y)) x0 + (y - y0) / (y1 - y0) * (x1 - x0) else null
}.sorted()

private fun LazyListScope.l2Polygons() {
    section("Drawing and Filling Polygons") {
        P("A **polygon** is a closed list of points. The outline is easy: draw a line between neighbors. Filling needs the answer to a question: which pixels are **inside**?")
        P("The **even-odd rule** answers it: start outside of the shape and go along a row. Each time you cross an edge, you change between outside and inside.")
        val row = floatState(9f)
        TryIt("move the scanline. The yellow points are the crossings, the fill lies between each pair.")
        val r = row.floatValue.roundToInt()
        Figure("Scanline fill: rows above the line are already finished.", 214) {
            cells(12, 6, 9, 22, 22) { c, y -> if (y > r) null else { val xs = crossings(STAR, y + .5f); if (xs.count { it <= c + .5f } % 2 == 1) (if (y == r) Pal.yellow.copy(alpha = .6f) else Pal.green.copy(alpha = .5f)) else null } }
            poly(STAR.map { (x, y) -> 12 + x * 9 to 6 + y * 9 }, Pal.white, 1.3f)
            val xs = crossings(STAR, r + .5f); line(12, 6 + (r + .5f) * 9, 210, 6 + (r + .5f) * 9, Pal.yellow, 1f)
            xs.forEach { circle(12 + it * 9, 6 + (r + .5f) * 9, 3, Pal.yellow) }
            text(220, 30, "row $r", Pal.white, 11f, At.Left, bold = true); text(220, 48, "${xs.size} crossings", Pal.yellow, 11f, At.Left)
            text(220, 84, "sort them,\nthen fill from\n1st to 2nd,\n3rd to 4th ...", Pal.gray, 10f, At.Left)
        }
        LabeledSlider("Scanline", row, 0f..21f, 20) { "%.0f".format(it) }
        Code("polygon.cpp", """
            struct Point { float x, y; };

            void fillPolygon(Canvas& c, const std::vector<Point>& p, uint32_t color) {
                for (int y = 0; y < c.height; ++y) {
                    float cy = y + 0.5f;                       // center of the row
                    std::vector<float> xs;
                    for (size_t i = 0; i < p.size(); ++i) {
                        Point a = p[i], b = p[(i + 1) % p.size()];
                        if ((a.y <= cy) != (b.y <= cy))        // the edge crosses this row
                            xs.push_back(a.x + (cy - a.y) / (b.y - a.y) * (b.x - a.x));
                    }
                    std::sort(xs.begin(), xs.end());
                    for (size_t i = 0; i + 1 < xs.size(); i += 2)
                        for (int x = int(std::ceil(xs[i] - 0.5f)); x + 0.5f < xs[i + 1]; ++x)
                            c.set(x, y, color);
                }
            }
        """)
        P("The second common rule is **non-zero winding**: edges that go up count +1 and edges that go down count -1, and everything that is not 0 is inside. The rules differ only when a shape crosses itself or contains holes. Vector formats let you choose.")
    }
    section("Rasterization with Triangles") {
        P("GPUs do not fill general polygons. They split them into triangles. A triangle has a very simple inside test: a pixel is inside if it is on the same side of all three edges. All pixels can be tested at the same time, which is ideal for hardware. Lesson 6 explains this in detail.")
        Figure("The star as 8 triangles.", 130) {
            val p = STAR.map { (x, y) -> 95 + x * 6 to -3 + y * 6 }
            val cols = listOf(Pal.green, Pal.blue, Pal.orange, Pal.purple, Pal.cyan)
            for (i in 0..4) poly(listOf(p[(i * 2 + 9) % 10], p[i * 2], p[i * 2 + 1]), cols[i].copy(alpha = .55f))
            val inner = List(5) { p[it * 2 + 1] }
            for (i in 1..3) poly(listOf(inner[0], inner[i], inner[i + 1]), listOf(Pal.yellow, Pal.red, Pal.white)[i - 1].copy(alpha = .45f))
            for (i in 0..4) poly(listOf(p[(i * 2 + 9) % 10], p[i * 2], p[i * 2 + 1]), Pal.white, 1f)
            for (i in 1..3) poly(listOf(inner[0], inner[i], inner[i + 1]), Pal.white, 1f)
        }
    }
}

private fun LazyListScope.l2Clipping() {
    section("Why Clipping Is Necessary") {
        P("Shapes often lie partly outside of the screen or window. Writing those pixels would damage other memory: x = -1 in row 5 is the last address of row 4. **Clipping** limits drawing to an allowed area, the **clip rectangle**.")
        Bullets("**Per pixel**: test each pixel before writing. Simple, but a line of 100,000 pixels with 10 visible ones still costs 100,000 tests.",
            "**Per shape**: calculate the visible part first, then draw only that. More code, much less work.")
    }
    section("Clipping Lines: Cohen-Sutherland") {
        P("The classic algorithm gives each end point four bits: above, below, right, left. Then many cases are decided with a single AND or OR.")
        Figure("The nine regions and their codes. A: visible. B: rejected without calculation. C: cut at the border.", 176) {
            for (x in listOf(100, 220)) line(x, 8, x, 168, Pal.dim, 1f); for (y in listOf(56, 120)) line(20, y, 300, y, Pal.dim, 1f)
            val codes = listOf("1001", "1000", "1010", "0001", "0000", "0010", "0101", "0100", "0110")
            codes.forEachIndexed { i, c -> text(listOf(40, 118, 284)[i % 3], listOf(16, 66, 160)[i / 3], c, Pal.gray, 10f, mono = true) }
            rect(100, 56, 120, 64, Pal.green, 1.6f)
            line(130, 108, 180, 72, Pal.green, 2f); text(190, 74, "A", Pal.green, 12f, bold = true)
            line(150, 14, 262, 36, Pal.red, 2f); text(270, 40, "B", Pal.red, 12f, bold = true)
            line(56, 140, 100, 114.2f, Pal.red, 1.5f, true); line(100, 114.2f, 199.4f, 56, Pal.green, 2f); line(199.4f, 56, 260, 20.5f, Pal.red, 1.5f, true); text(48, 146, "C", Pal.yellow, 12f, bold = true)
            circle(100, 114.2f, 3, Pal.yellow); circle(199.4f, 56, 3, Pal.yellow)
        }
        Bullets("Both codes 0000: completely visible. Draw it.", "code1 AND code2 is not 0: both ends are outside of the same border. Reject it.", "Otherwise: cut the line at one border, calculate the new code and repeat.")
        Code("clip.cpp", """
            struct Rect { float left, top, right, bottom; };

            int code(const Rect& r, float x, float y) {
                return (x < r.left ? 1 : 0) | (x > r.right ? 2 : 0) |
                       (y > r.bottom ? 4 : 0) | (y < r.top ? 8 : 0);
            }

            bool clipLine(const Rect& r, float& x0, float& y0, float& x1, float& y1) {
                int a = code(r, x0, y0), b = code(r, x1, y1);
                while (a | b) {
                    if (a & b) return false;               // nothing is visible
                    int o = a ? a : b;                     // an end point outside
                    float x, y;
                    if      (o & 8) { y = r.top;    x = x0 + (x1 - x0) * (y - y0) / (y1 - y0); }
                    else if (o & 4) { y = r.bottom; x = x0 + (x1 - x0) * (y - y0) / (y1 - y0); }
                    else if (o & 2) { x = r.right;  y = y0 + (y1 - y0) * (x - x0) / (x1 - x0); }
                    else            { x = r.left;   y = y0 + (y1 - y0) * (x - x0) / (x1 - x0); }
                    if (o == a) { x0 = x; y0 = y; a = code(r, x0, y0); }
                    else        { x1 = x; y1 = y; b = code(r, x1, y1); }
                }
                return true;
            }
        """)
    }
    section("Clipping Polygons") {
        P("A clipped polygon can get more corners. The **Sutherland-Hodgman** algorithm cuts the polygon at one border after the other. The result of one step is the input of the next.")
        Figure("A triangle, cut at the right border and then at the bottom border. 3, then 4, then 5 corners.", 112) {
            fun f(x: Int, pts: List<Pair<Float, Float>>, t: String) { rect(x, 12, 64, 64, Pal.gray, 1f); poly(pts.map { it.first + x to it.second + 12 }, Pal.green.copy(alpha = .4f)); poly(pts.map { it.first + x to it.second + 12 }, Pal.green, 1.3f); pts.forEach { circle(it.first + x, it.second + 12, 2.2f, Pal.yellow) }; text(x + 32, 103, t, Pal.white) }
            f(10, listOf(12f to 8f, 88f to 40f, 30f to 78f), "3 corners")
            f(122, listOf(12f to 8f, 64f to 29.9f, 64f to 55.7f, 30f to 78f), "4 corners")
            f(234, listOf(12f to 8f, 64f to 29.9f, 64f to 55.7f, 51.4f to 64f, 26.4f to 64f), "5 corners")
        }
        Practice("GPUs offer a **scissor rectangle** that discards pixels outside of an area at almost no cost. Scroll views in user interfaces use it. Rounded or complex clip shapes need a mask or a stencil buffer (Lesson 6).")
    }
}

private fun LazyListScope.l2Blending() {
    section("Alpha Blending") {
        P("**Alpha blending** combines a new color (source) with the color that is already in the buffer (destination): result = src * a + dst * (1 - a). It needs to **read** the buffer, so it is slower than overwriting it.")
        Figure("The same three rectangles, each 60% opaque, drawn in opposite orders. The overlap has a different color.", 128) {
            fun g(x: Int, cs: List<Pair<Int, Color>>) = cs.forEach { (i, c) -> rect(x + i * 24, 12 + i * 18, 64, 58, c.copy(alpha = .6f)) }
            val l = listOf(0 to Pal.red, 1 to Pal.green, 2 to Pal.blue)
            g(20, l); g(184, l.reversed()); text(76, 118, "red first", Pal.white); text(240, 118, "blue first", Pal.white)
        }
        P("The order matters. So transparent objects are normally drawn from back to front, after all opaque ones (the **painter's algorithm**). Other formulas exist for other effects: adding the colors for fire and light, multiplying them for shadows.")
        Code("blend.cpp", """
            uint32_t blend(uint32_t dst, uint32_t src) {      // 0xAARRGGBB
                uint32_t a = src >> 24, out = 0xFF000000u;
                for (int shift = 0; shift <= 16; shift += 8) {
                    uint32_t s = (src >> shift) & 255, d = (dst >> shift) & 255;
                    out |= ((s * a + d * (255 - a) + 127) / 255) << shift;
                }
                return out;
            }
        """)
    }
    section("Aliasing and Anti-Aliasing") {
        P("With only \"on\" and \"off\", sloped edges look like stairs. This is **aliasing**: the grid is too coarse for the shape. **Anti-aliasing** gives edge pixels an intermediate color that depends on how much of the pixel the shape **covers**.")
        val hard = remember { diskImage(false) }; val soft = remember { diskImage(true) }
        Figure("The same disk and line, aliased (left) and anti-aliased (right). Small copies are below at real size.", 194) {
            image(hard, 14, 8, 140, 140); image(soft, 166, 8, 140, 140)
            image(hard, 70, 156, 14, 14); image(soft, 222, 156, 14, 14)
            text(84, 183, "each pixel is on or off", Pal.orange); text(236, 183, "color = coverage", Pal.green)
        }
        Bullets("**Exact coverage**: calculate the covered area. Used for fonts and vector graphics.",
            "**Supersampling (SSAA)**: calculate a larger image and average it. Best quality, 4 to 16 times the work.",
            "**Multisampling (MSAA)**: test several positions per pixel for coverage, but calculate the color only once. The GPU does this in hardware.",
            "**Post-processing** (FXAA, TAA): find and smooth edges in the finished image. See Lesson 10.")
        Practice("Text on the screen depends completely on this. A letter at normal size is only about 10 pixels high, and most of its pixels are edge pixels.")
    }
}

private fun diskImage(aa: Boolean) = pixelImage(20, 20) { px, py ->
    var hit = 0
    val n = if (aa) 8 else 1
    for (j in 0 until n) for (i in 0 until n) {
        val x = px + (i + .5f) / n; val y = py + (j + .5f) / n
        val disk = hypot(x - 8f, y - 12f) < 6.4f
        val d = abs((x - 6f) * 9f - (y - 1f) * 13f) / hypot(9f, 13f)
        if (disk || (d < .6f && x > 6 && x < 19)) hit++
    }
    argb(V3(.08f, .1f, .13f) * (1 - hit / (n * n).toFloat()) + V3(1f, .84f, .3f) * (hit / (n * n).toFloat()))
}

private fun LazyListScope.l2Curves() {
    section("Bézier Curves") {
        P("How do you describe a smooth curve with a few numbers? Pierre Bézier used this method for the design of car bodies at Renault in the 1960s; Paul de Casteljau had found it before at Citroën. A **cubic Bézier curve** has four points: it starts at the first, ends at the last, and the two in between, the **control points**, pull it in their direction.")
        val pts = remember { mutableStateListOf(Offset(30f, 170f), Offset(70f, 30f), Offset(220f, 24f), Offset(290f, 160f)) }
        val t = floatState(0.4f)
        TryIt("drag the four points. Then move t to see how the curve is constructed.")
        DragFigure("Colored lines: interpolation between the points, then between the results, until one point remains.", 200, pts, { i, o -> pts[i] = o }) {
            val k = t.floatValue
            fun l(a: Offset, b: Offset) = a + (b - a) * k
            fun ln(a: Offset, b: Offset, c: Color, w: Float = 1.2f) = line(a.x, a.y, b.x, b.y, c, w)
            for (i in 0..2) ln(pts[i], pts[i + 1], Pal.gray)
            val a = List(3) { l(pts[it], pts[it + 1]) }; val b = List(2) { l(a[it], a[it + 1]) }; val p = l(b[0], b[1])
            curve(Pal.green, 2.5f) { u -> val v = 1 - u
                val q = pts[0] * (v * v * v) + pts[1] * (3 * v * v * u) + pts[2] * (3 * v * u * u) + pts[3] * (u * u * u); q.x to q.y }
            ln(a[0], a[1], Pal.blue); ln(a[1], a[2], Pal.blue); ln(b[0], b[1], Pal.orange)
            a.forEach { circle(it.x, it.y, 3, Pal.blue) }; b.forEach { circle(it.x, it.y, 3, Pal.orange) }
            pts.forEachIndexed { i, o -> circle(o.x, o.y, 7, Pal.white.copy(alpha = .25f)); circle(o.x, o.y, 4, Pal.white); text(o.x, o.y - 13, "P$i", Pal.white) }
            circle(p.x, p.y, 5, Pal.yellow)
        }
        LabeledSlider("t", t, 0f..1f)
        P("The construction is only repeated **linear interpolation**: go the same fraction t along each line. Do this for many values of t, and you have the curve.")
        Code("bezier.cpp", """
            struct Point { float x, y; };

            Point lerp(Point a, Point b, float t) {
                return { a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t };
            }

            Point bezier(Point p0, Point p1, Point p2, Point p3, float t) {
                Point a = lerp(p0, p1, t), b = lerp(p1, p2, t), c = lerp(p2, p3, t);
                Point d = lerp(a, b, t),   e = lerp(b, c, t);
                return lerp(d, e, t);
            }

            void drawBezier(Canvas& c, Point p0, Point p1, Point p2, Point p3, uint32_t color) {
                Point last = p0;
                for (int i = 1; i <= 32; ++i) {              // 32 short straight lines
                    Point p = bezier(p0, p1, p2, p3, i / 32.0f);
                    drawLine(c, int(last.x), int(last.y), int(p.x), int(p.y), color);
                    last = p;
                }
            }
        """)
        P("Every letter that you read here is made of such curves. TrueType fonts use quadratic curves with one control point, PostScript and most OpenType CFF fonts use cubic ones.")
    }
}

private fun LazyListScope.l2Transforms() {
    section("Basic 2D Transformations") {
        P("To move, turn or resize a shape, you do not change its pixels. You change the coordinates of its points and rasterize again.")
        Table(listOf(1f, 1.5f, 1.5f), listOf("Operation", "New x", "New y"),
            listOf("Translation", "x + tx", "y + ty"), listOf("Scaling", "x * sx", "y * sy"),
            listOf("Rotation", "x * cos a - y * sin a", "x * sin a + y * cos a"))
        Figure("The original in gray. All three operations relate to the origin (0, 0).", 118) {
            val house = listOf(10f to 40f, 10f to 22f, 22f to 10f, 34f to 22f, 34f to 40f)
            fun show(x: Int, t: String, f: (Pair<Float, Float>) -> Pair<Float, Float>) {
                arrow(x, 12, x + 90, 12, Pal.red, .8f); arrow(x, 12, x, 100, Pal.green, .8f)
                poly(house.map { x + it.first to 12 + it.second }, Pal.gray, 1f); poly(house.map(f).map { x + it.first to 12 + it.second }, Pal.yellow, 1.8f); text(x + 45, 110, t, Pal.white)
            }
            show(10, "translate") { it.first + 42 to it.second + 34 }
            show(116, "scale by 2") { it.first * 2 to it.second * 2 }
            show(222, "rotate by 35°") { val a = rad(35f); it.first * cos(a) - it.second * sin(a) + 0f to it.first * sin(a) + it.second * cos(a) }
        }
        P("Rotation and scaling move the shape too, if it is not at the origin. To rotate around the shape's own center: move the center to the origin, rotate, move back.")
    }
    section("The Order Matters") {
        val a = floatState(40f); val order = intState(0)
        TryIt("change the order. The operations are the same, the result is not.")
        Choice(order, "Rotate, then move", "Move, then rotate")
        Figure("The square starts at the origin, the white point.", 184) {
            val ang = rad(a.floatValue); val rot = M4.rotZ(ang); val mv = M4.translate(110f, 30f)
            val m = if (order.intValue == 0) mv * rot else rot * mv
            val sq = listOf(V3(-18f, -18f, 0f), V3(18f, -18f, 0f), V3(18f, 18f, 0f), V3(-18f, 18f, 0f))
            arrow(100, 40, 310, 40, Pal.red, 1f); arrow(100, 40, 100, 178, Pal.green, 1f)
            poly(sq.map { 100 + it.x to 40 + it.y }, Pal.gray, 1.2f)
            val q = sq.map { m.point(it) }.map { 100 + it.x to 40 + it.y }
            poly(q, Pal.yellow.copy(alpha = .3f)); poly(q, Pal.yellow, 1.8f); line(q[0].first, q[0].second, q[1].first, q[1].second, Pal.red, 2.5f); circle(100, 40, 4, Pal.white)
            val c = m.point(V3(0f, 0f, 0f)); line(100, 40, 100 + c.x, 40 + c.y, Pal.gray, 1f, true)
        }
        LabeledSlider("Angle", a, 0f..90f) { "%.0f°".format(it) }
        P("If you rotate first, the square turns around its center and then moves. If you move first, it travels on a circle around the origin. Matrices (Lesson 4) combine any number of such steps into one operation.")
        Practice("Rotating a **bitmap** works backward. For each pixel of the result, calculate which position of the source image it comes from, and read the color there. If you go forward from source to target, rounding leaves holes.")
    }
}
