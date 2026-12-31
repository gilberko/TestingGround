package com.example.chordproject.minicourses

fun countryFingerstyleCourse() = MiniCourse(
    id = "country_fingerstyle",
    title = "Country Fingerstyle Guitar",
    subtitle = "20 lessons: Travis picking, Chet Atkins, Marcel Dadi and solo arranging",
    intro = "For players who know open and barre chords, basic scales and TAB, but are new to an independent thumb. Use an " +
        "acoustic or a clean electric guitar in standard tuning. A thumbpick is optional. p = thumb, i = index, m = middle, " +
        "a = ring. In TABs with counts above them, every column is one time slot, and a dash means no new note, not silence. " +
        "All TABs are original. Work slowly, raise the tempo after three clean repetitions, and stop if anything hurts.",
    sections = listOf(
        CourseSection("Part I: The Independent Thumb", listOf(
            country1(), country2(), country3(), country4(), country5(), country6(), country7()
        )),
        CourseSection("Part II: The Players", listOf(
            country8(), country9(), country10(), country11(), country12(), country13(), country14()
        )),
        CourseSection("Part III: More Techniques", listOf(country15(), country16(), country17(), country18())),
        CourseSection("Part IV: Arranging and Composing", listOf(country19(), country20())),
        CourseSection("After the lessons", listOf(countryRoutine()))
    )
)

// ── The independent thumb ────────────────────────────────────────────────────

private fun country1() = lesson(1, "Introduction to Country Fingerstyle Guitar") {
    h("One guitar, three musicians")
    p("In an ordinary arpeggio the notes of a chord follow one another in a fixed pattern. In country fingerstyle the thumb keeps a steady bass like a bass player, while the fingers play a free melody above it. The two parts do not depend on each other.")
    h("The people behind the style")
    b(
        "Merle Travis:: made the thumb-driven style from Kentucky famous",
        "Chet Atkins:: refined it into smooth, complete arrangements",
        "Marcel Dadi:: brought it to a large audience in France",
        "Jerry Reed:: added funk and syncopation",
        "Tommy Emmanuel:: turned it into a full-band sound on one guitar"
    )
    h("Three ways to pick")
    b(
        "Bare thumb:: warm and easy to control",
        "Thumbpick:: a clear, strong bass. It needs a few weeks to feel natural.",
        "Hybrid picking:: a flat pick between thumb and index, with m and a on the high strings"
    )
    h("First exercise")
    chart("Progression", "C | G7 | C | C")
    chords("Chords", "C" to "x32010", "G7" to "320001")
    grid("Bass on 1 and 3, chord on 2 and 4", "C G+C+E E G+C+E G G+B+F D G+B+F", "1 2 3 4 1 2 3 4",
        "e .0.0|.1.1",
        "B .1.1|.0.0",
        "G .0.0|.0.0",
        "D ..2.|..0.",
        "A 3...|....",
        "E ....|3...")
    practice("60 BPM",
        "Play the thumb notes alone.",
        "Add the chords with i, m and a together.",
        "Try bare thumb and thumbpick and compare the sound.",
        "Change chords without losing beat 1.")
    goal("The bass notes come exactly on 1 and 3 through every chord change.")
}

private fun country2() = lesson(2, "Thumb Independence and Alternating Bass") {
    h("Root and another chord tone")
    p("Alternating bass moves between two or three chord notes on the lower strings. The root comes on beat 1. The other notes are usually the fifth or the third.")
    b(
        "C:: strings 5 and 4 (C and E). Add low G on string 6, fret 3, for a root and fifth.",
        "G:: strings 6 and 4 (G and D)",
        "D:: strings 4 and 5 (D and A)",
        "F:: strings 6 and 5 (F and C)"
    )
    chart("Progression", "C | F | G7 | C")
    chords("Hold the full shapes", "C" to "x32010", "F" to "133211", "G7" to "320001")
    grid("Four quarter notes per bar, thumb only", "C E G E F C F C G D G D C E G E", "1 2 3 4 1 2 3 4 1 2 3 4 1 2 3 4",
        "D .2.2|....|.0.0|.2.2",
        "A 3...|.3.3|....|3...",
        "E ..3.|1.1.|3.3.|..3.")
    p("In C, the ring finger moves from string 5 to string 6 for the low G and then back. If that is too much at first, play C E C E.")
    h("Automatic")
    p("The aim is that the thumb runs without your attention. A good test is to speak while playing. If you can count aloud or answer a simple question, the thumb is ready.")
    practice("60 BPM",
        "Play one chord for a minute.",
        "Count aloud: one, two, three, four.",
        "Play the whole progression with thumb only.",
        "Say your address or a rhyme while the thumb continues.")
    goal("You can speak in full sentences while the bass keeps going.")
}

