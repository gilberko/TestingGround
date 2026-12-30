package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.graphics.Color

internal val lesson12 = Lesson(12, "Graphics System Architecture", "Windows, composition, drivers and screen capture", listOf(
    LessonTab("Windows and Surfaces") { l12Windows() },
    LessonTab("Composition") { l12Composition() },
    LessonTab("Displays") { l12Displays() },
    LessonTab("Drivers and WDDM") { l12Drivers() },
    LessonTab("Scheduling") { l12Scheduling() },
    LessonTab("GPU Memory") { l12Memory() },
    LessonTab("Screen Capture") { l12Capture() },
    LessonTab("Virtual Displays") { l12Virtual() },
    LessonTab("Summary") { summary(
        "Each window draws into its own **surface**. It does not draw onto the screen.",
        "The **Desktop Window Manager** (DWM) combines all surfaces into the desktop image. **Hardware overlays** can do a part of it without the GPU's 3D units.",
        "**DirectComposition** gives applications access to the same system: layers that move without redrawing.",
        "A display has **modes**: resolution, refresh rate, color format.",
        "The driver has two halves. The **user-mode driver** translates commands and shaders. The **kernel-mode driver** controls the hardware.",
        "**WDDM** is the driver model of Windows, and **dxgkrnl.sys** is its center in the kernel: scheduling and memory management.",
        "Each process has its own **GPU virtual address space**, as with normal memory.",
        "Capture has levels: **one window**, the **composed desktop**, or an application's **own rendering resources**. Desktop Duplication and Windows.Graphics.Capture are the modern interfaces.",
        "**Virtual displays** are monitors without hardware, and **GPU virtualization** shares one GPU among several systems.") }
))

/** A small window with a title bar, used by several figures. */
private fun Fig.win(x: Float, y: Float, w: Float, h: Float, title: String, c: Color, a: Float = 1f) { rect(x, y, w, h, Color(0xFF1B2733).copy(alpha = a)); rect(x, y, w, 10, c.copy(alpha = a)); rect(x, y, w, h, c, 1f); text(x + 4, y + 5.2f, title, Color(0xFF10151A), 7.5f, At.Left, bold = true); circle(x + w - 6, y + 5, 2, Color(0xFF10151A)) }

private fun LazyListScope.l12Windows() {
    section("Window Management") {
        P("Several programs share one screen. The **window manager** stores for each window its position, size, order (z-order), and state. It decides which window gets the keyboard and the mouse, and it tells programs when they must draw. In Windows this is the USER part of Win32 with functions such as CreateWindow and SetWindowPos.")
        P("Window management does not say what a window **looks like** inside. This is the task of the graphics APIs of Lesson 9.")
    }
    section("Window Surfaces") {
        P("In early Windows versions, all programs drew into the same memory: the screen. Each program was allowed to draw only in its visible region. If you moved a window away, the program below had to redraw the uncovered area. If it was busy, you saw remains of the old window.")
        P("Today each window has its own **surface**, a texture that contains the complete window, even if it is covered.")
        Figure("Left: one shared screen memory. Right: one surface per window, combined later.", 168) {
            rect(8, 22, 128, 92, Color(0xFF22384A)); win(18f, 32f, 74f, 50f, "editor", Pal.blue); win(56f, 56f, 72f, 50f, "browser", Pal.orange); text(72, 12, "before", Pal.gray); text(72, 126, "covered pixels do not exist", Pal.red, 9f)
            win(158f, 22f, 66f, 44f, "editor", Pal.blue); win(158f, 76f, 66f, 44f, "browser", Pal.orange); arrow(226, 44, 246, 62); arrow(226, 98, 246, 80); rect(248, 38, 66, 64, Color(0xFF22384A)); win(252f, 44f, 40f, 28f, "", Pal.blue); win(270f, 62f, 40f, 32f, "", Pal.orange); text(190, 12, "surfaces", Pal.gray); text(281, 28, "desktop", Pal.gray); text(230, 134, "complete, can be moved freely", Pal.green, 9f)
        }
        Practice("This is why a hanging program can still be moved today. Its last picture is in its surface. Windows even replaces it with a pale copy, the \"ghost window\".")
    }
    section("From the Application to the Display") {
        Figure("The whole way of one frame.", 152) {
            for (i in 0..2) { box(8, 10 + i * 34, 62, 26, listOf("game", "browser", "editor")[i], Pal.green, 9.5f); box(92, 10 + i * 34, 62, 26, "surface", Pal.blue, 9.5f); arrow(71, 23 + i * 34, 90, 23 + i * 34, Pal.white, 1.2f); arrow(155, 23 + i * 34, 178, 50 + i * 7, Pal.white, 1.2f) }
            box(180, 36, 56, 42, "DWM\ncombines", Pal.orange, 9.5f); box(258, 36, 54, 42, "scan-out\nto display", Pal.purple, 9f); arrow(237, 57, 256, 57); text(39, 122, "1. draw", Pal.gray, 9f); text(123, 122, "2. Present", Pal.gray, 9f); text(208, 122, "3. compose", Pal.gray, 9f); text(285, 122, "4. VSync", Pal.gray, 9f); text(160, 142, "steps 1, 3 use the GPU; step 4 is done by the display controller", Pal.gray, 8.6f)
        }
    }
}

