package com.example.chordproject.minicourses

fun bluesCountryJazzCourse() = MiniCourse(
    id = "blues_country_jazz",
    title = "Blues, Country & Jazz Guitar",
    subtitle = "29 lessons: harmony, rhythm, phrasing and improvisation",
    intro = "For players who already know open chords, barre chords, basic scales and TAB. The focus is on " +
        "why notes work over chords, on rhythm, and on building phrases. Standard tuning (E A D G B E). " +
        "Tempos are starting points, not requirements. All TAB examples are original.",
    sections = listOf(
        CourseSection("Part I: Blues Guitar", listOf(
            blues1(), blues2(), blues3(), blues4(), blues5(), blues6(), blues7(), blues8(), blues9()
        )),
        CourseSection("Part II: Country Guitar", listOf(
            country10(), country11(), country12(), country13(), country14(),
            country15(), country16(), country17(), country18(), country19()
        )),
        CourseSection("Blues and Country Crossover", listOf(crossover20())),
        CourseSection("Part III: Jazz Guitar", listOf(
            jazz21(), jazz22(), jazz23(), jazz24(), jazz25(), jazz26(), jazz27(), jazz28()
        )),
        CourseSection("Part IV: Final Crossover", listOf(crossover29()))
    )
)

// ── Blues ────────────────────────────────────────────────────────────────────

private fun blues1() = lesson(1, "The Language of the Blues") {
    h("I, IV and V")
    p("Number the notes of a major scale and build a chord on the 1st, 4th and 5th. In A these are A (I), D (IV) and E (V). Most blues songs use only these three.")
    p("In ordinary major-key harmony only the V chord is a dominant seventh, and it wants to move home. In blues all three chords are dominant sevenths: A7, D7 and E7. The flat seventh in A7 (the note G) is heard as part of the color of the home chord, not as something that must resolve. That slightly unsettled home chord is a large part of the blues sound.")
    chords("The three chords in A", "A7" to "x02020", "D7" to "xx0212", "E7" to "020100")
    h("The 12-bar form")
    chart("12-bar blues in A, one chord per bar",
        "A7 | A7 | A7 | A7",
        "D7 | D7 | A7 | A7",
        "E7 | D7 | A7 | E7")
    p("Think of it as three lines of four bars. Line 1 stays home. Line 2 moves away to the IV and returns. Line 3 has the most tension: V, IV, then home.")
    p("The last E7 is a turnaround: its tension leads back to the A7 at the top. When you want to finish the song, play A7 there instead.")
    h("Three basic feels")
    b(
        "Straight eighths:: the beat splits into two equal halves. Count 1 & 2 & 3 & 4 &. Common in blues rock.",
        "Shuffle eighths:: the first half is longer than the second, close to the first and third notes of a triplet. Say long-short, long-short.",
        "Slow 12/8:: four slow beats, each split into three. Count 1-2-3, 4-5-6, 7-8-9, 10-11-12 and tap your foot on 1, 4, 7 and 10."
    )
    h("Hearing the change before it comes")
    p("Count bars as 1-2-3-4, 2-2-3-4, 3-2-3-4, so the first number tells you which bar you are in. The changes to remember are bar 5 (D7), bar 7 (A7), bar 9 (E7), bar 10 (D7), bar 11 (A7) and bar 12 (E7).")
    practice("80 BPM",
        "Play three choruses with one strum per beat, looking at the chart.",
        "Repeat without the chart, counting bars aloud. Say the next chord's name one bar before it arrives.",
        "Play three choruses with a single-note riff. A simple one: root, root, flat seventh, root on each chord (A A G A, then D D C D, then E E D E).",
        "End the last chorus on A7, not E7.")
    goal("You can keep your place in the 12-bar form without a chart, and explain what the final E7 does.")
}

private fun blues2() = lesson(2, "Blues Rhythm Guitar") {
    h("The boogie pattern")
    p("Hold the root in the bass and alternate the note above it between the fifth and the sixth. Over A that is E, then F#. The fifth is stable and the sixth is bright, so the chord seems to rock back and forth while the bass stays still.")
    tab("A shuffle, fifth to sixth", "A+E A+E A+F# A+F# A+E A+E A+F# A+F#",
        "D|-2-2-4-4-2-2-4-4-|",
        "A|-0-0-0-0-0-0-0-0-|")
    p("The same two shapes work on the next pair of strings. Only the string set changes.")
    tab("Moved to D", "D+A D+A D+B D+B D+A D+A D+B D+B",
        "G|-2-2-4-4-2-2-4-4-|",
        "D|-0-0-0-0-0-0-0-0-|")
    tab("Moved to E", "E+B E+B E+C# E+C# E+B E+B E+C# E+C#",
        "A|-2-2-4-4-2-2-4-4-|",
        "E|-0-0-0-0-0-0-0-0-|")
    h("Making it groove")
    b(
        "Shuffle feel:: the TAB shows even spacing, but play long-short. The second note of each pair arrives late, just before the next beat.",
        "Palm muting:: rest the edge of the picking hand on the strings right at the bridge. You should still hear the pitch, only shorter and darker.",
        "Accents:: play beats 2 and 4 a little louder, where the snare drum is.",
        "Rests:: lift the fretting fingers without leaving the strings to stop the sound. A short gap swings more than a note that rings into the next."
    )
    h("Compact seventh chords")
    p("Small shapes leave room for the bass player and for fills. These three sit close together, so the hand barely moves.")
    chords("Three compact voicings", "A7" to "5x56xx", "D7" to "x5453x", "E7" to "x7675x")
    p("Try a chord on beats 1 and 2, then two or three single notes on beats 3 and 4. A fill answers the chord; it should be over before the next one.")
    practice("85 BPM",
        "Play the A pattern for one minute. Listen for the short notes staying short.",
        "Play a whole 12-bar blues, moving the pattern between A, D and E.",
        "Repeat with palm muting in bars 1-4 and open sound from bar 5.",
        "Play one chorus with the compact chords and a small fill every second bar.")
    goal("You can accompany a full 12-bar blues without rushing. If the shuffle speeds up, the short notes are usually coming too early.")
}

private fun blues3() = lesson(3, "Minor Pentatonic and the Blues Scale") {
    h("The five notes")
    p("A minor pentatonic is A C D E G, or 1 b3 4 5 b7. Over A7 the notes A, E and G are chord tones. C is the interesting one: the chord has C#, so C rubs against it. That clash is not a mistake; it is the blues sound.")
    neck("First position", "A C D E G", "A", "E G", 5..8)
    neck("Second position, connected to the first", "A C D E G", "A", "E G", 7..10)
    p("Both diagrams share the notes at frets 7 and 8. Use them as the doorway between the positions. Find every A first: the roots are your landing points.")
    h("Adding the blue note")
    p("Put Eb (the b5) between D and E and you have the A blues scale: A C D Eb E G. Eb is very tense over A7. Pass through it and resolve by a half step, down to D or up to E.")
    neck("A blues scale", "A C D Eb E G", "A", "E G", 5..8)
    tab("Original lick: up to the blue note and back", "A C D Eb D C A",
        "G|-----5-7-8-7-5-----|",
        "D|-7---------------7-|")
    p("Eb sits at the top of the lick and falls to D. It then runs home through C to A.")
    h("Phrases, not scales")
    p("Running up and down the pattern gives every note the same importance. A phrase has a start, a direction and a note that it aims for. Limit the notes, vary the rhythm, and stop.")
    practice("75 BPM",
        "Say the interval names (1, b3, 4, 5, b7) as you play the first position.",
        "Using only A, C, D and E, make three different phrases over an A blues. Leave at least two beats of silence after each.",
        "Play one phrase starting on beat 1, then the same phrase starting on beat 2.",
        "Add Eb to one phrase and always resolve it to D or E.")
    goal("You can find the root in both positions and use Eb as a passing tension instead of a landing note.")
}