private fun country3() = lesson(3, "Travis Picking") {
    h("Two meanings")
    p("Merle Travis played with the thumb and mostly just the index finger, often brushing several strings with the thumb. Today, Travis picking also means any pattern with a steady alternating thumb and syncopated notes from two or three fingers. This lesson uses the modern meaning.")
    h("The C pattern")
    grid("Thumb on the beats, fingers between them", "C C E G G E E C", "1 & 2 & 3 & 4 &",
        "e .....0..",
        "B .1.....1",
        "G ...0....",
        "D ..2...2.",
        "A 3.......",
        "E ....3...")
    p("The thumb plays C E G E on the four beats. The fingers play C, G, E and C on the &. No beat has two notes at once, so you can learn it very slowly as one stream.")
    h("The same idea in G and Am")
    grid("G", "G B D G G G D B", "1 & 2 & 3 & 4 &",
        "e .....3..",
        "B .0.....0",
        "G ...0....",
        "D ..0...0.",
        "E 3...3...")
    grid("Am", "A C E A E E E C", "1 & 2 & 3 & 4 &",
        "e .....0..",
        "B .1.....1",
        "G ...2....",
        "D ..2...2.",
        "A 0.......",
        "E ....0...")
    chart("Then join them", "C | G | Am | G")
    chords("Chords", "C" to "x32010", "G" to "320003", "Am" to "x02210")
    practice("55 BPM, later up to 80",
        "Thumb alone for eight bars.",
        "Add only the note on the & of 1.",
        "Add the other finger notes one by one.",
        "Loop the C pattern until you can look away.",
        "Change chords. The thumb must not wait for the fingers.")
    goal("Two minutes of the pattern without a break in the bass pulse.")
}

private fun country4() = lesson(4, "Combining Bass Lines and Melodies") {
    h("Pinch, offbeat, hold")
    b(
        "Pinch:: thumb and finger play at the same moment.",
        "Offbeat note:: a melody note between two bass notes.",
        "Held note:: the melody rings while the bass moves on."
    )
    grid("A phrase in C", "C+E E F G+G E E", "1 & 2 & 3 & 4 &",
        "e 0..13..0",
        "D ..2...2.",
        "A 3.......",
        "E ....3...")
    p("The melody is E, F, G, E. F comes on the & of 2, a little before you expect it, and G is a pinch on 3. The last E, on the & of 4, already belongs to the next bar.")
    h("The left hand")
    p("Hold a C shape as long as it helps. For F and G you may need to lift the index finger or use the little finger. Keep only the bass notes that you need: C, E and low G.")
    h("Melody first")
    p("The melody must be louder than the bass. Play the bass with less force, and give the finger notes a deeper stroke. A light palm mute on the bass strings also helps, as Lesson 6 shows.")
    chart("Then use the phrase over", "C | C | G7 | C")
    tab("Melody alone, to sing and memorize", "E F G E",
        "e|-0-1-3-0-|")
    practice("50 BPM",
        "Sing the melody.",
        "Play the bass alone, four times.",
        "Play the melody alone with the correct rhythm.",
        "Put them together beat by beat.",
        "Record and check which part is louder.")
    goal("Someone who listens hums the melody and not the bass.")
}

private fun country5() = lesson(5, "Country Chord Progressions and Voicings") {
    h("Three families")
    chart("I-IV-V in C", "C | F | G7 | C")
    chart("I-vi-IV-V in G", "G | Em | C | D7")
    chart("I-VI7-II7-V7 in C", "C | A7 | D7 | G7")
    h("Secondary dominants")
    p("A7 and D7 are not in the key of C, where you would expect Am and Dm. Each is the dominant of the next chord: A7 leads to D, D7 leads to G, and G7 leads home to C. The new notes C# and F# give the progression its ragtime color.")
    chords("Open shapes", "A7" to "x02020", "D7" to "xx0212", "G7" to "320001", "Em" to "022000", "F" to "133211")
    h("A melody note on top")
    p("The highest note of a chord is heard as melody. Look for shapes that have the note you want on the high strings.")
    chords("G on top, G on top, F# on top, F on top", "C" to "x32013", "A7" to "x02023", "D7" to "xx0212", "G7" to "320001")
    tab("The top line of these four chords", "G G F# F",
        "    C A7 D7 G7",
        "e|-3-3-2-1-|")
    h("Partial shapes")
    p("You rarely need all six strings. A bass note and two or three notes on the high strings are enough, and they can move along the neck. The D7 shape on the four high strings becomes E7 two frets higher.")
    chords("One shape, two chords", "D7" to "xx0212", "E7" to "xx2434")
    practice("65 BPM",
        "Play each progression, one bar per chord, with alternating bass.",
        "Name the root of each chord before you play it.",
        "Play the four chords with the melody G G F# F.",
        "Find another top line for C, A7, D7 and G7.")
    goal("You can explain where A7 and D7 lead, and play the progression without a chart.")
}

