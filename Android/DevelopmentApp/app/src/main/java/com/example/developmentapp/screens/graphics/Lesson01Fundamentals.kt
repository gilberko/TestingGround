package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import kotlin.math.abs

internal val lesson01 = Lesson(1, "Graphics Fundamentals", "Pixels, color, framebuffers, refresh rates and tearing", listOf(
    LessonTab("Pixels") { l1Pixels() },
    LessonTab("Color") { l1Color() },
    LessonTab("Raster and Vector") { l1Raster() },
    LessonTab("Framebuffer") { l1Framebuffer() },
    LessonTab("Refresh and Tearing") { l1Refresh() },
    LessonTab("Summary") { summary(
        "A **pixel** is one color sample in a grid. The screen makes its color from red, green and blue subpixels.",
        "**Resolution** is the number of pixels. Pixel density is how closely they are packed.",
        "RGB values are normally gamma-encoded (sRGB), not proportional to light. The **alpha** channel stores coverage or opacity and only matters when images are combined.",
        "**Raster** images store pixels. **Vector** images store shapes and are turned into pixels at the size you need.",
        "A **framebuffer** is an image in memory. To find a pixel: y * stride + x * bytes per pixel. The **stride** can be larger than the visible row.",
        "The display has a **refresh rate**, the application has a **frame rate**. When they are not coordinated, you see tearing or uneven motion.",
        "**Double buffering** hides unfinished drawing. Swapping during vertical blanking also removes tearing. A third buffer lets the renderer continue instead of waiting.") }
))

private val HEART = listOf(".rr..rr.", "rwrrrrrr", "rrrrrrrr", "rrrrrrrr", ".rrrrrr.", "..rrrr..", "...rr...", "........")
private val HEART_PAL = mapOf('r' to Color(0xFFE53935), 'w' to Color(0xFFFFCDD2))

