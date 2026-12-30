package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import java.util.Locale
import kotlin.math.roundToInt

internal val lesson06 = Lesson(6, "The 3D Rendering Pipeline", "One triangle on its way from memory to the screen", listOf(
    LessonTab("Overview") { l6Overview() },
    LessonTab("Vertex Stage") { l6Vertex() },
    LessonTab("Clip and Cull") { l6Clip() },
    LessonTab("Rasterizer") { l6Raster() },
    LessonTab("Pixel Stage") { l6Pixel() },
    LessonTab("Depth and Stencil") { l6Depth() },
    LessonTab("Blend and Targets") { l6Blend() },
    LessonTab("Summary") { summary(
        "The **pipeline** turns vertices into pixels in fixed steps: fetch, vertex shader, primitive assembly, clipping, perspective division, culling, viewport, rasterization, pixel shader, depth and stencil test, blending.",
        "You write the **vertex shader** and the **pixel shader** (also called fragment shader). The other stages are fixed-function hardware that you only configure.",
        "The vertex shader runs once per vertex and must return a position in **clip space**.",
        "**Clipping** happens before the division by w, because points behind the camera would give wrong results.",
        "The **rasterizer** finds the covered pixels with edge functions and **interpolates** the vertex values with barycentric weights, corrected for perspective.",
        "The **depth buffer** keeps the nearest surface. The **stencil buffer** is a mask. **Blending** combines the result with the existing color.",
        "The output goes to a **render target**, which can be the screen or a texture for the next pass.") }
))

private fun Float.f(d: Int = 2) = "%.${d}f".format(Locale.US, this)

/** The recurring triangle. Clip-space positions after the vertex shader. */
private val TRI_LOCAL = listOf(V3(-1f, -1f, 0f), V3(1f, -1f, 0f), V3(0f, 1f, 0f))
private val TRI_COL = listOf(V3(1f, .25f, .2f), V3(.2f, .95f, .3f), V3(.25f, .45f, 1f))
private val TRI_WORLD = M4.translate(.15f, 0f, 0f) * M4.rotY(rad(35f))
private val TRI_VIEW = M4.lookAt(V3(0f, .6f, 4f), V3(0f, 0f, 0f))
private val TRI_PROJ = M4.perspective(rad(40f), 16f / 9, 1f, 10f)
private val TRI_CLIP = (TRI_PROJ * TRI_VIEW * TRI_WORLD).let { m -> TRI_LOCAL.map { m * V4(it.x, it.y, it.z, 1f) } }
private const val GW = 32
private const val GH = 18
private val TRI_SCREEN = TRI_CLIP.map { val n = it.divided(); V3((n.x + 1) * GW / 2, (1 - n.y) * GH / 2, n.z) }

private fun triangleGrid(color: Boolean): (Int, Int) -> Color? = { x, y ->
    barycentric(TRI_SCREEN[0], TRI_SCREEN[1], TRI_SCREEN[2], x + .5f, y + .5f)?.let { b ->
        if (!color) Pal.white.copy(alpha = .55f) else { val c = TRI_COL[0] * b.x + TRI_COL[1] * b.y + TRI_COL[2] * b.z; Color(sat(c.x), sat(c.y), sat(c.z)) } }
}

