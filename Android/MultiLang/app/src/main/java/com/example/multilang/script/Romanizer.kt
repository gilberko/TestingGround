package com.example.multilang.script

/** Turns text in a language's own script into Latin letters. Anything else is left as it is. */
interface Romanizer {
    fun romanize(text: String): String

    /** True for letters of the script. */
    fun isScript(c: Char): Boolean
}