private fun LazyListScope.l1Pixels() {
    section("What Is a Pixel?") {
        P("A digital image is a grid of color samples. Each sample is a **pixel** (picture element). It has a position, given by its column and row, and a color. It has no detail inside: if something is smaller than a pixel, the pixel can only store one color for it.")
        val heart = remember { spriteImage(HEART, HEART_PAL) }
        Figure("The same 8 x 8 image at a small size and magnified. On the right, some of the numbers that are stored.", 160) {
            image(heart, 14, 60, 24, 24); text(26, 100, "8 x 8 pixels", Pal.gray, 9f)
            line(40, 60, 70, 16, Pal.dim, 1f); line(40, 84, 70, 144, Pal.dim, 1f)
            image(heart, 70, 16, 128, 128); cells(70, 16, 16, 8, 8) { _, _ -> null }
            rect(86, 32, 16, 16, Pal.yellow, 1.5f)
            arrow(102, 40, 212, 40, Pal.yellow, 1.2f)
            text(216, 40, "column 1, row 1", Pal.yellow, 9f, At.Left)
            text(216, 70, "R 255\nG 205\nB 210", Pal.white, 9f, At.Left, mono = true)
            text(216, 116, "The file does not\nknow that this is\na heart. It only\nhas 64 colors.", Pal.gray, 9f, At.Left)
        }
        P("Everything in this course ends here. A 3D world, a font or a video becomes a grid of pixels before you can see it. Graphics programming is about deciding the color of each pixel, quickly.")
    }
    section("Subpixels") {
        P("A screen cannot produce every color directly. Each pixel of the screen contains small light sources, called **subpixels**: usually one red, one green and one blue. They are too small to see separately, so the eye adds their light together.")
        Figure("White, yellow and dark blue on an LCD with RGB stripes. The screen only changes the brightness of the three stripes.", 118) {
            val names = listOf("white", "yellow", "dark blue"); val v = listOf(V3(1f, 1f, 1f), V3(1f, .85f, .1f), V3(.05f, .1f, .5f))
            for (i in 0..2) {
                val x = 22 + i * 100
                rect(x, 14, 72, 72, Color.Black); rect(x, 14, 72, 72, Pal.gray, 1f)
                val c = v[i]
                listOf(Color(c.x, 0f, 0f), Color(0f, c.y, 0f), Color(0f, 0f, c.z)).forEachIndexed { k, col -> rect(x + 4 + k * 22, 18, 19, 64, col, r = 3f) }
                rect(x + 4, 98, 10, 10, Color(c.x, c.y, c.z)); text(x + 20, 103, names[i], Pal.white, 10f, At.Left)
            }
        }
        P("The layout differs. Many LCD monitors use RGB stripes. Many OLED phones use layouts with more green subpixels than red or blue ones, because the eye sees detail best in green light.")
        Practice("Windows ClearType uses the subpixels as extra horizontal detail for text: it can light only the right third of a pixel. It looks sharper on a striped LCD, but causes colored edges if the software assumes the wrong layout. This is also why enlarged screenshots of text often show red and blue edges.")
    }
    section("Screen Resolution") {
        P("**Resolution** is the number of pixels, as width x height. It says nothing about physical size. **Pixel density**, in pixels per inch (PPI), connects the two: 1920 x 1080 is sharp on a phone and coarse on a television seen from close by.")
        Figure("Common resolutions drawn to the same scale. 4K has four times as many pixels as Full HD.", 170) {
            val k = 0.074f
            listOf(Triple(3840, 2160, "4K UHD 3840 x 2160 = 8.3 million") to Pal.purple, Triple(2560, 1440, "QHD 2560 x 1440 = 3.7 million") to Pal.blue,
                Triple(1920, 1080, "Full HD 1920 x 1080 = 2.1 million") to Pal.green, Triple(640, 480, "VGA") to Pal.orange).forEach { (r, c) ->
                rect(18, 5, r.first * k, r.second * k, c.copy(alpha = .13f)); rect(18, 5, r.first * k, r.second * k, c, 1.2f)
                text(18 + r.first * k - 4, 5 + r.second * k - 8, r.third, c, if (r.first == 640) 8f else 9f, At.Right)
            }
        }
        P("The cost grows with the area. At 60 frames per second a 4K screen needs about 500 million final pixel colors each second, and most scenes calculate many pixels more than once. This number is the main reason why graphics hardware exists.")
        Practice("On displays with high density, operating systems separate logical units from physical pixels: dp on Android, DIPs on Windows, points on Apple systems. Layout uses logical units. Buffers must be created in physical pixels, or the system stretches the result and it looks blurry.")
    }
}

