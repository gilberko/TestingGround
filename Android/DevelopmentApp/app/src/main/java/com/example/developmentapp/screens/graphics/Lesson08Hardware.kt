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
import kotlin.math.roundToInt

internal val lesson08 = Lesson(8, "Graphics Hardware", "From framebuffers and blitters to modern GPUs", listOf(
    LessonTab("Early Systems") { l8Early() },
    LessonTab("2D Hardware") { l8TwoD() },
    LessonTab("3D Accelerators") { l8Accelerators() },
    LessonTab("CPU vs GPU") { l8CpuGpu() },
    LessonTab("SIMD and SIMT") { l8Simt() },
    LessonTab("Inside a GPU") { l8Inside() },
    LessonTab("Memory") { l8Memory() },
    LessonTab("Commands and Sync") { l8Commands() },
    LessonTab("Ray Tracing") { l8Rays() },
    LessonTab("Summary") { summary(
        "Graphics hardware exists because pixels need far more simple calculations than a CPU can do in one frame.",
        "First came the **framebuffer**, then 2D helpers: **hardware sprites**, **hardware scrolling** and the **blitter**.",
        "**3D accelerators** first took over rasterization and textures, then transform and lighting. Since 2001 the stages are **programmable**.",
        "A **CPU** has a few complex cores for low latency. A **GPU** has thousands of simple lanes for high throughput.",
        "**SIMT**: a group of threads executes the same instruction. If they take different branches, time is lost.",
        "GPUs hide long memory delays by switching to another group of threads.",
        "**VRAM** is fast, **PCIe** is a much narrower connection. **DMA** copies data without the CPU.",
        "The CPU writes commands into a **command queue** and the GPU works on them later. **Fences** tell when a piece of work is finished.",
        "**Ray tracing units** accelerate two operations: walking through a tree of boxes and testing triangles.") }
))

private fun LazyListScope.l8Early() {
    section("The First Framebuffers") {
        P("In the 1960s, most graphics displays drew lines directly with the electron beam. A **framebuffer**, memory for every pixel, was known but too expensive: 640 x 480 pixels with 8 bits need 300 KB, and in 1970 that was more memory than most computers had.")
        P("In the early 1970s, the first systems with a complete framebuffer appeared, for example **SuperPaint** at Xerox PARC in 1973, one of the first digital painting programs. Now a computer could show filled areas and photographs, and any pixel could be changed at any time.")
        Figure("The simplest graphics system. The CPU does all the drawing.", 88) {
            box(10, 22, 70, 40, "CPU", Pal.orange, 12f); box(122, 22, 84, 40, "framebuffer\n(memory)", Pal.green); box(248, 22, 62, 40, "video\noutput", Pal.blue); arrow(81, 42, 120, 42, Pal.white); arrow(207, 42, 246, 42, Pal.white)
            text(100, 74, "writes pixels", Pal.gray, 9f); text(226, 74, "reads 60 times per second", Pal.gray, 9f)
        }
        P("The problem is visible in the picture: CPU and video output share the memory, and the CPU must calculate each pixel. All later graphics hardware removes work from the left side.")
    }
    section("A Short History") {
        Figure("Important steps of graphics hardware.", 344) {
            line(58, 14, 58, 332, Pal.gray, 2f)
            listOf("1973" to "SuperPaint: a complete framebuffer", "1977" to "Atari 2600: draws each line without a framebuffer", "1983" to "NES (Famicom): tiles, sprites, scrolling in hardware", "1985" to "Commodore Amiga: blitter, Copper, 4096 colors", "1987" to "VGA: 256 colors from 262,144 on the PC",
                "1991" to "Windows accelerators: lines and copies in hardware", "1994" to "PlayStation: textured triangles at home", "1996" to "3dfx Voodoo: 3D accelerator for PCs", "1999" to "GeForce 256: transform and lighting on the chip", "2001" to "GeForce 3: programmable shaders", "2006" to "Unified shaders and general computing (CUDA)", "2018" to "Ray tracing units in consumer GPUs").forEachIndexed { i, (y, t) -> val yy = 20 + i * 28; circle(58, yy, 4, if (i < 2) Pal.gray else if (i < 6) Pal.orange else if (i < 9) Pal.blue else Pal.green); text(48, yy, y, Pal.yellow, 10f, At.Right, bold = true); text(70, yy, t, Pal.white, 9.8f, At.Left) }
        }
    }
}

