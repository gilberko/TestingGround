package com.example.multilang

import android.content.res.AssetManager
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.multilang.course.Block
import com.example.multilang.course.DiagramKind
import com.example.multilang.script.KoreanRomanizer
import com.example.multilang.script.Script

@Composable
fun DiagramView(diagram: Block.Diagram) {
    val rightToLeft = LocalScriptStyle.current.script?.rightToLeft == true
    val direction = if (rightToLeft) LayoutDirection.Rtl else LocalLayoutDirection.current
    CompositionLocalProvider(LocalLayoutDirection provides direction) { DiagramItems(diagram) }
    if (diagram.kind == DiagramKind.STROKES) {
        Text("Stroke data: KanjiVG, CC BY-SA 3.0", style = MaterialTheme.typography.labelSmall)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DiagramItems(diagram: Block.Diagram) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        diagram.items.forEach { item ->
            when (diagram.kind) {
                DiagramKind.BLOCKS -> SyllableBlock(item[0])
                DiagramKind.MOUTH -> Mouth(item[0])
                DiagramKind.STROKES -> StrokeOrder(item[0])
                DiagramKind.SLOTS -> Slot(item.substringBeforeLast(":"), item.substringAfterLast(":"))
            }
        }
    }
}

/** One box of a row: a word or part of a word, and what it is. */
@Composable
private fun Slot(word: String, label: String) {
    Column(
        modifier = Modifier
            .border(1.dp, MaterialTheme.colorScheme.outline, MaterialTheme.shapes.small)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ScriptText(word, fillWidth = false)
        Text(inline(label), style = MaterialTheme.typography.bodySmall)
    }
}

/** Where the letters of one syllable go: first consonant, vowel, and final consonant below. */
@Composable
private fun SyllableBlock(block: Char) {
    val letters = KoreanRomanizer.letters(block)
    val line = MaterialTheme.colorScheme.outline
    val below = letters[1] in listOf("ㅗ", "ㅛ", "ㅜ", "ㅠ", "ㅡ")
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Column(Modifier.size(96.dp).border(1.dp, line)) {
            val cell: @Composable (String, Modifier) -> Unit = { letter, modifier ->
                Box(modifier.border(0.5.dp, line), contentAlignment = Alignment.Center) {
                    Text(letter, style = MaterialTheme.typography.titleLarge)
                }
            }
            if (below) {
                cell(letters[0], Modifier.weight(1f).fillMaxWidth())
                cell(letters[1], Modifier.weight(1f).fillMaxWidth())
            } else {
                Row(Modifier.weight(2f)) {
                    cell(letters[0], Modifier.weight(1f).fillMaxSize())
                    cell(letters[1], Modifier.weight(1f).fillMaxSize())
                }
            }
            letters.getOrNull(2)?.let { cell(it, Modifier.weight(1f).fillMaxWidth()) }
        }
        Text("$block ${Script.KOREAN.romanize(block.toString())}", style = MaterialTheme.typography.titleMedium)
        Text(letters.joinToString(" + "), style = MaterialTheme.typography.bodySmall)
    }
}

private class MouthShape(val width: Float, val height: Float, val note: String)

private val MOUTHS = mapOf(
    'ㅏ' to MouthShape(0.60f, 0.62f, "wide open"),
    'ㅓ' to MouthShape(0.48f, 0.44f, "half open, relaxed"),
    'ㅗ' to MouthShape(0.26f, 0.28f, "small, rounded"),
    'ㅜ' to MouthShape(0.17f, 0.17f, "tight, pushed forward"),
    'ㅡ' to MouthShape(0.66f, 0.09f, "flat, lips apart"),
    'ㅣ' to MouthShape(0.74f, 0.16f, "spread, a smile"),
)

@Composable
private fun Mouth(vowel: Char) {
    val shape = MOUTHS.getValue(vowel)
    val lips = MaterialTheme.colorScheme.error
    val inside = MaterialTheme.colorScheme.onSurface
    Column(Modifier.width(104.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Canvas(Modifier.size(96.dp, 80.dp).semantics { contentDescription = "Mouth for $vowel: ${shape.note}" }) {
            val opening = Size(size.width * shape.width, size.height * shape.height)
            val rim = 9.dp.toPx()
            val outer = Size(opening.width + 2 * rim, opening.height + 2 * rim)
            drawOval(lips, Offset((size.width - outer.width) / 2, (size.height - outer.height) / 2), outer)
            drawOval(inside, Offset((size.width - opening.width) / 2, (size.height - opening.height) / 2), opening)
        }
        Text(
            "$vowel ${Script.KOREAN.romanize(vowel.toString())}",
            style = MaterialTheme.typography.titleMedium,
        )
        Text(shape.note, style = MaterialTheme.typography.bodySmall)
    }
}

/** Kana strokes as SVG paths on a 109 x 109 grid, from assets/strokes/kana.txt. */
private object KanaStrokes {
    private var loaded: Map<Char, List<String>>? = null

    fun of(assets: AssetManager, kana: Char): List<String> {
        val all = loaded ?: assets.open("strokes/kana.txt").bufferedReader().useLines { lines ->
            lines.filter { it.isNotEmpty() && it[0] != '#' }
                .associate { line -> line[0] to line.split("\t").drop(1) }
        }.also { loaded = it }
        return all[kana].orEmpty()
    }
}

@Composable
private fun StrokeOrder(kana: Char) {
    val assets = LocalContext.current.assets
    val strokes = remember(kana) {
        KanaStrokes.of(assets, kana).map { PathParser().parsePathString(it).toPath() }
    }
    val ink = MaterialTheme.colorScheme.onSurface
    val number = MaterialTheme.colorScheme.error
    val measurer = rememberTextMeasurer()
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Canvas(
            Modifier
                .size(100.dp)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant)
                .semantics { contentDescription = "$kana: ${strokes.size} strokes" }
        ) {
            val factor = size.width / 109f
            scale(factor, Offset.Zero) {
                strokes.forEach { drawPath(it, ink, style = Stroke(5f, cap = StrokeCap.Round, join = StrokeJoin.Round)) }
            }
            strokes.forEachIndexed { i, stroke ->
                val label = measurer.measure("${i + 1}", NUMBER_STYLE.copy(color = number))
                drawText(label, topLeft = labelPosition(stroke, factor, label.size.width, label.size.height, size))
            }
        }
        Text(
            "$kana ${Script.JAPANESE.romanize("^$kana")}",
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

private val NUMBER_STYLE = TextStyle(fontSize = 11.sp)

/** Next to the start of the stroke, on the side it is coming from. */
private fun labelPosition(stroke: Path, factor: Float, width: Int, height: Int, box: Size): Offset {
    val measure = PathMeasure().apply { setPath(stroke, false) }
    val start = measure.getPosition(0f)
    val ahead = measure.getPosition(minOf(8f, measure.length))
    val direction = (ahead - start).let { if (it.getDistance() == 0f) Offset(1f, 0f) else it / it.getDistance() }
    val centre = (start - direction * 9f) * factor
    return Offset(
        (centre.x - width / 2f).coerceIn(0f, box.width - width),
        (centre.y - height / 2f).coerceIn(0f, box.height - height),
    )
}