private fun country6() = lesson(6, "Palm Muting and Bass Articulation") {
    h("A bass that thumps")
    p("Place the edge of the picking hand lightly on the bass strings, right at the bridge. The bass becomes short and percussive. The high strings stay free, so the melody still rings.")
    b(
        "Too far from the bridge:: the pitch disappears.",
        "Too much pressure:: the notes go sharp and dull.",
        "Hand too flat:: the high strings are muted too. Turn the hand slightly toward the bass side."
    )
    chart("Progression", "E | A | B7 | E")
    chords("Chords", "E" to "022100", "A" to "x02220", "B7" to "x21202")
    grid("Over E. Mute the thumb notes, let the high notes ring", "E B E E E B E E", "1 & 2 & 3 & 4 &",
        "e ...0...0",
        "B .0...0..",
        "D ..2...2.",
        "E 0...0...")
    grid("Over A", "A C# E E A C# E E", "1 & 2 & 3 & 4 &",
        "e ...0...0",
        "B .2...2..",
        "D ..2...2.",
        "A 0...0...")
    p("Two different sounds make two different musicians. Even with the same volume, the short bass and the ringing melody are easy to tell apart.")
    practice("60 BPM",
        "Play the open low E while you move the palm slowly from the bridge toward the soundhole. Find the best spot.",
        "Play the bass of all three chords muted.",
        "Add the high notes and check that they ring.",
        "Record four bars open and four bars muted, and compare.")
    goal("The bass is short, the treble rings, and both have a clear pitch.")
}

private fun country7() = lesson(7, "Syncopation and Rhythmic Independence") {
    h("Melody between the beats")
    p("The bass stays on 1, 2, 3 and 4. The melody goes where it wants. Notes on the & sound early or late against the bass, and the style lives from that tension.")
    beats("Melody accents to practice: & of 1, & of 2, & of 4", "1 & 2 & 3 & 4 &", "2 4 8")
    chart("Progression", "C | Am | F | G7")
    grid("Over C", "C E E G G E C", "1 & 2 & 3 & 4 &",
        "e .0.3....",
        "B .......1",
        "D ..2...2.",
        "A 3.......",
        "E ....3...")
    grid("Same rhythm over Am", "A E E A E E C", "1 & 2 & 3 & 4 &",
        "e .0.5....",
        "B .......1",
        "D ..2...2.",
        "A 0.......",
        "E ....0...")
    h("Anticipation, rest, tie")
    b(
        "Anticipation:: play a note of the next chord on the & of 4, before the chord arrives.",
        "Tie:: let that note ring over the bar line instead of playing it again on beat 1.",
        "Rest:: leave a whole beat without melody. The bass alone keeps the listener's attention."
    )
    h("Build independence step by step")
    p("Do not learn the whole pattern at once. Start with the bass and one melody note. When the bass no longer reacts, add the next note.")
    practice("60 BPM",
        "Tap the bass with your foot and clap the melody.",
        "Play bass and only the & of 1. Then add the & of 2 and the & of 4.",
        "Play the progression with the same rhythm.",
        "Invent three melodies over the same C bass.")
    goal("Three different melodies, and the bass sounds the same under each.")
}

// ── The players ──────────────────────────────────────────────────────────────

