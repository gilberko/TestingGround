package com.example.windowsapp

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.windowsapp.ui.theme.HackerGreen
import com.example.windowsapp.ui.theme.HackerGreenDim
import com.example.windowsapp.ui.theme.HackerRed

@Composable
fun SectionHeader(text: String) {
    Text(
        text = text,
        color = HackerGreen,
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun BodyText(text: String) {
    Text(
        text = text,
        color = HackerGreen,
        fontFamily = FontFamily.Monospace,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun CodeBlock(code: String) {
    Text(
        text = code,
        color = Color(0xFFFFFFFF),
        fontFamily = FontFamily.Monospace,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0A0A0A))
            .border(1.dp, HackerGreenDim)
            .padding(8.dp)
    )
}

// Full source listings: lines are not wrapped, the block scrolls sideways
@Composable
fun SourceBlock(code: String) {
    Text(
        text = code,
        color = Color(0xFFFFFFFF),
        fontFamily = FontFamily.Monospace,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        softWrap = false,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0A0A0A))
            .border(1.dp, HackerGreenDim)
            .horizontalScroll(rememberScrollState())
            .padding(8.dp)
    )
}

@Composable
fun WarningText(text: String) {
    Text(
        text = "⚠ WARNING: $text",
        color = HackerRed,
        fontFamily = FontFamily.Monospace,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, HackerRed)
            .padding(8.dp)
    )
}

@Composable
fun ExerciseBlock(title: String, text: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, HackerGreen)
            .padding(8.dp)
    ) {
        Text(
            text = "[ $title ]",
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
        Text(
            text = text,
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            lineHeight = 20.sp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun OutputBlock(text: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .border(1.dp, Color(0xFF555555))
            .padding(8.dp)
    ) {
        Text(
            text = "OUTPUT:",
            color = Color(0xFF888888),
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp
        )
        Text(
            text = text,
            color = Color(0xFFBBBBBB),
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            lineHeight = 18.sp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
