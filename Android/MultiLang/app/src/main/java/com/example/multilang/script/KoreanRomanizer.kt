package com.example.multilang.script

/**
 * Revised Romanization of Korean. It follows the sound changes that the system reflects (linking,
 * nasal and ㄹ assimilation, palatalization, ㅎ) and, like the system, leaves out tensing.
 * A hyphen separates a final ng from a vowel (haksaeng-ieyo), as in the course syllabus.
 */
object KoreanRomanizer : Romanizer {
    private const val INITIALS = "ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ"
    private val INITIAL_SOUNDS = listOf(
        "g", "kk", "n", "d", "tt", "r", "m", "b", "pp", "s", "ss", "", "j", "jj", "ch", "k", "t", "p", "h",
    )
    private const val VOWELS = "ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ"
    private val VOWEL_SOUNDS = listOf(
        "a", "ae", "ya", "yae", "eo", "e", "yeo", "ye", "o", "wa", "wae", "oe", "yo", "u", "wo", "we",
        "wi", "yu", "eu", "ui", "i",
    )
    private val FINALS = listOf(
        "", "ㄱ", "ㄲ", "ㄱㅅ", "ㄴ", "ㄴㅈ", "ㄴㅎ", "ㄷ", "ㄹ", "ㄹㄱ", "ㄹㅁ", "ㄹㅂ", "ㄹㅅ", "ㄹㅌ", "ㄹㅍ",
        "ㄹㅎ", "ㅁ", "ㅂ", "ㅂㅅ", "ㅅ", "ㅆ", "ㅇ", "ㅈ", "ㅊ", "ㅋ", "ㅌ", "ㅍ", "ㅎ",
    )

    /** Words whose sound does not follow from the spelling, respelled the way they are said. */
    private val RESPELLED = listOf(
        "맛없" to "마덦", "멋없" to "머덦", "닭고기" to "닥고기", "닭갈비" to "닥갈비", "십육" to "심뉵",
        "스물여" to "스물려", "서울역" to "서울력", "강남역" to "강남녁", "시청역" to "시청녁",
        "꽃잎" to "꼰닙", "깻잎" to "깬닙", "나뭇잎" to "나문닙", "밟는" to "밤는", "밟고" to "밥고",
        "ㅂ니다" to "ㅁ니다", "ㅂ니까" to "ㅁ니까",
    )

    private class Syllable(var initial: String, val vowel: String, var final: String)

    /** The letters of a syllable block, such as 한 to ㅎ, ㅏ, ㄴ. */
    fun letters(block: Char): List<String> {
        val syllable = split(block)
        return listOfNotNull(syllable.initial, syllable.vowel, joinedFinal(block))
    }

    private fun joinedFinal(block: Char): String? {
        val index = (block - '가') % 28
        return if (index == 0) null else COMPATIBILITY_FINALS[index - 1].toString()
    }

    private const val COMPATIBILITY_FINALS = "ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ"

    override fun isScript(c: Char) = isBlock(c) || c in 'ㄱ'..'ㅣ'

    fun isBlock(c: Char) = c in '가'..'힣'

    override fun romanize(text: String): String {
        var source = text
        RESPELLED.forEach { (spelled, said) -> source = source.replace(spelled, said) }
        val out = StringBuilder()
        var i = 0
        while (i < source.length) {
            val end = (i until source.length).firstOrNull { !isBlock(source[it]) } ?: source.length
            if (end > i) {
                out.append(word(source.substring(i, end)))
                i = end
            } else {
                out.append(letter(source[i]))
                i++
            }
        }
        return out.toString()
    }

    private fun letter(c: Char): String = when (c) {
        in VOWELS -> VOWEL_SOUNDS[VOWELS.indexOf(c)]
        in COMPATIBILITY_FINALS -> closing(FINALS[COMPATIBILITY_FINALS.indexOf(c) + 1])
        in INITIALS -> INITIAL_SOUNDS[INITIALS.indexOf(c)]
        else -> c.toString()
    }

    private fun split(block: Char): Syllable {
        val code = block - '가'
        return Syllable(
            INITIALS[code / 588].toString(),
            VOWELS[code % 588 / 28].toString(),
            FINALS[code % 28],
        )
    }

