package com.example.multilang.script

/**
 * YIVO transliteration, letter by letter. Words of Hebrew and Aramaic origin keep their old spelling, and names
 * their capital letter, so the course files give their reading: שבת《shabes》.
 */
object YiddishRomanizer : Romanizer {
    private val READING = Regex("《[^》]*》")
    private val WITH_READING = Regex("[\\u0591-\\u05F4\\uFB1D-\\uFB4F]+《([^》]*)》")

    /** Longer spellings first: ייַ is ay, but יי is ey. */
    private val SOUNDS = listOf(
        "דזש" to "dzh", "טש" to "tsh", "זש" to "zh",
        "ייַ" to "ay", "ייִ" to "yi", "יי" to "ey", "וו" to "v", "ויִ" to "ui", "וי" to "oy",
        "אַ" to "a", "אָ" to "o", "וּ" to "u", "יִ" to "i",
        "בֿ" to "v", "כּ" to "k", "פּ" to "p", "פֿ" to "f", "שׂ" to "s", "תּ" to "t",
        "א" to "", "ב" to "b", "ג" to "g", "ד" to "d", "ה" to "h", "ו" to "u", "ז" to "z", "ח" to "kh", "ט" to "t",
        "כ" to "kh", "ך" to "kh", "ל" to "l", "מ" to "m", "ם" to "m", "נ" to "n", "ן" to "n", "ס" to "s", "ע" to "e",
        "פ" to "p", "ף" to "f", "צ" to "ts", "ץ" to "ts", "ק" to "k", "ר" to "r", "ש" to "sh", "ת" to "s", "־" to "-",
    )

    override fun isScript(c: Char) = c in '\u0591'..'\u05F4' || c in '\uFB1D'..'\uFB4F' || c == '《' || c == '》'

    fun display(text: String): String = text.replace(READING, "")

    override fun romanize(text: String): String {
        val plain = normal(text)
        val latin = buildString {
            var i = 0
            while (i < plain.length) {
                val given = WITH_READING.matchAt(plain, i)
                if (given != null) {
                    append(given.groupValues[1])
                    i = given.range.last + 1
                    continue
                }
                val sound = SOUNDS.firstOrNull { plain.startsWith(it.first, i) }
                append(sound?.second ?: if (plain[i] == 'י') yod(plain.getOrNull(i + 1)) else plain[i])
                i += sound?.first?.length ?: 1
            }
        }
        return if (SENTENCE.containsMatchIn(plain)) capitals(latin) else latin
    }

    /** A single י is y before a vowel and i elsewhere: יאָר yor, איר ir. */
    private fun yod(next: Char?) = if (next != null && next in "אעוי") "y" else "i"

    /** The ligatures and ready-made letters as separate signs. */
    private fun normal(text: String) = java.text.Normalizer.normalize(text, java.text.Normalizer.Form.NFD)
        .replace("װ", "וו").replace("ױ", "וי").replace("ײ", "יי")

    private val SENTENCE = Regex("[\\u0591-\\u05F4》][!?.…]")

    /** A sentence, unlike a word, begins with a capital. */
    private fun capitals(text: String) = Regex("(^[*\"„]*|[.!?] [*\"„]*)([a-z])").replace(text) {
        it.groupValues[1] + it.groupValues[2].uppercase()
    }
}