private fun blues4() = lesson(4, "Bends, Vibrato and Blues Phrasing") {
    h("Bends that reach the pitch")
    p("A bend has a target note. Play the target as a normal fretted note, remember it, then bend to it. A half step equals one fret and a whole step two frets.")
    tab("Whole step: 7b9 means bend fret 7 until it sounds like fret 9. Then check with fret 9", "D E E",
        "G|-7b9---9-|")
    tab("Half step: bend to the sound of fret 8, then check", "D Eb Eb",
        "G|-7b8---8-|")
    p("Bend with the ring finger, with the middle and index fingers behind it on the same string. Turn the wrist instead of pushing with one finger. Stop if it hurts.")
    h("Other ways to shape a note")
    b(
        "Slide:: keep the pressure on and move along the string. You hear the frets in between.",
        "Hammer-on:: pick the first note, then drop a finger onto a higher fret without picking.",
        "Pull-off:: the reverse. Pluck the string slightly with the finger as it leaves.",
        "Vibrato:: small, even, repeated bends that return to the starting pitch. Slow and regular is better than fast and nervous.",
        "Rake:: drag the pick across muted lower strings into the target note, so that it arrives with a scratch."
    )
    h("Notes between the notes")
    p("Blues singers often sing a third that is higher than C and lower than C#. On guitar, play C over A7 and push it up very slightly, less than a half step. This is called a quarter-tone bend or a curl.")
    h("Call and response")
    p("Work songs and gospel use a leader and an answer. On guitar, play a short question that ends away from home, wait, then answer with something that ends on the root. Repeat the question exactly if you want the listener to notice the new answer.")
    tab("Question, ending on E", "C D C E",
        "B|-------5-|",
        "G|-5-7-5---|")
    tab("Answer, ending on A", "D C A",
        "G|-7-5---|",
        "D|-----7-|")
    practice("Slow blues, 60 BPM",
        "Bend G-string fret 7 to E ten times, checking each one against fret 9.",
        "Hold the bend for four beats without letting the pitch drop.",
        "Add vibrato to a fretted A for four beats, about two waves per beat.",
        "Create a two-bar question and a two-bar answer. Repeat the question and change only the last note of the answer.")
    goal("Your bends match the fretted target, and your phrases include silence on purpose.")
}

private fun blues5() = lesson(5, "Major and Minor Pentatonic Together") {
    h("Two colors, one root")
    p("A minor pentatonic is A C D E G. A major pentatonic is A B C# E F#. Both contain A and E. The minor scale sounds dark and gritty; the major scale sounds sweet and open.")
    neck("A major pentatonic", "A B C# E F#", "A", "C# E", 4..7)
    neck("A minor pentatonic, same area", "A C D E G", "A", "E G", 5..8)
    h("C moving to C#")
    p("The most useful link is C to C#: from the minor third to the major third of A7. The first note is tense and the second belongs to the chord, so the line sounds as if it opens up.")
    tab("Minor third to major third over A7", "C C# E A",
        "e|-------5-|",
        "B|-----5---|",
        "G|-5h6-----|")
    h("When the chord changes")
    p("C# is the third of A7, but over D7 it can sound wrong: D7 contains C natural, so C# clashes with it by a half step. C is the seventh of D7 and fits perfectly.")
    b(
        "Over A7:: both scales work. C# sounds settled and C sounds bluesy.",
        "Over D7:: A minor pentatonic is a safe start, because it contains D, A and C.",
        "Over E7:: E and B are chord tones, and D is the seventh. C# is the sixth, which is a sweet color."
    )
    p("This is a listening guide, not a law. Players use C# over D7 as a passing note all the time. What matters is that you hear the tension and know where it goes.")
    practice("80 BPM",
        "Over A7 only, play two bars of minor pentatonic and two bars of major pentatonic.",
        "Play the C to C# lick at the start of every second bar.",
        "Play the full 12-bar form: major color on A7, minor color on D7, either on E7.",
        "Record it and listen for the moment the chord changes. Did your notes change with it?")
    goal("You can switch color on purpose and explain why C# is stable over A7 and tense over D7.")
}

private fun blues6() = lesson(6, "Following the Chord Changes") {
    h("Seventh-chord arpeggios")
    b(
        "A7:: A C# E G",
        "D7:: D F# A C",
        "E7:: E G# B D"
    )
    p("An arpeggio is a chord played one note at a time. If you play only these notes, a listener can hear the progression even without a band.")
    tab("A7 arpeggio", "A C# E G A",
        "D|-------5-7-|",
        "A|---4-7-----|",
        "E|-5---------|")
    tab("D7 arpeggio", "D F# A C D",
        "G|-------5-7-|",
        "D|---4-7-----|",
        "A|-5---------|")
    tab("E7 arpeggio", "E G# B D E",
        "G|-------7-9-|",
        "D|---6-9-----|",
        "A|-7---------|")
    h("Guide tones: the third and the seventh")
    p("The root and fifth are shared by many chords. The third and seventh tell you which chord it is. Aim for one of them on beat 1 of a new chord.")
    p("From A7 to D7 both guide tones fall by a half step: C# goes to C, and G goes to F#. Moving each voice as little as possible is called voice leading.")
    tab("A7 to D7 with two moving notes", "G+C# F#+C",
        "    A7  D7",
        "G|-6---5-|",
        "D|-5---4-|")
    h("Mixolydian, chord by chord")
    p("Fill the gaps in an arpeggio and you get the Mixolydian scale: a major scale with a flat seventh. A Mixolydian is A B C# D E F# G. It matches A7 exactly, so you change scale when the chord changes: D Mixolydian over D7, E Mixolydian over E7.")
    p("The blues scale works the other way round. One scale covers the whole form and the clashes give it character. Good players mix both approaches.")
    neck("A Mixolydian", "A B C# D E F# G", "A", "C# E G", 4..7)
    practice("70 BPM",
        "Play each arpeggio up and down in time.",
        "Improvise over the 12-bar form with chord tones only.",
        "On every chord change, land on the third or the seventh.",
        "Now connect the chord tones with pentatonic passing notes.")
    goal("Someone listening to your solo alone could tell where the D7 begins.")
}

