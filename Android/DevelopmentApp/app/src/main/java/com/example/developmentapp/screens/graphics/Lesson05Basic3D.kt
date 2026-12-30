package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import java.util.Locale
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

internal val lesson05 = Lesson(5, "Basic 3D Graphics", "Meshes, cameras, projection and visibility", listOf(
    LessonTab("Meshes") { l5Meshes() },
    LessonTab("Buffers") { l5Buffers() },
    LessonTab("Normals") { l5Normals() },
    LessonTab("Spaces") { l5Spaces() },
    LessonTab("Camera") { l5Camera() },
    LessonTab("Projection") { l5Projection() },
    LessonTab("Visibility") { l5Visibility() },
    LessonTab("Other Geometry") { l5Other() },
    LessonTab("Summary") { summary(
        "3D objects are normally surfaces, built from **vertices**, **edges** and **faces**. Together they form a **polygon mesh**.",
        "GPUs use **triangles**: always flat, always convex and easy to rasterize.",
        "A **vertex buffer** stores the points once, an **index buffer** says which three form a triangle.",
        "A vertex goes through several spaces: **local → world → camera → clip → screen**. Each step is a matrix, except the division at the end.",
        "A **virtual camera** does not exist as an object. We move the world in the opposite direction.",
        "**Perspective** divides by the distance, so far things become small. **Orthographic** projection keeps the size.",
        "The **field of view** is the opening angle of the camera. The **frustum** is the volume it can see.",
        "**Depth** decides what is in front. A depth buffer solves it for each pixel.",
        "**Voxels** and **point clouds** are alternatives when a surface is not the best description.") }
))

private fun Float.f(d: Int = 2) = "%.${d}f".format(Locale.US, this)
private fun cam(yaw: Float, pitch: Float, dist: Float, fov: Float = 40f, target: V3 = V3(0f, 0f, 0f)): M4 {
    val y = rad(yaw); val p = rad(pitch)
    return M4.perspective(rad(fov), 1f, .1f, 100f) * M4.lookAt(target + V3(sin(y) * cos(p), sin(p), cos(y) * cos(p)) * dist, target)
}
private val FACE = listOf(Pal.blue, Pal.purple, Pal.green, Pal.orange, Pal.yellow, Pal.red)

private fun LazyListScope.l5Meshes() {
    section("Vertices, Edges and Faces") {
        P("A computer stores a 3D object as a description of its surface. The surface consists of flat pieces:")
        Bullets("A **vertex** (plural vertices) is a point in space.", "An **edge** is the line between two vertices.", "A **face** is a flat area that is limited by edges.")
        Figure("A cube has 8 vertices, 12 edges and 6 faces.", 140) {
            val m = cam(32f, 26f, 6.4f)
            for (i in 0..2) { val v = View3(m, 56f + i * 104, 60f, 68f)
                if (i == 2) solid(cubeFaces(), v, { FACE[it] }) else wire(cubeEdges(), v, if (i == 1) Pal.green else Pal.dim, if (i == 1) 2f else 1f)
                if (i == 0) Cube.corners.forEach { val p = v(it); circle(p.first, p.second, 3.6f, Pal.yellow) }
                text(56 + i * 104, 128, listOf("8 vertices", "12 edges", "6 faces")[i], Pal.white) }
        }
        P("Many connected faces form a **polygon mesh**. A mesh is hollow: it is like a paper model, there is nothing inside. Curved objects are approximated by many small flat faces.")
        val n = floatState(8f)
        TryIt("change the number of segments. Look at the outline: it shows the flat pieces longest.")
        val seg = n.floatValue.toInt()
        val tris = remember(seg) { sphereTriangles(seg / 2 + 1, seg) }
        Figure("A sphere made of ${tris.size} triangles, as a wireframe and with solid faces.", 158) {
            val m = cam(20f, 24f, 5f); val a = View3(m, 82f, 78f, 128f); val b = View3(m, 238f, 78f, 128f)
            tris.forEach { t -> poly(t.map { a(it) }, Pal.green.copy(alpha = .8f), .7f) }; solid(tris, b, { Pal.blue })
        }
        LabeledSlider("Segments", n, 4f..32f) { it.toInt().toString() }
    }
    section("Why Triangles?") {
        P("A **polygon** can have any number of corners. Modeling programs like quads, faces with four corners. But before rendering, everything is split into **triangles**. The reasons:")
        Bullets("Three points are always in one plane. Four points can be twisted, and then it is not clear what the surface looks like.", "A triangle is always convex, without inward corners, so the inside test is simple.", "Values at the corners (color, depth, normal) have exactly one linear interpolation.", "Hardware that must do only one thing can do it extremely fast.")
        Figure("Four corners can describe two different surfaces. Three cannot.", 118) {
            val a = 24f to 80f; val b = 84f to 98f; val c = 130f to 60f; val d = 70f to 24f
            fun q(x: Float, alt: Boolean) { fun p(o: Pair<Float, Float>) = o.first + x to o.second
                if (!alt) { poly(listOf(p(a), p(b), p(d)), Pal.blue.copy(alpha = .35f)); poly(listOf(p(b), p(c), p(d)), Pal.blue.copy(alpha = .65f)); line(p(b).first, p(b).second, p(d).first, p(d).second, Pal.yellow, 1.6f) }
                else { poly(listOf(p(a), p(b), p(c)), Pal.blue.copy(alpha = .65f)); poly(listOf(p(a), p(c), p(d)), Pal.blue.copy(alpha = .35f)); line(p(a).first, p(a).second, p(c).first, p(c).second, Pal.yellow, 1.6f) }
                poly(listOf(p(a), p(b), p(c), p(d)), Pal.white, 1.3f) }
            q(0f, false); q(160f, true); text(82, 110, "folded along one diagonal", Pal.gray, 9f); text(242, 110, "or along the other", Pal.gray, 9f)
        }
        History("It was not always obvious. The Sega Saturn (1994) used quads as its basic shape, and so did NVIDIA's first chip, the NV1 (1995), which drew curved patches. Triangles won, and today all common GPUs are built around them.")
    }
    section("Wireframe and Solid Rendering") {
        P("**Wireframe rendering** draws only the edges. It is cheap: early CAD systems and games such as Elite (1984) used it because the computers could not fill areas fast enough. Today it is a tool for looking at the structure of a mesh.")
        P("**Solid rendering** fills the faces. Now new questions appear: which face is in front, and how bright is it? The rest of this lesson and Lesson 7 answer them.")
    }
}

