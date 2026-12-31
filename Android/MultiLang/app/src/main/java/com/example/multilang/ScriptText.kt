package com.example.multilang

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.withStyle
import com.example.multilang.script.Script
import java.util.Locale

/** How the open language is written: its script, if it needs a romanization, and its voice. */
class ScriptStyle(
    val script: Script? = null,
    val showRomanization: Boolean = true,
    val onToggle: () -> Unit = {},
    val showPhonetic: Boolean = true,
    val onTogglePhonetic: () -> Unit = {},
    val speaker: Speaker? = null,
)

val LocalScriptStyle = compositionLocalOf { ScriptStyle() }

/** Marks a grammatical case, as in {A:den Jungen}: Nominative, Accusative, Dative or Genitive. */
private val CASE = Regex("\\{([NADG]):([^}]*)\\}")

/** The colour of each case on a light and on a dark background. */
private val CASE_COLORS = mapOf(
    "N" to (Color(0xFF1558B0) to Color(0xFF9CC3FF)),
    "A" to (Color(0xFFB3261E) to Color(0xFFFFB0A8)),
    "D" to (Color(0xFF1B6E33) to Color(0xFF8FDCA2)),
    "G" to (Color(0xFF7A3E9D) to Color(0xFFDDB3F5)),
)

/** The text without its markup. */
fun plain(text: String): String = text.replace(CASE) { it.groupValues[2] }.replace("**", "")

/** Turns **bold** and {A:case} markup into bold and coloured text. */
@Composable
fun rich(text: String): AnnotatedString = rich(text, isSystemInDarkTheme())

/** French puts a space inside « » and before ? ! : ; that must not start a new line. */
private val FRENCH_SPACE = Regex("(?<=«) | (?=[?!:;»])")

/** With [bold], [text] starts in the middle of a bold passage. */
private fun rich(text: String, dark: Boolean, bold: Boolean = false): AnnotatedString = buildAnnotatedString {
    text.replace(FRENCH_SPACE, "\u00A0").split("**").forEachIndexed { i, piece ->
        withStyle(SpanStyle(fontWeight = if ((i % 2 == 1) != bold) FontWeight.Bold else null)) {
            var done = 0
            CASE.findAll(piece).forEach { case ->
                append(piece.substring(done, case.range.first))
                val (light, onDark) = CASE_COLORS.getValue(case.groupValues[1])
                withStyle(SpanStyle(color = if (dark) onDark else light, fontWeight = FontWeight.Bold)) {
                    append(case.groupValues[2])
                }
                done = case.range.last + 1
            }
            append(piece.substring(done))
        }
    }
}

/** English prose, with a romanization after every stretch of the language's own script. */
@Composable
fun inline(text: String, highlight: Boolean = true): AnnotatedString {
    val style = LocalScriptStyle.current
    val script = style.script ?: return rich(text)
    val dark = isSystemInDarkTheme()
    return remember(text, style.showRomanization, style.showPhonetic, script, highlight, dark) {
        inline(text, script, style.showRomanization, highlight, dark, style.showPhonetic)
    }
}

internal fun inline(
    text: String,
    script: Script,
    showRomanization: Boolean,
    highlight: Boolean = true,
    dark: Boolean = false,
    showPhonetic: Boolean = true,
): AnnotatedString = buildAnnotatedString {
    var done = 0
    fun english(end: Int) =
        append(rich(text.substring(done, end), dark, bold = text.substring(0, done).split("**").size % 2 == 0))
    script.stretches(text).forEach { range ->
        english(range.first)
        val piece = text.substring(range)
        val weight = if (highlight) FontWeight.Bold else null
        withStyle(SpanStyle(fontWeight = weight, localeList = script.localeList)) {
            // Isolated, so that Arabic next to other Arabic keeps to the order of the English sentence.
            append(if (script.rightToLeft) "\u2068${script.display(piece)}\u2069" else script.display(piece))
        }
        // A lone っ, ー or kanji has no sound of its own to show.
        val latin = if (script.hasSound(piece)) script.latin(piece, showRomanization, showPhonetic) else emptyList()
        if (latin.isNotEmpty()) {
            withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append(" " + latin.joinToString(" · ")) }
        }
        done = range.last + 1
    }
    english(text.length)
}

/** The lines in Latin letters that are switched on. The second one only when it differs from the first. */
private fun Script.latin(text: String, romanization: Boolean, phonetic: Boolean): List<String> =
    listOfNotNull(if (romanization) romanize(text) else null, if (phonetic) phonetic(text) else null).distinct()

