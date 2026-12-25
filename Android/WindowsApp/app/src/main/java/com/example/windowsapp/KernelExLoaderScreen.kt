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
fun KernelExLoaderScreen(navController: NavController) {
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
            text = "KERNEL DRIVER\nSERVICE LOADER",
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
            "A small USER MODE console program, drvctl.exe, that manages kernel drivers. It opens the Service Control Manager (SCM), creates a service of type \"kernel driver\" that points to your .sys file, and can then start it, stop it, show its state and remove it. It is a small version of sc.exe, and we use it to run the other examples."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A driver is registered exactly like a service, but there is no process: \"start\" makes the kernel load the .sys file and call its DriverEntry, and \"stop\" makes it call DriverUnload and remove the file from memory. So for a driver LOAD and START are the same action. \"install\" only writes the service to the registry, and \"remove\" only deletes that entry."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "THE CODE: drvctl.cpp"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// drvctl.cpp - install/start/stop/remove a driver\n" +
            "#include <windows.h>\n" +
            "#include <stdio.h>\n" +
            "#pragma comment(lib, \"advapi32.lib\")\n" +
            "\n" +
            "static int Fail(const wchar_t* what)\n" +
            "{\n" +
            "    DWORD err = GetLastError();\n" +
            "    wchar_t text[512] = L\"\";\n" +
            "    FormatMessageW(\n" +
            "        FORMAT_MESSAGE_FROM_SYSTEM |\n" +
            "        FORMAT_MESSAGE_IGNORE_INSERTS,\n" +
            "        nullptr, err, 0, text, 512, nullptr);\n" +
            "    wprintf(L\"%s failed, error %lu: %s\\n\",\n" +
            "            what, err, text);\n" +
            "    return 1;\n" +
            "}\n" +
            "\n" +
            "static int Usage()\n" +
            "{\n" +
            "    wprintf(\n" +
            "        L\"drvctl install <name> <file.sys>\\n\"\n" +
            "        L\"drvctl start   <name>\\n\"\n" +
            "        L\"drvctl stop    <name>\\n\"\n" +
            "        L\"drvctl status  <name>\\n\"\n" +
            "        L\"drvctl remove  <name>\\n\");\n" +
            "    return 1;\n" +
            "}\n" +
            "\n" +
            "static int Install(SC_HANDLE scm,\n" +
            "                   const wchar_t* name,\n" +
            "                   const wchar_t* file)\n" +
            "{\n" +
            "    // The SCM needs a full path\n" +
            "    wchar_t path[MAX_PATH];\n" +
            "    DWORD len = GetFullPathNameW(\n" +
            "        file, MAX_PATH, path, nullptr);\n" +
            "    if (len == 0 || len >= MAX_PATH) {\n" +
            "        wprintf(L\"Bad path\\n\");\n" +
            "        return 1;\n" +
            "    }\n" +
            "    if (GetFileAttributesW(path) ==\n" +
            "        INVALID_FILE_ATTRIBUTES)\n" +
            "        return Fail(L\"Finding the file\");\n" +
            "\n" +
            "    // Quotes are for user mode services:\n" +
            "    // do NOT quote a driver's path\n" +
            "    SC_HANDLE svc = CreateServiceW(\n" +
            "        scm, name, name,\n" +
            "        SERVICE_QUERY_STATUS,\n" +
            "        SERVICE_KERNEL_DRIVER,\n" +
            "        SERVICE_DEMAND_START,\n" +
            "        SERVICE_ERROR_NORMAL,\n" +
            "        path,\n" +
            "        nullptr, nullptr, nullptr,\n" +
            "        nullptr, nullptr);\n" +
            "    if (!svc)\n" +
            "        return Fail(L\"CreateService\");\n" +
            "\n" +
            "    wprintf(L\"Installed %s -> %s\\n\", name, path);\n" +
            "    CloseServiceHandle(svc);\n" +
            "    return 0;\n" +
            "}\n" +
            "\n" +
            "static int Status(SC_HANDLE svc)\n" +
            "{\n" +
            "    SERVICE_STATUS st = {};\n" +
            "    if (!QueryServiceStatus(svc, &st))\n" +
            "        return Fail(L\"QueryServiceStatus\");\n" +
            "\n" +
            "    const wchar_t* text = L\"other\";\n" +
            "    switch (st.dwCurrentState) {\n" +
            "    case SERVICE_STOPPED:\n" +
            "        text = L\"STOPPED\"; break;\n" +
            "    case SERVICE_RUNNING:\n" +
            "        text = L\"RUNNING\"; break;\n" +
            "    case SERVICE_START_PENDING:\n" +
            "        text = L\"START_PENDING\"; break;\n" +
            "    case SERVICE_STOP_PENDING:\n" +
            "        text = L\"STOP_PENDING\"; break;\n" +
            "    }\n" +
            "    wprintf(L\"State: %s (%lu)\\n\",\n" +
            "            text, st.dwCurrentState);\n" +
            "    return 0;\n" +
            "}\n" +
            "\n" +
            "int wmain(int argc, wchar_t** argv)\n" +
            "{\n" +
            "    if (argc < 3)\n" +
            "        return Usage();\n" +
            "\n" +
            "    const wchar_t* cmd  = argv[1];\n" +
            "    const wchar_t* name = argv[2];\n" +
            "\n" +
            "    bool install = !_wcsicmp(cmd, L\"install\");\n" +
            "    bool start   = !_wcsicmp(cmd, L\"start\");\n" +
            "    bool stop    = !_wcsicmp(cmd, L\"stop\");\n" +
            "    bool status  = !_wcsicmp(cmd, L\"status\");\n" +
            "    bool remove  = !_wcsicmp(cmd, L\"remove\");\n" +
            "\n" +
            "    if (!(install || start || stop ||\n" +
            "          status || remove))\n" +
            "        return Usage();\n" +
            "    if (install && argc != 4)\n" +
            "        return Usage();\n" +
            "\n" +
            "    // Ask only for the rights we need\n" +
            "    DWORD scmAccess = SC_MANAGER_CONNECT;\n" +
            "    if (install)\n" +
            "        scmAccess |= SC_MANAGER_CREATE_SERVICE;\n" +
            "\n" +
            "    SC_HANDLE scm = OpenSCManagerW(\n" +
            "        nullptr, nullptr, scmAccess);\n" +
            "    if (!scm)\n" +
            "        return Fail(L\"OpenSCManager\");\n" +
            "\n" +
            "    int result = 0;\n" +
            "    if (install) {\n" +
            "        result = Install(scm, name, argv[3]);\n" +
            "        CloseServiceHandle(scm);\n" +
            "        return result;\n" +
            "    }\n" +
            "\n" +
            "    DWORD access = SERVICE_QUERY_STATUS;\n" +
            "    if (start)  access |= SERVICE_START;\n" +
            "    if (stop)   access |= SERVICE_STOP;\n" +
            "    if (remove) access |= DELETE;\n" +
            "\n" +
            "    SC_HANDLE svc = OpenServiceW(scm, name, access);\n" +
            "    if (!svc) {\n" +
            "        result = Fail(L\"OpenService\");\n" +
            "        CloseServiceHandle(scm);\n" +
            "        return result;\n" +
            "    }\n" +
            "\n" +
            "    if (start) {\n" +
            "        // Loads the .sys and runs DriverEntry\n" +
            "        if (StartServiceW(svc, 0, nullptr))\n" +
            "            wprintf(L\"Started\\n\");\n" +
            "        else\n" +
            "            result = Fail(L\"StartService\");\n" +
            "    } else if (stop) {\n" +
            "        // Runs DriverUnload, then unloads\n" +
            "        SERVICE_STATUS st = {};\n" +
            "        if (ControlService(svc,\n" +
            "                SERVICE_CONTROL_STOP, &st))\n" +
            "            wprintf(L\"Stop accepted\\n\");\n" +
            "        else\n" +
            "            result = Fail(L\"ControlService\");\n" +
            "    } else if (remove) {\n" +
            "        if (DeleteService(svc))\n" +
            "            wprintf(L\"Removed\\n\");\n" +
            "        else\n" +
            "            result = Fail(L\"DeleteService\");\n" +
            "    }\n" +
            "\n" +
            "    if (result == 0 && !remove)\n" +
            "        result = Status(svc);\n" +
            "\n" +
            "    CloseServiceHandle(svc);\n" +
            "    CloseServiceHandle(scm);\n" +
            "    return result;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "HOW IT WORKS"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "• OpenSCManager opens the service database. Creating a service needs SC_MANAGER_CREATE_SERVICE, everything else only needs SC_MANAGER_CONNECT.\n" +
            "\n" +
            "• CreateService with SERVICE_KERNEL_DRIVER marks it as a driver. SERVICE_DEMAND_START means that it loads only when we ask. Choose this while developing: a driver that crashes at boot (SERVICE_BOOT_START, SERVICE_SYSTEM_START) crashes on every boot.\n" +
            "\n" +
            "• The path must be a full local path, which is why the program calls GetFullPathName. The file is NOT copied, so do not move or delete it afterwards.\n" +
            "\n" +
            "• StartService returns only after DriverEntry has returned. If DriverEntry fails, StartService fails with the matching Win32 error.\n" +
            "\n" +
            "• ControlService with SERVICE_CONTROL_STOP asks the kernel to unload the driver.\n" +
            "\n" +
            "• DeleteService marks the service for deletion. It disappears when the driver is stopped and every handle to the service is closed."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "COMPILE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Open \"x64 Native Tools Command Prompt for VS\" (Visual Studio 2022 with the C++ workload). This is an ordinary user mode program, so the WDK is not needed:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "cl /W4 /EHsc drvctl.cpp"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "HOW TO USE IT"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Run it from an ELEVATED command prompt (Run as administrator):"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "drvctl install SampleWdm C:\\drv\\SampleWdm.sys\n" +
            "drvctl start   SampleWdm\n" +
            "drvctl status  SampleWdm\n" +
            "drvctl stop    SampleWdm\n" +
            "drvctl remove  SampleWdm"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The service data is written here, where you can look at it with regedit:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "HKLM\\SYSTEM\\CurrentControlSet\\Services\\SampleWdm"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "COMMON ERRORS"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "5     Access denied. Not elevated.\n" +
            "2     The .sys file is not at that path.\n" +
            "577   The signature is not accepted. Sign the\n" +
            "      driver and enable test mode.\n" +
            "1052  The driver cannot be stopped: it did not\n" +
            "      set DriverUnload.\n" +
            "1056  Already running.\n" +
            "1060  No service with this name.\n" +
            "1062  Not running.\n" +
            "1072  Marked for deletion: close services.msc\n" +
            "      and other tools, or reboot.\n" +
            "1073  The service already exists.\n" +
            "1275  Windows blocked the driver from loading."
        )

        Spacer(modifier = Modifier.height(8.dp))
        WarningText(
            "Do not install a file system minifilter with this tool. A minifilter also needs instance and altitude values in the registry, and they come from its INF file. See the minifilter example."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