private fun LazyListScope.l12Composition() {
    section("Desktop Composition and the DWM") {
        P("The **Desktop Window Manager** (DWM, process dwm.exe) came with Windows Vista. For each frame it takes the surfaces of all visible windows as textures and draws them with Direct3D into one image: position, rounded corners, shadows, transparency, animations. Since Windows 8, it cannot be switched off.")
        val m = floatState(0f)
        TryIt("pull the desktop apart. DWM draws these layers from back to front.")
        Figure("The desktop as a stack of textures.", 190) {
            val k = m.floatValue; fun layer(i: Int, b: Fig.(Float, Float) -> Unit) { val x = 56f + (i - 1.5f) * 44 * k; val y = 22f + (1.5f - i) * 26 * k; if (k > .02f) rect(x, y, 208, 128, Pal.gray, .8f, dashed = true); b(x, y) }
            layer(0) { x, y -> gradient(x, y, 208, 128, Color(0xFF1D3B5A), Color(0xFF3A2450)); if (k > .6f) text(x + 6, y + 121, "wallpaper", Pal.white, 8f, At.Left) }
            layer(1) { x, y -> win(x + 16, y + 16, 100f, 66f, "editor", Pal.blue); for (l in 0..4) line(x + 22, y + 36 + l * 8, x + 60 + hash(l, 2) * 44, y + 36 + l * 8, Pal.gray, 1.5f) }
            layer(2) { x, y -> rect(x + 82, y + 44, 104, 70, Color.Black.copy(alpha = .4f)); win(x + 78, y + 40, 104f, 70f, "player", Pal.orange); gradient(x + 82, y + 54, 96, 52, Pal.red, Pal.purple) }
            layer(3) { x, y -> rect(x, y + 116, 208, 12, Pal.green.copy(alpha = .35f)); for (l in 0..4) rect(x + 76 + l * 12, y + 118, 8, 8, Pal.white.copy(alpha = .8f)); if (k > .6f) text(x + 204, y + 108, "taskbar", Pal.white, 8f, At.Right) }
        }
        LabeledSlider("Pull apart", m, 0f..1f)
        Bullets("**Advantage**: no tearing, live previews, smooth animations, scaling of old programs.", "**Price**: a little GPU time and memory, and normally up to one additional frame of delay.")
    }
    section("Hardware Overlays") {
        P("A display controller can often read **several** surfaces at the same time and combine them during scan-out. These are **hardware overlays**, on modern systems **multiplane overlays** (MPO). The surface is shown directly, without a copy by DWM. This saves energy, for example when you watch a video on a laptop.")
        Figure("With an overlay, the video does not go through the composition.", 122) { box(10, 12, 80, 30, "other windows", Pal.blue, 9.5f); box(10, 76, 80, 30, "video", Pal.red); box(124, 12, 70, 30, "DWM", Pal.orange); box(228, 34, 82, 48, "display\ncontroller\n2 planes", Pal.purple, 9.5f); arrow(91, 27, 122, 27); arrow(195, 27, 226, 48); arrow(91, 91, 226, 68, Pal.green, 2f); text(160, 98, "directly", Pal.green, 9.5f) }
        P("For the same reason, a game in a borderless window can be as fast as in classic full-screen mode. If its swap chain uses the **flip model** and covers the screen, DWM steps aside, and the game's buffer is shown directly. This is called **independent flip**.")
        History("The idea is old. In the 1990s, video overlays mixed a film into the picture using a **color key**: wherever the screen contained a certain color, for example magenta, the hardware showed the film. Screenshots then contained only a magenta rectangle.")
    }
    section("DirectComposition") {
        P("**DirectComposition** (Windows 8) gives applications access to the composition engine. The application builds a tree of **visuals**. Each visual has content, a position, transparency and effects. Moving a visual does not require a redraw of the content. DWM simply draws the texture at another place.")
        Code("dcomp.cpp", """
            // Puts a swap chain into a window as a visual and slides it in
            HRESULT show(IDCompositionDevice* dev, HWND window, IDXGISwapChain1* content,
                         ComPtr<IDCompositionTarget>& target) {
                ComPtr<IDCompositionVisual> visual;
                ComPtr<IDCompositionAnimation> slide;
                HRESULT hr = dev->CreateTargetForHwnd(window, TRUE, &target);
                if (SUCCEEDED(hr)) hr = dev->CreateVisual(&visual);
                if (SUCCEEDED(hr)) hr = dev->CreateAnimation(&slide);
                if (FAILED(hr)) return hr;

                slide->AddCubic(0.0, -300.0f, 600.0f, 0.0f, 0.0f);  // x(t) = -300 + 600 t
                slide->End(0.5, 0.0f);                              // stop after 0.5 s
                visual->SetContent(content);
                visual->SetOffsetX(slide.Get());                    // runs inside of DWM
                target->SetRoot(visual.Get());
                return dev->Commit();                               // everything at once
            }
        """)
        P("The animation continues smoothly even if the thread of the application is busy. Browsers, WinUI and many modern programs are based on this principle.")
    }
}

