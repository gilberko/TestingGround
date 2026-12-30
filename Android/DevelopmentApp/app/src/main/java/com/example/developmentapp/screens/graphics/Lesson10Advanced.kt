package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

internal val lesson10 = Lesson(10, "Advanced Rendering", "Ray tracing, PBR, global light and post effects", listOf(
    LessonTab("Raster vs Rays") { l10Rays() },
    LessonTab("Forward and Deferred") { l10Deferred() },
    LessonTab("Shadow Maps") { l10Shadow() },
    LessonTab("PBR") { l10Pbr() },
    LessonTab("Reflections") { l10Reflect() },
    LessonTab("Global Light") { l10Global() },
    LessonTab("Post Effects") { l10Post() },
    LessonTab("HDR") { l10Hdr() },
    LessonTab("TAA and Upscaling") { l10Taa() },
    LessonTab("Summary") { summary(
        "**Rasterization** asks for each triangle: which pixels? **Ray tracing** asks for each pixel: what do I hit? **Path tracing** follows light over many random reflections.",
        "**Forward rendering** calculates light while drawing objects. **Deferred rendering** first stores surface data and then calculates the light for each visible pixel once.",
        "A **shadow map** is a depth image, seen from the light.",
        "**PBR** uses physical rules, such as energy conservation, so one material looks right in every light.",
        "**Screen-space** effects (SSR, SSAO) use only what is visible on the screen. They are cheap and have visible limits.",
        "**Global illumination** is light that was reflected by other surfaces. It is the largest difference between games and films.",
        "**HDR** calculates with real brightness ranges. **Tone mapping** compresses them for the display.",
        "**TAA** collects samples over several frames. **Upscaling** uses the same idea to calculate fewer pixels.") }
))

private fun Float.f(d: Int = 2) = "%.${d}f".format(Locale.US, this)

// ── A small ray and path tracer. It computes the pictures of this lesson. ───────────────

private class Ball(val c: V3, val r: Float, val col: V3, val mirror: Float = 0f, val glass: Boolean = false)
private class Hit(val t: Float, val p: V3, val n: V3, val col: V3, val mirror: Float, val glass: Boolean, val emit: Float)

/** A box room, open at the front: red wall, green wall, a lamp in the ceiling and two balls. */
private class Room(val balls: List<Ball> = listOf(Ball(V3(-.45f, -.6f, -.3f), .4f, V3(.8f, .8f, .8f), mirror = .9f), Ball(V3(.45f, -.65f, .2f), .35f, V3(.25f, .45f, .9f)))) {
    fun hit(o: V3, d: V3): Hit? {
        var best: Hit? = null
        fun plane(t: Float, n: V3, col: V3) { if (t > 1e-3f && t < (best?.t ?: 1e9f)) { val p = o + d * t; if (abs(p.x) < 1.001f && abs(p.y) < 1.001f && p.z > -1.001f && p.z < 1.6f) best = Hit(t, p, n, col, 0f, false, if (n.y < 0 && abs(p.x) < .35f && abs(p.z) < .35f) 9f else 0f) } }
        val w = V3(.75f, .73f, .68f)
        if (d.y < 0) plane((-1 - o.y) / d.y, V3(0f, 1f, 0f), w) else if (d.y > 0) plane((1 - o.y) / d.y, V3(0f, -1f, 0f), w)
        if (d.x < 0) plane((-1 - o.x) / d.x, V3(1f, 0f, 0f), V3(.75f, .12f, .1f)) else if (d.x > 0) plane((1 - o.x) / d.x, V3(-1f, 0f, 0f), V3(.12f, .6f, .15f))
        if (d.z < 0) plane((-1 - o.z) / d.z, V3(0f, 0f, 1f), w)
        balls.forEach { b -> raySphere(o, d, b.c, b.r)?.let { t -> if (t < (best?.t ?: 1e9f)) { val p = o + d * t; best = Hit(t, p, (p - b.c) * (1 / b.r), b.col, b.mirror, b.glass, 0f) } } }
        return best
    }
}
private val LAMP = V3(0f, .98f, 0f)
private fun roomRay(x: Float, y: Float, w: Int, h: Int) = V3(0f, 0f, 4.1f) to V3((x / w * 2 - 1) * 1.07f * w / h, (1 - y / h * 2) * 1.07f, -3f).normalized()

/** mode 0: raster-like (no shadow, no mirror), 1: ray traced with shadow and mirror. */
private fun direct(room: Room, o: V3, d: V3, mode: Int, depth: Int = 0): V3 {
    val h = room.hit(o, d) ?: return V3(.02f, .02f, .03f); if (h.emit > 0) return V3(1f, 1f, .92f)
    val l = LAMP - h.p; val dist = l.length; val ld = l * (1 / dist); var vis = 1f
    if (mode == 1) { val s = room.hit(h.p + h.n * 2e-3f, ld); if (s != null && s.t < dist - .05f) vis = 0f }
    val c = h.col * (.1f + 1.15f * max(0f, h.n dot ld) * vis / (.5f + dist * dist * .6f))
    if (mode == 0 || h.mirror == 0f || depth > 3) return c
    return c * (1 - h.mirror) + direct(room, h.p + h.n * 2e-3f, reflect(d, h.n), mode, depth + 1) * h.mirror
}

private class Rng(var s: Int) { fun next(): Float { s = s xor (s shl 13); s = s xor (s ushr 17); s = s xor (s shl 5); return (s and 0xFFFFFF) / 16777216f } }

