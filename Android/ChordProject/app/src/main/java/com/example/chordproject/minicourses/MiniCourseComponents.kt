package com.example.chordproject.minicourses

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chordproject.ChordDiagram
import com.example.chordproject.ChordVoicing

private val Accent = Color(0xFF90CAF9)
private val BodyColor = Color(0xFFD6D6D6)
private val Muted = Color(0xFFA0A0A0)
private val Panel = Color(0xFF1E1E1E)
private val RootColor = Color(0xFF66BB6A)
private val LineColor = Color(0xFF777777)

@Composable
fun LessonBlockView(block: LessonBlock) {
    when (block) {
        is LessonBlock.Heading -> Text(
            block.text,
            color = Accent,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 18.dp, bottom = 6.dp)
        )
        is LessonBlock.Para -> Body(block.text, Modifier.padding(bottom = 8.dp))
        is LessonBlock.Bullets -> Column(Modifier.padding(bottom = 8.dp)) {
            block.items.forEach { ListRow("•", it) }
        }
        is LessonBlock.Tab -> TabView(block)
        is LessonBlock.ChordChart -> ChordChartView(block)
        is LessonBlock.Chords -> ChordsView(block)
        is LessonBlock.Fretboard -> FretboardView(block)
        is LessonBlock.Beats -> BeatsView(block)
        is LessonBlock.Practice -> PracticeView(block)
        is LessonBlock.Goal -> Column(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, RootColor, RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Text("Goal", color = RootColor, fontWeight = FontWeight.Bold)
            Body(block.text)
        }
    }
}

@Composable
private fun Body(text: String, modifier: Modifier = Modifier) {
    Text(
        buildAnnotatedString {
            if ("::" in text) {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color.White)) {
                    append(text.substringBefore("::") + ":")
                }
                append(text.substringAfter("::"))
            } else append(text)
        },
        color = BodyColor,
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier
    )
}

@Composable
private fun ListRow(marker: String, text: String) {
    Row(Modifier.padding(bottom = 6.dp)) {
        Text(marker, color = Accent, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(end = 8.dp))
        Body(text, Modifier.weight(1f))
    }
}

@Composable
private fun Caption(text: String) {
    if (text.isNotEmpty()) {
        Text(
            text,
            color = Color.White,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
        )
    }
}

@Composable
private fun TuningNote(tuning: Tuning) {
    tuning.note?.let {
        Text(
            it,
            color = Color(0xFFFFB74D),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(bottom = 4.dp)
        )
    }
}