private fun country8() = lesson(8, "Chet Atkins: Style and Musical Vocabulary") {
    h("What to listen for")
    b(
        "A smooth, quiet bass that never draws attention to itself",
        "The melody comes first, and the arrangement serves it",
        "Chord inversions that let the melody stay on top",
        "A clear electric tone and touches of jazz harmony"
    )
    h("Color chords")
    chords("C with an added sixth and a major seventh", "C" to "x32010", "C6" to "x32210", "Cmaj7" to "x32000")
    p("C6 adds A and Cmaj7 adds B. Both are stable enough to be used as the home chord. Move from C to Cmaj7 to C6 and you hear the line C, B, A inside the chord.")
    chart("Progression", "C | A7 | D7 | G7")
    chords("The other chords", "A7" to "x02020", "D7" to "xx0212", "G7" to "320001")
    h("A top line with alternating bass")
    grid("C and A7", "C+E E G+G E A+C# E A+G E", "1 2 3 4 1 2 3 4",
        "e 0.3.|..3.",
        "B ....|2...",
        "D .2.2|.2.2",
        "A 3...|0.0.",
        "E ..3.|....")
    p("Under C the melody is E and G, and under A7 it is C# and G. C# is the third of A7 and G its seventh, so two melody notes describe the whole chord.")
    h("Tone")
    p("A clean amplifier, light compression and a little reverb. Slapback echo is a typical addition. These are only starting points.")
    h("Listening")
    b("Mr. Sandman", "Windy and Warm", "Yakety Axe")
    p("Follow the bass through a whole piece, then the melody, then the short chord fills between the phrases.")
    practice("60 BPM",
        "Play C, Cmaj7, C6, Cmaj7 with alternating bass.",
        "Learn the top line.",
        "Continue it over D7 and G7 with F# and F.",
        "Add C6 as the last chord.")
    goal("The melody stays connected while the bass and the chords change below it.")
}

private fun country9() = lesson(9, "Chet Atkins: Technique Workshop") {
    h("Pinch and fill")
    grid("In G. Mute the bass lightly", "G+G D E G+B G D G", "1 & 2 & 3 & 4 &",
        "e 3..0...3",
        "B ....0...",
        "G .....0..",
        "D ..0...0.",
        "E 3...3...")
    p("The two pinches on 1 and 3 hold the bar together. The other finger notes fall around them. E, the sixth of G, makes the line sweet.")
    h("Fill the gaps")
    p("When the melody holds a long note or rests, play a short chord fragment on the high strings and then return to the melody. The fill must be quieter than the melody.")
    grid("A melody note on 1, then fills on the & of 2 and the & of 4", "G+D D G+B G D G+B", "1 & 2 & 3 & 4 &",
        "B 3..0...0",
        "G ...0...0",
        "D ..0...0.",
        "E 3...3...")
    h("Your own arrangement")
    chart("Progression", "G | C | D7 | G")
    chords("Chords", "G" to "320003", "C" to "x32010", "D7" to "xx0212")
    tab("A melody to start with", "B D E C A F# G",
        "    G   C   D7  G",
        "e|-----0-----2-3-|",
        "B|-0-3---1-------|",
        "G|---------2-----|")
    practice("60 BPM, later up to 90",
        "Play the first exercise as bass only, then melody only.",
        "Join them. Check that both notes of a pinch sound together.",
        "Play the melody with a root in the bass on every beat 1.",
        "Fill in the alternating bass.",
        "Add one chord fill, only one.")
    goal("A four-bar arrangement in which melody, bass and fill can be told apart.")
}

private fun country10() = lesson(10, "Marcel Dadi: Style and Musical Vocabulary") {
    h("Nashville in France")
    p("Marcel Dadi (1951-1996) was a French guitarist and composer, born in Tunisia, who loved the music of Chet Atkins and Merle Travis. Through records, books of TAB and teaching, Dadi introduced a generation of French players to country fingerpicking.")
    h("Typical features")
    b(
        "Tuneful original pieces that are easy to remember",
        "Alternating bass with ragtime colors",
        "Clear form, with sections that contrast",
        "Melody and bass that interlock like gears"
    )
    h("Smooth voice leading")
    chart("Progression", "C | E7 | Am", "D7 | G7 | C")
    chords("Chords", "C" to "x32010", "E7" to "020100", "Am" to "x02210", "D7" to "xx0212", "G7" to "320001")
    tab("One inner line through all six chords", "G G# A F# F E",
        "    C E7 Am D7 G7 C",
        "G|-0-1-2-------|",
        "D|-------4-3-2-|")
    p("G rises by half steps to A, and then the line falls through F# and F to E. With such small steps, the chords seem to grow out of each other. E7 is the dominant of Am, D7 the dominant of G7.")
    h("Listening")
    b("Song for Chet", "Saturday Night Shuffle, in Dadi's version", "The album La Guitare à Dadi")
    p("Choose eight bars and tap the bass. Then count how many melody notes fall together with it and how many fall between.")
    practice("60 BPM",
        "Play the inner line and say the chord names.",
        "Play the chords with alternating bass, one bar each.",
        "Bring out one note of the inner line in every chord.",
        "Do not hurry. Smooth changes matter more than speed.")
    goal("The six chords sound like one movement and not like six separate shapes.")
}

