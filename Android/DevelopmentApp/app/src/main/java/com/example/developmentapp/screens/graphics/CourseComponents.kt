package com.example.developmentapp.screens.graphics

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.developmentapp.screens.SectionCard
import com.example.developmentapp.screens.SectionTabs

class LessonTab(val title: String, val content: LazyListScope.() -> Unit)
class Lesson(val number: Int, val title: String, val subtitle: String, val tabs: List<LessonTab>)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonScreen(lesson: Lesson, onBackToCourse: () -> Unit, onOpenLesson: (Int) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Lesson ${lesson.number} of ${GRAPHICS_LESSONS.size}", color = Pal.gray,
                            fontFamily = FontFamily.Monospace, fontSize = 11.sp, lineHeight = 14.sp)
                        Text(lesson.title, color = Pal.green, fontFamily = FontFamily.Monospace,
                            fontSize = 16.sp, lineHeight = 20.sp, maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackToCourse) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        bottomBar = {
            Row(
                Modifier.fillMaxWidth().background(Color.Black).navigationBarsPadding().padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                NavButton("Previous\nLesson", lesson.number > 1, Modifier.weight(1f)) { onOpenLesson(lesson.number - 1) }
                NavButton("Back to\nCourse", true, Modifier.weight(1f), onBackToCourse)
                NavButton("Next\nLesson", lesson.number < GRAPHICS_LESSONS.size, Modifier.weight(1f)) { onOpenLesson(lesson.number + 1) }
            }
        },
        containerColor = Color.Black
    ) { inner ->
        SectionTabs(tabs = lesson.tabs.map { it.title }, modifier = Modifier.padding(inner)) { tab ->
            lesson.tabs[tab].content(this)
        }
    }
}

@Composable
private fun NavButton(label: String, enabled: Boolean, modifier: Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick, enabled = enabled, modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(8.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(4.dp),
        border = BorderStroke(1.dp, if (enabled) Pal.green else Pal.dim),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = Pal.green, disabledContentColor = Color(0xFF666666))
    ) {
        Text(label, fontFamily = FontFamily.Monospace, fontSize = 11.sp, lineHeight = 14.sp, textAlign = TextAlign.Center)
    }
}

// ── Text ────────────────────────────────────────────────────────────────

fun LazyListScope.section(title: String, content: @Composable ColumnScope.() -> Unit) =
    item { SectionCard(title) { content() } }

/** **double stars** mark a term that is introduced here. */
fun courseMarkup(t: String): AnnotatedString = buildAnnotatedString {
    t.split("**").forEachIndexed { i, part ->
        if (i % 2 == 1) {
            pushStyle(SpanStyle(color = Pal.yellow, fontWeight = FontWeight.Bold)); append(part); pop()
        } else append(part)
    }
}

@Composable
fun P(text: String) {
    Text(courseMarkup(text), color = Color(0xFFE0E0E0), fontSize = 14.sp, lineHeight = 21.sp,
        modifier = Modifier.padding(bottom = 10.dp))
}

@Composable
fun Bullets(vararg items: String) {
    Column(Modifier.padding(bottom = 10.dp)) {
        items.forEach {
            Row(Modifier.padding(bottom = 5.dp)) {
                Text("•", color = Pal.green, fontSize = 14.sp, lineHeight = 21.sp, modifier = Modifier.width(14.dp))
                Text(courseMarkup(it), color = Color(0xFFE0E0E0), fontSize = 14.sp, lineHeight = 21.sp)
            }
        }
    }
}