private fun path(room: Room, o0: V3, d0: V3, r: Rng): V3 {
    var o = o0; var d = d0; var through = V3(1f, 1f, 1f); var sum = V3(0f, 0f, 0f); var special = true
    for (b in 0 until 6) {
        val h = room.hit(o, d) ?: break
        if (h.emit > 0) { if (special) sum += through * (if (b == 0) 1.6f else 6f); break }
        if (r.next() < h.mirror) { d = reflect(d, h.n); o = h.p + h.n * 2e-3f; through = through * h.col * 1.1f; special = true; continue }
        through = through * h.col
        // direct light: one random point on the lamp
        val q = V3((r.next() - .5f) * .7f, .995f, (r.next() - .5f) * .7f); val l = q - h.p; val dist = l.length; val ld = l * (1 / dist); val cs = max(0f, h.n dot ld)
        if (cs > 0) { val s = room.hit(h.p + h.n * 2e-3f, ld); if (s != null && s.emit > 0) sum += through * (cs * max(0f, ld.y) * 6f * .49f / (PI.toFloat() * dist * dist)) }
        val u = r.next(); val a = 2 * PI.toFloat() * r.next(); val s = sqrt(u); val t = (if (abs(h.n.x) > .5f) V3(0f, 1f, 0f) else V3(1f, 0f, 0f)).let { (it cross h.n).normalized() }; val bt = h.n cross t
        d = (t * (s * cos(a)) + bt * (s * sin(a)) + h.n * sqrt(1 - u)).normalized(); o = h.p + h.n * 2e-3f; special = false
    }
    return sum
}

private fun roomDirect(w: Int, h: Int, mode: Int): ImageBitmap { val room = Room(); return pixelImage(w, h) { x, y -> val (o, d) = roomRay(x + .5f, y + .5f, w, h); argb(gamma(direct(room, o, d, mode))) } }
private fun roomPath(w: Int, h: Int, spp: Int): ImageBitmap { val room = Room(); return pixelImage(w, h) { x, y ->
    val r = Rng((x * 73856093) xor (y * 19349663) or 1); repeat(8) { r.next() }; var c = V3(0f, 0f, 0f)
    repeat(spp) { val (o, d) = roomRay(x + r.next(), y + r.next(), w, h); val p = path(room, o, d, r); c += V3(min(p.x, 4f), min(p.y, 4f), min(p.z, 4f)) }; c = c * (1f / spp); argb(gamma(V3(aces(c.x * 1.3f), aces(c.y * 1.3f), aces(c.z * 1.3f)))) } }

private fun LazyListScope.l10Rays() {
    section("Rasterization, Ray Tracing, Path Tracing") {
        P("All three create an image from the same scene. They ask different questions.")
        Bullets("**Rasterization**: take each triangle and find the pixels it covers. Very fast. But while one triangle is drawn, the GPU knows nothing about the others. Shadows, mirrors and indirect light need separate tricks.",
            "**Ray tracing**: take each pixel, send a ray into the scene and find the first object. From there, send more rays to the light (shadow) and in the mirror direction (reflection).",
            "**Path tracing**: also continue the ray in a **random** direction from every surface, again and again, until it finds light. Average many of these paths per pixel. This simulates how light really spreads.")
        Figure("The direction of the work.", 148) {
            for (k in 0..2) { val x = 6f + k * 105; rect(x, 6, 98, 116, Pal.dim, 1f, 4f); line(x + 28, 30, x + 28, 96, Pal.gray, 2f); circle(x + 72, 74, 14, Pal.blue.copy(alpha = .6f)); if (k > 0) { circle(x + 10, 63, 3, Pal.white); circle(x + 60, 16, 5, Pal.yellow) }
                when (k) { 0 -> { arrow(x + 60, 66, x + 31, 56, Pal.green, 1.3f); arrow(x + 58, 80, x + 31, 78, Pal.green, 1.3f) }
                    1 -> { arrow(x + 12, 63, x + 58, 69, Pal.green, 1.4f); arrow(x + 60, 66, x + 60, 24, Pal.yellow, 1.3f) }
                    else -> { arrow(x + 12, 63, x + 58, 69, Pal.green, 1.3f); arrow(x + 58, 68, x + 44, 112, Pal.orange, 1.3f); arrow(x + 44, 112, x + 90, 96, Pal.orange, 1.3f); arrow(x + 90, 96, x + 64, 22, Pal.orange, 1.3f) } }
                text(x + 49, 136, listOf("rasterization", "ray tracing", "path tracing")[k], Pal.white) }
        }
    }
    section("The Same Room, Three Methods") {
        P("These pictures are calculated on your phone, by a small program with a few dozen lines, while you open this page.")
        val a = remember { roomDirect(110, 110, 0) }; val b = remember { roomDirect(110, 110, 1) }; val c = remember { roomPath(110, 110, 24) }
        Figure("Left: light without shadows, like simple rasterization. Middle: ray traced shadow and mirror. Right: path tracing with soft shadows and colored light from the walls.", 124) { listOf(a, b, c).forEachIndexed { i, im -> image(im, 5 + i * 105, 5, 100, 100, true); text(55 + i * 105, 114, listOf("raster-like", "ray tracing", "path tracing")[i], Pal.white) } }
        Table(listOf(1.1f, 1.2f, 1.2f, 1.2f), listOf("", "Raster", "Ray tracing", "Path tracing"), listOf("Hard shadows", "Shadow map", "Exact", "Exact"), listOf("Soft shadows", "Estimated", "Many rays", "Natural"), listOf("Mirrors", "Tricks", "Exact", "Exact"), listOf("Indirect light", "Prepared", "Extra methods", "Natural"), listOf("Cost", "Low", "High", "Very high"), listOf("Typical problem", "Missing effects", "Cost per ray", "Noise"))
    }
    section("Noise and Samples") {
        P("Each path is random. With only a few paths per pixel, neighboring pixels get very different results: **noise**. The noise decreases with the square root of the number of samples. For half of the noise you need four times as many paths.")
        val s = floatState(1f); val spp = 1 shl s.floatValue.roundToInt()
        TryIt("change the number of samples per pixel.")
        val img = remember(spp) { roomPath(96, 96, spp) }
        Figure("Path tracing with $spp ${if (spp == 1) "sample" else "samples"} per pixel. Films use hundreds or thousands.", 186) { image(img, 75, 8, 170, 170) }
        LabeledSlider("Samples", s, 0f..5f, 4) { "${1 shl it.roundToInt()}" }
        Practice("Games can afford about one or two paths per pixel. A **denoiser**, a filter that uses neighbors, earlier frames and often a neural network, turns the noisy image into a clean one. Most games with ray tracing are **hybrid**: rasterization for the visible surfaces, rays for shadows, reflections or indirect light.")
        History("Arthur Appel used rays for shadows in 1968. Turner Whitted published recursive ray tracing with mirrors and glass in 1980. James Kajiya described path tracing in 1986. Film studios changed to it after 2000, and the first complete path tracing in games came after ray tracing GPUs appeared in 2018.")
    }
}