private fun country11() = lesson(11, "Marcel Dadi: Technique Workshop") {
    h("A ragtime-flavored phrase")
    grid("Over Am", "A+C E E C A G E E", "1 & 2 & 3 & 4 &",
        "e .0...3.0",
        "B 1..1....",
        "D ..2...2.",
        "A 0...0...")
    p("Only one melody note falls on a beat. All others are on the &. That is ragtime: a straight bass and a melody that keeps missing it.")
    grid("Over D7, same bass timing", "D+C F# A C D F# A C", "1 & 2 & 3 & 4 &",
        "e .2...2..",
        "B 1..1...1",
        "D 0...0...",
        "A ..0...0.")
    grid("Over G7", "G+B F D B G F D D", "1 & 2 & 3 & 4 &",
        "e .1...1..",
        "B 0..0...3",
        "D ..0...0.",
        "E 3...3...")
    chords("Chords", "Am" to "x02210", "D7" to "xx0212", "G7" to "320001", "C" to "x32010")
    h("From exercise to piece")
    b(
        "Motif:: choose one of the three rhythms and give it a memorable ending.",
        "Contrast:: use long notes or another register in bars 5 and 6.",
        "Cadence:: D7, G7, C closes the piece."
    )
    chart("A plan for eight bars", "Am | Am | D7 | G7", "C | Am | D7 G7 | C")
    practice("50 BPM",
        "Learn each bar on its own.",
        "Join the three bars and end on C.",
        "Clap the melody rhythm against your foot.",
        "Write your own eight bars with the plan.",
        "Try them with and without a thumbpick.")
    goal("An eight-bar piece with a motif that you remember the next day.")
}

private fun country12() = lesson(12, "Merle Travis and Traditional Country Picking") {
    h("The thumb as a rhythm section")
    p("Merle Travis came from Muhlenberg County in Kentucky, where several players shared a thumb-and-finger style. The thumb does not pick single notes only. On beats 2 and 4 it brushes two or three neighboring strings, so the bass is also the rhythm guitar.")
    h("Bass, brush, bass, brush")
    grid("Over E: thumb on every beat, index between", "E E E+G# E B E+G# E", "1 & 2 & 3 & 4 &",
        "e .0.....0",
        "B .....0..",
        "G ..1...1.",
        "D ..2...2.",
        "E 0...0...")
    p("The brush is light. The thumb falls through the strings with its weight and stops at the G string. The index finger plays all the melody notes.")
    grid("Over A", "A E E+A E A C# E+A E", "1 & 2 & 3 & 4 &",
        "e .0.0...0",
        "B .....2..",
        "G ..2...2.",
        "D ..2...2.",
        "A 0...0...")
    chart("Progression", "E | A | B7 | E")
    chords("Chords", "E" to "022100", "A" to "x02220", "B7" to "x21202")
    h("Compared with Atkins")
    b(
        "Travis:: driving, a little rough, with a full brush",
        "Atkins:: single bass notes, smoother and more even"
    )
    p("Neither is better. Choose the texture that suits the song.")
    h("Listening")
    b("Cannon Ball Rag", "Nine Pound Hammer")
    practice("60 BPM",
        "Play only thumb and brush, muted, for two minutes.",
        "Add one index note on the & of 4.",
        "Add the rest of the melody.",
        "Take it through E, A and B7.",
        "Play the same bar with single bass notes and compare.")
    goal("The brush on 2 and 4 swings, and the melody stays above it.")
}

private fun country13() = lesson(13, "Jerry Reed: Funky Country Fingerstyle") {
    h("Country meets funk")
    b(
        "Bass lines with syncopation instead of a strict alternation",
        "Short chord stabs between the beats",
        "Unusual shapes that mix open and fretted strings",
        "Percussive attack and humor"
    )
    h("An E7 groove")
    grid("Thumb on 1 and 3, stabs on the & of 2 and the & of 4", "E G#+D+E E G#+D+E", "1 & 2 & 3 & 4 &",
        "e ...0...0",
        "B ...3...3",
        "G ...1...1",
        "E 0...0...")
    p("Make the stabs very short: release the pressure of the left hand right after the attack. The silence on 2 and 4 is part of the groove.")
    chords("Chords", "E7" to "020130", "A7" to "x02020", "B7" to "x21202")
    h("Add a hammer-on")
    tab("Minor third to major third, with D on top", "G+D G#",
        "B|-3-----|",
        "G|-0h1---|")
    h("A bass line with its own idea")
    grid("Low notes only", "E E G G# B", "1 & 2 & 3 & 4 &",
        "A ......2.",
        "E 0..034..")
    chart("Then try", "E7 | E7 | A7 | E7")
    h("Listening")
    b("The Claw", "Jerry's Breakdown")
    p("The speed is impressive, but listen to the rhythm first. Tap your foot and notice how much happens between the taps.")
    practice("55 BPM",
        "Play the groove muted, as percussion.",
        "Play it with notes and keep the stabs short.",
        "Add the hammer-on only when the groove is stable.",
        "Alternate one bar of groove with one bar of bass line.")
    goal("The groove works for one minute without any ornament.")
}