private fun LazyListScope.l8TwoD() {
    section("Dedicated 2D Graphics Hardware") {
        P("Home computers and consoles of the 1980s had CPUs with a few MHz, but smooth games. The secret was special chips that did one task very well. Lesson 3 shows how games used them; here we look at the hardware.")
    }
    section("Hardware Sprites and Scrolling") {
        P("**Hardware sprites** are never copied into memory. For each scanline the chip checks which sprites touch this line. While the pixels are sent out, comparators look if the current column belongs to a sprite and select its color instead of the background.")
        Figure("For each pixel, a priority circuit selects one of the inputs.", 128) {
            box(8, 10, 96, 26, "background tile", Pal.blue); box(8, 48, 96, 26, "sprite unit 0", Pal.orange); box(8, 86, 96, 26, "sprite unit 7", Pal.orange); poly(Pal.green.copy(alpha = .2f), 150, 8, 192, 30, 192, 92, 150, 114); poly(Pal.green, 150, 8, 192, 30, 192, 92, 150, 114, stroke = 1.3f); text(171, 61, "priority", Pal.white, 9f)
            for (y in listOf(23, 61, 99)) arrow(105, y, 149, y, Pal.white, 1.2f); arrow(193, 61, 216, 61, Pal.white); box(218, 46, 44, 30, "palette", Pal.purple, 9f); arrow(263, 61, 284, 61, Pal.white); text(300, 61, "TV", Pal.white)
        }
        P("**Hardware scrolling** is even simpler: an adder. The chip adds the scroll register to the current column and row before it looks up the tile. A whole screen moves for the price of a few transistors.")
        History("The **NES** has a separate chip for this, the PPU (picture processing unit), with its own memory. The CPU can reach it only through a small window of registers. In principle this is the same structure as today: a processor for the game logic, a graphics processor with private memory, and a narrow connection between them.")
    }
    section("The Blitter") {
        P("A **blitter** copies rectangular blocks of memory without the CPU. The name comes from BitBLT, bit block transfer, an operation developed at Xerox PARC for the user interface of the Alto computer. The program writes source, destination, width, height and an operation into registers and starts it.")
        Figure("Moving a window is a block copy. Meanwhile the CPU can do other work.", 116) {
            rect(16, 10, 180, 92, Color(0xFF22384A)); rect(26, 18, 62, 46, Pal.dim); rect(26, 18, 62, 46, Pal.gray, 1f, dashed = true); rect(112, 44, 62, 46, Pal.blue.copy(alpha = .5f)); rect(112, 44, 62, 8, Pal.blue); rect(112, 44, 62, 46, Pal.white, 1f); arrow(90, 42, 110, 54, Pal.yellow, 2f)
            text(258, 20, "blitter registers", Pal.gray, 9f); listOf("source address", "target address", "width, height", "stride", "logic function").forEachIndexed { i, s -> box(210, 28 + i * 16, 98, 15, s, Pal.green, 8.5f) }
        }
        P("Blitters could also combine source, mask and destination with logic operations. That made it possible to draw objects with transparent pixels. This is the origin of the Windows function BitBlt with its \"raster operations\" such as SRCCOPY and SRCPAINT.")
    }
    section("The Commodore Amiga") {
        P("The **Amiga** (1985) is the best example of a computer with cooperating special chips. Its CPU, a Motorola 68000 at about 7 MHz, was not faster than that of its competitors. The chips around it made the difference.")
        Figure("The Amiga's custom chips access memory by themselves (DMA).", 150) {
            box(10, 14, 74, 34, "68000 CPU", Pal.orange); rect(106, 8, 204, 78, Pal.gray, 1f, 4f, true); text(208, 17, "custom chips", Pal.gray, 9f); box(112, 26, 62, 54, "Agnus\nblitter,\nCopper", Pal.green, 9.5f); box(178, 26, 62, 54, "Denise\nsprites,\ncolors", Pal.blue, 9.5f); box(244, 26, 60, 54, "Paula\nsound,\ndisk", Pal.purple, 9.5f)
            box(10, 112, 300, 28, "chip RAM: shared by the CPU and the custom chips", Pal.yellow); arrow(47, 49, 47, 111, Pal.white); for (x in listOf(143, 209, 274)) { arrow(x, 81, x, 111, Pal.white); arrow(x, 111, x, 81, Pal.white) }
        }
        Bullets("The **blitter** copies and fills areas.", "Eight **hardware sprites**, each 16 pixels wide. One was normally the mouse pointer.", "The **Copper** is a tiny processor with only three instructions: wait for a position of the beam, write a register, skip. It could change colors, scroll values and even the resolution between two lines, without the CPU.")
        P("The Copper is an early **command list**: a program for the graphics hardware that lies in memory and runs by itself. Modern GPUs work the same way, on a larger scale.")
    }
}

