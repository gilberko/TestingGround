package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import java.util.Locale
import kotlin.math.acos
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

internal val lesson04 = Lesson(4, "Graphics Mathematics", "Vectors, matrices, transformations and quaternions", listOf(
    LessonTab("Vectors") { l4Vectors() },
    LessonTab("Dot and Cross") { l4Dot() },
    LessonTab("Matrices") { l4Matrices() },
    LessonTab("Coordinates") { l4Coordinates() },
    LessonTab("Transforms") { l4Transforms() },
    LessonTab("Interpolation") { l4Interpolation() },
    LessonTab("Quaternions") { l4Quaternions() },
    LessonTab("Summary") { summary(
        "A **vector** is a direction with a length. The difference of two positions is the vector between them: target - start.",
        "**Normalize** a vector (length 1) when only the direction matters.",
        "The **dot product** tells how much two directions agree: 1 same, 0 perpendicular, -1 opposite. Lighting is based on it.",
        "The **cross product** gives a vector perpendicular to two others. It is used for surface normals.",
        "A **matrix** stores a transformation. Its columns show where the axes go. Multiplying matrices combines transformations, and the order matters.",
        "**Homogeneous coordinates** add a fourth number, w. With w = 1 translation works, with w = 0 it is ignored, and dividing by w gives perspective.",
        "**Linear interpolation**, a + (b - a) * t, blends positions, colors and almost everything else.",
        "A **quaternion** stores a 3D rotation in four numbers. It combines and interpolates rotations without gimbal lock.") }
))

private fun Float.f(d: Int = 2) = "%.${d}f".format(Locale.US, this)

private fun LazyListScope.l4Vectors() {
    section("What Is a Vector?") {
        P("A **vector** is an arrow: it has a direction and a length, but no fixed place. In 2D it has two numbers (x, y), in 3D three (x, y, z). We use the same numbers for two different things:")
        Bullets("A **position**: where something is, measured from the origin.", "A **direction or movement**: how to go from one place to another, for example a speed or the direction of light.")
        P("Nothing in the data tells you which one it is. Mixing them up is a common source of bugs.")
    }
    section("Addition and Subtraction") {
        P("**Addition** puts one arrow after the other. Position + movement = new position. This one line moves every object in every game: position = position + velocity * time.")
        P("**Subtraction** gives the arrow between two points. **target - start** points from the start to the target. Think of \"end minus beginning\".")
        val p = remember { mutableStateListOf(Offset(150f, 60f), Offset(110f, 130f)) }
        TryIt("drag the ends of a and b.")
        DragFigure("The origin is at the bottom left. Dashed: the arrows for a + b and a - b.", 190, p, { i, o -> p[i] = o }) {
            val o = Offset(40f, 165f); val a = p[0] - o; val b = p[1] - o; val s = o + a + b
            for (i in 0..14) line(o.x + i * 20 - 40, 4, o.x + i * 20 - 40, 186, Pal.dim, .5f); for (i in 0..9) line(0, 5 + i * 20, 320, 5 + i * 20, Pal.dim, .5f)
            line(p[0].x, p[0].y, s.x, s.y, Pal.blue.copy(alpha = .6f), 1f, true); line(p[1].x, p[1].y, s.x, s.y, Pal.red.copy(alpha = .6f), 1f, true)
            arrow(o.x, o.y, s.x, s.y, Pal.green, 2f, true); arrow(p[1].x, p[1].y, p[0].x, p[0].y, Pal.yellow, 2f, true)
            arrow(o.x, o.y, p[0].x, p[0].y, Pal.red, 2.5f); arrow(o.x, o.y, p[1].x, p[1].y, Pal.blue, 2.5f)
            p.forEach { circle(it.x, it.y, 8, Pal.white.copy(alpha = .2f)) }
            text(p[0].x - 12, p[0].y, "a", Pal.red, 13f, bold = true); text(p[1].x - 4, p[1].y - 14, "b", Pal.blue, 13f, bold = true); text(s.x + 4, s.y - 10, "a + b", Pal.green, 11f)
            text((p[0].x + p[1].x) / 2 + 20, (p[0].y + p[1].y) / 2, "a - b", Pal.yellow, 11f)
            text(312, 176, "a = (${(a.x / 20).f(1)}, ${(-a.y / 20).f(1)})   b = (${(b.x / 20).f(1)}, ${(-b.y / 20).f(1)})", Pal.white, 10f, At.Right, mono = true)
        }
    }
    section("Length and Normalization") {
        P("The **length** comes from the theorem of Pythagoras: sqrt(x² + y² + z²). The length of target - start is the distance between them.")
        P("Often only the direction is interesting. **Normalization** divides a vector by its length. The result is a **unit vector** with length 1.")
        Figure("Without normalization, diagonal movement (1, 1) is 41% faster than movement along an axis. A known bug in many first games.", 134) {
            circle(90, 70, 50, Pal.dim, 1f); arrow(90, 70, 140, 70, Pal.green, 2.2f); arrow(90, 70, 140, 20, Pal.red, 2.2f); text(148, 16, "length 1.41", Pal.red, 10f, At.Left); text(146, 70, "length 1", Pal.green, 10f, At.Left)
            circle(240, 80, 40, Pal.dim, 1f); arrow(240, 80, 280, 80, Pal.green, 2.2f); arrow(240, 80, 268.3f, 51.7f, Pal.green, 2.2f); text(240, 34, "normalized", Pal.green, 10f)
        }
        Code("vector.h", """
            struct Vec3 { float x, y, z; };

            Vec3  operator+(Vec3 a, Vec3 b)  { return { a.x + b.x, a.y + b.y, a.z + b.z }; }
            Vec3  operator-(Vec3 a, Vec3 b)  { return { a.x - b.x, a.y - b.y, a.z - b.z }; }
            Vec3  operator*(Vec3 a, float s) { return { a.x * s, a.y * s, a.z * s }; }
            float dot(Vec3 a, Vec3 b)        { return a.x * b.x + a.y * b.y + a.z * b.z; }
            Vec3  cross(Vec3 a, Vec3 b) {
                return { a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x };
            }
            float length(Vec3 v)    { return std::sqrt(dot(v, v)); }
            Vec3  normalize(Vec3 v) {
                float l = length(v);
                return l > 0 ? v * (1 / l) : v;              // a zero vector has no direction
            }

            // Move an enemy toward the player, independent of the frame rate
            Vec3 chase(Vec3 enemy, Vec3 player, float speed, float dt) {
                return enemy + normalize(player - enemy) * (speed * dt);
            }
        """)
        Practice("The square root is not always needed. To check if an object is closer than 10, compare the squared length with 100.")
    }
}

