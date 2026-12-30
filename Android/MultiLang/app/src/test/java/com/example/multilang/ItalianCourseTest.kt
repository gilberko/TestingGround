package com.example.multilang

import com.example.multilang.course.Block
import com.example.multilang.course.Course
import com.example.multilang.course.CourseParser
import com.example.multilang.course.ExerciseKind
import com.example.multilang.course.SectionKind
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** Checks the course assets against the syllabus and its recommended lesson structure. */
class ItalianCourseTest {
    private val course = Course(
        File("src/main/assets/courses/italian").listFiles()!!
            .map { CourseParser(it.name).parse(it.readText()) }
            .sortedBy { it.number }
    )

    @Test
    fun matchesSyllabus() {
        val lines = File("../CoursesMarkdown/Italian_Mini_Grammar_Course.md").readLines()
        val parts = lines.mapNotNull { Regex("## Part (\\d+) – (.+)").matchEntire(it) }
            .map { "${it.groupValues[1]} ${it.groupValues[2]}" }
        val lessons = lines.mapNotNull { Regex("\\| (\\d+) \\| (.+?) \\| (.+) \\|").matchEntire(it) }
            .map { it.groupValues.drop(1).joinToString(" | ") }
        assertEquals(parts, course.parts.map { "${it.number} ${it.title}" })
        assertEquals(lessons, course.lessons.map { "${it.number} | ${it.title} | ${it.topics}" })
    }

    @Test
    fun everyLessonFollowsTheStructure() {
        val problems = mutableListOf<String>()
        course.lessons.forEach { lesson ->
            fun check(ok: Boolean, message: String) {
                if (!ok) problems += "Lesson ${lesson.number}: $message"
            }
            val kinds = lesson.sections.map { it.kind }
            // Tables are only for lessons where they apply.
            check(kinds == kinds.sorted() && kinds.distinct() == kinds, "section order $kinds")
            check(kinds.containsAll(SectionKind.entries - SectionKind.TABLES - SectionKind.DIALOGUE), "sections $kinds")
            lesson.sections.forEach { check(it.blocks.isNotEmpty(), "empty ${it.kind}") }

            val blocks = lesson.sections.flatMap { it.blocks }
            val examples = blocks.filterIsInstance<Block.Example>()
            check(examples.size >= 10, "${examples.size} examples")
            check(examples.distinct().size == examples.size, "repeated example")
            check(blocks.count { it is Block.Mistake } >= 3, "too few mistakes")
            blocks.filterIsInstance<Block.Table>().forEach {
                check(it.header.size in 2..4, "table '${it.title}' has ${it.header.size} columns")
            }
            val exercises = blocks.filterIsInstance<Block.Exercise>()
            check(exercises.map { it.kind }.toSet() == (ExerciseKind.entries - ExerciseKind.READ).toSet(), "exercise types")
            exercises.forEach {
                check(it.kind != ExerciseKind.FILL_IN || "___" in it.question, "no blank: ${it.question}")
                check(it.options.distinct() == it.options, "repeated option: ${it.question}")
                check(it.kind != ExerciseKind.BUILD || sameWords(it.question, it.answer), "words differ: ${it.question} -> ${it.answer}")
            }
            check(blocks.none { it.toString().split("**").size % 2 == 0 }, "unbalanced **")
        }
        assertTrue(problems.joinToString("\n", "\n"), problems.isEmpty())
    }

    /** The answer to a build exercise uses exactly the given words. */
    private fun sameWords(question: String, answer: String): Boolean {
        fun words(text: String) =
            text.lowercase().split(Regex("[^\\p{L}\\d]+")).filter { it.isNotEmpty() }.sorted()
        return words(question) == words(answer)
    }
}
