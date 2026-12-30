package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

internal val lesson11 = Lesson(11, "Animation and Simulation", "Keyframes, skeletons, physics, particles and cloth", listOf(
    LessonTab("Frames and Keys") { l11Frames() },
    LessonTab("Hierarchies") { l11Hierarchy() },
    LessonTab("Skeletons") { l11Skeleton() },
    LessonTab("Kinematics") { l11Kinematics() },
    LessonTab("Morphing") { l11Morph() },
    LessonTab("Collisions") { l11Collision() },
    LessonTab("Physics") { l11Physics() },
    LessonTab("Particles") { l11Particles() },
    LessonTab("Cloth and Fluid") { l11Cloth() },
    LessonTab("Summary") { summary(
        "**Animation** plays back or blends prepared movement. **Simulation** calculates the next state from rules. **Rendering** only draws the current state.",
        "**Frame-based** animation stores each picture. **Keyframe** animation stores important poses, and interpolation creates the rest.",
        "In a **hierarchy**, a child moves with its parent: world matrix = parent world matrix * local matrix.",
        "**Skeletal animation** moves a few **bones**. **Skinning** lets the mesh follow with weights.",
        "**Forward kinematics**: angles give the position of the hand. **Inverse kinematics**: the position of the hand gives the angles.",
        "**Morph targets** blend complete vertex positions, mostly for faces.",
        "**Collision detection** has a cheap broad phase and an exact narrow phase.",
        "**Rigid body physics** repeats: forces, velocity, position, collisions. Use a **fixed time step**.",
        "**Particles** are many simple objects. **Cloth** is a net of particles with fixed distances. **Fluids** also need pressure.") }
))

private fun LazyListScope.l11Frames() {
    section("Rendering and Simulation Are Two Tasks") {
        P("A picture on the screen never moves. We show many pictures quickly, and in each one the objects are in a slightly different place. So each frame has two parts:")
        Bullets("**Update** (simulate): where is everything now? This works with positions, angles and velocities, and needs no graphics at all.", "**Render**: draw this state. It changes nothing in the world.")
        Figure("A server of an online game simulates the world and never draws. A replay draws without simulating.", 92) { box(12, 16, 66, 36, "input", Pal.gray); box(108, 16, 88, 36, "update:\nthe new state", Pal.orange); box(226, 16, 84, 36, "render:\nthe picture", Pal.green); arrow(79, 34, 106, 34); arrow(197, 34, 224, 34); line(152, 53, 152, 74, Pal.gray, 1f); line(152, 74, 45, 74, Pal.gray, 1f); arrow(45, 74, 45, 54, Pal.gray, 1f); text(240, 74, "repeat for every frame", Pal.gray, 9.5f) }
    }
    section("Frame-Based Animation") {
        P("**Frame-based animation** is the flip book: store each picture and show one after the other. Cartoons and sprite games (Lesson 3) work this way. The artist controls every pixel, but each movement needs new drawings, and slow motion shows the single steps.")
        Figure("Six stored frames of a walking figure. Orange: the other arm and leg.", 92) { for (k in 0..5) { val x = 30f + k * 52; val p = (k + .5f) / 6f * 2 * PI.toFloat(); rect(x - 23, 6, 46, 80, Pal.dim, 1f); figure(x, 24f, sin(p) * .55f, Pal.white); text(x - 17, 13, "${k + 1}", Pal.gray, 8f) } }
    }
    section("Keyframe Animation and Interpolation Between Frames") {
        P("**Keyframe animation** stores only the important poses with their times. The computer calculates everything in between by **interpolation** (Lesson 4). In classic studios, the main artist drew the key poses, and assistants drew the pictures between them, the \"in-betweens\". The word comes from there.")
        val t = floatState(.35f); val m = intState(1); var on by remember { mutableStateOf(false) }
        FrameLoop(on) { t.floatValue = (t.floatValue + it * .4f) % 1f }
        TryIt("compare the kinds of interpolation. Yellow points are the four keys.")
        Choice(m, "Step", "Linear", "Smooth")
        val keys = listOf(0f to 100f, .3f to 30f, .65f to 80f, 1f to 24f)
        fun value(u: Float): Float { val i = (0..2).last { u >= keys[it].first }; val (a, va) = keys[i]; val (b, vb) = keys[i + 1]; val k = (u - a) / (b - a); return when (m.intValue) { 0 -> if (k >= 1f) vb else va; 1 -> lerp(va, vb, k); else -> lerp(va, vb, smooth(k)) } }
        Figure("The animation curve: height of the ball over time.", 136) {
            line(14, 116, 236, 116, Pal.gray, 1f); line(14, 14, 14, 116, Pal.gray, 1f); curve(Pal.blue, 2f, 200) { 14 + it * 220 to value(it) }; keys.forEach { (a, v) -> circle(14 + a * 220, v, 4, Pal.yellow) }
            line(14 + t.floatValue * 220, 14, 14 + t.floatValue * 220, 116, Pal.green, 1f, true); circle(14 + t.floatValue * 220, value(t.floatValue), 3.5f, Pal.green); line(250, 116, 312, 116, Pal.gray, 2f); circle(281, value(t.floatValue), 9, Pal.orange); text(125, 127, "time", Pal.gray, 9f)
        }
        LabeledSlider("Time", t, 0f..1f); DemoButton(if (on) "Pause" else "Play", on) { on = !on }; Gap()
        Code("keyframes.cpp", """
            #include <vector>
            #include <algorithm>

            struct Key { float time, value; };

            // keys are sorted by time and not empty
            float sample(const std::vector<Key>& keys, float t) {
                if (t <= keys.front().time) return keys.front().value;
                if (t >= keys.back().time)  return keys.back().value;
                auto b = std::upper_bound(keys.begin(), keys.end(), t,
                             [](float x, const Key& k) { return x < k.time; });
                auto a = b - 1;
                float k = (t - a->time) / (b->time - a->time);
                k = k * k * (3 - 2 * k);                  // smooth start and stop
                return a->value + (b->value - a->value) * k;
            }
        """)
        Practice("Always calculate with **time**, not with the number of frames. If an object moves 5 pixels per frame, it is more than twice as fast on a 144 Hz display as on a 60 Hz one. Use position += speed * deltaTime.")
    }
}