private fun LazyListScope.l6Overview() {
    section("From Triangles to Pixels") {
        P("The **rendering pipeline** is the fixed sequence of steps in which a GPU converts 3D geometry into an image. It works like a factory line: all stages are active at the same time, each on different triangles.")
        Figure("The complete pipeline. Green: you write a program for it (programmable). Blue: dedicated hardware that you configure (fixed-function).", 496) {
            val st = listOf(
                Triple("Input assembler", "reads vertex and index buffers", 0), Triple("VERTEX SHADER", "one run per vertex: local → clip space", 1),
                Triple("Primitive assembly", "groups 3 vertices to a triangle", 0), Triple("Clipping", "cuts at the borders of the visible volume", 0),
                Triple("Perspective division", "x, y, z divided by w", 0), Triple("Viewport transformation", "to pixel coordinates", 0), Triple("Back-face culling", "removes triangles that face away", 0),
                Triple("Rasterization", "which pixels are covered? interpolation", 0), Triple("PIXEL / FRAGMENT SHADER", "one run per pixel: calculates the color", 1),
                Triple("Depth and stencil test", "is it visible?", 0), Triple("Blending", "combine with the existing color", 0))
            st.forEachIndexed { i, (n, t, p) -> val y = 26 + i * 40; val c = if (p == 1) Pal.green else Pal.blue
                rect(78, y, 164, 30, c.copy(alpha = if (p == 1) .3f else .14f), r = 4f); rect(78, y, 164, 30, c, if (p == 1) 2f else 1.1f, 4f); text(160, y + 9.5f, n, if (p == 1) Pal.green else Pal.white, 10.5f, bold = true); text(160, y + 21.5f, t, Color(0xFFBDBDBD), 8.3f); arrow(160, y + 30.5f, 160, y + 39, Pal.white, 1.2f) }
            text(160, 9, "draw call from the CPU", Pal.yellow, 10f); arrow(160, 15, 160, 25, Pal.yellow, 1.2f)
            box(6, 26, 56, 30, "vertex,\nindex\nbuffer", Pal.orange, 7.5f); arrow(63, 41, 77, 41, Pal.orange, 1.2f)
            box(6, 66, 56, 30, "constants:\nmatrices", Pal.orange, 8f); arrow(63, 81, 77, 81, Pal.orange, 1.2f)
            box(6, 346, 56, 30, "textures", Pal.orange, 8.5f); arrow(63, 361, 77, 361, Pal.orange, 1.2f)
            box(258, 386, 56, 30, "depth\nbuffer", Pal.purple, 8.5f); arrow(243, 396, 257, 396, Pal.purple, 1.2f); arrow(257, 406, 243, 406, Pal.purple, 1.2f)
            box(100, 466, 120, 24, "render target (image)", Pal.purple, 9.5f)
            line(252, 66, 252, 290, Pal.gray, .8f); text(284, 176, "work per\nvertex and\ntriangle", Pal.gray, 9f); line(252, 306, 252, 378, Pal.gray, .8f); text(284, 334, "work per\npixel", Pal.gray, 9f)
        }
        P("Note how the amount of work grows. A triangle has 3 vertices, but it can cover a million pixels. In many applications the pixel shader needs most of the GPU time.")
        Practice("Modern GPUs change the order for speed, as long as the result is the same. The most important example is the **early depth test**: if the pixel shader does not change the depth, the test can run before it, and hidden pixels are never calculated. Drawing opaque objects from front to back uses this.")
    }
    section("Follow One Triangle") {
        P("All tabs of this lesson use the same triangle with a red, a green and a blue corner. Here is its whole way.")
        val s = floatState(0f)
        TryIt("move through the stages.")
        val i = s.floatValue.roundToInt()
        Figure(listOf("1. **Input**: three vertices in local coordinates. Only numbers in a buffer.", "2. **Vertex shader**: turned, moved and seen by the camera. The result is in clip space.", "3. **Division and viewport**: the corners now have pixel coordinates.", "4. **Rasterization**: pixels whose center is inside the triangle are selected.", "5. **Pixel shader**: each selected pixel gets a color, here interpolated from the corners.", "6. **Depth test and blending**: a gray object is in front and hides a part. The rest is written to the render target.")[i], 196) {
            val x0 = 16f; val y0 = 10f; val k = 9f
            val col = TRI_COL.map { Color(it.x, it.y, it.z) }
            if (i == 0) { arrow(60, 150, 260, 150, Pal.dim); arrow(160, 186, 160, 10, Pal.dim); val p = TRI_LOCAL.map { 160 + it.x * 60 to 100 - it.y * 60 }; poly(p, Pal.gray, 1f); p.forEachIndexed { q, (x, y) -> circle(x, y, 5, col[q]); text(if (q == 2) x + 44 else x, y + if (q == 2) 0 else 14, "(${TRI_LOCAL[q].x.f(0)}, ${TRI_LOCAL[q].y.f(0)}, 0)", col[q], 10f, mono = true) } }
            else {
                rect(x0, y0, GW * k, GH * k, Color(0xFF0B1A26)); if (i >= 2) cells(x0, y0, k, GW, GH) { x, y -> if (i < 3) null else triangleGrid(i >= 4)(x, y)?.let { c -> if (i == 5 && x in 17..25 && y in 7..12) null else c } }
                if (i == 5) { rect(x0 + 17 * k, y0 + 7 * k, 9 * k, 6 * k, Pal.gray) }
                val p = TRI_SCREEN.map { x0 + it.x * k to y0 + it.y * k }; if (i < 4) { poly(p, Pal.white, 1.2f); p.forEachIndexed { q, (x, y) -> circle(x, y, 4, col[q]) } }
                if (i == 1) p.forEachIndexed { q, (x, y) -> val c = TRI_CLIP[q]; text(x, y + if (q == 2) -10 else 14, "w = ${c.w.f(1)}", col[q], 10f, mono = true) }
                if (i == 2) p.forEachIndexed { q, (x, y) -> text(x, y + if (q == 2) -10 else 14, "(${TRI_SCREEN[q].x.f(1)}, ${TRI_SCREEN[q].y.f(1)})", col[q], 10f, mono = true) }
                rect(x0, y0, GW * k, GH * k, Pal.gray, 1f)
            }
            text(160, 186, listOf("local space", "clip space", "screen space, 32 x 18 pixels", "coverage", "colors", "final image")[i], Pal.yellow, 11f)
        }
        LabeledSlider("Stage", s, 0f..5f, 4) { "${it.roundToInt() + 1} of 6" }
    }
    section("Programmable and Fixed Parts") {
        P("Why is not everything programmable? Because fixed circuits are much faster and need less energy for a task that never changes. Rasterization, depth test and blending are identical for all applications. The appearance of a surface is not.")
        Table(listOf(1.2f, 1f, 1.6f), listOf("Stage", "Type", "Your influence"), listOf("Input assembler", "Fixed", "Vertex layout, primitive type"), listOf("Vertex shader", "Program", "Everything"), listOf("Clip, divide, viewport", "Fixed", "Viewport size, depth range"), listOf("Culling", "Fixed", "Front, back or none"), listOf("Rasterizer", "Fixed", "Solid or lines, samples per pixel"), listOf("Pixel shader", "Program", "Everything"), listOf("Depth, stencil", "Fixed", "Comparison, write on or off"), listOf("Blending", "Fixed", "Formula from a list"))
        P("There are optional programmable stages too. **Tessellation** splits triangles into smaller ones. **Geometry shaders** can create or delete triangles, but are often slow. **Mesh shaders** (Direct3D 12 since 2020) replace the whole front part: a program produces small groups of triangles directly. And **compute shaders** use the GPU without this pipeline.")
        History("Before 2001, the vertex and pixel stages were fixed as well. You could only choose from given options for lights and textures. The GeForce 3 and Direct3D 8 brought the first shaders for PCs, with programs of a few instructions.")
    }
}