private fun LazyListScope.l4Dot() {
    section("The Dot Product: How Similar Are Two Directions?") {
        P("Multiply the components and add: a.x * b.x + a.y * b.y + a.z * b.z. The result is one number. For unit vectors it is the cosine of the angle between them.")
        val p = remember { mutableStateListOf(Offset(177f, 50f)) }
        TryIt("drag the end of the yellow arrow around the circle.")
        DragFigure("The green line is the shadow (projection) of L on the direction N. Its length is the dot product.", 186, p, { _, o -> val c = Offset(120f, 100f); val q = o - c; if (q.getDistance() > 1f) p[0] = c + q / q.getDistance() * 76f }) {
            val c = Offset(120f, 100f); val d = (p[0] - c).let { if (it.getDistance() < 1f) Offset(1f, 0f) else it / it.getDistance() }; val dt = -d.y; val e = c + d * 76f
            circle(c.x, c.y, 76, Pal.dim, 1f); arrow(c.x, c.y, c.x, c.y - 76, Pal.blue, 2.5f); text(c.x - 12, c.y - 70, "N", Pal.blue, 12f, bold = true)
            line(e.x, e.y, c.x, c.y - dt * 76, Pal.gray, 1f, true); line(c.x, c.y, c.x, c.y - dt * 76, if (dt >= 0) Pal.green else Pal.red, 5f)
            arrow(c.x, c.y, e.x, e.y, Pal.yellow, 2.5f); circle(e.x, e.y, 9, Pal.yellow.copy(alpha = .25f)); text(e.x + d.x * 14, e.y + d.y * 14, "L", Pal.yellow, 12f, bold = true)
            val deg = Math.toDegrees(acos(dt.coerceIn(-1f, 1f)).toDouble()).roundToInt()
            text(222, 110, "angle ${deg}°", Pal.white, 11f, At.Left); text(222, 128, "dot = ${dt.f()}", if (dt >= 0) Pal.green else Pal.red, 13f, At.Left, bold = true)
            val b = sat(dt); rect(222, 142, 40, 24, Color(b, b * .9f, b * .6f)); rect(222, 142, 40, 24, Pal.gray, 1f); text(268, 154, "light", Pal.gray, 10f, At.Left)
        }
        Table(listOf(1f, 2f), listOf("Result", "Meaning (unit vectors)"), listOf("1", "Same direction"), listOf("0", "Perpendicular"), listOf("-1", "Opposite directions"), listOf("> 0", "The angle is less than 90°"))
        P("Where it is used:")
        Bullets("**Lighting**: the dot product of surface direction and light direction is the brightness (Lesson 7).", "**Visibility**: is the enemy in front of me? dot(forward, enemy - me) > 0.", "**Back-face culling**: does this triangle face the camera?", "**Projection**: how far does the player move along a wall?")
    }
    section("The Cross Product: a Perpendicular Vector") {
        P("The **cross product** of two 3D vectors is a new vector that is perpendicular to both. Its length is the area of the parallelogram between them.")
        val turn = floatState(35f); val open = floatState(70f)
        TryIt("change the angle between a and b. When they are parallel, there is no unique perpendicular direction and the result is zero.")
        Figure("a x b is perpendicular to the plane of a and b.", 190) {
            val v = View3(M4.perspective(rad(40f), 1f, .1f, 50f) * M4.lookAt(V3(3.4f * sin(rad(turn.floatValue)), 2.2f, 3.4f * cos(rad(turn.floatValue))), V3(.3f, .45f, 0f)), 160f, 95f, 98f)
            val o = V3(0f, 0f, 0f); val a = V3(1.2f, 0f, 0f); val an = rad(open.floatValue); val b = V3(1.2f * cos(an), 0f, -1.2f * sin(an)); val c = (a cross b)
            for (i in -3..3) { val k = i * .5f; wire(listOf(V3(k, 0f, -1.5f) to V3(k, 0f, 1.5f), V3(-1.5f, 0f, k) to V3(1.5f, 0f, k)), v, Pal.dim, .6f) }
            poly(listOf(o, a, a + b, b).map { v(it) }, Pal.gray.copy(alpha = .3f))
            arrow3(o, a, v, Pal.red, 2.5f); arrow3(o, b, v, Pal.blue, 2.5f); if (c.length > .05f) arrow3(o, c, v, Pal.green, 2.5f)
            fun lab(p: V3, t: String, col: Color) { val q = v(p); text(q.first + 8, q.second - 6, t, col, 12f, bold = true) }
            lab(a, "a", Pal.red); lab(b, "b", Pal.blue); lab(c, "a x b", Pal.green); text(312, 178, "length = ${c.length.f()}", Pal.white, 10f, At.Right)
        }
        LabeledSlider("Angle a-b", open, 0f..180f) { "%.0f°".format(it) }
        LabeledSlider("View", turn, 0f..90f) { "%.0f°".format(it) }
        P("The order matters: b x a points in the opposite direction. The **right-hand rule** helps: point the index finger along a and the middle finger along b, and the thumb shows a x b. This is for right-handed coordinate systems.")
    }
    section("Surface Normals") {
        P("A **normal** is a unit vector that points straight away from a surface. Light, reflections and collisions need it. For a triangle, take two edges and calculate their cross product.")
        Figure("The normal of a triangle comes from two of its edges.", 142) {
            val a = 70f to 116f; val b = 230f to 124f; val c = 170f to 52f
            poly(listOf(a, b, c), Pal.blue.copy(alpha = .3f)); poly(listOf(a, b, c), Pal.blue, 1.4f)
            arrow(70, 116, 228, 123.9f, Pal.red, 2f); arrow(70, 116, 168, 53.5f, Pal.orange, 2f); arrow(157, 97, 144, 18, Pal.green, 2.5f)
            text(58, 122, "A", Pal.white, 11f); text(240, 126, "B", Pal.white, 11f); text(178, 46, "C", Pal.white, 11f); text(150, 132, "B - A", Pal.red, 10f); text(96, 76, "C - A", Pal.orange, 10f); text(154, 20, "normal", Pal.green, 11f, At.Left)
        }
        Code("normal.cpp", """
            Vec3 triangleNormal(Vec3 a, Vec3 b, Vec3 c) {
                return normalize(cross(b - a, c - a));
            }
        """)
    }
}