private fun LazyListScope.l5Buffers() {
    section("Vertex Buffers") {
        P("A **vertex buffer** is an array in GPU memory with one element for each vertex. A vertex usually holds more than its position: the normal, texture coordinates, sometimes a color. These parts are called **attributes**.")
        Figure("The layout of one vertex with 32 bytes. The GPU is told the offset and format of each attribute.", 96) {
            var x = 14f; listOf(Triple("position\n3 x float", 12, Pal.green), Triple("normal\n3 x float", 12, Pal.blue), Triple("uv\n2 x float", 8, Pal.orange)).forEach { (n, b, c) -> box(x, 24, b * 9.1f, 36, n, c, 9f); text(x, 14, "${((x - 14) / 9.1f + .5f).toInt()}", Pal.gray, 9f); x += b * 9.1f }
            text(x, 14, "32", Pal.gray, 9f); arrow(14, 74, x, 74, Pal.yellow, 1f); text(160, 86, "stride = 32 bytes", Pal.yellow, 10f)
        }
    }
    section("Index Buffers") {
        P("Neighboring triangles share vertices. Without sharing, a quad needs 6 vertices although it has only 4 corners. An **index buffer** solves this: it stores three small numbers for each triangle, which point into the vertex buffer.")
        Figure("Two triangles, four vertices, six indices.", 150) {
            val p = listOf(30f to 116f, 130f to 116f, 130f to 26f, 30f to 26f)
            poly(listOf(p[0], p[1], p[2]), Pal.green.copy(alpha = .35f)); poly(listOf(p[0], p[2], p[3]), Pal.blue.copy(alpha = .35f)); poly(p, Pal.white, 1.3f); line(30, 116, 130, 26, Pal.white, 1.3f)
            p.forEachIndexed { i, (x, y) -> circle(x, y, 9, Color(0xFF222222)); circle(x, y, 9, Pal.yellow, 1.3f); text(x, y, "$i", Pal.yellow, 11f) }
            text(236, 18, "vertices", Pal.gray); listOf("0: (0, 0)", "1: (1, 0)", "2: (1, 1)", "3: (0, 1)").forEachIndexed { i, s -> text(236, 34 + i * 14, s, Pal.white, 10f, mono = true) }
            text(236, 98, "indices", Pal.gray); listOf(0, 1, 2, 0, 2, 3).forEachIndexed { i, n -> box(170 + i * 22, 108, 21, 21, "$n", if (i < 3) Pal.green else Pal.blue, 11f) }
        }
        P("In a large closed mesh, each vertex is used by about six triangles, and there are about twice as many triangles as vertices. With 32 bytes per vertex and 4 bytes per index, one million triangles need 96 MB without indices, and only 16 + 12 = 28 MB with them. In addition, the GPU can reuse the result of a vertex that it has just calculated.")
        Code("mesh.cpp", """
            struct Vertex { float px, py, pz, nx, ny, nz, u, v; };

            std::vector<Vertex> vertices = {
                { 0, 0, 0,  0, 0, 1,  0, 1 },
                { 1, 0, 0,  0, 0, 1,  1, 1 },
                { 1, 1, 0,  0, 0, 1,  1, 0 },
                { 0, 1, 0,  0, 0, 1,  0, 0 },
            };
            std::vector<uint32_t> indices = { 0, 1, 2,   0, 2, 3 };

            void forEachTriangle(const std::function<void(Vertex, Vertex, Vertex)>& draw) {
                for (size_t i = 0; i + 2 < indices.size(); i += 3)
                    draw(vertices[indices[i]], vertices[indices[i + 1]], vertices[indices[i + 2]]);
            }
        """)
        Practice("A cube with hard edges needs **24** vertices, not 8. Each corner belongs to three faces with different normals, and a vertex can hold only one normal. If all attributes are the same, vertices can be shared. If one differs, they must be separate.")
    }
}