    private fun word(blocks: String): String {
        val syllables = blocks.map(::split)
        val out = StringBuilder()
        syllables.forEachIndexed { i, s ->
            val next = syllables.getOrNull(i + 1)
            // The initial may already have been changed or taken over by the syllable before.
            out.append(if (s.initial.firstOrNull() in INITIALS.toList()) INITIAL_SOUNDS[INITIALS.indexOf(s.initial)] else s.initial)
            out.append(VOWEL_SOUNDS[VOWELS.indexOf(s.vowel)])
            out.append(if (next == null) closing(s.final) else join(s, next))
        }
        return out.toString()
    }

    /** The sound of a final consonant with nothing after it. */
    private fun closing(final: String): String = when (final) {
        "" -> ""
        "ㄱ", "ㄲ", "ㅋ", "ㄱㅅ", "ㄹㄱ" -> "k"
        "ㄴ", "ㄴㅈ", "ㄴㅎ" -> "n"
        "ㄹ", "ㄹㅂ", "ㄹㅅ", "ㄹㅌ", "ㄹㅎ" -> "l"
        "ㅁ", "ㄹㅁ" -> "m"
        "ㅂ", "ㅍ", "ㅂㅅ", "ㄹㅍ" -> "p"
        "ㅇ" -> "ng"
        else -> "t"
    }

    /** Returns the sound of the final of [s] before [next], changing the initial of [next] to fit. */
    private fun join(s: Syllable, next: Syllable): String {
        val final = s.final
        val initial = next.initial
        if (final.isEmpty()) return ""

        if (initial == "ㅇ") {
            if (final == "ㅇ") return "ng-"
            if (final == "ㅎ") return ""
            if (final.endsWith("ㅎ")) { // ㄴㅎ, ㄹㅎ
                next.initial = if (final[0] == 'ㄹ') "ㄹ" else "ㄴ"
                return ""
            }
            val moved = if (final == "ㄲ" || final == "ㅆ") final else final.last().toString()
            val palatal = next.vowel == "ㅣ" || next.vowel == "ㅕ"
            next.initial = when {
                moved == "ㄷ" && palatal -> "ㅈ"
                moved == "ㅌ" && palatal -> "ㅊ"
                else -> moved
            }
            return if (final.length == 2) closing(final[0].toString()) else ""
        }

        if (final.endsWith("ㅎ")) {
            val rest = closing(final.dropLast(1))
            when (initial) {
                "ㄱ" -> next.initial = "ㅋ"
                "ㄷ" -> next.initial = "ㅌ"
                "ㅈ" -> next.initial = "ㅊ"
                "ㄴ" -> return if (rest == "l") { next.initial = "l"; "l" } else "n"
                "ㅅ", "ㅎ" -> Unit
                else -> return rest.ifEmpty { "t" }
            }
            return rest
        }

        val sound = closing(final)
        if (initial == "ㅎ") {
            val merges = next.vowel == "ㅣ" || next.vowel == "ㅕ" // 잡히다, 닫혀요; not 축하
            if (final == "ㄷ" || final.endsWith("ㅈ")) {
                next.initial = if (merges || final != "ㄷ") "ㅊ" else "ㅌ"
                return if (final.length == 2) closing(final[0].toString()) else ""
            }
            if (sound == "t") { next.initial = "ㅌ"; return "" }
            if (merges && sound == "k") { next.initial = "ㅋ"; return if (final == "ㄹㄱ") "l" else "" }
            if (merges && sound == "p") { next.initial = "ㅍ"; return "" }
            if (merges && final == "ㄹㅂ") { next.initial = "ㅍ"; return "l" }
            return sound
        }
        if (initial == "ㄴ" || initial == "ㅁ") {
            if (initial == "ㄴ" && sound == "l") { next.initial = "l"; return "l" }
            return nasal(sound)
        }
        if (initial == "ㄹ") {
            next.initial = if (sound == "l" || sound == "n") "l" else "n"
            return if (sound == "n") "l" else nasal(sound)
        }
        if (final == "ㄹㄱ" && initial == "ㄱ") return "lk" // 읽고 ilkgo, as in the syllabus
        return sound
    }

    private fun nasal(sound: String) = when (sound) {
        "k" -> "ng"
        "t" -> "n"
        "p" -> "m"
        else -> sound
    }
}
