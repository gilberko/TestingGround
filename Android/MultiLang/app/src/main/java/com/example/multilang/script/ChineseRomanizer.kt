package com.example.multilang.script

/**
 * Hanyu Pinyin from the word list in [ChineseWords], always taking the longest word that fits. Tones are those of
 * the dictionary: the changes of 一 and 不 and of two third tones are taught, but not written, as is usual.
 *
 * Where the list would give the wrong reading, the course files add it: 还《huán》.
 */
object ChineseRomanizer : Romanizer {
    private val READING = Regex("《[^》]*》")
    private val WITH_READING = Regex("([一-龯])《([^》]*)》")

    override fun isScript(c: Char) = c in '一'..'龯' || c == '《' || c == '》'

    fun display(text: String): String = text.replace(READING, "")

    /** Words that are written together with the word before them. */
    private val ATTACHED = mapOf("过" to "guo", "着" to "zhe", "们" to "men", "儿" to "r")

    private val PUNCTUATION = mapOf(
        '。' to ".", '，' to ",", '、' to ",", '？' to "?", '！' to "!", '：' to ":", '；' to ";", '…' to "…",
        '）' to ")", '”' to "\"", '（' to "(", '“' to "\"",
    )
    private const val OPENING = "（“("

    override fun romanize(text: String): String {
        val out = StringBuilder()
        // A sentence, unlike a word, begins with a capital.
        val sentence = text.any { it in "。？！" }
        var capital = sentence && !text.trimStart('*').startsWith("_")

        fun put(word: String, attached: Boolean = false) {
            if (word.isEmpty()) return
            val last = out.lastOrNull()
            if (last != null && !attached && last != ' ' && last !in "*/(+") {
                if (!(last == '"' && opened(out))) out.append(' ')
            }
            out.append(if (capital) word.replaceFirstChar(Char::uppercase) else word)
            capital = false
        }

        var i = 0
        while (i < text.length) {
            val given = WITH_READING.matchAt(text, i)
            val c = text[i]
            when {
                given != null -> { put(given.groupValues[2]); i = given.range.last + 1 }
                isScript(c) -> {
                    val (length, reading) = word(text, i)
                    val attached = length == 1 && c.toString() in ATTACHED && out.lastOrNull()?.isLetter() == true
                    put(if (attached) ATTACHED.getValue(c.toString()) else reading, attached)
                    i += length
                }
                c in PUNCTUATION -> {
                    if (c in OPENING && out.isNotEmpty() && out.last() != ' ') out.append(' ')
                    out.append(PUNCTUATION.getValue(c))
                    // A new sentence, or one that somebody says: 他说：“…”
                    if (sentence && (c in "。？！" || c == '“' && text.getOrNull(i - 1) == '：')) capital = true
                    i++
                }
                else -> {
                    if ((c.isLetterOrDigit() || c == '_') && out.lastOrNull()?.isLetter() == true && i > 0 && isScript(text[i - 1])) out.append(' ')
                    out.append(c)
                    i++
                }
            }
        }
        return out.toString().replace(Regex("  +"), " ").trim()
    }

    private fun opened(out: CharSequence) = out.count { it == '"' } % 2 == 1

    /** The length and Pinyin of the word at [i]. A character that is not in the list stays as it is. */
    private fun word(text: String, i: Int): Pair<Int, String> {
        val run = NUMBER.matchAt(text, i)?.value.orEmpty()
        val length = (minOf(ChineseWords.longest, text.length - i) downTo 1)
            .firstOrNull { text.substring(i, i + it) in ChineseWords.pinyin } ?: 0
        if (run.length > 1 && run.length >= length) return run.length to number(run)
        val before = text.getOrNull(i - 1)
        // 是不是, 看一看: the middle one has no tone.
        if (length <= 1 && before != null && before == text.getOrNull(i + 1)) {
            if (text[i] == '不') return 1 to "bu"
            if (text[i] == '一' && before !in "一二三四五六七八九十") return 1 to "yi"
        }
        return if (length == 0) 1 to text[i].toString() else length to ChineseWords.pinyin.getValue(text.substring(i, i + length))
    }

    private val NUMBER = Regex("第?[零一二两三四五六七八九十百千万亿]+")

    /** 二十五 èrshíwǔ, 一百二十 yībǎi èrshí, 第三 dì-sān; digits one by one, as in a year, stay apart. */
    private fun number(run: String): String {
        val digits = run.removePrefix("第")
        val syllables = digits.map { ChineseWords.pinyin.getValue(it.toString()) }
        val apart = digits.none { it in "十百千万亿" }
        val joined = buildString {
            syllables.forEachIndexed { k, syllable ->
                append(syllable)
                if (k < syllables.lastIndex && (apart || digits[k] in "百千万亿" && digits[k + 1] !in "万亿" || digits[k] == '零')) append(' ')
            }
        }
        return if (run.startsWith("第")) "dì-$joined" else joined
    }
}
