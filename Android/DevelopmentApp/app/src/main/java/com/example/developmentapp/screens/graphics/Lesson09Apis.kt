package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.lazy.LazyListScope

internal val lesson09 = Lesson(9, "Graphics APIs", "GDI, Direct2D, Direct3D, OpenGL, Vulkan and Metal", listOf(
    LessonTab("What Is an API?") { l9What() },
    LessonTab("GDI") { l9Gdi() },
    LessonTab("Direct2D") { l9D2d() },
    LessonTab("DirectX") { l9DirectX() },
    LessonTab("Direct3D") { l9D3d() },
    LessonTab("OpenGL, Vulkan, Metal") { l9Others() },
    LessonTab("Resources") { l9Resources() },
    LessonTab("Shaders") { l9Shaders() },
    LessonTab("Old vs Explicit") { l9Explicit() },
    LessonTab("Summary") { summary(
        "A **graphics API** is a common interface to different graphics hardware. The runtime checks and forwards calls, the driver translates them for one GPU.",
        "**GDI** is the classic 2D interface of Windows. **Direct2D** and **DirectWrite** are its GPU-based successors for shapes and text.",
        "**DirectX** is a family of technologies. **Direct3D** is the member that renders 3D graphics.",
        "**DXGI** manages adapters, outputs and swap chains for all Direct3D versions.",
        "A **device** creates resources. A **context** or **command list** records work. A **swap chain** shows the images.",
        "**HLSL** is the shader language of Direct3D, **GLSL** that of OpenGL and traditionally Vulkan.",
        "Direct3D 11 and OpenGL do memory, synchronization and state checks for you. Direct3D 12, Vulkan and Metal are **explicit**: more control, more code, less CPU time per draw call.",
        "For a normal application use Direct2D, Direct3D 11 or an engine. Explicit APIs are worth it for engines and very large scenes.") }
))

private fun LazyListScope.l9What() {
    section("Why We Need Graphics APIs") {
        P("Each GPU has its own registers, command formats and shader instructions. They change with every generation. No application can support them all. A **graphics API** (application programming interface) defines common functions, such as \"create a texture\" and \"draw 300 vertices\". The manufacturer of the GPU delivers a **driver** that translates them.")
        Figure("From the application to the hardware.", 262) {
            listOf(Triple("Application", "game, browser, CAD", Pal.green), Triple("Graphics API", "the functions: Direct3D, Vulkan, OpenGL ...", Pal.blue), Triple("Runtime", "checks parameters, common code (d3d11.dll, vulkan-1.dll)", Pal.blue), Triple("User-mode driver", "from the GPU maker: compiles shaders, builds commands", Pal.orange), Triple("Kernel-mode driver + operating system", "memory, scheduling, access to the hardware", Pal.red), Triple("GPU", "executes the commands", Pal.purple)).forEachIndexed { i, (n, t, c) -> val y = 6 + i * 42; rect(40, y, 240, 31, c.copy(alpha = .15f), r = 4f); rect(40, y, 240, 31, c, 1.2f, 4f); text(160, y + 10, n, c, 11f, bold = true); text(160, y + 22.5f, t, Pal.white, 8.6f); if (i < 5) arrow(160, y + 32, 160, y + 41, Pal.white, 1.3f) }
            line(6, 170, 314, 170, Pal.red, 1f, true); text(22, 160, "user\nmode", Pal.gray, 8f); text(22, 184, "kernel\nmode", Pal.gray, 8f)
        }
        P("Note the dashed line. Most of the work happens in **user mode**, in the process of the application. Changing to kernel mode is expensive, so commands are collected and sent together. Lesson 12 looks at the lower half.")
    }
    section("Software and Hardware Rendering") {
        P("**Software rendering** calculates all pixels on the CPU and copies the finished image to the screen. It works everywhere, always gives the same result and is easy to debug. It is slow for large images and 3D.")
        P("**Hardware-accelerated rendering** lets the GPU do the work. The CPU only describes it.")
        Table(listOf(1f, 1.3f, 1.4f), listOf("", "Software", "Hardware"), listOf("Runs on", "CPU", "GPU"), listOf("Speed", "Good for small 2D work", "Necessary for 3D, video, large screens"), listOf("Result", "Exactly the same everywhere", "Tiny differences between GPUs"), listOf("Examples", "GDI (mostly), WARP, film renderers", "Direct3D, Vulkan, Direct2D"))
        Practice("Windows contains **WARP**, a complete Direct3D implementation for the CPU. It is used when there is no graphics driver, for example in virtual machines, and it is useful for automatic tests.")
    }
}