private fun LazyListScope.l10Deferred() {
    section("Forward Rendering") {
        P("**Forward rendering** is the direct way: draw each object, and the pixel shader calculates the light immediately. With 10 objects and 3 lamps this is no problem. With 1000 objects and 200 lamps it is: each pixel shader must consider all lamps, and hidden surfaces are calculated for nothing.")
    }
    section("Deferred Rendering") {
        P("**Deferred rendering** separates geometry and light. The first pass writes only surface data into several images, the **G-buffer**: color, normal, depth, material. The second pass calculates light for each pixel of the screen, once, using this data.")
        val g = remember { gbuffer() }
        Figure("The G-buffer and the result.", 232) { g.forEachIndexed { i, b -> val x = 8 + (i % 2) * 156; val y = 6 + (i / 2) * 114; image(b, x, y, 148, 96, true); text(x + 74, y + 105, listOf("color (albedo)", "normal", "depth", "light calculated from the other three")[i], if (i == 3) Pal.green else Pal.white, 9.5f) } }
        val n = floatState(40f)
        P("The cost grows differently. Simplified: forward = drawn pixels x lights. Deferred = drawn pixels + lit pixels.")
        val l = n.floatValue; val fw = 3 * l; val df = 3 * 1.5f + l * .15f + 1
        Figure("Relative work per screen pixel with three overlapping surfaces, each lamp reaching 15% of the screen.", 78) { rect(76, 12, min(235f, fw / 300 * 235), 18, Pal.orange); text(70, 21, "forward", Pal.white, 10f, At.Right); rect(76, 42, df / 300 * 235, 18, Pal.green); text(70, 51, "deferred", Pal.white, 10f, At.Right) }
        LabeledSlider("Lights", n, 1f..100f) { "%.0f".format(it) }
        Table(listOf(1f, 1.3f, 1.3f), listOf("", "Forward", "Deferred"), listOf("Many lights", "Expensive", "Good"), listOf("Transparency", "Normal", "Needs an extra forward pass"), listOf("MSAA", "Works", "Difficult"), listOf("Memory", "Little", "Several full-screen images"), listOf("Materials", "Any", "Must fit into the G-buffer"))
        P("Today, many engines use **Forward+** (clustered shading): the view is divided into small blocks, and each block gets a list of the lamps that reach it. This combines advantages of both.")
    }
}

private fun gbuffer(): List<ImageBitmap> {
    val w = 148; val h = 96; val vp = M4.perspective(rad(38f), w / h.toFloat(), 1f, 20f) * M4.lookAt(V3(1.6f, 2.6f, 6f), V3(0f, .3f, 0f))
    val al = SoftRaster(w, h, 0xFF101010.toInt()); val nm = SoftRaster(w, h, 0xFF101010.toInt()); val fin = SoftRaster(w, h, 0xFF101010.toInt())
    val lights = listOf(V3(-1.8f, 1.2f, 1.6f) to V3(1f, .5f, .25f), V3(2f, 1.1f, 1f) to V3(.3f, .6f, 1f), V3(.2f, 2.6f, -1f) to V3(.8f, .9f, .7f))
    fun lit(p: V3, n: V3, c: V3): Int { var s = c * .06f; lights.forEach { (l, k) -> val d = l - p; val q = d.length; s += c * k * (max(0f, n dot (d * (1 / q))) * 1.9f / (.3f + q * q * .6f)) }; return argb(gamma(s)) }
    fun draw(r: SoftRaster, sh: (Frag, V3) -> Int) {
        val floor = listOf(V3(-4f, -.6f, 4f), V3(4f, -.6f, 4f), V3(4f, -.6f, -4f), V3(-4f, -.6f, -4f)); r.quad(vp, floor) { f -> sh(f, if ((kotlin.math.floor(f.world.x) + kotlin.math.floor(f.world.z)).toInt() and 1 == 0) V3(.75f, .75f, .72f) else V3(.35f, .37f, .4f)) }
        cubeFaces(M4.translate(-1.1f, .1f, 0f) * M4.rotY(.5f) * M4.scale(.7f, .7f, .7f)).forEach { q -> r.quad(vp, q) { sh(it, V3(.85f, .3f, .2f)) } }
        sphereTriangles(16, 28).forEach { t -> val v = t.map { val p = it * .85f + V3(1.1f, .25f, 0f); Vtx(vp * V4(p.x, p.y, p.z, 1f), p, it, 0f, 0f) }; r.triangle(v[0], v[1], v[2]) { sh(it, V3(.25f, .6f, .35f)) } }
    }
    draw(al) { _, c -> argb(gamma(c)) }; draw(nm) { f, _ -> argb((f.normal.normalized() + V3(1f, 1f, 1f)) * .5f) }; draw(fin) { f, c -> lit(f.world, f.normal.normalized(), c) }
    return listOf(al.image(), nm.image(), al.depthImage(.8f, .95f), fin.image())
}

