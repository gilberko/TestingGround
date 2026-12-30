package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import java.util.Locale
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

internal val lesson07 = Lesson(7, "Lighting and Textures", "How surfaces get light, detail and material", listOf(
    LessonTab("Lights") { l7Lights() },
    LessonTab("Reflection Models") { l7Reflection() },
    LessonTab("Shading") { l7Shading() },
    LessonTab("Shadows") { l7Shadows() },
    LessonTab("Textures") { l7Textures() },
    LessonTab("Filtering and Mipmaps") { l7Filtering() },
    LessonTab("Bump and Normal") { l7Normal() },
    LessonTab("Materials") { l7Materials() },
    LessonTab("Summary") { summary(
        "**Directional lights** have only a direction, **point lights** shine in all directions and get weaker with the distance, **spotlights** shine into a cone.",
        "The simple light model is **ambient + diffuse + specular**: general brightness, matte reflection and shiny highlight.",
        "**Lambert**: diffuse brightness = max(0, N · L). It depends on the surface normal and the light, but not on the camera.",
        "**Phong** and **Blinn-Phong** add a highlight that depends on the camera.",
        "**Flat, Gouraud and Phong shading** calculate light per triangle, per vertex or per pixel.",
        "**Texture mapping** uses **UV coordinates** to put an image onto a surface.",
        "**Filtering** and **mipmaps** avoid blocks when a texture is enlarged and flickering when it is reduced.",
        "**Normal mapping** changes only the normals, not the geometry. The surface looks detailed, but the outline stays the same.",
        "A **material** is a set of parameters and textures plus the shader that uses them.") }
))

private fun Float.f(d: Int = 2) = "%.${d}f".format(Locale.US, this)
private val BASE = V3(.25f, .55f, .95f)

private fun LazyListScope.l7Lights() {
    section("Why Light Matters") {
        P("We do not see objects, we see the light that they reflect. Without lighting, a sphere is only a colored disk. Differences in brightness tell the brain what the shape is.")
        val imgs = remember { listOf(sphereImage(90, V3(0f, 0f, 1f), 1f, 0f, 0f), sphereImage(90, V3(-.6f, .7f, .6f))) }
        Figure("The same sphere, without and with lighting.", 118) { image(imgs[0], 50, 6, 90, 90, true); image(imgs[1], 180, 6, 90, 90, true); text(95, 107, "one color", Pal.gray); text(225, 107, "with light", Pal.green) }
    }
    section("Light Sources") {
        P("Real light is complicated. Real-time graphics uses simplified **light sources**:")
        Figure("Directional light, point light and spotlight.", 138) {
            for (i in 0..4) arrow(16 + i * 16, 14, 34 + i * 16, 86, Pal.yellow, 1.4f); circle(160, 50, 7, Pal.yellow); for (i in 0..11) { val a = i * PI.toFloat() / 6; arrow(160 + 12 * cos(a), 50 + 12 * sin(a), 160 + 38 * cos(a), 50 + 38 * sin(a), Pal.yellow, 1.3f) }
            poly(Pal.yellow.copy(alpha = .25f), 265, 16, 232, 100, 298, 100); circle(265, 16, 6, Pal.yellow); line(265, 16, 232, 100, Pal.yellow, 1f); line(265, 16, 298, 100, Pal.yellow, 1f)
            for ((x, w) in listOf(10 to 92, 114 to 92, 220 to 92)) line(x, 102, x + w, 102, Pal.gray, 2f)
            text(56, 120, "directional\n(sun)", Pal.white, 9.5f); text(160, 120, "point\n(lamp)", Pal.white, 9.5f); text(265, 120, "spotlight\n(torch)", Pal.white, 9.5f)
        }
        Bullets("**Directional light**: so far away that all rays are parallel. It has a direction, but no position. Example: the sun.",
            "**Point light**: shines from one point in all directions. Its strength falls with the square of the distance: at twice the distance only a quarter arrives.",
            "**Spotlight**: a point light that is limited to a cone, usually with a soft edge.",
            "**Area light**: a surface that shines, such as a window. It creates soft shadows and is much more expensive.")
        Code("light.hlsl", """
            // Point light with a limited range, as many engines do it
            float attenuation(float distance, float range) {
                float f = saturate(1 - pow(distance / range, 4));
                return f * f / (distance * distance + 1);
            }

            // Spotlight: 1 in the middle, 0 outside of the cone
            float spot(float3 toLight, float3 spotDir, float cosInner, float cosOuter) {
                float c = dot(-toLight, spotDir);
                return saturate((c - cosOuter) / (cosInner - cosOuter));
            }
        """)
        Practice("The square law never reaches zero. Without a limit, each lamp influences the complete world, and each pixel must consider each lamp. A range allows the engine to skip lights that are too far away.")
    }
}

