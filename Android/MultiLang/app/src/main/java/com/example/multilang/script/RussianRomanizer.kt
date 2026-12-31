package com.example.multilang.script

/** Letter by letter, as the syllabus asks: е is always e, й is j. A stress mark moves on to the Latin vowel. */
object RussianRomanizer : Romanizer {
    private val LETTERS = mapOf(
        'а' to "a", 'б' to "b", 'в' to "v", 'г' to "g", 'д' to "d", 'е' to "e", 'ё' to "yo", 'ж' to "zh",
        'з' to "z", 'и' to "i", 'й' to "j", 'к' to "k", 'л' to "l", 'м' to "m", 'н' to "n", 'о' to "o",
        'п' to "p", 'р' to "r", 'с' to "s", 'т' to "t", 'у' to "u", 'ф' to "f", 'х' to "kh", 'ц' to "ts",
        'ч' to "ch", 'ш' to "sh", 'щ' to "shch", 'ъ' to "\"", 'ы' to "y", 'ь' to "'", 'э' to "e",
        'ю' to "yu", 'я' to "ya",
    )

    override fun isScript(c: Char) = c.lowercaseChar() in LETTERS

    override fun romanize(text: String): String = buildString {
        text.forEachIndexed { i, c ->
            val latin = LETTERS[c.lowercaseChar()]
            val inCapitals = text.getOrNull(i + 1)?.isUpperCase() == true ||
                text.getOrNull(i - 1)?.isUpperCase() == true && text.getOrNull(i + 1)?.isLetter() != true
            append(
                when {
                    latin == null -> c
                    c.isLowerCase() -> latin
                    inCapitals -> latin.uppercase()
                    else -> latin.replaceFirstChar(Char::uppercaseChar)
                },
            )
        }
    }
}