private fun LazyListScope.l5Normals() {
    section("Surface Normals") {
        P("A **normal** is a vector of length 1 that points straight out of the surface. The mesh stores normals because rendering needs to know how each piece is turned: toward the light or away from it, toward the camera or away.")
        val mode = intState(0); val yaw = floatState(28f)
        TryIt("compare the two kinds of normals.")
        Choice(mode, "One per face", "One per vertex")
        val tris = remember { sphereTriangles(6, 10) }
        Figure(if (mode.intValue == 0) "Face normals: one arrow in the middle of each triangle." else "Vertex normals: one arrow at each corner, the average of the neighboring faces.", 176) {
            val v = View3(cam(yaw.floatValue, 22f, 5.4f), 160f, 88f, 124f); solid(tris, v, { Pal.blue }, outline = Color(0x40000000))
            val eye = V3(sin(rad(yaw.floatValue)), .4f, cos(rad(yaw.floatValue)))
            if (mode.intValue == 0) tris.forEach { t -> val n = ((t[1] - t[0]) cross (t[2] - t[0])).normalized(); val c = (t[0] + t[1] + t[2]) * (1 / 3f); if ((n dot eye) > .25f) arrow3(c, c + n * .32f, v, Pal.yellow, 1.2f) }
            else tris.flatten().toSet().forEach { p -> if ((p dot eye) > .25f) arrow3(p, p + p.normalized() * .32f, v, Pal.green, 1.2f) }
        }
        LabeledSlider("Rotate", yaw, 0f..180f) { "%.0f°".format(it) }
        Bullets("**Face normals**: each triangle has its own. The object looks faceted. Correct for a cube or a crystal.", "**Vertex normals**: stored at the corners and interpolated across the triangle. The object looks round, although the geometry is the same. Correct for a ball or a face.")
    }
    section("Winding Order: Front and Back") {
        P("How does the GPU know which side of a triangle is the outside? From the order of the vertices. If they appear **counter-clockwise** on the screen, you see the front (this is a common convention; the opposite one is also used). From behind, the same three vertices appear clockwise.")
        Figure("The same triangle from the front and from behind.", 118) {
            fun t(x: Int, a: String, b: String, c: Color, s: String) { poly(listOf(x + 0f to 90f, x + 90f to 90f, x + 45f to 16f), c.copy(alpha = .25f)); poly(listOf(x + 0f to 90f, x + 90f to 90f, x + 45f to 16f), c, 1.5f); text(x - 8, 92, "0", Pal.white); text(x + 98, 92, a, Pal.white); text(x + 58, 16, b, Pal.white); text(x + 45, 108, s, c) }
            t(34, "1", "2", Pal.green, "counter-clockwise: front"); t(190, "2", "1", Pal.red, "clockwise: back")
        }
        P("In a closed object, the back sides are always hidden. The GPU can skip them, **back-face culling**, and saves about half of the triangles. When a model has holes or is visible only from the inside, the winding order of some triangles is probably wrong.")
    }
}