private fun blues7() = lesson(7, "Blues Progression Variations") {
    h("Standard and quick change")
    chart("Standard form",
        "A7 | A7 | A7 | A7",
        "D7 | D7 | A7 | A7",
        "E7 | D7 | A7 | E7")
    chart("Quick change: D7 arrives already in bar 2",
        "A7 | D7 | A7 | A7",
        "D7 | D7 | A7 | A7",
        "E7 | D7 | A7 | E7")
    p("The quick change makes the first line more active. If you do not know which form the band uses, listen to bar 2 of the first chorus.")
    h("Minor blues")
    chart("Minor blues in A",
        "Am7 | Am7 | Am7 | Am7",
        "Dm7 | Dm7 | Am7 | Am7",
        "F7 | E7 | Am7 | E7")
    chords("Chords", "Am7" to "x02010", "Dm7" to "xx0211", "F7" to "131211", "E7" to "020100")
    p("Here C is the real third of the home chord, so it sounds sad instead of clashing. F7 falls by a half step to E7. E7 pulls strongly to Am because it contains G#, which is a half step below A.")
    h("Which notes to use")
    b(
        "A minor pentatonic:: a good base for the whole form.",
        "G# over E7:: borrowed from A harmonic minor (A B C D E F G#). Use it instead of G while E7 sounds, then resolve it to A."
    )
    tab("G# resolving into Am", "E G# B A",
        "    E7      Am7",
        "B|-------0-----|",
        "G|-----1---2---|",
        "D|-2-----------|")
    h("Optional extensions")
    chart("One common eight-bar blues",
        "A7 | E7 | D7 | D7",
        "A7 | E7 | A7 | E7")
    p("Jazz blues replaces some of the simple chords with ii-V movements and secondary dominants. Lesson 27 covers this.")
    practice("75 BPM",
        "Play the rhythm of each form until you can do it without the chart.",
        "Ask a friend to play one form, or record all of them in random order, and name the form by ear.",
        "Take one phrase and adapt it to each form: C# or C over A7, only C over Am7.",
        "In the minor blues, play G# in bars 10 and 12 and resolve it.")
    goal("You can tell the three 12-bar forms apart by ear and change your phrases to fit.")
}

private fun blues8() = lesson(8, "Turnarounds, Intros and Endings") {
    h("Bars 11 and 12")
    p("Bar 11 comes home to the I chord, and the listener could think the song is over. The turnaround in bars 11 and 12 fills that space and points back to the top, usually by arriving on V.")
    b(
        "End on V:: tension, so another chorus follows.",
        "End on I:: rest, so the song is finished."
    )
    h("A pedal with a falling line")
    p("The low A stays still (a pedal note) while G falls through F# and F to E. Each step is a half step, so the ear follows it easily.")
    tab("Turnaround in A", "A+G A+F# A+F A+E",
        "D|-5---4---3---2---|",
        "A|-0---0---0---0---|")
    p("Follow it with E7 to start another chorus, or with A7 to end.")
    h("The same idea in E and G")
    tab("In E: D C# C B over E, then B7", "E+D E+C# E+C E+B",
        "A|-5---4---3---2---|",
        "E|-0---0---0---0---|")
    tab("In G: F E Eb D over G, then D7", "G+F G+E G+Eb G+D",
        "D|-3---2---1---0---|",
        "E|-3---3---3---3---|")
    h("More tools")
    b(
        "Descending chromatic line:: b7, 6, b6, 5. This is the line in the examples above.",
        "Contrary motion:: one voice falls while another rises, for example G F# F E below and C# D D# E above. Both arrive on E.",
        "Dominant pickup:: play E7, or the notes E G# B, just before beat 1 of the new chorus.",
        "Intro:: play only the last four bars of the form, E7 D7 A7 E7. The band and the listener know at once where the top is."
    )
    practice("80 BPM",
        "Loop bars 11 and 12 with the A turnaround, followed by E7.",
        "Play the last four bars as an intro, then a full chorus.",
        "Play two choruses. Turn around at the end of the first and finish on A7 at the end of the second.",
        "Transpose the turnaround to E and to G.")
    goal("You can start, restart and finish a blues so that other players know what is happening.")
}

private fun blues9() = lesson(9, "Blues Styles and Solo Construction") {
    h("Four broad styles")
    b(
        "Slow blues:: often in 12/8, with a lot of space. Long bends, wide dynamics and late, relaxed notes.",
        "Chicago-style electric shuffle:: a band sound with a steady shuffle, short riffs and guitar answering the voice or harmonica.",
        "Texas-style blues:: a strong, driving shuffle with a firm attack. Lead and rhythm are often mixed in one part.",
        "Blues rock:: straight eighths, more gain and longer sustain. Riffs and power chords are common."
    )
    p("These are rough descriptions. Every style has many exceptions.")
    h("What changes the feel")
    b(
        "Attack:: soft fingers or a hard pick.",
        "Placement:: a note slightly behind the beat sounds relaxed; slightly ahead sounds urgent.",
        "Tone:: clean, edge of breakup or saturated.",
        "Density:: how many notes you play, and how much you leave out."
    )
    h("A solo in three choruses")
    b(
        "Chorus 1:: state a short motif and repeat it. Leave space.",
        "Chorus 2:: develop it. Change the rhythm, the ending or the octave.",
        "Chorus 3:: climax. Go higher, louder or denser, then come down and resolve on A."
    )
    tab("A motif to start from", "C D C A",
        "G|-5-7-5---|",
        "D|-------7-|")
    tab("Developed: same shape, new ending on the major third", "C D C C#",
        "G|-5-7-5h6-|")
    h("Double-stops and repeated notes")
    p("Two notes together sound bigger than one. E and A are the fifth and root of A7, so they are safe. Repeating them in a rhythm builds energy without adding new notes.")
    tab("Repeated double-stop", "E+A E+A E+A E+A",
        "e|-5-5-5---5-|",
        "B|-5-5-5---5-|")
    practice("80 BPM",
        "Play one chorus of the same simple solo in each of the four styles, changing only feel and tone.",
        "Record a three-chorus solo over an A blues, using the plan above.",
        "Listen back and write down where you followed a chord change, where a motif returns, and where you were silent.",
        "Record it again and improve one thing.")
    goal("Your solo has a plan: a listener can recognize the first idea when it returns.")
}

// ── Country ──────────────────────────────────────────────────────────────────

private fun country10() = lesson(10, "Country Harmony and Common Progressions") {
    h("Chords of a major key")
    p("Build a triad on every note of the G major scale (G A B C D E F#). The ones you meet most in country are G (I), C (IV), D (V) and Em (vi). Capital numerals are major chords and small ones are minor.")
    chords("Main chords in G", "G" to "320003", "C" to "x32010", "D" to "xx0232", "Em" to "022000")
    h("The Nashville Number System")
    p("Session players write 1, 4, 5 and 6- instead of chord names. The minus sign means minor. If the singer wants another key, the chart stays the same and only the key at the top changes.")
    b(
        "1 4 5 6- in G:: G C D Em",
        "1 4 5 6- in A:: A D E F#m",
        "1 4 5 6- in C:: C F G Am",
        "1 4 5 6- in D:: D G A Bm",
        "1 4 5 6- in E:: E A B C#m"
    )
    h("Common progressions, one bar each")
    chart("I-IV-V-I", "G | C | D | G")
    chart("I-V-vi-IV", "G | D | Em | C")
    chart("Eight bars: I-I-IV-I, I-V-I-I", "G | G | C | G", "G | D | G | G")
    h("Compared with blues")
    p("In blues the home chord has a flat seventh, and it is not in a hurry to move. In country the home chord is normally a plain major triad, so it sounds fully at rest. Seventh chords mostly appear on V, where the tension has a job: D7 leads to G because F# rises to G and C falls to B.")
    practice("90 BPM",
        "Play each progression in G with simple strums, saying the numbers aloud.",
        "Play again and sing or hum only the root of each chord.",
        "Transpose all of them to A, C, D and E using numbers. Use a capo only after you have tried without it.",
        "Play G-C-G, then G7-C7-G7, and compare how settled the home chord sounds.")
    goal("Given a key and a row of numbers, you can play the progression without writing out the chords.")
}