private fun LazyListScope.l9Gdi() {
    section("Windows GDI") {
        P("**GDI**, the Graphics Device Interface, has been part of Windows since version 1.0 (1985). It draws lines, rectangles, text and bitmaps. Its idea was revolutionary then: the same code draws on every screen and every printer.")
        P("The central object is the **device context** (HDC). It represents a drawing surface and remembers the current settings: pen, brush, font and text color. You select an object into the context and then draw.")
        Code("gdi.cpp", """
            // Called for WM_PAINT: Windows says that a part must be drawn
            void onPaint(HWND window) {
                PAINTSTRUCT ps;
                HDC dc = BeginPaint(window, &ps);

                HBRUSH brush = CreateSolidBrush(RGB(30, 120, 220));
                HPEN   pen   = CreatePen(PS_SOLID, 3, RGB(255, 255, 255));
                HGDIOBJ oldBrush = SelectObject(dc, brush);
                HGDIOBJ oldPen   = SelectObject(dc, pen);

                Rectangle(dc, 40, 40, 240, 140);          // filled and outlined, no AA
                SetBkMode(dc, TRANSPARENT);
                SetTextColor(dc, RGB(255, 255, 255));
                TextOutW(dc, 60, 80, L"Hello from GDI", 14);

                SelectObject(dc, oldPen);                 // restore, then delete
                SelectObject(dc, oldBrush);
                DeleteObject(pen);
                DeleteObject(brush);
                EndPaint(window, &ps);
            }
        """)
        Practice("The number of GDI objects per process is limited (10,000 by default). If you forget DeleteObject, a program runs well for hours and then stops drawing. The column \"GDI objects\" in the Task Manager shows such leaks.")
        P("The weaknesses of GDI: no anti-aliased shapes, almost no support for alpha, coordinates in whole pixels, and most operations run on the CPU. It is still everywhere: classic controls, old programs, and simple tools.")
    }
    section("GDI+") {
        P("**GDI+** came with Windows XP (2001). It adds anti-aliasing, alpha, gradients, matrices and image formats such as PNG and JPEG. The interface is C++ classes, and System.Drawing in .NET is based on it. It does its work on the CPU and is often slower than GDI.")
        Code("gdiplus.cpp", """
            void drawPlus(HDC dc) {
                Gdiplus::Graphics g(dc);
                g.SetSmoothingMode(Gdiplus::SmoothingModeAntiAlias);
                Gdiplus::SolidBrush brush(Gdiplus::Color(160, 30, 120, 220));   // alpha first
                g.FillEllipse(&brush, 40.0f, 40.0f, 200.0f, 100.0f);
            }
        """)
    }
}