private fun LazyListScope.l12Displays() {
    section("Display Adapters and Monitors") {
        P("A **display adapter** is the graphics card, or the graphics part of the processor. A **monitor** is connected to one of its outputs. Many laptops have two adapters: an integrated GPU, which is connected to the internal display, and a faster one for games, whose finished pictures are copied to the first one.")
        P("When you connect a monitor, it sends a small block of data, the **EDID**: manufacturer, size, color range and supported timings. The system builds the list of modes from it.")
        Figure("One system, two adapters, three monitors.", 138) { box(10, 20, 92, 34, "integrated GPU", Pal.green, 9.5f); box(10, 88, 92, 34, "graphics card", Pal.orange, 9.5f); listOf("laptop display\n60 Hz", "monitor 1\n2560 x 1440, 165 Hz", "monitor 2\n3840 x 2160, 60 Hz").forEachIndexed { i, n -> box(188, 8 + i * 44, 122, 34, n, Pal.blue, 9f) }; line(103, 37, 187, 25, Pal.white, 1.4f); line(103, 100, 187, 69, Pal.white, 1.4f); line(103, 108, 187, 113, Pal.white, 1.4f); arrow(56, 87, 56, 56, Pal.yellow, 1.4f); text(62, 72, "finished frames", Pal.yellow, 8.5f, At.Left) }
    }
    section("Display Modes") {
        P("A **display mode** is a combination of resolution, refresh rate and pixel format. The cable must transport all this data, and that limits what is possible:")
        val hz = floatState(144f); val r = intState(2); val res = listOf(1920 to 1080, 2560 to 1440, 3840 to 2160)[r.intValue]; val g = res.first * res.second * hz.floatValue * 24 / 1e9f
        TryIt("choose a mode.")
        Choice(r, "1080p", "1440p", "4K")
        Figure("${res.first} x ${res.second} at ${"%.0f".format(hz.floatValue)} Hz with 8 bits per channel: about ${"%.1f".format(java.util.Locale.US, g)} Gbit/s, plus some overhead.", 100) { listOf("HDMI 2.0" to 14.4f, "DisplayPort 1.4" to 25.9f, "HDMI 2.1" to 42.6f, "DP 2.1 (UHBR20)" to 77.4f).forEachIndexed { i, (n, v) -> text(100, 14 + i * 22, n, Pal.white, 9f, At.Right); rect(106, 7 + i * 22, v * 2.5f, 13, Pal.dim); rect(106, 7 + i * 22, minOf(g, v) * 2.5f, 13, if (g <= v) Pal.green else Pal.red); text(110 + v * 2.5f, 14 + i * 22, if (g <= v) "ok" else "no", if (g <= v) Pal.green else Pal.red, 8.5f, At.Left) } }
        LabeledSlider("Refresh rate", hz, 60f..240f) { "%.0f Hz".format(it) }
        P("If the cable is too slow, there are three ways: a lower refresh rate, less color information (chroma subsampling), or **DSC**, a visually almost lossless compression.")
        Code("modes.cpp", """
            #include <windows.h>
            #include <cstdio>
            #pragma comment(lib, "user32.lib")

            int main() {                       // lists the modes of the main display
                DEVMODEW m = {};
                m.dmSize = sizeof(m);
                for (DWORD i = 0; EnumDisplaySettingsW(nullptr, i, &m); ++i)
                    wprintf(L"%lu x %lu, %lu Hz, %lu bits\n", m.dmPelsWidth, m.dmPelsHeight,
                            m.dmDisplayFrequency, m.dmBitsPerPel);
            }
        """)
    }
}