private fun country11() = lesson(11, "Country Rhythm and Bass Runs") {
    h("Boom-chick")
    p("Play a single bass note on beats 1 and 3 (boom) and a light strum on beats 2 and 4 (chick). The bass alternates, usually between the root and the fifth. For G that is G and D; for C it is C and G; for D it is D and A.")
    tab("Alternating bass on G. x = light strum of the top strings", "G D",
        "e|---x---x-|",
        "B|---x---x-|",
        "D|-----0---|",
        "E|-3-------|")
    b(
        "Accuracy:: aim the pick at one bass string. Practice the bass alone first.",
        "Light strums:: brush only the top three or four strings.",
        "Accents:: the bass is steady and the strum is short, like bass drum and snare."
    )
    h("Other country grooves")
    b(
        "Train beat:: steady muted sixteenth notes with accents on 2 and 4, like a snare played with brushes.",
        "Country shuffle:: boom-chick with long-short eighths.",
        "Waltz in 3/4:: one bass note and two strums: boom-chick-chick. Alternate root and fifth from bar to bar."
    )
    beats("Waltz: count 1 2 3", "1 2 3", "1")
    h("Bass runs")
    p("A run walks from one root to the next and arrives on beat 1. That arrival is what matters, so count backward from it. A diatonic run uses notes of the key; a chromatic run fills the last gap with half steps.")
    tab("G to C, diatonic", "G A B C",
        "A|---0-2-3-|",
        "E|-3-------|")
    tab("G to C, chromatic", "G A A# B C",
        "A|---0-1-2-3-|",
        "E|-3---------|")
    tab("C back to G", "C B A G",
        "A|-3-2-0---|",
        "E|-------3-|")
    tab("D up to G", "D E F# G",
        "D|-0-2-4-5-|")
    practice("90 BPM",
        "Play only the alternating bass for G, C, D and G.",
        "Add the strums and keep them quieter than the bass.",
        "Play G-C-D-G, two bars each, with a run into every new chord.",
        "Play the same chords as a waltz.")
    goal("The bass line alone makes the chord changes clear, and every run lands on beat 1.")
}

private fun country12() = lesson(12, "Major Pentatonic and Country Lead Guitar") {
    h("G major pentatonic")
    p("The notes are G A B D E, or 1 2 3 5 6. It is the major scale without the two notes that create the most tension, C and F#. Almost nothing clashes, which gives it an open, bright sound.")
    neck("G major pentatonic", "G A B D E", "G", "B D", 2..5)
    p("G minor pentatonic is G Bb C D F. The big difference is the third: B sounds bright and belongs to the G chord, while Bb sounds bluesy. Country often uses the major scale as home and touches Bb on the way to B.")
    h("Adding C and F#")
    p("With C and F# you have the full G major scale. C is the root of the C chord and F# is the third of D, so you need them to outline those chords.")
    neck("G major scale, same position", "G A B C D E F#", "G", "B D", 2..5)
    h("Chord tones come first")
    p("Every note of a scale pattern is in the key, but not every note sounds finished over every chord. Aim for the third when the chord changes:")
    tab("B over G, E over C, F# over D", "B E F#",
        "    G C D",
        "G|-4-----|",
        "D|---2-4-|")
    h("Short phrases with a pickup")
    p("A pickup is a few notes before beat 1 that lead into it. Here D and E lead up to G.")
    tab("Pickup into G", "D E G A B",
        "    3 4 1 2 3",
        "G|-----0-2-4-|",
        "D|-0-2-------|")
    practice("85 BPM",
        "Play the pentatonic position and stop on every G.",
        "Over G-C-D-G, play one long note per chord: B, E, F#, B.",
        "Join those targets with two or three pentatonic notes.",
        "Start each phrase with a pickup instead of on beat 1.")
    goal("Your lines land on B, E and F# at the right moments and do not depend on one scale shape.")
}

private fun country13() = lesson(13, "CAGED, Triads and Chord-Tone Soloing") {
    h("Shapes you already know")
    p("CAGED means that the open C, A, G, E and D shapes can be moved up the neck. Each one surrounds a piece of the scale. When you can see the chord shape under a scale pattern, the chord tones are easy to find.")
    neck("G chord tones inside the scale, near the E shape at fret 3", "G A B D E", "G", "B D", 2..5)
    h("Small triads on the top strings")
    b(
        "G:: G B D",
        "C:: C E G",
        "D:: D F# A"
    )
    p("A triad has three notes, so it has three orders: root position (root lowest), first inversion (third lowest) and second inversion (fifth lowest). With inversions you can reach the next chord without jumping.")
    tab("Triads on G, B and e strings", "B+D+G C+E+G D+F#+A B+D+G",
        "    G   C   D   G",
        "e|-3---3---5---3-|",
        "B|-3---5---7---3-|",
        "G|-4---5---7---4-|")
    p("From G to C the high G does not move at all. The other two voices rise by a half step and a whole step. From C to D the whole shape slides up two frets.")
    h("From arpeggio to melody")
    p("Playing 1-3-5 up and down sounds like an exercise. Change the order, repeat a note, or connect two chord tones with a scale note.")
    tab("A small melody over G", "D B G A B",
        "B|-3---------|",
        "G|---4-0-2-4-|")
    practice("80 BPM",
        "Play the four triads as whole-bar chords, then as arpeggios.",
        "Name the lowest note of each and say which inversion it is.",
        "Play two beats of triad and two beats of single-note fill on each chord.",
        "Find the same three chords on the D, G and B strings.")
    goal("You can play G, C and D within a few frets and turn each shape into a short melody.")
}

private fun country14() = lesson(14, "Open-String Licks and Country Twang") {
    h("Why open strings?")
    p("An open string keeps ringing while the hand moves, so notes overlap and the line cascades like a banjo. It also gives you time to change position. G, D, A and E suit this best, because many of their scale notes are open strings.")
    neck("G major pentatonic with open strings", "G A B D E", "G", "B D", 0..4)
    tab("Original G lick with pull-offs", "B A G E D G",
        "B|-0---------------|",
        "G|---2p0-----------|",
        "D|-------2p0-------|",
        "E|-----------3-----|")
    p("All six notes belong to G major pentatonic, and the lick ends on the root. Pluck each string slightly with the finger as you pull off, or the open note will be weak.")
    h("Cascading and crossing strings")
    p("Try to put neighboring scale notes on different strings, and let them ring over each other. Here G, A and B overlap:")
    tab("Notes on neighboring strings", "G A B D",
        "B|-----0-3-|",
        "G|---2-----|",
        "D|-5-------|")
    h("Moving to other keys")
    p("An open string cannot move. If you shift this lick up two frets, the open notes stay behind and may not fit the key. Either find a new fingering, or use a capo and keep the shapes.")
    h("Tone")
    b(
        "Pickup:: use the bridge pickup and a clean sound. Picking nearer the bridge adds more twang.",
        "Compression:: a little evens out the notes. It is optional.",
        "Muting:: rest the palm on the low strings you are not using, so that only the intended notes ring."
    )
    practice("85 BPM",
        "Play the lick slowly and check that pulled-off notes are as loud as picked ones.",
        "Make one variation with a new rhythm and one with a new ending.",
        "Play G for two bars and put a lick in the second half of bar 2.",
        "Find a similar open-string idea in D, A and E.")
    goal("Open notes ring clearly and stop when you want them to.")
}

