package com.example.multilang

import com.example.multilang.course.Block
import com.example.multilang.course.Course
import com.example.multilang.course.CourseParser
import com.example.multilang.course.DiagramKind
import com.example.multilang.course.ExerciseKind
import com.example.multilang.course.SectionKind
import com.example.multilang.script.Script
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.io.File

/** Checks every course against its syllabus and the lesson structure the syllabus asks for. */
@RunWith(Parameterized::class)
class CourseTest(private val language: Language) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun languages() = Language.entries.filter { it.courseFolder != null }
    }

    private val script = language.script
    private val files = File("src/main/assets/courses/${language.courseFolder}").listFiles()!!.toList()
    private val course = Course(files.map { CourseParser(it.name).parse(it.readText()) }.sortedBy { it.number })

    private val syllabus: String = run {
        val name = if (language == Language.CHINESE) "Mandarin_Chinese" else language.displayName.replace(' ', '_')
        File("../CoursesMarkdown/${name}_Mini_Grammar_Course.md").readText().replace("\r", "")
    }

    @Test
    fun matchesSyllabus() {
        val text = syllabus.replace(" -- ", " – ")
        val parts = Regex("## Part (\\d+) – (.+)").findAll(text)
            .map { "${it.groupValues[1]} ${it.groupValues[2]}" }.toList()
        // The Italian syllabus lists its lessons in tables, the others under headings.
        val lessons = (Regex("(?m)^\\| (\\d+) \\| (.+?) \\| (.+) \\|$").findAll(text) +
            Regex("### Lesson (\\d+) – (.+)\\n\\n((?:.+\\n)+)").findAll(text))
            .map { it.groupValues.drop(1).joinToString("|") { part -> bare(part) } }.toList()
        assertTrue(lessons.size > 60)
        assertEquals(parts, course.parts.map { "${it.number} ${it.title}" })
        assertEquals(lessons, course.lessons.map { "${it.number}|${bare(it.title)}|${bare(it.topics)}" })
    }

    /** Without readings, which only the app's version has, and without layout. */
    private fun bare(text: String) =
        text.removePrefix("**Topics:**").replace("--", "–").replace(Regex("《[^》]*》|\\s"), "")

    @Test
    fun everyLessonFollowsTheStructure() {
        val problems = mutableListOf<String>()
        course.lessons.forEach { lesson ->
            fun check(ok: Boolean, message: String) {
                if (!ok) problems += "Lesson ${lesson.number}: $message"
            }
            val kinds = lesson.sections.map { it.kind }
            check(kinds == kinds.sorted() && kinds.distinct() == kinds, "section order $kinds")
            // Tables are only for lessons where they apply; the Italian syllabus does not ask for dialogues.
            val optional = setOf(SectionKind.TABLES) +
                if (language == Language.ITALIAN) setOf(SectionKind.DIALOGUE) else emptySet()
            check(kinds.containsAll(SectionKind.entries - optional), "sections $kinds")
            lesson.sections.forEach { check(it.blocks.isNotEmpty(), "empty ${it.kind}") }

            val blocks = lesson.sections.flatMap { it.blocks }
            val examples = blocks.filterIsInstance<Block.Example>()
            val lines = blocks.filterIsInstance<Block.Line>().map { it.text }
            check(examples.size >= 10, "${examples.size} examples")
            check(examples.distinct().size == examples.size, "repeated example")
            check(blocks.count { it is Block.Mistake } >= 3, "too few mistakes")
            if (script != null) (examples + lines).forEach {
                check(script.appearsIn(it.original), "no script: ${it.original}")
                check(!script.appearsIn(it.english), "script in the English: ${it.english}")
            }
            blocks.filterIsInstance<Block.Table>().forEach {
                check(it.header.size in 2..4, "table '${it.title}' has ${it.header.size} columns")
            }
            blocks.filterIsInstance<Block.Diagram>().filter { it.kind == DiagramKind.SLOTS }.flatMap { it.items }.forEach {
                check(':' !in plain(it.substringBeforeLast(":")), "two colons in the box $it")
            }
            val exercises = blocks.filterIsInstance<Block.Exercise>()
            check(exercises.map { it.kind }.containsAll(ExerciseKind.entries - ExerciseKind.READ), "exercise types")
            exercises.forEach {
                check(it.kind != ExerciseKind.FILL_IN || "___" in it.question, "no blank: ${it.question}")
                check(it.options.distinct() == it.options, "repeated option: ${it.question}")
                check(it.kind != ExerciseKind.BUILD || pieces(it.question) == pieces(it.answer), "words differ: ${it.question} -> ${it.answer}")
            }
            check(blocks.none { it.toString().split("**").size % 2 == 0 }, "unbalanced **")
            check(blocks.none { "^" in (script?.display(it.toString()) ?: it.toString()) }, "^ would be shown")
            check(blocks.none { Regex("\\{[^}]*\\}").findAll(it.toString()).any { m -> m.value == plain(m.value) } }, "unknown {} markup")
        }
        assertTrue(problems.joinToString("\n", "\n"), problems.isEmpty())
    }

    /** Always tapping the same option must not be a way to pass. */
    @Test
    fun answersAreSpreadOverTheOptions() {
        val choices = course.lessons.flatMap { it.sections }.flatMap { it.blocks }
            .filterIsInstance<Block.Exercise>().filter { it.kind == ExerciseKind.CHOICE }
        val places = choices.groupingBy { it.options.indexOf(it.answer) }.eachCount()
        assertTrue("$places", places.values.max() < choices.size * 0.55)
    }

    /** A build exercise and its answer have the same words, or for other scripts at least the same letters. */
    private fun pieces(text: String): List<String> =
        if (script != null) script.display(text).lowercase().filter { it.isLetter() }.map { it.toString() }.sorted()
        else text.lowercase().split(Regex("[^\\p{L}\\p{M}\\d]+")).filter { it.isNotEmpty() }.sorted()

    /** Arabic that a lesson shows without its sound: single letters and signs, and spellings that can be read in two ways. */
    private val BARE = Regex("((^| )ـ?(\\p{L}|ال|لا)[\\p{M}ـ]*)+|ـ?\\p{L}ـ?|\\p{M}|بشرب|كتابك|كتبت|بحبّك|ق《2》|ع《3》|خ《5》|ح《7》")

    /** Every bit of script has a romanization, and nothing of the script is left in it. */
    @Test
    fun everythingIsRomanized() {
        assumeTrue(script != null)
        script!!
        val problems = files.flatMap { file ->
            file.readLines().filter { script.appearsIn(it) }.flatMap { line ->
                script.stretches(line).map { line.substring(it) }
                    .filterNot { it.all { c -> c in "っッーъЪьЬא /" || script == Script.JAPANESE && c in '一'..'龯' } || script == Script.ARABIC && BARE.matches(it) }
                    .filter { script.appearsIn(script.romanize(it)) || script.romanize(it).none(Char::isLetter) }
                    .map { "${file.name}: $it -> ${script.romanize(it)}" }
            }
        }
        assertEquals(emptyList<String>(), problems)
    }

    private fun latin(text: String) =
        script?.let { listOfNotNull(it.romanize(text), it.phonetic(text)).joinToString(" ") }

    /** The recommended transformations of the syllabus are part of the course, with the same romanization. */
    @Test
    fun hasTheSampleTransformation() {
        val rows = syllabus.substringAfter("## Progressive", "").lines()
            .map { it.trim() }
            .map { if (it.startsWith("|")) it.trim('|', ' ').split(" | ") else it.split(Regex(" {2,}")) }
            .filter { it.size == (if (script == null) 2 else if (script == Script.ARABIC) 4 else 3) && it[0].any(Char::isLetter) }
            .filter { it.last() != "English" && (script == null || script.appearsIn(it[0])) }
        assumeTrue(rows.isNotEmpty())
        val steps = course.lessons.flatMap { it.sections }.flatMap { it.blocks }.flatMap {
            when (it) {
                is Block.Transformation -> it.steps
                is Block.Example -> listOf(it)
                else -> emptyList()
            }
        }.map { plain(script?.display(it.original) ?: it.original) to latin(it.original) }
        rows.forEach { row ->
            val romanization = if (script == null) null else row.subList(1, row.size - 1).joinToString(" ")
            assertTrue("$row", row[0] to romanization in steps || row[0] to "$romanization." in steps)
        }
    }
}
