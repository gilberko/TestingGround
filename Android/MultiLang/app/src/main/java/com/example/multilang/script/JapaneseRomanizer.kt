package com.example.multilang.script

/**
 * Hepburn romanization of kana, with macrons. The course files put a space around particles, so that
 * は, へ and を can be told from the same kana inside words; [display] closes those spaces up again.
 *
 * A ^ in the source keeps two vowels apart (おも^う omou) or marks は and へ as plain kana (^は ha).
 * Kanji carry their reading: 本《ほん》.
 */
object JapaneseRomanizer : Romanizer {
    private val BASIC: Map<String, String> = buildMap {
        fun row(kana: String, vararg sounds: String) =
            kana.forEachIndexed { i, c -> put(c.toString(), sounds[i]) }
        row("あいうえおかきくけこ", "a", "i", "u", "e", "o", "ka", "ki", "ku", "ke", "ko")
        row("さしすせそたちつてと", "sa", "shi", "su", "se", "so", "ta", "chi", "tsu", "te", "to")
        row("なにぬねのはひふへほ", "na", "ni", "nu", "ne", "no", "ha", "hi", "fu", "he", "ho")
        row("まみむめもやゆよ", "ma", "mi", "mu", "me", "mo", "ya", "yu", "yo")
        row("らりるれろわをん", "ra", "ri", "ru", "re", "ro", "wa", "o", "n")
        row("がぎぐげござじずぜぞ", "ga", "gi", "gu", "ge", "go", "za", "ji", "zu", "ze", "zo")
        row("だぢづでどばびぶべぼ", "da", "ji", "zu", "de", "do", "ba", "bi", "bu", "be", "bo")
        row("ぱぴぷぺぽゔ", "pa", "pi", "pu", "pe", "po", "vu")
        row("ぁぃぅぇぉゃゅょゎっ", "a", "i", "u", "e", "o", "ya", "yu", "yo", "wa", "")
        val stems = mapOf(
            "き" to "ky", "ぎ" to "gy", "し" to "sh", "じ" to "j", "ち" to "ch", "ぢ" to "j", "に" to "ny",
            "ひ" to "hy", "び" to "by", "ぴ" to "py", "み" to "my", "り" to "ry",
        )
        stems.forEach { (kana, stem) ->
            put(kana + "ゃ", stem + "a"); put(kana + "ゅ", stem + "u"); put(kana + "ょ", stem + "o")
        }
        // Combinations for foreign words.
        listOf(
            "ふぁ fa", "ふぃ fi", "ふぇ fe", "ふぉ fo", "ふゅ fyu", "てぃ ti", "でぃ di", "とぅ tu", "どぅ du",
            "でゅ dyu", "うぃ wi", "うぇ we", "うぉ wo", "ゔぁ va", "ゔぃ vi", "ゔぇ ve", "ゔぉ vo",
            "しぇ she", "じぇ je", "ちぇ che", "つぁ tsa",
        ).forEach { val (kana, sound) = it.split(" "); put(kana, sound) }
    }

    private val PARTICLES = mapOf("は" to "wa", "へ" to "e", "を" to "o", "では" to "dewa")

    /** Words where a vowel belongs to the next part of the word, or は is said wa. */
    private val WORDS = mapOf(
        "こんにちは" to "konnichiwa", "こんばんは" to "konbanwa", "それでは" to "soredewa",
        "おもう" to "omou", "さそう" to "sasou", "まよう" to "mayou", "ひろう" to "hirou",
        "かよう" to "kayou", "すう" to "suu", "くう" to "kuu", "みずうみ" to "mizuumi", "ばあい" to "baai",
    )

    /** Words that are written together with what comes before them. */
    private val ATTACHED = listOf(
        "でしょう", "でした", "だった", "だろう", "です", "だ", "かもしれません", "かもしれない", "じゃ", "では",
        "ながら", "ぐらい", "くらい", "しか", "だけ", "まで", "から", "より", "ので", "のに", "のは", "のが", "のを",
        "けど", "など", "とか", "さえ", "なら", "らしい", "ごろ", "ずつ", "さま", "ん", "でも", "たち", "さん", "くん", "ちゃん", "かな", "よね", "って",
        "は", "が", "を", "に", "へ", "で", "と", "も", "の", "や", "か", "ね", "よ", "な", "し", "ば",
    ).joinToString("|")

