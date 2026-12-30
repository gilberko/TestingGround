package com.example.multilang

import com.example.multilang.script.Script

/**
 * The languages on the main screen, in display order.
 *
 * [courseFolder] is the folder under assets/courses with the language's minicourse, or null while
 * there is none; such a language opens the "Not Available Yet" screen.
 * With a [script], lessons add a romanization and a review of earlier lessons.
 */
enum class Language(val displayName: String, val courseFolder: String? = null, val script: Script? = null) {
    SPANISH("Spanish"),
    ITALIAN("Italian", courseFolder = "italian"),
    KOREAN("Korean", courseFolder = "korean", script = Script.KOREAN),
    JAPANESE("Japanese", courseFolder = "japanese", script = Script.JAPANESE),
    CHINESE("Chinese"),
    GERMAN("German"),
}
