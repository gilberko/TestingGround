package com.example.multilang.script

/**
 * Modern Greek by sound, as the syllabus asks: γ is gh or y, η υ ει οι are all i, αυ is av or af.
 * The accent of the Greek word stays on the Latin vowel.
 */
object GreekRomanizer : Romanizer {
    private const val ACCENTED = "άέήίόύώΐΰ"
    private const val PLAIN = "αεηιουωιυ"
    private const val VOICELESS = "θκξπσςτφχψ"

    private val LETTERS = mapOf(
        'α' to "a", 'β' to "v", 'γ' to "gh", 'δ' to "dh", 'ε' to "e", 'ζ' to "z", 'η' to "i", 'θ' to "th",
        'ι' to "i", 'κ' to "k", 'λ' to "l", 'μ' to "m", 'ν' to "n", 'ξ' to "x", 'ο' to "o", 'π' to "p",
        'ρ' to "r", 'σ' to "s", 'ς' to "s", 'τ' to "t", 'υ' to "i", 'φ' to "f", 'χ' to "ch", 'ψ' to "ps",
        'ω' to "o", 'ϊ' to "i", 'ϋ' to "i",
    )
    private val VOWEL_PAIRS = mapOf("αι" to "e", "ει" to "i", "οι" to "i", "υι" to "i", "ου" to "u")
    private val LATIN_ACCENTS = mapOf('a' to 'á', 'e' to 'é', 'i' to 'í', 'o' to 'ó', 'u' to 'ú')

    override fun isScript(c: Char) = c.isLetter() && c in 'Ͱ'..'Ͽ'

    override fun romanize(text: String): String = buildString {
        var i = 0
        while (i < text.length) {
            if (!isScript(text[i])) {
                // The Greek question mark looks like a semicolon.
                append(if (text[i] == ';' && i > 0 && (isScript(text[i - 1]) || text[i - 1] in "*)»")) '?' else text[i])
                i++
                continue
            }
            val (sound, length) = sound(text.lowercase(), i)
            val capitals = text[i].isUpperCase() &&
                (text.getOrNull(i + 1)?.isUpperCase() == true || i > 0 && text[i - 1].isUpperCase())
            append(
                when {
                    capitals -> sound.uppercase()
                    text[i].isUpperCase() -> sound.replaceFirstChar(Char::uppercaseChar)
                    else -> sound
                },
            )
            i += length
        }
    }

    /** The sound of the letters at [i] of a word in small letters, and how many letters it takes. */
    private fun sound(word: String, i: Int): Pair<String, Int> {
        val c = word[i]
        val next = word.getOrNull(i + 1) ?: ' '
        val inside = i > 0 && isScript(word[i - 1])
        vowels(word, i)?.let { return it }
        return when ("$c$next") {
            "μπ" -> (if (inside) "mb" else "b") to 2
            "ντ" -> (if (inside) "nd" else "d") to 2
            "γκ" -> (if (inside) "ng" else "g") to 2
            "γγ" -> if (word.getOrNull(i + 2) == 'ν') "gh" to 2 else "ng" to 2
            "γχ" -> "nch" to 2
            "γξ" -> "nx" to 2
            "τζ" -> "dz" to 2
            else -> when {
                c == next && c !in "αεηιουω" -> LETTERS.getValue(c) to 2 // one sound, two letters
                c == 'σ' && next in "βγδμ" -> "z" to 1
                c == 'γ' -> gamma(word, i)
                else -> LETTERS.getValue(c) to 1
            }
        }
    }

    /** γ is y before the sounds e and i; an unstressed i before another vowel melts into it: για is ya. */
    private fun gamma(word: String, i: Int): Pair<String, Int> {
        val (vowel, length) = vowels(word, i + 1) ?: return "gh" to 1
        return when {
            vowel == "i" && vowels(word, i + 1 + length) != null -> "y" to 1 + length
            vowel[0] in "eiéí" -> "y" to 1
            else -> "gh" to 1
        }
    }

    private fun vowels(word: String, i: Int): Pair<String, Int>? {
        val c = word.getOrNull(i) ?: return null
        val next = word.getOrNull(i + 1) ?: ' '
        val accented = next in ACCENTED && next !in "ΐΰ"
        val plainNext = if (accented) PLAIN[ACCENTED.indexOf(next)] else next
        if (c in "αε" && plainNext == 'υ') {
            val after = word.getOrNull(i + 2) ?: ' '
            val vowel = LETTERS.getValue(c)
            return (if (accented) accent(vowel) else vowel) + (if (after in VOICELESS || !isScript(after)) "f" else "v") to 2
        }
        VOWEL_PAIRS["$c$plainNext"]?.let { return (if (accented) accent(it) else it) to 2 }
        return when (c) {
            in ACCENTED -> accent(LETTERS.getValue(PLAIN[ACCENTED.indexOf(c)])) to 1
            in "αεηιουωϊϋ" -> LETTERS.getValue(c) to 1
            else -> null
        }
    }

    private fun accent(vowel: String) = LATIN_ACCENTS.getValue(vowel[0]).toString()
}