private fun LazyListScope.l5Spaces() {
    section("Local, World and Camera Coordinates") {
        P("A vertex has coordinates in several systems, one after the other. Each one makes a different task easy.")
        Figure("The way of a vertex to the screen.", 262) {
            val names = listOf("Local space" to "The object by itself. The origin is its own center.", "World space" to "All objects in one common scene.", "Camera (view) space" to "The camera is at the origin and looks along one axis.", "Clip space" to "The visible volume is a simple box.", "Screen space" to "Pixels and a depth value.")
            val step = listOf("world matrix: place, turn, scale", "view matrix: inverse of the camera", "projection matrix", "divide by w, viewport")
            val c = listOf(Pal.green, Pal.blue, Pal.purple, Pal.orange, Pal.yellow)
            names.forEachIndexed { i, (n, t) -> val y = 6 + i * 52; rect(14, y, 292, 32, c[i].copy(alpha = .15f), r = 4f); rect(14, y, 292, 32, c[i], 1.2f, 4f); text(160, y + 10, n, c[i], 11f, bold = true); text(160, y + 23, t, Pal.white, 9f)
                if (i < 4) { arrow(60, y + 33, 60, y + 50, Pal.white); text(72, y + 42, step[i], Pal.gray, 9.5f, At.Left) } }
        }
        Bullets("**Local coordinates** (object space): an artist creates a chair once, around the origin.", "**World coordinates**: the chair is placed 20 times in a room, each time with another **world matrix**. The mesh exists only once in memory.", "**Camera coordinates**: everything relative to the viewer. Depth is now simply the distance along the view axis.")
        Figure("One local mesh, three world matrices.", 150) {
            val a = View3(cam(30f, 25f, 7f), 52f, 74f, 80f); solid(cubeFaces(), a, { Pal.green }); text(52, 134, "local", Pal.green)
            val v = View3(cam(25f, 32f, 12f, 40f, V3(0f, .4f, 0f)), 212f, 70f, 118f)
            for (i in -4..4) wire(listOf(V3(i.toFloat(), 0f, -4f) to V3(i.toFloat(), 0f, 4f), V3(-4f, 0f, i.toFloat()) to V3(4f, 0f, i.toFloat())), v, Pal.dim, .6f)
            val ms = listOf(M4.translate(-2f, .5f, -1.4f) * M4.scale(.5f, .5f, .5f), M4.translate(1.7f, 1f, -1f) * M4.rotY(.6f) * M4.scale(.4f, 1f, .4f), M4.translate(.2f, .35f, 2f) * M4.rotY(.3f) * M4.scale(1.1f, .35f, .5f))
            ms.forEach { solid(cubeFaces(it), v, { Pal.blue }) }; arrow(94, 70, 116, 70, Pal.white); text(212, 134, "world", Pal.blue)
        }
    }
    section("3D Object Transformations") {
        P("The world matrix is translation * rotation * scale, as in Lesson 4, now with three axes. Objects can also depend on each other: a wheel is defined relative to the car, the car relative to the world. Then world matrix of the wheel = matrix of the car * matrix of the wheel. Lesson 11 uses this for skeletons.")
    }
}