/** A small stick figure: hip at (x, y + 22), legs and arms swing by a. */
private fun Fig.figure(x: Float, y: Float, a: Float, c: Color) {
    circle(x, y, 5, c); line(x, y + 5, x, y + 26, c, 2f)
    for (s in listOf(1f, -1f)) { val far = s < 0; val c = if (far) Pal.orange else c; val b = a * s; val kx = x + 14 * sin(b); val ky = y + 26 + 14 * cos(b); line(x, y + 26, kx, ky, c, 2f); val b2 = b - max(0f, -b) * .9f - .12f; line(kx, ky, kx + 14 * sin(b2), ky + 14 * cos(b2), c, 2f); val ex = x - 10 * sin(b); val ey = y + 9 + 10 * cos(b); line(x, y + 9, ex, ey, c, 1.6f); line(ex, ey, ex - 9 * sin(b - .5f), ey + 9 * cos(b - .5f), c, 1.6f) }
}

private fun LazyListScope.l11Hierarchy() {
    section("Transformation Hierarchies") {
        P("If you raise your upper arm, your forearm and hand move too. If you move only the hand, the arm stays. This is a **transformation hierarchy**: each part is defined **relative to its parent**.")
        P("In formulas: world(child) = world(parent) * local(child). Start at the root and go down to the leaves.")
        val a = floatState(-35f); val b = floatState(50f); val c = floatState(20f)
        TryIt("move the shoulder and watch how all other parts follow.")
        Figure("A robot arm with three joints. Each one has only one angle.", 176) {
            val r1 = rad(a.floatValue - 40); val r2 = r1 + rad(b.floatValue); val r3 = r2 + rad(c.floatValue); val x0 = 100f; val y0 = 150f; val x1 = x0 + 74 * cos(r1); val y1 = y0 + 74 * sin(r1); val x2 = x1 + 60 * cos(r2); val y2 = y1 + 60 * sin(r2); val x3 = x2 + 28 * cos(r3); val y3 = y2 + 28 * sin(r3)
            rect(70, 152, 60, 14, Pal.gray); line(x0, y0, x1, y1, Pal.orange, 13f); line(x1, y1, x2, y2, Pal.blue, 10f); line(x2, y2, x3, y3, Pal.green, 7f); for ((x, y) in listOf(x0 to y0, x1 to y1, x2 to y2)) { circle(x, y, 7, Pal.panel); circle(x, y, 7, Pal.white, 1.6f) }
        }
        LabeledSlider("Shoulder", a, -80f..30f) { "%.0f°".format(it) }; LabeledSlider("Elbow", b, 0f..120f) { "%.0f°".format(it) }; LabeledSlider("Hand", c, -60f..60f) { "%.0f°".format(it) }
    }
    section("Scene Graphs") {
        P("A **scene graph** stores the whole scene as such a tree. Each node has a local transformation and may have a mesh, a lamp or a camera. If the driver sits in the car, the driver's node is a child of the car.")
        Figure("The wheel turns by itself and moves with the car.", 150) {
            box(130, 8, 60, 24, "world", Pal.gray); box(50, 58, 60, 24, "car", Pal.orange); box(210, 58, 60, 24, "house", Pal.gray); listOf("body", "driver", "4 wheels").forEachIndexed { i, n -> box(8 + i * 62, 112, 56, 24, n, if (i == 2) Pal.green else Pal.blue, 9.5f); line(80, 83, 36 + i * 62, 111, Pal.white, 1.2f) }; line(160, 33, 80, 57, Pal.white, 1.2f); line(160, 33, 240, 57, Pal.white, 1.2f); box(212, 112, 56, 24, "lamp", Pal.yellow, 9.5f); line(240, 83, 240, 111, Pal.white, 1.2f)
        }
        Code("scenegraph.cpp", """
            #include <memory>
            #include <vector>

            struct Node {
                Mat4 local;                                  // relative to the parent
                Mat4 world;                                  // calculated
                std::vector<std::unique_ptr<Node>> children;

                void update(const Mat4& parentWorld) {
                    world = parentWorld * local;
                    for (auto& c : children) c->update(world);
                }
            };
        """)
        Practice("A tree with pointers is easy to understand, but slow for 100,000 objects, because the CPU waits for memory. Large engines store the matrices in arrays, parents before children, and update only the parts that have changed.")
    }
}

