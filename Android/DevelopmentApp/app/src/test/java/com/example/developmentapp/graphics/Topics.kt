package com.example.developmentapp.graphics

/** The topics of the course outline. Alternatives are separated by |. */
val TOPICS: Map<Int, List<String>> = mapOf(
    1 to listOf("pixel", "subpixel", "resolution", "RGB", "RGBA", "color depth", "alpha", "transparency", "raster", "vector", "bitmap",
        "PNG", "JPEG", "framebuffer", "pixel format", "stride", "pitch", "refresh rate", "frame rate", "tearing", "double buffering", "triple buffering"),
    2 to listOf("screen coordinate", "drawing one pixel", "drawing lines|line drawing", "Bresenham", "circle", "ellipse", "polygon", "rasterization",
        "clipping", "alpha blending", "anti-aliasing", "Bézier", "translation|translate", "rotation|rotate", "scaling|scale"),
    3 to listOf("sprite", "sprite sheet", "animation", "tile map", "layer", "foreground", "fixed-screen|fixed screen", "horizontal", "vertical", "camera", "viewport",
        "world coordinate", "screen coordinate", "hardware scrolling", "parallax", "dirty rectangle", "palette", "vertical blanking", "horizontal blanking",
        "compositing", "Donkey Kong", "Super Mario Bros", "Sonic the Hedgehog", "video memory"),
    4 to listOf("vector", "addition", "subtraction", "length", "normalization|normalize", "dot product", "cross product", "matrix", "matrix multiplication",
        "coordinate system", "translation", "rotation", "scaling", "homogeneous", "linear interpolation", "quaternion", "normal"),
    5 to listOf("vertex|vertices", "edge", "face", "triangle", "polygon mesh|mesh", "vertex buffer", "index buffer", "normal", "wireframe", "solid", "local", "world",
        "camera", "perspective projection|perspective", "orthographic", "field of view", "frustum", "depth", "visibility", "voxel", "point cloud"),
    6 to listOf("input assembler|input geometry", "primitive assembly", "vertex shader", "coordinate", "clipping", "back-face culling", "perspective division",
        "viewport transformation", "rasterization", "interpolation", "pixel shader", "fragment shader", "depth buffer", "depth test", "stencil", "blending",
        "render target", "programmable", "fixed-function|fixed function"),
    7 to listOf("light source", "ambient", "diffuse", "specular", "directional", "point light", "spotlight", "normal", "Lambert", "Phong", "Blinn", "flat shading",
        "Gouraud", "Phong shading", "shadow", "texture mapping", "UV", "filtering", "mipmap", "bump mapping", "normal mapping", "material"),
    8 to listOf("framebuffer", "2D", "hardware sprite", "hardware scrolling", "blitter", "accelerator", "fixed-function", "programmable", "CPU", "GPU", "parallel",
        "SIMD", "SIMT", "compute unit", "register", "cache", "VRAM", "texture unit|texture sampling", "rasterizer", "command queue", "DMA", "PCIe", "fence|synchronization",
        "ray tracing", "Amiga", "NES", "Voodoo"),
    9 to listOf("graphics API", "software rendering", "hardware-accelerated|hardware acceleration", "GDI", "GDI+", "Direct2D", "DirectWrite", "OpenGL", "DirectX", "Direct3D",
        "Direct3D 9", "Direct3D 11", "Direct3D 12", "DXGI", "Vulkan", "Metal", "device", "context", "resource", "swap chain", "draw call", "HLSL", "GLSL", "explicit"),
    10 to listOf("forward rendering", "deferred", "shadow map", "physically based", "PBR", "reflection", "refraction", "ray tracing", "path tracing", "global illumination",
        "ambient occlusion", "screen-space reflection", "bloom", "motion blur", "depth of field", "HDR", "tone mapping", "temporal anti-aliasing", "upscaling"),
    11 to listOf("frame-based", "keyframe", "interpolation", "hierarch", "scene graph", "skeletal", "bone", "joint", "skinning", "forward kinematics", "inverse kinematics",
        "morph target", "collision detection", "rigid body", "particle", "cloth", "fluid", "simulat"),
    12 to listOf("window manage", "surface", "composition", "overlay", "Desktop Window Manager", "DWM", "DirectComposition", "adapter", "monitor", "display mode",
        "graphics driver", "user-mode", "kernel-mode", "WDDM", "dxgkrnl.sys", "GPU scheduling", "GPU memory", "virtual address", "screen capture", "BitBlt",
        "Desktop Duplication", "Windows Graphics Capture|Windows.Graphics.Capture", "virtual display", "GPU virtualization|paravirtual")
)
