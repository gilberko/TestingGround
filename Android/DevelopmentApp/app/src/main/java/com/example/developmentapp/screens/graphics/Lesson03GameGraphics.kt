package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sin

internal val lesson03 = Lesson(3, "2D Game Graphics", "Sprites, tiles, scrolling, parallax and palettes", listOf(
    LessonTab("Sprites") { l3Sprites() },
    LessonTab("Tiles") { l3Tiles() },
    LessonTab("Scrolling") { l3Scrolling() },
    LessonTab("Cameras") { l3Cameras() },
    LessonTab("Parallax") { l3Parallax() },
    LessonTab("Palettes") { l3Palettes() },
    LessonTab("Blanking") { l3Blanking() },
    LessonTab("Compositing") { l3Compositing() },
    LessonTab("Summary") { summary(
        "A **sprite** is a small image that moves independently of the background. A **sprite sheet** stores many of them in one image; animation selects a different part of it over time.",
        "A **tile map** builds a large world from few small images. It saves memory because the map stores only tile numbers.",
        "A **camera** is a position in the world. Screen position = world position - camera position.",
        "Side-scrolling was hard because early CPUs could not move a complete screen of pixels in one frame. **Hardware scrolling** changes only the start position from which the video chip reads.",
        "**Parallax**: distant layers move more slowly, which creates the impression of depth.",
        "**Dirty rectangles** redraw only what changed. **Palettes** store color numbers, so one change can recolor many pixels.",
        "The **blanking intervals** were the only safe time to change video memory. Changing registers between scanlines made split screens and extra effects possible.",
        "**Compositing** combines all layers in a fixed order. Modern GPUs draw each sprite as two textured triangles.") }
))

// Our own small pixel art: a robot with a two-step walk, a coin and tiles
private val ROBOT_A = listOf("...aaaaaa...", "..abbbbbba..", "..abwbbwba..", "..abbbbbba..", "...aaaaaa...", ".ccccccccc..", "ac.cccccc.ca", "a..cccccc..a", "...cccccc...", "...dd..dd...", "..dd....dd..", ".ddd....ddd.")
private val ROBOT_B = listOf("...aaaaaa...", "..abbbbbba..", "..abwbbwba..", "..abbbbbba..", "...aaaaaa...", "..cccccccc..", "..ccccccccc.", "..accccccca.", "...cccccc...", "...dddddd...", "....dddd....", "....ddddd...")
private val ROBOT_PAL = mapOf('a' to Color(0xFF90A4AE), 'b' to Color(0xFF263238), 'w' to Color(0xFF4DE1E1), 'c' to Color(0xFFFF7043), 'd' to Color(0xFF546E7A))
private val COIN = listOf("..yyyy..", ".yoooyy.", "yoyyyyoy", "yoyyyyoy", "yoyyyyoy", "yoyyyyoy", ".yyoooy.", "..yyyy..")
private val COIN_PAL = mapOf('y' to Color(0xFFFFD54A), 'o' to Color(0xFFFF9800))

/** Tile numbers: 0 sky, 1 grass, 2 earth, 3 brick, 4 coin box. */
private fun tileColor(t: Int, x: Int, y: Int): Int = when (t) {
    1 -> if (y < 2 || (y == 2 && x % 3 == 0)) 0xFF43A047.toInt() else if ((x * 5 + y * 3) % 11 == 0) 0xFF6D4C41.toInt() else 0xFF8D6E63.toInt()
    2 -> if ((x * 5 + y * 3) % 11 == 0) 0xFF6D4C41.toInt() else 0xFF8D6E63.toInt()
    3 -> if (y % 4 == 3 || (x + (y / 4) * 4) % 8 == 7) 0xFF5D4037.toInt() else 0xFFBF5B3F.toInt()
    4 -> if (x == 0 || y == 0 || x == 7 || y == 7) 0xFF8D6E00.toInt() else if (x in 3..4 && y in 2..5) 0xFFFFFFFF.toInt() else 0xFFFFB300.toInt()
    else -> 0
}
private fun tileImage(t: Int) = pixelImage(8, 8) { x, y -> tileColor(t, x, y) }
private const val WORLD_W = 60
private const val WORLD_H = 9
private val WORLD = Array(WORLD_H) { y -> IntArray(WORLD_W) { x ->
    val ground = if (x in 21..23 || x in 44..45) 99 else if (x in 30..36) 6 else 7
    when { y == ground -> 1; y > ground && ground != 99 -> 2
        y == 4 && x in listOf(9, 11, 12, 26, 27, 50, 51, 52) -> 3
        y == 4 && x in listOf(10, 28) -> 4
        x == 40 && y in 5..6 || x == 55 && y in 4..6 -> 3
        else -> 0 }
} }
private fun worldImage() = pixelImage(WORLD_W * 8, WORLD_H * 8) { x, y -> tileColor(WORLD[y / 8][x / 8], x % 8, y % 8) }