private val SKIN_A = 100f
private fun skinned(x: Float, y: Float, ang: Float, soft: Float): Pair<Float, Float> {
    val w = sat((x - (SKIN_A + 60 - soft)) / (2 * soft + 1e-3f)); val jx = SKIN_A + 60; val jy = 86f; val dx = x - jx; val dy = y - jy
    val rx = jx + dx * cos(ang) - dy * sin(ang); val ry = jy + dx * sin(ang) + dy * cos(ang); return lerp(x, rx, w) to lerp(y, ry, w)
}

private fun LazyListScope.l11Skeleton() {
    section("Skeletal Animation: Bones and Joints") {
        P("A character has perhaps 50,000 vertices. No artist wants to move them one by one. **Skeletal animation** puts a **skeleton** into the mesh, a hierarchy of **bones** connected at **joints**. The artist moves about 50 to 200 bones, and the mesh follows.")
        P("Technically, a bone is only a transformation matrix. \"Joint\" and \"bone\" are often used for the same thing: the joint is the origin of the bone.")
        Figure("The skeleton, its hierarchy, and the skin around it.", 176) {
            val j = listOf(80f to 100f, 80f to 62f, 80f to 34f, 58f to 46f, 44f to 70f, 38f to 94f, 102f to 46f, 116f to 70f, 122f to 94f, 70f to 106f, 66f to 134f, 64f to 162f, 90f to 106f, 94f to 134f, 96f to 162f)
            for ((a, b) in listOf(0 to 1, 1 to 2, 1 to 3, 3 to 4, 4 to 5, 1 to 6, 6 to 7, 7 to 8, 0 to 9, 9 to 10, 10 to 11, 0 to 12, 12 to 13, 13 to 14)) { line(j[a].first, j[a].second, j[b].first, j[b].second, Pal.blue.copy(alpha = .25f), 17f); circle(j[b].first, j[b].second, 8.5f, Pal.blue.copy(alpha = .12f)) }; circle(80, 21, 13, Pal.blue.copy(alpha = .25f))
            for ((a, b) in listOf(0 to 1, 1 to 2, 1 to 3, 3 to 4, 4 to 5, 1 to 6, 6 to 7, 7 to 8, 0 to 9, 9 to 10, 10 to 11, 0 to 12, 12 to 13, 13 to 14)) line(j[a].first, j[a].second, j[b].first, j[b].second, Pal.white, 2f); j.forEachIndexed { i, (x, y) -> circle(x, y, 3.2f, if (i == 0) Pal.red else Pal.yellow) }
            listOf(0 to "hips (root)", 1 to "spine", 2 to "head", 2 to "upper arm left, right", 3 to "forearm", 4 to "hand", 1 to "thigh left, right", 2 to "lower leg", 3 to "foot").forEachIndexed { i, (d, n) -> text(168 + d * 12, 18 + i * 17.5f, n, if (i == 0) Pal.red else Pal.white, 9.8f, At.Left) }
        }
    }
    section("Mesh Skinning") {
        P("**Mesh skinning** connects mesh and skeleton. Each vertex stores up to four bones and a **weight** for each. A vertex in the middle of the forearm follows this bone with 100%. A vertex at the elbow follows both bones with 50%.")
        val a = floatState(55f); val s = floatState(28f)
        TryIt("bend the arm. With a small soft zone, the mesh breaks at the joint.")
        Figure("Orange follows the first bone, blue the second. The mixture shows the weights.", 172) {
            val an = rad(a.floatValue); val so = s.floatValue; val n = 15
            for (i in 0 until n) { val x0 = SKIN_A - 60 + i * 12f; val x1 = x0 + 12f; val w = sat((((x0 + x1) / 2) - (SKIN_A + 60 - so)) / (2 * so + 1e-3f)); val c = Color(lerp(1f, .3f, w), lerp(.62f, .64f, w), lerp(.25f, 1f, w)); for (r in 0..1) { val y0 = 66f + r * 20; val q = listOf(skinned(x0, y0, an, so), skinned(x1, y0, an, so), skinned(x1, y0 + 20, an, so), skinned(x0, y0 + 20, an, so)); poly(q, c.copy(alpha = .55f)); poly(q, Pal.panel, .8f) } }
            val e = skinned(SKIN_A + 116, 86f, an, so); line(SKIN_A - 56, 86, SKIN_A + 60, 86, Pal.white, 2f); line(SKIN_A + 60, 86, e.first, e.second, Pal.white, 2f); circle(SKIN_A + 60, 86, 4.5f, Pal.yellow)
        }
        LabeledSlider("Elbow", a, -80f..80f) { "%.0f°".format(it) }; LabeledSlider("Soft zone", s, 1f..50f) { "%.0f".format(it) }
        P("The formula is a weighted average: v' = w1 * M1 * v + w2 * M2 * v + ... The matrix M first moves the vertex from the original pose (**bind pose**) into the space of the bone, and then into the new pose. The method is called **linear blend skinning** and runs in the vertex shader.")
        Code("skinning.hlsl", """
            StructuredBuffer<float4x4> bones : register(t0);   // new pose * inverse bind pose

            float3 skin(float3 pos, uint4 id, float4 weight) {
                float4 p = float4(pos, 1);
                return ( mul(bones[id.x], p) * weight.x
                       + mul(bones[id.y], p) * weight.y
                       + mul(bones[id.z], p) * weight.z
                       + mul(bones[id.w], p) * weight.w ).xyz;
            }
        """)
        Practice("At strong bends, the volume shrinks: a twisted wrist looks like a wrapped candy, the **candy wrapper effect**. Additional twist bones or dual quaternion skinning reduce it.")
        P("Movements are also **blended**: 70% walking and 30% running, or running with the legs while the upper body waves. For this, the rotations of the bones are interpolated as quaternions.")
        History("Half-Life (1998) is well known for its early use of skeletal animation in a shooter. Quake (1996) still stored the positions of all vertices for each frame.")
    }
}