private fun LazyListScope.l12Drivers() {
    section("Graphics Drivers") {
        P("A **graphics driver** translates the general commands of an API into the language of one GPU. It is one of the most complex drivers of a system, because it contains a complete optimizing compiler for shaders. It is split into two halves:")
        Table(listOf(1f, 1.4f, 1.4f), listOf("", "User-mode driver (UMD)", "Kernel-mode driver (KMD)"), listOf("Form", "DLL in the process of the application", "Part of the operating system kernel (.sys)"), listOf("Task", "Compile shaders, build command buffers", "Memory, interrupts, power, display modes"), listOf("Called", "Thousands of times per frame", "Rarely, with whole packets"), listOf("After an error", "One program stops", "Blue screen, or a reset of the driver"))
        P("The reason for the split is safety and speed. As much code as possible runs in user mode, where an error damages only one program, and where no expensive change into the kernel is necessary.")
    }
    section("WDDM and dxgkrnl.sys") {
        P("**WDDM**, the Windows Display Driver Model, defines how these parts work together. It came with Windows Vista. In the kernel, Microsoft's **dxgkrnl.sys** (DirectX graphics kernel) is the center. It contains the scheduler and the memory manager. The kernel driver of the manufacturer, for example nvlddmkm.sys or amdkmdag.sys, only answers its requests.")
        Figure("The simplified Windows graphics stack.", 330) {
            fun l(y: Float, h: Float, x: Float, w: Float, a: String, b: String, c: Color) { rect(x, y, w, h, c.copy(alpha = .15f), r = 4f); rect(x, y, w, h, c, 1.2f, 4f); text(x + w / 2, y + h / 2 - (if (b.isEmpty()) 0 else 6), a, c, 10.5f, bold = true); if (b.isNotEmpty()) text(x + w / 2, y + h / 2 + 7, b, Pal.white, 8.4f) }
            l(6f, 28f, 10f, 180f, "Application", "", Pal.green); l(6f, 28f, 210f, 100f, "dwm.exe", "", Pal.green)
            l(46f, 34f, 10f, 300f, "Direct3D runtime, DXGI", "d3d11.dll, d3d12.dll, dxgi.dll", Pal.blue); l(92f, 34f, 10f, 300f, "User-mode driver", "from the GPU maker: shader compiler, command buffers", Pal.orange)
            line(4, 138, 316, 138, Pal.red, 1.2f, true); text(312, 131, "user mode", Pal.gray, 8.5f, At.Right); text(312, 146, "kernel mode", Pal.gray, 8.5f, At.Right)
            rect(10, 154, 300, 76, Pal.red.copy(alpha = .1f), r = 4f); rect(10, 154, 300, 76, Pal.red, 1.4f, 4f); text(160, 165, "dxgkrnl.sys (Microsoft)", Pal.red, 11f, bold = true); listOf("GPU scheduler", "video memory\nmanager", "display modes,\nPresent").forEachIndexed { i, n -> box(18 + i * 97, 178, 90, 44, n, Pal.red, 9.5f) }
            l(242f, 34f, 10f, 300f, "Kernel-mode driver", "from the GPU maker: registers, interrupts, page tables", Pal.orange); l(288f, 34f, 10f, 300f, "GPU and display outputs", "", Pal.purple)
            for ((x, y) in listOf(100f to 35f, 260f to 35f, 160f to 81f, 160f to 127f, 160f to 231f, 160f to 277f)) arrow(x, y, x, y + if (y == 127f) 25 else 10, Pal.white, 1.3f)
        }
        P("The version of WDDM grows with Windows. WDDM 1.0 came with Vista, 2.0 with Windows 10 and its virtual GPU memory, and 3.x with Windows 11. As of December 2026, 3.2 is the version that we could confirm for Windows 11 24H2. The tool dxdiag shows it as \"driver model\".")
        Practice("**TDR** (timeout detection and recovery): if the GPU does not react for about two seconds, Windows resets it. The screen becomes black for a moment, and the desktop returns. Programs receive the error \"device removed\" and must create all their resources again.")
        History("Before Vista, a large part of the driver ran in the kernel, and full-screen games owned the graphics card alone. An error in the driver often meant a blue screen. Linux has a similar split today: Mesa in user mode, and DRM/KMS with drivers such as amdgpu in the kernel.")
    }
}

