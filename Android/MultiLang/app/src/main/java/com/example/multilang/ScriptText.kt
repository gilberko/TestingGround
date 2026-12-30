package com.example.multilang

import android.content.Context
import android.speech.tts.TextToSpeech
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

/** How the open language is written: its script, if it needs a romanization, and its voice. */
class ScriptStyle(
    val script: Script? = null,
    val showRomanization: Boolean = true,
    val onToggle: () -> Unit = {},
    val speaker: Speaker? = null,
)

val LocalScriptStyle = compositionLocalOf { ScriptStyle() }

/** Turns **bold** markup into bold text. */
fun rich(text: String): AnnotatedString = buildAnnotatedString {
    text.split("**").forEachIndexed { i, piece ->
        if (i % 2 == 1) withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(piece) } else append(piece)
    }
}

/** English prose, with a romanization after every stretch of the language's own script. */
@Composable
fun inline(text: String, highlight: Boolean = true): AnnotatedString {
    val style = LocalScriptStyle.current
    val script = style.script ?: return rich(text)
    return remember(text, style.showRomanization, script, highlight) {
        buildAnnotatedString {
            var done = 0
            script.stretches(text).forEach { range ->
                append(rich(text.substring(done, range.first)))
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
            append(rich(text.substring(done)))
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
    val script = style.script ?: return
    val speaker = style.speaker ?: return
    if (!speaker.ready || !script.appearsIn(text)) return
    TextButton(onClick = { speaker.speak(script.spoken(text)) }) { Text("Listen") }
}

/** The phone's own speech engine, a synthetic voice. */
class Speaker(context: Context, script: Script) {
    var ready by mutableStateOf(false)
        private set
    private var released = false
    private lateinit var engine: TextToSpeech

    init {
        engine = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS && !released) {
                ready = engine.setLanguage(script.locale) >= TextToSpeech.LANG_AVAILABLE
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
fun rememberSpeaker(script: Script?): Speaker? {
    val context = LocalContext.current
    val speaker = remember(script) { script?.let { Speaker(context, it) } }
    DisposableEffect(speaker) { onDispose { speaker?.release() } }
    return speaker
}