private fun LazyListScope.l11Kinematics() {
    section("Forward Kinematics") {
        P("**Forward kinematics** (FK) goes from the root to the end: the angles of shoulder and elbow are given, and you calculate where the hand is. This is the robot arm of the tab Hierarchies. It is simple and natural for a waving arm.")
    }
    section("Inverse Kinematics") {
        P("**Inverse kinematics** (IK) goes the other way. The hand must touch the door handle: which angles are necessary? The same question appears when a foot must stand on a step.")
        var tx by remember { mutableFloatStateOf(222f) }; var ty by remember { mutableFloatStateOf(62f) }
        TryIt("drag the yellow target. If it is too far away, the arm points to it.")
        DragFigure("The angles are calculated from the target.", 180, listOf(Offset(tx, ty)), { _, p -> tx = p.x; ty = p.y }) {
            val r = twoBoneIk(96f, 128f, 84f, 74f, tx, ty); circle(96, 128, 158, Pal.dim, 1f); line(96, 128, r[0], r[1], Pal.orange, 13f); line(r[0], r[1], r[2], r[3], Pal.blue, 10f); for (i in 0..1) { val x = if (i == 0) 96f else r[0]; val y = if (i == 0) 128f else r[1]; circle(x, y, 7, Pal.panel); circle(x, y, 7, Pal.white, 1.6f) }; circle(r[2], r[3], 5, Pal.green); circle(tx, ty, 9, Pal.yellow, 2f); circle(tx, ty, 2.5f, Pal.yellow)
        }
        P("With two bones, this is school geometry. The three sides of the triangle are known: upper arm, forearm, and the distance to the target. The **law of cosines** gives the angles.")
        Code("ik.cpp", """
            #include <algorithm>
            #include <cmath>

            struct Angles { float shoulder, elbow; };         // elbow: relative to the upper arm

            Angles solve(float x, float y, float upper, float fore) {
                float d = std::hypot(x, y);
                d = std::clamp(d, std::fabs(upper - fore) + 1e-4f, upper + fore - 1e-4f);
                float a = std::acos((upper * upper + d * d - fore * fore) / (2 * upper * d));
                float b = std::acos((upper * upper + fore * fore - d * d) / (2 * upper * fore));
                return { std::atan2(y, x) - a, 3.14159265f - b };
            }
        """)
        P("There is a second solution: the elbow can also bend to the other side. An additional direction (**pole vector**) decides. For longer chains, such as a tail, iterative methods are used. **CCD** turns one joint after the other toward the target, and **FABRIK** moves the points along lines.")
        Practice("Games combine both. The stored animation moves the legs (FK), and then IK puts the feet exactly on the uneven ground.")
    }
}

private fun LazyListScope.l11Morph() {
    section("Morph Targets") {
        P("A smile is hard to describe with bones. **Morph targets** (blend shapes) store complete variants of the mesh: the neutral face, the smile, closed eyes, an open mouth. All have the same vertices in the same order, only the positions are different.")
        P("Result = neutral + a * (smile - neutral) + b * (open mouth - neutral) + ...")
        val a = floatState(.7f); val b = floatState(.2f); val c = floatState(0f)
        TryIt("mix the three targets.")
        Figure("One face, three weights.", 170) {
            circle(160, 84, 70, Pal.yellow.copy(alpha = .85f)); val o = Color(0xFF20242A); for (s in listOf(-1, 1)) { val h = lerp(20f, 2.5f, c.floatValue); oval(160 + s * 25 - 7, 64 - h / 2, 14, h, o) }
            fun lip(top: Boolean) = (0..24).map { i -> val u = i / 12f - 1; val sm = a.floatValue; val op = b.floatValue; val x = 160 + u * (26 + sm * 12 - op * 6); val y = 110 - sm * 16 * u * u + sm * 6 + (if (top) -1 else 1) * (1.5f + op * 17 * sqrt(max(0f, 1 - u * u))); x to y }
            poly(lip(true) + lip(false).reversed(), o)
        }
        LabeledSlider("Smile", a, -1f..1f); LabeledSlider("Open mouth", b, 0f..1f); LabeledSlider("Close eyes", c, 0f..1f)
        Table(listOf(1f, 1.3f, 1.3f), listOf("", "Skeleton", "Morph targets"), listOf("Stores", "One matrix per bone", "All changed vertices"), listOf("Memory", "Little", "Much"), listOf("Good for", "Arms, legs, tails", "Faces, muscles"), listOf("Movement", "Rotation", "Straight line per vertex"))
        P("Realistic faces use both: bones for the jaw and the eyes, and dozens of morph targets for the skin. Motion capture systems deliver exactly such weights, for example the 52 values of Apple's ARKit.")
    }
}