private fun LazyListScope.l10Shadow() {
    section("Shadow Mapping") {
        P("The rasterizer does not know if another object blocks the light. The idea of **shadow mapping** (Lance Williams, 1978): a point is lit exactly if the **light can see it**. So render the scene two times.")
        Bullets("**Pass 1**: put the camera at the light and save only the depth. This image is the **shadow map**.", "**Pass 2**: render normally. For each pixel, calculate its distance to the light and compare it with the value in the map. If the map contains a smaller distance, something is in between: shadow.")
        val lx = floatState(80f)
        TryIt("move the light.")
        Figure("The depth that the light has stored, compared with the real distance of two points.", 178) {
            val gx = lx.floatValue; val gy = 14f; val gr = 158f; val bx = 130f; val by = 84f; val bw = 50f; val bh = 16f
            line(6, gr, 314, gr, Pal.gray, 3f); circle(gx, gy, 6, Pal.yellow); val e1 = gx + (bx - gx) * (gr - gy) / (by + (if (gx > bx) 0f else bh) - gy); val e2 = gx + (bx + bw - gx) * (gr - gy) / (by + (if (gx > bx + bw) bh else 0f) - gy)
            line(e1.coerceIn(6f, 314f), gr, e2.coerceIn(6f, 314f), gr, Color(0xFF111111), 5f); line(gx, gy, e1, gr, Pal.dim, 1f, true); line(gx, gy, e2, gr, Pal.dim, 1f, true); box(bx, by, bw, bh, "", Pal.blue)
            for ((px, nm) in listOf((e1 + e2) / 2 to "A", (if (gx < 160) 40f else 280f) to "B")) { val lit = px < min(e1, e2) || px > max(e1, e2); line(gx, gy, px, gr, if (lit) Pal.green else Pal.red, 1.6f); circle(px, gr, 4, if (lit) Pal.green else Pal.red); text(px, gr + 11, "$nm: " + if (lit) "lit" else "shadow", if (lit) Pal.green else Pal.red, 10f); if (!lit) { val t = (by - gy) / (gr - gy); circle(gx + (px - gx) * t, by, 3.5f, Pal.yellow) } }
            text(312, 30, "yellow point: depth in the\nshadow map, smaller than A", Pal.yellow, 9f, At.Right)
        }
        LabeledSlider("Light", lx, 20f..290f) { "%.0f".format(it) }
        Code("shadow.hlsl", """
            Texture2D              shadowMap : register(t0);
            SamplerComparisonState cmp       : register(s0);

            float shadow(float4 lightSpacePos) {               // position, seen from the light
                float3 p  = lightSpacePos.xyz / lightSpacePos.w;
                float2 uv = p.xy * float2(0.5, -0.5) + 0.5;
                float bias = 0.001, sum = 0;
                for (int y = -1; y <= 1; ++y)                  // 3 x 3 samples: softer edge
                    for (int x = -1; x <= 1; ++x)
                        sum += shadowMap.SampleCmpLevelZero(cmp, uv, p.z - bias, int2(x, y));
                return sum / 9;                                // 1 = lit, 0 = shadow
            }
        """)
        P("Typical problems, which you can see in many games:")
        Bullets("**Shadow acne**: stripes, because rounding makes a surface shadow itself. A small offset, the **bias**, helps.", "**Peter Panning**: the bias is too large, and the shadow is separated from the object.", "**Blocky edges**: the map has too few pixels. **Cascaded shadow maps** use several maps: a detailed one near the camera and coarser ones for the distance.")
    }
}

private fun LazyListScope.l10Pbr() {
    section("Physically Based Rendering") {
        P("Blinn-Phong has a weakness: nothing prevents a surface from reflecting more light than it receives. Artists adjusted materials for each scene. **Physically based rendering** (PBR) uses rules of physics, so a material looks right in every light.")
        Bullets("**Energy conservation**: diffuse and specular together are never more than the incoming light. A sharper highlight must be brighter, a blurred one darker.", "**Fresnel effect**: every surface reflects more at a flat angle. Look at a lake: at your feet you see the bottom, in the distance you see the sky.", "**Microfacets**: a rough surface consists of tiny mirrors with different directions. **Roughness** says how different they are.")
        Figure("Tiny mirrors: a smooth surface reflects in one direction, a rough one in many.", 104) {
            for (k in 0..1) { val x0 = 14f + k * 156; val pts = (0..16).map { i -> x0 + i * 8.5f to 84f + if (k == 1) (hash(i, 7) - .5f) * 16 else (hash(i, 7) - .5f) * 1.5f }; poly(pts, Pal.gray, 2.4f, closed = false)
                for (i in 0..4) { val x = x0 + 22 + i * 22; arrow(x - 24, 24, x, 80, Pal.yellow, 1f); val a = if (k == 1) (hash(i, 3) - .5f) * 1.9f + .4f else .4f; arrow(x, 80, x + 50 * sin(a), 80 - 50 * cos(a), Pal.green, 1f) }; text(x0 + 68, 10, if (k == 0) "smooth" else "rough", Pal.white) }
        }
        val im = remember { (0..1).flatMap { m -> (0..4).map { r -> materialSphere(64, if (m == 0) V3(.6f, .05f, .04f) else V3(1f, .6f, .16f), .1f + r * .21f, m.toFloat(), V3(-.6f, .7f, .8f)) } } }
        Figure("Two parameters create many materials. Top: plastic. Bottom: gold. Roughness grows from left to right.", 142) { im.forEachIndexed { i, b -> image(b, 10 + (i % 5) * 61, 4 + (i / 5) * 62, 56, 56, true) }; text(160, 133, "roughness 0.1    0.3    0.5    0.7    0.9", Pal.gray, 9.5f) }
        P("Artists normally need only a few values: base color, roughness and metalness. The work behind it was made popular by Disney's \"principled\" model in 2012, and since about 2014 nearly all engines use it.")
        Practice("PBR needs matching light. A good material looks dull with one lamp and a constant ambient color. **Image-based lighting** uses a photo of the surroundings in all directions as the light source.")
    }
}

