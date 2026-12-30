package com.example.multilang.script

import java.util.Locale

/** A writing system that the lessons show together with a romanization. */
enum class Script(val locale: Locale, val romanizationName: String, private val romanizer: Romanizer) {
    KOREAN(Locale.KOREA, "romanization", KoreanRomanizer),
    JAPANESE(Locale.JAPAN, "rōmaji", JapaneseRomanizer);

    /** Characters that may stand inside a stretch of script, between two of its letters. */
    private val joints = " /,.~～()（）?!？！…·_-、。「」^+"

    fun appearsIn(text: String): Boolean = text.any(romanizer::isScript)

    /** The text as it should appear on screen, without the marks that are only for [romanize]. */
    fun display(text: String): String = if (this == JAPANESE) JapaneseRomanizer.display(text) else text

    fun spoken(text: String): String = if (this == JAPANESE) JapaneseRomanizer.spoken(text) else text

    /** The text with every stretch of script replaced by Latin letters. */
    fun romanize(text: String): String = romanizer.romanize(text)

    /** False for a lone sign such as ㄱ, っ or a kanji, whose sound a lesson has to describe. */
    fun hasSound(text: String): Boolean =
        if (this == KOREAN) text.any(KoreanRomanizer::isBlock) else romanize(text).any(Char::isLetter)

    /** The stretches of script in [text]. Bare Korean letters are left out: a lesson describes their sound. */
    fun stretches(text: String): List<IntRange> {
        val found = mutableListOf<IntRange>()
        var i = 0
        while (i < text.length) {
            if (!romanizer.isScript(text[i]) && text[i] != '^') { i++; continue }
            var start = i
            var end = i
            var j = i
            while (j < text.length && (romanizer.isScript(text[j]) || text[j] in joints) && !endsClause(text, j)) {
                if (romanizer.isScript(text[j])) end = j
                j++
            }
            // Take in a bracket whose partner is inside: (으)로.
            val piece = text.substring(start, end + 1)
            val open = piece.count { it == '(' } - piece.count { it == ')' }
            if (open < 0 && text.getOrNull(start - 1) == '(') start--
            if (open > 0 && text.getOrNull(end + 1) == ')') end++
            if (this != KOREAN || hasSound(piece)) found += start..end
            i = end + 1
        }
        return found
    }

    /** A comma or full stop of the English around the words, so that each word gets its own romanization. */
    private fun endsClause(text: String, i: Int) = text[i] in ",." && text.getOrNull(i + 1) == ' '
}