private fun LazyListScope.l9D2d() {
    section("Direct2D") {
        P("**Direct2D** (2009, Windows 7) is the modern 2D interface of Windows. It has the same tasks as GDI, but it is built on Direct3D, so the GPU does most of the work. Shapes are anti-aliased, coordinates are floats, and alpha works everywhere.")
        P("The style is different. A **render target** or device context creates **resources** such as brushes. You draw between BeginDraw and EndDraw. Everything in between is collected and sent to the GPU together.")
        Code("direct2d.cpp", """
            // Almost the same picture as in the GDI example
            HRESULT drawD2D(ID2D1RenderTarget* rt, IDWriteTextFormat* font) {
                ComPtr<ID2D1SolidColorBrush> blue, white;
                HRESULT hr = rt->CreateSolidColorBrush(D2D1::ColorF(0.12f, 0.47f, 0.86f), &blue);
                if (SUCCEEDED(hr))
                    hr = rt->CreateSolidColorBrush(D2D1::ColorF(D2D1::ColorF::White), &white);
                if (FAILED(hr)) return hr;

                D2D1_ROUNDED_RECT box = { D2D1::RectF(40, 40, 240, 140), 8, 8 };
                rt->BeginDraw();
                rt->Clear(D2D1::ColorF(D2D1::ColorF::Black));
                rt->FillRoundedRectangle(box, blue.Get());
                rt->DrawRoundedRectangle(box, white.Get(), 3.0f);
                rt->DrawText(L"Hello from Direct2D", 19, font,
                             D2D1::RectF(60, 80, 230, 110), white.Get());
                return rt->EndDraw();     // errors of all calls are reported here
            }
        """)
        Practice("If EndDraw returns D2DERR_RECREATE_TARGET, the GPU was reset or removed. Release all device resources and create them again. In a real program, create the brushes once and not in every frame.")
    }
    section("DirectWrite") {
        P("**DirectWrite** is responsible for text: choosing fonts, line breaks, combining characters, languages that are written from right to left, and sub-pixel positions. It calculates **which glyph goes where**. Direct2D, or your own renderer, then draws the glyphs.")
        P("Text is harder than it looks. In Arabic, the shape of a letter depends on its neighbors. An emoji can consist of several code points. In a proportional font, \"AV\" is moved closer together. Never try to do this yourself.")
        Figure("The division of work.", 104) {
            box(8, 30, 66, 36, "text\n\"Hello\"", Pal.gray); box(98, 22, 90, 52, "DirectWrite:\nfont, layout,\nglyphs", Pal.blue, 9.5f); box(212, 22, 98, 52, "Direct2D:\ndraws glyphs\non the GPU", Pal.green, 9.5f); arrow(75, 48, 96, 48); arrow(189, 48, 210, 48)
            text(160, 92, "positions and outlines instead of characters", Pal.gray, 9f)
        }
    }
}

private fun LazyListScope.l9DirectX() {
    section("DirectX Is a Family") {
        P("People often say \"DirectX\" when they mean 3D graphics. More precisely, **DirectX is a collection of technologies** for multimedia and games on Windows. It started in 1995 to bring games from DOS to Windows 95. **Direct3D is one member**: the API for 3D rendering.")
        Figure("DirectX and its components.", 196) {
            rect(8, 8, 304, 180, Pal.gray, 1.2f, 6f); text(160, 19, "DirectX", Pal.white, 13f, bold = true)
            listOf(Triple("Direct3D", "3D graphics, compute", Pal.green), Triple("DXGI", "adapters, swap chains", Pal.green), Triple("Direct2D", "2D shapes", Pal.blue), Triple("DirectWrite", "text", Pal.blue), Triple("DirectComposition", "layers, animation", Pal.blue), Triple("DirectML", "machine learning", Pal.purple), Triple("XAudio2", "sound", Pal.orange), Triple("DirectStorage", "fast loading", Pal.orange), Triple("DirectDraw, DirectInput", "historical", Pal.gray)).forEachIndexed { i, (n, t, c) -> val x = 16 + (i % 3) * 99; val y = 32 + (i / 3) * 51; rect(x, y, 93, 44, c.copy(alpha = .16f), r = 4f); rect(x, y, 93, 44, c, if (i == 0) 2.2f else 1f, 4f); text(x + 46, y + 16, n, c, if (n.length > 16) 7.6f else 9.5f, bold = true); text(x + 46, y + 31, t, Pal.white, 8f) }
        }
        P("The version numbers belong mostly to Direct3D. \"DirectX 12\" in a game's settings means Direct3D 12.")
    }
    section("DXGI") {
        P("**DXGI**, the DirectX Graphics Infrastructure, contains everything that changes slowly and is needed by all Direct3D versions since 10: listing graphics cards (**adapters**) and monitors (**outputs**), creating **swap chains**, changing to full screen, sharing surfaces between processes.")
        Figure("DXGI lies between the APIs and the kernel.", 116) { listOf("Direct3D 10", "Direct3D 11", "Direct3D 12", "Direct2D").forEachIndexed { i, n -> box(10 + i * 76, 8, 72, 24, n, Pal.green, 9f); arrow(46 + i * 76, 33, 46 + i * 76, 47, Pal.white, 1.2f) }; box(10, 49, 300, 24, "DXGI", Pal.blue, 11f); arrow(160, 74, 160, 87); box(10, 88, 300, 22, "Windows graphics kernel, drivers, hardware", Pal.red, 9.5f) }
        Code("adapters.cpp", """
            #include <dxgi1_6.h>
            #include <wrl/client.h>
            #include <cstdio>
            #pragma comment(lib, "dxgi.lib")
            using Microsoft::WRL::ComPtr;

            int main() {                                 // lists all graphics cards
                ComPtr<IDXGIFactory1> factory;
                if (FAILED(CreateDXGIFactory1(IID_PPV_ARGS(&factory)))) return 1;

                ComPtr<IDXGIAdapter1> adapter;
                for (UINT i = 0; factory->EnumAdapters1(i, &adapter) == S_OK; ++i) {
                    DXGI_ADAPTER_DESC1 d;
                    adapter->GetDesc1(&d);
                    wprintf(L"%s: %zu MB VRAM%s\n", d.Description, d.DedicatedVideoMemory >> 20,
                            d.Flags & DXGI_ADAPTER_FLAG_SOFTWARE ? L" (software)" : L"");
                }
            }
        """)
    }
}