private fun LazyListScope.l7Reflection() {
    section("Ambient, Diffuse, Specular") {
        P("The classic model splits the reflected light into three parts and adds them.")
        val i = remember { val l = V3(-.6f, .7f, .6f); listOf(sphereImage(80, l, .2f, 0f, 0f), sphereImage(80, l, 0f, .8f, 0f), sphereImage(80, l, 0f, 0f, .8f, 40f), sphereImage(80, l, .2f, .8f, .8f, 40f)) }
        Figure("Three parts and their sum.", 98) { i.forEachIndexed { k, b -> circle(38 + k * 81, 40, 31, Color.Black); image(b, 7 + k * 81, 9, 62, 62, true); text(38 + k * 81, 86, listOf("ambient", "diffuse", "specular", "sum")[k], if (k == 3) Pal.green else Pal.white); if (k < 3) text(78.5f + k * 81, 40, if (k < 2) "+" else "=", Pal.white, 14f) } }
        Bullets("**Ambient**: a constant value for light that arrives from everywhere, reflected by walls and sky. A very rough approximation.", "**Diffuse**: matte reflection. The light enters the surface a little and leaves in all directions, with the color of the material.", "**Specular**: a shiny **highlight**, a blurred mirror image of the light source. On plastic it has the color of the light.")
    }
    section("The Role of Surface Normals: Lambertian Reflection") {
        P("Light that hits a surface straight is concentrated on a small area. At a flat angle, the same light spreads over a larger area, so each point receives less. The share is the cosine of the angle between the **normal** N and the direction to the light L, and that is the dot product.")
        val a = floatState(35f)
        TryIt("change the angle of the light.")
        Figure("The same beam covers more surface at a flat angle.", 164) {
            val an = rad(a.floatValue); val cx = 130f; val cy = 122f; val dx = sin(an); val dy = -cos(an); val half = 18f; val e = (half / max(.08f, cos(an))).coerceAtMost(105f)
            line(20, cy, 240, cy, Pal.gray, 3f); val b = max(0f, cos(an)); line(cx - e, cy, cx + e, cy, Color(b, b * .9f, b * .5f), 5f)
            for (k in -1..1) { val x = cx + k * e; arrow(x + dx * 96, cy + dy * 96, x + dx * 6, cy + dy * 6, Pal.yellow, 1.3f) }
            arrow(cx, cy, cx, cy - 70, Pal.blue, 2f); text(cx - 12, cy - 66, "N", Pal.blue, 12f, bold = true); text(282, 60, "N · L\n= ${b.f()}", Pal.yellow, 13f, bold = true); text(130, 148, "lit area: ${(1 / max(.08f, cos(an))).f(1)} x", Pal.white, 10f)
        }
        LabeledSlider("Angle", a, 0f..85f) { "%.0f°".format(it) }
        P("Johann Heinrich Lambert described this law in 1760. A perfectly matte, **Lambertian** surface looks equally bright from every direction. That is why the camera does not appear in the formula: diffuse = color * max(0, N · L). The max avoids negative light on the side that is turned away.")
    }
    section("Phong and Blinn-Phong") {
        P("Bui Tuong Phong published a simple model for highlights in the 1970s. Calculate the mirrored light direction R and compare it with the direction to the camera V. If they are close, the point shines: specular = (R · V) ^ shininess. A large exponent gives a small, sharp highlight.")
        P("James **Blinn** changed it in 1977. He uses the **half vector** H between L and V and compares it with the normal: specular = (N · H) ^ shininess. It is cheaper and looks more natural at flat angles. **Blinn-Phong** was the standard of real-time graphics for decades.")
        Figure("Phong compares R with V. Blinn-Phong compares H with N.", 122) {
            for (k in 0..1) { val x = 82f + k * 158; val y = 100f; line(x - 66, y, x + 66, y, Pal.gray, 3f); arrow(x, y, x, y - 78, Pal.blue, 2f); text(x + (if (k == 0) -9 else 9), y - 76, "N", Pal.blue, 11f)
                fun v(d: Float, c: Color, t: String) { val an = rad(d); arrow(x, y, x + 68 * sin(an), y - 68 * cos(an), c, 2f); text(x + 80 * sin(an), y - 80 * cos(an), t, c, 11f) }
                v(-50f, Pal.yellow, "L"); v(30f, Pal.green, "V"); if (k == 0) v(50f, Pal.orange, "R") else v(-10f, Pal.orange, "H"); text(x, 114, if (k == 0) "Phong" else "Blinn-Phong", Pal.white) }
        }
        val pos = remember { mutableStateListOf(Offset(90f, 40f)) }; val shin = floatState(32f); val spec = floatState(.6f); val amb = floatState(.12f); val model = intState(1)
        TryIt("drag the yellow light. Change the model and the shininess.")
        Choice(model, "Phong", "Blinn-Phong")
        val l = V3((pos[0].x - 160) / 70, (92 - pos[0].y) / 70, .9f)
        val img = remember(pos[0], shin.floatValue, spec.floatValue, amb.floatValue, model.intValue) { sphereImage(150, l, amb.floatValue, .8f, spec.floatValue, shin.floatValue, model.intValue == 1) }
        DragFigure("The light is in front of the sphere, in the plane of the yellow point.", 184, pos, { k, o -> pos[k] = o }) { image(img, 85, 17, 150, 150, true); circle(pos[0].x, pos[0].y, 13, Pal.yellow.copy(alpha = .25f)); circle(pos[0].x, pos[0].y, 6, Pal.yellow) }
        LabeledSlider("Shininess", shin, 2f..200f) { "%.0f".format(it) }; LabeledSlider("Specular", spec, 0f..1f); LabeledSlider("Ambient", amb, 0f..0.6f)
        Code("lighting.hlsl", """
            cbuffer Light : register(b0) {
                float3 lightDir; float shininess;     // lightDir points to the light
                float3 lightColor; float ambient;
                float3 cameraPos; float specular;
            };

            float3 blinnPhong(float3 normal, float3 worldPos, float3 albedo) {
                float3 N = normalize(normal);          // interpolation makes it shorter
                float3 L = normalize(lightDir);
                float3 V = normalize(cameraPos - worldPos);
                float3 H = normalize(L + V);

                float diff = max(0, dot(N, L));
                float spec = diff > 0 ? pow(max(0, dot(N, H)), shininess) * specular : 0;
                return albedo * (ambient + diff * lightColor) + spec * lightColor;
            }
        """)
    }
}

