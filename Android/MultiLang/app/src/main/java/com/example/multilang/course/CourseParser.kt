package com.example.multilang.course

import kotlin.random.Random

/**
 * Reads one part of a course from its asset file. Blank lines are ignored.
 *
 *     PART 1 | Title | Level
 *     LESSON 1 | Title | Topics
 *     @intro, @rules, @summary    "## heading", "- bullet", or a paragraph per line
 *     @tables                     "T title", then "cell | cell" rows, the first being the header
 *     @examples                   "original = English"
 *     @dialogue                   "A: original = English"
 *     @transform                  "> label", then "original = English" steps
 *     @mistakes                   "wrong | right | why"
 *     @exercises                  "T|F|B question | answer | explanation"
 *                                 "R text to read | English | explanation"
 *                                 "M question | option / option | number of the right one | explanation"
 *
 * In @rules, "D blocks|mouth|strokes item item" draws a diagram, and "D slots word:label | word:label" boxes.
 * Text may contain **bold** and cases such as {A:den Jungen}. Malformed input throws with the file name and line number.
 */
class CourseParser(private val fileName: String) {
    private var lineNumber = 0

    fun parse(text: String): CoursePart {
        var part: CoursePart? = null
        val lessons = mutableListOf<Lesson>()
        var sections = mutableListOf<LessonSection>()
        var lines = mutableListOf<Pair<Int, String>>()
        var kind: SectionKind? = null

        fun closeSection() {
            kind?.let { sections += LessonSection(it, parseSection(it, lines)) }
            kind = null
            lines = mutableListOf()
        }

        text.lineSequence().forEachIndexed { index, raw ->
            lineNumber = index + 1
            val line = raw.trim().removePrefix("\uFEFF")
            when {
                line.isEmpty() -> Unit
                line.startsWith("PART ") -> {
                    val (number, title, level) = fields(line.removePrefix("PART "), 3)
                    part = CoursePart(number.toInt(), title, level, lessons)
                }
                line.startsWith("LESSON ") -> {
                    closeSection()
                    lineNumber = index + 1
                    val (number, title, topics) = fields(line.removePrefix("LESSON "), 3)
                    sections = mutableListOf()
                    lessons += Lesson(number.toInt(), title, topics, sections)
                }
                line.startsWith("@") -> {
                    closeSection()
                    lineNumber = index + 1
                    kind = SectionKind.entries.find { it.marker == line.drop(1) }
                        ?: fail("unknown section $line")
                }
                kind == null -> fail("text outside a section: $line")
                else -> lines += lineNumber to line
            }
        }
        closeSection()
        return part ?: fail("no PART line")
    }

    private fun parseSection(kind: SectionKind, lines: List<Pair<Int, String>>): List<Block> =
        when (kind) {
            SectionKind.TABLES -> grouped(lines, "T ") { title, rows ->
                val cells = rows.map { (number, row) ->
                    lineNumber = number
                    row.split(" | ").map(String::trim)
                }
                if (cells.size < 2) fail("table without rows: $title")
                if (cells.any { it.size != cells[0].size }) fail("uneven table: $title")
                Block.Table(title, cells.first(), cells.drop(1))
            }
            SectionKind.TRANSFORMATIONS -> grouped(lines, "> ") { label, steps ->
                if (steps.size < 2) fail("transformation needs two steps: $label")
                Block.Transformation(label, steps.map { example(it) })
            }
            else -> lines.map { (number, line) ->
                lineNumber = number
                when (kind) {
                    SectionKind.EXAMPLES -> example(number to line)
                    SectionKind.MISTAKES -> {
                        val (wrong, right, why) = fields(line, 3)
                        Block.Mistake(wrong, right, why)
                    }
                    SectionKind.DIALOGUE -> {
                        if (": " !in line) fail("expected 'speaker: text': $line")
                        Block.Line(line.substringBefore(": "), example(number to line.substringAfter(": ")))
                    }
                    SectionKind.EXERCISES -> exercise(line)
                    else -> when {
                        line.startsWith("## ") -> Block.Heading(line.drop(3))
                        line.startsWith("D ") -> {
                            val words = line.drop(2).split(" ")
                            val diagram = DiagramKind.entries.find { it.marker == words[0] }
                                ?: fail("unknown diagram: $line")
                            if (diagram == DiagramKind.SLOTS) {
                                val slots = line.removePrefix("D slots ").split(" | ").map(String::trim)
                                if (slots.any { ":" !in it }) fail("expected word:label: $line")
                                Block.Diagram(diagram, slots)
                            } else {
                                Block.Diagram(diagram, words.drop(1))
                            }
                        }
                        line.startsWith("- ") -> Block.Bullet(line.drop(2))
                        else -> Block.Paragraph(line)
                    }
                }
            }
        }

    /** Splits [lines] into groups that each start with a [prefix] line. */
    private fun grouped(
        lines: List<Pair<Int, String>>,
        prefix: String,
        build: (String, List<Pair<Int, String>>) -> Block,
    ): List<Block> {
        val groups = mutableListOf<Pair<String, MutableList<Pair<Int, String>>>>()
        lines.forEach { (number, line) ->
            lineNumber = number
            if (line.startsWith(prefix)) {
                groups += line.removePrefix(prefix) to mutableListOf()
            } else {
                (groups.lastOrNull() ?: fail("expected a line starting with '$prefix'")).second +=
                    number to line
            }
        }
        return groups.map { (title, body) -> build(title, body) }
    }

    private fun example(numbered: Pair<Int, String>): Block.Example {
        lineNumber = numbered.first
        val parts = numbered.second.split(" = ")
        if (parts.size != 2) fail("expected 'original = English': ${numbered.second}")
        return Block.Example(parts[0].trim(), parts[1].trim())
    }

    private fun exercise(line: String): Block.Exercise {
        val kind = ExerciseKind.entries.find { line.startsWith(it.marker + " ") }
            ?: fail("unknown exercise type: $line")
        val body = line.drop(kind.marker.length + 1)
        if (kind != ExerciseKind.CHOICE) {
            val (question, answer, explanation) = fields(body, 3)
            return Block.Exercise(kind, question, emptyList(), answer, explanation)
        }
        val (question, optionText, correct, explanation) = fields(body, 4)
        val options = optionText.split(" / ").map(String::trim)
        val answer = correct.toIntOrNull()?.let { options.getOrNull(it - 1) }
            ?: fail("no option number '$correct'")
        // The files often have the answer in the same place. Mixed here, always the same way for a question.
        val mixed = if ("both" in options.last()) options else options.shuffled(Random(line.hashCode()))
        return Block.Exercise(kind, question, mixed, answer, explanation)
    }

    private fun fields(text: String, count: Int): List<String> {
        val fields = text.split(" | ").map(String::trim)
        if (fields.size != count || fields.any(String::isEmpty)) fail("expected $count fields: $text")
        return fields
    }

    private fun fail(message: String): Nothing =
        throw IllegalArgumentException("$fileName:$lineNumber: $message")
}
