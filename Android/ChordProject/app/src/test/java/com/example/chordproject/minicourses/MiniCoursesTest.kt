package com.example.chordproject.minicourses

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MiniCoursesTest {

    private inline fun <reified T : LessonBlock> each(check: (where: String, block: T) -> Unit) {
        ALL_MINI_COURSES.forEach { c ->
            c.lessons.forEach { l -> l.blocks.filterIsInstance<T>().forEach { check("${c.id} / ${l.fullTitle}", it) } }
        }
    }

    @Test
    fun lessonsAreNumberedAndComplete() {
        assertEquals(listOf(29, 30, 17, 30, 20, 20, 18, 34), ALL_MINI_COURSES.map { c -> c.lessons.count { it.number != null } })
        ALL_MINI_COURSES.forEach { c ->
            val numbered = c.lessons.filter { it.number != null }
            assertEquals((1..numbered.size).toList(), numbered.map { it.number })
            numbered.forEach { l ->
                assertEquals(l.fullTitle, 1, l.blocks.count { it is LessonBlock.Goal })
                assertEquals(l.fullTitle, 1, l.blocks.count { it is LessonBlock.Practice })
                assertTrue(l.fullTitle, l.blocks.size >= 6)
            }
        }
    }

    @Test
    fun tabsAreAlignedAndMatchTheirNotes() {
        val problems = mutableListOf<String>()
        each<LessonBlock.Tab> { where, tab ->
            val strings = tab.lines.filter { it.length > 1 && it[1] == '|' }
            if (strings.map { it.length }.distinct().size != 1) problems += "$where: uneven TAB '${tab.caption}'"
            // Other tunings repeat string names, so there every string must be shown
            val order = if (tab.tuning == Tuning.STANDARD) TAB_STRINGS.filter { s -> strings.any { it.startsWith(s) } }
                else tab.tuning.strings
            if (strings.map { it.take(1) } != order)
                problems += "$where: string order '${tab.caption}'"
            val actual = readTab(tab.lines).map { group -> group.map { it.pitch } }
            val expected = tab.notes.split(" ").map { group -> group.split("+").map { pitchClass(it) } }
            if (actual != expected) problems += "$where: '${tab.caption}' notes $expected but TAB has $actual"
        }
        assertEquals("", problems.joinToString("\n"))
    }

    @Test
    fun chordDiagramsContainOnlyChordNotes() {
        val problems = mutableListOf<String>()
        each<LessonBlock.Chords> { where, block ->
            val order = block.tuning.strings.asReversed()
            block.chords.forEach { chord ->
                val spelled = chordNotes(chord.name)
                val allowed = spelled.map { pitchClass(it) }
                val played = chord.frets.withIndex().filter { it.value >= 0 }.map { pitchAt(order[it.index], it.value) }
                if (chord.frets.size != 6) problems += "$where: ${chord.name} has ${chord.frets.size} strings"
                if (!allowed.containsAll(played)) problems += "$where: ${chord.name} $played not in $allowed"
                if (allowed[1] !in played) problems += "$where: ${chord.name} lacks its third (or fifth)"
                if ("7" in chord.name && allowed[3] !in played) problems += "$where: ${chord.name} lacks its seventh"
                if ("(" !in chord.name && played.first() != pitchClass(slashBass(chord.name) ?: chordNotes(chord.name)[0])) problems += "$where: ${chord.name} bass is not the root"
                val fretted = chord.frets.filter { it > 0 }
                if (fretted.isNotEmpty() && fretted.max() > 5 && fretted.max() - fretted.min() > 4) problems += "$where: ${chord.name} does not fit"
            }
        }
        assertEquals("", problems.joinToString("\n"))
    }

    @Test
    fun chartChordsAreKnown() = each<LessonBlock.ChordChart> { _, chart ->
        chart.rows.flatten().flatMap { it.split(" ") }.forEach { chordNotes(it) }
    }

    @Test
    fun fretboardsShowEveryListedNote() = each<LessonBlock.Fretboard> { where, neck ->
        val shown = neckNotes(neck.notes, neck.frets, neck.tuning)
        assertEquals("$where ${neck.caption}", neck.notes.toSet(), shown.map { it.name }.toSet())
        val pitches = neck.notes.map { pitchClass(it) }
        assertTrue("$where ${neck.caption}", (neck.chordTones + neck.root).all { pitchClass(it) in pitches })
    }

    @Test
    fun beatAccentsAreInRange() = each<LessonBlock.Beats> { where, beats ->
        assertTrue(where, beats.accents.isNotEmpty() && beats.accents.all { it in beats.counts.indices })
    }

    @Test
    fun theoryBasics() {
        assertEquals(listOf("B", "D", "F", "Ab"), chordNotes("Bdim7"))
        assertEquals(listOf("E", "G#", "B", "D", "F##"), chordNotes("E7#9"))
        assertEquals(listOf("Bb", "D", "F", "Ab"), chordNotes("Bb7"))
        assertEquals(listOf("D", "F#", "A"), chordNotes("D/F#"))
        assertEquals(listOf("A", "C", "E", "G"), chordNotes("Am/G"))
        assertEquals(listOf(7, 2, 7), readTab(listOf("G|-<12>-<7>-<5>-|")).map { it.single().pitch })
        LessonBuilder().apply { grid("", "", "1 & 2", "e 0.|3", "D .2|.") }.blocks.single().let {
            assertEquals(listOf("   1 &   2", "e|-0---|-3-|", "D|---2-|---|"), (it as LessonBlock.Tab).lines)
        }
        assertEquals(
            listOf(NeckNote(0, 0, "E"), NeckNote(0, 1, "F"), NeckNote(5, 0, "E"), NeckNote(5, 1, "F")),
            neckNotes(listOf("E", "F"), 0..1).filter { it.string == 0 || it.string == 5 }
        )
        assertEquals(listOf(listOf(TabNote("A", 0), TabNote("D", 12))), readTab(listOf("D|-12-|", "A|-0--|")))
    }
}