private fun country15() = lesson(15, "Double-Stops, Thirds and Sixths") {
    h("Harmonizing a scale")
    p("Take a scale note and add the note two steps above it in the same key. That is a third. Some are major (4 half steps) and some minor (3), because the scale's steps are not all equal. Stay in the key and the right type appears by itself.")
    b(
        "G to B:: major third",
        "F# to A:: minor third",
        "E to G:: minor third",
        "D to F#:: major third"
    )
    tab("Descending thirds in G major", "G+B F#+A E+G D+F#",
        "B|-12---10---8---7-|",
        "G|-12---11---9---7-|")
    p("The two shapes are: same fret (major) and lower note one fret higher (minor). This is true on the G and B strings only.")
    h("Sixths")
    p("Turn a third upside down and you have a sixth: G to B is a third, and B up to G is a sixth. Sixths sound wider and are very common in country fills. The two notes are not on neighboring strings, so mute the string between them.")
    tab("Sixths in G on the G and e strings", "B+G A+F# G+E",
        "e|-3---2---0-|",
        "G|-4---2---0-|")
    b(
        "B to G:: minor sixth. Two notes of the G chord.",
        "A to F#:: major sixth. Two notes of the D chord.",
        "G to E:: major sixth. Two notes of the C chord."
    )
    h("Sliding and muting")
    p("Start one or two frets below and slide both notes up together. Touch the unused string lightly with the side of a fretting finger. Using pick and middle finger also avoids the string in between.")
    practice("75 BPM",
        "Play the thirds down and up, saying major or minor.",
        "Harmonize a short melody, for example B A G A, in thirds.",
        "Play the same melody with sixths below it.",
        "Over G-C-D, play one double-stop fill per chord that contains two notes of that chord.")
    goal("You can add a second voice to a simple melody and know which chord each pair suggests.")
}

private fun country16() = lesson(16, "Hybrid Picking and Chicken Pickin'") {
    h("Pick and fingers together")
    p("Hold the pick as usual and use the middle and ring fingers for higher strings. You can play two notes at exactly the same moment, or jump over strings without moving the whole hand.")
    tab("Drill: pick the D string, middle finger on the B string", "G D G D",
        "B|---3---3-|",
        "D|-5---5---|")
    tab("Bass note with a double-stop above it", "G B+D G B+D",
        "B|---3---3-|",
        "G|---4---4-|",
        "E|-3---3---|")
    p("In the second example the pick plays the low G. The middle and ring fingers pluck B and D, which complete the G chord.")
    h("The chicken sound")
    b(
        "Muted notes:: touch the string without pressing it and pick. You get a click with no clear pitch, written x.",
        "Snapped strings:: pull the string slightly away from the neck with the finger so that it snaps back.",
        "Staccato:: release the fretting pressure right after the note. The gap is part of the rhythm.",
        "Syncopation:: put loud notes between the beats and clicks on the beats."
    )
    tab("Click, then a snapped note", "D D D",
        "B|---3---3---3-|",
        "G|-x---x---x---|")
    practice("60 BPM, rising to 100 only when clean",
        "Loop the D and B string drill for two minutes. Both strings should be equally loud.",
        "Add a muted note before each plucked one.",
        "Play the bass and double-stop example over G, then find it for C and D.",
        "Raise the tempo by 5 BPM only after three clean repetitions.")
    goal("Muted and sounding notes are clearly different, and the rhythm stays even. Speed comes last.")
}

private fun country17() = lesson(17, "Pedal Steel-Inspired Guitar Licks") {
    h("One voice moves, one stays")
    p("A pedal steel player can raise one string by pressing a pedal while other strings keep ringing. The chord seems to melt into the next one. On guitar we imitate it by bending one note and holding another still.")
    tab("Over G: hold D and bend A up to B", "A+D B B+D",
        "B|-3---------3-|",
        "G|-2b4-------4-|")
    p("A is the second of G and B is the third. The bend resolves into the chord while D, the fifth, stays in place. The last pair is fretted, so you can check your bend against it.")
    h("Holding the still note")
    p("Fret D with the ring finger or little finger and bend with the middle finger, helped by the index finger. Push the G string up toward the D string, away from the B string, so that the held note is not disturbed.")
    h("Three kinds of bend")
    b(
        "Oblique bend:: one string bends while the other stays, as above.",
        "Pre-bend:: bend silently first, then pick. The listener hears only the release.",
        "Slow release:: let the bend down in time, for example over two beats. An uneven release is the most common fault."
    )
    p("The same idea works for other chords. Bend into the third from a whole step below, and hold the fifth or the root above it. Over C the bend is D to E, with G held; over D it is E to F#, with A held.")
    tab("The shape moved up to C", "D+G E E+G",
        "B|-8---------8-|",
        "G|-7b9-------9-|")
    practice("Slow ballad, 65 BPM",
        "Play B on G-string fret 4, then bend fret 2 up to match it. Repeat ten times.",
        "Hold D at the same time and check that it does not go sharp.",
        "Bend over two beats, hold for two beats and release over two beats.",
        "Pre-bend, pick, and release from B down to A in time.")
    goal("The bend reaches B exactly and the held note does not move.")
}

private fun country18() = lesson(18, "Country Chromaticism and Secondary Dominants") {
    h("Approach notes and enclosures")
    p("A note a half step below or above a chord tone pulls strongly into it. Play the outside note on a weak part of the beat and the chord tone on a strong one, and it sounds deliberate.")
    tab("Approach B from below", "A# B",
        "A|-1-2-|")
    tab("Enclose B: above, below, target", "C A# B",
        "A|-3-1-2-|")
    h("Secondary dominants")
    p("Every chord can have its own V chord that leads to it. In G, the V chord is D. The V of D is A7, called V/V. The normal chord on A in this key is Am; changing C to C# makes it A7, and C# wants to rise to D.")
    b(
        "V/V in G:: A7, leading to D or D7",
        "V/ii in G:: E7, leading to Am. Its special note is G#, which rises to A."
    )
    chart("With a secondary dominant: I-V/V-V7-I", "G | A7 | D7 | G")
    chart("Plain: I-IV-V-I", "G | C | D | G")
    chords("New color", "A7" to "x02020", "D7" to "xx0212", "E7" to "020100")
    p("Play both. A7 sounds like a door opening, because C# is not in the key of G.")
    h("Playing over them")
    p("The scale of G alone is not enough over A7: it has C natural. Aim for C# over A7, and then F# over D7.")
    tab("Targets with half-step approaches", "C C# F F# A# B",
        "    A7  D7  G",
        "D|-----3-4-----|",
        "A|-3-4-----1-2-|")
    b(
        "Arpeggios:: A C# E G over A7, D F# A C over D7.",
        "Brief Mixolydian phrases:: A Mixolydian (A B C# D E F# G) over A7. Compared with the G major scale, only C changes to C#."
    )
    practice("90 BPM",
        "Play G-A7-D7-G as chords and hum C# on the A7.",
        "Play one target per chord: B, C#, F#, B.",
        "Add a chromatic approach note before each target.",
        "Use an enclosure into the last B.")
    goal("Your line makes the A7 audible even when nobody plays the chord.")
}