private fun LazyListScope.l3Sprites() {
    section("What Is a Sprite?") {
        P("A **sprite** is a small image that is drawn on top of a background and can move independently of it: a character, an enemy, a bullet. It has transparent areas, so it does not look like a rectangle.")
        P("This separation is the central idea of 2D games. The background stays the same from frame to frame. Only the few moving objects change.")
        val robot = remember { spriteImage(ROBOT_A, ROBOT_PAL) }
        Figure("Left: the sprite, with checkerboard for transparent pixels. Middle: drawn without transparency. Right: with transparency.", 128) {
            cells(10, 8, 6, 14, 16, null) { c, r -> if ((c + r) % 2 == 0) Color(0xFF5A5A5A) else Color(0xFF444444) }
            image(robot, 16, 20, 72, 72); text(52, 114, "sprite", Pal.gray)
            for (x in listOf(116, 220)) { gradient(x, 8, 88, 96, Color(0xFF64B5F6), Color(0xFFBBDEFB)); rect(x, 80, 88, 24, Color(0xFF43A047)) }
            rect(124, 20, 72, 72, Color.Black); image(robot, 124, 20, 72, 72); image(robot, 228, 20, 72, 72)
            text(160, 114, "opaque copy", Pal.red); text(264, 114, "transparent copy", Pal.green)
        }
        Code("sprite.cpp", """
            const uint32_t KEY = 0x00000000;                 // a fully transparent pixel

            void drawSprite(Canvas& c, const uint32_t* img, int imgStride,
                            int w, int h, int dstX, int dstY) {
                for (int y = 0; y < h; ++y)
                    for (int x = 0; x < w; ++x) {
                        uint32_t p = img[y * imgStride + x];
                        if (p != KEY) c.set(dstX + x, dstY + y, p);
                    }
            }
        """)
        P("This method, one special value that means \"do not draw\", is called **color key**. Images with an alpha channel allow soft edges, but need blending.")
    }
    section("Sprite Sheets and Animation") {
        P("A walking character needs several images. A **sprite sheet** (or texture atlas) puts them into one large image. The game remembers a rectangle for each frame and changes it every few milliseconds.")
        val a = remember { spriteImage(ROBOT_A, ROBOT_PAL) }; val b = remember { spriteImage(ROBOT_B, ROBOT_PAL) }
        var playing by remember { mutableStateOf(false) }; var time by remember { mutableFloatStateOf(0f) }
        val fps = floatState(4f)
        FrameLoop(playing) { time += it * fps.floatValue }
        val f = (time.toInt()) % 4
        Figure("A sheet with 4 frames of 12 x 12 pixels, and the frame that is shown now.", 104) {
            for (i in 0..3) { image(if (i % 2 == 0) a else b, 12 + i * 52, 14, 48, 48); rect(10 + i * 52, 12, 52, 52, if (i == f) Pal.yellow else Pal.dim, if (i == f) 2f else .8f); text(36 + i * 52, 74, "x = ${i * 12}", Pal.gray, 9f) }
            text(110, 92, "source x = ${f * 12},   each frame ${(1000 / fps.floatValue).roundToInt()} ms", Pal.white, 10f)
            gradient(232, 12, 78, 80, Color(0xFF64B5F6), Color(0xFFBBDEFB)); image(if (f % 2 == 0) a else b, 241, 26, 60, 60)
        }
        LabeledSlider("Frames / s", fps, 1f..12f) { "%.0f".format(it) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { DemoButton(if (playing) "Pause" else "Play", playing) { playing = !playing }; DemoButton("Next frame") { time = (floor(time) + 1f) } }
        Gap()
        P("The time for the animation must come from a clock and not from the number of rendered frames. Otherwise the character walks twice as fast on a 120 Hz display.")
        Practice("On a GPU, a sheet has a second advantage. Changing the texture between draw calls costs time. If all sprites are in one texture, hundreds of them can be drawn with a single call.")
    }
    section("Hardware Sprites") {
        P("The CPUs of the 1980s were too slow to copy many sprites in every frame, and also to restore the background behind them. So video chips learned to do it. The game writes only position, image number and colors into a small table. While the chip sends each line to the television, it looks up which sprites touch this line and inserts their pixels. The sprite is never written into the background.")
        Table(listOf(1.3f, 1f, 1.2f), listOf("Console", "Sprites", "Per scanline"), listOf("NES", "64", "8"), listOf("Mega Drive, 320 wide", "80", "20"))
        History("The limit per line had visible effects. When more than 8 sprites were in one row, the NES did not draw the rest. Many games changed the order of the table in every frame, so that a different sprite was missing each time. That is the famous **flicker** of NES games.")
    }
}

private fun LazyListScope.l3Tiles() {
    section("Tiles and Tile Maps") {
        P("A game level can be 200 screens wide. As a bitmap it would not fit into the memory of a 1980s console. But most of it repeats: grass, bricks, sky. So the level is built from small square images, the **tiles**. A two-dimensional array, the **tile map**, stores which tile is in each place.")
        val tiles = remember { List(5) { tileImage(it) } }
        Figure("Four tiles and a map of numbers produce the scene below. The brick tile is stored once and used three times.", 238) {
            listOf(1 to "grass", 2 to "earth", 3 to "brick", 4 to "box").forEachIndexed { i, (t, n) -> image(tiles[t], 12 + i * 40, 8, 26, 26); text(25 + i * 40, 42, "$t $n", Pal.white, 9f) }
            text(246, 20, "0 = empty", Pal.gray, 10f)
            for (r in 0..4) for (c in 0..13) { val t = WORLD[r + 4][c + 3]; rect(12 + c * 21, 54 + r * 14, 21, 14, Pal.dim, .5f); text(22 + c * 21, 61 + r * 14, "$t", if (t == 0) Pal.dim else Pal.yellow, 9f, mono = true) }
            rect(12, 130, 294, 105, Color(0xFF64B5F6))
            for (r in 0..4) for (c in 0..13) { val t = WORLD[r + 4][c + 3]; if (t > 0) image(tiles[t], 12 + c * 21, 130 + r * 21, 21, 21) }
        }
        P("Example: a level of 3200 x 240 pixels with 8 bits per pixel needs 768,000 bytes. As a map of 16 x 16 tiles it is 200 x 15 = 3000 bytes, plus 256 bytes for each different tile.")
        Table(listOf(1f, 1f), listOf("Bitmap", "Tile map + 64 tiles"), listOf("768,000 bytes", "3,000 + 16,384 = 19,384 bytes"))
        P("The map is also useful for the game itself. To know if the player stands on solid ground, look up the tile at (x / 16, y / 16).")
        Code("tilemap.cpp", """
            const int TILE = 16;

            // Draws only the tiles that the camera can see
            void drawMap(Canvas& c, const uint8_t* map, int mapW, int mapH,
                         const std::vector<const uint32_t*>& tiles, int camX, int camY) {
                int firstCol = camX / TILE, firstRow = camY / TILE;
                int cols = c.width / TILE + 2, rows = c.height / TILE + 2;

                for (int r = firstRow; r < firstRow + rows; ++r)
                    for (int k = firstCol; k < firstCol + cols; ++k) {
                        if (r < 0 || k < 0 || r >= mapH || k >= mapW) continue;
                        uint8_t id = map[r * mapW + k];
                        if (id != 0)
                            drawSprite(c, tiles[id], TILE, TILE, TILE,
                                       k * TILE - camX, r * TILE - camY);
                    }
            }
        """)
        History("On the NES, tiles were not a trick of the programmer. They were the only way to draw: the video chip had no framebuffer. For every line it read the tile numbers from memory and looked up the 8 x 8 pixel patterns. In Super Mario Bros., the clouds and the bushes use the same tiles with different colors.")
    }
}

private fun LazyListScope.l3Scrolling() {
    section("Fixed-Screen Games") {
        P("In Donkey Kong (1981), the complete playing field is visible. When you finish it, the next one appears. These **fixed-screen games** draw the background once. After that, only the sprites move.")
        P("This was more than a design choice. A fixed background costs nothing per frame. If the background moves, every pixel on the screen can change in every frame.")
    }
    section("Why Scrolling Was Hard") {
        P("Let us calculate it for a home computer of the early 1980s with a CPU at about 1 MHz and a screen of 320 x 200 pixels with 4 bits per pixel, 32,000 bytes.")
        Bullets("Copying one byte takes about 10 or more clock cycles.", "Moving the whole screen: 320,000 cycles, about a third of a second.", "Available for a frame at 60 Hz: about 17,000 cycles.")
        Figure("Work for one scroll step by copying, compared with the time in one frame.", 72) {
            rect(110, 12, 200, 18, Pal.red.copy(alpha = .6f)); text(104, 21, "needed: 320,000", Pal.white, 10f, At.Right)
            rect(110, 40, 10.6f, 18, Pal.green); text(104, 49, "available: 17,000", Pal.white, 10f, At.Right)
        }
        P("So the CPU was about 20 times too slow, and the game logic had not even started. Moving by 1 pixel was even harder than moving by 8: with 4 bits per pixel, two pixels share a byte and every byte must be shifted.")
    }
    section("Hardware Scrolling") {
        P("The solution is not to move the pixels. **Hardware scrolling** moves the **start point** from which the video chip reads. A scroll register holds an offset. Writing one or two numbers moves the complete background.")
        val scroll = floatState(40f)
        TryIt("scroll. The memory does not change, only the window moves. At the right edge it continues at the left.")
        val w = remember { pixelImage(256, 72) { x, y -> val c = tileColor(WORLD[y / 8][(x / 8) % 32], x % 8, y % 8); if (c == 0) 0xFF64B5F6.toInt() else c } }
        Figure("Top: a tile map in video memory that is two screens wide. Bottom: what the player sees.", 190) {
            val s = scroll.floatValue; val k = 300f / 256
            image(w, 10, 8, 300, 84)
            clip(10, 0, 300, 100) { rect(10 + s * k, 7, 150, 86, Pal.yellow, 2.4f); rect(10 + (s - 256) * k, 7, 150, 86, Pal.yellow, 2.4f) }
            clip(85, 102, 150, 84) { image(w, 85 - s * k, 102, 300, 84); image(w, 85 + (256 - s) * k, 102, 300, 84) }
            rect(85, 102, 150, 84, Pal.white, 1.2f); text(42, 140, "scroll\nregister\n= ${s.roundToInt()}", Pal.yellow, 10f)
        }
        LabeledSlider("Scroll", scroll, 0f..255f) { "%.0f".format(it) }
        P("A long level is much wider than the map in memory. The trick: while the window moves right, the game writes the **next column of tiles** into the part that is just outside of the picture. This is only a few dozen bytes for every 8 pixels of movement. The map in memory is used like a ring buffer.")
        Figure("The next column is written before it becomes visible.", 92) {
            cells(30, 14, 13, 20, 4) { c, _ -> if (c in 3..12) Pal.green.copy(alpha = .35f) else if (c == 14) Pal.orange.copy(alpha = .8f) else null }
            rect(69, 12, 130, 56, Pal.yellow, 2f); text(134, 80, "visible", Pal.yellow); text(218, 80, "new column", Pal.orange); arrow(206, 40, 236, 40, Pal.white)
        }
        History("**Super Mario Bros.** (1985) is the classic example. Moving the background is a write to the scroll register. The score line at the top must not move, although it is part of the same background: the game waits until the video chip has drawn the first lines and only then sets the scroll value. **Vertical scrolling** works the same way with a second offset; many shooting games used it.")
    }
    section("Scrolling on the PC") {
        P("Early PC graphics cards had no hardware tile maps or sprites. Smooth scrolling had to be invented in software. In 1990, John Carmack found a method for the EGA card that he called **adaptive tile refresh**: use the card's start address and pixel panning registers to move the picture, and redraw only those tiles that differ from their neighbor. The result was the game Commander Keen.")
        P("Today a graphics card can redraw all pixels many hundred times per second. Modern 2D games simply draw everything again in each frame.")
    }
}

private fun LazyListScope.l3Cameras() {
    section("World and Screen Coordinates") {
        P("**World coordinates** say where an object is in the level. They do not change when the view moves. **Screen coordinates** say where it appears on the display. The connection between them is the **camera**, the world position of the top left corner of the view.")
        Code("The basic formula", "screenX = worldX - cameraX;\nscreenY = worldY - cameraY;")
        val cam = floatState(110f)
        val world = remember { worldImage() }; val robot = remember { spriteImage(ROBOT_A, ROBOT_PAL) }; val coin = remember { spriteImage(COIN, COIN_PAL) }
        TryIt("move the camera through a world that is three and a half screens wide.")
        Figure("Top: the world with the camera rectangle. Bottom: the screen. The coin stays at world x = 224.", 214) {
            val c = cam.floatValue; val k = 304f / 480
            gradient(8, 8, 304, 72 * k, Color(0xFF42A5F5), Color(0xFFBBDEFB)); image(world, 8, 8, 304, 72 * k)
            image(robot, 8 + 130 * k, 8 + 44 * k, 12 * k, 12 * k); image(coin, 8 + 224 * k, 8 + 20 * k, 8 * k, 8 * k)
            rect(8 + c * k, 7, 136 * k, 72 * k + 2, Pal.yellow, 2f)
            text(8, 64, "0", Pal.gray, 8f, At.Left); text(312, 64, "480", Pal.gray, 8f, At.Right); text(8 + c * k, 64, "camera ${c.roundToInt()}", Pal.yellow, 9f, At.Left)
            val z = 1.85f; val x0 = 34
            clip(x0, 74, 136 * z, 72 * z) {
                gradient(x0, 74, 136 * z, 72 * z, Color(0xFF42A5F5), Color(0xFFBBDEFB)); image(world, x0 - c * z, 74, 480 * z, 72 * z)
                image(robot, x0 + (130 - c) * z, 74 + 44 * z, 12 * z, 12 * z); image(coin, x0 + (224 - c) * z, 74 + 20 * z, 8 * z, 8 * z)
            }
            rect(x0, 74, 136 * z, 72 * z, Pal.white, 1.2f)
            val sx = 224 - c.roundToInt()
            text(x0 + 136 * z - 4, 82, "coin: 224 - ${c.roundToInt()} = $sx" + if (sx < -8 || sx > 136) " (outside)" else "", Color.Black, 9f, At.Right, bold = true)
        }
        LabeledSlider("Camera x", cam, 0f..344f) { "%.0f".format(it) }
        P("When an object's screen position is outside of the screen, it is not drawn. This test is called **culling**.")
    }
    section("The Viewport") {
        P("The **viewport** is the area of the screen where the camera's image appears. Often it is the complete window, but it does not have to be. A split-screen game for two players has two cameras and two viewports. A small map in the corner is a third one, with a camera that sees more of the world.")
        Figure("One world, three cameras, three viewports.", 124) {
            rect(60, 8, 200, 108, Pal.white, 1.5f); box(63, 11, 96, 102, "player 1", Pal.green); box(161, 11, 96, 102, "player 2", Pal.blue); rect(136, 14, 48, 28, Color.Black); box(136, 14, 48, 28, "map", Pal.yellow, 9f)
        }
    }
    section("Good Camera Behavior") {
        Bullets("**Dead zone**: the camera moves only when the player leaves a rectangle in the middle. Small jumps then do not shake the picture.",
            "**Limits**: the camera stops at the ends of the level, so you never see the empty area outside.",
            "**Look-ahead**: the camera shows more of the direction in which the player runs.",
            "**Smoothing**: each frame, the camera moves a part of the distance to its target.")
        Code("camera.cpp", """
            struct Camera { float x = 0; };

            void follow(Camera& cam, float playerX, float screenW, float levelW, float dt) {
                float target = playerX - screenW / 2;
                target = std::max(0.0f, std::min(target, levelW - screenW));   // limits
                float k = 1.0f - std::exp(-8.0f * dt);     // the same at every frame rate
                cam.x += (target - cam.x) * k;
            }
        """)
        Practice("For pixel art, round the camera position to whole pixels before drawing. Otherwise tiles and sprites are rounded differently and seem to vibrate against each other.")
    }
}

private fun LazyListScope.l3Parallax() {
    section("Parallax Scrolling") {
        P("Look out of the side window of a train: the fence flies past, the trees move more slowly and the mountains almost stand still. This effect is called **parallax**. The brain uses it to judge distance. **Parallax scrolling** gives each background layer its own speed, and a flat picture seems to have depth.")
        val cam = floatState(60f); val on = intState(0)
        TryIt("move the camera, then compare it without parallax.")
        Choice(on, "Parallax", "All layers equal")
        val world = remember { worldImage() }
        Figure("Four layers. The factor says how far a layer moves when the camera moves by 1.", 186) {
            val c = cam.floatValue
            fun f(v: Float) = if (on.intValue == 0) v else 1f
            clip(10, 8, 300, 150) {
                gradient(10, 8, 300, 150, Color(0xFF1E3A5F), Color(0xFFFFB07C)); circle(240 - c * f(.03f), 50, 14, Color(0xFFFFE0A0))
                fun hills(factor: Float, base: Float, amp: Float, len: Float, col: Color) =
                    poly(listOf(10f to 158f) + (0..60).map { val x = 10f + it * 5; x to base - amp * (sin((x + c * f(factor)) / len) + .5f * sin((x + c * f(factor)) / len * 2.3f + 1)) } + listOf(310f to 158f), col)
                hills(.15f, 92f, 22f, 38f, Color(0xFF4A5A80)); hills(.45f, 116f, 12f, 21f, Color(0xFF2F4F4F))
                image(world, 10 - c * 2, 14, 960, 144)
            }
            rect(10, 8, 300, 150, Pal.white, 1f)
            text(160, 172, if (on.intValue == 0) "sun 0.03    mountains 0.15    hills 0.45    ground 1.0" else "all factors 1.0: it looks like one flat picture", Pal.yellow, 10f)
        }
        LabeledSlider("Camera x", cam, 0f..300f) { "%.0f".format(it) }
        Code("The calculation for each layer", "layerX = -cameraX * factor;   // 0 = fixed to the screen, 1 = moves with the world")
    }
    section("Layers: Background and Foreground") {
        P("A scene normally has several **background layers**, the layer in which the player moves, and sometimes a **foreground layer** in front of the player, for example grass or columns. Foreground layers can have a factor above 1: they are closer to the camera than the player and move faster.")
        Figure("The layers of a scene, seen from the side.", 130) {
            listOf("sky" to Pal.blue, "mountains" to Pal.purple, "hills" to Pal.cyan, "game level" to Pal.green, "sprites" to Pal.yellow, "foreground" to Pal.orange).forEachIndexed { i, (n, c) ->
                val x = 20f + i * 46; poly(listOf(x to 24f, x + 34 to 10f, x + 34 to 86f, x to 100f), c.copy(alpha = .3f)); poly(listOf(x to 24f, x + 34 to 10f, x + 34 to 86f, x to 100f), c, 1.2f); text(x + 17, 114, n, c, 8.5f)
            }
            arrow(312, 60, 300, 60, Pal.white); text(300, 74, "eye", Pal.white, 9f)
        }
    }
    section("How the Mega Drive Did It") {
        P("The Sega Mega Drive (1988) has two scrolling background planes plus sprites. Two layers are not enough for a deep landscape. But its video chip can use a **different horizontal scroll value for every scanline**. So the far plane is divided into horizontal strips: clouds, mountains, water, each with its own speed.")
        Figure("One background plane, several scroll values. The strips move at different speeds.", 128) {
            listOf(Triple("clouds", 12, Color(0xFF90CAF9)), Triple("mountains", 26, Color(0xFF7E8CC0)), Triple("trees", 48, Color(0xFF66A06A)), Triple("water", 80, Color(0xFF3F7FBF))).forEachIndexed { i, (n, v, c) ->
                rect(20, 10 + i * 27, 170, 26, c.copy(alpha = .6f)); text(105, 23 + i * 27, n, Color.White, 10f); arrow(200, 23 + i * 27, 200 + v, 23 + i * 27, c, 2f)
            }
            text(292, 23, "slow", Pal.gray, 9f); text(296, 104, "fast", Pal.gray, 9f)
        }
        History("**Sonic the Hedgehog** (1991) uses such strips in many levels. Water near the horizon moves slowly and becomes faster line by line toward the viewer, so a flat plane looks like a surface that goes into the distance. The game also shows why fast scrolling was a selling point: moving the background costs the CPU almost nothing. The work is to prepare new tiles quickly enough.")
    }
}

private fun LazyListScope.l3Palettes() {
    section("Palette-Based Graphics") {
        P("With a **palette**, a pixel does not store a color. It stores a small number, the index into a table of colors. With 4 bits per pixel there are 16 possible colors in one tile, but you can choose which ones.")
        val p = intState(0)
        TryIt("choose another palette. The pixel numbers do not change.")
        Choice(p, "Robot", "Enemy", "Frozen", "Damaged")
        val pals = remember { listOf(
            listOf(0xFF90A4AE, 0xFF263238, 0xFF4DE1E1, 0xFFFF7043, 0xFF546E7A), listOf(0xFFB0A080, 0xFF301010, 0xFFFF1744, 0xFF7B1FA2, 0xFF4A148C),
            listOf(0xFFE1F5FE, 0xFF81D4FA, 0xFFFFFFFF, 0xFF4FC3F7, 0xFF0288D1), listOf(0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF)).map { l -> l.map { Color(it) } } }
        val cur = pals[p.intValue]
        val img = remember(p.intValue) { spriteImage(ROBOT_A, "abwcd".mapIndexed { i, ch -> ch to cur[i] }.toMap()) }
        Figure("Pixel numbers, the palette, and the result.", 158) {
            for (r in 0..11) for (c in 0..11) { val i = "abwcd".indexOf(ROBOT_A[r][c]); text(16 + c * 10, 14 + r * 11, if (i < 0) "0" else "${i + 1}", if (i < 0) Pal.dim else Pal.white, 9f, mono = true) }
            for (i in 0..5) { val y = 14 + i * 20; if (i == 0) text(170, y + 8, "none", Pal.gray, 8f) else rect(158, y, 24, 16, cur[i - 1]); rect(158, y, 24, 16, Pal.gray, .8f); text(148, y + 8, "$i", Pal.yellow, 10f, mono = true) }
            image(img, 200, 20, 108, 108); text(66, 150, "index image", Pal.gray, 9f); text(170, 150, "palette", Pal.gray, 9f); text(254, 150, "on the screen", Pal.gray, 9f)
        }
        Bullets("**Memory**: 4 bits instead of 24 for each pixel.", "**Variants**: one enemy image in five colors costs almost no extra memory.",
            "**Cheap effects**: change one palette entry, and all pixels with this number change in the next frame. Fades, flashing and lightning need no redrawing.",
            "**Color cycling**: rotate a few entries, and water or fire seems to move.")
        Figure("Color cycling: the indices stay the same, the palette rotates by one entry in each step.", 104) {
            val blues = listOf(Color(0xFF0D47A1), Color(0xFF1976D2), Color(0xFF42A5F5), Color(0xFFBBDEFB))
            for (s in 0..2) { cells(14 + s * 104, 10, 7, 12, 9, null) { c, r -> blues[(c + r / 2 + (r % 3) + s) % 4] }; text(56 + s * 104, 88, "step ${s + 1}", Pal.white) }
        }
        Practice("Palettes are still useful on modern hardware. A shader can read the index from one texture and the color from a second, small one. This allows skins and team colors without additional images.")
    }
    section("Limited Video Memory") {
        P("**Video memory** decided what a game could look like. A NES cartridge typically offered 8 KB of tile patterns at a time, 256 tiles for the background and 256 for sprites. The Mega Drive had 64 KB for tiles, maps and sprite tables together.")
        P("This explains the typical look of old games: repeated bricks, mirrored characters (video chips can flip a tile for free), few colors in each tile, large areas of black. Artists counted tiles as programmers count bytes.")
    }
}

private fun LazyListScope.l3Blanking() {
    section("Vertical and Horizontal Blanking") {
        P("In a cathode ray tube, an electron beam draws the picture line by line. After each line, the beam goes back to the left. This pause is the **horizontal blanking** interval. After the last line it goes back to the top. That longer pause is the **vertical blanking** interval, or **VBlank**.")
        Figure("The path of the beam. Nothing is drawn in the gray areas.", 172) {
            rect(20, 10, 270, 146, Pal.dim.copy(alpha = .6f)); rect(20, 10, 200, 112, Color(0xFF16324A))
            for (i in 0..5) { val y = 20 + i * 18; arrow(24, y, 218, y, Pal.green, 1.4f); if (i < 5) line(220, y, 24, y + 18, Pal.orange, .8f, true) }
            line(216, 116, 24, 18, Pal.red, 1.2f, true)
            text(255, 62, "horizontal\nblanking", Pal.orange, 10f); text(120, 139, "vertical blanking (VBlank)", Pal.red, 10f); text(120, 166, "one frame at 60 Hz = 16.7 ms", Pal.gray, 9f)
        }
        P("On many consoles, the video chip needs the video memory while it draws. The CPU can only write safely during the blanking intervals. On the NES (NTSC version) this is only about 1.3 ms per frame. In this time, the game must update sprites, new tiles and scroll values. Everything else is calculated during the visible part.")
        P("So the main loop of almost every game was: wait for VBlank, copy the prepared data, read the controller, calculate the next frame. The VSync of today is the same idea.")
        Practice("Modern flat screens have no beam, but the video signal still contains blanking intervals. The operating system uses them as the moment for exchanging buffers.")
    }
    section("Racing the Beam") {
        P("If you change a register between two lines, the upper and lower parts of the screen look different. This gave new abilities to simple hardware:")
        Bullets("A fixed status bar above a scrolling level.", "Several parallax strips on one background layer.", "More colors: load a different palette for the lower half, for example for an underwater area.", "More sprites: use a sprite again further down, after its first copy has been drawn.")
        Figure("The settings change at two lines. One background looks like three.", 118) {
            rect(30, 8, 190, 20, Color(0xFF111111)); text(125, 18, "SCORE 001200", Pal.white, 10f, mono = true)
            rect(30, 28, 190, 46, Color(0xFF64B5F6)); rect(30, 74, 190, 36, Color(0xFF1565C0)); text(125, 51, "level", Color.Black); text(125, 92, "under water", Color.White); rect(30, 8, 190, 102, Pal.white, 1f)
            line(24, 28, 230, 28, Pal.yellow, 1.2f, true); line(24, 74, 230, 74, Pal.yellow, 1.2f, true); text(234, 28, "set scroll", Pal.yellow, 9f, At.Left); text(234, 74, "set palette", Pal.yellow, 9f, At.Left)
        }
    }
}

private fun LazyListScope.l3Compositing() {
    section("Graphics Compositing") {
        P("**Compositing** means combining several images into one. In a 2D game the order is fixed: the most distant background first, the user interface last. Each layer covers or blends with the result so far.")
        val n = floatState(4f)
        val world = remember { worldImage() }; val robot = remember { spriteImage(ROBOT_A, ROBOT_PAL) }
        TryIt("add the layers one by one.")
        Figure("Building one frame.", 176) {
            val k = n.floatValue.roundToInt()
            clip(20, 8, 280, 144) {
                rect(20, 8, 280, 144, Color.Black)
                if (k >= 1) gradient(20, 8, 280, 144, Color(0xFF42A5F5), Color(0xFFE3F2FD))
                if (k >= 2) poly(listOf(20f to 152f) + (0..56).map { val x = 20f + it * 5; x to 92f - 20 * sin(x / 30) } + listOf(300f to 152f), Color(0xFF8AA0C8))
                if (k >= 3) image(world, 20, 8, 960, 144)
                if (k >= 4) image(robot, 130, 96, 24, 24)
                if (k >= 5) { rect(20, 8, 280, 16, Color(0xAA000000)); text(30, 16, "SCORE 1200", Pal.white, 9f, At.Left, mono = true); text(290, 16, "LIVES 3", Pal.white, 9f, At.Right, mono = true) }
            }
            rect(20, 8, 280, 144, Pal.white, 1f)
            text(160, 166, listOf("empty", "1 sky", "2 hills", "3 tile map", "4 sprites", "5 user interface")[k], Pal.yellow, 11f)
        }
        LabeledSlider("Layers", n, 0f..5f, 4) { "%.0f".format(it) }
        P("Old consoles did this in the video chip, pixel by pixel, while the line was sent to the television: for each pixel, the frontmost layer that is not transparent wins. No memory for the finished picture was needed.")
    }
    section("Dirty Rectangles") {
        P("Computers without sprite hardware had only a framebuffer. Drawing everything again was too slow. With **dirty rectangles**, the program remembers which areas have changed. It restores the background there, draws the objects again and copies only these areas to the screen.")
        val robot = remember { spriteImage(ROBOT_A, ROBOT_PAL) }
        Figure("The robot moves to the right. Only the yellow area must be updated, 10% of the picture.", 122) {
            rect(20, 8, 280, 96, Color(0xFF22384A)); for (i in 0..6) rect(30 + i * 40, 20 + (i * 37) % 50, 14, 14, Color(0xFF31566F))
            rect(20, 88, 280, 16, Color(0xFF5D4037)); image(robot, 120, 40, 40, 40)
            rect(108, 36, 56, 48, Pal.yellow, 1.8f, dashed = true); rect(108, 40, 40, 40, Pal.gray, 1f, dashed = true); text(180, 60, "old + new position", Pal.yellow, 10f, At.Left)
            text(160, 114, "56 x 48 pixels instead of 280 x 96", Pal.white, 10f)
        }
        P("The method is excellent when little changes and useless when the whole screen scrolls. This is why the technique lives on in user interfaces: Windows sends WM_PAINT with an update region, browsers repaint only the changed layers, and the desktop can send dirty rectangles to the display. It saves a lot of energy.")
    }
    section("2D Games Today") {
        P("A modern GPU has no special sprites or tile maps. Every sprite is two triangles with a texture. The camera is a matrix. Layers are the drawing order. An indie game can move 10,000 sprites with alpha blending, rotation and lighting, in the time in which an old console handled 8 per line.")
        Table(listOf(1.1f, 1.4f, 1.5f), listOf("Problem", "1985", "Today"), listOf("Moving objects", "Hardware sprites", "Textured triangles"), listOf("Background", "Tile map in the video chip", "Tiles in a vertex buffer"),
            listOf("Scrolling", "Scroll register", "Camera matrix"), listOf("Transparency", "One color is transparent", "Alpha blending"), listOf("Recoloring", "Palettes", "Shaders"))
    }
}