private fun LazyListScope.l11Collision() {
    section("Collision Detection") {
        P("A computer has no natural knowledge that two things cannot be in the same place. **Collision detection** finds contacts. **Collision response** decides what happens then.")
        P("Triangle against triangle would be far too expensive. Simple shapes around the objects are tested instead:")
        var x by remember { mutableFloatStateOf(120f) }; var y by remember { mutableFloatStateOf(84f) }; val m = intState(0)
        TryIt("drag the green shape over the blue one.")
        Choice(m, "Boxes (AABB)", "Circles")
        val hit = if (m.intValue == 0) abs(x - 200) < 62 && abs(y - 84) < 48 else (x - 200) * (x - 200) + (y - 84) * (y - 84) < 74f * 74
        DragFigure(if (hit) "They overlap: **collision**." else "No contact.", 168, listOf(Offset(x, y)), { _, p -> x = p.x; y = p.y }) {
            val c = if (hit) Pal.red else Pal.green
            if (m.intValue == 0) { rect(168, 60, 64, 48, Pal.blue.copy(alpha = .5f)); rect(x - 30, y - 24, 60, 48, c.copy(alpha = .5f)); rect(x - 30, y - 24, 60, 48, c, 1.6f); line(168, 156, 232, 156, Pal.blue, 5f); line(x - 30, 150, x + 30, 150, c, 5f); line(306, 60, 306, 108, Pal.blue, 5f); line(300, y - 24, 300, y + 24, c, 5f) }
            else { circle(200, 84, 40, Pal.blue.copy(alpha = .5f)); circle(x, y, 34, c.copy(alpha = .5f)); circle(x, y, 34, c, 1.6f); line(x, y, 200, 84, Pal.white, 1.2f, true); text((x + 200) / 2, (y + 84) / 2 - 9, "%.0f".format(sqrt((x - 200) * (x - 200) + (y - 84) * (y - 84))), Pal.white) }
        }
        P(if (m.intValue == 0) "Two boxes overlap if their shadows overlap on the x axis **and** on the y axis (the lines at the bottom and at the right)." else "Two circles overlap if the distance of the centers is smaller than the sum of the radii, here 74.")
        Code("collision.cpp", """
            struct Box    { float minX, minY, maxX, maxY; };
            struct Circle { float x, y, r; };

            bool overlap(const Box& a, const Box& b) {
                return a.minX < b.maxX && b.minX < a.maxX
                    && a.minY < b.maxY && b.minY < a.maxY;
            }
            bool overlap(const Circle& a, const Circle& b) {
                float dx = a.x - b.x, dy = a.y - b.y, r = a.r + b.r;
                return dx * dx + dy * dy < r * r;           // no square root needed
            }
        """)
    }
    section("Broad Phase and Narrow Phase") {
        P("With 1000 objects there are almost 500,000 pairs. So detection has two phases:")
        Bullets("**Broad phase**: quickly find pairs that might touch, with a grid, a tree or sorted boxes. Distant objects are never compared.", "**Narrow phase**: test the remaining pairs exactly, for example with the GJK algorithm for convex shapes, and find the contact points.")
        Figure("With a grid, only objects in neighboring cells are compared.", 120) { cells(40, 8, 26, 9, 4) { cx, cy -> if (abs(cx - 3) <= 1 && abs(cy - 1) <= 1) Pal.yellow.copy(alpha = .15f) else null }; listOf(131 to 47, 160 to 60, 106 to 28, 60 to 96, 220 to 30, 250 to 90, 200 to 96, 262 to 24).forEachIndexed { i, (a, b) -> circle(a, b, 8, if (i == 0) Pal.green else if (i < 3) Pal.yellow else Pal.gray) } }
        Practice("Fast objects can jump through a thin wall between two frames. This is **tunneling**. The solution is **continuous** collision detection, which tests the whole way and not only the end position.")
    }
}