private fun LazyListScope.l6Vertex() {
    section("Input Geometry") {
        P("A **draw call** tells the GPU: \"draw 36 indices from this buffer with these shaders and settings\". The **input assembler** reads the indices, fetches the vertex data and gives it to the vertex shader. It is told the layout (Lesson 5), because for the GPU a buffer is only bytes.")
    }
    section("Vertex Processing and Vertex Shaders") {
        P("A **vertex shader** is a small program that runs once for each vertex. It sees one vertex, not its neighbors, so thousands can run at the same time. Its main task is the **coordinate transformation** from local space to clip space. It can also pass other values on: color, normal, texture coordinates.")
        Code("triangle.hlsl", """
            cbuffer PerObject : register(b0) {
                float4x4 worldViewProj;       // projection * view * world
            };

            struct VSInput  { float3 pos : POSITION;    float3 color : COLOR; };
            struct VSOutput { float4 pos : SV_Position; float3 color : COLOR; };

            VSOutput VSMain(VSInput v) {
                VSOutput o;
                o.pos   = mul(worldViewProj, float4(v.pos, 1.0));
                o.color = v.color;            // the rasterizer will interpolate it
                return o;
            }

            float4 PSMain(VSOutput p) : SV_Target {
                return float4(p.color, 1.0);
            }
        """)
        P("Because the program is free, the vertex shader can do more: move grass in the wind, deform a character with its bones (Lesson 11), or make waves on water. The CPU only sends the time.")
    }
    section("The Numbers of Our Triangle") {
        P("The camera is 4 units in front of the triangle and a little above it. The triangle is turned by 35 degrees, so one side is closer.")
        val rows = TRI_CLIP.mapIndexed { i, c -> listOf(listOf("red", "green", "blue")[i], "(${c.x.f()}, ${c.y.f()}, ${c.z.f()}, ${c.w.f()})", c.divided().let { "(${it.x.f()}, ${it.y.f()}, ${it.z.f()})" }) }
        Table(listOf(.7f, 2f, 1.6f), listOf("Corner", "Clip space (x, y, z, w)", "After dividing by w"), *rows.toTypedArray())
        P("The value w is the distance in front of the camera. The smallest w belongs to the nearest corner. After the division, the nearer side of the triangle looks larger.")
    }
    section("Primitive Assembly") {
        P("**Primitive assembly** takes the finished vertices and groups them. For a triangle list, three in a row form a triangle. In a triangle strip, each new vertex forms a triangle with the last two. Points and lines are also possible. From here on, the GPU works with triangles and not with vertices.")
        Figure("Triangle list: 6 vertices for 2 triangles. Triangle strip: 6 vertices for 4 triangles.", 108) {
            for ((o, c) in listOf(20 to Pal.green, 84 to Pal.blue)) poly(c.copy(alpha = .4f), o, 80, o + 54, 80, o + 27, 24)
            listOf(20 to 80, 74 to 80, 47 to 24, 84 to 80, 138 to 80, 111 to 24).forEachIndexed { i, (x, y) -> circle(x, y, 7, Color(0xFF222222)); text(x, y, "$i", Pal.yellow, 9f) }
            val p = (0..5).map { 186f + it * 22 to if (it % 2 == 0) 80f else 24f }; for (i in 0..3) { poly(p.subList(i, i + 3), listOf(Pal.green, Pal.blue, Pal.orange, Pal.purple)[i].copy(alpha = .4f)); poly(p.subList(i, i + 3), Pal.white, .8f) }
            p.forEachIndexed { i, (x, y) -> circle(x, y, 7, Color(0xFF222222)); text(x, y, "$i", Pal.yellow, 9f) }; text(79, 100, "list", Pal.white); text(241, 100, "strip", Pal.white)
        }
    }
}