private fun LazyListScope.l1Color() {
    section("RGB: Mixing Light") {
        P("The eye has three types of cone cells, which respond to different parts of the spectrum. So three well-chosen lights are enough to imitate most colors. **RGB** stores how much red, green and blue light to add. Zero of all three is black, the maximum of all three is white.")
        Figure("Additive mixing: red + green = yellow, green + blue = cyan, red + blue = magenta, all three = white.", 150) {
            val img = pixelImage(150, 140) { x, y ->
                fun inC(cx: Int, cy: Int) = if ((x - cx) * (x - cx) + (y - cy) * (y - cy) < 42 * 42) 1f else 0f
                val c = V3(inC(75, 46), inC(50, 92), inC(100, 92)); if (c == V3(0f, 0f, 0f)) 0 else argb(c)
            }
            image(img, 10, 4, 150, 140, smooth = true)
            text(180, 30, "(255, 0, 0)  red", Pal.red, 10f, At.Left, mono = true); text(180, 50, "(255, 255, 0)  yellow", Pal.yellow, 10f, At.Left, mono = true)
            text(180, 70, "(0, 255, 255)  cyan", Pal.cyan, 10f, At.Left, mono = true); text(180, 90, "(255, 255, 255)", Pal.white, 10f, At.Left, mono = true)
            text(180, 110, "(128, 128, 128)", Pal.gray, 10f, At.Left, mono = true)
        }
        P("Paint works the other way: it removes light, so mixing gets darker. Printers use CMYK for this reason. RGB is not the only way to describe color on a computer either. HSV separates the hue from brightness, which is useful in color pickers. Video uses a brightness channel plus two color channels, because the eye accepts less detail in color.")
    }
    section("Color Depth") {
        P("**Color depth** is the number of bits per pixel. With 8 bits per channel, each channel has 256 levels, and there are 256 x 256 x 256 = 16.7 million colors. With too few levels, a smooth gradient breaks into visible steps. This is **banding**.")
        Figure("The same gradient with fewer bits per channel. The last row uses 2 bits and dithering: noise hides the steps.", 128) {
            listOf(8, 4, 3, 2).forEachIndexed { i, bits ->
                val n = (1 shl bits) - 1
                image(pixelImage(256, 1) { x, _ -> val q = kotlin.math.round(x / 255f * n) / n; argb(V3(q * .3f, q * .75f, q)) }, 60, 8 + i * 23, 250, 19)
                text(54, 18 + i * 23, "$bits bits", Pal.white, 9f, At.Right)
            }
            image(pixelImage(250, 19) { x, y -> val q = kotlin.math.floor(x / 249f * 3 + hash(x, y)).coerceAtMost(3f) / 3; argb(V3(q * .3f, q * .75f, q)) }, 60, 100, 250, 19)
            text(54, 110, "2, dithered", Pal.white, 9f, At.Right)
        }
        Table(listOf(1.1f, 1.2f, 2f),
            listOf("Depth", "Colors", "Used for"),
            listOf("1 bit", "2", "Early monochrome screens, masks"),
            listOf("8, indexed", "256 from a palette", "VGA games, GIF"),
            listOf("16 (5-6-5)", "65,536", "1990s PCs, small embedded screens"),
            listOf("24 / 32", "16.7 million", "The normal format; 32 adds alpha or padding"),
            listOf("30 (10 each)", "1.07 billion", "HDR displays"),
            listOf("64 (16 float)", "A wide range", "Rendering before the final image"))
        Practice("The stored numbers are not proportional to light. The **sRGB** standard uses more of the 256 codes for dark tones, where the eye is more sensitive. A stored value of 128 emits only about 22% of the light of 255. Lighting and blending are only correct in linear values, so renderers decode sRGB, calculate, and encode again. Forgetting this is one of the most common graphics bugs.")
    }
    section("Alpha and Transparency") {
        P("**RGBA** adds a fourth channel, **alpha**: 0 means fully transparent and the maximum means opaque. A screen cannot emit a transparent color, so alpha is an instruction for combining two images:")
        Code("The \"over\" operation, for each channel", "result = src * alpha + dst * (1 - alpha);")
        val r = floatState(230f); val g = floatState(80f); val b = floatState(40f); val a = floatState(0.6f)
        TryIt("change the color, then lower alpha to see the checkerboard through it.")
        Figure("The color over a checkerboard, which is the usual way to show transparency.", 96) {
            cells(10, 8, 10, 16, 8, null) { c, q -> if ((c + q) % 2 == 0) Color(0xFFBDBDBD) else Color(0xFF757575) }
            val col = Color(r.floatValue / 255, g.floatValue / 255, b.floatValue / 255, a.floatValue)
            rect(30, 18, 120, 60, col, r = 6f)
            text(184, 24, "R ${r.floatValue.toInt()}", Pal.red, 11f, At.Left, mono = true); text(184, 42, "G ${g.floatValue.toInt()}", Pal.green, 11f, At.Left, mono = true)
            text(184, 60, "B ${b.floatValue.toInt()}", Pal.blue, 11f, At.Left, mono = true)
            text(184, 78, "#%02X%02X%02X".format(r.floatValue.toInt(), g.floatValue.toInt(), b.floatValue.toInt()), Pal.white, 11f, At.Left, mono = true)
        }
        LabeledSlider("Red", r, 0f..255f) { "%.0f".format(it) }
        LabeledSlider("Green", g, 0f..255f) { "%.0f".format(it) }
        LabeledSlider("Blue", b, 0f..255f) { "%.0f".format(it) }
        LabeledSlider("Alpha", a, 0f..1f)
        P("Many systems store **premultiplied alpha**: the RGB values are already multiplied by alpha. Then blending is src + dst * (1 - alpha), and scaling an image does not create dark or bright edges. If images get a dark outline, one side of your program probably expects premultiplied colors and the other does not.")
    }
}