private class Balls {
    val n = 7; val r = FloatArray(n) { 9f + hash(it, 5) * 9 }; val x = FloatArray(n) { 30f + it * 43 }; val y = FloatArray(n) { 20f + hash(it, 8) * 45 }; val vx = FloatArray(n) { (hash(it, 11) - .5f) * 120 }; val vy = FloatArray(n)
    fun step(dt: Float, e: Float) {
        for (i in 0 until n) { vy[i] += 400 * dt; x[i] += vx[i] * dt; y[i] += vy[i] * dt
            if (y[i] > 150 - r[i]) { y[i] = 150 - r[i]; if (vy[i] > 0) vy[i] = -vy[i] * e; vx[i] *= .995f }; if (x[i] < 6 + r[i]) { x[i] = 6 + r[i]; vx[i] = abs(vx[i]) * e }; if (x[i] > 314 - r[i]) { x[i] = 314 - r[i]; vx[i] = -abs(vx[i]) * e } }
        for (i in 0 until n) for (j in i + 1 until n) { val dx = x[j] - x[i]; val dy = y[j] - y[i]; val d = sqrt(dx * dx + dy * dy); val o = r[i] + r[j] - d
            if (o > 0 && d > 1e-3f) { val nx = dx / d; val ny = dy / d; val a = 1 / (r[i] * r[i]); val b = 1 / (r[j] * r[j]); val k = o / (a + b); x[i] -= nx * k * a; y[i] -= ny * k * a; x[j] += nx * k * b; y[j] += ny * k * b
                val rel = (vx[j] - vx[i]) * nx + (vy[j] - vy[i]) * ny; if (rel < 0) { val im = -(1 + e) * rel / (a + b); vx[i] -= nx * im * a; vy[i] -= ny * im * a; vx[j] += nx * im * b; vy[j] += ny * im * b } } }
    }
}

private fun LazyListScope.l11Physics() {
    section("Rigid Body Physics") {
        P("A **rigid body** never changes its shape. It only moves and rotates. Its state is small: position, rotation, velocity, angular velocity, mass. A physics engine repeats these steps:")
        Figure("One step of a physics simulation.", 74) { listOf("forces\n(gravity)", "new\nvelocity", "new\nposition", "find\ncollisions", "correct\n(impulses)").forEachIndexed { i, n -> box(6 + i * 63, 14, 54, 40, n, listOf(Pal.orange, Pal.green, Pal.green, Pal.blue, Pal.purple)[i], 9f); if (i < 4) arrow(61 + i * 63, 34, 68 + i * 63, 34, Pal.white, 1.2f) } }
        val e = floatState(.7f); var on by remember { mutableStateOf(false) }; val b = rememberSim(e.floatValue, on) { Balls().also { s -> repeat(110) { s.step(1 / 120f, e.floatValue) } } }; var tick by remember { mutableIntStateOf(0) }; var acc by remember { mutableFloatStateOf(0f) }
        FrameLoop(on) { acc += it; while (acc > 1 / 120f) { b.value.step(1 / 120f, e.floatValue); acc -= 1 / 120f }; tick++ }
        TryIt("press Play and change the bounce.")
        Figure("Heavy balls push light ones away. Bounce ${"%.2f".format(Locale.US, e.floatValue)}.", 158) { tick; line(4, 151, 316, 151, Pal.gray, 2f); b.value.let { s -> for (i in 0 until s.n) { circle(s.x[i], s.y[i], s.r[i], listOf(Pal.blue, Pal.green, Pal.orange, Pal.purple, Pal.red, Pal.yellow, Pal.cyan)[i]); circle(s.x[i] - s.r[i] * .3f, s.y[i] - s.r[i] * .3f, s.r[i] * .25f, Color.White.copy(alpha = .5f)) } } }
        LabeledSlider("Bounce", e, 0f..1f); Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { DemoButton(if (on) "Pause" else "Play", on) { on = !on }; DemoButton("Restart") { b.value = Balls(); tick++ } }; Gap()
    }
    section("The Fixed Time Step") {
        P("The simulation should not depend on the frame rate. With one long step, a ball can fall through the floor, and a stack of boxes explodes. The proven solution: simulate in **small steps of constant length**, for example 1/120 second, and draw as often as possible.")
        Code("fixedstep.cpp", """
            struct State { float x = 0, y = 10, vx = 2, vy = 0; };

            void step(State& s, float dt) {
                s.vy -= 9.81f * dt;                 // first the velocity,
                s.x  += s.vx * dt;                  // then the position:
                s.y  += s.vy * dt;                  // "semi-implicit Euler", quite stable
                if (s.y < 0) { s.y = 0; s.vy *= -0.6f; }
            }

            // Called for every frame. Returns the state that should be drawn.
            State advance(State& previous, State& current, float& rest, float frameTime) {
                const float dt = 1.0f / 120;
                rest += frameTime < 0.1f ? frameTime : 0.1f;   // limit after a pause
                while (rest >= dt) {
                    previous = current;
                    step(current, dt);
                    rest -= dt;
                }
                const float k = rest / dt;                     // between the last two states
                State r = current;
                r.x = previous.x + (current.x - previous.x) * k;
                r.y = previous.y + (current.y - previous.y) * k;
                return r;
            }
        """)
        Practice("You rarely write a complete physics engine. Box2D (2D), Jolt, PhysX, Bullet and Havok are proven solutions. Joints, friction and stable stacks are the difficult parts.")
    }
}