/** kind 0 flat, 1 Gouraud, 2 Phong shading of the same low-poly sphere. */
private fun shadedSphere(kind: Int, seg: Int, light: V3): ImageBitmap {
    val r = SoftRaster(110, 110); val eye = V3(0f, 0f, 5f); val vp = M4.perspective(rad(25f), 1f, .1f, 50f) * M4.lookAt(eye, V3(0f, 0f, 0f)); val l = light.normalized()
    fun lit(n: V3, p: V3) = shade(n.normalized(), l, (eye - p).normalized(), BASE, .12f, .8f, .6f, 40f)
    sphereTriangles(seg / 2 + 1, seg).forEach { t ->
        val fn = ((t[1] - t[0]) cross (t[2] - t[0])).normalized(); val c = lit(fn, (t[0] + t[1] + t[2]) * (1 / 3f))
        // for Gouraud the normal slot carries the finished vertex color
        val v = t.map { Vtx(vp * V4(it.x, it.y, it.z, 1f), it, if (kind == 1) lit(it, it) else it, 0f, 0f) }
        r.triangle(v[0], v[1], v[2]) { f -> argb(when (kind) { 0 -> c; 1 -> f.normal; else -> lit(f.normal, f.world) }) }
    }
    return r.image()
}

private fun LazyListScope.l7Shading() {
    section("Flat, Gouraud and Phong Shading") {
        P("We know how to calculate the light for one point. The next question is: for **which** points do we do it? There are three classic answers.")
        val seg = floatState(12f); val lx = floatState(-.5f); val n = seg.floatValue.toInt()
        val im = remember(n, lx.floatValue) { (0..2).map { shadedSphere(it, n, V3(lx.floatValue, .6f, .8f)) } }
        TryIt("use few segments and move the light. Watch the highlight of the middle sphere.")
        Figure("The same mesh with three shading methods.", 128) { im.forEachIndexed { i, b -> image(b, 6 + i * 104, 6, 100, 100, true); text(56 + i * 104, 117, listOf("flat", "Gouraud", "Phong")[i], Pal.white, 11f) } }
        LabeledSlider("Segments", seg, 6f..32f) { it.toInt().toString() }; LabeledSlider("Light x", lx, -1.2f..1.2f)
        Bullets("**Flat shading**: one calculation per triangle. Every facet is visible.", "**Gouraud shading** (1971): one calculation per vertex, then interpolate the **color**. Smooth, but a highlight in the middle of a triangle is lost or flickers when the object turns.", "**Phong shading**: interpolate the **normal** and calculate the light for every pixel. Best quality. This is the standard today.")
        Table(listOf(1f, 1.2f, 1.2f), listOf("Method", "Light calculated", "Where"), listOf("Flat", "Per triangle", "Any stage"), listOf("Gouraud", "Per vertex", "Vertex shader"), listOf("Phong", "Per pixel", "Pixel shader"))
        P("Do not confuse the two names: the Phong **reflection model** is a formula for a point. Phong **shading** says that it is calculated for each pixel. You can combine Phong shading with any reflection model.")
        History("Fixed-function graphics cards of the 1990s could only do Gouraud shading. Lighting for each pixel became usual with pixel shaders after 2001.")
    }
}