private fun LazyListScope.l1Raster() {
    section("Two Ways to Describe a Picture") {
        P("A **raster** image, or **bitmap**, stores the color of every pixel. A **vector** image stores a list of shapes: \"a circle with this center, this radius and this fill\". It has no fixed resolution. A program turns it into pixels for the size that is needed. That step is **rasterization**, and Lesson 2 shows how it works.")
        val small = remember { pixelImage(16, 16) { x, y -> badge((x + .5f) / 16, (y + .5f) / 16) } }
        val large = remember { pixelImage(260, 260) { x, y -> badge((x + .5f) / 260, (y + .5f) / 260) } }
        Figure("A 16 x 16 image, enlarged (left), and the same shapes calculated again at the larger size (right).", 166) {
            image(small, 20, 8, 130, 130); image(large, 170, 8, 130, 130, smooth = true)
            text(85, 152, "raster: larger pixels", Pal.orange); text(235, 152, "vector: sharp at any size", Pal.green)
        }
        Table(listOf(1f, 1.5f, 1.5f),
            listOf("", "Raster", "Vector"),
            listOf("Stores", "Pixels", "Shapes and instructions"),
            listOf("Size", "Grows with the resolution", "Grows with the complexity"),
            listOf("Scaling", "Blurry or blocky", "Always sharp"),
            listOf("Display cost", "A memory copy", "Must be rasterized first"),
            listOf("Good for", "Photos, painted art, screenshots", "Logos, icons, fonts, maps, charts"))
        History("Some early displays were true vector devices. In the arcade game Asteroids (1979) there are no pixels: the electron beam draws the lines directly on the screen. Raster displays replaced them, because filled areas and photographs need a grid, and memory became cheap enough to store one.")
    }
    section("Bitmaps and Image Formats") {
        P("Uncompressed, a 4000 x 3000 photo needs 36 MB at 3 bytes per pixel. File formats differ in how they make this smaller. **Lossless** compression restores every bit. **Lossy** compression removes detail that people hardly notice.")
        Table(listOf(0.9f, 1.4f, 1.9f),
            listOf("Format", "Compression", "Typical use"),
            listOf("BMP", "Normally none", "Simple Windows files, easy to write by hand"),
            listOf("PNG", "Lossless, with alpha", "Screenshots, user interfaces, sprites"),
            listOf("JPEG", "Lossy, no alpha", "Photos; shows artifacts around text"),
            listOf("GIF", "Lossless, 256 colors", "Simple animations"),
            listOf("WebP, AVIF", "Both kinds, with alpha", "Web images"),
            listOf("SVG", "Vector (XML text)", "Icons and diagrams"),
            listOf("DDS, KTX2", "Containers for GPU formats", "Game textures"))
        Practice("The file format matters only on disk. To draw a PNG, the program first decodes it to a raw pixel array. A 200 KB file can become 48 MB in memory. GPU formats such as BC7 and ASTC are different: they stay compressed in video memory, and the GPU decodes small blocks while it reads the texture.")
    }
}

private fun badge(u: Float, v: Float): Int {
    val x = u * 2 - 1; val y = v * 2 - 1; val r = x * x + y * y
    return when {
        r > .92f -> 0
        r > .66f -> 0xFF00C853.toInt()
        abs(x) < .16f && y > -.52f && y < .52f -> 0xFFFFFFFF.toInt()
        y > .3f && y < .52f && abs(x) < .34f -> 0xFFFFFFFF.toInt()
        x < 0 && x > -.34f && y < -.16f && abs(y + x * .9f + .52f) < .13f -> 0xFFFFFFFF.toInt()
        else -> 0xFF0D47A1.toInt()
    }
}

