package com.example.linuxapp.screens.usermode

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.linuxapp.R
import com.example.linuxapp.screens.kernel.ModuleExampleButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserModeCodeExamplesHubScreen(
    onBack: () -> Unit,
    onHttpServer: () -> Unit,
    onHttpClient: () -> Unit,
    onFanotifyMonitor: () -> Unit,
    onSignalHandler: () -> Unit,
    onMinimalVpn: () -> Unit,
    onForkExecve: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.linux_hub_background),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
            ) {
                ModuleExampleButton("Simple HTTP Server", onHttpServer)
                ModuleExampleButton("Simple HTTP Client", onHttpClient)
                ModuleExampleButton("File Monitoring with fanotify", onFanotifyMonitor)
                ModuleExampleButton("Signal Handler", onSignalHandler)
                ModuleExampleButton("Minimal TUN VPN", onMinimalVpn)
                ModuleExampleButton("Fork and Execve", onForkExecve)
            }
        }
    }
}
