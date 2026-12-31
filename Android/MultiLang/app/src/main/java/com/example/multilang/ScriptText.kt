package com.example.multilang

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.text.withStyle
import com.example.multilang.script.Script
import java.util.Locale

/** How the open language is written: its script, if it needs a romanization, and its voice. */
class ScriptStyle(
    val script: Script? = null,
    val showRomanization: Boolean = true,
    val onToggle: () -> Unit = {},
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

private fun rich(text: String, dark: Boolean): AnnotatedString = buildAnnotatedString {
    text.replace(FRENCH_SPACE, "\u00A0").split("**").forEachIndexed { i, piece ->
        withStyle(SpanStyle(fontWeight = if (i % 2 == 1) FontWeight.Bold else null)) {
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
    return remember(text, style.showRomanization, script, highlight, dark) {
        buildAnnotatedString {
            var done = 0
            script.stretches(text).forEach { range ->
                append(rich(text.substring(done, range.first), dark))
                val piece = text.substring(range)
                val weight = if (highlight) FontWeight.Bold else null
                withStyle(SpanStyle(fontWeight = weight, localeList = script.localeList)) {
                    append(script.display(piece))
                }
                // A lone っ, ー or kanji has no sound of its own to show.
                if (style.showRomanization && script.hasSound(piece)) {
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append(" " + script.romanize(piece)) }
                }
                done = range.last + 1
            }
            append(rich(text.substring(done), dark))
        }
    }
}

/** A word or sentence of the language, with its romanization on a line of its own. */
@Composable
fun ScriptText(
    text: String,
    color: Color = Color.Unspecified,
    style: TextStyle = MaterialTheme.typography.titleMedium,
    romanization: Boolean = true,
    alwaysRomanize: Boolean = false,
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
        Text(rich(script.display(text)), style = style.copy(localeList = script.localeList), color = color)
        if (script.hasSound(text) && (alwaysRomanize || romanization && scriptStyle.showRomanization)) {
            Text(
                rich(script.romanize(text)),
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = color,
            )
        }
    }
}

/** An English sentence about a word, unlike a word with a short note in brackets after it. */
private fun isMostlyEnglish(text: String) =
    Regex("[A-Za-z]{2,}").findAll(text.replace(Regex("\\([^)]*\\)"), "")).take(2).count() == 2

private val Script.localeList get() = LocaleList(locale.toLanguageTag())

/** Hides the romanization for reading practice, or shows it again. */
@Composable
fun RomanizationToggle() {
    val style = LocalScriptStyle.current
    if (style.script == null) return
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
