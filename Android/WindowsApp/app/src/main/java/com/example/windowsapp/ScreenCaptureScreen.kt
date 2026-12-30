package com.example.windowsapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.windowsapp.ui.theme.HackerGreen

@Composable
fun ScreenCaptureScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "SCREEN CAPTURE",
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "─".repeat(28),
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader("WHAT IS GDI?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "GDI (Graphics Device Interface) is the classic Windows 2D drawing API, in gdi32.dll — the one that predates Direct2D, DWM and the GPU-composited desktop. Everything in GDI hangs off a device context (an HDC): a handle that represents a drawing surface, whether that is the screen, a window, a printer, or an in-memory bitmap.\n\n" +
            "Core objects: HDC (device context), HBITMAP (a bitmap), plus pens, brushes and fonts selected into the DC. You draw by calling functions that target an HDC. Because the screen itself is reachable as a DC, GDI is also the oldest way to READ the screen's pixels."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("WHAT IS BitBlt?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "BitBlt = Bit-Block Transfer: copy a rectangle of pixels from one DC to another. With a raster operation code (SRCCOPY for a straight copy) it is the workhorse of GDI compositing — and the classic screenshot primitive."
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "// Classic full-screen GDI screenshot\n" +
            "HDC screen = GetDC(NULL);          // whole screen\n" +
            "HDC mem    = CreateCompatibleDC(screen);\n" +
            "int w = GetSystemMetrics(SM_CXSCREEN);\n" +
            "int h = GetSystemMetrics(SM_CYSCREEN);\n" +
            "HBITMAP bmp = CreateCompatibleBitmap(screen, w, h);\n" +
            "SelectObject(mem, bmp);\n\n" +
            "BitBlt(mem, 0,0, w,h,              // dest\n" +
            "       screen, 0,0,               // src\n" +
            "       SRCCOPY);                  // copy pixels\n\n" +
            "GetDIBits(mem, bmp, ...);          // pull bytes out\n" +
            "// cleanup: DeleteObject/DeleteDC/ReleaseDC"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "For a single window there is PrintWindow(hwnd, hdc, flags) — it asks the window to render itself into your DC, which can capture a window that is partly off-screen or behind others. PW_RENDERFULLCONTENT (Win8.1+) makes it work for some hardware-accelerated / DirectComposition windows that a plain BitBlt would capture as black."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("HOW EDR / DLP HOOK IT")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Because the GDI screenshot path is a small, well-known set of exported functions, Data Loss Prevention and EDR products watch it with user-mode API hooking (inline hooks / IAT patches in gdi32 / user32):\n\n" +
            "  GetDC / GetWindowDC / GetDesktopWindow\n" +
            "  CreateCompatibleDC / CreateCompatibleBitmap\n" +
            "  BitBlt / StretchBlt\n" +
            "  PrintWindow\n" +
            "  GetDIBits\n\n" +
            "By intercepting these, the agent can log 'process X screenshotted the screen', or block the capture of a sensitive window (e.g. a banking app, a classified document viewer).\n\n" +
            "The defensive counterpart runs the other way: an app that does NOT want to be captured calls SetWindowDisplayAffinity(hwnd, WDA_MONITOR) or WDA_EXCLUDEFROMCAPTURE — the DWM then excludes that window from screenshots and screen sharing, returning black for BitBlt and skipping it in the modern capture APIs. This is how Netflix/DRM windows and some EDR consoles show up black in a screen recording."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("DOES EVERYTHING STILL USE BitBlt?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "No. The desktop is GPU-composited by the DWM now, and BitBlt from the screen DC has real limits: it misses hardware-overlay / video content, can return black for protected or GPU-accelerated windows, is slow for continuous capture, and mishandles multi-monitor layouts with negative coordinates. Modern capture mostly bypasses GDI and reads frames off the GPU."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("MODERN TECHNIQUE: DESKTOP DUPLICATION (DXGI)")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The Desktop Duplication API (DXGI, Windows 8+) is built for continuous full-desktop streams — remote desktop, screen sharing, recorders. You acquire an IDXGIOutputDuplication for an output (monitor) and pull frames as GPU surfaces (ID3D11Texture2D)."
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "// per-monitor, GPU-side frames\n" +
            "dxgiOutput1->DuplicateOutput(d3dDevice, &dup);\n\n" +
            "dup->AcquireNextFrame(timeout, &info, &res);\n" +
            "//   info.AccumulatedFrames, dirty rects,\n" +
            "//   move rects, and mouse-pointer metadata\n" +
            "// ... copy/process the D3D texture ...\n" +
            "dup->ReleaseFrame();"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Strengths: captures the composited output GDI misses, delivers dirty-region / move-region info so you only process what changed, and includes the cursor separately. It is per-output (a whole monitor), not per-window."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("MODERN TECHNIQUE: Windows.Graphics.Capture")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Windows.Graphics.Capture (WGC, Windows 10 1803+) is the current recommended API for new apps. It is a secure WinRT API: it can capture a single window (HWND) OR a monitor (HMONITOR), returns frames as Direct3D textures, and shows the yellow capture border so the user knows a capture is active (the picker UI / the border are part of the security model).\n\n" +
            "Flow: check GraphicsCaptureSession.IsSupported(), create a GraphicsCaptureItem (from a picker, or an HWND/HMONITOR via interop), make a Direct3D11CaptureFramePool, and handle FrameArrived. Microsoft's own guidance: for a new desktop app where the user chooses a window or display, start with WGC and fall back only if IsSupported() is false.\n\n" +
            "It honours WDA_EXCLUDEFROMCAPTURE and can be told to drop the border/cursor, which is why it has largely replaced both BitBlt and raw Desktop Duplication for per-window capture."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("WHICH TO USE")
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "Need                         Use\n" +
            "---------------------------  --------------------\n" +
            "One window / one monitor,    Windows.Graphics.\n" +
            "  modern, secure               Capture (WGC)\n" +
            "Continuous full desktop,     Desktop Duplication\n" +
            "  dirty rects, low latency     (DXGI)\n" +
            "One-off still, max compat,   BitBlt / PrintWindow\n" +
            "  old OS, simple               (GDI, legacy)\n\n" +
            "GDI/BitBlt is the fallback; it misses hardware-\n" +
            "composited and capture-excluded content."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
