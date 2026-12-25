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
fun KernelExMonitorScreen(navController: NavController) {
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
            text = "SIMPLE MONITOR",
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
            "A driver that asks the kernel to be notified about system activity and prints it with DbgPrint:\n" +
            "\n" +
            "• A process starts or ends\n" +
            "• An image (EXE, DLL or driver) is loaded into memory\n" +
            "• The registry is changed: a key is created or deleted, or a value is set or deleted\n" +
            "\n" +
            "This is the base of tools like Process Monitor and of security products."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "THE CODE: SampleMon.c"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// SampleMon.c - process, image, registry monitor\n" +
            "#include <ntddk.h>\n" +
            "\n" +
            "static LARGE_INTEGER g_Cookie;\n" +
            "static BOOLEAN g_Process, g_Image, g_Registry;\n" +
            "\n" +
            "DRIVER_INITIALIZE DriverEntry;\n" +
            "DRIVER_UNLOAD     MonUnload;\n" +
            "\n" +
            "// ---- Processes: start and stop ----\n" +
            "static VOID OnProcess(PEPROCESS Process,\n" +
            "    HANDLE Pid, PPS_CREATE_NOTIFY_INFO Info)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(Process);\n" +
            "    if (Info == NULL) {\n" +
            "        DbgPrint(\"SampleMon: process %Iu exit\\n\",\n" +
            "                 (ULONG_PTR)Pid);\n" +
            "        return;\n" +
            "    }\n" +
            "    DbgPrint(\"SampleMon: process %Iu start, \"\n" +
            "             \"parent %Iu, creator %Iu\\n\",\n" +
            "        (ULONG_PTR)Pid,\n" +
            "        (ULONG_PTR)Info->ParentProcessId,\n" +
            "        (ULONG_PTR)Info->CreatingThreadId\n" +
            "                       .UniqueProcess);\n" +
            "    if (Info->ImageFileName)\n" +
            "        DbgPrint(\"SampleMon:   image %wZ\\n\",\n" +
            "                 Info->ImageFileName);\n" +
            "    if (Info->CommandLine)\n" +
            "        DbgPrint(\"SampleMon:   cmd %wZ\\n\",\n" +
            "                 Info->CommandLine);\n" +
            "\n" +
            "    // To refuse the start:\n" +
            "    // Info->CreationStatus = STATUS_ACCESS_DENIED;\n" +
            "}\n" +
            "\n" +
            "// ---- EXE, DLL and driver images ----\n" +
            "static VOID OnImage(PUNICODE_STRING Name,\n" +
            "    HANDLE Pid, PIMAGE_INFO Info)\n" +
            "{\n" +
            "    // Pid 0 = a driver. Name can be NULL.\n" +
            "    static const UNICODE_STRING none =\n" +
            "        RTL_CONSTANT_STRING(L\"(unknown)\");\n" +
            "    DbgPrint(\"SampleMon: image %s PID %Iu \"\n" +
            "             \"base %p size 0x%Ix %wZ\\n\",\n" +
            "        Info->SystemModeImage ? \"KERNEL\" : \"user\",\n" +
            "        (ULONG_PTR)Pid, Info->ImageBase,\n" +
            "        Info->ImageSize, Name ? Name : &none);\n" +
            "}\n" +
            "\n" +
            "// ---- Registry ----\n" +
            "static VOID PrintKey(PCSTR What, PVOID Object,\n" +
            "                     PCUNICODE_STRING Value)\n" +
            "{\n" +
            "    static const UNICODE_STRING none =\n" +
            "        RTL_CONSTANT_STRING(L\"\");\n" +
            "    PCUNICODE_STRING key = NULL;\n" +
            "\n" +
            "    if (!NT_SUCCESS(CmCallbackGetKeyObjectIDEx(\n" +
            "            &g_Cookie, Object, NULL, &key, 0)))\n" +
            "        return;\n" +
            "    DbgPrint(\"SampleMon: reg %s PID %Iu %wZ %wZ\\n\",\n" +
            "        What, (ULONG_PTR)PsGetCurrentProcessId(),\n" +
            "        key, Value ? Value : &none);\n" +
            "    CmCallbackReleaseKeyObjectIDEx(key);\n" +
            "}\n" +
            "\n" +
            "static NTSTATUS OnRegistry(PVOID Context,\n" +
            "    PVOID Class, PVOID Info)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(Context);\n" +
            "    if (Info == NULL)\n" +
            "        return STATUS_SUCCESS;\n" +
            "\n" +
            "    switch ((REG_NOTIFY_CLASS)(ULONG_PTR)Class) {\n" +
            "    case RegNtPreCreateKeyEx: {\n" +
            "        PREG_CREATE_KEY_INFORMATION i = Info;\n" +
            "        // May be relative to i->RootObject\n" +
            "        DbgPrint(\"SampleMon: reg create PID %Iu \"\n" +
            "                 \"%wZ\\n\",\n" +
            "            (ULONG_PTR)PsGetCurrentProcessId(),\n" +
            "            i->CompleteName);\n" +
            "        break;\n" +
            "    }\n" +
            "    case RegNtPreSetValueKey: {\n" +
            "        PREG_SET_VALUE_KEY_INFORMATION i = Info;\n" +
            "        PrintKey(\"set\", i->Object, i->ValueName);\n" +
            "        break;\n" +
            "    }\n" +
            "    case RegNtPreDeleteValueKey: {\n" +
            "        PREG_DELETE_VALUE_KEY_INFORMATION i = Info;\n" +
            "        PrintKey(\"delete value\", i->Object,\n" +
            "                 i->ValueName);\n" +
            "        break;\n" +
            "    }\n" +
            "    case RegNtPreDeleteKey: {\n" +
            "        PREG_DELETE_KEY_INFORMATION i = Info;\n" +
            "        PrintKey(\"delete key\", i->Object, NULL);\n" +
            "        break;\n" +
            "    }\n" +
            "    default:\n" +
            "        break;\n" +
            "    }\n" +
            "    // STATUS_ACCESS_DENIED from a \"Pre\" class\n" +
            "    // would block the operation\n" +
            "    return STATUS_SUCCESS;\n" +
            "}\n" +
            "\n" +
            "static VOID RemoveAll(VOID)\n" +
            "{\n" +
            "    if (g_Registry)\n" +
            "        CmUnRegisterCallback(g_Cookie);\n" +
            "    if (g_Image)\n" +
            "        PsRemoveLoadImageNotifyRoutine(OnImage);\n" +
            "    if (g_Process)\n" +
            "        PsSetCreateProcessNotifyRoutineEx(\n" +
            "            OnProcess, TRUE);   // TRUE = remove\n" +
            "    g_Registry = g_Image = g_Process = FALSE;\n" +
            "}\n" +
            "\n" +
            "VOID MonUnload(PDRIVER_OBJECT DriverObject)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(DriverObject);\n" +
            "    RemoveAll();\n" +
            "    DbgPrint(\"SampleMon: unloaded\\n\");\n" +
            "}\n" +
            "\n" +
            "NTSTATUS DriverEntry(PDRIVER_OBJECT DriverObject,\n" +
            "                     PUNICODE_STRING RegistryPath)\n" +
            "{\n" +
            "    UNICODE_STRING altitude =\n" +
            "        RTL_CONSTANT_STRING(L\"370090.124\");\n" +
            "    NTSTATUS status;\n" +
            "    UNREFERENCED_PARAMETER(RegistryPath);\n" +
            "\n" +
            "    // Needs /INTEGRITYCHECK, see below\n" +
            "    status = PsSetCreateProcessNotifyRoutineEx(\n" +
            "        OnProcess, FALSE);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Fail;\n" +
            "    g_Process = TRUE;\n" +
            "\n" +
            "    status = PsSetLoadImageNotifyRoutine(OnImage);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Fail;\n" +
            "    g_Image = TRUE;\n" +
            "\n" +
            "    status = CmRegisterCallbackEx(OnRegistry,\n" +
            "        &altitude, DriverObject, NULL,\n" +
            "        &g_Cookie, NULL);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Fail;\n" +
            "    g_Registry = TRUE;\n" +
            "\n" +
            "    DriverObject->DriverUnload = MonUnload;\n" +
            "    DbgPrint(\"SampleMon: watching\\n\");\n" +
            "    return STATUS_SUCCESS;\n" +
            "\n" +
            "Fail:\n" +
            "    DbgPrint(\"SampleMon: failed 0x%08X\\n\", status);\n" +
            "    RemoveAll();\n" +
            "    return status;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "HOW IT WORKS"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "PROCESSES. PsSetCreateProcessNotifyRoutineEx calls us for both events. On a start, the Info structure has the image name and command line. On an exit, Info is NULL. The start callback runs in the thread that creates the process, before the new process runs any code."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "PARENT AND CREATOR. They are usually the same process, but a program can choose another parent for the process that it creates. The sample prints both, because the difference is interesting for security."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "IMAGES. The callback comes after the image was mapped into memory and before its entry point runs. A PID of 0 means a driver. The name can be NULL. Do only simple things here and do not wait for other threads: the process is in the middle of loading."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "REGISTRY. CmRegisterCallbackEx calls one function for all operations, and the class says which one. \"Pre\" classes come before the operation and \"Post\" classes after it. The driver needs an altitude, like a minifilter, because several drivers can register. The registry is extremely busy, so the sample prints only changes and not reads."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "UNLOADING. All callbacks must be removed before the driver leaves memory. If one stays registered, the next event jumps to code that no longer exists, and the system crashes. The removal functions wait for callbacks that are running. DriverEntry uses the same function when it fails in the middle."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "WHERE CAN WE INTERFERE?"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "PROCESS START         YES\n" +
            "  Info->CreationStatus = STATUS_ACCESS_DENIED\n" +
            "  makes the creation fail. Only in the Ex\n" +
            "  versions of the function.\n" +
            "\n" +
            "PROCESS EXIT          NO\n" +
            "  Only a notification.\n" +
            "\n" +
            "IMAGE LOAD            NO\n" +
            "  The callback returns nothing. The image is\n" +
            "  already mapped.\n" +
            "\n" +
            "REGISTRY, BEFORE      YES\n" +
            "  Return an error, such as\n" +
            "  STATUS_ACCESS_DENIED, from a RegNtPre...\n" +
            "  class, and the operation does not happen.\n" +
            "  Or do the operation yourself and return\n" +
            "  STATUS_CALLBACK_BYPASS.\n" +
            "\n" +
            "REGISTRY, AFTER       NOT TO BLOCK\n" +
            "  The operation already happened. A driver\n" +
            "  can change the result the caller sees, but\n" +
            "  not undo the operation by returning an\n" +
            "  error."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "TO BLOCK A PROCESS, in OnProcess:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "UNICODE_STRING bad =\n" +
            "    RTL_CONSTANT_STRING(L\"*\\\\BADAPP.EXE\");\n" +
            "if (Info->ImageFileName &&\n" +
            "    FsRtlIsNameInExpression(&bad,\n" +
            "        (PUNICODE_STRING)Info->ImageFileName,\n" +
            "        TRUE, NULL))\n" +
            "    Info->CreationStatus = STATUS_ACCESS_DENIED;"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "FsRtlIsNameInExpression needs #include <ntifs.h> instead of ntddk.h. With TRUE, the pattern must be written in capital letters."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "TO BLOCK A DLL OR DRIVER from loading, the image callback is the wrong place. Use a minifilter: fail the open in IRP_MJ_CREATE, or fail IRP_MJ_ACQUIRE_FOR_SECTION_SYNCHRONIZATION when the file is about to be mapped for execution."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "TO PROTECT A PROCESS from being ended or opened by others, there is another callback, ObRegisterCallbacks. It can remove rights from a handle while it is created. See REGISTERING FOR CALLBACKS."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "COMPILE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        WarningText(
            "PsSetCreateProcessNotifyRoutineEx works only if the driver file was linked with the /INTEGRITYCHECK option. Without it, the function returns STATUS_ACCESS_DENIED (0xC0000022) and this driver does not start."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "VISUAL STUDIO. Install Visual Studio 2022, the Windows SDK and the WDK of the same version. Create a new project of type \"Empty WDM Driver\", add the source file, choose x64, and delete the .inf file that the template added (we load through the Service Control Manager, so there is no INF). In Linker > Command Line > Additional Options add /INTEGRITYCHECK. Visual Studio test-signs the .sys automatically (Properties > Driver Signing)."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "COMMAND LINE, with mkdrv.cmd from the WDM driver example:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "mkdrv SampleMon /INTEGRITYCHECK"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "SIGN AND RUN"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "signtool sign /v /fd SHA256 /s My\n" +
            "  /n \"My Test Driver Cert\" SampleMon.sys"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "In a VM in test mode, elevated:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "drvctl install SampleMon C:\\drv\\SampleMon.sys\n" +
            "drvctl start SampleMon\n" +
            "\n" +
            "notepad\n" +
            "reg add HKCU\\Software\\Test /v Hi /d 1 /f\n" +
            "\n" +
            "drvctl stop SampleMon\n" +
            "drvctl remove SampleMon"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "What DebugView should show, among other lines:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        OutputBlock(
            "SampleMon: watching\n" +
            "SampleMon: process 9004 start, parent 4312, creator 4312\n" +
            "SampleMon:   image \\??\\C:\\Windows\\system32\\reg.exe\n" +
            "SampleMon:   cmd reg  add HKCU\\Software\\Test /v Hi /d 1 /f\n" +
            "SampleMon: image user PID 9004 base 00007FFD1C2A0000 size 0x1F8000 \\Device\\HarddiskVolume3\\Windows\\System32\\ntdll.dll\n" +
            "SampleMon: reg set PID 9004 \\REGISTRY\\USER\\S-1-5-21-...\\Software\\Test Hi\n" +
            "SampleMon: process 9004 exit\n" +
            "SampleMon: unloaded"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To see the DbgPrint lines run DebugView as administrator, with Capture > Capture Kernel and Capture > Enable Verbose Kernel Output. See \"A Note About Drivers\" for the details, for signing and for test mode."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