private fun country19() = lesson(19, "Country Styles and Solo Construction") {
    h("Five broad styles")
    b(
        "Traditional country:: acoustic rhythm, clear melody, fiddle and steel. The guitar supports the song.",
        "Honky-tonk:: a danceable shuffle or two-beat, with electric guitar and steel fills.",
        "Bakersfield-style:: bright, twangy electric guitar, a hard-driving beat and little studio polish.",
        "Country rock:: rock drums and more gain, with country harmony and double-stops.",
        "Modern country:: large layered productions that mix rock, pop and country playing."
    )
    p("Western swing is an optional extension. It mixes country with jazz: sixth chords, swing eighths and improvised solos. Lesson 28 returns to it.")
    h("Three ways to improvise")
    b(
        "From the melody:: play the tune, then change a few notes or rhythms. The listener still knows the song.",
        "From chord tones:: outline each chord with short fills.",
        "Around the singer:: stay quiet while the voice is active and answer in the gaps."
    )
    h("Planning 16 bars")
    chart("Four times through", "G | D | Em | C")
    b(
        "Bars 1-4:: a simple motif, repeated.",
        "Bars 5-8:: the same motif in double-stops.",
        "Bars 9-12:: open-string runs, a little more energy.",
        "Bars 13-16:: slow down and finish with a pedal steel-style bend."
    )
    p("The final C does not feel completely finished. Add a G chord after bar 16 and let your bend resolve A to B over it.")
    tab("Motif", "B A G D",
        "G|-4-2-0---|",
        "D|-------0-|")
    practice("95 BPM",
        "Find the third of every chord: B over G, F# over D, G over Em, E over C.",
        "Play the motif and adjust its last note to fit each chord.",
        "Record a 16-bar solo with the plan above.",
        "Listen back. Would there be room for a singer?")
    goal("The solo has four clear stages and a real ending.")
}

private fun crossover20() = lesson(20, "Country Blues and Final Improvisation Challenge") {
    h("Same chords, different music")
    chart("12-bar form in A",
        "A7 | A7 | A7 | A7",
        "D7 | D7 | A7 | A7",
        "E7 | D7 | A7 | E7")
    b(
        "As electric blues:: heavy shuffle, some gain, bends and vibrato, phrases a little behind the beat.",
        "As country shuffle:: light boom-chick, clean tone, short notes close to the beat, more major thirds."
    )
    p("The harmony is identical. Rhythm, articulation and the choice of third tell the listener which genre it is.")
    tab("Blues answer over A7", "C D C A",
        "G|-5-7-5---|",
        "D|-------7-|")
    tab("Country answer over A7", "B C# B A",
        "G|-4h6-4---|",
        "D|-------7-|")
    h("Blending the tools")
    b(
        "Major and minor pentatonic:: C to C# joins both worlds.",
        "Chord tones:: C# over A7, F# over D7, G# over E7.",
        "Double-stops:: slide into two chord tones.",
        "Bends:: expressive in blues, exact and steel-like in country.",
        "Hybrid picking:: gives a snappy attack in either style."
    )
    practice("80 to 90 BPM",
        "Play the rhythm of both versions, two choruses each.",
        "Record a blues solo over the 12-bar form.",
        "Record a country solo over the same form, with as few shared licks as possible.",
        "Improvise over G-D-Em-C without depending on minor pentatonic.",
        "Transpose one of the blues solos to E, G or D.")
    goal("Two solos over the same chords that nobody would mistake for the same style, and one major-key solo built on chord tones.")
}

// ── Jazz ─────────────────────────────────────────────────────────────────────

private fun jazz21() = lesson(21, "Jazz Chords and Harmony") {
    h("Chord types and what they do")
    b(
        "maj7:: 1 3 5 7. A calm home chord.",
        "6:: 1 3 5 6. Also home, sweeter and older in sound.",
        "m7:: 1 b3 5 b7. Often the ii chord, preparing the dominant.",
        "7:: 1 3 5 b7. Dominant: tension that wants to move.",
        "9 and 13:: a dominant seventh with extra color notes. Same function, richer sound.",
        "m7b5:: 1 b3 b5 b7. The ii chord in a minor key.",
        "dim7:: 1 b3 b5 bb7. Very unstable, and useful between two chords."
    )
    h("Seventh chords of C major")
    p("Stack every second note of the scale: Cmaj7, Dm7, Em7, Fmaj7, G7, Am7, Bm7b5. Only one of them is a dominant seventh, so G7 points clearly to C.")
    h("Shell voicings")
    p("A shell has only the root, third and seventh. The third and seventh tell you the chord type. The fifth adds little, so it is the first note to leave out.")
    chords("Shells for ii-V-I in C", "Dm7" to "x5x56x", "G7" to "3x34xx", "Cmaj7" to "x3x45x")
    chords("Colors", "C6" to "x32210", "C9" to "x3233x", "G13" to "3x345x", "Bm7b5" to "x2323x", "Bdim7" to "x2313x", "Am7" to "5x555x")
    p("In a big chord keep the third, the seventh and the color note. Leave out the fifth first. If there is a bass player, leave out the root as well: that is a rootless voicing.")
    chords("No root: the bass plays G", "G9 (no root)" to "xx3435")
    p("Shapes without open strings can be moved. The Dm7 shell moved up two frets is Em7.")
    h("Triads and sevenths compared")
    chart("Plain", "C | Am | Dm | G")
    chart("With sevenths", "Cmaj7 | Am7 | Dm7 | G7")
    practice("70 BPM",
        "Play the plain version, then the seventh version, and listen to the difference.",
        "Play the seventh version using small voicings only.",
        "Keep common notes in place. From Dm7 to G7, for example, F stays.",
        "Move the whole progression up two frets and name the new chords.")
    goal("You can say which notes are in each shell and which note was left out.")
}

private fun jazz22() = lesson(22, "The ii-V-I Progression") {
    h("Three jobs")
    b(
        "ii, Dm7:: predominant. It moves away from home and prepares the V.",
        "V, G7:: dominant. The point of greatest tension.",
        "I, Cmaj7:: tonic. Home."
    )
    chart("Major ii-V-I in C", "Dm7 | G7 | Cmaj7 | Cmaj7")
    chords("Shells", "Dm7" to "x5x56x", "G7" to "3x34xx", "Cmaj7" to "x3x45x")
    h("Why G7 pulls to C")
    p("G7 contains B and F, which are six half steps apart. This interval, the tritone, sounds unstable. B rises a half step to C and F falls a half step to E, and those are the root and third of C.")
    tab("The tritone resolves", "B+F C+E",
        "    G7  C",
        "B|-6---5-|",
        "G|-4---5-|")
    p("With Cmaj7 the B can also stay where it is, because it is the major seventh of the chord.")
    h("The minor version")
    chart("Minor ii-V-i in C minor", "Dm7b5 | G7 | Cm6 | Cm6")
    chords("Voicings", "Dm7b5" to "x5x564", "G7" to "3x34xx", "Cm6" to "x3x243")
    p("Dm7b5 has Ab instead of A, which belongs to C minor. The plain home chord is Cm. Cm6 adds A natural, an optional color that is typical of jazz.")
    h("Transposing")
    p("Keep the numbers and change the key. The ii is a whole step above I, and V is a fifth above I.")
    b(
        "Key of F:: Gm7 C7 Fmaj7",
        "Key of G:: Am7 D7 Gmaj7",
        "Key of Bb:: Cm7 F7 Bbmaj7",
        "G minor:: Am7b5 D7 Gm"
    )
    practice("75 BPM",
        "Loop the major version for five minutes. Record it so that you can play over it.",
        "Improvise with chord tones only.",
        "Add passing notes between the chord tones.",
        "Do the same with the minor version.",
        "Play both in one new key.")
    goal("You can hear the three stages, and find ii-V-I in a new key from the numbers.")
}

