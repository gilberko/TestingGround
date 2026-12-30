package com.example.multilang

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.multilang.course.Block
import com.example.multilang.course.Course
import com.example.multilang.course.CoursePart
import com.example.multilang.course.ExerciseKind
import com.example.multilang.course.Lesson

@Composable
fun LessonScreen(course: Course, lesson: Lesson, onLessonClick: (Lesson) -> Unit, onBack: () -> Unit) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val tabStates = rememberSaveableStateHolder()
    val index = course.lessons.indexOf(lesson)
    val style = LocalScriptStyle.current
    val review = remember(lesson) { if (style.script == null) emptyList() else course.reviewBefore(lesson) }
    val tabs = lesson.sections.map { it.kind.tabTitle to it.blocks } +
        (if (review.isEmpty()) emptyList() else listOf("Review" to review))

    AppScaffold(
        title = "${lesson.number}. ${lesson.title}",
        actions = { RomanizationToggle() },
        onBack = onBack,
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                val previous = course.lessons.getOrNull(index - 1)
                val next = course.lessons.getOrNull(index + 1)
                TextButton(onClick = { previous?.let(onLessonClick) }, enabled = previous != null) {
                    Text("Previous Lesson")
                }
                TextButton(onClick = { next?.let(onLessonClick) }, enabled = next != null) {
                    Text("Next Lesson")
                }
            }
        },
    ) { innerPadding ->
        Column(Modifier.fillMaxSize().padding(innerPadding)) {
            ScrollableTabRow(selectedTabIndex = tab, edgePadding = 8.dp) {
                tabs.forEachIndexed { i, (title, _) ->
                    Tab(
                        selected = i == tab,
                        onClick = { tab = i },
                        text = { Text(title) },
                    )
                }
            }
            tabStates.SaveableStateProvider(tab) {
                BlockList(tabs[tab].second)
            }
        }
    }
}

@Composable
private fun BlockList(blocks: List<Block>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        blocks.forEachIndexed { i, block ->
            key(i) { BlockView(block) }
        }
    }
}

@Composable
fun PartReviewScreen(part: CoursePart, onBack: () -> Unit) {
    AppScaffold("Part ${part.number} Review", onBack, actions = { RomanizationToggle() }) { innerPadding ->
        BlockList(remember(part) { part.review }, Modifier.padding(innerPadding))
    }
}

@Composable
private fun BlockView(block: Block) {
    when (block) {
        is Block.Heading -> Text(
            inline(block.text, highlight = false),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        is Block.Paragraph -> Text(inline(block.text), style = MaterialTheme.typography.bodyLarge)
        is Block.Bullet -> Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("•", style = MaterialTheme.typography.bodyLarge)
            Text(inline(block.text), style = MaterialTheme.typography.bodyLarge)
        }
        is Block.Table -> TableView(block)
        is Block.Example -> Card(Modifier.fillMaxWidth()) {
            ExampleText(block, Modifier.padding(12.dp))
        }
        is Block.Line -> Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                block.speaker,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            ExampleText(block.text, Modifier.weight(1f))
        }
        is Block.Diagram -> DiagramView(block)
        is Block.Transformation -> TransformationView(block)
        is Block.Mistake -> MistakeView(block)
        is Block.Exercise -> ExerciseView(block)
    }
}

@Composable
private fun ExampleText(example: Block.Example, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        SelectionContainer(Modifier.weight(1f)) {
            Column {
                ScriptText(example.original)
                Text(rich(example.english), style = MaterialTheme.typography.bodyMedium)
            }
        }
        ListenButton(example.original)
    }
}

@Composable
private fun TableView(table: Block.Table) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        BlockView(Block.Heading(table.title))
        OutlinedCard(Modifier.fillMaxWidth()) {
            TableRow(table.header, header = true)
            table.rows.forEach { row ->
                HorizontalDivider()
                TableRow(row, header = false)
            }
        }
    }
}

@Composable
private fun TableRow(cells: List<String>, header: Boolean) {
    val background =
        if (header) Modifier.background(MaterialTheme.colorScheme.surfaceVariant) else Modifier
    Row(
        modifier = background.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        cells.forEach { cell ->
            Text(
                inline(cell, highlight = false),
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (header) FontWeight.Bold else null,
            )
        }
    }
}

@Composable
private fun TransformationView(transformation: Block.Transformation) {
    OutlinedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            BlockView(Block.Heading(transformation.label))
            transformation.steps.forEachIndexed { i, step ->
                if (i > 0) Text("↓", color = MaterialTheme.colorScheme.primary)
                ExampleText(step)
            }
        }
    }
}

@Composable
private fun MistakeView(mistake: Block.Mistake) {
    OutlinedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            ScriptText("✗ " + mistake.wrong, color = MaterialTheme.colorScheme.error)
            ScriptText("✓ " + mistake.right, color = MaterialTheme.colorScheme.primary)
            Text(inline(mistake.why), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun ExerciseView(exercise: Block.Exercise) {
    var chosen by rememberSaveable { mutableStateOf<String?>(null) }
    var revealed by rememberSaveable { mutableStateOf(false) }

    OutlinedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                exercise.kind.title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            val reading = exercise.kind == ExerciseKind.READ
            ScriptText(exercise.question, romanization = !reading)

            // In a drill such as: Which one is "nu"? the romanization of the options would give the answer away.
            val drill = Regex("\"[a-z]+\"").containsMatchIn(exercise.question)
            exercise.options.forEach { option ->
                val answered = chosen != null
                val color = when {
                    answered && option == exercise.answer -> MaterialTheme.colorScheme.primary
                    answered && option == chosen -> MaterialTheme.colorScheme.error
                    else -> MaterialTheme.colorScheme.outline
                }
                OutlinedButton(
                    onClick = { chosen = option },
                    enabled = !answered,
                    border = BorderStroke(if (answered) 2.dp else 1.dp, color),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    val mark = when {
                        answered && option == exercise.answer -> "✓ "
                        answered && option == chosen -> "✗ "
                        else -> ""
                    }
                    ScriptText(
                        mark + option,
                        color = if (answered) color else MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.labelLarge,
                        romanization = answered || !drill,
                    )
                }
            }

            if (exercise.options.isEmpty()) {
                TextButton(onClick = { revealed = !revealed }) {
                    Text(if (revealed) "Hide Answer" else "Show Answer")
                }
                if (revealed && reading) ScriptText(exercise.question, alwaysRomanize = true)
                if (revealed) ScriptText(exercise.answer)
                if (revealed) ListenButton(if (reading) exercise.question else exercise.answer)
            }
            if (revealed || chosen != null) {
                Text(inline(exercise.explanation), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