/** A word or sentence of the language, with its romanization on a line of its own. */
@Composable
fun ScriptText(
    text: String,
    color: Color = Color.Unspecified,
    style: TextStyle = MaterialTheme.typography.titleMedium,
    romanization: Boolean = true,
    alwaysRomanize: Boolean = false,
    fillWidth: Boolean = true,
) {
    val scriptStyle = LocalScriptStyle.current
    val script = scriptStyle.script
    if (script == null || !script.appearsIn(text)) {
        Text(rich(text), style = style, color = color)
        return
    }
    if (isMostlyEnglish(text)) {
        Text(inline(text, highlight = false), style = style, color = color)
        return
    }
    Column {
        Text(
            rich(if (script.rightToLeft) script.display(text).replace(NOTE, "\u2066$0\u2069") else script.display(text)),
            modifier = if (script.rightToLeft && fillWidth) Modifier.fillMaxWidth() else Modifier,
            style = style.copy(
                localeList = script.localeList,
                textDirection = if (script.rightToLeft) TextDirection.Rtl else style.textDirection,
            ),
            color = color,
        )
        val latin = when {
            !script.hasSound(text) || !alwaysRomanize && !romanization -> emptyList()
            alwaysRomanize -> script.latin(text, romanization = true, phonetic = true)
            else -> script.latin(text, scriptStyle.showRomanization, scriptStyle.showPhonetic)
        }
        latin.forEach {
            Text(
                rich(it),
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = color,
            )
        }
    }
}

/** An English note in brackets, kept together inside a right-to-left line. */
private val NOTE = Regex("\\([^)]*[A-Za-z][^)]*\\)")

/** An English sentence about a word, unlike a word with a short note in brackets after it. */
private fun isMostlyEnglish(text: String) =
    Regex("[A-Za-z]{2,}").findAll(text.replace(Regex("\\([^)]*\\)|《[^》]*》"), "")).take(2).count() == 2

private val Script.localeList get() = LocaleList(locale.toLanguageTag())

/** Hides the romanization for reading practice, or shows it again. */
@Composable
fun RomanizationToggle() {
    val style = LocalScriptStyle.current
    if (style.script == null) return
    if (style.script == Script.ARABIC) {
        var open by remember { mutableStateOf(false) }
        TextButton(onClick = { open = true }) { Text("abc") }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            DropdownMenuItem(
                text = { Text("Arabizi (mar7aba)") },
                onClick = style.onToggle,
                leadingIcon = { Checkbox(style.showRomanization, onCheckedChange = null) },
            )
            DropdownMenuItem(
                text = { Text("Pronunciation (marḥaba)") },
                onClick = style.onTogglePhonetic,
                leadingIcon = { Checkbox(style.showPhonetic, onCheckedChange = null) },
            )
        }
        return
    }
    TextButton(onClick = style.onToggle) {
        Text(if (style.showRomanization) "Hide abc" else "Show abc")
    }
}

/** Reads [text] aloud. Not shown when the phone has no voice for the language. */
@Composable
fun ListenButton(text: String) {
    val style = LocalScriptStyle.current
    val script = style.script
    val speaker = style.speaker ?: return
    if (!speaker.ready || script?.appearsIn(text) == false) return
    TextButton(onClick = { speaker.speak(plain(script?.spoken(text) ?: text)) }) { Text("Listen") }
}

/** The phone's own speech engine, a synthetic voice. */
class Speaker(context: Context, voice: Locale) {
    var ready by mutableStateOf(false)
        private set
    private var released = false
    private lateinit var engine: TextToSpeech

    init {
        engine = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS && !released) {
                // A Brazilian voice would teach the wrong sounds for European Portuguese.
                val needed =
                    if (voice.language == "pt") TextToSpeech.LANG_COUNTRY_AVAILABLE else TextToSpeech.LANG_AVAILABLE
                ready = engine.setLanguage(voice) >= needed
                engine.setSpeechRate(0.8f)
            }
        }
    }

    fun speak(text: String) {
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "example")
    }

    fun release() {
        released = true
        ready = false
        engine.shutdown()
    }
}

@Composable
fun rememberSpeaker(voice: Locale?): Speaker? {
    val context = LocalContext.current
    val speaker = remember(voice) { voice?.let { Speaker(context, it) } }
    DisposableEffect(speaker) { onDispose { speaker?.release() } }
    return speaker
}