private fun LazyListScope.l4Matrices() {
    section("What Is a Matrix?") {
        P("A **matrix** is a table of numbers. In graphics, think of it as a stored transformation: a machine that takes a vector and returns a new one. The same machine is used for every point of an object.")
        P("The easiest way to read a matrix: its **columns show where the axes go**. The first column is the new place of (1, 0), the second the new place of (0, 1).")
        val a = floatState(1f); val b = floatState(0.5f); val c = floatState(-0.3f); val d = floatState(1.2f)
        TryIt("change the four numbers. Red shows the first column, green the second.")
        Figure("A 2 x 2 matrix deforms the whole grid. Straight lines stay straight and parallel lines stay parallel.", 200) {
            val ox = 110f; val oy = 120f; val k = 36f
            fun t(x: Float, y: Float) = ox + (a.floatValue * x + c.floatValue * y) * k to oy - (b.floatValue * x + d.floatValue * y) * k
            clip(2, 2, 214, 196) {
                for (i in -4..4) { line(ox + i * k, 0, ox + i * k, 200, Pal.dim, .5f); line(0, oy + i * k, 220, oy + i * k, Pal.dim, .5f)
                    val p = t(i.toFloat(), -4f); val q = t(i.toFloat(), 4f); line(p.first, p.second, q.first, q.second, Pal.blue.copy(alpha = .4f), .8f)
                    val r = t(-4f, i.toFloat()); val s = t(4f, i.toFloat()); line(r.first, r.second, s.first, s.second, Pal.blue.copy(alpha = .4f), .8f) }
                poly(listOf(t(0f, 0f), t(1f, 0f), t(1f, 1f), t(0f, 1f)), Pal.yellow.copy(alpha = .35f))
                val x = t(1f, 0f); val y = t(0f, 1f); arrow(ox, oy, x.first, x.second, Pal.red, 2.5f); arrow(ox, oy, y.first, y.second, Pal.green, 2.5f)
            }
            rect(228, 50, 82, 50, Pal.gray, 1f, 4f); text(250, 64, a.floatValue.f(), Pal.red, 12f, mono = true); text(250, 86, b.floatValue.f(), Pal.red, 12f, mono = true)
            text(288, 64, c.floatValue.f(), Pal.green, 12f, mono = true); text(288, 86, d.floatValue.f(), Pal.green, 12f, mono = true)
            text(269, 116, "area x ${(a.floatValue * d.floatValue - b.floatValue * c.floatValue).f()}", Pal.yellow, 10f)
        }
        LabeledSlider("x axis: x", a, -2f..2f); LabeledSlider("x axis: y", b, -2f..2f); LabeledSlider("y axis: x", c, -2f..2f); LabeledSlider("y axis: y", d, -2f..2f)
        P("The change of the area is the **determinant**. If it is 0, the grid collapses into a line and the transformation cannot be reversed. If it is negative, the image is mirrored.")
    }
    section("Matrix Multiplication") {
        P("Applying a matrix to a vector: each result component is the dot product of one row with the vector. Multiplying two matrices does the same for each column of the second one.")
        Figure("The marked result is row 1 times column 2: 1 * 5 + 2 * 7 = 19.", 96) {
            fun m(x: Int, v: List<Int>, hl: Set<Int>, c: Color) { rect(x, 18, 66, 58, Pal.gray, 1f, 4f); v.forEachIndexed { i, n -> text(x + 18 + (i % 2) * 30, 34 + (i / 2) * 26, "$n", if (i in hl) c else Pal.gray, 14f, bold = i in hl, mono = true) } }
            m(20, listOf(1, 2, 3, 4), setOf(0, 1), Pal.red); text(98, 47, "x", Pal.white, 14f); m(112, listOf(6, 5, 8, 7), setOf(1, 3), Pal.blue); text(196, 47, "=", Pal.white, 14f); m(214, listOf(22, 19, 50, 43), setOf(1), Pal.yellow)
            text(53, 88, "A", Pal.white); text(145, 88, "B", Pal.white); text(247, 88, "A x B", Pal.white)
        }
        P("The important meaning: **A x B is one matrix that does B first and then A**. An object with 100,000 points that must be scaled, rotated, moved and projected needs only one multiplication per point. We combine the matrices once, before we start.")
        Code("matrix.cpp", """
            struct Vec4 { float x, y, z, w; };
            struct Mat4 { float m[4][4]; };                 // m[row][column]

            Mat4 operator*(const Mat4& a, const Mat4& b) {
                Mat4 r{};
                for (int i = 0; i < 4; ++i)
                    for (int j = 0; j < 4; ++j)
                        for (int k = 0; k < 4; ++k)
                            r.m[i][j] += a.m[i][k] * b.m[k][j];
                return r;
            }
            Vec4 operator*(const Mat4& a, Vec4 v) {
                auto row = [&](int i) {
                    return a.m[i][0] * v.x + a.m[i][1] * v.y + a.m[i][2] * v.z + a.m[i][3] * v.w;
                };
                return { row(0), row(1), row(2), row(3) };
            }
        """)
        Practice("Two conventions exist. In this course vectors are columns, v' = M * v, and the matrix on the right acts first. DirectXMath and many Direct3D samples use row vectors, v' = v * M, and the matrix on the left acts first. In addition, HLSL expects matrices column by column in memory by default. If your scene is empty or distorted, a missing transpose is the first suspect.")
    }
}