private fun country14() = lesson(14, "Tommy Emmanuel: Modern Fingerstyle") {
    h("The whole band")
    p("Tommy Emmanuel, from Australia, builds on Travis and Atkins and adds a wide dynamic range, percussion on the guitar body and a very strong pulse. The listener seems to hear bass, drums, rhythm guitar and singer.")
    h("A bass that walks down")
    chart("Progression", "G | D/F# | Em | C")
    chords("Chords", "G" to "320003", "D/F#" to "200232", "Em" to "022000", "C" to "x32010")
    tab("Bass line", "G F# E C",
        "A|-------3-|",
        "E|-3-2-0---|")
    p("D/F# is a D chord with F# in the bass. It joins G and Em by steps, so the ear follows the bass as a second melody.")
    h("Add percussion")
    grid("Over G. x is a gentle slap on the muted strings", "G B G G B G", "1 & 2 & 3 & 4 &",
        "e ...3...3",
        "B .0...0..",
        "G ..x...x.",
        "E 3...3...")
    p("For the slap, let the picking hand fall softly onto the strings on beats 2 and 4. Do not hit hard: it hurts your hand and may damage the guitar. The effect comes from timing.")
    h("Dynamics")
    p("Play the same four bars very softly and then with full sound. Most players speed up when they get louder. Use a metronome to check.")
    h("Listening")
    b("Angelina, an original ballad", "Classical Gas by Mason Williams, as performed by Emmanuel")
    practice("65 BPM",
        "Play the bass line, then the full chords.",
        "Play bass and slap only: 1 slap 3 slap.",
        "Add the high notes.",
        "Play four bars soft and four bars loud at the same tempo.")
    goal("Loud and soft versions have the same tempo, and the slap never covers the melody.")
}

// ── More techniques ──────────────────────────────────────────────────────────

private fun country15() = lesson(15, "Walking Bass Lines and Chord Transitions") {
    h("Steps between the roots")
    p("A walking line fills the space between two roots. A diatonic line uses notes of the key. A chromatic line also uses the half steps between them.")
    grid("From G7 to C, quarter notes", "G A B G C", "1 2 3 4 1",
        "A .02.|3",
        "E 3..3|.")
    p("The B is a half step below C and pulls toward it. In this version the bass returns to G and then falls to C. For a straight walk, play G, A, B and go directly to C.")
    grid("From C to Am: down through B", "C E B B A", "1 2 3 4 1",
        "D .2..|.",
        "A 3.22|0")
    grid("From G to Am with a chromatic step", "G D G G# A", "1 2 3 4 1",
        "D .0..|.",
        "A ....|0",
        "E 3.34|.")
    chart("Practice", "C | Am | G7 | C")
    chords("Chords", "C" to "x32010", "Am" to "x02210", "G7" to "320001")
    h("Keep something above")
    p("Hold a chord note on a high string while the bass walks. For example, let the open G string ring under or above the line from C to B to A. The chord then remains audible.")
    h("How often?")
    p("One walk every four bars has a strong effect. One in every bar takes the calm out of the music. Use walks to announce an important chord.")
    practice("60 BPM",
        "Play each transition alone and say the notes.",
        "Go back to alternating bass right after each walk.",
        "Hold a high note above the walking line.",
        "Play the progression with only two walks. Choose the best places.")
    goal("Every walk arrives at the new root on beat 1.")
}

