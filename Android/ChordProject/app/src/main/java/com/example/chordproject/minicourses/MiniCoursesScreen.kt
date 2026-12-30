package com.example.chordproject.minicourses

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private const val NO_LESSON = -1
private val ButtonBlue = Color(0xFF1F3A5F)
private val LinkBlue = Color(0xFF90CAF9)

@Composable
fun MiniCoursesScreen(onDismiss: () -> Unit) {
    var courseId by rememberSaveable { mutableStateOf<String?>(null) }
    var lessonIndex by rememberSaveable { mutableIntStateOf(NO_LESSON) }

    val course = ALL_MINI_COURSES.firstOrNull { it.id == courseId }
    val lesson = course?.lessons?.getOrNull(lessonIndex)

    val goBack = {
        when {
            lesson != null -> lessonIndex = NO_LESSON
            course != null -> courseId = null
            else -> onDismiss()
        }
    }
    BackHandler(onBack = goBack)

    // Kept here so the lesson list is where it was when returning from a lesson
    val courseScroll = key(courseId) { rememberScrollState() }

    Box(Modifier.fillMaxSize().background(Color(0xFF121212)).safeDrawingPadding()) {
        Column(Modifier.fillMaxSize()) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1F1F1F))
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeaderButton("← Back", goBack)
                Text(
                    course?.title ?: "Mini Courses",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
                )
                if (course != null) HeaderButton("Home", onDismiss)
            }
            when {
                lesson != null -> key(courseId, lessonIndex) {
                    LessonPage(
                        lesson = lesson,
                        onPrevious = if (lessonIndex > 0) ({ lessonIndex-- }) else null,
                        onNext = if (lessonIndex < course.lessons.lastIndex) ({ lessonIndex++ }) else null
                    )
                }
                course != null -> CoursePage(course, courseScroll) { lessonIndex = it }
                else -> CourseSelection { courseId = it }
            }
        }
    }
}

@Composable
private fun HeaderButton(text: String, onClick: () -> Unit) {
    TextButton(onClick = onClick, colors = ButtonDefaults.textButtonColors(contentColor = LinkBlue)) { Text(text) }
}

@Composable
private fun CourseSelection(onSelect: (String) -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Select a course", color = Color(0xFFA0A0A0), style = MaterialTheme.typography.bodyMedium)
        ALL_MINI_COURSES.forEach { course ->
            WideButton(course.title, course.subtitle) { onSelect(course.id) }
        }
    }
}

@Composable
private fun CoursePage(course: MiniCourse, scroll: ScrollState, onSelect: (Int) -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(scroll).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(course.intro, color = Color(0xFFD6D6D6), style = MaterialTheme.typography.bodyMedium)
        var index = 0
        course.sections.forEach { section ->
            section.title?.let {
                Text(
                    it,
                    color = LinkBlue,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 14.dp)
                )
            }
            section.lessons.forEach { lesson ->
                val target = index++
                WideButton(lesson.fullTitle, null) { onSelect(target) }
            }
        }
    }
}

@Composable
private fun WideButton(title: String, subtitle: String?, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue, contentColor = Color.White)
    ) {
        Column(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            subtitle?.let { Text(it, color = Color(0xFFC8D6E5), style = MaterialTheme.typography.bodySmall) }
        }
    }
}

@Composable
private fun LessonPage(lesson: Lesson, onPrevious: (() -> Unit)?, onNext: (() -> Unit)?) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text(
            lesson.fullTitle,
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        lesson.blocks.forEach { LessonBlockView(it) }
        Row(
            Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            NavButton("← Previous", onPrevious)
            NavButton("Next →", onNext)
        }
    }
}

@Composable
private fun NavButton(text: String, onClick: (() -> Unit)?) {
    Button(
        onClick = { onClick?.invoke() },
        enabled = onClick != null,
        colors = ButtonDefaults.buttonColors(
            containerColor = ButtonBlue,
            contentColor = Color.White,
            disabledContainerColor = Color(0xFF2A2A2A),
            disabledContentColor = Color(0xFF777777)
        )
    ) { Text(text) }
}