private fun LazyListScope.l1Framebuffer() {
    section("The Framebuffer") {
        P("A **framebuffer** is the block of memory that holds the image to be displayed. Display hardware, the **display controller**, reads it again and again, row by row, and sends the colors to the monitor. To change the screen, you change the memory.")
        Figure("Memory is one-dimensional. The rows of the image are stored one after the other.", 172) {
            val cols = listOf(Pal.red, Pal.green, Pal.blue)
            text(64, 12, "what you see", Pal.gray); cells(24, 22, 20, 4, 3) { c, r -> cols[r].copy(alpha = .35f + c * .2f) }
            for (r in 0..2) text(14, 32 + r * 20, "y$r", Pal.gray, 9f)
            text(212, 40, "address = base\n+ y * stride\n+ x * bytesPerPixel", Pal.white, 11f, mono = true)
            for (r in 0..2) arrow(44 + r * 6, 84, 52 + r * 88, 112, cols[r], 1.2f)
            for (r in 0..2) for (c in 0..4) {
                val x = 14 + r * 97 + c * 19
                if (c < 4) { rect(x, 116, 19, 20, cols[r].copy(alpha = .35f + c * .2f)); rect(x, 116, 19, 20, Pal.dim, .6f) }
                else { rect(x, 116, 19, 20, Pal.dim); text(x + 9.5f, 126, "pad", Pal.gray, 8f) }
            }
            line(14, 144, 14, 150, Pal.yellow); line(111, 144, 111, 150, Pal.yellow); arrow(16, 147, 109, 147, Pal.yellow, 1f)
            text(62, 160, "stride (pitch)", Pal.yellow, 10f)
            text(224, 160, "pad = unused bytes at the end of a row", Pal.gray, 9f)
        }
        P("**Stride**, also called **pitch**, is the distance in bytes from the start of one row to the start of the next. It is often larger than width x bytes per pixel, because hardware wants each row to start at an aligned address, for example a multiple of 256 bytes. **Never calculate the stride yourself. Use the value the API gives you.** If you use the wrong one, the image looks slanted, because every row starts a little too early.")
        Figure("The same buffer read with the correct stride (left) and with a stride that is one pixel too small (right).", 118) {
            fun pic(x: Int, y: Int): Int = if (x >= 30) 0xFF202020.toInt() else if ((x - 15) * (x - 15) + (y - 13) * (y - 13) < 90) 0xFFFFD54A.toInt() else if (x in 13..16 || y in 12..14) 0xFF4FA8FF.toInt() else 0xFF16324A.toInt()
            image(pixelImage(30, 26) { x, y -> pic(x, y) }, 26, 8, 105, 91)
            image(pixelImage(30, 26) { x, y -> val i = y * 31 + x; pic(i % 32, i / 32) }, 186, 8, 105, 91)
            text(78, 108, "correct stride", Pal.green); text(238, 108, "wrong stride", Pal.red)
        }
        P("Some buffers are stored bottom row first. Windows bitmaps are, unless their height is negative. So an upside-down image is also a layout problem, not a drawing problem.")
    }
    section("Pixel Formats") {
        P("The **pixel format** says how the bits of a pixel are divided. The same four bytes mean different colors in different formats, so both sides must agree.")
        Figure("Three common formats. If you read BGRA as RGBA, red and blue are exchanged.", 124) {
            fun bar(y: Int, name: String, parts: List<Triple<String, Int, Color>>, total: Int) {
                text(8, y + 11, name, Pal.white, 9f, At.Left); var x = 104f
                parts.forEach { (l, bits, c) -> val w = bits * 6.4f * 32 / total * total / 32; rect(x, y, w, 22, c.copy(alpha = .4f)); rect(x, y, w, 22, c, 1f); text(x + w / 2, y + 11, "$l $bits", Pal.white, 9f); x += w }
            }
            bar(10, "R8G8B8A8", listOf(Triple("R", 8, Pal.red), Triple("G", 8, Pal.green), Triple("B", 8, Pal.blue), Triple("A", 8, Pal.gray)), 32)
            bar(42, "B8G8R8A8", listOf(Triple("B", 8, Pal.blue), Triple("G", 8, Pal.green), Triple("R", 8, Pal.red), Triple("A", 8, Pal.gray)), 32)
            bar(74, "B5G6R5", listOf(Triple("B", 5, Pal.blue), Triple("G", 6, Pal.green), Triple("R", 5, Pal.red)), 32)
            text(104, 110, "lowest address / lowest bits first", Pal.gray, 9f, At.Left)
        }
        P("Formats also differ in the number type: UNORM means an integer that represents 0.0 to 1.0, FLOAT stores values above 1.0 for bright light, and SRGB tells the GPU to convert to linear when reading.")
    }
    section("An Image in C++") {
        P("An image is only an array with a width, a height and a stride. This program draws a gradient and a red square and writes a file that many image viewers can open.")
        Code("image.cpp", """
            #include <cstdint>
            #include <cstdio>
            #include <vector>

            struct Image {
                int width, height;
                int stride;                  // in pixels here, not in bytes
                std::vector<uint32_t> data;  // 0xAARRGGBB

                Image(int w, int h)
                    : width(w), height(h), stride((w + 15) & ~15),  // align the rows
                      data(size_t(stride) * h) {}

                void set(int x, int y, uint32_t color) {
                    if (x < 0 || y < 0 || x >= width || y >= height) return;
                    data[size_t(y) * stride + x] = color;
                }
                uint32_t get(int x, int y) const {
                    return data[size_t(y) * stride + x];
                }
            };

            uint32_t rgb(int r, int g, int b) {
                return 0xFF000000u | (r << 16) | (g << 8) | b;
            }

            int main() {
                Image img(200, 100);
                for (int y = 0; y < img.height; ++y)
                    for (int x = 0; x < img.width; ++x)
                        img.set(x, y, rgb(x * 255 / 199, y * 255 / 99, 128));

                for (int y = 30; y < 70; ++y)
                    for (int x = 80; x < 120; ++x)
                        img.set(x, y, rgb(255, 0, 0));

                FILE* f = fopen("out.ppm", "wb");  // PPM: header + raw RGB
                if (!f) return 1;
                fprintf(f, "P6\n%d %d\n255\n", img.width, img.height);
                for (int y = 0; y < img.height; ++y)
                    for (int x = 0; x < img.width; ++x) {
                        uint32_t c = img.get(x, y);
                        uint8_t px[3] = { uint8_t(c >> 16), uint8_t(c >> 8), uint8_t(c) };
                        fwrite(px, 1, 3, f);
                    }
                fclose(f);
            }
        """)
        Practice("The loops go over y first and x inside. This follows the order in memory, so the CPU cache works well. With the loops exchanged, the same work on a large image can be several times slower.")
    }
}