private fun LazyListScope.l7Shadows() {
    section("Shadows") {
        P("The formulas above ask only: is the surface turned toward the light? They do not ask if something is **between** the surface and the light. So a simple renderer has no **shadows**, and objects seem to float.")
        val im = remember { (0..2).map { k -> pixelImage(100, 80) { x, y -> shadowPixel(x, y, k) } } }
        Figure("The same scene without a shadow, with a hard shadow and with a soft shadow.", 104) { im.forEachIndexed { i, b -> image(b, 6 + i * 104, 6, 100, 80, true); text(56 + i * 104, 95, listOf("none", "hard", "soft")[i], Pal.white) } }
        P("A point light creates a **hard shadow**: a point is either lit or not. A real lamp has a size, and some points see only a part of it. This zone of partial light, the **penumbra**, makes a **soft shadow**. It becomes wider with the distance from the object.")
        P("The main techniques:")
        Bullets("**Blob shadow**: a dark spot below the character. Very cheap, and enough for many games.", "**Shadow volumes**: the shadow as geometry, counted with the stencil buffer. Exact and hard edges.", "**Shadow mapping**: render the scene from the light, store the depth, compare later. The standard method; Lesson 10 explains it.", "**Ray tracing**: send a ray to the light and look if something is in the way.")
        Practice("Shadows are information. They show how high a character is above the ground. In platform games a simple blob directly below the player is often better for the gameplay than a realistic shadow.")
    }
}

private fun shadowPixel(px: Int, py: Int, kind: Int): Int {
    val o = V3(0f, 1.1f, 4.2f); val d = V3((px - 50) / 50f * .62f, (40 - py) / 50f * .62f - .16f, -1f).normalized(); val c = V3(-.1f, .62f, 0f); val r = .6f; val light = V3(2.2f, 3.6f, 1.6f)
    val t = raySphere(o, d, c, r); if (t != null) { val p = o + d * t; return argb(gamma(shade((p - c).normalized(), (light - p).normalized(), -d, V3(.9f, .3f, .12f), .1f, .8f, .4f, 40f))) }
    if (d.y >= 0) return argb(V3(.12f, .17f, .24f)); val p = o + d * (-o.y / d.y); if (p.z < -7f) return argb(V3(.12f, .17f, .24f))
    val n = if (kind == 2) 64 else 1; var vis = 0
    for (i in 0 until n) { val q = if (kind == 2) light + V3(((i % 8) - 3.5f) * .24f, 0f, ((i / 8) - 3.5f) * .24f) else light; if (kind == 0 || raySphere(p, (q - p).normalized(), c, r) == null) vis++ }
    val l = max(0f, (light - p).normalized().y); return argb(gamma(V3(.35f, .42f, .48f) * (.12f + .7f * l * vis / n)))
}

private fun earth(u: Float, v: Float): V3 { // an invented planet: land and sea from sums of sine waves
    val a = u * 2 * PI.toFloat(); val b = v * PI.toFloat(); val h = sin(a * 2 + 1.3f * sin(b * 3)) + .7f * sin(a * 3 + b * 4 + 2) + .4f * sin(a * 7 - b * 5)
    return if (v < .08f || v > .93f) V3(.95f, .97f, 1f) else if (h > .35f) lerp(V3(.2f, .55f, .2f), V3(.75f, .62f, .35f), sat((h - .35f) * .8f)) else lerp(V3(.05f, .2f, .5f), V3(.1f, .4f, .7f), sat(h + 1f))
}