private fun jazz23() = lesson(23, "Jazz Rhythm, Swing and Comping") {
    h("Three kinds of eighth notes")
    b(
        "Straight:: two equal halves.",
        "Blues shuffle:: strongly long-short, close to 2:1, and often repeated in every beat.",
        "Swing:: long-short too, but flexible. At slow tempos the difference is large; at fast tempos the notes become almost even. It also varies between players and styles."
    )
    p("Swing is learned by listening. Do not calculate the ratio; sing the phrase first and then play it.")
    h("Beats 2 and 4")
    beats("Accents where the hi-hat closes", "1 2 3 4", "2 4")
    p("Set the metronome to half the tempo and hear each click as beat 2 or beat 4. For 90 BPM, set it to 45. This is a difficult but very useful exercise, because you have to supply beat 1 yourself.")
    h("Two ways to comp")
    p("Comping means accompanying. Four-to-the-bar is a short, light chord on every beat, typical of swing rhythm guitar. Release the pressure after each strum so that the chord does not ring.")
    beats("Four-to-the-bar", "1 2 3 4", "1 2 3 4")
    p("Sparse comping uses a few syncopated hits and leaves space. A good first rhythm is a longer chord on beat 1 and a short one on the & of 2:")
    beats("Two hits per bar", "1 & 2 & 3 & 4 &", "1 4")
    h("Supporting a soloist")
    b(
        "Listen first:: play in the gaps, not on top of the phrase.",
        "Stay out of the melody's range:: use the middle strings and small voicings.",
        "Repeat less:: one good hit is better than four.",
        "Agree with the bass and piano:: if they are busy, play less."
    )
    practice("90 BPM (or 45, heard as beats 2 and 4)",
        "Count aloud and clap on 2 and 4.",
        "Play Dm7-G7-Cmaj7-Cmaj7 with four short chords per bar.",
        "Play it with the two-hit rhythm.",
        "Alternate four bars of each. The tempo must not change.",
        "Record a melody and comp under it. Remove any hit that covers the tune.")
    goal("The time stays steady when you play fewer chords.")
}

private fun jazz24() = lesson(24, "Arpeggios, Chord Tones and Guide Tones") {
    h("Stay in one area")
    p("These three arpeggios lie between frets 3 and 8. When the chord changes, go to the nearest note of the new chord and do not jump to its root.")
    tab("Dm7", "D F A C",
        "G|-------5-|",
        "D|-----7---|",
        "A|-5-8-----|")
    tab("G7", "G B D F",
        "B|-----3-6-|",
        "G|---4-----|",
        "D|-5-------|")
    tab("Cmaj7", "C E G B",
        "e|-------7-|",
        "B|---5-8---|",
        "G|-5-------|")
    h("Guide tones")
    p("The third and seventh of each chord form two smooth lines:")
    b(
        "Upper line:: F (third of Dm7), F (seventh of G7), E (third of Cmaj7)",
        "Lower line:: C (seventh of Dm7), B (third of G7), B (seventh of Cmaj7)"
    )
    tab("Original guide-tone phrase", "C+F B+F B+E",
        "    Dm7     G7      Cmaj7",
        "B|-6-------6-------5------|",
        "G|-5-------4-------4------|")
    p("For a stronger ending, let the last B rise to C.")
    h("Strong and weak beats")
    p("The ear trusts what falls on the beat. Put chord tones on beats 1 and 3, and connecting notes between them.")
    tab("D F A C on Dm7, then B on G7. The passing notes are off the beat", "D E F G A B C B",
        "    1 & 2 & 3 & 4   1",
        "G|-------------4-5-4-|",
        "D|-------5-7---------|",
        "A|-5-7-8-------------|")
    practice("80 BPM",
        "Loop Dm7-G7-Cmaj7-Cmaj7 and play only the two guide-tone lines.",
        "Improvise using thirds and sevenths only, with free rhythm.",
        "Add roots and fifths.",
        "Add passing notes off the beat.")
    goal("You can play through ii-V-I in one position without jumping back to the root.")
}

private fun jazz25() = lesson(25, "Jazz Scales and Modes: Practical Applications") {
    h("One set of notes, three centers")
    p("All three chords of ii-V-I in C come from the C major scale. If you start from the root of each chord, the same seven notes get a new name:")
    b(
        "D Dorian over Dm7:: D E F G A B C",
        "G Mixolydian over G7:: G A B C D E F",
        "C Ionian over Cmaj7:: C D E F G A B"
    )
    neck("Over Dm7", "D E F G A B C", "D", "F A C", 5..8)
    neck("Over G7: the same notes, different targets", "D E F G A B C", "G", "B D F", 5..8)
    p("Compare the two diagrams. Every dot is in the same place; only the important notes have changed. So you do not need a new fingering for every chord. You need to know where its chord tones are.")
    h("Pentatonics you already know")
    b(
        "Major pentatonic over major chords:: C D E G A over Cmaj7",
        "Minor pentatonic over minor chords:: D F G A C over Dm7"
    )
    p("They leave out the notes that need the most care, so they are an easy start.")
    h("Minor ii-V-i")
    p("Over Dm7b5-G7-Cm, one good choice is C harmonic minor: C D Eb F G Ab B. Ab is the b5 of Dm7b5 and the b9 of G7, and it falls to G. B is the third of G7 and rises to C.")
    neck("C harmonic minor over G7", "C D Eb F G Ab B", "G", "B D F", 3..6)
    tab("Ab and B resolving into Cm", "Ab G B C Eb",
        "    G7      Cm",
        "B|-----------4-|",
        "G|-1-0-4-5-----|")
    p("Optional: players often add altered notes to G7, such as Ab, Bb, Db and Eb, for more tension before the resolution. Try one at a time. You do not need this to play jazz well.")
    practice("85 BPM",
        "Play two choruses of ii-V-I with chord tones only.",
        "Play two more with diatonic passing notes.",
        "Record both and compare. Can you still hear the chords in the second version?",
        "Play the minor version with C harmonic minor and resolve Ab and B.")
    goal("You think of chord tones first and use the scale to connect them.")
}

private fun jazz26() = lesson(26, "Chromatic Passing Notes and Bebop Phrasing") {
    h("Getting to a note")
    b(
        "From below:: D# to E",
        "From above:: F to E",
        "Passing note:: a chromatic note between two scale notes, such as D, D#, E",
        "Enclosure:: one note above and one below, then the target"
    )
    tab("Original enclosure of E over Cmaj7", "F D# E",
        "B|-6-4-5-|")
    p("E is the third of Cmaj7. D# is not in the key at all, but the ear accepts it because E follows at once.")
    h("Timing makes it sound right")
    p("Put the target on the beat and the outside notes before it. If D# lands on beat 1 and stays there, it sounds like an error. Try both and compare.")
    beats("Target on beat 1, approach on the & before it", "4 & 1 2", "3")
    h("The dominant bebop scale")
    p("Take G Mixolydian and add the natural seventh, F#: G A B C D E F F#. It has eight notes, which fit a bar of eighth notes. When you start on a chord tone on the beat and go down, the chord tones G, F, D and B all fall on beats.")
    tab("Going down from G", "G F# F E D C B A",
        "    1 & 2 & 3 & 4 &",
        "e|-3-2-1-0---------|",
        "B|---------3-1-0---|",
        "G|---------------2-|")
    p("Start one eighth note later and the chord tones move off the beat. So the starting note and the direction matter. Another extra passing note can put the line right again.")
    h("Motifs before runs")
    p("Bebop lines are not just long scales. Take a small shape, such as an enclosure and a leap, and move it to the next chord.")
    tab("The same enclosure on each chord: F, B, E", "G E F C A# B F D# E",
        "    Dm7   G7    Cmaj7",
        "B|-8-5-6-------6-4-5-|",
        "G|-------5-3-4-------|")
    practice("75 BPM",
        "Enclose the third of every chord in C major.",
        "Play the bebop scale down from G, then from F, D and B.",
        "Write a four-bar phrase over Dm7-G7-Cmaj7-Cmaj7 with two chromatic approaches and a clear resolution.",
        "Sing the phrase, then play it in swing time.")
    goal("Each chromatic note has a target, and the target is on a strong beat.")
}

