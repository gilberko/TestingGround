package com.example.multilang.script

import java.util.Locale

/** The accent over a stressed vowel in dictionaries and lessons, not in ordinary text. */
private const val STRESS = '\u0301'

/** A writing system that the lessons show together with a romanization. */
enum class Script(val locale: Locale, val romanizationName: String, private val romanizer: Romanizer) {
    KOREAN(Locale.KOREA, "romanization", KoreanRomanizer),
    JAPANESE(Locale.JAPAN, "rōmaji", JapaneseRomanizer),
    RUSSIAN(Locale.forLanguageTag("ru-RU"), "transcription", RussianRomanizer),
    BULGARIAN(Locale.forLanguageTag("bg-BG"), "transcription", BulgarianRomanizer),
    GREEK(Locale.forLanguageTag("el-GR"), "transcription", GreekRomanizer),
    ARABIC(Locale.forLanguageTag("ar-PS"), "Arabizi", ArabicReader),
    CHINESE(Locale.SIMPLIFIED_CHINESE, "Pinyin", ChineseRomanizer),
    YIDDISH(Locale.forLanguageTag("yi"), "transliteration", YiddishRomanizer);

    /** Written from right to left. */
    val rightToLeft get() = this == ARABIC || this == YIDDISH

    /** Characters that may stand inside a stretch of script, between two of its letters. */
    private val joints = " /,.~～()（）?!？！…·_-、。，：；“”「」^+'’$STRESS"

    fun appearsIn(text: String): Boolean = text.any(romanizer::isScript)

    /** The text as it should appear on screen, without the marks that are only for [romanize]. */
    fun display(text: String): String = when (this) {
        JAPANESE -> JapaneseRomanizer.display(text)
        ARABIC -> ArabicReader.display(text)
        CHINESE -> ChineseRomanizer.display(text)
        YIDDISH -> YiddishRomanizer.display(text)
        else -> text
    }

    fun spoken(text: String): String =
        if (this == JAPANESE) JapaneseRomanizer.spoken(text) else display(text).replace("$STRESS", "")

    /** The text with every stretch of script replaced by Latin letters. */
    fun romanize(text: String): String = romanizer.romanize(text)

    /** A second line that shows the pronunciation more exactly, for the scripts that have one. */
    fun phonetic(text: String): String? = if (this == ARABIC) ArabicReader.phonetic(text) else null

    /** False for a lone sign such as ㄱ, っ or a kanji, whose sound a lesson has to describe. */
    fun hasSound(text: String): Boolean =
        when (this) {
            KOREAN -> text.any(KoreanRomanizer::isBlock)
            ARABIC -> '《' in text
            else -> romanize(text).any(Char::isLetter)
        }

    /** The stretches of script in [text]. Bare Korean letters are left out: a lesson describes their sound. */
    fun stretches(text: String): List<IntRange> {
        if (this == ARABIC) return ArabicReader.STRETCH.findAll(text).map { it.range }.toList()
        val found = mutableListOf<IntRange>()
        var i = 0
        while (i < text.length) {
            if (!romanizer.isScript(text[i]) && text[i] != '^') { i++; continue }
            var start = i
            var end = i
            var j = i
            while (j < text.length && (romanizer.isScript(text[j]) || text[j] in joints) && !endsClause(text, j)) {
                // The reading in 还《huán》 belongs to the word.
                if ((this == CHINESE || this == YIDDISH) && text[j] == '《') j = text.indexOf('》', j)
                if (romanizer.isScript(text[j]) || text[j] == STRESS) end = j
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