@Composable
private fun Note(label: String, color: Color, text: String) {
    Column(
        Modifier.fillMaxWidth().padding(bottom = 10.dp)
            .background(color.copy(alpha = 0.10f), RoundedCornerShape(6.dp))
            .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(6.dp)).padding(10.dp)
    ) {
        Text(label, color = color, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        Text(courseMarkup(text), color = Color(0xFFE0E0E0), fontSize = 13.sp, lineHeight = 19.sp, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable fun History(text: String) = Note("History", Pal.orange, text)
@Composable fun Practice(text: String) = Note("In practice", Pal.blue, text)

fun LazyListScope.summary(vararg points: String) = section("Summary") { Bullets(*points) }

/** A simple table; the first row is the header. */
@Composable
fun Table(weights: List<Float>, vararg rows: List<String>) {
    Column(Modifier.fillMaxWidth().padding(bottom = 10.dp).border(1.dp, Pal.dim, RoundedCornerShape(4.dp))) {
        rows.forEachIndexed { i, row ->
            Row(Modifier.fillMaxWidth().background(if (i == 0) Pal.green.copy(alpha = 0.12f) else if (i % 2 == 0) Color(0xFF202020) else Color.Transparent)
                .padding(horizontal = 6.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                row.forEachIndexed { c, cell ->
                    Text(courseMarkup(cell), Modifier.weight(weights[c]), color = if (i == 0) Pal.green else Color(0xFFE0E0E0),
                        fontWeight = if (i == 0 || c == 0) FontWeight.Bold else FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp)
                }
            }
        }
    }
}

// ── Code ────────────────────────────────────────────────────────────────

private val CODE_TOKEN = Regex(
    "(//[^\\n]*|/\\*[\\s\\S]*?\\*/)|(\"(?:\\\\.|[^\"\\\\])*\")|(?m:^\\s*(#\\w+[^\\n]*))|(\\b\\d[\\w.]*\\b)|(\\b[A-Za-z_]\\w*\\b)")
private val CODE_KEYWORDS = ("if else for while do return break continue switch case default struct class enum const constexpr static " +
    "auto using namespace template typename public private new delete true false nullptr sizeof inline void operator this in out inout " +
    "uniform layout register cbuffer discard").split(" ").toSet()
private val CODE_TYPES = Regex("int|float|double|bool|char|long|short|unsigned|u?int\\d+_t|size_t|(?:float|int|uint|vec|mat)\\d(?:x\\d)?|" +
    "uint|sampler2D|Texture2D|SamplerState|[A-Z][A-Z0-9_]{2,}|(?:ID|ComPtr|D3D|D2D|DXGI)\\w*|std|[A-Z][a-z]+\\w*")

fun highlightCode(code: String): AnnotatedString = buildAnnotatedString {
    append(code)
    CODE_TOKEN.findAll(code).forEach { m ->
        val g = m.groups
        val color = when {
            g[1] != null -> Color(0xFF7F9F7F)
            g[2] != null -> Color(0xFFFFB86C)
            g[3] != null -> Color(0xFFC08CFF)
            g[4] != null -> Color(0xFFFFD54A)
            m.value in CODE_KEYWORDS -> Color(0xFFFF79C6)
            CODE_TYPES.matches(m.value) -> Color(0xFF6CC7FF)
            else -> null
        }
        if (color != null) addStyle(SpanStyle(color = color), m.range.first, m.range.last + 1)
    }
}

@Composable
fun Code(title: String, code: String) {
    Column(Modifier.fillMaxWidth().padding(bottom = 10.dp).background(Color(0xFF0B0E11), RoundedCornerShape(6.dp))
        .border(1.dp, Pal.dim, RoundedCornerShape(6.dp))) {
        Text(title, color = Pal.gray, fontFamily = FontFamily.Monospace, fontSize = 11.sp,
            modifier = Modifier.padding(start = 10.dp, top = 8.dp, end = 10.dp))
        val shown = remember(code) { highlightCode(code.trimIndent().trim()) }
        Text(shown, color = Color(0xFFDCDCDC), fontFamily = FontFamily.Monospace, fontSize = 11.sp, lineHeight = 16.sp,
            softWrap = false, modifier = Modifier.testTag("code").horizontalScroll(rememberScrollState()).padding(10.dp))
    }
}

// ── Figures ─────────────────────────────────────────────────────────────

/** A drawing 320 units wide and [height] units high, with a caption below. */
@Composable
fun Figure(caption: String, height: Int, modifier: Modifier = Modifier, draw: Fig.() -> Unit) {
    val tm = rememberTextMeasurer(cacheSize = 64)
    Column(Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        Canvas(
            Modifier.fillMaxWidth().aspectRatio(320f / height).background(Pal.panel, RoundedCornerShape(6.dp))
                .border(1.dp, Pal.dim, RoundedCornerShape(6.dp)).clipToBounds().testTag("figure")
                .semantics { contentDescription = "Illustration: " + caption.replace("**", "") }.then(modifier)
        ) { Fig(this, tm, size.width / 320f, height.toFloat()).draw() }
        Text(courseMarkup(caption), color = Color(0xFFB0B0B0), fontStyle = FontStyle.Italic, fontSize = 12.sp, lineHeight = 16.sp,
            modifier = Modifier.padding(top = 5.dp))
    }
}

/** A figure with points that can be dragged. Touches away from the points still scroll the page. */
@Composable
fun DragFigure(caption: String, height: Int, points: List<Offset>, onMove: (Int, Offset) -> Unit, draw: Fig.() -> Unit) {
    val current by rememberUpdatedState(points)
    val move by rememberUpdatedState(onMove)
    Figure(caption, height, Modifier.pointerInput(height) {
        awaitEachGesture {
            val down = awaitFirstDown()
            val k = 320f / size.width
            val p = down.position * k
            val i = current.indices.minByOrNull { (current[it] - p).getDistance() } ?: return@awaitEachGesture
            if ((current[i] - p).getDistance() > 32f) return@awaitEachGesture
            down.consume()
            while (true) {
                val c = awaitPointerEvent().changes.firstOrNull { it.id == down.id } ?: break
                if (!c.pressed) break
                val q = c.position * k
                move(i, Offset(q.x.coerceIn(6f, 314f), q.y.coerceIn(6f, height - 6f)))
                c.consume()
            }
        }
    }, draw)
}

// ── Demo controls ───────────────────────────────────────────────────────

@Composable fun floatState(v: Float): MutableFloatState = rememberSaveable { mutableFloatStateOf(v) }
@Composable fun intState(v: Int): MutableIntState = rememberSaveable { mutableIntStateOf(v) }
@Composable fun boolState(v: Boolean): MutableState<Boolean> = rememberSaveable { mutableStateOf(v) }

@Composable
fun LabeledSlider(label: String, state: MutableFloatState, range: ClosedFloatingPointRange<Float>,
                  steps: Int = 0, show: (Float) -> String = { "%.2f".format(java.util.Locale.US, it) }) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.width(96.dp), color = Pal.white, fontSize = 12.sp, lineHeight = 15.sp)
        Slider(state.floatValue, { state.floatValue = it },
            Modifier.weight(1f).semantics { contentDescription = label; stateDescription = show(state.floatValue) },
            valueRange = range, steps = steps,
            colors = SliderDefaults.colors(thumbColor = Pal.green, activeTrackColor = Pal.green, inactiveTrackColor = Pal.dim))
        Text(show(state.floatValue), Modifier.width(58.dp), color = Pal.green, fontFamily = FontFamily.Monospace, fontSize = 11.sp, textAlign = TextAlign.End)
    }
}

@Composable
fun Choice(state: MutableIntState, vararg labels: String) {
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(bottom = 6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        labels.forEachIndexed { i, l -> DemoButton(l, state.intValue == i) { state.intValue = i } }
    }
}

@Composable
fun DemoButton(label: String, selected: Boolean = false, onClick: () -> Unit) {
    OutlinedButton(onClick, shape = RoundedCornerShape(6.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 2.dp),
        border = BorderStroke(1.dp, if (selected) Pal.green else Pal.gray),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (selected) Pal.green.copy(alpha = 0.2f) else Color.Transparent,
            contentColor = if (selected) Pal.green else Pal.white)
    ) { Text(label, fontSize = 12.sp) }
}

@Composable
fun TryIt(text: String) {
    Text("Try it: $text", color = Pal.green, fontSize = 13.sp, lineHeight = 18.sp, modifier = Modifier.padding(bottom = 8.dp))
}

/** Calls onFrame with the seconds since the last frame while running. Stops when scrolled away. */
@Composable
fun FrameLoop(running: Boolean, onFrame: (Float) -> Unit) {
    val f by rememberUpdatedState(onFrame)
    LaunchedEffect(running) {
        if (!running) return@LaunchedEffect
        var last = withFrameNanos { it }
        while (true) withFrameNanos { now -> f(((now - last) / 1e9f).coerceAtMost(0.05f)); last = now }
    }
}

/** Holds a simulation. A changed parameter starts it again while it is paused; Play and Pause keep its state. */
class Sim<T>(var value: T, var key: Any)

@Composable
fun <T> rememberSim(key: Any, running: Boolean, make: () -> T): Sim<T> {
    val s = remember { Sim(make(), key) }
    if (s.key != key) { if (!running) s.value = make(); s.key = key }
    return s
}

@Composable fun Gap(h: Int = 8) = Spacer(Modifier.height(h.dp))
