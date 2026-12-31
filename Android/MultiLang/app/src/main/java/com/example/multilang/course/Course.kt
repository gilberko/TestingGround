package com.example.multilang.course

data class Course(val parts: List<CoursePart>) {
    val lessons: List<Lesson> = parts.flatMap { it.lessons }

    fun part(number: Int): CoursePart? = parts.find { it.number == number }
    /** Exercises from the lessons just before [lesson], to keep earlier material fresh. */
    fun reviewBefore(lesson: Lesson): List<Block.Exercise> {
        val index = lessons.indexOf(lesson)
        val earlier = listOf(1, 2, 3, 5, 8).mapNotNull { lessons.getOrNull(index - it) }
        return earlier.mapIndexedNotNull { i, it -> it.exercises.run { getOrNull((index + i) % size.coerceAtLeast(1)) } }
    }

    fun partOf(lesson: Lesson): CoursePart = parts.first { lesson in it.lessons }
}

data class CoursePart(
    val number: Int,
    val title: String,
    val level: String,
    val lessons: List<Lesson>,
) {
    /** Two exercises from every lesson of the part. */
    val review: List<Block.Exercise>
        get() = lessons.flatMap { lesson ->
            listOfNotNull(lesson.exercises.find { it.kind == ExerciseKind.CHOICE }, lesson.exercises.firstOrNull())
                .distinct()
        }
}

data class Lesson(
    val number: Int,
    val title: String,
    val topics: String,
    val sections: List<LessonSection>,
) {
    val exercises: List<Block.Exercise>
        get() = sections.flatMap { it.blocks }.filterIsInstance<Block.Exercise>()
}

data class LessonSection(val kind: SectionKind, val blocks: List<Block>)

/** The sections of a lesson, in tab order. [marker] is the name used in the asset files. */
enum class SectionKind(val marker: String, val tabTitle: String) {
    INTRODUCTION("intro", "Introduction"),
    RULES("rules", "Rules"),
    TABLES("tables", "Tables"),
    EXAMPLES("examples", "Examples"),
    TRANSFORMATIONS("transform", "Transformations"),
    DIALOGUE("dialogue", "Dialogue"),
    MISTAKES("mistakes", "Common Mistakes"),
    EXERCISES("exercises", "Exercises"),
    SUMMARY("summary", "Summary"),
}

enum class ExerciseKind(val marker: String, val title: String) {
    TRANSLATE("T", "Translate"),
    FILL_IN("F", "Fill in the blank"),
    BUILD("B", "Build the sentence"),
    CHOICE("M", "Multiple choice"),
    READ("R", "Read aloud"),
}

enum class DiagramKind(val marker: String) {
    /** How syllable blocks are put together. */
    BLOCKS("blocks"),
    /** The shape of the mouth for vowels. */
    MOUTH("mouth"),
    /** Stroke order of kana. */
    STROKES("strokes"),
    /** A row of boxes, each a word with a label under it: verb position, stem and endings, steps in time. */
    SLOTS("slots"),
}

sealed interface Block {
    data class Heading(val text: String) : Block
    data class Paragraph(val text: String) : Block
    data class Bullet(val text: String) : Block
    data class Table(val title: String, val header: List<String>, val rows: List<List<String>>) : Block
    data class Example(val original: String, val english: String) : Block
    data class Line(val speaker: String, val text: Example) : Block
    data class Diagram(val kind: DiagramKind, val items: List<String>) : Block
    data class Transformation(val label: String, val steps: List<Example>) : Block
    data class Mistake(val wrong: String, val right: String, val why: String) : Block

    /** [options] is empty except for multiple choice, where [answer] is one of them.
     * For reading aloud, [question] is the text and [answer] its meaning. */
    data class Exercise(
        val kind: ExerciseKind,
        val question: String,
        val options: List<String>,
        val answer: String,
        val explanation: String,
    ) : Block
}