private fun glassScene(kind: Int) = pixelImage(150, 120) { px, py ->
    val o = V3(0f, 1f, 4f); val d0 = V3((px + .5f - 75) / 60f * .3f, (60 - py - .5f) / 60f * .3f - .06f, -1f).normalized(); val c = V3(0f, .75f, 0f); val r = .75f
    fun back(p: V3, d: V3): V3 { if (d.y < -1e-3f) { val t = -p.y / d.y; val q = p + d * t; if (q.z > -9f) { val k = (kotlin.math.floor(q.x * 1.5f) + kotlin.math.floor(q.z * 1.5f)).toInt() and 1; return if (k == 0) V3(.8f, .8f, .75f) else V3(.15f, .3f, .5f) } }; return lerp(V3(.75f, .82f, .9f), V3(.15f, .35f, .7f), sat(d.y * 1.6f + .1f)) }
    val t = raySphere(o, d0, c, r)
    argb(gamma(if (t == null) back(o, d0) else { val p = o + d0 * t; val n = (p - c) * (1 / r); val cs = -(d0 dot n); val fr = .04f + .96f * (1 - cs).pow(5)
        val refl = back(p, reflect(d0, n))
        fun refr(d: V3, m: V3, eta: Float): V3? { val ci = -(d dot m); val k = 1 - eta * eta * (1 - ci * ci); return if (k < 0) null else (d * eta + m * (eta * ci - sqrt(k))).normalized() }
        val inside = refr(d0, n, 1 / 1.5f)!!; val t2 = -2 * (inside dot (p - c)); val p2 = p + inside * t2; val out = refr(inside, (c - p2) * (1 / r), 1.5f) ?: inside
        when (kind) { 0 -> refl * .92f; 1 -> back(p2, out) * .95f; else -> back(p2, out) * (1 - fr) + refl * fr } })) }

private fun LazyListScope.l10Reflect() {
    section("Reflection and Refraction") {
        P("**Reflection**: light bounces off with the same angle. **Refraction**: light enters a transparent material and changes its direction, because it is slower there. The **index of refraction** describes how much: water 1.33, glass about 1.5, diamond 2.4.")
        val im = remember { (0..2).map { glassScene(it) } }
        Figure("Mirror, refraction only, and real glass: refraction in the middle, reflection at the edge (Fresnel).", 104) { im.forEachIndexed { i, b -> image(b, 5 + i * 105, 5, 100, 80, true); text(55 + i * 105, 95, listOf("reflection", "refraction", "both = glass")[i], Pal.white) } }
        P("With ray tracing, both are simple: send another ray. A rasterizer needs substitutes:")
        Table(listOf(1.2f, 1.6f, 1.5f), listOf("Technique", "How", "Limit"), listOf("Environment map", "Six pictures of the surroundings (cube map)", "Static, no exact position"), listOf("Planar reflection", "Render the scene again, mirrored", "Only flat mirrors, double cost"), listOf("Screen-space", "Follow the ray in the depth buffer", "Only visible things"), listOf("Ray traced", "Real rays", "Expensive"))
    }
    section("Screen-Space Reflections") {
        P("**Screen-space reflections** (SSR) follow the reflected ray step by step through the finished image. At each step the depth buffer tells if the ray is behind a surface. If so, take the color from the image.")
        Figure("The ray finds the wall, because the wall is on the screen. The back of the box is not in the image and cannot be reflected.", 150) {
            line(20, 124, 300, 124, Pal.blue, 3f); rect(236, 24, 14, 100, Pal.orange.copy(alpha = .7f)); rect(56, 100, 30, 24, Pal.gray.copy(alpha = .6f)); text(71, 112, "box", Pal.white, 9f); circle(24, 40, 5, Pal.white); text(24, 54, "camera", Pal.white, 9f)
            arrow(28, 42, 178, 122, Pal.white, 1.2f, true); for (i in 1..5) circle(178 + i * 10.5f, 124 - i * 8.4f, 2.6f, Pal.green); line(178, 124, 236, 78, Pal.green, 1.4f); circle(236, 78, 4, Pal.yellow); text(262, 78, "hit", Pal.yellow, 10f, At.Left); text(160, 140, "smooth floor", Pal.blue, 9.5f)
        }
        P("The method is cheap and works for all objects. You can see its limit in many games: when you look down at a lake, the reflections of the mountains disappear from the top, because the mountains have left the screen. A cube map or real rays then fill the gap.")
    }
}

