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
fun KernelExWdmDeviceScreen(navController: NavController) {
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
            text = "SAMPLE WDM DRIVER\nWITH DEVICE",
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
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

        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            "WHAT IT DOES"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A simple driver that a user mode program can talk to:\n" +
            "\n" +
            "1. DriverEntry creates a named device, \\Device\\SampleWdm, and a DOS device name for it, so that programs can open \\\\.\\SampleWdm.\n" +
            "\n" +
            "2. It handles IRP_MJ_CREATE (a program opens the device), IRP_MJ_CLOSE, and IRP_MJ_DEVICE_CONTROL (IOCTLs).\n" +
            "\n" +
            "3. At first it has NO unload function, so it cannot be stopped. A special IOCTL sets the unload function, and only then does \"stop\" work."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Security products use a similar idea, so that a simple \"sc stop\" does not turn them off."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "SHARED HEADER: SampleShared.h"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// SampleShared.h - used by driver AND client\n" +
            "#pragma once\n" +
            "\n" +
            "#define SAMPLE_TYPE 0x8000u  // 0x8000+ = vendor\n" +
            "\n" +
            "// Allow the driver to be stopped\n" +
            "#define IOCTL_SAMPLE_ENABLE_UNLOAD \\\n" +
            "    CTL_CODE(SAMPLE_TYPE, 0x800, \\\n" +
            "             METHOD_BUFFERED, FILE_WRITE_ACCESS)\n" +
            "\n" +
            "// Return the bytes that were sent\n" +
            "#define IOCTL_SAMPLE_ECHO \\\n" +
            "    CTL_CODE(SAMPLE_TYPE, 0x801, \\\n" +
            "             METHOD_BUFFERED, \\\n" +
            "             FILE_READ_ACCESS | FILE_WRITE_ACCESS)"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "THE DRIVER: SampleWdm.c"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// SampleWdm.c\n" +
            "#include <ntddk.h>\n" +
            "#include <wdmsec.h>\n" +
            "#include \"SampleShared.h\"\n" +
            "\n" +
            "DRIVER_INITIALIZE DriverEntry;\n" +
            "DRIVER_UNLOAD     SampleUnload;\n" +
            "_Dispatch_type_(IRP_MJ_CREATE)\n" +
            "DRIVER_DISPATCH   SampleCreate;\n" +
            "_Dispatch_type_(IRP_MJ_CLOSE)\n" +
            "DRIVER_DISPATCH   SampleClose;\n" +
            "_Dispatch_type_(IRP_MJ_DEVICE_CONTROL)\n" +
            "DRIVER_DISPATCH   SampleIoctl;\n" +
            "\n" +
            "static UNICODE_STRING g_DevName =\n" +
            "    RTL_CONSTANT_STRING(L\"\\\\Device\\\\SampleWdm\");\n" +
            "static UNICODE_STRING g_DosName =\n" +
            "    RTL_CONSTANT_STRING(L\"\\\\DosDevices\\\\SampleWdm\");\n" +
            "\n" +
            "// Our own class GUID for the device security\n" +
            "static const GUID g_ClassGuid =\n" +
            "{ 0x6d1c7a52, 0x3f0e, 0x4b8d,\n" +
            "  { 0x9a, 0x41, 0x52, 0x7e,\n" +
            "    0x0c, 0x93, 0xb6, 0x18 } };\n" +
            "\n" +
            "static NTSTATUS Complete(PIRP Irp,\n" +
            "                         NTSTATUS Status,\n" +
            "                         ULONG_PTR Info)\n" +
            "{\n" +
            "    Irp->IoStatus.Status = Status;\n" +
            "    Irp->IoStatus.Information = Info;\n" +
            "    IoCompleteRequest(Irp, IO_NO_INCREMENT);\n" +
            "    return Status;\n" +
            "}\n" +
            "\n" +
            "VOID SampleUnload(PDRIVER_OBJECT DriverObject)\n" +
            "{\n" +
            "    IoDeleteSymbolicLink(&g_DosName);\n" +
            "    IoDeleteDevice(DriverObject->DeviceObject);\n" +
            "    DbgPrint(\"SampleWdm: unloaded\\n\");\n" +
            "}\n" +
            "\n" +
            "NTSTATUS SampleCreate(PDEVICE_OBJECT DeviceObject,\n" +
            "                      PIRP Irp)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(DeviceObject);\n" +
            "    DbgPrint(\"SampleWdm: CREATE from PID %Iu\\n\",\n" +
            "        (ULONG_PTR)PsGetCurrentProcessId());\n" +
            "    return Complete(Irp, STATUS_SUCCESS, 0);\n" +
            "}\n" +
            "\n" +
            "NTSTATUS SampleClose(PDEVICE_OBJECT DeviceObject,\n" +
            "                     PIRP Irp)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(DeviceObject);\n" +
            "    DbgPrint(\"SampleWdm: CLOSE\\n\");\n" +
            "    return Complete(Irp, STATUS_SUCCESS, 0);\n" +
            "}\n" +
            "\n" +
            "NTSTATUS SampleIoctl(PDEVICE_OBJECT DeviceObject,\n" +
            "                     PIRP Irp)\n" +
            "{\n" +
            "    PIO_STACK_LOCATION sp =\n" +
            "        IoGetCurrentIrpStackLocation(Irp);\n" +
            "    ULONG inLen = sp->Parameters\n" +
            "        .DeviceIoControl.InputBufferLength;\n" +
            "    ULONG outLen = sp->Parameters\n" +
            "        .DeviceIoControl.OutputBufferLength;\n" +
            "\n" +
            "    switch (sp->Parameters\n" +
            "                .DeviceIoControl.IoControlCode) {\n" +
            "\n" +
            "    case IOCTL_SAMPLE_ENABLE_UNLOAD:\n" +
            "        // From now on the driver can be stopped\n" +
            "        InterlockedExchangePointer(\n" +
            "            (PVOID*)&DeviceObject->DriverObject\n" +
            "                        ->DriverUnload,\n" +
            "            (PVOID)SampleUnload);\n" +
            "        DbgPrint(\"SampleWdm: unload enabled\\n\");\n" +
            "        return Complete(Irp, STATUS_SUCCESS, 0);\n" +
            "\n" +
            "    case IOCTL_SAMPLE_ECHO:\n" +
            "        // METHOD_BUFFERED: input and output share\n" +
            "        // SystemBuffer, so the data is already in\n" +
            "        // place. Only check the sizes.\n" +
            "        if (inLen == 0)\n" +
            "            return Complete(Irp,\n" +
            "                STATUS_INVALID_PARAMETER, 0);\n" +
            "        if (outLen < inLen)\n" +
            "            return Complete(Irp,\n" +
            "                STATUS_BUFFER_TOO_SMALL, 0);\n" +
            "        DbgPrint(\"SampleWdm: echo %lu bytes\\n\",\n" +
            "                 inLen);\n" +
            "        return Complete(Irp, STATUS_SUCCESS, inLen);\n" +
            "    }\n" +
            "\n" +
            "    return Complete(Irp,\n" +
            "        STATUS_INVALID_DEVICE_REQUEST, 0);\n" +
            "}\n" +
            "\n" +
            "NTSTATUS DriverEntry(PDRIVER_OBJECT DriverObject,\n" +
            "                     PUNICODE_STRING RegistryPath)\n" +
            "{\n" +
            "    PDEVICE_OBJECT device = NULL;\n" +
            "    NTSTATUS status;\n" +
            "    UNREFERENCED_PARAMETER(RegistryPath);\n" +
            "\n" +
            "    // Only SYSTEM and Administrators may open it\n" +
            "    status = IoCreateDeviceSecure(\n" +
            "        DriverObject,\n" +
            "        0,                    // no extension\n" +
            "        &g_DevName,\n" +
            "        SAMPLE_TYPE,\n" +
            "        FILE_DEVICE_SECURE_OPEN,\n" +
            "        FALSE,                // not exclusive\n" +
            "        &SDDL_DEVOBJ_SYS_ALL_ADM_ALL,\n" +
            "        &g_ClassGuid,\n" +
            "        &device);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        return status;\n" +
            "\n" +
            "    status = IoCreateSymbolicLink(&g_DosName,\n" +
            "                                  &g_DevName);\n" +
            "    if (!NT_SUCCESS(status)) {\n" +
            "        IoDeleteDevice(device);\n" +
            "        return status;\n" +
            "    }\n" +
            "\n" +
            "    DriverObject->MajorFunction[IRP_MJ_CREATE] =\n" +
            "        SampleCreate;\n" +
            "    DriverObject->MajorFunction[IRP_MJ_CLOSE] =\n" +
            "        SampleClose;\n" +
            "    DriverObject->MajorFunction[\n" +
            "        IRP_MJ_DEVICE_CONTROL] = SampleIoctl;\n" +
            "\n" +
            "    // DriverUnload is deliberately NOT set:\n" +
            "    // the driver cannot be stopped until\n" +
            "    // IOCTL_SAMPLE_ENABLE_UNLOAD arrives.\n" +
            "    DbgPrint(\"SampleWdm: loaded\\n\");\n" +
            "    return STATUS_SUCCESS;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "THE CLIENT: SampleClient.cpp"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The user mode program that sends the IOCTLs:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// SampleClient.cpp\n" +
            "#include <windows.h>\n" +
            "#include <winioctl.h>\n" +
            "#include <stdio.h>\n" +
            "#include \"SampleShared.h\"\n" +
            "\n" +
            "int wmain(int argc, wchar_t** argv)\n" +
            "{\n" +
            "    HANDLE dev = CreateFileW(\n" +
            "        L\"\\\\\\\\.\\\\SampleWdm\",\n" +
            "        GENERIC_READ | GENERIC_WRITE,\n" +
            "        0, nullptr, OPEN_EXISTING, 0, nullptr);\n" +
            "    if (dev == INVALID_HANDLE_VALUE) {\n" +
            "        wprintf(L\"Open failed: %lu\\n\",\n" +
            "                GetLastError());\n" +
            "        return 1;\n" +
            "    }\n" +
            "\n" +
            "    DWORD bytes = 0;\n" +
            "    BOOL ok;\n" +
            "    if (argc > 1 && !_wcsicmp(argv[1], L\"unload\")) {\n" +
            "        ok = DeviceIoControl(dev,\n" +
            "            IOCTL_SAMPLE_ENABLE_UNLOAD,\n" +
            "            nullptr, 0, nullptr, 0,\n" +
            "            &bytes, nullptr);\n" +
            "        if (ok)\n" +
            "            wprintf(L\"Driver can be stopped now\\n\");\n" +
            "    } else {\n" +
            "        char in[] = \"hello driver\";\n" +
            "        char out[64] = {};\n" +
            "        ok = DeviceIoControl(dev, IOCTL_SAMPLE_ECHO,\n" +
            "            in, sizeof(in), out, sizeof(out),\n" +
            "            &bytes, nullptr);\n" +
            "        if (ok)\n" +
            "            printf(\"Echo: %s (%lu bytes)\\n\",\n" +
            "                   out, bytes);\n" +
            "    }\n" +
            "    if (!ok)\n" +
            "        wprintf(L\"IOCTL failed: %lu\\n\",\n" +
            "                GetLastError());\n" +
            "\n" +
            "    // An open handle would delay the unload\n" +
            "    CloseHandle(dev);\n" +
            "    return ok ? 0 : 1;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "HOW IT WORKS"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "NAMES. User mode cannot open names under \\Device directly. The symbolic link in \\DosDevices is what CreateFile finds when it is given \\\\.\\SampleWdm."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "SECURITY. IoCreateDeviceSecure sets who may open the device: here only SYSTEM and administrators. With plain IoCreateDevice, it is easy to leave a device open to every user by mistake. FILE_DEVICE_SECURE_OPEN applies the same check to names below the device."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "CREATE AND CLOSE. If we did not handle IRP_MJ_CREATE, the default handler would fail it and nobody could open the device. Every IRP must be completed exactly once, and after IoCompleteRequest we must not touch it."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "IOCTL. CTL_CODE packs together the device type, function number, buffer method and required access. The sample uses METHOD_BUFFERED, so the I/O manager copies the data to and from a kernel buffer. We must still check both lengths: the sizes come from a program that we do not control. The Information field says how many bytes to copy back."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "UNLOAD. When a stop is requested, the kernel looks at DriverObject->DriverUnload. If it is NULL, the request fails and the driver stays. The IOCTL writes the pointer, and the next stop succeeds. SampleUnload must undo everything DriverEntry did: first the link, then the device."
        )

        Spacer(modifier = Modifier.height(8.dp))
        WarningText(
            "An empty DriverUnload is not strong protection. An administrator can disable the service and reboot. It only prevents a stop while the system is running."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "COMPILE THE DRIVER"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "VISUAL STUDIO. Install Visual Studio 2022, the Windows SDK and the WDK of the same version. Create a new project of type \"Empty WDM Driver\", add the source file, choose x64, and delete the .inf file that the template added (we load through the Service Control Manager, so there is no INF). In Linker > Input > Additional Dependencies add \$(DDK_LIB_PATH)wdmsec.lib. Then Build. Visual Studio test-signs the .sys automatically (Properties > Driver Signing)."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "COMMAND LINE. All the driver examples here were compiled with this small script. Save it once as mkdrv.cmd next to the sources. If your WDK version is different, change V:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "@echo off\n" +
            "rem mkdrv.cmd <name> [extra libs and options]\n" +
            "rem Run in \"x64 Native Tools Command Prompt\"\n" +
            "setlocal\n" +
            "set K=C:\\Program Files (x86)\\Windows Kits\\10\n" +
            "set V=10.0.26100.0\n" +
            "set N=%1\n" +
            "cl /nologo /c /W4 /WX /wd4324 /O2 /Zi ^\n" +
            "  /kernel /GS /Fd%N%_c.pdb ^\n" +
            "  /D_AMD64_ /D_WIN64 /D_WIN32_WINNT=0x0A00 ^\n" +
            "  /DNTDDI_VERSION=0x0A000008 ^\n" +
            "  /I\"%K%\\Include\\%V%\\km\" ^\n" +
            "  /I\"%K%\\Include\\%V%\\shared\" ^\n" +
            "  /I\"%K%\\Include\\%V%\\km\\crt\" %N%.c\n" +
            "if errorlevel 1 exit /b 1\n" +
            "link /nologo /WX /DRIVER /SUBSYSTEM:NATIVE ^\n" +
            "  /ENTRY:GsDriverEntry /NODEFAULTLIB /DEBUG ^\n" +
            "  /MACHINE:X64 /OUT:%N%.sys %N%.obj ^\n" +
            "  /LIBPATH:\"%K%\\Lib\\%V%\\km\\x64\" ^\n" +
            "  BufferOverflowFastFailK.lib ntoskrnl.lib ^\n" +
            "  hal.lib %2 %3 %4"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Open \"x64 Native Tools Command Prompt for VS\" (Visual Studio 2022 with the C++ workload). Then:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "mkdrv SampleWdm wdmsec.lib\n" +
            "cl /W4 /EHsc SampleClient.cpp"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "SIGN AND RUN"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Unsigned drivers do not load in normal mode. In a VM in test mode, a driver signed with your own certificate will load. Sign it (one line):"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "signtool sign /v /fd SHA256 /s My\n" +
            "  /n \"My Test Driver Cert\" SampleWdm.sys"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Then, in an elevated command prompt in the VM:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "drvctl install SampleWdm C:\\drv\\SampleWdm.sys\n" +
            "drvctl start SampleWdm\n" +
            "\n" +
            "SampleClient\n" +
            "  -> Echo: hello driver (13 bytes)\n" +
            "\n" +
            "drvctl stop SampleWdm\n" +
            "  -> fails, error 1052: no unload function\n" +
            "\n" +
            "SampleClient unload\n" +
            "  -> Driver can be stopped now\n" +
            "\n" +
            "drvctl stop SampleWdm\n" +
            "  -> Stop accepted\n" +
            "drvctl remove SampleWdm"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "What DebugView should show:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        OutputBlock(
            "SampleWdm: loaded\n" +
            "SampleWdm: CREATE from PID 5120\n" +
            "SampleWdm: echo 13 bytes\n" +
            "SampleWdm: CLOSE\n" +
            "SampleWdm: CREATE from PID 7044\n" +
            "SampleWdm: unload enabled\n" +
            "SampleWdm: CLOSE\n" +
            "SampleWdm: unloaded"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To see the DbgPrint lines run DebugView as administrator, with Capture > Capture Kernel and Capture > Enable Verbose Kernel Output. See \"A Note About Drivers\" for the details, for signing and for test mode."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "If a program still has the device open when you stop the driver, the unload waits until the last handle is closed. This is why the client closes its handle."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