private fun LazyListScope.l9D3d() {
    section("Direct3D") {
        P("**Direct3D** gives access to the pipeline of Lesson 6. Three versions are important in practice:")
        Table(listOf(.9f, 1.8f, 1.5f), listOf("Version", "Idea", "Today"), listOf("Direct3D 9 (2002)", "Shader Model 2 and 3, partly still fixed functions, one device object for everything", "Old games; not for new projects"),
            listOf("Direct3D 11 (2009)", "Clean objects for state, immediate and deferred contexts, compute shaders, tessellation. The driver manages memory and synchronization", "The best start for tools and smaller games"),
            listOf("Direct3D 12 (2015)", "Explicit control: command lists, descriptor heaps, barriers, fences", "Large engines; new features such as ray tracing and mesh shaders appear here"))
        P("As of December 2026, new features arrive through the **Agility SDK**, which applications ship themselves. It is independent of the Windows version. Shader Model 6.9 left preview in February 2026, and Microsoft's download page lists 6.10 as released in December 2026.")
    }
    section("Drawing a Triangle with Direct3D 11") {
        P("Compare this with GDI and Direct2D. There is no function for \"draw a rectangle\" or \"draw text\". You give the GPU buffers, shaders and states. This code runs once per frame; the objects were created before.")
        Code("direct3d11.cpp", """
            struct Renderer {
                ComPtr<ID3D11DeviceContext>    context;
                ComPtr<IDXGISwapChain>         swapChain;
                ComPtr<ID3D11RenderTargetView> target;
                ComPtr<ID3D11VertexShader>     vs;
                ComPtr<ID3D11PixelShader>      ps;
                ComPtr<ID3D11InputLayout>      layout;
                ComPtr<ID3D11Buffer>           vertices;     // 3 x { float3 pos; float3 color; }

                void frame(float width, float height) {
                    const float background[4] = { 0.05f, 0.05f, 0.08f, 1 };
                    context->ClearRenderTargetView(target.Get(), background);
                    context->OMSetRenderTargets(1, target.GetAddressOf(), nullptr);

                    D3D11_VIEWPORT vp = { 0, 0, width, height, 0, 1 };
                    context->RSSetViewports(1, &vp);

                    UINT stride = 24, offset = 0;
                    context->IASetInputLayout(layout.Get());
                    context->IASetVertexBuffers(0, 1, vertices.GetAddressOf(), &stride, &offset);
                    context->IASetPrimitiveTopology(D3D11_PRIMITIVE_TOPOLOGY_TRIANGLELIST);
                    context->VSSetShader(vs.Get(), nullptr, 0);
                    context->PSSetShader(ps.Get(), nullptr, 0);

                    context->Draw(3, 0);                     // the draw call
                    swapChain->Present(1, 0);                // 1 = wait for VSync
                }
            };
        """)
        P("The prefixes show the pipeline stage: IA = input assembler, VS = vertex shader, RS = rasterizer, PS = pixel shader, OM = output merger.")
        Table(listOf(.8f, 1.2f, 1.2f, 1.2f), listOf("", "GDI", "Direct2D", "Direct3D"), listOf("You say", "Draw a rectangle now", "Draw a rectangle, soon", "Run these shaders on these buffers"), listOf("Units", "Pixels", "DIPs, floats", "Whatever your shaders define"), listOf("Work by", "Mostly CPU", "GPU", "GPU"), listOf("Text", "Yes", "Yes", "No"), listOf("Setup code", "None", "Some", "A lot"))
    }
}