private class Sparks {
    val x = ArrayList<Float>(); val y = ArrayList<Float>(); val vx = ArrayList<Float>(); val vy = ArrayList<Float>(); val age = ArrayList<Float>(); var seed = 1; var rest = 0f
    fun step(dt: Float, kind: Int, rate: Float) {
        rest += rate * dt; while (rest > 1) { rest -= 1; seed++; val a = hash(seed, 1); val b = hash(seed, 2); x += 160f + (a - .5f) * (if (kind == 0) 26 else 4); y += 146f; vx += (a - .5f) * (if (kind == 0) 14 else 90); vy += if (kind == 0) -40f - 40 * b else -150f - 50 * b; age += 0f }
        var i = 0; while (i < x.size) { age[i] += dt / (if (kind == 0) 1.6f else 2.2f); vy[i] += (if (kind == 0) -14f else 130f) * dt; x[i] += vx[i] * dt; y[i] += vy[i] * dt; if (age[i] >= 1) { for (l in listOf(x, y, vx, vy, age)) { l[i] = l[l.size - 1]; l.removeAt(l.size - 1) } } else i++ }
    }
}

private fun LazyListScope.l11Particles() {
    section("Particle Systems") {
        P("Fire, smoke, sparks, rain and dust have no clear surface. A **particle system** creates them from many small, simple objects. Each particle has a position, a velocity, an age and a color. Particles normally do not know each other. That makes them cheap and parallel.")
        Bullets("The **emitter** creates new particles with random values.", "Each frame: apply forces, move, and increase the age.", "Color, size and transparency depend on the age.", "Old particles are removed, and their memory is used again.")
        val kind = intState(0); val rate = floatState(120f); var on by remember { mutableStateOf(false) }; var tick by remember { mutableIntStateOf(0) }
        val sim = rememberSim(kind.intValue to rate.floatValue, on) { Sparks().also { s -> repeat(120) { s.step(1 / 60f, kind.intValue, rate.floatValue) } } }; val sys = sim.value
        FrameLoop(on) { sys.step(it, kind.intValue, rate.floatValue); tick++ }
        TryIt("the same system with other parameters becomes fire or a fountain.")
        Choice(kind, "Fire", "Fountain")
        Figure("Every dot is one particle: now ${tick.let { sys.x.size }}.", 160) { tick; for (i in sys.x.indices) { val a = sys.age[i]; if (kind.intValue == 0) circle(sys.x[i], sys.y[i], lerp(7f, 2f, a), Color(1f, lerp(.85f, .15f, a), lerp(.4f, .05f, a), (1 - a) * .45f)) else circle(sys.x[i], min(sys.y[i], 152f), 2.2f, Color(.45f, .75f, 1f, 1 - a * .7f)) }; line(20, 154, 300, 154, Pal.gray, 1.5f) }
        LabeledSlider("New / second", rate, 20f..250f) { "%.0f".format(it) }; DemoButton(if (on) "Pause" else "Play", on) { on = !on }; Gap()
        P("Fire normally uses **additive** blending: colors are added, so dense areas become white. Smoke uses normal alpha blending and must be sorted from back to front.")
        Practice("Large particle systems run in compute shaders. The GPU simulates and draws a million particles, and the data never goes back to the CPU. The real price is often **overdraw**: many large transparent pictures on top of each other.")
        History("William Reeves introduced the term in 1983, after he had created the wall of fire for the film Star Trek II (1982).")
    }
}

private class Water { val n = 107; val h = FloatArray(n); val v = FloatArray(n)
    fun step() { for (i in 0 until n) { val l = h[max(0, i - 1)]; val r = h[min(n - 1, i + 1)]; v[i] += (l + r - 2 * h[i]) * .22f; v[i] *= .992f }; for (i in 0 until n) h[i] += v[i] }
    fun drop(c: Int) { for (i in -5..5) if (c + i in 0 until n) h[c + i] += 13 * cos(i / 5f * PI.toFloat() / 2) } }