private fun LazyListScope.l5Camera() {
    section("The Virtual Camera") {
        P("A **virtual camera** has a position, a direction in which it looks, and an \"up\" direction. But a GPU has no cameras. It always looks from the origin in a fixed direction. So we do the opposite: instead of moving the camera to the right, we move the whole world to the left.")
        val yaw = floatState(35f); val pitch = floatState(25f); val dist = floatState(7f)
        TryIt("move the camera around the scene.")
        Figure("Left: the scene and the camera, seen from outside. Right: what the camera sees.", 170) {
            val out = View3(cam(20f, 38f, 22f, 40f), 78f, 82f, 122f); val inn = View3(cam(yaw.floatValue, pitch.floatValue, dist.floatValue, 50f, V3(0f, .5f, 0f)), 238f, 82f, 74f)
            val y = rad(yaw.floatValue); val p = rad(pitch.floatValue); val e = V3(sin(y) * cos(p), sin(p), cos(y) * cos(p)) * dist.floatValue + V3(0f, .5f, 0f)
            fun scene(v: View3) { for (i in -3..3) wire(listOf(V3(i.toFloat(), 0f, -3f) to V3(i.toFloat(), 0f, 3f), V3(-3f, 0f, i.toFloat()) to V3(3f, 0f, i.toFloat())), v, Pal.dim, .7f)
                val f = cubeFaces(M4.translate(-1f, .6f, 0f) * M4.scale(.6f, .6f, .6f)) + cubeFaces(M4.translate(1.2f, 1f, -.6f) * M4.scale(.5f, 1f, .5f)); solid(f, v, { if (it < 6) Pal.blue else Pal.orange }) }
            clip(2, 2, 154, 166) { scene(out); val f = (V3(0f, .5f, 0f) - e).normalized(); val r = (f cross V3(0f, 1f, 0f)).normalized(); val u = r cross f; val c = listOf(-1f to -1f, 1f to -1f, 1f to 1f, -1f to 1f).map { (a, b) -> e + f * 1.8f + r * (a * .8f) + u * (b * .8f) }; wire(c.map { e to it } + c.indices.map { c[it] to c[(it + 1) % 4] }, out, Pal.yellow, 1.3f); val q = out(e); circle(q.first, q.second, 3.5f, Pal.yellow) }
            clip(164, 8, 148, 148) { rect(164, 8, 148, 148, Color(0xFF0B1A26)); scene(inn) }; rect(164, 8, 148, 148, Pal.yellow, 1.3f)
        }
        LabeledSlider("Around", yaw, -180f..180f) { "%.0f°".format(it) }; LabeledSlider("Height", pitch, 5f..80f) { "%.0f°".format(it) }; LabeledSlider("Distance", dist, 4f..12f) { it.f(1) }
        Code("camera.cpp", """
            // Right-handed: the camera looks along -z in its own space
            Mat4 lookAt(Vec3 eye, Vec3 target, Vec3 up) {
                Vec3 f = normalize(target - eye);         // forward
                Vec3 r = normalize(cross(f, up));         // right
                Vec3 u = cross(r, f);                     // the exact up direction
                return {{ {  r.x,  r.y,  r.z, -dot(r, eye) },
                          {  u.x,  u.y,  u.z, -dot(u, eye) },
                          { -f.x, -f.y, -f.z,  dot(f, eye) },
                          {  0,    0,    0,    1 } }};
            }
        """)
        P("The rows are the axes of the camera. Multiplying a point with them gives dot products: how far is the point to the right, how far up, how far in front?")
    }
    section("The Viewing Frustum") {
        P("The camera sees a pyramid. We cut off its top at the **near plane** and its bottom at the **far plane**. What remains is the **viewing frustum**. Everything outside is invisible.")
        Figure("The frustum from the side. Green objects are visible, red ones are not.", 150) {
            val e = 30f to 75f; line(30, 75, 300, 5, Pal.dim, 1f, true); line(30, 75, 300, 145, Pal.dim, 1f, true)
            val n = 70f; val f = 270f; fun yy(x: Float) = (x - 30) * 70 / 270
            poly(listOf(n to 75 - yy(n), f to 75 - yy(f), f to 75 + yy(f), n to 75 + yy(n)), Pal.blue.copy(alpha = .15f)); poly(listOf(n to 75 - yy(n), f to 75 - yy(f), f to 75 + yy(f), n to 75 + yy(n)), Pal.blue, 1.4f)
            circle(e.first, e.second, 5, Pal.yellow); text(30, 90, "camera", Pal.yellow, 9f); text(70, 104, "near", Pal.blue, 9f); text(284, 136, "far", Pal.blue, 9f)
            rect(140, 64, 16, 16, Pal.green); rect(210, 92, 18, 18, Pal.green); rect(160, 118, 16, 16, Pal.red); rect(292, 66, 16, 16, Pal.red); rect(90, 14, 16, 16, Pal.red)
        }
        Practice("**Frustum culling**: before drawing, the CPU or GPU tests a simple box or sphere around each object. If it is completely outside, the object is skipped. In a large world this removes most of the work.")
    }
}

