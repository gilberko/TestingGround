package com.example.chordproject.minicourses

private const val LETTERS = "CDEFGAB"
private val LETTER_PITCH = intArrayOf(0, 2, 4, 5, 7, 9, 11)

/** String names as written in a TAB, high to low. */
val TAB_STRINGS = listOf("e", "B", "G", "D", "A", "E")
private val OPEN_PITCH = mapOf("e" to 4, "B" to 11, "G" to 7, "D" to 2, "A" to 9, "E" to 4)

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
    "6"       to listOf(1 to 0, 3 to 4, 5 to 7, 6 to 9),
    "m6"      to listOf(1 to 0, 3 to 3, 5 to 7, 6 to 9),
    "7"       to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10),
    "maj7"    to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 11),
    "m7"      to listOf(1 to 0, 3 to 3, 5 to 7, 7 to 10),
    "m7b5"    to listOf(1 to 0, 3 to 3, 5 to 6, 7 to 10),
    "dim7"    to listOf(1 to 0, 3 to 3, 5 to 6, 7 to 9),
    "9"       to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10, 9 to 14),
    "13"      to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10, 9 to 14, 13 to 21),
    "7#9"     to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 10, 9 to 15),
    "maj7#11" to listOf(1 to 0, 3 to 4, 5 to 7, 7 to 11, 11 to 18),
)

/** Spells a chord such as "Am7". Anything after a space ("G9 (no root)") is ignored. */
fun chordNotes(name: String): List<String> {
    val match = Regex("^([A-G][#b]?)(.*)$").matchEntire(name.substringBefore(' '))
        ?: throw IllegalArgumentException("Not a chord: $name")
    val (root, type) = match.destructured
    val degrees = CHORD_TYPES[type] ?: throw IllegalArgumentException("Unknown chord type: $name")
    return degrees.map { (degree, semitones) -> spell(root, degree, semitones) }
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
fun neckNotes(notes: List<String>, frets: IntRange): List<NeckNote> {
    val names = notes.associateBy { pitchClass(it) }
    return TAB_STRINGS.flatMapIndexed { index, string ->
        frets.mapNotNull { fret -> names[pitchAt(string, fret)]?.let { NeckNote(index, fret, it) } }
    }
}

// ── TAB ──────────────────────────────────────────────────────────────────────

data class TabNote(val string: String, val fret: Int)

/** Notes of a TAB grouped by column, in playing order; each group runs from the lowest string up. */
fun readTab(lines: List<String>): List<List<TabNote>> {
    val columns = sortedMapOf<Int, MutableList<TabNote>>()
    lines.filter { it.length > 1 && it[1] == '|' }
        .sortedByDescending { TAB_STRINGS.indexOf(it.take(1)) }
        .forEach { line ->
            Regex("\\d+").findAll(line).forEach { m ->
                columns.getOrPut(m.range.first) { mutableListOf() } += TabNote(line.take(1), m.value.toInt())
            }
        }
    return columns.values.toList()
}