private fun LazyListScope.l9Others() {
    section("OpenGL") {
        P("**OpenGL** (1992) comes from Silicon Graphics and is now maintained by the Khronos Group. It runs on many systems and has been the common language of 3D graphics for decades. Its model is one large **state machine**: a function changes a setting, and this setting is valid until somebody changes it again.")
        Code("opengl.cpp", """
            void frame(GLuint program, GLuint vao) {
                glClearColor(0.05f, 0.05f, 0.08f, 1);
                glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
                glUseProgram(program);
                glBindVertexArray(vao);
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
        """)
        P("The last version is 4.6 from 2017. OpenGL is stable and good for learning, but new hardware features appear in Vulkan. **OpenGL ES** is the version for phones, and **WebGL** is the version for browsers. Apple declared OpenGL deprecated on its systems in 2018.")
    }
    section("Vulkan") {
        P("**Vulkan** (2016), also from Khronos, is the explicit successor. It is based on ideas and code from AMD's Mantle. It runs on Windows, Linux and Android, and on Apple systems through a layer that translates to Metal. You control memory, synchronization and command recording yourself. A first triangle needs about 1000 lines.")
        P("Vulkan does not accept shader text. It expects **SPIR-V**, a compact intermediate language, so you can compile from GLSL, HLSL or others. As of December 2026 the current version is 1.4.")
    }
    section("Metal") {
        P("**Metal** (2014) is Apple's own explicit API for iPhone, iPad and Mac. It is generally considered easier than Vulkan and Direct3D 12, because Apple controls the hardware and the number of different devices is small. Its shader language is based on C++.")
    }
    section("Which One?") {
        Table(listOf(1f, 1.1f, 1.6f), listOf("API", "Platform", "Choose it for"), listOf("Direct3D 11", "Windows", "Windows tools, small games, learning"), listOf("Direct3D 12", "Windows, Xbox", "Large games, newest features"), listOf("Vulkan", "Windows, Linux, Android", "Engines for several platforms"), listOf("Metal", "Apple", "Everything on Apple systems"), listOf("OpenGL", "Almost everywhere", "Existing programs, teaching"), listOf("WebGPU", "Browsers and native", "New web graphics; explicit, but simplified"))
        Practice("Most developers use none of them directly. Engines such as Unity and Unreal, or libraries such as Skia, choose the API for each platform. Knowing the concepts still helps when you must find a performance problem.")
    }
}