private fun LazyListScope.l8Accelerators() {
    section("2D Accelerators for the PC") {
        P("The first PC cards (CGA, EGA, VGA) were mostly framebuffers. When Windows became popular around 1990, moving windows was slow, because the CPU had to send every pixel over the ISA bus. Around 1991, **Windows accelerators** such as the S3 86C911 put lines, rectangles and block copies into hardware.")
    }
    section("Early 3D Accelerators") {
        P("Games such as Doom (1993) and Quake (1996) calculated each pixel on the CPU. The work for one textured pixel is always the same: read a texel, multiply by the light, compare the depth, write. This is ideal for hardware.")
        P("The **3dfx Voodoo Graphics** (1996) did only this. It could not even show the Windows desktop: a normal 2D card was still necessary, and a cable led its picture through the Voodoo card. The CPU calculated the positions of the triangles, the card filled them with filtered textures and a depth buffer.")
        val s = intState(0)
        TryIt("see how more and more stages moved from the CPU to the graphics card.")
        Choice(s, "1995", "1996", "1999", "2001")
        Figure(listOf("**Software rendering**: the CPU does everything.", "**3dfx Voodoo and others**: rasterization and textures in hardware.", "**GeForce 256**: the chip also transforms the vertices and calculates light. NVIDIA introduced the word GPU for it.", "**GeForce 3**: vertex and pixel stages become programmable.")[s.intValue], 122) {
            listOf("game\nlogic", "transform", "lighting", "rasterize", "texture", "depth,\nblend").forEachIndexed { i, n -> val hw = i >= listOf(9, 3, 1, 1)[s.intValue]; val prog = s.intValue == 3 && i in listOf(1, 2, 4); box(8 + i * 51.5f, 34, 46, 40, n, if (prog) Pal.green else if (hw) Pal.blue else Pal.orange, 8.8f); if (i < 5) line(54 + i * 51.5f, 54, 59 + i * 51.5f, 54, Pal.white, 1.2f) }
            listOf(Pal.orange to "CPU", Pal.blue to "fixed hardware", Pal.green to "programmable").forEachIndexed { i, (c, n) -> rect(30 + i * 95, 96, 10, 10, c); text(45 + i * 95, 101, n, Pal.white, 9.5f, At.Left) }
        }
    }
    section("Fixed-Function Pipelines") {
        P("In a **fixed-function** pipeline, the programmer sets switches: eight lights, this fog, multiply these two textures. It was fast, but games began to look similar, because everybody had the same switches. Each new effect needed a new chip and a new switch.")
    }
    section("Programmable GPUs") {
        P("The solution was small programs, **shaders**. At first they had a handful of instructions and different hardware for vertices and pixels. That was wasteful: in a scene with large triangles, the vertex units had nothing to do.")
        P("**Unified shaders** solved this. The Xbox 360 (2005) and the GeForce 8800 (2006) have one large pool of identical processors for all shader types. The same processors can also calculate physics, videos or neural networks. With CUDA (2007) and similar systems, the graphics chip became a general parallel computer.")
        Figure("Separate units are often idle. A unified pool adapts to the work.", 128) {
            for (i in 0..3) box(12 + i * 18, 26, 16, 24, "V", if (i < 1) Pal.blue else Pal.dim, 9f); for (i in 0..7) box(12 + (i % 4) * 18, 56 + (i / 4) * 26, 16, 24, "P", Pal.green, 9f); text(48, 14, "separate", Pal.white); text(48, 118, "3 of 4 vertex units idle", Pal.orange, 9f)
            for (i in 0..11) box(196 + (i % 4) * 24, 26 + (i / 4) * 28, 21, 24, if (i < 1) "V" else "P", if (i < 1) Pal.blue else Pal.green, 9f); text(243, 14, "unified", Pal.white); text(243, 118, "all units work", Pal.green, 9f)
        }
    }
}