private fun LazyListScope.l10Global() {
    section("Global Illumination") {
        P("In the real world, a room is bright even where no lamp shines directly. Light bounces from walls, floor and furniture. **Global illumination** (GI) means considering this **indirect** light. A red wall colors the floor beside it: **color bleeding**.")
        val a = remember { roomDirect(130, 130, 1) }; val b = remember { roomPath(130, 130, 32) }
        Figure("Left: only direct light, plus a constant. Right: with global illumination. Look at the ceiling and at the color of the floor near the walls.", 172) { image(a, 8, 6, 148, 148, true); image(b, 164, 6, 148, 148, true); text(82, 163, "direct light", Pal.white); text(238, 163, "global illumination", Pal.green) }
        P("Methods for real time:")
        Bullets("**Baked lightmaps**: calculate the light for hours before release and save it in textures. Excellent quality, but lamps and walls may not move.", "**Light probes**: points in the room that store the light from all directions. Moving objects use the nearest ones.", "**Dynamic methods**: voxels, distance fields or a few real rays per pixel, reused over several frames. Unreal Engine's Lumen is a well-known example.")
    }
    section("Ambient Occlusion") {
        P("Corners, cracks and the area below a car are darker, because less light from the surroundings arrives there. **Ambient occlusion** (AO) approximates only this part: how much of the sky does a point see?")
        val im = remember { fun img(k: Int) = pixelImage(140, 100) { x, y -> aoPixel(x, y, k) }
            listOf(img(0), img(1), img(2)) }
        Figure("Constant ambient light, the occlusion factor, and both multiplied.", 100) { im.forEachIndexed { i, b -> image(b, 5 + i * 105, 6, 100, 72, true); text(55 + i * 105, 88, listOf("ambient", "occlusion", "result")[i], Pal.white) } }
        P("**SSAO** (screen-space ambient occlusion) became known with Crysis in 2007. It tests points around each pixel in the depth buffer. If many of them are inside other geometry, the pixel becomes darker. It is cheap, but a dark border around objects shows that it is only an estimate.")
    }
}

private fun aoPixel(px: Int, py: Int, kind: Int): Int {
    val o = V3(0f, 1.5f, 4.4f); val d = V3((px - 70) / 70f * .62f, (50 - py) / 70f * .62f - .3f, -1f).normalized(); val balls = listOf(V3(-.6f, .55f, 0f) to .55f, V3(.45f, .42f, .35f) to .42f)
    var t = 1e9f; var n = V3(0f, 0f, 1f); var col = V3(.7f, .7f, .7f)
    if (d.y < 0) { t = -o.y / d.y; n = V3(0f, 1f, 0f) }; if (d.z < 0) { val q = (-1.1f - o.z) / d.z; if (q < t) { t = q; n = V3(0f, 0f, 1f); col = V3(.6f, .65f, .7f) } }
    balls.forEachIndexed { i, (c, r) -> raySphere(o, d, c, r)?.let { if (it < t) { t = it; n = (o + d * it - c) * (1 / r); col = if (i == 0) V3(.85f, .45f, .25f) else V3(.35f, .6f, .85f) } } }
    val p = o + d * t; var open = 0; val m = 48; val tx = (if (abs(n.x) > .7f) V3(0f, 1f, 0f) else V3(1f, 0f, 0f)).let { (it cross n).normalized() }; val b = n cross tx
    for (i in 0 until m) { val u = (i + .5f) / m; val a = i * 2.39996f; val s = sqrt(u); val w = tx * (s * cos(a)) + b * (s * sin(a)) + n * sqrt(1 - u); val q = p + n * .003f
        var hit = balls.any { (c, r) -> (raySphere(q, w, c, r) ?: 9f) < 1.4f }; if (w.y < 0 && -q.y / w.y < 1.4f) hit = true; if (w.z < 0 && (-1.1f - q.z) / w.z < 1.4f) hit = true; if (!hit) open++ }
    val ao = open / m.toFloat(); return argb(gamma(when (kind) { 0 -> col * .75f; 1 -> V3(1f, 1f, 1f) * ao; else -> col * (.8f * ao) }))
}

/** A night street with bright lamps, linear light values. Used by the post effect figures. */
private fun street(w: Int, h: Int): Array<V3> = Array(w * h) { i ->
    val x = (i % w + .5f) / w; val y = (i / w + .5f) / h; var c = lerp(V3(.02f, .03f, .08f), V3(.08f, .07f, .12f), y)
    if (y > .66f) c = V3(.05f, .05f, .06f) * (1.4f - y)
    for (k in 0..6) { val bx = k * .15f; val bh = .25f + hash(k, 9) * .3f; if (x > bx && x < bx + .13f && y > .66f - bh && y < .66f) { c = V3(.03f, .03f, .05f); val wx = ((x - bx) / .13f * 4); val wy = (y - (.66f - bh)) / bh * 6; if (wx % 1 in .25f..0.75f && wy % 1 in .25f..0.75f && hash(k * 7 + wx.toInt(), wy.toInt(), 4) > .55f) c = V3(1.6f, 1.1f, .5f) } }
    for (k in 0..2) { val lx = .18f + k * .32f; val dx = (x - lx) * w / h; val dy = y - .4f; if (sqrt(dx * dx + dy * dy) < .035f) c = V3(9f, 7f, 4f); if (abs(x - lx) < .004f && y > .43f && y < .72f) c = V3(.03f, .03f, .03f) }
    c
}
private fun blur(src: Array<V3>, w: Int, h: Int, r: Int): Array<V3> { val k = FloatArray(2 * r + 1) { exp(-((it - r).toFloat().pow(2)) / (r * r * .4f)) }; val s = k.sum()
    fun pass(a: Array<V3>, dx: Int, dy: Int) = Array(w * h) { i -> var c = V3(0f, 0f, 0f); for (j in -r..r) { val x = (i % w + dx * j).coerceIn(0, w - 1); val y = (i / w + dy * j).coerceIn(0, h - 1); c += a[y * w + x] * (k[j + r] / s) }; c }
    return pass(pass(src, 1, 0), 0, 1) }
private fun show(a: Array<V3>, w: Int, h: Int, f: (V3) -> V3 = { it }) = pixelImage(w, h) { x, y -> argb(gamma(f(a[y * w + x]))) }