private fun LazyListScope.l7Textures() {
    section("Texture Mapping") {
        P("A brick wall with real geometry for every brick would need millions of triangles. **Texture mapping** puts an image onto a simple surface instead: two triangles and a photo of bricks. Edwin Catmull described it in 1974.")
        P("A **texture** is an image that shaders can read. One pixel of a texture is called **texel**.")
    }
    section("UV Coordinates") {
        P("How does the GPU know which part of the image belongs to which part of the object? Each vertex gets two additional numbers, the **UV coordinates**. They say where this vertex lies in the image: (0, 0) is one corner and (1, 1) the opposite one, independent of the size of the image.")
        val rot = floatState(20f)
        val map = remember { pixelImage(180, 90) { x, y -> argb(earth(x / 180f, y / 90f)) } }
        val globe = remember(rot.floatValue) { val l = V3(-.5f, .5f, .8f).normalized(); pixelImage(130, 130) { px, py -> val x = (px + .5f) / 65 - 1; val y = 1 - (py + .5f) / 65; val r2 = x * x + y * y
            if (r2 > 1) 0 else { val n = V3(x, y, sqrt(1 - r2)); val u = ((atan2(n.x, n.z) / (2 * PI.toFloat()) + rot.floatValue / 360) % 1f + 1f) % 1f; argb(shade(n, l, V3(0f, 0f, 1f), earth(u, .5f - asin(n.y) / PI.toFloat()), .15f, .9f, .15f, 30f)) } } }
        TryIt("turn the globe. The yellow lines show which part of the flat image is visible.")
        Figure("A flat map with u and v, and the same map on a sphere.", 158) {
            image(map, 14, 24, 150, 75, true); rect(14, 24, 150, 75, Pal.gray, 1f); image(globe, 180, 10, 130, 130, true)
            arrow(14, 108, 164, 108, Pal.red, 1.2f); text(89, 118, "u: 0 to 1", Pal.red, 10f); arrow(8, 24, 8, 99, Pal.green, 1.2f); text(20, 14, "v: 0 to 1, downward", Pal.green, 9f, At.Left)
            for (k in listOf(-.25f, .25f)) { val u = ((rot.floatValue / 360 + k) % 1f + 1f) % 1f; line(14 + u * 150, 24, 14 + u * 150, 99, Pal.yellow, 1.6f) }; text(89, 142, "each point of the sphere has its own (u, v)", Pal.gray, 9f)
        }
        LabeledSlider("Turn", rot, 0f..360f) { "%.0f°".format(it) }
        P("For complex objects, an artist cuts the surface open like a paper model and lays the parts flat. This is **UV unwrapping**. The cuts are called seams.")
        Figure("A cube and its unwrapped faces in the texture.", 142) {
            val col = listOf(Pal.blue, Pal.purple, Pal.green, Pal.orange, Pal.yellow, Pal.red); solid(cubeFaces(), View3(M4.perspective(rad(40f), 1f, .1f, 50f) * M4.lookAt(V3(2.8f, 2.4f, 4.6f), V3(0f, 0f, 0f)), 74f, 68f, 78f), { col[it] }); arrow(136, 70, 158, 70, Pal.white)
            val s = 32; for ((i, c, r) in listOf(Triple(0, 1, 1), Triple(2, 2, 1), Triple(1, 3, 1), Triple(3, 0, 1), Triple(4, 1, 0), Triple(5, 1, 2))) { rect(172 + c * s, 20 + r * s, s, s, col[i].copy(alpha = .7f)); rect(172 + c * s, 20 + r * s, s, s, Pal.white, 1f) }; rect(170, 10, 134, 120, Pal.gray, 1f, dashed = true)
        }
        P("Coordinates outside of 0 to 1 are allowed. The **address mode** of the sampler decides what happens: **wrap** repeats the image (one brick image for a long wall), **clamp** continues the edge color, **mirror** flips every second copy.")
        Code("texture.hlsl", """
            Texture2D    albedoMap : register(t0);
            SamplerState samp      : register(s0);     // filter and address mode

            float4 PSMain(float4 pos : SV_Position, float2 uv : TEXCOORD0) : SV_Target {
                return albedoMap.Sample(samp, uv * 4);  // repeat the image 4 x 4 times
            }
        """)
    }
}

