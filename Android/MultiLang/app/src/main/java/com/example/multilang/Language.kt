package com.example.multilang

import com.example.multilang.script.Script
import java.util.Locale

/**
 * The languages on the main screen, in display order (alphabetical).
 *
 * [courseFolder] is the folder under assets/courses with the language's minicourse, or null while
 * there is none; such a language opens the "Not Available Yet" screen.
 * With a [script], lessons add a romanization.
 * [voice] is the voice for the Listen buttons, or null where a phone voice would teach the wrong sounds.
 */
enum class Language(
    val displayName: String,
    voiceTag: String?,
    val courseFolder: String? = null,
    val script: Script? = null,
) {
    BULGARIAN("Bulgarian", "bg-BG", courseFolder = "bulgarian", script = Script.BULGARIAN),
    CHINESE("Chinese", "zh-CN", courseFolder = "chinese", script = Script.CHINESE),
    CZECH("Czech", "cs-CZ", courseFolder = "czech"),
    DANISH("Danish", "da-DK", courseFolder = "danish"),
    EUROPEAN_PORTUGUESE("European Portuguese", "pt-PT", courseFolder = "european_portuguese"),
    FINNISH("Finnish", "fi-FI"),
    FRENCH("French", "fr-FR", courseFolder = "french"),
    GERMAN("German", "de-DE", courseFolder = "german"),
    GREEK("Greek", "el-GR", courseFolder = "greek", script = Script.GREEK),
    HUNGARIAN("Hungarian", "hu-HU"),
    ITALIAN("Italian", "it-IT", courseFolder = "italian"),
    JAPANESE("Japanese", "ja-JP", courseFolder = "japanese", script = Script.JAPANESE),
    KOREAN("Korean", "ko-KR", courseFolder = "korean", script = Script.KOREAN),
    MALTESE("Maltese", "mt-MT"),
    // Phone voices read Standard Arabic, not the Palestinian dialect.
    PALESTINIAN_ARABIC("Palestinian Arabic", null, courseFolder = "palestinian_arabic", script = Script.ARABIC),
    POLISH("Polish", "pl-PL", courseFolder = "polish"),
    ROMANIAN("Romanian", "ro-RO", courseFolder = "romanian"),
    RUSSIAN("Russian", "ru-RU", courseFolder = "russian", script = Script.RUSSIAN),
    SPANISH("Spanish", "es-ES", courseFolder = "spanish"),
    SWEDISH("Swedish", "sv-SE", courseFolder = "swedish"),
    YIDDISH("Yiddish", "yi", courseFolder = "yiddish", script = Script.YIDDISH),
    ;

    val voice: Locale? = voiceTag?.let(Locale::forLanguageTag)
}
