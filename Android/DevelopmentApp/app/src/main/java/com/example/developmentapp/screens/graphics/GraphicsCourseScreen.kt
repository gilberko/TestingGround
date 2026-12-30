package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.developmentapp.screens.HubBackground

/** The course in order. The course screen, the lesson navigation and the tests all use this list. */
val GRAPHICS_LESSONS: List<Lesson> = listOf(
    lesson01, lesson02, lesson03, lesson04, lesson05, lesson06, lesson07, lesson08, lesson09, lesson10, lesson11, lesson12,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GraphicsCourseScreen(onBack: () -> Unit, onLesson: (Int) -> Unit) {
    HubBackground {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Computer Graphics Minicourse", color = Pal.green, fontFamily = FontFamily.Monospace, fontSize = 16.sp, maxLines = 1,
                        overflow = TextOverflow.Ellipsis) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
                )
            },
            containerColor = Color.Transparent
        ) { inner ->
            Column(
                Modifier.fillMaxSize().padding(inner).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GRAPHICS_LESSONS.forEach { l ->
                    OutlinedButton(
                        onClick = { onLesson(l.number) },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 60.dp),
                        border = BorderStroke(1.dp, Pal.green),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.Black, contentColor = Pal.green)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("Lesson ${l.number} - ${l.title}", fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Medium, fontSize = 13.sp)
                            Text(l.subtitle, color = Color(0xFFB0B0B0), fontSize = 12.sp, lineHeight = 16.sp)
                        }
                    }
                }
            }
        }
    }
}