private fun texel(x: Int, y: Int): V3 { val i = ((x % 8) + 8) % 8; val j = ((y % 8) + 8) % 8; return if (i == 0 || j == 0) V3(.9f, .85f, .7f) else if ((i + j) % 5 == 0) V3(.8f, .3f, .2f) else if (i < 4) V3(.2f, .45f, .7f) else V3(.25f, .6f, .45f) }
private fun bilinear(u: Float, v: Float): V3 { val x = floor(u - .5f); val y = floor(v - .5f); val fx = u - .5f - x; val fy = v - .5f - y; val i = x.toInt(); val j = y.toInt(); return lerp(lerp(texel(i, j), texel(i + 1, j), fx), lerp(texel(i, j + 1), texel(i + 1, j + 1), fx), fy) }

private fun LazyListScope.l7Filtering() {
    section("Texture Filtering") {
        P("Texels and pixels almost never match exactly. If the camera is close, one texel covers many pixels (**magnification**). If it is far away, one pixel covers many texels (**minification**). **Texture filtering** decides which color to use.")
        val im = remember { pixelImage(64, 64) { x, y -> argb(texel(x / 8, y / 8)) } to pixelImage(128, 128) { x, y -> argb(bilinear(x / 16f, y / 16f)) } }
        Figure("An 8 x 8 texture, enlarged. Left: nearest texel. Right: bilinear, a mixture of four texels.", 152) { image(im.first, 22, 8, 126, 126); image(im.second, 172, 8, 126, 126, true); text(85, 144, "nearest", Pal.white); text(235, 144, "bilinear", Pal.white) }
        P("**Nearest** is correct for pixel art. **Bilinear** filtering is the normal choice. It reads four texels and interpolates, and GPUs have special hardware for it, so it costs almost nothing.")
    }
    section("Mipmapping") {
        P("Minification is the more difficult case. If one pixel covers 100 texels and you read only one or four of them, the result is random. When the camera moves, distant surfaces flicker and show moiré patterns.")
        P("**Mipmaps** solve it with prepared images: the texture is stored several times, each copy half as wide and half as high as the one before. For a small object the GPU takes a small copy. Each texel of it is already the average of many original ones.")
        val mip = remember { val b = 64; (0..6).map { k -> val s = b shr k; val f = 1 shl k; pixelImage(s, s) { x, y -> var c = V3(0f, 0f, 0f); for (j in 0 until f) for (i in 0 until f) c += texel((x * f + i) / 2, (y * f + j) / 2); argb(c * (1f / (f * f))) } } }
        Figure("The levels of a mipmap chain. All smaller levels together need only one third more memory.", 122) { var x = 12f; mip.forEachIndexed { k, b -> val s = max(5f, 92f / (1 shl k)); image(b, x, 8, s, s); if (k < 4) text(x + s / 2, 16 + s, "${64 shr k}", Pal.gray, 9f); x += s + 10 } }
        val floor = remember { fun img(m: Boolean) = pixelImage(150, 84) { px, py ->
            val d = V3((px + .5f - 75) / 75f, -(py + .5f) / 84f * .9f - .012f, -1f); val t = 1f / -d.y; val u = d.x * t * 1.1f; val v = -t * 1.1f; val w = t / 75f * 1.1f; fun ck(a: Float, b: Float) = if ((floor(a) + floor(b)).toInt() and 1 == 0) 1f else 0f
            val g = if (!m) ck(u, v) else { val fw = max(w, w * t); lerp(ck(u, v), .5f, sat(fw * 1.3f - .12f)) }; argb(V3(.12f + .75f * g, .2f + .7f * g, .3f + .6f * g)) }
            img(false) to img(true) }
        Figure("A floor to the horizon. Left: one sample per pixel, noise in the distance. Right: averaged with the distance, as mipmaps do.", 108) { image(floor.first, 6, 6, 150, 84); image(floor.second, 164, 6, 150, 84); text(81, 99, "without mipmaps", Pal.red); text(239, 99, "with mipmaps", Pal.green) }
        Bullets("**Trilinear** filtering mixes two neighboring levels, so the change between them is invisible.", "**Anisotropic** filtering takes several samples along the direction in which a surface is stretched. Floors stay sharp in the distance. 16x is cheap on today's desktop GPUs.")
        History("Lance Williams described mipmaps in 1983. \"Mip\" comes from the Latin \"multum in parvo\", much in a small space.")
    }
}