private fun LazyListScope.l6Clip() {
    section("Clip Space") {
        P("The projection matrix produces coordinates for which the visibility test is simple. In Direct3D, a point is visible if **-w ≤ x ≤ w**, **-w ≤ y ≤ w** and **0 ≤ z ≤ w**. OpenGL traditionally uses -w ≤ z ≤ w.")
        P("If all three corners are outside of the same border, the triangle is rejected. If all are inside, it passes. Otherwise it must be cut.")
    }
    section("Clipping") {
        P("**Clipping** cuts triangles at the border of the visible volume. The result can be a polygon with more corners, which is divided into triangles again.")
        Figure("Our triangle, moved to the right. The part outside is cut off; the rest becomes two triangles.", 146) {
            // triangle (150, 20) (280, 76) (120, 118); it crosses x = 220 at y = 50.2 and y = 91.8
            poly(Pal.red.copy(alpha = .25f), 220, 50.2f, 280, 76, 220, 91.8f); poly(Pal.green.copy(alpha = .4f), 150, 20, 220, 50.2f, 220, 91.8f); poly(Pal.blue.copy(alpha = .4f), 150, 20, 220, 91.8f, 120, 118)
            poly(Pal.gray, 150, 20, 280, 76, 120, 118, stroke = 1f); rect(30, 10, 190, 116, Pal.white, 1.4f); circle(220, 50.2f, 3.5f, Pal.yellow); circle(220, 91.8f, 3.5f, Pal.yellow)
            text(125, 138, "visible area", Pal.white); text(268, 40, "cut off", Pal.red)
        }
        P("Why is this done **before** the division by w? Behind the camera w is negative. Dividing by it would flip the point to the other side of the screen. Division by zero is also possible. So everything behind the near plane must be removed first.")
        Practice("Real hardware avoids most of the cutting. Slightly outside of the screen there is a large **guard band**. Triangles that stay inside it are not cut; the rasterizer simply ignores the pixels outside of the screen. Only the near plane and very large triangles need real clipping.")
    }
    section("Perspective Division") {
        P("Now the hardware divides x, y and z by w. This is the moment in which distant objects become small. The result is called **normalized device coordinates** (NDC): x and y from -1 to 1, z from 0 to 1 in Direct3D and Vulkan. They do not depend on the resolution.")
    }
    section("Viewport Transformation") {
        P("The **viewport transformation** converts NDC to pixels: a scale and an offset. It also flips y, because NDC grows upward in Direct3D and pixels grow downward.")
        Code("viewport.cpp", """
            struct Vec3 { float x, y, z; };
            struct Viewport { float x, y, width, height, minDepth, maxDepth; };

            Vec3 toScreen(Vec3 ndc, const Viewport& vp) {
                return { vp.x + (ndc.x + 1) * 0.5f * vp.width,
                         vp.y + (1 - ndc.y) * 0.5f * vp.height,
                         vp.minDepth + ndc.z * (vp.maxDepth - vp.minDepth) };
            }
        """)
    }
    section("Back-Face Culling") {
        P("The GPU calculates the signed area of the triangle on the screen. Its sign shows if the vertices are clockwise or counter-clockwise, and so if you see the front or the back. **Back-face culling** throws the back sides away. In a closed object they are hidden anyway.")
        val m = intState(1)
        Choice(m, "All edges", "Back faces culled")
        Figure("A cube always shows at most 3 of its 6 faces.", 150) {
            val v = View3(M4.perspective(rad(40f), 1f, .1f, 50f) * M4.lookAt(V3(2.6f, 2.4f, 4.6f), V3(0f, 0f, 0f)), 160f, 76f, 96f)
            if (m.intValue == 0) { cubeFaces().forEach { f -> poly(f.map { v(it) }, Pal.blue.copy(alpha = .18f)) }; wire(cubeEdges(), v, Pal.white, 1.4f) } else solid(cubeFaces(), v, { Pal.blue }, outline = Pal.white)
        }
        P("For thin things, such as leaves or paper, culling must be switched off, because both sides are visible.")
    }
}