private fun LazyListScope.l12Scheduling() {
    section("GPU Scheduling") {
        P("The game, the browser, the video player and DWM all want to use the same GPU. **GPU scheduling** decides whose commands run next. Each process has one or more **contexts** with a queue. The scheduler selects by priority. DWM has a high priority, so the desktop stays smooth.")
        Figure("Three queues share the 3D engine. The video decoder works at the same time.", 156) {
            listOf("game" to Pal.green, "browser" to Pal.blue, "DWM" to Pal.orange).forEachIndexed { i, (n, c) -> text(50, 20 + i * 24, n, c, 10f, At.Right); for (k in 0..(2 - i)) box(56 + k * 24, 11 + i * 24, 21, 18, "", c) }
            box(144, 24, 64, 36, "scheduler", Pal.red, 9.5f); arrow(130, 42, 142, 42); arrow(209, 42, 226, 42); box(228, 24, 84, 36, "3D engine", Pal.purple)
            text(50, 104, "3D", Pal.white, 10f, At.Right); listOf(46f to Pal.green, 14f to Pal.orange, 50f to Pal.green, 26f to Pal.blue, 14f to Pal.orange, 60f to Pal.green, 14f to Pal.orange, 28f to Pal.blue).fold(56f) { x, (w, c) -> rect(x, 94, w - 1.5f, 20, c.copy(alpha = .75f)); x + w }; text(50, 130, "video", Pal.white, 10f, At.Right); for (k in 0..4) rect(56 + k * 51, 122, 30, 16, Pal.cyan.copy(alpha = .6f)); text(312, 149, "time", Pal.gray, 8.5f, At.Right)
        }
        P("A GPU has several **engines** that work at the same time: 3D, compute, copy, video decoding and encoding. The Task Manager shows them separately.")
        P("Interrupting running work is called **preemption**. On a GPU this is harder than on a CPU, because thousands of threads have registers that must be saved. Modern GPUs can interrupt within a draw call, older ones only between two calls.")
    }
    section("Hardware-Accelerated GPU Scheduling") {
        P("Traditionally, a thread on the **CPU** prepared the next packets for the GPU. Applications collected work for a whole frame to keep the overhead small, and that increased the delay. Windows 10 version 2004 (WDDM 2.7) introduced **hardware-accelerated GPU scheduling**. A special processor on the GPU does most of this work. Windows still decides about the priorities.")
        Practice("The option is in the graphics settings of Windows. Do not expect a miracle: Microsoft described the first version as a modernization of the foundation, which should normally not be noticeable. Some features, such as frame generation in DLSS, need it.")
    }
}