/** Height field of round studs, used as a normal map. Returns the tangent-space normal. */
private fun studNormal(u: Float, v: Float, k: Float): V3 { val x = (u * 6).mod(1f) * 2 - 1; val y = (v * 6).mod(1f) * 2 - 1; val r = sqrt(x * x + y * y); if (r > .75f || r < 1e-3f) return V3(0f, 0f, 1f); val s = sin(r / .75f * PI.toFloat()) * 1.1f * k; return V3(x / r * s, -y / r * s, 1f).normalized() }

private fun LazyListScope.l7Normal() {
    section("Bump Mapping") {
        P("Bricks, skin and leather have small bumps. We recognize them by their light and dark sides, not by their shape. James Blinn used this in 1978: keep the surface flat, but **change the normal** before the light is calculated. A gray image stores the height, and the slope of this height changes the normal. This is **bump mapping**.")
        Figure("The geometry is flat. Only the normals pretend that there is a bump.", 116) {
            for (k in 0..1) { val x0 = 14f + k * 156; if (k == 0) curve(Pal.gray, 3f) { t -> x0 + t * 136 to 88 - 22 * sin(t * 2 * PI.toFloat()).coerceAtLeast(-1f) } else line(x0, 88, x0 + 136, 88, Pal.gray, 3f)
                for (i in 0..8) { val t = i / 8f; val s = -22 * 2 * PI.toFloat() * cos(t * 2 * PI.toFloat()) / 136; val n = sqrt(1 + s * s); val y = if (k == 0) 88 - 22 * sin(t * 2 * PI.toFloat()) else 88f; arrow(x0 + t * 136, y, x0 + t * 136 + s / n * 26, y - 26 / n, Pal.green, 1.4f) } }
            text(82, 10, "real geometry", Pal.white); text(238, 10, "flat surface, changed normals", Pal.white)
        }
    }
    section("Normal Mapping") {
        P("**Normal mapping** stores the finished normal in a texture. The three components x, y and z are saved as red, green and blue. A normal that points straight up, (0, 0, 1), becomes the color (128, 128, 255). So normal maps have their typical light blue color.")
        val pos = remember { mutableStateListOf(Offset(110f, 40f)) }; val on = intState(0); val k = floatState(1f)
        TryIt("drag the light over the surface and switch the normal map off.")
        Choice(on, "Normal map on", "Off")
        val nm = remember { pixelImage(90, 90) { x, y -> val n = studNormal(x / 90f, y / 90f, 1f); argb((n + V3(1f, 1f, 1f)) * .5f) } }
        val lit = remember(pos[0], on.intValue, k.floatValue) { val lp = V3((pos[0].x - 14) / 190, (pos[0].y - 6) / 190, .35f); pixelImage(150, 134) { x, y ->
            val u = x / 150f; val v = y / 150f; val n = if (on.intValue == 0) studNormal(u, v, k.floatValue) else V3(0f, 0f, 1f); val d = V3(lp.x - u, -(lp.y - v), lp.z); val at = 1f / (1 + 5 * (d dot d)); argb(shade(n, d.normalized(), V3(0f, 0f, 1f), V3(.62f, .42f, .25f), .1f, 1.5f * at, .7f * at, 30f)) } }
        DragFigure("Two triangles, lit for each pixel. Right: the normal map.", 184, pos, { i, o -> pos[i] = o }) { image(lit, 14, 6, 190, 170); image(nm, 216, 20, 94, 94); text(263, 126, "normal map", Pal.gray, 10f); circle(pos[0].x, pos[0].y, 13, Pal.yellow.copy(alpha = .25f)); circle(pos[0].x, pos[0].y, 5, Pal.yellow) }
        LabeledSlider("Strength", k, 0f..2f)
        P("The normals are stored relative to the surface, in **tangent space**, so that the same map can be used on a wall and on a floor. The shader needs two additional directions for this, the tangent and the bitangent, to turn the normal into world space.")
        Code("normalmap.hlsl", """
            Texture2D    normalMap : register(t1);
            SamplerState samp      : register(s0);

            float3 mappedNormal(float2 uv, float3 N, float3 T, float3 B) {
                float3 n = normalMap.Sample(samp, uv).xyz * 2 - 1;     // 0..1 to -1..1
                return normalize(n.x * T + n.y * B + n.z * N);         // to world space
            }
        """)
        Bullets("Strength: detail from a model with millions of triangles on a model with a few thousand. Artists \"bake\" it from the detailed version.", "Limit: the **outline** stays smooth and the bumps do not cover each other. At a very flat angle you see the trick.")
        P("When this is not enough, **parallax mapping** also shifts the texture coordinates, and **displacement mapping** really moves the vertices.")
    }
}

