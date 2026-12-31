package com.example.chordproject.minicourses

private const val LETTERS = "CDEFGAB"
private val LETTER_PITCH = intArrayOf(0, 2, 4, 5, 7, 9, 11)

/** String names as written in a TAB, high to low. */
val TAB_STRINGS = listOf("e", "B", "G", "D", "A", "E")

/** [strings] run high to low, as in a TAB. [note] is shown above anything that is not in standard tuning. */
enum class Tuning(val note: String?, val strings: List<String>) {
    STANDARD(null, TAB_STRINGS),
    DROP_D("Tuning: Drop D. Low to high: D A D G B e", listOf("e", "B", "G", "D", "A", "D")),
    DADGAD("Tuning: DADGAD. Low to high: D A D G A d", listOf("d", "A", "G", "D", "A", "D"))
}

private val OPEN_PITCH = mapOf("d" to 2, "e" to 4, "B" to 11, "G" to 7, "D" to 2, "A" to 9, "E" to 4)

fun pitchClass(note: String): Int {
    val letter = LETTERS.indexOf(note.first())
    require(letter >= 0) { "Not a note: $note" }
    val accidentals = note.drop(1)
    require(accidentals.all { it == '#' || it == 'b' }) { "Not a note: $note" }
    val shift = accidentals.count { it == '#' } - accidentals.count { it == 'b' }
    return Math.floorMod(LETTER_PITCH[letter] + shift, 12)
}

fun pitchAt(string: String, fret: Int): Int = (OPEN_PITCH.getValue(string) + fret) % 12

// ── Chords ───────────────────────────────────────────────────────────────────

/** Chord type -> (scale degree, semitones above the root). */
private val CHORD_TYPES: Map<String, List<Pair<Int, Int>>> = mapOf(
    ""        to listOf(1 to 0, 3 to 4, 5 to 7),
    "m"       to listOf(1 to 0, 3 to 3, 5 to 7),
    "5"       to listOf(1 to 0, 5 to 7),
    "sus2"    to listOf(1 to 0, 2 to 2, 5 to 7),
    "sus4"    to listOf(1 to 0, 4 to 5, 5 to 7),
    "add9"    to listOf(1 to 0, 3 to 4, 5 to 7, 9 to 14),
    "6"       to listOf(1 to 0, 3 to 4, 5 to 7, 6 to 9),
    "m6"      to listOf(1 to 0, 3 to 3, 5 to 7, 6 to 9),
    "7"       to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10),
    "7sus4"   to listOf(1 to 0, 4 to 5, 5 to 7, 7 to 10),
    "maj7"    to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 11),
    "m7"      to listOf(1 to 0, 3 to 3, 5 to 7, 7 to 10),
    "m7b5"    to listOf(1 to 0, 3 to 3, 5 to 6, 7 to 10),
    "dim7"    to listOf(1 to 0, 3 to 3, 5 to 6, 7 to 9),
    "9"       to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10, 9 to 14),
    "13"      to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10, 9 to 14, 13 to 21),
    "7#9"     to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10, 9 to 15),
    "maj7#11" to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 11, 11 to 18),
)

/** The note after the slash in a name such as "D/F#", or null. */
fun slashBass(name: String): String? = name.substringBefore(' ').substringAfter('/', "").ifEmpty { null }

/** Spells a chord such as "Am7" or "Am/G". Anything after a space ("G9 (no root)") is ignored. */
fun chordNotes(name: String): List<String> {
    val match = Regex("^([A-G][#b]?)(.*)$").matchEntire(name.substringBefore(' ').substringBefore('/'))
        ?: throw IllegalArgumentException("Not a chord: $name")
    val (root, type) = match.destructured
    val degrees = CHORD_TYPES[type] ?: throw IllegalArgumentException("Unknown chord type: $name")
    val notes = degrees.map { (degree, semitones) -> spell(root, degree, semitones) }
    val bass = slashBass(name)
    return if (bass == null || notes.any { pitchClass(it) == pitchClass(bass) }) notes else notes + bass
}

private fun spell(root: String, degree: Int, semitones: Int): String {
    val letter = (LETTERS.indexOf(root.first()) + degree - 1) % 7
    val wanted = (pitchClass(root) + semitones) % 12
    // Signed distance from the natural letter, in -6..5
    val shift = Math.floorMod(wanted - LETTER_PITCH[letter] + 6, 12) - 6
    val accidental = if (shift >= 0) "#".repeat(shift) else "b".repeat(-shift)
    return "${LETTERS[letter]}$accidental"
}

// ── Fretboard ────────────────────────────────────────────────────────────────

data class NeckNote(val string: Int, val fret: Int, val name: String)

/** All positions of [notes] in the fret range; string 0 is the high e. */
fun neckNotes(notes: List<String>, frets: IntRange, tuning: Tuning = Tuning.STANDARD): List<NeckNote> {
    val names = notes.associateBy { pitchClass(it) }
    return tuning.strings.flatMapIndexed { index, string ->
        frets.mapNotNull { fret -> names[pitchAt(string, fret)]?.let { NeckNote(index, fret, it) } }
    }
}

// ── TAB ──────────────────────────────────────────────────────────────────────

/** Sounding fret (ignoring octaves) of the natural harmonics that may appear in a TAB. */
private val HARMONICS = mapOf(12 to 0, 7 to 7, 5 to 0)

data class TabNote(val string: String, val fret: Int, val harmonic: Boolean = false) {
    val pitch: Int get() = pitchAt(string, if (harmonic) HARMONICS.getValue(fret) else fret)
}

/**
 * Notes of a TAB grouped by column, in playing order; each group runs from the lowest string up.
 * Lines are written high to low. A fret in angle brackets, such as <12>, is a natural harmonic.
 */
fun readTab(lines: List<String>): List<List<TabNote>> {
    val columns = sortedMapOf<Int, MutableList<TabNote>>()
    lines.filter { it.length > 1 && it[1] == '|' }
        .asReversed()
        .forEach { line ->
            Regex("\\d+").findAll(line).forEach { m ->
                columns.getOrPut(m.range.first) { mutableListOf() } +=
                    TabNote(line.take(1), m.value.toInt(), harmonic = line[m.range.first - 1] == '<')
            }
        }
    return columns.values.toList()
}