private fun LazyListScope.l9Resources() {
    section("Devices and Rendering Contexts") {
        P("A **device** represents one graphics card (adapter) for your application. It creates all other objects. A **context** executes or records commands and holds the current state.")
        Figure("The most important objects of Direct3D 11.", 152) {
            box(10, 10, 84, 30, "adapter\n(DXGI)", Pal.gray); box(118, 10, 84, 30, "device", Pal.green, 12f); box(226, 10, 84, 30, "context", Pal.orange, 12f); arrow(95, 25, 116, 25); arrow(203, 25, 224, 25)
            listOf("buffers", "textures", "shaders", "states", "views").forEachIndexed { i, n -> box(10 + i * 61, 78, 56, 24, n, Pal.blue, 9.5f); arrow(160, 41, 38 + i * 61, 76, Pal.gray, .9f) }
            text(76, 58, "creates", Pal.gray, 9f); box(118, 120, 192, 24, "draw calls use all of them", Pal.orange); arrow(290, 41, 306, 118, Pal.orange, 1.2f)
        }
        P("In Direct3D 11 the device can be used from several threads, but the immediate context only from one. In Direct3D 12 there is no immediate context. Each thread records its own **command list**, and a queue executes them.")
    }
    section("Graphics Resources") {
        Bullets("**Buffer**: linear memory for vertices, indices, constants or free data.", "**Texture**: an image in one, two or three dimensions, with mipmaps. Its memory layout is changed for fast access and is not known to you.", "**View** (descriptor): says how a resource is used. The same texture can be a render target in one pass and an input in the next.", "**Sampler**: filter and address mode for reading textures.", "**Pipeline state**: all settings of the pipeline. In Direct3D 12 and Vulkan they are one object that is compiled in advance.")
        Practice("Compiling pipeline states during the game causes short pauses, the well-known **shader stutter**. This is why many games compile shaders at the first start.")
    }
    section("Swap Chains") {
        P("A **swap chain** is the group of buffers for a window, double or triple buffering as an object. You draw into the back buffer and call **Present**. With the modern **flip model**, buffers are not copied but handed over to the desktop composition.")
        Figure("A swap chain with three buffers. Present moves each buffer one step further.", 128) {
            box(16, 14, 80, 44, "buffer 0\napp draws", Pal.orange); box(120, 14, 80, 44, "buffer 1\nwaits", Pal.gray); box(224, 14, 80, 44, "buffer 2\non the screen", Pal.green); arrow(97, 36, 118, 36, Pal.yellow, 2f); arrow(201, 36, 222, 36, Pal.yellow, 2f); line(264, 59, 264, 90, Pal.yellow, 1.4f); line(264, 90, 56, 90, Pal.yellow, 1.4f); arrow(56, 90, 56, 60, Pal.yellow, 1.4f); text(160, 104, "free again after it was shown", Pal.yellow, 10f)
        }
    }
    section("Draw Calls") {
        P("A **draw call** is the command to draw a number of vertices with the current state. Each call costs CPU time: in Direct3D 11 the driver checks what has changed and translates it. Some thousand calls per frame are normal; with too many, the CPU becomes the bottleneck and the GPU waits.")
        P("**Instancing** draws the same mesh many times with one call, for example 10,000 trees with different positions. **Indirect drawing** goes further: the GPU itself writes the list of draw calls, after testing which objects are visible.")
    }
}

private fun LazyListScope.l9Shaders() {
    section("Shader Languages") {
        P("Shaders are written in special languages. They look like C, but have vector and matrix types, functions for textures, and no pointers in the usual sense. **HLSL** (High-Level Shader Language) belongs to Direct3D, **GLSL** (OpenGL Shading Language) to OpenGL and Vulkan.")
        P("The same small pixel shader in both languages. It reads a texture and multiplies it by a color:")
        Code("tint.hlsl", """
            Texture2D    image : register(t0);
            SamplerState samp  : register(s0);
            cbuffer Params     : register(b0) { float4 tint; };

            float4 PSMain(float4 pos : SV_Position, float2 uv : TEXCOORD0) : SV_Target {
                return image.Sample(samp, uv) * tint;
            }
        """)
        Code("tint.glsl", """
            #version 460
            layout(binding = 0) uniform sampler2D image;
            layout(binding = 1) uniform Params { vec4 tint; };
            layout(location = 0) in  vec2 uv;
            layout(location = 0) out vec4 color;

            void main() {
                color = texture(image, uv) * tint;
            }
        """)
        Table(listOf(1f, 1.2f, 1.2f), listOf("", "HLSL", "GLSL"), listOf("Vector", "float4", "vec4"), listOf("Matrix", "float4x4", "mat4"), listOf("Multiply", "mul(M, v)", "M * v"), listOf("Mix", "lerp", "mix"), listOf("Fraction", "frac", "fract"), listOf("Connection", "Semantics: SV_Position", "location numbers"))
    }
    section("How a Shader Becomes GPU Code") {
        P("Compilation has two steps. The first one is done by the developer and produces an intermediate language, which is the same for all GPUs. The second one is done by the driver on the user's computer.")
        Figure("The same shader ends as different machine code on different GPUs.", 118) {
            box(6, 40, 62, 32, "HLSL\nGLSL", Pal.green); box(96, 34, 84, 44, "DXBC / DXIL\nSPIR-V", Pal.blue); listOf("NVIDIA code", "AMD code", "Intel code").forEachIndexed { i, n -> box(232, 8 + i * 36, 80, 28, n, Pal.purple, 9.5f); arrow(181, 56, 230, 22 + i * 36, Pal.white, 1.2f) }
            arrow(69, 56, 94, 56); text(82, 18, "compiler\nfxc, dxc, glslang", Pal.gray, 8f); text(204, 104, "driver", Pal.gray, 9f)
        }
        P("Direct3D 11 uses DXBC, made by the compiler fxc. Direct3D 12 uses DXIL, made by dxc. In 2024, Microsoft announced that a future Shader Model 7 will use SPIR-V. As of December 2026, we found no release of it.")
    }
}