private fun LazyListScope.l7Materials() {
    section("Materials") {
        P("A **material** describes how a surface reacts to light. In an engine it consists of a shader, its parameters and its textures. The same mesh becomes rubber, plastic or metal only by changing the material.")
        val rough = floatState(.35f); val metal = floatState(0f); val hue = intState(0); val pos = remember { mutableStateListOf(Offset(70f, 40f)) }
        TryIt("drag the light and create your own material.")
        Choice(hue, "Red", "Gold", "Blue", "White")
        val base = listOf(V3(.8f, .12f, .1f), V3(1f, .72f, .3f), V3(.12f, .3f, .85f), V3(.85f, .85f, .85f))[hue.intValue]
        val img = remember(rough.floatValue, metal.floatValue, hue.intValue, pos[0]) { materialSphere(150, base, rough.floatValue, metal.floatValue, V3((pos[0].x - 160) / 60, (92 - pos[0].y) / 60, 1f)) }
        DragFigure("A sphere with a roughness and a metalness parameter, in a simple gray and blue environment.", 184, pos, { i, o -> pos[i] = o }) { image(img, 85, 17, 150, 150, true); circle(pos[0].x, pos[0].y, 13, Pal.yellow.copy(alpha = .25f)); circle(pos[0].x, pos[0].y, 6, Pal.yellow) }
        LabeledSlider("Roughness", rough, .08f..1f); LabeledSlider("Metalness", metal, 0f..1f)
        P("Typical textures of a modern material:")
        Table(listOf(1f, 2f), listOf("Map", "Meaning"), listOf("Albedo / base color", "The color without any light or shadow"), listOf("Normal", "Small bumps"), listOf("Roughness", "Mirror-like or matte"), listOf("Metalness", "Metal or not"), listOf("Ambient occlusion", "Darker in cracks and corners"), listOf("Emissive", "Parts that shine by themselves"))
        P("Metals have no diffuse color. Their color appears in the reflection: gold reflects yellowish. Plastic has a colored diffuse part and a white highlight. This simple rule is the main reason why materials look right. Lesson 10 explains the physically based models behind it.")
        History("Older games stored shine as \"specular\" and \"gloss\" maps and adjusted them by eye for each scene. A material that looked good at noon could look wrong at night. Physically based parameters solved this problem.")
    }
}

/** A small physically based sphere (GGX), also used by Lesson 10. */
internal fun materialSphere(size: Int, base: V3, rough: Float, metal: Float, light: V3): ImageBitmap {
    val l = light.normalized(); val v = V3(0f, 0f, 1f); val h = (l + v).normalized(); val f0 = lerp(V3(.04f, .04f, .04f), base, metal); val a2 = rough.pow(4)
    fun env(d: V3, r: Float): V3 { val t = sat(d.y / (.25f + r) * .5f + .5f); return lerp(V3(.09f, .08f, .07f), V3(.35f, .5f, .75f), t) }
    return pixelImage(size, size) { px, py ->
        val x = (px + .5f) / size * 2 - 1; val y = 1 - (py + .5f) / size * 2; val r2 = x * x + y * y
        if (r2 > 1) 0 else { val n = V3(x, y, sqrt(1 - r2)); val nl = max(0f, n dot l); val nv = max(.02f, n.z); val nh = max(0f, n dot h)
            val d = a2 / (PI.toFloat() * (nh * nh * (a2 - 1) + 1).pow(2)); val k = (rough + 1).pow(2) / 8; val g = nl / (nl * (1 - k) + k) * nv / (nv * (1 - k) + k)
            val f = f0 + (V3(1f, 1f, 1f) - f0) * (1 - max(0f, h dot v)).pow(5); val spec = f * (d * g / (4 * nl * nv + 1e-3f)); val fe = f0 + (V3(1f, 1f, 1f) - f0) * ((1 - nv).pow(5) * (1 - rough))
            val diff = base * ((1 - metal) / PI.toFloat()); val c = (diff + spec) * (nl * 2.6f) + env(reflect(-v, n), rough) * fe * .8f + base * env(n, 1f) * (.35f * (1 - metal))
            argb(gamma(V3(aces(c.x), aces(c.y), aces(c.z)))) }
    }
}