private fun LazyListScope.l12Memory() {
    section("GPU Memory Management") {
        P("All programs together may want more video memory than exists. The **video memory manager** in dxgkrnl.sys distributes it. Each process gets a **budget**. If memory becomes short, resources that are not used now are moved to system memory (**eviction**) and brought back later. If this happens in every frame, the game stutters.")
        val u = floatState(10f)
        TryIt("let the game use more memory on a card with 12 GB.")
        val g = u.floatValue; val sum = g + 2.5f; val over = maxOf(0f, sum - 12)
        Figure(if (over > 0) "${"%.1f".format(java.util.Locale.US, over)} GB must live in system memory and are read over the slow PCIe connection." else "Everything fits into the video memory.", 112) { rect(20, 24, 216, 28, Pal.dim); rect(20, 24, 45, 28, Pal.orange); val w = minOf(g * 18, 216f - 45); rect(65, 24, w, 28, Pal.green); rect(20, 24, 216, 28, Pal.white, 1.4f); text(42, 38, "others", Color(0xFF10151A), 9f); text(65 + w / 2, 38, "game", Color(0xFF10151A), 10f); text(20, 14, "video memory: 12 GB", Pal.white, 9.5f, At.Left); text(20, 72, "system memory", Pal.white, 9.5f, At.Left); rect(20, 82, 280, 22, Pal.gray, 1f); if (over > 0) rect(20, 82, over * 18, 22, Pal.red) }
        LabeledSlider("Game", u, 2f..16f) { "%.1f GB".format(java.util.Locale.US, it) }
    }
    section("GPU Virtual Memory") {
        P("As on the CPU, programs do not see physical addresses. Since WDDM 2.0 (Windows 10), each process has its own **GPU virtual address space**. **Page tables** translate each virtual address to a place in VRAM or in system memory.")
        Figure("Two processes use the same virtual address, but different physical memory.", 158) {
            for (p in 0..1) { val x = if (p == 0) 12 else 236; text(x + 36, 12, "process ${'A' + p}", if (p == 0) Pal.green else Pal.blue, 10f, bold = true); for (i in 0..3) box(x, 22 + i * 24, 72, 21, "0x${i}0000", if (i < 3) (if (p == 0) Pal.green else Pal.blue) else Pal.gray, 9f, dashed = i == 3) }
            text(160, 12, "memory", Pal.white, 10f, bold = true); for (i in 0..5) { val own = listOf(1, 0, 0, 1, 0, 1)[i]; box(130, 22 + i * 19, 60, 17, if (i == 5) "RAM" else "VRAM", if (own == 0) Pal.green else Pal.blue, 8.5f) }
            for ((a, b) in listOf(0 to 2, 1 to 1, 2 to 4)) arrow(85, 32 + a * 24, 129, 30 + b * 19, Pal.green, 1.1f); for ((a, b) in listOf(0 to 0, 1 to 3, 2 to 5)) arrow(235, 32 + a * 24, 191, 30 + b * 19, Pal.blue, 1.1f); text(48, 132, "dashed: not mapped", Pal.gray, 8.5f); text(160, 148, "an access to unmapped memory is an error of this process only", Pal.gray, 8.8f)
        }
        Bullets("**Protection**: a program cannot read the textures of another one.", "**Simplicity**: a resource keeps its address, even when it is moved.", "**Sparse resources**: a huge texture can exist virtually, while only the visible parts have memory.", "**Sharing**: DWM can read the surface of your window, because the system maps the same memory into both processes.")
    }
}