private fun LazyListScope.l8CpuGpu() {
    section("CPUs and GPUs: Two Different Goals") {
        P("A **CPU** is built for **latency**: finish one task as soon as possible. A large part of its area predicts branches, reorders instructions and caches data. A **GPU** is built for **throughput**: finish as many tasks as possible per second. It does not matter if a single one takes longer.")
        Figure("Where the chip area goes (simplified). Green: calculation, blue: control, orange: cache.", 150) {
            rect(10, 22, 136, 104, Pal.gray, 1f, 4f); box(16, 28, 50, 44, "control", Pal.blue, 9f); for (i in 0..3) box(72 + (i % 2) * 35, 28 + (i / 2) * 23, 32, 21, "ALU", Pal.green, 9f); box(16, 78, 124, 42, "cache", Pal.orange)
            rect(174, 22, 136, 104, Pal.gray, 1f, 4f); for (r in 0..6) { rect(178, 26 + r * 13, 8, 11, Pal.blue); rect(188, 26 + r * 13, 8, 11, Pal.orange); for (c in 0..10) rect(198 + c * 10, 26 + r * 13, 8.5f, 11, Pal.green) }
            text(78, 12, "CPU", Pal.white, 12f, bold = true); text(242, 12, "GPU", Pal.white, 12f, bold = true); text(78, 138, "few strong cores", Pal.gray, 9f); text(242, 138, "very many simple lanes", Pal.gray, 9f)
        }
        Table(listOf(1.1f, 1.3f, 1.3f), listOf("", "CPU", "GPU"), listOf("Cores", "About 4 to 32 strong ones", "Thousands of simple lanes"), listOf("Clock", "4 to 6 GHz", "2 to 3 GHz"), listOf("Good at", "Branches, different tasks, reaction time", "The same task for much data"), listOf("Memory", "Low latency", "High bandwidth"), listOf("Example", "Game logic, compilers", "Pixels, matrices, simulation"))
        P("A comparison: a CPU is a sports car, a GPU is a freight train. For one person the car is better. For ten thousand people it is not.")
    }
    section("Parallel Processing: Why Pixels Are Ideal") {
        P("**Parallel processing** works well if the tasks do not depend on each other. That is exactly the case for pixels: to calculate pixel 1000 you do not need the result of pixel 999. The same is true for vertices. There are millions of independent tasks with the same program.")
        var on by remember { mutableStateOf(false) }; var t by remember { mutableFloatStateOf(6f) }; val lanes = floatState(32f)
        FrameLoop(on) { t += it * 8; if (t * lanes.floatValue > 260 * 1.3f) t = 0f }
        TryIt("press Play. Each step of the GPU takes four times as long as one of the CPU, but it does many pixels at the same time.")
        val cpu = (t * 4).toInt().coerceAtMost(240); val gpu = (t.toInt() * lanes.floatValue.roundToInt()).coerceAtMost(240)
        Figure("The CPU fills one pixel per step, the GPU a whole group.", 146) {
            val c = { i: Int -> val v = i / 240f; Color(.2f + .7f * v, .8f - .4f * v, .9f - .3f * v) }
            cells(10, 22, 7, 20, 12) { x, y -> (y * 20 + x).let { if (it < cpu) c(it) else null } }; cells(170, 22, 7, 20, 12) { x, y -> (y * 20 + x).let { if (it < gpu) c(it) else null } }
            text(80, 12, "CPU, 1 core", Pal.orange); text(240, 12, "GPU, ${lanes.floatValue.roundToInt()} lanes", Pal.green); text(80, 120, "$cpu of 240", Pal.white); text(240, 120, "$gpu of 240", Pal.white); text(160, 137, "step ${t.toInt()}", Pal.gray, 9f)
        }
        LabeledSlider("GPU lanes", lanes, 4f..64f) { "%.0f".format(it) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { DemoButton(if (on) "Pause" else "Play", on) { on = !on }; DemoButton("Restart") { t = 0f } }
        Gap()
        Practice("Not everything becomes faster on a GPU. The work must be large enough to pay for the transfer and the start, and it must be parallel. If 10% of a program cannot be parallel, the whole can never be more than 10 times faster (Amdahl's law).")
    }
}

private fun LazyListScope.l8Simt() {
    section("SIMD: One Instruction, Many Values") {
        P("**SIMD** means single instruction, multiple data. One instruction adds not two numbers but two groups of numbers. CPUs have it too: SSE works with 4 floats, AVX with 8, AVX-512 with 16. The programmer or the compiler must arrange the data in vectors.")
        Code("simd.cpp", """
            #include <immintrin.h>

            // Makes an image brighter: 8 values per step instead of 1
            void brighten(float* p, size_t n, float amount) {
                __m256 a = _mm256_set1_ps(amount);
                size_t i = 0;
                for (; i + 8 <= n; i += 8)
                    _mm256_storeu_ps(p + i, _mm256_add_ps(_mm256_loadu_ps(p + i), a));
                for (; i < n; ++i) p[i] += amount;           // the rest
            }
        """)
    }
    section("SIMT: One Instruction, Many Threads") {
        P("GPUs use a related idea that is more comfortable. You write a shader for **one** pixel, as if it were alone. The GPU starts it for a whole group of pixels, and all of them execute the same instruction at the same time. This is **SIMT**, single instruction, multiple threads.")
        P("The group is called **warp** by NVIDIA (32 threads) and **wave** or wavefront by AMD and in Direct3D (often 32 or 64). Each thread is one **lane** with its own registers.")
        Figure("One control unit gives the same instruction to all lanes.", 116) {
            box(100, 6, 120, 24, "instruction: mul r1, r2, r3", Pal.blue, 9f); for (i in 0..7) { val x = 12 + i * 38; arrow(160, 31, x + 15, 53, Pal.gray, .8f); box(x, 55, 31, 24, "lane $i", Pal.green, 8f); text(x + 15, 88, "own r1-r3", Pal.gray, 6.5f) }; text(160, 104, "8 of 32 lanes shown", Pal.gray, 9f)
        }
    }
    section("The Problem with Branches") {
        P("What happens at an **if**, when some lanes need the first part and others the second? The group executes **both** parts one after the other. Lanes that do not take part wait. This is **divergence**.")
        val n = floatState(3f); val k = n.floatValue.roundToInt()
        TryIt("choose how many lanes take the \"if\" branch.")
        Figure("Yellow: if-part, blue: else-part, gray: waiting.", 128) {
            for (i in 0..7) { val x = 92 + i * 27; val a = i < k; text(x + 11, 10, "$i", Pal.gray, 9f); rect(x, 18, 23, 20, Pal.green.copy(alpha = .6f)); if (k > 0) rect(x, 42, 23, 26, if (a) Pal.yellow.copy(alpha = .8f) else Pal.dim); if (k < 8) rect(x, 72, 23, 26, if (!a) Pal.blue.copy(alpha = .8f) else Pal.dim); rect(x, 102, 23, 20, Pal.green.copy(alpha = .6f)) }
            text(84, 28, "before", Pal.white, 9f, At.Right); text(84, 55, if (k > 0) "if: 10 steps" else "if: skipped", Pal.yellow, 9f, At.Right); text(84, 85, if (k < 8) "else: 10 steps" else "else: skipped", Pal.blue, 9f, At.Right); text(84, 112, "after", Pal.white, 9f, At.Right)
        }
        LabeledSlider("Lanes in \"if\"", n, 0f..8f, 7) { "%.0f".format(it) }
        P(if (k == 0 || k == 8) "All lanes agree: only one part is executed, 10 steps." else "The lanes disagree: both parts are executed, 20 steps, and on average half of the lanes wait.")
        Practice("Branches are not forbidden. They are harmless if a whole group goes the same way, for example because of a constant. They are expensive if neighboring pixels decide randomly, as in ray tracing with many different materials.")
    }
}

private fun LazyListScope.l8Inside() {
    section("Cores and Compute Units") {
        P("A GPU has a hierarchy. Many lanes together with a control unit, registers and a fast local memory form a **compute unit** (AMD), SM (NVIDIA) or Xe-core (Intel). Several of them share a rasterizer. The whole chip shares the L2 cache and the memory controllers.")
        Figure("A simplified GPU.", 268) {
            box(10, 6, 300, 22, "command processor: reads the command queues", Pal.yellow, 9.5f)
            for (g in 0..1) { val x = 10 + g * 153; rect(x, 36, 147, 150, Pal.gray, 1f, 4f); box(x + 5, 41, 137, 18, "hardware rasterizer", Pal.blue, 9f)
                for (u in 0..3) { val ux = x + 5 + (u % 2) * 70; val uy = 64 + (u / 2) * 60; rect(ux, uy, 67, 56, Pal.green.copy(alpha = .12f), r = 3f); rect(ux, uy, 67, 56, Pal.green, 1f, 3f); text(ux + 33, uy + 7, "compute unit", Pal.green, 7.5f); for (i in 0..15) rect(ux + 5 + (i % 8) * 7.3f, uy + 14 + (i / 8) * 7, 6, 5.5f, Pal.green); rect(ux + 5, uy + 30, 27, 9, Pal.purple.copy(alpha = .6f)); text(ux + 18, uy + 34.5f, "regs", Pal.white, 6.5f); rect(ux + 35, uy + 30, 27, 9, Pal.orange.copy(alpha = .6f)); text(ux + 48, uy + 34.5f, "L1", Pal.white, 6.5f); rect(ux + 5, uy + 42, 27, 9, Pal.blue.copy(alpha = .6f)); text(ux + 18, uy + 46.5f, "texture", Pal.white, 6.3f); rect(ux + 35, uy + 42, 27, 9, Pal.red.copy(alpha = .6f)); text(ux + 48, uy + 46.5f, "ray", Pal.white, 6.5f) } }
            box(10, 192, 300, 20, "L2 cache, shared by all", Pal.orange, 9.5f); for (i in 0..5) { box(10 + i * 50.6f, 217, 47, 18, "mem ctrl", Pal.gray, 7.5f); box(10 + i * 50.6f, 240, 47, 20, "VRAM", Pal.purple, 8.5f) }
        }
        Table(listOf(1.2f, 2f), listOf("Part", "Task"), listOf("Command processor", "Reads commands and distributes work"), listOf("Hardware rasterizer", "Finds covered pixels, several triangles at once"), listOf("Lanes (ALUs)", "Execute shaders"), listOf("Texture sampling unit", "Address, read, decompress and filter texels"), listOf("Render output units", "Depth test, blending, writing (not shown)"), listOf("Ray unit", "Intersections for ray tracing"))
        P("Example: the GeForce RTX 5090 (2025) has 21,760 lanes, which NVIDIA calls CUDA cores. Be careful with the word \"core\". A CPU core is comparable with a compute unit, not with a single lane.")
    }
    section("Registers and Caches") {
        P("**Registers** are the fastest memory. A GPU has a lot of them, because thousands of threads are active at the same time and each one keeps its own values. A compute unit typically has a register file of 256 KB or more, larger than its L1 cache.")
        P("Here is the central trick of a GPU. A read from VRAM takes hundreds of clock cycles. A CPU tries to avoid this with large caches. A GPU accepts it: while one group waits, the compute unit **switches to another group** that is ready. The switch costs nothing, because the registers of all groups stay in place.")
        Figure("Four groups share one compute unit. There is always one that can work.", 120) {
            for (g in 0..3) { text(8, 20 + g * 24, "group $g", Pal.white, 9f, At.Left); for (b in 0..3) { val s = 56 + g * 16 + b * 64; rect(s, 12 + g * 24, 15.5f, 16, Pal.green); if (s + 63 < 312) rect(s + 16, 17 + g * 24, 47, 6, Pal.dim) } }
            rect(60, 106, 9, 9, Pal.green); text(74, 110, "calculates", Pal.white, 9f, At.Left); rect(150, 106, 9, 9, Pal.dim); text(164, 110, "waits for memory", Pal.white, 9f, At.Left)
        }
        Practice("If a shader needs many registers, fewer groups fit into a compute unit at the same time. Then the trick stops working and the unit waits. Shorter shaders with fewer live variables can be faster for this reason alone.")
    }
    section("Texture Sampling Units and Rasterizers") {
        P("Some work is still done by fixed circuits. A **texture unit** calculates the address, reads four or more texels, decompresses them and filters, all with one instruction of the shader. In software this would be dozens of instructions. The **hardware rasterizer** tests blocks of pixels against the three edges at the same time.")
    }
}

private fun LazyListScope.l8Memory() {
    section("Video Memory (VRAM)") {
        P("**VRAM** holds textures, buffers and render targets. It is optimized for bandwidth: many bytes per second, over a wide connection of 128 to 512 bits. The delay for a single access is not better than that of normal memory.")
        val ref = floatState(0f)
        Figure("Approximate bandwidth in GB per second. PCIe is the bottleneck.", 132) {
            listOf(Triple("PCIe 4.0 x16", 32f, Pal.red), Triple("PCIe 5.0 x16", 64f, Pal.red), Triple("DDR5, 2 channels", 90f, Pal.orange), Triple("GDDR6, mid-range card", 450f, Pal.green), Triple("GDDR7, RTX 5090", 1792f, Pal.green)).forEachIndexed { i, (n, v, c) -> text(112, 17 + i * 24, n, Pal.white, 9f, At.Right); rect(118, 9 + i * 24, v / 1792 * 160, 16, c.copy(alpha = .7f)); text(122 + v / 1792 * 160, 17 + i * 24, "%.0f".format(v), c, 9f, At.Left) }
        }
        P("There are also integrated GPUs, in most laptops and all phones. They share the memory with the CPU. This saves copies, but both compete for the same bandwidth. Phones therefore often use **tile-based rendering**: the picture is divided into small tiles, each is finished in fast memory on the chip and written out only once.")
    }
    section("CPU-GPU Communication: PCIe and DMA") {
        P("A graphics card is connected through **PCIe** (PCI Express). The CPU can write directly into a part of the VRAM, but large amounts are moved with **DMA**, direct memory access: a copy engine on the GPU reads system memory by itself, while the CPU continues.")
        Figure("The way of a texture into video memory.", 140) {
            box(8, 12, 62, 32, "SSD", Pal.gray); box(100, 12, 84, 32, "system RAM\n(upload buffer)", Pal.orange, 9f); box(236, 12, 76, 32, "VRAM", Pal.green); arrow(71, 28, 98, 28, Pal.white); arrow(185, 28, 234, 28, Pal.yellow, 2.4f); text(210, 16, "PCIe", Pal.yellow, 9f)
            box(100, 90, 84, 32, "CPU", Pal.orange); box(236, 90, 76, 32, "GPU\ncopy engine", Pal.green, 9f); arrow(185, 106, 234, 106, Pal.white); text(210, 96, "command", Pal.gray, 8.5f); arrow(274, 89, 274, 46, Pal.yellow); arrow(142, 89, 142, 46, Pal.white); text(236, 68, "2. DMA copy", Pal.yellow, 9f); text(108, 68, "1. write", Pal.white, 9f)
        }
        Practice("Avoid reading data back from the GPU in the same frame. The CPU must wait until the GPU has finished everything before it. This can cost several milliseconds. If you need a result, ask for it now and read it two or three frames later.")
        P("**Resizable BAR** lets the CPU see the complete VRAM instead of a 256 MB window. **DirectStorage** loads compressed data from an SSD, and the GPU can decompress it.")
    }
}

private fun LazyListScope.l8Commands() {
    section("GPU Command Queues") {
        P("The CPU does not call the GPU like a function. It writes commands (set this shader, draw these triangles, copy this buffer) into a list in memory and tells the GPU that there is new work. The GPU reads the list from a **command queue**, at its own speed.")
        Figure("CPU and GPU work on different frames at the same time.", 118) {
            text(8, 24, "CPU", Pal.orange, 11f, At.Left); text(8, 62, "queue", Pal.gray, 11f, At.Left); text(8, 100, "GPU", Pal.green, 11f, At.Left)
            for (i in 0..3) box(50 + i * 62, 12, 58, 24, "frame ${i + 5}", Pal.orange, 9f); for (i in 0..2) box(112 + i * 62, 50, 58, 24, "frame ${i + 5}", Pal.gray, 9f, dashed = true); for (i in 0..3) box(50 + i * 62, 88, 58, 24, "frame ${i + 3}", Pal.green, 9f)
        }
        P("This keeps both processors busy. The price is delay: the picture you see was started two or three frames ago.")
        P("Modern GPUs have several queues that can run at the same time: **graphics**, **compute** and **copy**. A game can load textures with the copy queue without stopping the rendering.")
    }
    section("CPU-GPU Synchronization") {
        P("Because the GPU works later, a new problem appears. The CPU may not change or free a buffer that the GPU is still reading. A **fence** solves it: a counter in memory. The CPU puts the command \"set the fence to 7\" at the end of its work. As soon as the counter is 7, everything before it is finished.")
        val v = floatState(4f); val g = v.floatValue.roundToInt()
        TryIt("let the GPU continue. The CPU may reuse a buffer when the fence has passed its frame.")
        Figure("Three frames, three sets of buffers. This is the usual pattern.", 126) {
            for (i in 0..2) { val fr = i + 5; val free = g >= fr; box(12 + i * 102, 12, 92, 46, "buffers of\nframe $fr\n" + if (free) "free" else "used by the GPU", if (free) Pal.green else Pal.red, 9f) }
            text(160, 78, "fence value = $g", Pal.yellow, 13f, bold = true); text(160, 100, if (g >= 5) "The CPU can write frame 8 into the buffers of frame 5." else "The CPU must wait before it writes frame 8.", Pal.white, 10f)
        }
        LabeledSlider("GPU progress", v, 4f..7f, 2) { "%.0f".format(it) }
        Code("fence.cpp", """
            // Direct3D 12: wait until the GPU has finished a frame
            void waitForFrame(ID3D12CommandQueue* queue, ID3D12Fence* fence,
                              UINT64& nextValue, HANDLE event) {
                const UINT64 value = nextValue++;
                queue->Signal(fence, value);                 // executed by the GPU, later
                if (fence->GetCompletedValue() < value) {
                    fence->SetEventOnCompletion(value, event);
                    WaitForSingleObject(event, INFINITE);    // the CPU sleeps
                }
            }
        """)
        P("The GPU also needs order inside its own work. If a pass writes a texture and the next one reads it, a **barrier** makes sure that all writes are finished and visible. Older APIs did this automatically. In Direct3D 12 and Vulkan it is your task (Lesson 9).")
    }
}

private fun LazyListScope.l8Rays() {
    section("Hardware Ray Tracing Acceleration") {
        P("Ray tracing asks: what does this ray hit first? Testing every triangle would be impossible: a scene has millions of them. So the triangles are put into a tree of boxes, a **BVH** (bounding volume hierarchy). If a ray misses a box, everything inside is skipped.")
        val a = floatState(12f)
        TryIt("turn the ray. Only the yellow boxes are opened, only the triangles inside them are tested.")
        val boxes = listOf(listOf(90f, 20f, 60f, 50f), listOf(100f, 100f, 70f, 50f), listOf(200f, 30f, 60f, 45f), listOf(215f, 100f, 70f, 55f))
        fun hit(b: List<Float>, dx: Float, dy: Float, ox: Float, oy: Float): Boolean { val t1 = (b[0] - ox) / dx; val t2 = (b[0] + b[2] - ox) / dx; val u1 = (b[1] - oy) / dy; val u2 = (b[1] + b[3] - oy) / dy; val lo = maxOf(minOf(t1, t2), minOf(u1, u2)); val hi = minOf(maxOf(t1, t2), maxOf(u1, u2)); return hi >= maxOf(lo, 0f) }
        val an = rad(a.floatValue); val dx = kotlin.math.cos(an); val dy = kotlin.math.sin(an).let { if (kotlin.math.abs(it) < 1e-4f) 1e-4f else it }
        val hits = boxes.map { hit(it, dx, dy, 20f, 85f) }
        Figure("${hits.count { it } * 4} of 16 triangles must be tested, after ${1 + 2 + 4} box tests or fewer.", 170) {
            rect(82, 10, 98, 148, Pal.dim, 1f, dashed = true); rect(192, 20, 102, 143, Pal.dim, 1f, dashed = true)
            boxes.forEachIndexed { i, b -> rect(b[0], b[1], b[2], b[3], if (hits[i]) Pal.yellow else Pal.gray, 1.4f); for (k in 0..3) { val x = b[0] + 8 + (k % 2) * (b[2] / 2 - 4); val y = b[1] + 6 + (k / 2) * (b[3] / 2 - 2); poly(if (hits[i]) Pal.orange else Pal.dim, x, y + 14, x + 18, y + 14, x + 9, y) } }
            arrow(20, 85, 20 + dx * 285, 85 + dy * 285, Pal.green, 1.8f); circle(20, 85, 4, Pal.green)
        }
        LabeledSlider("Direction", a, -18f..18f) { "%.0f°".format(it) }
        P("Walking through the tree and testing boxes and triangles are fixed calculations that shader code does poorly, because every ray goes its own way. **Ray tracing units** do them in hardware. NVIDIA introduced them for consumers with the GeForce RTX 20 series in 2018, AMD followed in 2020 with the RX 6000 series.")
        P("The result of a hit is still calculated by a shader. When objects move, the tree must be updated, and this costs time in each frame.")
        Practice("Modern GPUs have a third kind of special unit: matrix units for neural networks (Tensor cores and similar). Games use them to improve images that were calculated with few rays or at a low resolution. See Lesson 10.")
    }
}
