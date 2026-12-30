package com.example.multilang

import com.example.multilang.course.Block
import com.example.multilang.course.Course
import com.example.multilang.course.CourseParser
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

/** Checks the courses that come with a romanization against their syllabus. */
@RunWith(Parameterized::class)
class ScriptCourseTest(private val folder: String, private val syllabus: String, private val script: Script) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun courses() = listOf<Array<Any>>(
            arrayOf<Any>("korean", "Korean", Script.KOREAN),
            arrayOf<Any>("japanese", "Japanese", Script.JAPANESE),
        )
    }

    private val course = Course(
        File("src/main/assets/courses/$folder").listFiles()!!
            .map { CourseParser(it.name).parse(it.readText()) }
            .sortedBy { it.number }
    )

    @Test
    fun matchesSyllabus() {
        val text = File("../CoursesMarkdown/${syllabus}_Mini_Grammar_Course.md").readText()
            .replace("\r", "").replace("--", "–")
        val parts = Regex("## Part (\\d+) – (.+)").findAll(text)
            .map { "${it.groupValues[1]} ${it.groupValues[2]}" }.toList()
        val lessons = Regex("### Lesson (\\d+) – (.+)\\n\\n((?:.+\\n)+)").findAll(text)
            .map { it.groupValues.drop(1).joinToString("|") { part -> plain(part) } }.toList()
        assertTrue(lessons.size > 70)
        assertEquals(parts, course.parts.map { "${it.number} ${it.title}" })
        assertEquals(lessons, course.lessons.map { "${it.number}|${plain(it.title)}|${plain(it.topics)}" })
    }

    /** Without readings and spaces, which only the app's version has. */
    private fun plain(text: String) = text.replace(Regex("《[^》]*》|\\s"), "")

    @Test
    fun everyLessonFollowsTheStructure() {
        val problems = mutableListOf<String>()
        course.lessons.forEach { lesson ->
            fun check(ok: Boolean, message: String) {
                if (!ok) problems += "Lesson ${lesson.number}: $message"
            }
            val kinds = lesson.sections.map { it.kind }
            check(kinds == SectionKind.entries, "sections $kinds")
            lesson.sections.forEach { check(it.blocks.isNotEmpty(), "empty ${it.kind}") }

            val blocks = lesson.sections.flatMap { it.blocks }
            val examples = blocks.filterIsInstance<Block.Example>()
            val lines = blocks.filterIsInstance<Block.Line>().map { it.text }
            check(examples.size >= 10, "${examples.size} examples")
            check(examples.distinct().size == examples.size, "repeated example")
            check(blocks.count { it is Block.Mistake } >= 3, "too few mistakes")
            check(lines.size >= 2, "dialogue too short")
            (examples + lines).forEach { check(script.appearsIn(it.original), "no script: ${it.original}") }
            (examples + lines).forEach { check(!script.appearsIn(it.english), "script in the English: ${it.english}") }
            blocks.filterIsInstance<Block.Table>().forEach {
                check(it.header.size in 2..4, "table '${it.title}' has ${it.header.size} columns")
            }
            val exercises = blocks.filterIsInstance<Block.Exercise>()
            check(exercises.map { it.kind }.toSet() == ExerciseKind.entries.toSet(), "exercise types")
            exercises.forEach {
                check(it.kind != ExerciseKind.FILL_IN || "___" in it.question, "no blank: ${it.question}")
                check(it.options.distinct() == it.options, "repeated option: ${it.question}")
                check(it.kind != ExerciseKind.BUILD || letters(it.question) == letters(it.answer), "words differ: ${it.question} -> ${it.answer}")
            }
            check(blocks.none { it.toString().split("**").size % 2 == 0 }, "unbalanced **")
        }
        assertTrue(problems.joinToString("\n", "\n"), problems.isEmpty())
    }

    private fun letters(text: String) = text.filter { it.isLetter() }.toList().sorted()

    /** Every bit of script has a romanization, and nothing of the script is left in it. */
    @Test
    fun everythingIsRomanized() {
        val problems = File("src/main/assets/courses/$folder").listFiles()!!.flatMap { file ->
            file.readLines().filter { script.appearsIn(it) }.flatMap { line ->
                script.stretches(line).map { line.substring(it) }
                    .filterNot { it.all { c -> c in "っッー" || c in '一'..'龯' } } // no sound of their own
                    .filter { script.appearsIn(script.romanize(it)) || script.romanize(it).none(Char::isLetter) }
                    .map { "${file.name}: $it -> ${script.romanize(it)}" }
            }
        }
        assertEquals(emptyList<String>(), problems)
    }

    /** The recommended transformations from the syllabus are part of the course. */
    @Test
    fun hasTheSampleTransformation() {
        val sample = File("../CoursesMarkdown/${syllabus}_Mini_Grammar_Course.md").readText()
            .replace("\r", "").substringAfterLast("English\n").lines()
            .map { it.trim().split(Regex(" {2,}")) }.filter { it.size == 3 && script.appearsIn(it[0]) }
        assumeTrue(sample.isNotEmpty())
        val steps = course.lessons.flatMap { it.sections }.flatMap { it.blocks }
            .filterIsInstance<Block.Transformation>().flatMap { it.steps }
            .map { script.display(it.original) to script.romanize(it.original) }
        sample.forEach { assertTrue("${it[0]} ${it[1]}", it[0] to it[1] in steps || it[0] to it[1] + "." in steps) }
    }
}