private fun LazyListScope.l11Cloth() {
    section("Cloth Simulation") {
        P("A cloth can be simulated as a net of points. Neighbors are connected and want to keep their distance. Each step has two parts: move all points by gravity and wind, and then **repair the distances**, several times in a row. It is simple, stable, and surprisingly realistic.")
        val wind = floatState(.1f); var on by remember { mutableStateOf(false) }; var tick by remember { mutableIntStateOf(0) }
        val cl = rememberSim(wind.floatValue, on) { Cloth(17, 11, 11f, 72f, 14f).also { c -> repeat(260) { c.step(wind.floatValue) } } }.value
        FrameLoop(on) { cl.step(wind.floatValue * (.7f + .5f * sin(tick * .06f))); tick++ }
        TryIt("change the wind, then press Play.")
        Figure("187 points and their connections. The upper edge is held at the yellow points.", 172) { tick
            for (r in 0 until cl.rows - 1) for (c in 0 until cl.cols - 1) { val i = r * cl.cols + c; val sl = sat(.55f + (cl.x[i + 1] - cl.x[i] - 9f) * .12f + (if ((c / 4) % 2 == 0) .08f else -.08f)); poly(Color(.15f + .2f * sl, .3f + .45f * sl, .45f + .55f * sl), cl.x[i], cl.y[i], cl.x[i + 1], cl.y[i + 1], cl.x[i + 1 + cl.cols], cl.y[i + 1 + cl.cols], cl.x[i + cl.cols], cl.y[i + cl.cols]) }
            for (r in 0 until cl.rows) for (c in 0 until cl.cols) { val i = r * cl.cols + c; if (c + 1 < cl.cols) line(cl.x[i], cl.y[i], cl.x[i + 1], cl.y[i + 1], Pal.white.copy(alpha = .35f), .6f); if (r + 1 < cl.rows) line(cl.x[i], cl.y[i], cl.x[i + cl.cols], cl.y[i + cl.cols], Pal.white.copy(alpha = .35f), .6f) }
            for (c in 0 until cl.cols) if (c % 4 == 0 || c == cl.cols - 1) circle(cl.x[c], cl.y[c], 3, Pal.yellow) }
        LabeledSlider("Wind", wind, -.15f..0.15f); DemoButton(if (on) "Pause" else "Play", on) { on = !on }; Gap()
        Code("cloth.cpp", """
            #include <cmath>

            struct Point { float x, y, oldX, oldY; bool fixed; };

            void move(Point& p, float gravity) {               // Verlet integration:
                if (p.fixed) return;                           // the velocity is hidden in
                float vx = p.x - p.oldX, vy = p.y - p.oldY;    // the last two positions
                p.oldX = p.x;  p.oldY = p.y;
                p.x += vx;     p.y += vy + gravity;
            }
            void keepDistance(Point& a, Point& b, float length) {
                float dx = b.x - a.x, dy = b.y - a.y;
                float d = std::sqrt(dx * dx + dy * dy);
                if (d == 0) return;
                float k = (d - length) / d * 0.5f;
                if (a.fixed || b.fixed) k *= 2;                // only one can move
                if (!a.fixed) { a.x += dx * k; a.y += dy * k; }
                if (!b.fixed) { b.x -= dx * k; b.y -= dy * k; }
            }
        """)
        P("Collisions with the body, and the cloth with itself, are the expensive part. Hair, ropes and soft bodies use similar methods.")
    }
    section("Fluid Simulation") {
        P("Water and smoke are harder. Every part influences its neighbors through **pressure**, and water cannot be compressed. There are two basic views:")
        Figure("Left: a grid that stays in place and stores velocity and density. Right: particles that move with the water.", 128) {
            for (gy in 0..4) for (gx in 0..6) { val x = 22f + gx * 20; val y = 20f + gy * 20; rect(x - 10, y - 10, 20, 20, Pal.dim, .8f); val dx = -(y - 60) / 60; val dy = (x - 82) / 80; arrow(x - dx * 7, y - dy * 7, x + dx * 7, y + dy * 7, Pal.blue, 1f) }
            for (i in 0..150) { val x = 172 + hash(i, 1) * 138; val top = 58 + 14 * sin((x - 172) / 24); val y = top + hash(i, 2) * (108 - top); circle(x, y, 3, Pal.blue.copy(alpha = .7f)) }; text(82, 120, "grid (Eulerian)", Pal.white, 9.5f); text(241, 120, "particles (Lagrangian)", Pal.white, 9.5f)
        }
        Table(listOf(1f, 1.4f, 1.4f), listOf("", "Grid", "Particles (SPH)"), listOf("Good for", "Smoke, fire", "Splashes, small amounts"), listOf("Problem", "Loses small details", "Surface must be built from points"), listOf("Films", "Often both together (FLIP)", ""))
        P("Games often need only the **surface**. A height field stores one height per column. Each column is pulled toward its neighbors, and waves appear by themselves:")
        val pos = floatState(.3f); var on by remember { mutableStateOf(false) }; var tick by remember { mutableIntStateOf(0) }
        val w = rememberSim(pos.floatValue, on) { Water().also { it.drop((pos.floatValue * 106).roundToInt()); repeat(26) { _ -> it.step() } } }.value
        FrameLoop(on) { w.step(); w.step(); tick++ }
        TryIt("choose a place, press Play and let a drop fall.")
        Figure("107 columns of water. Each one knows only its left and right neighbor.", 104) { tick; poly(listOf(1f to 104f) + (0 until w.n).map { 1f + it * 3f to 56 - w.h[it] * 2.6f } + listOf(319f to 104f), Pal.blue.copy(alpha = .6f)); poly((0 until w.n).map { 1f + it * 3f to 56 - w.h[it] * 2.6f }, Pal.cyan, 1.8f, closed = false) }
        LabeledSlider("Place", pos, .05f..0.95f); Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { DemoButton(if (on) "Pause" else "Play", on) { on = !on }; DemoButton("Drop") { w.drop((pos.floatValue * 106).roundToInt()); tick++ } }; Gap()
        Practice("Ask what the player will see. A river can be an animated texture, an ocean a sum of sine waves. A real simulation is worth it only if things react to it.")
    }
}
