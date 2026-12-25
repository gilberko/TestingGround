package com.example.windowsapp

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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.windowsapp.ui.theme.HackerGreen

@Composable
fun KernelCodeExamplesScreen(navController: NavController) {
    HubBackground {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "CODE EXAMPLES",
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

        HackerButton("KERNEL DRIVER SERVICE LOADER") { navController.navigate("kernel_ex_loader") }
        Spacer(modifier = Modifier.height(16.dp))
        HackerButton("A NOTE ABOUT DRIVERS") { navController.navigate("kernel_ex_signing") }
        Spacer(modifier = Modifier.height(16.dp))
        HackerButton("SAMPLE WDM DRIVER WITH DEVICE") { navController.navigate("kernel_ex_wdm_device") }
        Spacer(modifier = Modifier.height(16.dp))
        HackerButton("SAMPLE FILE SYSTEM MINIFILTER") { navController.navigate("kernel_ex_minifilter") }
        Spacer(modifier = Modifier.height(16.dp))
        HackerButton("A SIMPLE WFP FILTER") { navController.navigate("kernel_ex_wfp") }
        Spacer(modifier = Modifier.height(16.dp))
        HackerButton("SIMPLE MONITOR") { navController.navigate("kernel_ex_monitor") }

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
    }
}