private fun LazyListScope.l5Projection() {
    section("Perspective Projection") {
        P("**Perspective projection** imitates the eye: twice as far away means half as large. It follows from similar triangles. A point with height y at distance z appears on the image plane at y / z.")
        Figure("Two equal trees. The one that is twice as far away has half the height on the image plane.", 136) {
            val x0 = 20f; val y0 = 116f; line(x0, y0, 310, y0, Pal.dim, 1f); line(80, 20, 80, 122, Pal.yellow, 1.6f); text(80, 12, "image plane", Pal.yellow, 9f)
            for ((x, c) in listOf(160f to Pal.green, 300f to Pal.orange)) { line(x, y0, x, y0 - 78, c, 3f); circle(x, y0 - 78, 5, c); line(x0, y0, x, y0 - 78, c, .9f, true); val h = 78 * (80 - x0) / (x - x0); line(80, y0, 80, y0 - h, c, 4f); text(86, y0 - h, h.f(0), c, 10f, At.Left) }
            circle(x0, y0, 4, Pal.white); text(20, 130, "eye", Pal.white, 9f); text(160, 130, "distance 140", Pal.gray, 9f); text(290, 130, "distance 280", Pal.gray, 9f)
        }
        P("This division by z is the one operation that a matrix cannot do. So the projection matrix copies the distance into the fourth component w, and the hardware divides by w afterwards.")
    }
    section("A Cube on the Screen, Step by Step") {
        P("Take the corner (1, 1, 1) of a cube with side length 2. The camera is 5 units in front of its center, the vertical field of view is 60 degrees and the picture has 400 x 400 pixels.")
        Table(listOf(.5f, 1.7f, 1.7f), listOf("", "Calculation", "Result"), listOf("1", "Camera space: subtract 5 from z", "(1, 1, -4): 4 units in front"),
            listOf("2", "Scale factor: 1 / tan(30°)", "1.732"), listOf("3", "Divide: 1.732 * 1 / 4", "x = y = 0.433"), listOf("4", "To pixels: (0.433 + 1) * 200", "x = 286.6"), listOf("5", "y points down: (1 - 0.433) * 200", "y = 113.4"))
        P("The corner behind it, (1, 1, -1), is 6 units away: 1.732 / 6 = 0.289, pixel (257.7, 142.3). It lies closer to the center of the image. If you do this for all eight corners and connect them, you have a cube in perspective.")
        val eight = Cube.corners.map { c -> val z = 5 - c.z; val k = 1 / tan(rad(30f)) / z; (c.x * k + 1) * 200 to (1 - c.y * k) * 200 }
        Figure("The eight projected corners, connected by the twelve edges.", 180) {
            val k = 170f / 400; val x0 = 75f; rect(x0, 5, 170, 170, Pal.gray, 1f)
            Cube.edges.forEach { (a, b) -> line(x0 + eight[a].first * k, 5 + eight[a].second * k, x0 + eight[b].first * k, 5 + eight[b].second * k, if (a < 4 && b < 4) Pal.blue else if (a >= 4 && b >= 4) Pal.green else Pal.gray, 1.8f) }
            val p = eight[6]; val q = eight[2]; circle(x0 + p.first * k, 5 + p.second * k, 3.5f, Pal.yellow); circle(x0 + q.first * k, 5 + q.second * k, 3.5f, Pal.orange)
            text(256, 46, "(286.6, 113.4)", Pal.yellow, 9f, At.Left); arrow(254, 48, x0 + p.first * k + 5, 5 + p.second * k, Pal.yellow, .8f); text(256, 84, "(257.7, 142.3)", Pal.orange, 9f, At.Left); arrow(254, 83, x0 + q.first * k + 5, 5 + q.second * k + 2, Pal.orange, .8f)
        }
        Code("cube.cpp", """
            #include <cmath>
            #include <cstdio>

            int main() {
                const float size = 400, distance = 5;
                const float f = 1 / std::tan(60.0f * 3.14159265f / 180 / 2);

                for (int i = 0; i < 8; ++i) {
                    float x = i & 1 ? 1.f : -1.f, y = i & 2 ? 1.f : -1.f, z = i & 4 ? 1.f : -1.f;
                    float depth = distance - z;              // distance in front of the camera
                    float nx = x * f / depth, ny = y * f / depth;
                    float px = (nx + 1) * size / 2, py = (1 - ny) * size / 2;
                    std::printf("(%2.0f,%2.0f,%2.0f) -> pixel (%.1f, %.1f)\n", x, y, z, px, py);
                }
            }
        """)
    }
    section("Perspective, Orthographic, Field of View") {
        P("**Orthographic projection** does not divide. Parallel lines stay parallel and the size does not depend on the distance. It is used for CAD drawings, 2D games, user interfaces, isometric games and the shadow maps of the sun.")
        val yaw = floatState(30f); val fov = floatState(50f); val type = intState(0); val solid = intState(0)
        TryIt("rotate the cube. Change the field of view: the camera moves so that the cube keeps about the same size.")
        Choice(type, "Perspective", "Orthographic"); Choice(solid, "Solid", "Wireframe")
        Figure("The same cubes with different projections.", 196) {
            val fo = rad(fov.floatValue); val d = 2.6f / tan(fo / 2) + 1f
            val proj = if (type.intValue == 0) M4.perspective(fo, 1f, .1f, 100f) else M4.ortho(2.6f, 1f, .1f, 100f)
            val dir = V3(0f, .42f, 1f).normalized(); val v = View3(proj * M4.lookAt(dir * d, V3(0f, 0f, 0f)), 160f, 98f, 96f)
            val ms = listOf(-1.6f, 1.6f).map { M4.rotY(rad(yaw.floatValue)) * M4.translate(0f, 0f, it) * M4.scale(.85f, .85f, .85f) }
            if (solid.intValue == 0) solid(ms.flatMap { cubeFaces(it) }, v, { FACE[it % 6] }) else ms.forEach { wire(cubeEdges(it), v, Pal.green, 1.8f) }
            text(312, 184, if (type.intValue == 0) "camera distance ${d.f(1)}" else "the distance has no effect on the size", Pal.gray, 9f, At.Right)
        }
        LabeledSlider("Rotate", yaw, 0f..360f) { "%.0f°".format(it) }; LabeledSlider("Field of view", fov, 15f..110f) { "%.0f°".format(it) }
        P("The **field of view** (FOV) is the opening angle. A small angle works like a telephoto lens and looks flat. A large one works like a wide-angle lens: strong depth, and distortion near the edges of the picture.")
        Practice("The right value depends on the distance of the viewer from the screen. Console games on a television often use about 60 to 70 degrees horizontally, PC games 90 or more. A value that is too small makes some players feel sick.")
    }
}