private fun LazyListScope.l4Coordinates() {
    section("Coordinate Systems") {
        P("A **coordinate system** is an origin plus axes. The same point has different numbers in different systems, as a house can be described as \"second on the left\" or by latitude and longitude.")
        Figure("One star, two coordinate systems. It is at (6, 4) in the world and at (2, 1) for the robot, which has its own position and rotation.", 168) {
            val o = 30f to 150f; val k = 24f
            for (i in 0..11) line(o.first + i * k, 10, o.first + i * k, 150, Pal.dim, .5f); for (i in 0..5) line(30, 150 - i * k, 300, 150 - i * k, Pal.dim, .5f)
            arrow(30, 150, 300, 150, Pal.gray); arrow(30, 150, 30, 8, Pal.gray); text(306, 158, "x", Pal.gray); text(20, 12, "y", Pal.gray)
            // robot frame: origin R, angle t, star = R + rot(t) * (2, 1)
            val t = rad(24f); val rx = 6 - (2 * cos(t) - 1 * sin(t)); val ry = 4 - (2 * sin(t) + 1 * cos(t))
            fun w(x: Float, y: Float) = 30 + x * k to 150 - y * k
            val r = w(rx, ry); val ax = w(rx + 3 * cos(t), ry + 3 * sin(t)); val ay = w(rx - 2 * sin(t), ry + 2 * cos(t)); val s = w(6f, 4f)
            arrow(r.first, r.second, ax.first, ax.second, Pal.red, 2f); arrow(r.first, r.second, ay.first, ay.second, Pal.green, 2f); circle(r.first, r.second, 4, Pal.blue)
            circle(s.first, s.second, 5, Pal.yellow); text(s.first + 8, s.second - 10, "world (6, 4)", Pal.white, 10f, At.Left); text(s.first + 8, s.second + 4, "robot (2, 1)", Pal.blue, 10f, At.Left); text(r.first, r.second + 14, "robot", Pal.blue)
        }
        P("A matrix converts between systems. Moving an object and changing the coordinate system are the same calculation, seen from two sides. That is why the camera, which is only another coordinate system, is also a matrix.")
    }
    section("Left-Handed and Right-Handed") {
        P("In 3D, x can point right and y up, but z can point toward you or away from you. In a **right-handed** system z comes toward you, in a **left-handed** one it goes into the screen.")
        Figure("The same x and y, opposite z.", 126) {
            for ((x, l) in listOf(70 to false, 220 to true)) { arrow(x, 80, x + 56, 80, Pal.red, 2f); arrow(x, 80, x, 20, Pal.green, 2f); if (l) arrow(x, 80, x + 34, 50, Pal.blue, 2f) else arrow(x, 80, x - 34, 106, Pal.blue, 2f)
                text(x + 64, 80, "x", Pal.red); text(x - 8, 20, "y", Pal.green); text(if (l) x + 42 else x - 42, if (l) 46 else 104, "z", Pal.blue); text(x + 20, 118, if (l) "left-handed" else "right-handed", Pal.white) }
        }
        Table(listOf(1.2f, 1.6f), listOf("System", "Convention"), listOf("OpenGL (classic)", "Right-handed, y up"), listOf("Direct3D (classic)", "Left-handed, y up"), listOf("Unity", "Left-handed, y up"), listOf("Unreal Engine", "Left-handed, z up"), listOf("Blender", "Right-handed, z up"))
        P("With shaders you can use any convention. But data from another program can arrive lying on its side or mirrored. This is the reason.")
    }
    section("Homogeneous Coordinates") {
        P("There is a problem: a 3 x 3 matrix can rotate and scale, but it can never **move** anything, because a matrix always maps (0, 0, 0) to (0, 0, 0). The solution is a fourth component, **w**.")
        Figure("The last column of a 4 x 4 matrix holds the translation. It is multiplied by w.", 124) {
            val v = listOf("1", "0", "0", "tx", "0", "1", "0", "ty", "0", "0", "1", "tz", "0", "0", "0", "1")
            rect(14, 14, 128, 92, Pal.gray, 1f, 4f); v.forEachIndexed { i, s -> text(30 + (i % 4) * 32, 26 + (i / 4) * 22, s, if (i % 4 == 3 && i < 12) Pal.yellow else Pal.white, 12f, mono = true) }
            fun col(x: Int, l: List<String>, w: Int, c: Color) { rect(x, 14, w, 92, Pal.gray, 1f, 4f); l.forEachIndexed { i, s -> text(x + w / 2, 26 + i * 22, s, if (i == 3) c else Pal.white, 12f, mono = true) } }
            text(152, 60, "x", Pal.gray, 12f); col(162, listOf("x", "y", "z", "w"), 26, Pal.yellow); text(200, 60, "=", Pal.white, 14f); col(212, listOf("x + tx * w", "y + ty * w", "z + tz * w", "w"), 96, Pal.yellow)
        }
        Bullets("**w = 1**: a position. Translation works.", "**w = 0**: a direction. Translation has no effect, which is correct: moving a house does not change the direction \"north\".",
            "**Other values** appear in perspective projection. The real position is then (x/w, y/w, z/w). The division makes distant things small (Lesson 5).")
    }
}