private fun LazyListScope.l6Raster() {
    section("Triangle Rasterization") {
        P("**Rasterization** answers the question: which pixels does the triangle cover? The rule: a pixel is covered if its **center** is inside. For three edges, the hardware calculates an **edge function**. Its sign says on which side of the edge a point lies.")
        val px = floatState(15f); val py = floatState(9f)
        TryIt("move the test point. The point is inside when all three values have the same sign.")
        Figure("The three edges and the test point.", 206) {
            val k = 9.6f; val x0 = 6f; val y0 = 6f; val p = TRI_SCREEN; val tx = px.floatValue + .5f; val ty = py.floatValue + .5f
            cells(x0, y0, k, GW, GH, Color(0xFF262626)) { x, y -> triangleGrid(false)(x, y)?.copy(alpha = .28f) }
            val area = edge(p[0].x, p[0].y, p[1].x, p[1].y, p[2].x, p[2].y); val e = (0..2).map { edge(p[(it + 1) % 3].x, p[(it + 1) % 3].y, p[(it + 2) % 3].x, p[(it + 2) % 3].y, tx, ty) / area }
            val c = TRI_COL.map { Color(it.x, it.y, it.z) }
            for (i in 0..2) { val a = p[(i + 1) % 3]; val b = p[(i + 2) % 3]; line(x0 + a.x * k, y0 + a.y * k, x0 + b.x * k, y0 + b.y * k, c[i], 2f); circle(x0 + p[i].x * k, y0 + p[i].y * k, 4, c[i]) }
            val inside = e.all { it >= 0 }; circle(x0 + tx * k, y0 + ty * k, 4.5f, if (inside) Pal.yellow else Pal.gray); circle(x0 + tx * k, y0 + ty * k, 4.5f, Color.Black, 1f)
            e.forEachIndexed { i, v -> text(10 + i * 72, 192, "w$i = ${v.f()}", c[i], 11f, At.Left, mono = true) }; text(312, 192, if (inside) "inside" else "outside", if (inside) Pal.yellow else Pal.gray, 11f, At.Right, bold = true)
        }
        LabeledSlider("Pixel x", px, 0f..31f, 30) { "%.0f".format(it) }; LabeledSlider("Pixel y", py, 0f..17f, 16) { "%.0f".format(it) }
        P("Neighboring triangles share an edge. If a pixel center lies exactly on it, only one of the two triangles may draw it. The **top-left rule** decides which one. Without it, there would be holes or pixels that are blended twice.")
        Practice("GPUs always process pixels in groups of 2 x 2, called **quads**, because they need the differences between neighbors for texture filtering. Very small triangles are therefore inefficient: a triangle that covers one pixel still costs four pixel shader runs.")
    }
    section("Interpolation") {
        P("The three edge values, divided by the total area, are the **barycentric weights**. They add up to 1 and say how close the pixel is to each corner. Each vertex value is mixed with them: color = w0 * c0 + w1 * c1 + w2 * c2. This is the **interpolation** of the rasterizer.")
        Figure("Colors, interpolated between three corners.", 176) { cells(16, 6, 9, GW, GH, null, triangleGrid(true)) }
        P("There is a complication: after perspective division, equal steps on the screen are not equal steps on the surface. The hardware interpolates value / w and 1 / w and then divides. This is **perspective-correct interpolation**.")
        val imgs = remember { fun plane(ok: Boolean) = SoftRaster(120, 100, 0xFF0B1A26.toInt()).also { r ->
            val vp = M4.perspective(rad(55f), 1.2f, .1f, 50f) * M4.lookAt(V3(0f, 1.1f, 2.6f), V3(0f, .1f, 0f))
            val p = listOf(V3(-1.6f, 0f, 1.4f), V3(1.6f, 0f, 1.4f), V3(1.6f, 0f, -4f), V3(-1.6f, 0f, -4f)); val uv = listOf(0f to 1f, 1f to 1f, 1f to 0f, 0f to 0f)
            val v = p.indices.map { i -> val c = vp * V4(p[i].x, p[i].y, p[i].z, 1f); val cc = if (ok) c else c.divided().let { V4(it.x, it.y, it.z, 1f) }; Vtx(cc, p[i], V3(0f, 1f, 0f), uv[i].first, uv[i].second) }
            val sh: (Frag) -> Int = { if (((it.u * 8).toInt() + (it.v * 12).toInt()) % 2 == 0) 0xFFE0E0E0.toInt() else 0xFF3366AA.toInt() }
            r.triangle(v[0], v[1], v[2], false, sh); r.triangle(v[0], v[2], v[3], false, sh) }.image()
            plane(false) to plane(true) }
        Figure("A checkerboard floor made of two triangles. Left: simple interpolation, with a visible break along the diagonal. Right: correct.", 132) { image(imgs.first, 10, 6, 144, 120); image(imgs.second, 166, 6, 144, 120) }
        History("The first PlayStation (1994) had no perspective correction. Floors and walls bend and swim when the camera moves. Developers used many small triangles to hide it.")
        Code("raster.cpp", """
            struct V { float x, y, r, g, b; };              // screen position and color

            float edge(const V& a, const V& b, float x, float y) {
                return (b.x - a.x) * (y - a.y) - (b.y - a.y) * (x - a.x);
            }

            void triangle(Canvas& c, const V& a, const V& b, const V& d) {
                int x0 = int(std::min({a.x, b.x, d.x})), x1 = int(std::max({a.x, b.x, d.x}));
                int y0 = int(std::min({a.y, b.y, d.y})), y1 = int(std::max({a.y, b.y, d.y}));
                float area = edge(a, b, d.x, d.y);
                if (area == 0) return;

                for (int y = y0; y <= y1; ++y)
                    for (int x = x0; x <= x1; ++x) {
                        float px = x + 0.5f, py = y + 0.5f;
                        float u = edge(b, d, px, py) / area;
                        float v = edge(d, a, px, py) / area;
                        float w = edge(a, b, px, py) / area;
                        if (u < 0 || v < 0 || w < 0) continue;      // outside
                        int r  = int(255 * (u * a.r + v * b.r + w * d.r));
                        int g  = int(255 * (u * a.g + v * b.g + w * d.g));
                        int bl = int(255 * (u * a.b + v * b.b + w * d.b));
                        c.set(x, y, 0xFF000000u | r << 16 | g << 8 | bl);
                    }
            }
        """)
    }
}

