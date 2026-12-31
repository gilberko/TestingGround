package com.example.multilang

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.multilang.course.Course
import com.example.multilang.course.CoursePart
import com.example.multilang.course.Lesson
import com.example.multilang.ui.theme.MultiLangTheme

/** A screen with a title and, when [onBack] is given, a Back button. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    title: String,
    onBack: (() -> Unit)?,
    bottomBar: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    if (onBack != null) TextButton(onClick = onBack) { Text("Back") }
                },
                actions = actions,
            )
        },
        bottomBar = bottomBar,
        content = content,
    )
}

/** A screen that is a scrolling list of buttons. */
@Composable
private fun MenuScreen(
    title: String,
    onBack: (() -> Unit)?,
    content: @Composable ColumnScope.() -> Unit,
) {
    AppScaffold(title, onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content,
        )
    }
}

@Composable
private fun MenuButton(
    title: String,
    details: String? = null,
    modifier: Modifier = Modifier.fillMaxWidth(),
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        contentPadding = PaddingValues(horizontal = if (details == null) 8.dp else 20.dp, vertical = 12.dp),
        modifier = modifier.heightIn(min = 56.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = if (details == null) Alignment.CenterHorizontally else Alignment.Start,
        ) {
            Text(
                inline(title),
                style = MaterialTheme.typography.titleMedium,
                textAlign = if (details == null) TextAlign.Center else null,
            )
            if (details != null) Text(inline(details, highlight = false), style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun HomeScreen(onLanguageClick: (Language) -> Unit) {
    MenuScreen(stringResource(R.string.app_name), onBack = null) {
        Language.entries.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                pair.forEach { language ->
                    MenuButton(language.displayName, modifier = Modifier.weight(1f).fillMaxHeight()) {
                        onLanguageClick(language)
                    }
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun LanguageScreen(language: Language, onMiniCourseClick: () -> Unit, onBack: () -> Unit) {
    MenuScreen(language.displayName, onBack) {
        MenuButton("Mini Course", onClick = onMiniCourseClick)
    }
}

@Composable
fun CourseScreen(title: String, course: Course, onPartClick: (CoursePart) -> Unit, onBack: () -> Unit) {
    MenuScreen(title, onBack) {
        course.parts.forEach { part ->
            MenuButton(
                title = "Part ${part.number} – ${part.title}",
                details = "Lessons ${part.lessons.first().number}–${part.lessons.last().number} · ${part.level}",
            ) { onPartClick(part) }
        }
    }
}

@Composable
fun PartScreen(
    part: CoursePart,
    onLessonClick: (Lesson) -> Unit,
    onReviewClick: () -> Unit,
    onBack: () -> Unit,
) {
    MenuScreen("Part ${part.number} – ${part.title}", onBack) {
        part.lessons.forEach { lesson ->
            MenuButton("${lesson.number}. ${lesson.title}", lesson.topics) { onLessonClick(lesson) }
        }
        MenuButton("Part ${part.number} Review", "Exercises from all the lessons of this part", onClick = onReviewClick)
    }
}

@Composable
fun LoadingScreen(title: String, onBack: () -> Unit) {
    AppScaffold(title, onBack) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun NotAvailableScreen(language: Language, onBack: () -> Unit) {
    AppScaffold(language.displayName, onBack) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
            Text("Not Available Yet", style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    MultiLangTheme { HomeScreen(onLanguageClick = {}) }
}

@Preview(showBackground = true)
@Composable
private fun NotAvailableScreenPreview() {
    MultiLangTheme { NotAvailableScreen(language = Language.YIDDISH, onBack = {}) }
}