private val SHIP = listOf(0f to 26f, 16f to -18f, 0f to -9f, -16f to -18f)

private fun LazyListScope.l4Transforms() {
    section("Translation, Rotation, Scaling") {
        P("**Translation** moves, **rotation** turns, **scaling** changes the size. Together they are the state of almost every object in a scene: where it is, how it is turned, how large it is.")
        val tx = floatState(30f); val ty = floatState(15f); val r = floatState(30f); val sx = floatState(1.3f); val sy = floatState(1.3f)
        TryIt("change the parameters and watch the matrix.")
        Figure("The matrix is T * R * S: first scale, then rotate, then move.", 250) {
            val cx = 160f; val cy = 92f; val m = M4.translate(tx.floatValue, ty.floatValue) * M4.rotZ(rad(r.floatValue)) * M4.scale(sx.floatValue, sy.floatValue)
            for (i in -8..8) line(cx + i * 20, 4, cx + i * 20, 180, if (i == 0) Pal.gray else Pal.dim, .5f); for (i in -4..4) line(0, cy + i * 20, 320, cy + i * 20, if (i == 0) Pal.gray else Pal.dim, .5f)
            clip(2, 2, 316, 180) {
                poly(SHIP.map { cx + it.first to cy - it.second }, Pal.gray, 1f)
                val q = SHIP.map { m.point(V3(it.first, it.second, 0f)) }.map { cx + it.x to cy - it.y }; poly(q, Pal.yellow.copy(alpha = .4f)); poly(q, Pal.yellow, 1.8f)
                val o = m.point(V3(0f, 0f, 0f)); val ex = m.point(V3(26f, 0f, 0f)); val ey = m.point(V3(0f, 26f, 0f)); arrow(cx + o.x, cy - o.y, cx + ex.x, cy - ex.y, Pal.red, 2f); arrow(cx + o.x, cy - o.y, cx + ey.x, cy - ey.y, Pal.green, 2f)
            }
            for (i in 0..2) { val row = listOf(m[i, 0], m[i, 1], m[i, 3]); if (i < 2) row.forEachIndexed { k, v -> text(150 + k * 56, 198 + i * 16, v.f(), listOf(Pal.red, Pal.green, Pal.yellow)[k], 11f, At.Right, mono = true) } else listOf("0", "0", "1").forEachIndexed { k, v -> text(150 + k * 56, 230, v, Pal.gray, 11f, At.Right, mono = true) } }
            rect(100, 188, 172, 52, Pal.gray, 1f, 4f); text(90, 214, "M =", Pal.white, 12f, At.Right)
        }
        LabeledSlider("Move x", tx, -120f..120f) { it.f(0) }; LabeledSlider("Move y", ty, -60f..60f) { it.f(0) }; LabeledSlider("Rotate", r, -180f..180f) { "%.0f°".format(it) }
        LabeledSlider("Scale x", sx, 0.3f..2.5f); LabeledSlider("Scale y", sy, 0.3f..2.5f)
        Code("transform.cpp", """
            Mat4 translation(float x, float y, float z) {
                return {{ {1, 0, 0, x}, {0, 1, 0, y}, {0, 0, 1, z}, {0, 0, 0, 1} }};
            }
            Mat4 scaling(float x, float y, float z) {
                return {{ {x, 0, 0, 0}, {0, y, 0, 0}, {0, 0, z, 0}, {0, 0, 0, 1} }};
            }
            Mat4 rotationZ(float a) {
                float c = std::cos(a), s = std::sin(a);
                return {{ {c, -s, 0, 0}, {s, c, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1} }};
            }

            // Read from right to left: scale, rotate, move
            Mat4 world(Vec3 pos, float angle, float size) {
                return translation(pos.x, pos.y, pos.z) * rotationZ(angle) * scaling(size, size, size);
            }
        """)
        Practice("Normals need extra care. If an object is scaled differently in x and y, its normals must be multiplied by the **inverse transpose** of the matrix. Otherwise they are not perpendicular to the surface any more, and the lighting is wrong.")
    }
}