private fun LazyListScope.l6Pixel() {
    section("Pixel and Fragment Shaders") {
        P("The **pixel shader** runs for each covered pixel and returns its color. Direct3D calls it pixel shader, OpenGL and Vulkan call it **fragment shader**. A **fragment** is a candidate for a pixel: a later test can still reject it.")
        P("Its inputs are the interpolated vertex values, constants (light position, time) and textures. Everything that you see as material, light and surface detail is calculated here.")
        val s = intState(0)
        TryIt("choose another program for the same triangle.")
        Choice(s, "Color", "Stripes", "Distance", "Discard")
        val code = listOf("return float4(p.color, 1);", "float s = step(0.5, frac(p.pos.x / 6));\nreturn float4(p.color * s, 1);", "float d = min(p.w.x, min(p.w.y, p.w.z));\nreturn d < 0.06 ? YELLOW : DARK;", "if (frac(p.pos.y / 8) < 0.5) discard;\nreturn float4(p.color, 1);")
        val img = remember(s.intValue) { pixelImage(192, 108) { x, y ->
            val q = TRI_SCREEN.map { V3(it.x * 6, it.y * 6, 0f) }; val b = barycentric(q[0], q[1], q[2], x + .5f, y + .5f); if (b == null) 0xFF0B1A26.toInt() else { val c = TRI_COL[0] * b.x + TRI_COL[1] * b.y + TRI_COL[2] * b.z
                when (s.intValue) { 0 -> argb(c); 1 -> argb(c * (if ((x / 6f) % 1 >= .5f) 1f else 0f)); 2 -> if (minOf(b.x, b.y, b.z) < .06f) 0xFFFFD54A.toInt() else 0xFF203040.toInt(); else -> if ((y / 8f) % 1 < .5f) 0xFF0B1A26.toInt() else argb(c) } } } }
        Figure("The geometry and the vertex shader are always the same.", 176) { image(img, 16, 6, 288, 162) }
        Code("The pixel shader for this picture", code[s.intValue])
        Practice("The keyword **discard** (clip in HLSL) throws the fragment away. It is used for leaves and fences: a simple rectangle with a texture whose transparent parts are discarded. It can disable the early depth test, so use it only where necessary.")
    }
    section("Cost") {
        P("At 1920 x 1080 there are 2 million pixels. If objects overlap, some pixels are calculated several times. This is **overdraw**. With an overdraw of 3 at 60 FPS, the pixel shader runs 373 million times per second. Each saved instruction counts.")
    }
}