private fun LazyListScope.l12Capture() {
    section("Three Levels of Capture") {
        P("\"Take a picture of the screen\" can mean three different things. The difference is **where** on the way from the program to the monitor you take the image.")
        val m = intState(1)
        Choice(m, "One window", "Desktop", "Resources")
        Figure(listOf("**One window**: its surface before the composition. Complete, even if other windows cover it.", "**The composed desktop**: the result of DWM. You get exactly what the user sees, including all other windows.", "**Rendering resources**: textures, buffers and draw calls inside the process. Only for the program itself, or a debugger that is loaded into it.")[m.intValue], 150) {
            val s = m.intValue; box(6, 40, 84, 56, "application\ntextures, depth,\ndraw calls", if (s == 2) Pal.yellow else Pal.gray, 9f); box(112, 40, 62, 56, "window\nsurface", if (s == 0) Pal.yellow else Pal.gray, 9.5f); box(196, 40, 52, 56, "DWM\nresult", if (s == 1) Pal.yellow else Pal.gray, 9.5f); box(270, 40, 44, 56, "display", Pal.gray, 9f); for (x in listOf(91, 175, 249)) arrow(x, 68, x + 19, 68, Pal.white, 1.2f)
            val x = listOf(143, 222, 48)[s]; arrow(x, 98, x, 120, Pal.yellow, 2f); text(x.coerceIn(70, 250), 132, listOf("Windows.Graphics.Capture, PrintWindow", "Desktop Duplication, BitBlt", "PIX, RenderDoc, own code")[s], Pal.yellow, 9.5f)
        }
        Table(listOf(1.15f, 1.25f, 1.25f, 1.25f), listOf("", "BitBlt", "Desktop Duplication", "Graphics Capture"), listOf("Since", "Windows 1.0", "Windows 8", "Windows 10"), listOf("Source", "Screen or window DC", "One monitor", "Window or monitor"), listOf("Result in", "System memory", "GPU texture", "GPU texture"), listOf("Speed", "Slow", "Fast", "Fast"), listOf("Consent", "No", "No", "Picker and border by default"), listOf("Typical use", "Simple screenshots", "Remote control", "Recording, streaming"))
    }
    section("Capture with BitBlt") {
        P("The classic way uses GDI (Lesson 9): get the device context of the screen, and copy it into a bitmap with **BitBlt**. It is short and works everywhere. But the image goes from the GPU into system memory, and that costs time. Windows drawn with overlays or modern swap chains can be black when you read their window DC.")
        Code("bitblt.cpp", """
            #include <windows.h>
            #pragma comment(lib, "user32.lib")
            #pragma comment(lib, "gdi32.lib")

            // Copies the main display. The caller must call DeleteObject.
            HBITMAP captureScreen() {
                int w = GetSystemMetrics(SM_CXSCREEN);
                int h = GetSystemMetrics(SM_CYSCREEN);

                HDC     screen = GetDC(nullptr);              // DC of the whole screen
                HDC     memory = CreateCompatibleDC(screen);
                HBITMAP bitmap = CreateCompatibleBitmap(screen, w, h);
                HGDIOBJ old    = SelectObject(memory, bitmap);

                BOOL ok = BitBlt(memory, 0, 0, w, h, screen, 0, 0, SRCCOPY | CAPTUREBLT);

                SelectObject(memory, old);
                DeleteDC(memory);
                ReleaseDC(nullptr, screen);
                if (!ok) { DeleteObject(bitmap); bitmap = nullptr; }
                return bitmap;
            }
        """)
    }
    section("DXGI Desktop Duplication") {
        P("**Desktop Duplication** delivers the finished desktop of one monitor as a GPU texture, each time something has changed. It also reports which rectangles are new or have moved, and the mouse pointer separately. That is ideal for remote control, because only the changes must be sent.")
        Code("duplication.cpp", """
            // One step of a capture loop
            HRESULT nextFrame(IDXGIOutputDuplication* dup, ID3D11DeviceContext* ctx,
                              ID3D11Texture2D* copy) {
                DXGI_OUTDUPL_FRAME_INFO info;
                ComPtr<IDXGIResource> resource;
                HRESULT hr = dup->AcquireNextFrame(16, &info, &resource);
                if (hr == DXGI_ERROR_WAIT_TIMEOUT) return S_FALSE;   // nothing has changed
                if (FAILED(hr)) return hr;     // ACCESS_LOST: create the duplication again

                ComPtr<ID3D11Texture2D> desktop;
                hr = resource.As(&desktop);
                if (SUCCEEDED(hr)) ctx->CopyResource(copy, desktop.Get());
                dup->ReleaseFrame();
                return hr;
            }
        """)
        P("The error DXGI_ERROR_ACCESS_LOST is normal. It appears when the display mode changes, when a full-screen program starts, or when Windows shows the secure desktop for a password or an administrator question.")
    }
    section("Windows Graphics Capture") {
        P("**Windows.Graphics.Capture** is the modern interface. It can capture one window, even a covered one, or a monitor. By default the user selects the target in a system dialog, and a colored border shows what is being captured. This makes it a good choice for normal applications. Desktop programs can also create the capture item directly from a window handle.")
        Practice("Programs can protect their windows. SetWindowDisplayAffinity with **WDA_EXCLUDEFROMCAPTURE** (Windows 10 version 2004) removes a window from captures, and with WDA_MONITOR it appears black. Password managers use this. It is a courtesy of the system and not a complete protection: a camera in front of the screen still works. Films use encrypted surfaces, whose content does not leave the protected path.")
        Practice("Screens contain private information. Tell users clearly when you record, and store no more than you need.")
    }
    section("Accessing Rendering Resources") {
        P("Capture gives you only finished pixels. To see depth buffers, meshes, shaders or single draw calls, you must be **inside** the process. Graphics debuggers do this: **PIX** and **RenderDoc** put themselves between application and API, record all calls of one frame, and replay them step by step. This is the best tool to learn how a renderer works. Use it with your own programs: games with anti-cheat systems treat such access as an attack.")
    }
}