private fun LazyListScope.l9Explicit() {
    section("Traditional and Explicit APIs") {
        P("In OpenGL and Direct3D 11, the driver does much work in the background: it moves resources, waits when a buffer is still in use, and finds out which passes depend on each other. That is comfortable, but costs time and can lead to surprising pauses. The driver must guess what you want.")
        P("**Explicit APIs** (Direct3D 12, Vulkan, Metal) turn this around: you know your frame, so you say it. The driver becomes thin and predictable, and several CPU threads can prepare commands in parallel.")
        Figure("Who does what? In explicit APIs the application takes over tasks from the driver.", 170) {
            for (k in 0..1) { val x = 10 + k * 156; text(x + 72, 10, if (k == 0) "Direct3D 11, OpenGL" else "Direct3D 12, Vulkan", Pal.white, 10.5f, bold = true); listOf("scene, materials, draw calls", "memory management", "synchronization", "barriers", "state checks", "shader compilation, commands").forEachIndexed { i, n -> val app = i == 0 || (k == 1 && i < 5); box(x, 20 + i * 21, 144, 19, n, if (app) Pal.green else Pal.orange, 9f) } }
            rect(70, 156, 9, 9, Pal.green); text(84, 160, "application", Pal.white, 9f, At.Left); rect(170, 156, 9, 9, Pal.orange); text(184, 160, "driver and runtime", Pal.white, 9f, At.Left)
        }
        Code("commands12.cpp", """
            // Direct3D 12: record, close, execute
            void recordFrame(ID3D12GraphicsCommandList* list, ID3D12CommandQueue* queue,
                             ID3D12Resource* backBuffer, D3D12_CPU_DESCRIPTOR_HANDLE rtv) {
                D3D12_RESOURCE_BARRIER b = {};
                b.Type = D3D12_RESOURCE_BARRIER_TYPE_TRANSITION;
                b.Transition.pResource   = backBuffer;
                b.Transition.Subresource = D3D12_RESOURCE_BARRIER_ALL_SUBRESOURCES;
                b.Transition.StateBefore = D3D12_RESOURCE_STATE_PRESENT;
                b.Transition.StateAfter  = D3D12_RESOURCE_STATE_RENDER_TARGET;
                list->ResourceBarrier(1, &b);            // you must say it

                const float color[4] = { 0.05f, 0.05f, 0.08f, 1 };
                list->ClearRenderTargetView(rtv, color, 0, nullptr);
                list->OMSetRenderTargets(1, &rtv, FALSE, nullptr);
                // ... pipeline state, root signature, vertex buffers, DrawInstanced ...

                std::swap(b.Transition.StateBefore, b.Transition.StateAfter);
                list->ResourceBarrier(1, &b);            // back to "present"
                list->Close();
                ID3D12CommandList* lists[] = { list };
                queue->ExecuteCommandLists(1, lists);
            }
        """)
        Table(listOf(1f, 1.3f, 1.3f), listOf("", "Traditional", "Explicit"), listOf("First triangle", "100 to 200 lines", "About 1000 lines"), listOf("Errors", "Checked, often repaired", "Undefined; use the validation layer"), listOf("Many threads", "Difficult", "Designed for it"), listOf("CPU cost per draw", "Higher", "Low"), listOf("Image quality", "The same", "The same"))
        P("The last row is important. A new API does not make better pictures. It makes it possible to use the hardware more efficiently, if the program is good.")
        Practice("Always develop with the debug layer (Direct3D) or the validation layers (Vulkan) switched on. They find missing barriers and wrong states that work by chance on your GPU and fail on another one.")
    }
}
