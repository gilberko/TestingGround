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
fun KernelExSigningScreen(navController: NavController) {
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
            text = "A NOTE ABOUT DRIVERS",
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
            "WHY DRIVERS MUST BE SIGNED"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A driver runs in kernel mode, with full control over the machine: it can read all memory, hide things, and crash the whole system. For this reason 64-bit Windows refuses to load a kernel driver without a digital signature that it accepts. The signature proves who published the file and that it was not changed since."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "There are two places for a signature:\n" +
            "\n" +
            "• EMBEDDED: inside the .sys file itself.\n" +
            "• CATALOG: a separate .cat file that contains the hashes of all the files in the driver package and is signed. A package installed by an INF file uses a catalog."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "SIGNING FOR REAL CUSTOMERS"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To ship a driver, a company registers in the Microsoft Partner Center hardware program (this requires an EV code signing certificate), tests the driver with the Windows Hardware Lab Kit, and submits it. Microsoft then signs it. This is the Windows Hardware Compatibility Program, WHCP. Your own certificate only identifies you to Microsoft: the signature that the kernel trusts is the one from Microsoft."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "THE WINDOWS DRIVER POLICY. In the past a company could sign with its own certificate that was \"cross-signed\" by Microsoft. Starting with the April 2026 update, Windows 11 24H2 and later and Windows Server 2025 no longer trust these drivers by default. Only WHCP-signed drivers, and a list of known older drivers that Microsoft allows, may load. A PC first runs the policy in evaluation mode, where violations are only logged. It moves to enforcement after a period of use without violations."
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "Look in the event log:\n" +
            "Microsoft-Windows-CodeIntegrity/Operational\n" +
            "  3076 = would be blocked (evaluation)\n" +
            "  3077 = was blocked (enforcement)"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "TEST MODE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "While developing you cannot send every build to Microsoft. Windows has a boot option called TESTSIGNING, or \"test mode\". With it, the kernel accepts a driver that was signed with ANY certificate, including one that you made yourself a minute ago."
        )

        Spacer(modifier = Modifier.height(8.dp))
        WarningText(
            "People often say that \"unsigned drivers run in test mode\". On 64-bit Windows this is not exact: a driver with no signature at all is still refused. It must be signed, but any self-made certificate is good enough. Signing takes one command, shown below."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Use a VIRTUAL MACHINE for all of this and take a snapshot first. A bug in a driver is a blue screen, and test mode lowers the security of the machine. Do not enable it on the PC that you use every day."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "STEP 1: ENABLE TEST MODE (IN THE VM)"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "In an elevated command prompt, then reboot:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "bcdedit /set testsigning on\n" +
            "shutdown /r /t 0"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "• If the answer is \"The value is protected by Secure Boot policy\", turn off Secure Boot in the firmware settings of the machine or VM, and try again.\n" +
            "\n" +
            "• If BitLocker is on, have the recovery key ready before changing boot or Secure Boot settings, because Windows may ask for it.\n" +
            "\n" +
            "• After the reboot, \"Test Mode\" is written in the corner of the desktop."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "STEP 2: CREATE A CERTIFICATE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "In PowerShell, on the machine where you build. It is saved in your personal certificate store, with its private key:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "\$cert = New-SelfSignedCertificate `\n" +
            "  -Type CodeSigningCert `\n" +
            "  -Subject \"CN=My Test Driver Cert\" `\n" +
            "  -CertStoreLocation Cert:\\CurrentUser\\My\n" +
            "\n" +
            "Export-Certificate -Cert \$cert `\n" +
            "  -FilePath MyTestDriverCert.cer"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "STEP 3: SIGN THE DRIVER"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "signtool comes with the Windows SDK and is available in the Visual Studio command prompt (each command here is one line):"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "signtool sign /v /fd SHA256 /s My\n" +
            "  /n \"My Test Driver Cert\" SampleWdm.sys"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Sign again after EVERY build: a new build is a new file without a signature. If you build with Visual Studio, it does this for you with its own WDKTestCert certificate."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Look at the signature in the Digital Signatures tab of the file properties, or with:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "signtool verify /v /pa SampleWdm.sys"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "It will complain that the root certificate is not trusted. This is expected for a self-signed certificate, and in test mode the kernel does not require that trust."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "STEP 4: ONLY FOR INF PACKAGES"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Loading a .sys through the SCM needs only the steps above. Installing with an INF file (the minifilter example) is checked by the Windows setup code too, and that code does want to trust the certificate. In the test VM, elevated:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "certutil -addstore Root\n" +
            "  MyTestDriverCert.cer\n" +
            "certutil -addstore TrustedPublisher\n" +
            "  MyTestDriverCert.cer"
        )

        Spacer(modifier = Modifier.height(8.dp))
        WarningText(
            "A certificate in the Root store is trusted for everything on that machine. Do this only in the test VM."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "SEEING THE DbgPrint OUTPUT"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "DbgPrint messages go to the kernel debugger, and by default Windows filters them out. There are two ways to see them:\n" +
            "\n" +
            "1. DebugView from Sysinternals, inside the VM. Run it as administrator and enable Capture > Capture Kernel and Capture > Enable Verbose Kernel Output.\n" +
            "\n" +
            "2. WinDbg connected to the VM (see KERNEL DEBUGGING). Enable the messages with this value, and reboot:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "reg add \"HKLM\\SYSTEM\\CurrentControlSet\\Control\n" +
            "  \\Session Manager\\Debug Print Filter\"\n" +
            "  /v DEFAULT /t REG_DWORD /d 0xF /f\n" +
            "\n" +
            "(one line, without the breaks)"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "WHEN YOU ARE DONE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "bcdedit /set testsigning off\n" +
            "shutdown /r /t 0"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Then enable Secure Boot again. Or simply go back to the VM snapshot."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "IF THE DRIVER STILL DOES NOT LOAD"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "• Error 577: the file is not signed, was changed after signing, or test mode is off.\n" +
            "\n" +
            "• Check the CodeIntegrity event log above for the reason.\n" +
            "\n" +
            "• Microsoft's page about the Windows Driver Policy does not say how it treats test-signed drivers. If a signed driver is refused in test mode, look for event 3077 there."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