private fun LazyListScope.l4Interpolation() {
    section("Linear Interpolation") {
        P("**Linear interpolation**, or **lerp**, calculates a value between two others: a + (b - a) * t. For t = 0 the result is a, for t = 1 it is b, for t = 0.5 the middle.")
        val t = floatState(0.3f)
        TryIt("move t. The same formula works for positions, colors and sizes.")
        Figure("One t, three uses. The last row uses a smooth curve for t.", 170) {
            val k = t.floatValue
            line(40, 24, 280, 24, Pal.gray, 1.2f); circle(40, 24, 4, Pal.white); circle(280, 24, 4, Pal.white); circle(lerp(40f, 280f, k), 24, 7, Pal.yellow); text(24, 24, "a", Pal.white); text(296, 24, "b", Pal.white)
            val a = V3(1f, .3f, .2f); val b = V3(.2f, .5f, 1f); for (i in 0..47) { val c = lerp(a, b, i / 47f); rect(40 + i * 5, 50, 5.3f, 18, Color(c.x, c.y, c.z)) }; line(lerp(40f, 280f, k), 46, lerp(40f, 280f, k), 72, Pal.white, 2f)
            for (i in 0..4) circle(40 + i * 60, 98, lerp(4f, 16f, i / 4f), Pal.dim, 1f); circle(lerp(40f, 280f, k), 98, lerp(4f, 16f, k), Pal.green)
            line(40, 136, 280, 136, Pal.gray, 1.2f); circle(lerp(40f, 280f, smooth(k)), 136, 7, Pal.orange); text(160, 156, "smoothstep: t * t * (3 - 2 * t) = ${smooth(k).f()}", Pal.orange, 10f)
        }
        LabeledSlider("t", t, 0f..1f)
        P("The GPU interpolates all the time. A triangle has values only at its three corners. For each pixel in between, the hardware calculates a mixture of the three: this is lerp with three weights instead of two (Lesson 6).")
        P("Linear motion looks mechanical, because it starts and stops suddenly. Replace t by a curve that starts and ends slowly, and it looks natural. User interfaces call this **easing**.")
    }
    section("Bilinear Interpolation") {
        P("With four neighbors in a grid, interpolate two times horizontally and then once vertically. This is **bilinear interpolation**, the standard method for enlarging images and reading textures.")
        val img = remember { val c = listOf(V3(1f, .2f, .2f), V3(1f, .9f, .2f), V3(.2f, .4f, 1f), V3(.2f, .9f, .5f)); pixelImage(64, 64) { x, y -> argb(lerp(lerp(c[0], c[1], x / 63f), lerp(c[2], c[3], x / 63f), y / 63f)) } }
        Figure("Four colors at the corners, everything else is calculated.", 126) { image(img, 105, 8, 110, 110, smooth = true); for ((x, y) in listOf(105 to 8, 215 to 8, 105 to 118, 215 to 118)) circle(x, y, 5, Pal.white, 1.5f) }
    }
}