private fun country16() = lesson(16, "Hammer-Ons, Pull-Offs and Open-String Licks") {
    h("Free time for the picking hand")
    p("When the left hand makes a note, the right hand is free. While a hammer-on sounds, the thumb can already play the next bass note. This is how players manage fast ornaments over a steady bass.")
    tab("High e figure over D and A in the bass", "D+E F# E A+E F# E",
        "e|-0h2p0-----0h2p0-|",
        "D|-0---------------|",
        "A|-----------0-----|")
    tab("B string figure over a G bass", "G+B C B",
        "B|-0h1p0-|",
        "E|-3-----|")
    p("Pick the first note together with the bass. The other two come from the left hand. They must be in time: count them as a triplet or as two sixteenths and an eighth, and stay with your choice.")
    h("Major pentatonic fills")
    neck("G major pentatonic, open position", "G A B D E", "G", "B D", 0..3)
    tab("From G to C: the fill lands on E, the third of C", "D E D B A G E",
        "    G             C",
        "e|---0-----------|",
        "B|-3---3-0-------|",
        "G|---------2-0---|",
        "D|-------------2-|")
    p("A fill belongs to the end of a phrase. It leads into the next chord, so choose its last note first: a chord tone of the chord that comes.")
    chart("Practice", "G | C | D7 | G")
    practice("55 BPM",
        "Play the hammer-ons without bass, and make all three notes equal.",
        "Add the bass on the first note.",
        "Play the fill and arrive on E exactly on beat 1.",
        "Find a fill from C to D7 that ends on F#.")
    goal("The ornaments do not disturb the bass, and each fill lands on a chord tone.")
}

private fun country17() = lesson(17, "Harmonics and Harp-Style Playing") {
    h("Natural harmonics")
    tab("Touch the string above the fret wire, pluck, and lift", "E B E",
        "e|-<12>-<7>-<5>-|")
    tab("Across the strings at fret 12", "G B E",
        "e|-----------<12>-|",
        "B|------<12>------|",
        "G|-<12>-----------|")
    p("Pluck near the bridge for a clearer sound. The finger touches without pressing and leaves right away.")
    h("Artificial octave harmonics (optional)")
    b(
        "Fret a note with the left hand, for example fret 3.",
        "Touch the same string twelve frets higher, at fret 15, with the tip of the right index finger.",
        "Pluck behind it with the thumb or the ring finger.",
        "When the left hand moves, the right hand moves by the same number of frets."
    )
    p("This was one of Chet Atkins's specialties. It takes months to master. You do not need it to complete the course.")
    h("Harp style")
    p("Put neighboring scale notes on different strings so that they ring into each other, as on a harp. Do not lift a finger until you need it.")
    tab("G to E across the strings, let everything ring", "G A B C D E",
        "e|-----------0-|",
        "B|-----0---3---|",
        "G|---2---5-----|",
        "D|-5-----------|")
    p("Harp style with artificial harmonics alternates a harmonic on a low string with a normal note on a high string.")
    chart("Slow chords to decorate", "G | Em | C | G")
    practice("50 BPM",
        "Find each natural harmonic five times in a row.",
        "Alternate a harmonic at fret 12 and a normal open string.",
        "Play the harp line and check that at least two notes always ring together.",
        "If you like, try one artificial harmonic at the end of a phrase.")
    goal("Clear natural harmonics at three frets, and a harp line without gaps.")
}

private fun country18() = lesson(18, "Ragtime and Country Blues Fingerstyle") {
    h("Ragtime: straight and syncopated")
    chart("Ragtime circle", "C | A7 | D7 | G7")
    p("Eighth notes are even. The interest comes from melody notes off the beat over a regular alternating bass.")
    h("Country blues: shuffle")
    chart("12-bar blues in E", "E7 | E7 | E7 | E7", "A7 | A7 | E7 | E7", "B7 | A7 | E7 | B7")
    chords("Chords", "E7" to "020100", "A7" to "x02020", "B7" to "x21202")
    p("In a shuffle the first half of the beat is longer than the second. The bass is often a single repeated note, a monotonic bass, instead of an alternation.")
    tab("Over E: hammer from G to G#, with low E on every beat", "E+G G# E+B E+D E",
        "B|-----0---3-----|",
        "G|-0h1-----------|",
        "E|-0---0---0---0-|")
    h("Major against minor")
    b(
        "E minor pentatonic:: E G A B D",
        "E major pentatonic:: E F# G# B C#"
    )
    p("G is the blue note and G# the third of the chord. The move from one to the other is the core of the sound.")
    neck("E minor pentatonic with G# added", "E G G# A B D", "E", "G# B D", 0..4)
    h("Turnaround")
    tab("A falling line from E7 to B7", "D C# C B",
        "    E7    B7",
        "B|-3-2-1-0-|")
    p("Play it above a low E and end with a B7 chord. It leads back to the beginning.")
    practice("60 BPM",
        "Play the ragtime circle with even eighths.",
        "Play the E bass in a shuffle for two minutes.",
        "Add the hammer-on phrase and then a chord stab on the & of 4.",
        "Play twelve bars and finish with the turnaround.")
    goal("You can switch between straight and shuffle feel on purpose.")
}