private fun depthScene(test: Boolean): SoftRaster {
    val r = SoftRaster(120, 100, 0xFF0B1A26.toInt()); val vp = M4.perspective(rad(40f), 1.2f, 1f, 20f) * M4.lookAt(V3(1.5f, 2f, 6f), V3(0f, 0f, 0f)); val l = V3(.4f, .8f, .6f).normalized()
    listOf(M4.translate(-.5f, 0f, .6f) * M4.rotY(.3f) to V3(.3f, .6f, 1f), M4.translate(.8f, .2f, -.8f) * M4.rotY(-.5f) to V3(1f, .6f, .25f)).forEach { (m, c) -> if (!test) r.depth.fill(1f); cubeFaces(m).forEach { f -> r.quad(vp, f) { argb(c * (.25f + .75f * maxOf(0f, it.normal dot l))) } } }
    return r
}

private fun LazyListScope.l6Depth() {
    section("Depth Buffers and Depth Testing") {
        P("The **depth buffer** has the same size as the image and stores one depth value for each pixel. At the start of a frame it is filled with the largest value, 1.0. For every new fragment, the **depth test** compares: is it closer than the stored value? If yes, color and depth are written. If no, the fragment is lost.")
        val imgs = remember { Triple(depthScene(false).image(), depthScene(true).image(), depthScene(true).depthImage(.78f, .93f)) }
        Figure("The blue cube is closer but is drawn first. Without the test, the orange cube covers it.", 110) {
            image(imgs.first, 6, 6, 100, 83); image(imgs.second, 110, 6, 100, 83); image(imgs.third, 214, 6, 100, 83); text(56, 99, "no depth test", Pal.red); text(160, 99, "with depth test", Pal.green); text(264, 99, "depth buffer", Pal.white)
        }
        Code("The test in simple words", """
            if (newDepth < depthBuffer[y][x]) {
                depthBuffer[y][x] = newDepth;
                colorBuffer[y][x] = newColor;
            }
        """)
        P("Depth is not distributed evenly. Because of the division by w, most of the precision is close to the camera. With near = 0.1 and far = 1000, the range from 0 to 0.99 is already used up at a distance of 10. Far surfaces that lie close together start to flicker, because rounding decides which one wins. This is **z-fighting**.")
        val near = floatState(.1f)
        TryIt("move the near plane away and see how the values spread.")
        Figure("The depth value in relation to the distance, far plane at 100.", 150) {
            arrow(30, 126, 310, 126, Pal.gray, 1f); arrow(30, 126, 30, 10, Pal.gray, 1f); text(170, 140, "distance 0 to 100", Pal.gray, 9f); text(18, 24, "1", Pal.gray, 9f); text(18, 126, "0", Pal.gray, 9f); line(30, 24, 300, 24, Pal.dim, .8f, true)
            val n = near.floatValue; curve(Pal.yellow, 2f, 200) { t -> val z = n + (100 - n) * t; 30 + z * 2.7f to 126 - 102 * (100f / (100 - n)) * (1 - n / z) }
            val z10 = 100f / (100 - n) * (1 - n / 10f); line(57, 126, 57, 126 - 102 * z10, Pal.green, 1f, true); text(64, 100, "at distance 10: ${z10.f(3)}", Pal.green, 10f, At.Left)
        }
        LabeledSlider("Near plane", near, .05f..5f)
        Practice("Keep the near plane as far away as possible; the far plane matters much less. Modern engines store depth as a 32-bit float with **reversed Z**: near = 1 and far = 0. The higher precision of floats near zero then compensates the uneven distribution almost completely.")
    }
    section("Stencil Buffers") {
        P("The **stencil buffer** stores a small integer, usually 8 bits, for each pixel. It works like a paper stencil: one pass writes numbers into it, and a later pass draws only where the number fits.")
        Figure("1. The mirror area writes a 1. 2. The mirrored scene is drawn only where the stencil is 1.", 122) {
            val inM: (Int, Int) -> Boolean = { c, r -> c in 3..8 && r in 2..8 }
            cells(10, 8, 8, 12, 11) { c, r -> if (inM(c, r)) Pal.green.copy(alpha = .5f) else null }; for (r in 0..10) for (c in 0..11) text(14 + c * 8, 12 + r * 8, if (inM(c, r)) "1" else "0", if (inM(c, r)) Pal.white else Pal.dim, 6f)
            fun ball(x: Int, y: Int) { circle(x, y, 26, Pal.orange) }; rect(112, 8, 96, 88, Color(0xFF22384A)); ball(172, 50); rect(112, 8, 96, 88, Pal.gray, 1f)
            rect(214, 8, 96, 88, Color(0xFF22384A)); clip(238, 24, 48, 56) { rect(238, 24, 48, 56, Color(0xFF35506A)); ball(274, 50) }; rect(238, 24, 48, 56, Pal.yellow, 1.5f)
            text(58, 108, "stencil buffer", Pal.green); text(160, 108, "mirrored scene", Pal.white); text(262, 108, "with stencil test", Pal.white)
        }
        P("Uses: mirrors and portals, outlines around selected objects, clipping of complex shapes in user interfaces, and shadow volumes as in Doom 3 (2004). Depth and stencil are often stored together: 24 bits of depth and 8 bits of stencil fit into 32 bits.")
    }
}

