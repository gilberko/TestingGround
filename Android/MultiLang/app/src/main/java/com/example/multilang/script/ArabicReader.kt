package com.example.multilang.script

/**
 * Palestinian Arabic. Its spelling does not show the short vowels, so the course files give the Arabizi after
 * every word or sentence: بشوف الولد.《bshoof il-walad.》 The pronunciation line comes from the Arabizi.
 *
 * In the Arabizi, ay and aw before a consonant are the long vowels ē and ō (bayt bēt). A ^ keeps them
 * as they are written (a^wlaad awlād), and keeps s^h from being read as sh.
 */
object ArabicReader : Romanizer {
    private const val MARKS = "\\u064B-\\u0652\\u0670"
    private const val LETTERS = "\\u0621-\\u064A$MARKS\\u0671-\\u06D3"

    /** Arabic with its reading, or bare letters, which a lesson describes. */
    val STRETCH = Regex("(?:_+ ?)?[$LETTERS][^《》|*/A-Za-z(),:;=]*《([^》]*)》|[$LETTERS]+(?: [$LETTERS]+)*")

    private val READING = Regex("《[^》]*》")

    override fun isScript(c: Char) = c in '\u0621'..'\u0652' || c in '\u0670'..'\u06D3'

    fun display(text: String): String = text.replace(READING, "")

    /** The Arabizi. Bare letters stay as they are. */
    override fun romanize(text: String): String = readings(text).replace("^", "")

    private fun readings(text: String) =
        STRETCH.replace(text) { it.groupValues[1].ifEmpty { it.value } }

    /** The pronunciation in Latin letters without numerals. */
    fun phonetic(text: String): String = STRETCH.replace(text) { match ->
        match.groupValues[1].ifEmpty { return@replace match.value }
            .replace(Regex("ay(?![aeiouwy^]|\\b)"), "ē").replace(Regex("aw(?![aeiouwy^]|\\b)"), "ō")
            .replace("aa", "ā").replace("ee", "ī").replace("oo", "ū")
            .map { SIGNS[it] ?: it.toString() }.joinToString("")
    }

    private val SIGNS = mapOf(
        '2' to "ʾ", '3' to "ʿ", '7' to "ḥ", '5' to "kh",
        'T' to "ṭ", 'S' to "ṣ", 'D' to "ḍ", 'Z' to "ẓ", '^' to "",
    )
}