// ── Arranging and composing ──────────────────────────────────────────────────

private fun country19() = lesson(19, "Arranging Songs for Solo Fingerstyle Guitar") {
    h("The order of work")
    b(
        "1:: find the key, the melody and the chords",
        "2:: choose a register where the melody lies on the high strings",
        "3:: add root and fifth in the bass",
        "4:: fill the rests of the melody with chord notes",
        "5:: simplify whatever is hard to reach"
    )
    p("Use your own melody or a tune that is in the public domain. The example is original and in C.")
    h("Level 1: melody only")
    tab("C, then G7", "E G A G F E D",
        "    C         G7",
        "e|-0-3-5-3-|-1-0---|",
        "B|---------|-----3-|")
    h("Level 2: melody and bass")
    grid("Roots on 1, another chord tone on 3", "C+E G G+A G G+F E D+D", "1 2 3 4 1 2 3 4",
        "e 0353|10..",
        "B ....|..3.",
        "D ....|..0.",
        "A 3...|....",
        "E ..3.|3...")
    h("Level 3: with a fill")
    grid("The melody rests on beat 4 of bar 2, so a chord answers", "C+E G G+A G G+F E D+D G+B", "1 2 3 4 1 2 3 4",
        "e 0353|10..",
        "B ....|..30",
        "G ....|...0",
        "D ....|..0.",
        "A 3...|....",
        "E ..3.|3...")
    chart("Harmony for eight bars", "C | G7 | G7 | C", "F | C | G7 | C")
    h("Decisions")
    b(
        "Melody too low:: move it up an octave or change the key.",
        "A stretch that hurts:: leave out a bass note. Nobody will miss it.",
        "Too full:: remove notes until the melody is easy to follow."
    )
    practice("55 BPM",
        "Play the three levels one after the other.",
        "Write bars 3 to 8 of the melody yourself.",
        "Arrange phrase by phrase, and finish one level before you begin the next.",
        "Record level 1 and level 3. Is the melody equally clear in both?")
    goal("An eight-bar arrangement on three levels, with the same clear melody in each.")
}

private fun country20() = lesson(20, "Fingerstyle Improvisation and Composition") {
    h("Sixteen bars in C")
    chart("Form", "C | C | F | C", "A7 | D7 | G7 | C", "Am | Am | F | C", "D7 | G7 | C | C")
    chords("Chords", "C" to "x32010", "F" to "133211", "A7" to "x02020", "D7" to "xx0212", "G7" to "320001", "Am" to "x02210")
    h("Ingredients")
    b(
        "Alternating bass from beginning to end",
        "A motif that returns at least three times",
        "Changing melody rhythm: some notes on the beat, some between",
        "One walking bass line, for example into Am in bar 9",
        "A clear cadence: D7, G7, C"
    )
    grid("A motif over C", "C+G E E G E C", "1 & 2 & 3 & 4 &",
        "e 3..0....",
        "B .......1",
        "D ..2...2.",
        "A 3.......",
        "E ....3...")
    p("For F, A7 and Am keep this rhythm and choose notes of the new chord. The rhythm holds the piece together, even when all the notes change.")
    h("Improvise first")
    p("Loop four bars and let the melody wander while the thumb continues. Keep the best accident and write it down. Many pieces begin this way.")
    neck("C major, open position", "C D E F G A B", "C", "E G", 0..3)
    practice("A comfortable tempo",
        "Play the form with bass only.",
        "Add the motif in bars 1, 5 and 9.",
        "Fill in the rest with simple chord tones.",
        "Add the walking line and the ending.",
        "Record, and check pulse, melody, independence, articulation and form.")
    goal("A 16-bar piece that you can play from beginning to end without stopping the bass.")
}

private fun countryRoutine() = lesson(null, "Practice Routine and Checklist") {
    h("Twenty minutes")
    b(
        "5 minutes:: alternating bass",
        "5 minutes:: syncopation",
        "5 minutes:: a study in the style of Atkins or Dadi",
        "5 minutes:: arranging or improvising"
    )
    h("Check every new piece in this order")
    b(
        "Bass alone",
        "Melody alone",
        "Both together",
        "A short variation of your own"
    )
    p("If the combined version fails, go back one step. Usually the bass is not automatic yet.")
    h("When you record")
    b(
        "Is the pulse steady?",
        "Is the melody louder than everything else?",
        "Are the bass notes short or ringing on purpose?",
        "Does the piece have an ending?"
    )
    p("Raise the tempo gradually. Relaxed hands are part of the technique. Stop if playing causes pain.")
}