    private const val KANA = "ぁ-ゖァ-ヺー"
    private val CLOSE_UP = Regex("(?<=[$KANA》一-龯々」]) (?=($ATTACHED)(?![${KANA}一-龯^]))")
    private val TE_FORM = Regex("(?<=[てで]) (?=(いる|いた|いない|います|いました|いません|いて|いれば|ください|くださいませんか))")
    private val KANJI_READING = Regex("[一-龯々]+《([^》]*)》")

    override fun isScript(c: Char) = c in 'ぁ'..'ゖ' || c in 'ァ'..'ヺ' || c == 'ー' || isKanji(c) || c == '《' || c == '》'

    private fun isKanji(c: Char) = c in '一'..'龯' || c == '々'

    /** The text as it is shown: particles attached, readings in brackets. */
    fun display(text: String): String =
        text.replace(TE_FORM, "").replace(CLOSE_UP, "")
            .replace("^", "").replace("《", "（").replace("》", "）")

    /** The text without readings, for the speech engine. */
    fun spoken(text: String): String =
        text.replace(TE_FORM, "").replace(CLOSE_UP, "").replace("^", "").replace(Regex("《[^》]*》"), "")

    override fun romanize(text: String): String {
        // A kanji without a reading is shown as a character only, for example when a lesson discusses it.
        val kana = text.replace(KANJI_READING) { it.groupValues[1] }.filterNot(::isKanji)
        val out = StringBuilder()
        var i = 0
        while (i < kana.length) {
            val end = (i until kana.length).firstOrNull { !isPart(kana[it]) } ?: kana.length
            if (end > i) {
                out.append(word(kana.substring(i, end)))
                i = end
            } else {
                out.append(PUNCTUATION[kana[i]] ?: kana[i].toString())
                i++
            }
        }
        return out.toString().replace(Regex("  +"), " ").trim()
    }

    private val PUNCTUATION = mapOf(
        '。' to ". ", '、' to ", ", '？' to "? ", '！' to "! ", '「' to "\"", '」' to "\"", '～' to "~", '・' to " ",
        '（' to "(", '）' to ")", '　' to " ",
    )

    private fun isPart(c: Char) = c == '^' || c == 'ー' || c in 'ぁ'..'ゖ' || c in 'ァ'..'ヺ'

    private fun word(word: String): String {
        PARTICLES[word]?.let { return it }
        val hiragana = word.map { if (it in 'ァ'..'ヶ') it - 0x60 else it }.joinToString("")
        WORDS[hiragana]?.let { return it }

        val out = StringBuilder()
        var doubled = false
        var apart = true
        var i = 0
        while (i < hiragana.length) {
            val c = hiragana[i]
            if (c == '^') { apart = true; i++; continue }
            if (c == 'っ') { doubled = true; i++; continue }
            if (c == 'ー') { lengthen(out); i++; apart = false; continue }
            val pair = hiragana.substring(i, minOf(i + 2, hiragana.length))
            val unit = if (pair.length == 2 && pair in BASIC) pair else c.toString()
            val sound = BASIC[unit] ?: unit
            val last = out.lastOrNull()
            when {
                !apart && (c == 'う' && (last == 'o' || last == 'u') || c == 'お' && last == 'o' ||
                    c == 'あ' && last == 'a' || c == 'え' && last == 'e') && unit.length == 1 -> lengthen(out)
                else -> {
                    if (doubled) out.append(if (sound.startsWith("ch")) "t" else sound.take(1))
                    if (last == 'n' && i > 0 && hiragana[i - 1] == 'ん' && sound[0] in "aiueoy") out.append("'")
                    out.append(sound)
                }
            }
            doubled = false
            apart = false
            i += unit.length
        }
        return out.toString()
    }

    private fun lengthen(out: StringBuilder) {
        val long = when (out.lastOrNull()) {
            'a' -> 'ā'; 'i' -> 'ī'; 'u' -> 'ū'; 'e' -> 'ē'; 'o' -> 'ō'; else -> return
        }
        out.setCharAt(out.length - 1, long)
    }
}
