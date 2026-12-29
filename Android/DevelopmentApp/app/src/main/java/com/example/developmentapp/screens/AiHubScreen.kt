package com.example.developmentapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiHubScreen(
    onBack: () -> Unit,
    onPerceptron: () -> Unit,
    onNeuralNetworks: () -> Unit,
    onInferenceForwardProp: () -> Unit,
    onTrainingBackwardProp: () -> Unit,
    onGAN: () -> Unit,
    onAttentionTransformers: () -> Unit,
    onAnomalyDetection: () -> Unit,
    onAiModelsAgents: () -> Unit,
    onCodingAgents: () -> Unit,
    onMcpHooks: () -> Unit
) {
    HubBackground {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "AI and Neural Networks",
                        color      = Color(0xFF00FF41),
                        fontFamily = FontFamily.Monospace,
                        fontSize   = 16.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector        = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint               = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            AiButtonRow("Perceptron", onPerceptron, "Neural Networks", onNeuralNetworks)
            Spacer(Modifier.height(12.dp))
            AiHubButton("Inference - Forward Propagation", onInferenceForwardProp, Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            AiHubButton("Training - Backward Propagation", onTrainingBackwardProp, Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            AiHubButton("Generative Adversarial Network (GAN)", onGAN, Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            AiHubButton("Attention and Transformers", onAttentionTransformers, Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            AiHubButton("Anomaly Detection", onAnomalyDetection, Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            AiHubButton("AI Models and Agents", onAiModelsAgents, Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            AiHubButton("Introduction To Coding Agents", onCodingAgents, Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            AiHubButton("MCP and Hooks", onMcpHooks, Modifier.fillMaxWidth())
            Spacer(Modifier.height(24.dp))
        }
    }
    }
}

@Composable
private fun AiButtonRow(
    label1: String, onClick1: () -> Unit,
    label2: String, onClick2: () -> Unit
) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AiHubButton(label1, onClick1, Modifier.weight(1f))
        AiHubButton(label2, onClick2, Modifier.weight(1f))
    }
}

@Composable
private fun AiHubButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick  = onClick,
        modifier = modifier.heightIn(min = 52.dp),
        border = BorderStroke(1.dp, Color(0xFF00FF41)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color.Black,
            contentColor   = Color(0xFF00FF41)
        )
    ) {
        Text(
            text       = label,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Medium,
            color      = Color(0xFF00FF41),
            textAlign  = TextAlign.Center,
            fontSize   = 11.sp
        )
    }
}