private fun LazyListScope.l10Post() {
    section("Post-Processing") {
        P("**Post-processing** effects work on the finished image, not on the geometry. Their cost depends only on the resolution. Many imitate errors of real cameras, because we know them from films.")
    }
    section("Bloom") {
        P("Very bright light spreads inside a lens and in the eye and creates a glow. A display cannot really show \"brighter than white\". **Bloom** imitates the glow, and the brain accepts the light as very bright. The steps: extract the bright parts, blur them, add them to the image.")
        val k = floatState(1f); val w = 140; val h = 84
        val data = remember { val s = street(w, h); val br = Array(w * h) { val c = s[it]; if (max(c.x, max(c.y, c.z)) > 1f) c else V3(0f, 0f, 0f) }; s to Array(w * h) { V3(0f, 0f, 0f) }.let { _ -> val a = blur(br, w, h, 4); val b = blur(br, w, h, 13); Array(w * h) { a[it] * .5f + b[it] * .9f } } }
        val out = remember(k.floatValue) { show(Array(w * h) { data.first[it] + data.second[it] * k.floatValue }, w, h) }; val raw = remember { show(data.first, w, h) }; val glow = remember { show(data.second, w, h) }
        Figure("Without bloom, the blurred bright parts, and the sum.", 206) { image(raw, 6, 6, 150, 90, true); image(glow, 164, 6, 150, 90, true); image(out, 85, 108, 150, 90, true); text(20, 104, "original", Pal.gray, 9f, At.Left); text(300, 104, "glow", Pal.gray, 9f, At.Right); text(242, 150, "sum", Pal.green, 10f, At.Left) }
        LabeledSlider("Bloom", k, 0f..2f)
    }
    section("Motion Blur") {
        P("A film camera opens its shutter for a part of each frame, and moving objects become blurred. A computer image is infinitely sharp. **Motion blur** uses a **velocity buffer**, which stores how far each pixel has moved since the last frame, and averages colors along this path.")
        Figure("A ball that moves to the right: 1 sharp sample, and the average of 24 samples.", 84) { for (k in 0..1) { rect(8 + k * 156, 6, 148, 58, Color(0xFF22384A)); if (k == 0) circle(82, 35, 17, Pal.orange) else for (i in 0..23) circle(208 + i * 2.6f, 35, 17, Pal.orange.copy(alpha = .07f)) }; text(82, 74, "sharp", Pal.white); text(238, 74, "motion blur", Pal.white) }
    }
    section("Depth of Field") {
        P("A lens is sharp at only one distance. Everything in front of it and behind it becomes a blurred disk. **Depth of field** uses the depth buffer to decide how strongly each pixel is blurred. It directs attention, like in a portrait photo.")
        val f = floatState(.5f)
        TryIt("move the focus from the front to the back.")
        Figure("Three columns at different distances.", 128) {
            rect(6, 6, 308, 108, Color(0xFF16242F)); listOf(Triple(.05f, 70f, Pal.red), Triple(.5f, 165f, Pal.green), Triple(.95f, 245f, Pal.blue)).reversed().forEach { (z, x, c) -> val r = abs(z - f.floatValue) * 16; val hh = 92 - z * 50; val ww = 36 - z * 18; val n = 14
                if (r < .8f) rect(x - ww / 2, 108 - hh, ww, hh, c) else for (i in 0 until n) { val a = i * 2.39996f; val q = r * sqrt((i + .5f) / n); rect(x - ww / 2 + q * cos(a), 108 - hh + q * sin(a), ww, hh, c.copy(alpha = .13f)) } }
        }
        LabeledSlider("Focus", f, 0f..1f)
        Practice("In games, these effects are a matter of taste. The eye of the player can look anywhere, but the program does not know where. For this reason many players switch off depth of field and motion blur.")
    }
}

private fun LazyListScope.l10Hdr() {
    section("HDR Rendering") {
        P("Direct sunlight is thousands of times brighter than a dark room. An 8-bit image stores only the range 0 to 1, and everything above it becomes white. **HDR rendering** (high dynamic range) calculates with floating-point render targets, so the sun can have the value 1000.")
    }
    section("Tone Mapping") {
        P("At the end, the large range must fit the display. **Tone mapping** compresses bright values smoothly instead of cutting them off. Before that, the **exposure** brightens or darkens the whole image, like the setting of a camera.")
        val e = floatState(0f); val m = intState(2); val w = 150; val h = 90
        val src = remember { val s = street(w, h); val g = blur(s, w, h, 10); Array(w * h) { s[it] + g[it] * .4f } }
        TryIt("change the exposure and compare the curves.")
        Choice(m, "Cut off", "Reinhard", "Filmic")
        fun map(x: Float) = when (m.intValue) { 0 -> sat(x); 1 -> reinhard(x); else -> aces(x) }
        val img = remember(e.floatValue, m.intValue) { val k = 2f.pow(e.floatValue) * 1.6f; show(src, w, h) { V3(map(it.x * k), map(it.y * k), map(it.z * k)) } }
        Figure("The same HDR image, shown with different curves. Right: brightness in the scene and on the display.", 140) {
            image(img, 6, 6, 200, 120, true); arrow(222, 116, 314, 116, Pal.gray, 1f); arrow(222, 116, 222, 14, Pal.gray, 1f); curve(Pal.yellow, 2f) { t -> 222 + t * 86 to 116 - 90 * map(t * 5) }; line(222, 26, 310, 26, Pal.dim, .8f, true); text(268, 128, "scene 0 to 5", Pal.gray, 8.5f)
        }
        LabeledSlider("Exposure", e, -3f..3f) { "%+.1f".format(Locale.US, it) }
        Code("tonemap.hlsl", """
            float3 toneMap(float3 hdr, float exposure) {
                float3 x = hdr * exposure;
                x = x * (2.51 * x + 0.03) / (x * (2.43 * x + 0.59) + 0.14);  // filmic curve
                return pow(saturate(x), 1 / 2.2);                            // for the display
            }
        """)
        Practice("Do not confuse HDR **rendering** with an HDR **display**. Rendering in HDR also helps on a normal screen. An HDR display (HDR10, Dolby Vision) can show a larger range, so the tone mapping compresses less.")
    }
}