private fun LazyListScope.l5Visibility() {
    section("Depth and Visibility") {
        P("Several objects can be projected onto the same pixel. Only the nearest one should be visible. This is the **visibility problem**, and it has two classic solutions.")
        P("The **painter's algorithm** sorts the objects by distance and draws from back to front, so near objects cover far ones. It is simple, but fails when objects overlap in a circle or go through each other. Then no order is correct.")
        Figure("Left: three bars that overlap in a circle. No drawing order is right. Right: two planes that cross.", 132) {
            fun bar(ax: Int, ay: Int, bx: Int, by: Int, c: Color, a: Float, b: Float) { val dx = bx - ax; val dy = by - ay; line(ax + dx * a, ay + dy * a, ax + dx * b, ay + dy * b, c, 15f) }
            bar(26, 112, 134, 92, Pal.red, 0f, 1f); bar(116, 118, 66, 14, Pal.green, 0f, 1f); bar(96, 14, 38, 118, Pal.blue, 0f, 1f); bar(26, 112, 134, 92, Pal.red, 0f, .45f)
            poly(listOf(190f to 30f, 300f to 50f, 300f to 110f, 190f to 90f), Pal.orange.copy(alpha = .8f)); poly(listOf(225f to 12f, 265f to 12f, 265f to 62f + 40, 225f to 62f + 54), Pal.purple.copy(alpha = .85f)); poly(listOf(245f to 40f, 300f to 50f, 300f to 110f, 245f to 100f), Pal.orange); line(245, 40, 245, 100, Pal.white, 1f)
        }
        P("The second solution is the **depth buffer** (z-buffer): a second image that stores, for each pixel, the distance of the nearest surface so far. A new pixel is written only if it is closer. The order does not matter any more, and each pixel is decided separately.")
        val pair = remember { val vp = M4.perspective(rad(40f), 1f, 3f, 20f) * M4.lookAt(V3(2.8f, 3.05f, 6.25f), V3(0f, 0f, 0f)); val r = SoftRaster(140, 140, 0xFF0B1A26.toInt())
            val l = V3(.4f, .8f, .6f).normalized()
            listOf(M4.translate(-.4f, 0f, .5f) * M4.rotY(.4f) to V3(.3f, .6f, 1f), M4.translate(.9f, .3f, -.7f) * M4.rotY(-.3f) * M4.rotX(.5f) to V3(1f, .6f, .25f)).forEach { (m, c) -> cubeFaces(m).forEach { f -> r.quad(vp, f) { argb(c * (.25f + .75f * maxOf(0f, it.normal dot l))) } } }
            r.quad(vp, listOf(V3(-3f, -1.3f, 3f), V3(3f, -1.3f, 3f), V3(3f, -1.3f, -3f), V3(-3f, -1.3f, -3f))) { argb(V3(.3f, .35f, .4f)) }; r.image() to r.depthImage(.42f, .8f) }
        Figure("A color image and its depth buffer. Light = near, dark = far. The cubes go through each other correctly.", 164) { image(pair.first, 12, 6, 142, 142); image(pair.second, 166, 6, 142, 142); text(83, 156, "color", Pal.white); text(237, 156, "depth", Pal.white) }
        History("In 1974, Wolfgang Straßer and Edwin Catmull described the z-buffer independently of each other. It was considered wasteful, because it needs memory for every pixel. When memory became cheap, it won, because it is so simple that it can be built into hardware.")
    }
}