private fun jazz27() = lesson(27, "Jazz Blues and Turnarounds") {
    h("From three chords to many")
    chart("Basic blues in F",
        "F7 | F7 | F7 | F7",
        "Bb7 | Bb7 | F7 | F7",
        "C7 | Bb7 | F7 | C7")
    chart("Jazz blues in F. Two chords in a bar get two beats each",
        "F7 | Bb7 | F7 | Cm7 F7",
        "Bb7 | Bdim7 | F7 | Am7 D7",
        "Gm7 | C7 | F7 D7 | Gm7 C7")
    h("What has changed")
    b(
        "Bar 2:: a quick change to Bb7.",
        "Bar 4:: Cm7-F7 is a ii-V that leads to Bb7.",
        "Bar 6:: Bdim7 is a passing chord. The bass moves Bb, B, and then to C if F7 is played with its fifth in the bass.",
        "Bar 8:: Am7-D7 leads to Gm7. D7 is a secondary dominant, V/ii.",
        "Bars 9-10:: Gm7-C7, the ii-V of F, replaces V-IV.",
        "Bars 11-12:: a turnaround, I-VI-ii-V, that brings you back to the top."
    )
    chords("Small voicings", "F7" to "1x12xx", "Bb7" to "x1x13x", "Bdim7" to "x2313x", "Cm7" to "x3x34x",
        "Am7" to "5x555x", "D7" to "x5x57x", "Gm7" to "3x333x", "C7" to "x3x35x")
    h("Soloing: keep the blues in it")
    p("Start with F blues vocabulary (F Ab Bb B C Eb). Then add a few notes that show the new chords:")
    b(
        "A over F7:: the major third",
        "Ab over Bb7 and Bdim7:: a shared note, the seventh of both",
        "F# over D7:: the third of D7, rising to G",
        "E over C7:: the third of C7, rising to F"
    )
    tab("Bars 8 and 9: F# leads into Gm7", "A C F# G Bb",
        "    Am7 D7  Gm7",
        "B|---1-------|",
        "G|-2-------3-|",
        "D|-----4-5---|")
    p("Bends, repetition and space still belong here. If a solo turns into a list of arpeggios, it has lost the blues.")
    practice("100 BPM",
        "Comp both versions until you know the difference by heart.",
        "Play one chorus with F blues vocabulary, resolving to a chord tone at bars 5, 7 and 11.",
        "Play one chorus that follows every chord.",
        "Mix them: blues for bars 1-6 and changes for bars 7-12.")
    goal("You can play the turnaround in time and still sound like a blues player.")
}

private fun jazz28() = lesson(28, "Gypsy Jazz, Western Swing and Jazz Solo Construction") {
    h("Gypsy jazz")
    b(
        "La pompe:: the rhythm guitar supplies the drums. Beats 1 and 3 are light and beats 2 and 4 are short and strong. Many players add a quick upstroke before 1 and 3.",
        "Minor sixth colors:: Am6 (A C E F#) is a typical home chord.",
        "Arpeggio melodies:: solos often outline chords and decorate them with half-step approaches.",
        "Rest-stroke picking, optional:: the pick comes to rest on the next string after a downstroke, for a loud acoustic tone."
    )
    beats("La pompe, simplified", "1 2 3 4", "2 4")
    chart("Minor swing study",
        "Am6 | Am6 | Dm6 | Dm6",
        "E7 | E7 | Am6 | E7")
    chords("Voicings", "Am6" to "5x455x", "Dm6" to "x5x465", "E7" to "x7675x")
    tab("Am6 arpeggio", "A C E F#",
        "B|-----5-7-|",
        "G|---5-----|",
        "D|-7-------|")
    tab("G# over E7 resolves to A", "E D B G# A",
        "    E7      Am6",
        "e|-------4-5-|",
        "B|-5-3-0-----|")
    h("Western swing")
    p("This is dance music from Texas and Oklahoma that joined country string bands with swing jazz. It uses sixth chords, swing eighths, double-stops and chromatic approaches, with a clear dance beat from bass and drums.")
    h("How they differ")
    p("Small-group swing usually has a rhythm section with drums. Gypsy jazz usually has none, so the guitars make the beat. Western swing keeps country tunes and instruments such as fiddle and steel guitar. They share much vocabulary, but they are not the same music.")
    h("Building the solo")
    b(
        "Motif:: two to four notes, stated clearly.",
        "Chord tones:: move the motif so that it fits each chord.",
        "Rhythm:: keep the notes and change where they fall.",
        "Conclusion:: a final phrase that lands on A, C or E."
    )
    practice("100 BPM",
        "Play four choruses of la pompe. Keep the chords short.",
        "Alternate one chorus of rhythm and one of lead.",
        "Use the Am arpeggio over Am6 and the Dm arpeggio (D F A) over Dm6.",
        "Aim for G# over E7 and resolve it to A.")
    goal("Your solo follows Am6, Dm6 and E7 and grows out of one short motif.")
}

private fun crossover29() = lesson(29, "One Progression, Three Styles") {
    p("This lesson brings the whole course together. Use one 12-bar blues in A and change everything except the chords.")
    chart("Basic form in A",
        "A7 | A7 | A7 | A7",
        "D7 | D7 | A7 | A7",
        "E7 | D7 | A7 | E7")
    h("Blues shuffle")
    b(
        "Notes:: minor and major pentatonic, especially C to C#",
        "Touch:: bends, vibrato and rakes",
        "Shape:: call and response, with space"
    )
    h("Country shuffle")
    b(
        "Notes:: major pentatonic and chord tones",
        "Touch:: double-stops, hybrid picking and short clean notes",
        "Shape:: bass runs between chords and fills around a melody"
    )
    h("Jazz swing")
    b(
        "Notes:: guide tones, arpeggios and chromatic approaches",
        "Touch:: rounder tone and lighter vibrato",
        "Shape:: longer lines that cross the bar and connect the chords"
    )
    tab("The same change in jazz style: from A7 into D7", "C# E G F#",
        "    A7    D7",
        "D|-----5-4-|",
        "A|-4-7-----|")
    h("Then change the harmony")
    chart("Jazz blues in A",
        "A7 | D7 | A7 | Em7 A7",
        "D7 | D#dim7 | A7 | C#m7 F#7",
        "Bm7 | E7 | A7 F#7 | Bm7 E7")
    p("More chords give you more targets. A# (the third of F#7) rises to B, and D# (the root of D#dim7) rises to E. One blues scale still works in places, but it hides these moves.")
    practice("A comfortable tempo",
        "Record a rhythm track of the basic form, or use a metronome.",
        "Record three choruses: blues, country, jazz.",
        "Record a fourth chorus over the jazz blues.",
        "For each chorus write down two decisions you made: which notes, which rhythm, and why.",
        "Listen the next day. Can you name each style without your notes?")
    goal("Three choruses that differ in feel, touch and note choice, and a clear explanation of each one.")
}
