package com.example.chordproject.minicourses

/** One selectable course. Pure data, so the content can be unit-tested without Android. */
data class MiniCourse(
    val id: String,
    val title: String,
    val subtitle: String,
    val intro: String,
    val sections: List<CourseSection>
) {
    val lessons: List<Lesson> = sections.flatMap { it.lessons }
}

data class CourseSection(val title: String?, val lessons: List<Lesson>)

/** [number] is null for extra pages such as a final workshop. */
data class Lesson(val number: Int?, val title: String, val blocks: List<LessonBlock>) {
    val fullTitle: String get() = if (number != null) "Lesson $number: $title" else title
}

data class NamedChord(val name: String, val frets: List<Int>)

sealed interface LessonBlock {
    data class Heading(val text: String) : LessonBlock
    data class Para(val text: String) : LessonBlock

    /** An item written as "Head:: rest" is shown with a bold head. */
    data class Bullets(val items: List<String>) : LessonBlock

    /** [notes] lists every fretted note in playing order; notes struck together are joined with '+', low to high. */
    data class Tab(
        val caption: String,
        val notes: String,
        val lines: List<String>,
        val tuning: Tuning = Tuning.STANDARD
    ) : LessonBlock

    /** Each row is a list of bars; each bar holds one or more chord names. */
    data class ChordChart(val caption: String, val rows: List<List<String>>) : LessonBlock
    data class Chords(
        val caption: String,
        val chords: List<NamedChord>,
        val tuning: Tuning = Tuning.STANDARD
    ) : LessonBlock
    data class Fretboard(
        val caption: String,
        val notes: List<String>,
        val root: String,
        val chordTones: List<String>,
        val frets: IntRange,
        val tuning: Tuning = Tuning.STANDARD
    ) : LessonBlock

    /** [accents] are indexes into [counts]. */
    data class Beats(val caption: String, val counts: List<String>, val accents: Set<Int>) : LessonBlock
    data class Practice(val tempo: String, val steps: List<String>) : LessonBlock
    data class Goal(val text: String) : LessonBlock
}

class LessonBuilder {
    val blocks = mutableListOf<LessonBlock>()

    fun h(text: String) { blocks += LessonBlock.Heading(text) }
    fun p(text: String) { blocks += LessonBlock.Para(text) }
    fun b(vararg items: String) { blocks += LessonBlock.Bullets(items.toList()) }
    fun tab(caption: String, notes: String, vararg lines: String, tuning: Tuning = Tuning.STANDARD) {
        blocks += LessonBlock.Tab(caption, notes, lines.toList(), tuning)
    }

    /**
     * A TAB in equal time slots, one character per slot: "e .0..3" is the high e string, a dot is no new note and
     * '|' is a bar line (written on every string). [counts] names the slots, for example "1 & 2 & 3 & 4 &", or is empty.
     */
    fun grid(caption: String, notes: String, counts: String, vararg strings: String, tuning: Tuning = Tuning.STANDARD) {
        val lines = strings.map { row ->
            row.take(1) + "|-" + row.drop(2).map { if (it == '.') "--" else "$it-" }.joinToString("") + "|"
        }
        val names = counts.split(" ").filter { it.isNotEmpty() }
        require(names.isEmpty() || names.size == strings.first().drop(2).count { it != '|' }) { "$caption: wrong number of counts" }
        val nextName = names.iterator()
        val header = strings.first().drop(2).map { slot ->
            (if (slot != '|' && nextName.hasNext()) nextName.next() else "").padEnd(2)
        }.joinToString("", prefix = "   ").trimEnd()
        blocks += LessonBlock.Tab(caption, notes, if (counts.isEmpty()) lines else listOf(header) + lines, tuning)
    }

    /** Rows are written as "A7 | D7 | A7 | E7 D7". */
    fun chart(caption: String, vararg rows: String) {
        blocks += LessonBlock.ChordChart(caption, rows.map { row -> row.split("|").map { it.trim() } })
    }

    /** Frets are written low E to high e, for example "x02020". */
    fun chords(caption: String, vararg chords: Pair<String, String>, tuning: Tuning = Tuning.STANDARD) {
        blocks += LessonBlock.Chords(caption, chords.map { (name, frets) ->
            NamedChord(name, frets.map { if (it == 'x') -1 else it.digitToInt() })
        }, tuning)
    }

    fun neck(
        caption: String,
        notes: String,
        root: String,
        chordTones: String,
        frets: IntRange,
        tuning: Tuning = Tuning.STANDARD
    ) {
        blocks += LessonBlock.Fretboard(caption, notes.split(" "), root, chordTones.split(" "), frets, tuning)
    }

    fun beats(caption: String, counts: String, accents: String) {
        val list = counts.split(" ")
        blocks += LessonBlock.Beats(caption, list, accents.split(" ").map { it.toInt() - 1 }.toSet())
    }

    fun practice(tempo: String, vararg steps: String) {
        blocks += LessonBlock.Practice(tempo, steps.toList())
    }

    fun goal(text: String) { blocks += LessonBlock.Goal(text) }
}

fun lesson(number: Int?, title: String, build: LessonBuilder.() -> Unit): Lesson =
    Lesson(number, title, LessonBuilder().apply(build).blocks)

val ALL_MINI_COURSES: List<MiniCourse> by lazy {
    listOf(
        bluesCountryJazzCourse(), legendaryGuitaristsCourse(), spanishGuitarCourse(), rockAndMetalCourse(),
        classicalGuitarCourse(), countryFingerstyleCourse(), irishCelticCourse(), moreGuitaristsCourse()
    )
}