private fun LazyListScope.l5Other() {
    section("Voxels") {
        P("A **voxel** is the 3D version of a pixel: a small cube in a regular grid. Unlike a mesh, a voxel grid also describes the **inside** of an object. It is the natural format for medical scans (CT and MRI), for clouds and smoke, and for worlds that can be destroyed or dug up.")
        val size = floatState(7f)
        TryIt("change the resolution. Memory grows with the third power.")
        val n = size.floatValue.toInt()
        val faces = remember(n) { voxelSphere(n) }
        Figure("A sphere made of voxels: a grid of $n x $n x $n = ${n * n * n} cells.", 170) { solid(faces, View3(cam(32f, 28f, 5.2f), 160f, 84f, 112f), { Pal.green }, outline = Color(0x50000000)) }
        LabeledSlider("Grid size", size, 3f..15f) { it.toInt().toString() }
        P("A grid with 1024 cells in each direction has more than one billion cells. Real systems save memory with trees that do not store empty areas (sparse voxel octrees). Minecraft stores its world as blocks, but it converts them to triangles for drawing.")
    }
    section("Point Clouds") {
        P("A **point cloud** is only a list of points, often with colors, and without any connection between them. Laser scanners (LiDAR) and photogrammetry, which calculates 3D positions from photos, produce them.")
        val pts = remember { (0 until 1500).map { i -> val u = hash(i, 1) * 2 - 1; val a = hash(i, 2) * 2 * PI.toFloat(); val r = sqrt(1 - u * u); if (i % 3 == 0) V3((hash(i, 4) - .5f) * 3.6f, -1f, (hash(i, 5) - .5f) * 3.6f) else V3(r * cos(a), u, r * sin(a)) * .95f } }
        Figure("1500 points from a ball on a floor. There is no surface, only samples.", 160) { val v = View3(cam(30f, 24f, 6f), 160f, 78f, 140f); pts.forEach { val p = v(it); circle(p.first, p.second, .9f, if (it.y <= -.999f) Pal.orange else Pal.cyan) } }
        P("A newer relative is **Gaussian splatting** (2023): each point is a soft, colored ellipsoid instead of a dot. Millions of them can reproduce a photographed place very realistically in real time.")
    }
    section("Comparison") {
        Table(listOf(1f, 1.4f, 1.4f), listOf("", "Strong", "Weak"), listOf("Triangle mesh", "Fast on every GPU, exact flat surfaces, small", "No inside, difficult to cut or join"), listOf("Voxels", "Inside, destruction, simple to change", "Memory, blocky"), listOf("Point cloud", "Direct from scanners", "Holes, no surface"),
            listOf("Curved patches (NURBS)", "Exact curves, for CAD", "Must be converted to triangles"), listOf("Distance fields", "Smooth merging, simple formulas", "Slow for complex shapes"))
    }
}

private fun voxelSphere(n: Int): List<List<V3>> {
    fun on(x: Int, y: Int, z: Int): Boolean { val c = (n - 1) / 2f; val r = n / 2f; return x in 0 until n && y in 0 until n && z in 0 until n && (x - c) * (x - c) + (y - c) * (y - c) + (z - c) * (z - c) <= r * r }
    val s = 1f / n; val out = ArrayList<List<V3>>()
    val dirs = listOf(Triple(0, 0, 1), Triple(0, 0, -1), Triple(1, 0, 0), Triple(-1, 0, 0), Triple(0, 1, 0), Triple(0, -1, 0))
    for (x in 0 until n) for (y in 0 until n) for (z in 0 until n) if (on(x, y, z)) {
        val m = M4.translate((2 * x + 1) * s - 1, (2 * y + 1) * s - 1, (2 * z + 1) * s - 1) * M4.scale(s, s, s)
        dirs.forEachIndexed { i, (dx, dy, dz) -> if (!on(x + dx, y + dy, z + dz)) out += Cube.faces[i].map { m.point(Cube.corners[it]) } }
    }
    return out
}