private fun LazyListScope.l6Blend() {
    section("Blending") {
        P("The last step combines the new color with the color in the render target. **Blending** is switched off for opaque objects. For transparent ones it is configured with factors:")
        Code("The general formula", "result = src * srcFactor + dst * dstFactor;")
        val bg = V3(.2f, .35f, .6f)
        val mk: (Int) -> androidx.compose.ui.graphics.ImageBitmap = { m -> pixelImage(60, 60) { x, y ->
            val base = if ((x / 10 + y / 10) % 2 == 0) bg else bg * .6f; val dx = (x - 30) / 28f; val dy = (y - 30) / 28f; val a = sat(1.2f - 1.2f * kotlin.math.sqrt(dx * dx + dy * dy)); val s = V3(1f, .7f, .3f)
            argb(when (m) { 0 -> s * a + base * (1 - a); 1 -> base + s * a; else -> base * lerp(V3(1f, 1f, 1f), s, a) }) } }
        val im = remember { (0..2).map(mk) }
        Figure("The same soft orange spot with three blend modes.", 124) { im.forEachIndexed { i, b -> image(b, 14 + i * 100, 8, 92, 92); text(60 + i * 100, 112, listOf("alpha", "additive", "multiply")[i], Pal.white) } }
        Table(listOf(1f, 1.5f, 1.4f), listOf("Mode", "Formula", "Use"), listOf("Alpha", "src * a + dst * (1 - a)", "Glass, smoke, text"), listOf("Additive", "src + dst", "Fire, light, lasers"), listOf("Multiply", "src * dst", "Colored glass, shadows"))
        P("Transparent objects need special order: first all opaque objects, then the transparent ones from back to front, with the depth **test** on but depth **writing** off. Then a window does not hide the smoke behind it.")
    }
    section("Render Targets") {
        P("A **render target** is the image into which the pipeline writes. It can be the back buffer of the window. It can also be a texture that a later step reads. This is **render to texture**, and almost every modern effect is based on it.")
        Figure("A frame with several passes. The output of one is the input of the next.", 130) {
            box(8, 12, 82, 34, "shadow pass", Pal.blue); box(8, 78, 82, 34, "depth texture", Pal.purple, 9f); box(118, 12, 82, 34, "main pass", Pal.blue); box(118, 78, 82, 34, "HDR image", Pal.purple, 9f); box(228, 12, 84, 34, "post effects", Pal.blue); box(228, 78, 84, 34, "back buffer", Pal.green, 9f)
            for (x in listOf(49, 159, 270)) arrow(x, 47, x, 77, Pal.white); arrow(91, 90, 124, 48, Pal.yellow); arrow(201, 90, 234, 48, Pal.yellow)
        }
        P("One pixel shader can also write into several render targets at the same time, for example color, normal and material. This is the base of deferred rendering (Lesson 10).")
        Practice("In a frame debugger such as RenderDoc or PIX you can stop after each draw call and look at every render target, buffer and shader. It is the best way to understand a pipeline, also that of a finished game.")
    }
}