@Composable
private fun TabView(tab: LessonBlock.Tab) {
    Column(Modifier.padding(bottom = 10.dp)) {
        Caption(tab.caption)
        TuningNote(tab.tuning)
        Text(
            tab.lines.joinToString("\n"),
            color = Color(0xFFFFE082),
            fontFamily = FontFamily.Monospace,
            fontSize = 14.sp,
            lineHeight = 19.sp,
            softWrap = false,
            modifier = Modifier
                .fillMaxWidth()
                .background(Panel, RoundedCornerShape(6.dp))
                .horizontalScroll(rememberScrollState())
                .padding(12.dp)
                .semantics { contentDescription = "Tablature. Notes: ${tab.notes}" }
        )
        Text(
            "Notes: ${tab.notes}",
            color = Muted,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
private fun ChordChartView(chart: LessonBlock.ChordChart) {
    val columns = chart.rows.maxOf { it.size }
    Column(Modifier.padding(bottom = 10.dp)) {
        Caption(chart.caption)
        chart.rows.forEach { row ->
            Row(Modifier.fillMaxWidth()) {
                repeat(columns) { i ->
                    Text(
                        row.getOrElse(i) { "" },
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .weight(1f)
                            .background(Panel)
                            .border(0.5.dp, LineColor)
                            .padding(vertical = 10.dp, horizontal = 2.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChordsView(block: LessonBlock.Chords) {
    Column(Modifier.padding(bottom = 10.dp)) {
        Caption(block.caption)
        TuningNote(block.tuning)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            block.chords.forEach { chord ->
                val base = if (chord.frets.max() <= 5) 1 else chord.frets.filter { it > 0 }.min()
                val stringNames = block.tuning.strings.asReversed()
                Column(Modifier.width(144.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(chord.name, color = Color.White, fontWeight = FontWeight.Bold)
                    ChordDiagram(
                        ChordVoicing(
                            chordNotes(chord.name).joinToString(" "),
                            chord.frets.toIntArray(),
                            baseFret = base
                        ),
                        stringNames
                    )
                }
            }
        }
    }
}

@Composable
private fun FretboardView(neck: LessonBlock.Fretboard) {
    val positions = neckNotes(neck.notes, neck.frets, neck.tuning)
    val strings = neck.tuning.strings
    val description = strings.withIndex().joinToString(". ") { (i, s) ->
        val name = if (i == 0) "high $s" else s
        "$name string: " + positions.filter { it.string == i }.joinToString { "${it.name} at fret ${it.fret}" }
    }
    val hasOpen = neck.frets.first == 0
    Column(Modifier.padding(bottom = 10.dp)) {
        Caption(neck.caption)
        TuningNote(neck.tuning)
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val columns = neck.frets.count()
            val neededWidth = 28.dp + 40.dp * columns
            val canvasWidth = if (neededWidth > maxWidth) neededWidth else maxWidth
            Row(Modifier.horizontalScroll(rememberScrollState())) {
                Canvas(
                    Modifier
                        .width(canvasWidth)
                        .height(200.dp)
                        .semantics { contentDescription = "Fretboard. $description" }
                ) {
                    val left = 28.dp.toPx()
                    val top = 16.dp.toPx()
                    val stringGap = 29.dp.toPx()
                    val bottom = top + 5 * stringGap
                    val fretWidth = (size.width - left) / columns
                    val gridLeft = if (hasOpen) left + fretWidth else left
                    val textPaint = android.graphics.Paint().apply {
                        isAntiAlias = true
                        textAlign = android.graphics.Paint.Align.CENTER
                        textSize = 11.dp.toPx()
                    }
                    fun label(text: String, x: Float, y: Float, color: Color) = drawIntoCanvas {
                        textPaint.color = color.toArgb()
                        it.nativeCanvas.drawText(text, x, y + 4.dp.toPx(), textPaint)
                    }

                    // Frets; the nut is thick when open strings are shown
                    for (i in 0..columns) {
                        val x = left + i * fretWidth
                        if (x < gridLeft - 1f) continue
                        val isNut = neck.frets.first <= 1 && x - gridLeft < 1f
                        drawLine(LineColor, Offset(x, top), Offset(x, bottom), (if (isNut) 4 else 1).dp.toPx())
                    }
                    strings.forEachIndexed { i, s ->
                        val y = top + i * stringGap
                        drawLine(LineColor, Offset(gridLeft, y), Offset(size.width, y), 1.dp.toPx())
                        label(s, 8.dp.toPx(), y, Muted)
                    }
                    neck.frets.forEachIndexed { i, fret ->
                        label("$fret", left + (i + 0.5f) * fretWidth, bottom + 24.dp.toPx(), Muted)
                    }

                    val r = 11.dp.toPx()
                    positions.forEach { note ->
                        val c = Offset(left + (note.fret - neck.frets.first + 0.5f) * fretWidth, top + note.string * stringGap)
                        when {
                            pitchClass(note.name) == pitchClass(neck.root) -> {
                                drawRoundRect(RootColor, c - Offset(r, r), Size(r * 2, r * 2), CornerRadius(3.dp.toPx()))
                                label(note.name, c.x, c.y, Color.Black)
                            }
                            neck.chordTones.any { pitchClass(it) == pitchClass(note.name) } -> {
                                drawCircle(Accent, r, c)
                                label(note.name, c.x, c.y, Color.Black)
                            }
                            else -> {
                                drawCircle(Color(0xFF121212), r, c)
                                drawCircle(Muted, r, c, style = Stroke(1.5.dp.toPx()))
                                label(note.name, c.x, c.y, Color.White)
                            }
                        }
                    }
                }
            }
        }
        Text(
            "Green square = root (${neck.root}). Blue circle = chord tone. Outline = other scale note.",
            color = Muted,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun BeatsView(beats: LessonBlock.Beats) {
    val perRow = if (beats.counts.size == 12) 6 else beats.counts.size
    Column(Modifier.padding(bottom = 10.dp)) {
        Caption(beats.caption)
        beats.counts.withIndex().chunked(perRow).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                row.forEach { (i, count) ->
                    val accented = i in beats.accents
                    Column(
                        Modifier
                            .weight(1f)
                            .semantics(mergeDescendants = true) {
                                contentDescription = if (accented) "$count, accent" else count
                            },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(if (accented) ">" else " ", color = Color(0xFFFFB74D), fontWeight = FontWeight.Bold)
                        Text(
                            count,
                            color = if (accented) Color.Black else BodyColor,
                            fontWeight = if (accented) FontWeight.ExtraBold else FontWeight.Normal,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(if (accented) Color(0xFFFFB74D) else Panel, RoundedCornerShape(4.dp))
                                .padding(vertical = 8.dp)
                        )
                    }
                }
            }
        }
        Text("> marks an accent.", color = Muted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun PracticeView(practice: LessonBlock.Practice) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(top = 14.dp, bottom = 6.dp)
            .background(Color(0xFF1F3A5F), RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Text("Practice", color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        if (practice.tempo.isNotEmpty()) {
            Text(
                "Metronome: ${practice.tempo}",
                color = Color(0xFFFFE082),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 6.dp)
            )
        }
        practice.steps.forEachIndexed { i, step -> ListRow("${i + 1}.", step) }
    }
}