private fun LazyListScope.l4Quaternions() {
    section("The Problem with Three Angles") {
        P("A rotation in 3D can be described by three angles: yaw, pitch and roll, the **Euler angles**. They are easy to understand, but have two weaknesses.")
        Bullets("**Gimbal lock**: if pitch is 90°, yaw and roll turn around the same axis. One degree of freedom is lost and the movement jumps.", "**Bad interpolation**: changing three angles separately produces strange, curved movements.")
        Figure("Normally there are three different axes. When the middle ring is turned by 90°, two of them become equal.", 128) {
            oval(30, 12, 90, 90, Pal.red, 2f); oval(38, 40, 74, 34, Pal.green, 2f); oval(60, 20, 30, 74, Pal.blue, 2f); text(75, 118, "3 axes", Pal.white)
            oval(200, 12, 90, 90, Pal.red, 2f); oval(228, 20, 34, 74, Pal.green, 2f); oval(208, 20, 74, 74, Pal.blue, 2f); text(245, 118, "gimbal lock: red = blue", Pal.orange)
        }
    }
    section("Quaternions") {
        P("Every 3D rotation can be described as one turn around one axis. A **quaternion** stores this in four numbers: (w, x, y, z) = (cos(a/2), axis * sin(a/2)). You do not need to imagine a fourth dimension. Treat it as a data type with useful operations:")
        Bullets("Multiply two quaternions: combine the rotations.", "Conjugate (change the sign of x, y, z): the opposite rotation.", "Normalize: repair rounding errors. This is much easier than for a matrix.", "**Slerp**: interpolate between two rotations at constant speed.")
        val t = floatState(0.4f)
        TryIt("rotate the object from A to B with slerp.")
        Figure("Left: Euler angles, interpolated separately. Right: quaternion slerp. Both begin and end at the same rotations. The green line is the path of the arrow.", 178) {
            val qa = Quat.axisAngle(V3(0f, 1f, 0f), rad(-60f)); fun eul(y: Float, p: Float) = Quat.axisAngle(V3(0f, 1f, 0f), rad(y)) * Quat.axisAngle(V3(1f, 0f, 0f), rad(p))
            val qb = eul(150f, -70f)
            for (i in 0..1) {
                val v = View3(M4.perspective(rad(36f), 1f, .1f, 50f) * M4.lookAt(V3(1.5f, 2f, 4.6f), V3(0f, 0f, 0f)), 85f + i * 150, 78f, 84f)
                fun q(k: Float) = if (i == 0) eul(lerp(-60f, 150f, k), lerp(0f, -70f, k)) else Quat.slerp(qa, qb, k)
                val path = (0..40).map { v(q(it / 40f).rotate(V3(0f, 0f, 1.25f))) }; poly(path, Pal.green, 1.5f, closed = false)
                val cur = q(t.floatValue); solid(cubeFaces(M4.scale(.42f, .3f, .7f)).map { f -> f.map { cur.rotate(it) } }, v, { Pal.blue }); arrow3(V3(0f, 0f, 0f), cur.rotate(V3(0f, 0f, 1.25f)), v, Pal.yellow, 2f)
                text(85 + i * 150, 166, if (i == 0) "Euler angles" else "slerp: the direct way", if (i == 0) Pal.orange else Pal.green, 10f)
            }
        }
        LabeledSlider("t", t, 0f..1f)
        Code("quaternion.cpp", """
            struct Quat { float w, x, y, z; };

            Quat axisAngle(Vec3 axis, float angle) {         // axis has length 1
                float s = std::sin(angle / 2);
                return { std::cos(angle / 2), axis.x * s, axis.y * s, axis.z * s };
            }

            Quat operator*(Quat a, Quat b) {                 // b first, then a
                return { a.w * b.w - a.x * b.x - a.y * b.y - a.z * b.z,
                         a.w * b.x + a.x * b.w + a.y * b.z - a.z * b.y,
                         a.w * b.y - a.x * b.z + a.y * b.w + a.z * b.x,
                         a.w * b.z + a.x * b.y - a.y * b.x + a.z * b.w };
            }

            Vec3 rotate(Quat q, Vec3 v) {                    // q * v * conjugate(q)
                Quat r = q * Quat{ 0, v.x, v.y, v.z } * Quat{ q.w, -q.x, -q.y, -q.z };
                return { r.x, r.y, r.z };
            }
        """)
        Practice("Game engines store rotations as quaternions, show Euler angles in the editor because people can read them, and convert to a matrix for the GPU.")
        History("William Rowan Hamilton found quaternions in 1843 during a walk in Dublin and scratched the formula into a bridge. Ken Shoemake brought them into computer animation in 1985.")
    }
}