private fun LazyListScope.l1Refresh() {
    section("Refresh Rate and Frame Rate") {
        P("The **refresh rate** is how often the display shows an image, in hertz: 60, 120, 144 or more times per second. It belongs to the display. The **frame rate** (FPS) is how often the application finishes a new image. It belongs to the program and changes with the work in the scene.")
        P("At 60 Hz there are 16.7 ms for each frame, at 144 Hz only 6.9 ms. When a frame misses its time, the display shows the old one again and the motion is uneven, even if the average FPS looks good. So developers measure the time per frame, not only the average.")
        Figure("The third frame takes too long. Refresh 4 has nothing new to show, so frame 2 stays on the screen twice as long.", 126) {
            for (i in 0..5) { val x = 40 + i * 46; line(x, 10, x, 108, Pal.dim, 1f, true); text(x + 23, 116, "refresh ${i + 1}", Pal.gray, 8f) }
            text(4, 34, "render", Pal.white, 9f, At.Left); text(4, 82, "screen", Pal.white, 9f, At.Left)
            listOf(Triple(40, 30, 1), Triple(86, 36, 2), Triple(132, 64, 3), Triple(224, 32, 4)).forEach { (x, w, n) -> box(x + 1, 22, w, 24, "$n", if (n == 3) Pal.red else Pal.green) }
            listOf("0", "1", "2", "2", "3", "4").forEachIndexed { i, n -> box(41 + i * 46, 70, 44, 24, n, if (i == 3) Pal.red else Pal.blue) }
        }
    }
    section("Screen Tearing") {
        P("The display controller reads the framebuffer from top to bottom, which takes most of the refresh time. If the image changes in the middle of this, the upper part of the screen shows the old frame and the lower part shows the new one. This is **tearing**. It is most visible when the camera moves sideways, because vertical edges break.")
        Figure("A column that moves to the right. The buffer changed when the scan had reached the middle of the screen.", 128) {
            fun scr(x: Int, a: Int, b: Int, t: String, c: Color) {
                rect(x, 10, 84, 96, Color(0xFF16324A)); rect(x + a, 10, 18, 52, Pal.yellow); rect(x + b, 62, 18, 44, Pal.yellow); rect(x, 10, 84, 96, Pal.gray, 1f); text(x + 42, 117, t, c)
            }
            scr(14, 16, 16, "frame 1", Pal.white); scr(118, 46, 46, "frame 2", Pal.white); scr(222, 16, 46, "torn", Pal.red)
            line(216, 62, 312, 62, Pal.red, 1f, true)
        }
    }
    section("Double Buffering") {
        P("If a program draws directly into the visible buffer, you also see unfinished images: the background, then the objects one after another. This is flicker. With **double buffering** there are two buffers. The **front buffer** is displayed. The program draws into the **back buffer**. When the frame is complete, they change roles.")
        Figure("Double buffering. Only finished images become visible.", 122) {
            box(12, 16, 84, 34, "renderer", Pal.orange); box(130, 10, 80, 44, "back buffer\nframe 8", Pal.green); box(130, 70, 80, 44, "front buffer\nframe 7", Pal.blue)
            box(240, 75, 68, 34, "display", Pal.purple)
            arrow(97, 33, 128, 33, Pal.orange); arrow(211, 92, 238, 92, Pal.blue); arrow(160, 55, 160, 69, Pal.yellow); arrow(180, 69, 180, 55, Pal.yellow)
            text(216, 62, "swap when the\nframe is finished", Pal.yellow, 9f, At.Left)
        }
        P("The swap can be a copy, or an exchange of two addresses, a **page flip**. Double buffering alone stops flicker, but not tearing: the swap can still happen in the middle of a scan. **VSync** makes the swap wait for the vertical blanking interval, the short time between two scans.")
    }
    section("Triple Buffering") {
        P("With VSync and two buffers, a renderer that finishes early has nowhere to draw. The front buffer is on the screen and the back buffer waits for the swap. A renderer that is slightly too slow for 60 Hz can even fall to 30 FPS. A third buffer gives it a place to continue.")
        Figure("Each frame takes a little longer than one refresh. With two buffers the renderer waits. With three it always works.", 150) {
            for (i in 0..5) line(44 + i * 52, 6, 44 + i * 52, 140, Pal.dim, 1f, true)
            text(4, 24, "double", Pal.white, 9f, At.Left); text(4, 62, "screen", Pal.white, 9f, At.Left)
            for (i in 0..1) { box(44 + i * 104, 14, 62, 20, "frame ${i + 1}", Pal.green, 9f); box(106 + i * 104, 14, 42, 20, "wait", Pal.red, 9f, dashed = true) }
            listOf("0", "0", "1", "1", "2").forEachIndexed { i, n -> box(45 + i * 52, 52, 50, 20, n, Pal.blue, 9f) }
            text(4, 98, "triple", Pal.white, 9f, At.Left); text(4, 128, "screen", Pal.white, 9f, At.Left)
            for (i in 0..3) box(44 + i * 62, 88, 62, 20, "frame ${i + 1}", Pal.green, 9f)
            listOf("0", "0", "1", "2", "3").forEachIndexed { i, n -> box(45 + i * 52, 118, 50, 20, n, Pal.blue, 9f) }
        }
        P("The price is memory and sometimes delay. If finished frames wait in a queue, each one is older when you see it. That adds **latency** between a mouse movement and its result. If the newest frame replaces the waiting one, the delay stays small, and some frames are never shown.")
        Practice("**Variable refresh rate** displays (G-Sync, FreeSync, Adaptive-Sync) reverse the relation: the display waits for the frame. Within the supported range this avoids both tearing and repeated frames.")
        History("Early home computers often had no memory for a second buffer. The Atari 2600 (1977) had no framebuffer at all: its program set the graphics registers again for each scanline while the beam moved across the television.")
    }
}