private fun LazyListScope.l10Taa() {
    section("Temporal Anti-Aliasing") {
        P("Supersampling is expensive because it calculates many samples per pixel in one frame. **Temporal anti-aliasing** (TAA) spreads them over time. In each frame the camera is moved by a fraction of a pixel. The result is mixed with the earlier frames.")
        val n = floatState(1f); val k = n.floatValue.roundToInt()
        TryIt("collect more frames.")
        val img = remember(k) { pixelImage(24, 16) { x, y -> var c = 0f; for (i in 0 until k) { val ox = if (k == 1) .5f else halton(i + 1, 2); val oy = if (k == 1) .5f else halton(i + 1, 3); val u = x + ox; val v = y + oy; if (v > 13 - u * .42f && v < 15.5f - u * .3f || (u - 6) * (u - 6) + (v - 5) * (v - 5) < 14) c += 1f / k }; argb(lerp(V3(.09f, .14f, .19f), V3(1f, .82f, .3f), c)) } }
        Figure("$k ${if (k == 1) "frame" else "frames"}. Right: the sample positions inside of one pixel.", 154) { image(img, 6, 8, 207, 138); rect(226, 34, 84, 84, Pal.gray, 1f); for (i in 0 until k) circle(226 + 84 * (if (k == 1) .5f else halton(i + 1, 2)), 34 + 84 * (if (k == 1) .5f else halton(i + 1, 3)), 3, Pal.yellow) }
        LabeledSlider("Frames", n, 1f..16f, 14) { "%.0f".format(it) }
        P("When the camera moves, the old image does not fit any more. The velocity buffer tells where each pixel was in the last frame (**reprojection**). If an old color is not plausible, because something was hidden before, it is rejected. When this fails, you see **ghosting**, a shadow that follows moving objects, or a slightly blurred image.")
    }
    section("Image Upscaling") {
        P("The cost of a frame grows with the number of pixels. **Upscaling** calculates a smaller image, for example 1440p, and enlarges it to 4K. That is 44% of the pixels. Simple enlarging is blurry. Modern methods collect real detail from several frames, like TAA.")
        val im = remember { fun sc(u: Float, v: Float): V3 { val a = kotlin.math.atan2(v - .5f, u - .5f); val r = sqrt((u - .5f).pow(2) + (v - .5f).pow(2)); return if (r > .47f) V3(.09f, .14f, .19f) else if (sin(a * 18) > 0) V3(.95f, .8f, .3f) else V3(.15f, .35f, .6f) }
            val lo = Array(24 * 24) { sc((it % 24 + .5f) / 24, (it / 24 + .5f) / 24) }; val hi = pixelImage(96, 96) { x, y -> var c = V3(0f, 0f, 0f); for (j in 0..2) for (i in 0..2) c += sc((x + (i + .5f) / 3) / 96, (y + (j + .5f) / 3) / 96); argb(c * (1 / 9f)) }; Triple(pixelImage(24, 24) { x, y -> argb(lo[y * 24 + x]) }, pixelImage(96, 96) { x, y -> val u = (x + .5f) / 4 - .5f; val v = (y + .5f) / 4 - .5f; val a = kotlin.math.floor(u).toInt(); val b = kotlin.math.floor(v).toInt(); val g = { p: Int, q: Int -> lo[q.coerceIn(0, 23) * 24 + p.coerceIn(0, 23)] }; argb(lerp(lerp(g(a, b), g(a + 1, b), u - a), lerp(g(a, b + 1), g(a + 1, b + 1), u - a), v - b)) }, hi) }
        Figure("Low resolution, simple bilinear enlargement, and the goal: the image that many frames together can reconstruct.", 122) { image(im.first, 6, 6, 98, 98); image(im.second, 111, 6, 98, 98); image(im.third, 216, 6, 98, 98); text(55, 113, "24 x 24", Pal.white); text(160, 113, "bilinear", Pal.orange); text(265, 113, "goal", Pal.green) }
        P("NVIDIA **DLSS**, AMD **FSR** and Intel **XeSS** are the well-known methods. They use color, depth and velocity of several frames. DLSS uses a neural network, and newer versions of the other two do so too. As of December 2026, common versions are DLSS 4.5, FSR 4.1 and XeSS 3. NVIDIA announced DLSS 5, which also changes light and materials with a neural network, in March 2026.")
        P("**Frame generation** goes one step further: it calculates complete frames between two rendered ones. The motion looks smoother, but the game does not react faster. The real frame must even wait for a moment, so the delay grows a little.")
        Table(listOf(1.2f, 1f, 1.6f), listOf("Technique", "Cost", "Advantage and price"), listOf("SSAA 4x", "Very high", "Best edges and textures"), listOf("MSAA 4x", "Medium", "Good edges, nothing inside of surfaces"), listOf("FXAA", "Very low", "Smooth edges, blurs text"), listOf("TAA", "Low", "Calm image, possible ghosting"), listOf("Upscaling", "Negative", "Saves time; artifacts if the input is too small"))
    }
}

private fun halton(i0: Int, b: Int): Float { var i = i0; var f = 1f; var r = 0f; while (i > 0) { f /= b; r += f * (i % b); i /= b }; return r }