private fun LazyListScope.l12Virtual() {
    section("Virtual Displays") {
        P("A **virtual display** is a monitor without hardware. For Windows it looks real: it has modes, you can move windows onto it, and DWM composes an image for it. The image simply goes somewhere else: over the network, into a USB adapter, or into a VR headset.")
        P("In Windows, such monitors are created with an **indirect display driver** (IDD). It runs completely in user mode, and the class extension **IddCx** does the difficult part. The driver reports a monitor, and receives finished frames through a swap chain.")
        Figure("A tablet as a second monitor.", 100) { listOf("DWM" to Pal.orange, "indirect\ndisplay driver" to Pal.green, "encode,\nsend" to Pal.blue, "tablet" to Pal.purple).forEachIndexed { i, (n, c) -> box(8 + i * 79, 26, 66, 40, n, c, 9.5f); if (i < 3) arrow(75 + i * 79, 46, 86 + i * 79, 46) }; text(160, 86, "The driver receives images. It draws nothing itself.", Pal.gray, 9.5f) }
        Practice("Remote desktop, wireless displays, USB display adapters and servers without a monitor use this principle. A virtual display is different from **capture**: capture copies an existing screen, a virtual display is an additional one.")
    }
    section("GPU Virtualization") {
        P("A virtual machine has no real GPU. For a long time it got only a simple simulated graphics card, and everything was calculated by the CPU. **GPU virtualization** gives it a real one:")
        Table(listOf(1.2f, 1.7f, 1.4f), listOf("Method", "How it works", "Properties"), listOf("Emulation", "Software imitates a simple card", "Runs everywhere, slow"), listOf("GPU-PV (para-virtual)", "The guest sends its commands to the driver of the host", "Flexible, several guests; WSL 2 uses it"), listOf("Partitioning (SR-IOV)", "The hardware divides itself into several virtual GPUs", "Good isolation, special hardware"), listOf("Pass-through", "One guest gets the whole card", "Almost full speed, not shared"))
        Figure("Paravirtualization: the kernel part of the guest forwards requests to the host.", 160) {
            rect(8, 8, 140, 88, Pal.blue, 1.2f, 5f); text(78, 19, "guest", Pal.blue, 11f, bold = true); box(16, 30, 124, 24, "application, API, UMD", Pal.green, 9.5f); box(16, 64, 124, 24, "virtual GPU driver", Pal.blue, 9.5f); rect(172, 8, 140, 88, Pal.orange, 1.2f, 5f); text(242, 19, "host", Pal.orange, 11f, bold = true); box(180, 30, 124, 24, "own applications", Pal.green, 9.5f); box(180, 64, 124, 24, "dxgkrnl.sys, KMD", Pal.red, 9.5f); arrow(141, 76, 178, 76, Pal.yellow, 2f); text(160, 106, "requests over a fast channel", Pal.yellow, 9f); box(172, 122, 140, 26, "GPU", Pal.purple, 12f); arrow(242, 97, 242, 120)
        }
        P("Cloud gaming, virtual workplaces and AI in Linux on a Windows PC are the typical uses.")
    }
    section("The End of the Course") {
        P("You have followed the way of an image completely. A program calculates vertices with matrices (Lessons 4 and 5). The GPU turns them into pixels (Lessons 6 and 8), with light and textures (Lessons 7 and 10). An API and a driver connect both (Lesson 9). The result goes into a surface, DWM combines all surfaces, and a scan-out sends the framebuffer to the display. There it becomes what Lesson 1 began with: pixels.")
        P("Good next steps: write the software rasterizer of Lesson 6 in C++, draw a triangle with Direct3D 11, and look at a frame of your own program with RenderDoc or PIX.")
    }
}
