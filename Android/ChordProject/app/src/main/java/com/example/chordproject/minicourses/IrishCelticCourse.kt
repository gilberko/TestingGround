package com.example.chordproject.minicourses

fun irishCelticCourse() = MiniCourse(
    id = "irish_celtic",
    title = "Irish & Celtic Guitar",
    subtitle = "18 lessons: reels, jigs, modes, DADGAD, accompaniment and fingerstyle",
    intro = "For players who know basic chords, scales and TAB. Most lessons use standard tuning. Lessons that need DADGAD " +
        "or Drop D say so above every TAB and diagram, so check the tuning before you play. All tunes and exercises are " +
        "original and not transcriptions of traditional tunes. Tempos are starting points and not rules of the tradition. " +
        "Stop if anything hurts.",
    sections = listOf(
        CourseSection("Part I: Harmony, Modes and Tunings", listOf(irish1(), irish2(), irish3(), irish4(), irish5())),
        CourseSection("Part II: Dance Rhythms", listOf(irish6(), irish7(), irish8(), irish9())),
        CourseSection("Part III: Melody", listOf(irish10(), irish11(), irish12(), irish13())),
        CourseSection("Part IV: Accompaniment and Variation", listOf(irish14(), irish15(), irish16())),
        CourseSection("Part V: Players and Final Workshop", listOf(irish17(), irish18()))
    )
)

// ── Harmony, modes and tunings ───────────────────────────────────────────────

private fun irish1() = lesson(1, "Introduction to Irish and Celtic Guitar") {
    h("Four kinds of music")
    b(
        "Dance tunes:: reels, jigs, hornpipes, polkas. The melody is everything.",
        "Songs:: the guitar supports the voice.",
        "Slow airs:: melodies with flexible time, often from songs.",
        "Contemporary Celtic fingerstyle:: solo pieces and arrangements, a more recent development"
    )
    p("The guitar is a late arrival in Irish traditional music. Fiddle, flute, whistle and pipes carry the tunes, and the guitar usually accompanies. Celtic is a wide word that also covers music of Scotland, Brittany and other places.")
    h("How a tune is built")
    p("A typical tune has two parts, the A part and the B part. Each is often eight bars long and played twice: AABB. Then the whole tune repeats, and players may change to another tune without stopping. A group of tunes is called a set.")
    h("An original A part")
    grid("Bars 1-4, two notes per bar", "D F# A F# G E A", "1 3 1 3 1 3 1 3",
        "G ..|2.|0.|2.",
        "D 04|.4|.2|..")
    grid("Bars 5-8, ending at home", "D F# A B A E D", "1 3 1 3 1 3 1 3",
        "B ..|.0|..|..",
        "G ..|2.|2.|..",
        "D 04|..|.2|0.")
    chords("One chord is enough", "D" to "xx0232")
    h("Less is more")
    p("Record the melody. Accompany it first with one bass note and one light strum per bar, then with constant strumming. In the first version the tune can breathe.")
    h("Listening")
    p("Find a recording of a traditional group. Follow the tune, not the guitar, and try to hear where the A part ends.")
    practice("80 BPM",
        "Learn the eight bars and sing them.",
        "Play them twice, as in AA.",
        "Accompany a recording of yourself with D only.",
        "Compare sparse and constant strumming.")
    goal("You can say at any moment whether you are in the first or the second A.")
}

private fun irish2() = lesson(2, "Traditional Irish Chord Progressions") {
    h("The tune decides")
    p("Chords must fit the notes of the actual melody. There is no fixed progression for a reel or a jig, and good players change their chords from one repeat to the next. The loops below are practice material for the ear.")
    chart("D major: I-IV-I-V", "D | G | D | A")
    chart("E Dorian: i-bVII-IV-i", "Em | D | A | Em")
    chart("A Mixolydian: I-bVII-IV-I", "A | G | D | A")
    chart("A natural minor: i-bVII-bVI-i", "Am | G | F | Am")
    chords("Chords", "D" to "xx0232", "G" to "320033", "A" to "x02220", "Em" to "022000", "Am" to "x02210", "F" to "133211")
    h("Why these chords")
    b(
        "A major in E Dorian:: Dorian has C#, the third of A major. An A minor chord would need C natural.",
        "G major in A Mixolydian:: the mode has G natural and not G#. That is also why E major, with its G#, sounds foreign here.",
        "bVII to I:: the chord a whole step below home replaces the V chord. This is the typical modal ending."
    )
    h("Fewer chords")
    p("Try the E Dorian loop with only Em and D. Then stay on Em for all four bars. The music becomes darker and more open, and the melody has more freedom.")
    tab("The roots as a bass line for E Dorian", "E D A E",
        "    Em D A Em",
        "D|-2-0---2-|",
        "A|-----0---|")
    practice("80 BPM",
        "Loop each progression for two minutes.",
        "Say the mode and the home chord before you start.",
        "Take out one chord per loop and listen.",
        "Hum a melody over each and find out which chord changes it really needs.")
    goal("You can explain why A major fits E Dorian and G major fits A Mixolydian.")
}

private fun irish3() = lesson(3, "Celtic Scales") {
    h("Same notes, different home")
    b(
        "D major:: D E F# G A B C#",
        "E Dorian:: E F# G A B C# D",
        "A Mixolydian:: A B C# D E F# G",
        "A natural minor:: A B C D E F G"
    )
    p("The first three share the same seven notes. The difference is the note that feels like home. Many tunes for fiddle and whistle use exactly these notes, because they lie well on those instruments.")
    neck("D major", "D E F# G A B C#", "D", "F# A", 0..4)
    neck("E Dorian. The major sixth C# is typical", "E F# G A B C# D", "E", "G B", 0..4)
    neck("A Mixolydian. The flat seventh G is typical", "A B C# D E F# G", "A", "C# E", 0..4)
    neck("A natural minor", "A B C D E F G", "A", "C E", 0..3)
    h("A phrase in D")
    grid("Eight eighth notes", "D F# G A B C# D C#", "1 & 2 & 3 & 4 &",
        "B ....0232",
        "G ..02....",
        "D 04......")
    grid("An answer that ends on D", "A G F# E D", "1 & 2 & 3 & 4 &",
        "G 20......",
        "D ..420...")
    h("Change the home note")
    p("Let the open D string ring and improvise with these notes, ending on D. Then let low E ring and end on E. Then use the open A string and end on A. Your fingers do the same, but the mood changes completely.")
    chart("Drones to try", "D | Em | A | D")
    practice("70 BPM",
        "Play each scale over its drone.",
        "Play the phrase and the answer.",
        "Write another answer that ends on D.",
        "Play the same phrase over an E drone and find a new ending on E.")
    goal("With the same seven notes you can make D, E or A sound like home.")
}

private fun irish4() = lesson(4, "DADGAD Tuning") {
    h("How to get there")
    p("Lower strings 6, 2 and 1 by a whole step: low E to D, B to A, high e to d. The open strings are now D A D G A D. Compare string 6 and string 1 with the open fourth string: all three are D.")
    h("Neither major nor minor")
    p("The open strings form Dsus4: D, G and A. There is no third, so the sound is open and fits many modes. You add the third yourself, or you leave it out.")
    chords("Shapes, low to high", "Dsus4" to "000000", "D" to "004200", "Dm" to "003200", "Gadd9" to "550400", "A5" to "x022xx", "A7sus4" to "x02000",
        tuning = Tuning.DADGAD)
    p("Compare D and Dm. One finger moves from F# to F, and all the other notes stay. In A5, mute the strings marked x. In A7sus4 the high strings ring as a drone.")
    neck("D major in DADGAD", "D E F# G A B C#", "D", "F# A", 0..4, tuning = Tuning.DADGAD)
    h("A slow change")
    chart("Progression", "Dsus4 | Gadd9 | A7sus4 | D")
    grid("Dsus4, Gadd9 and back. Let everything ring", "D D G A G D B A", "1 2 3 4 1 2 3 4",
        "d ....|....",
        "A ...0|...0",
        "G ..0.|..4.",
        "D .0..|.0..",
        "A ....|....",
        "D 0...|5...",
        tuning = Tuning.DADGAD)
    p("Standard chord shapes do not work in this tuning. A normal G shape, for example, gives completely different notes. Treat DADGAD as a new instrument.")
    practice("60 BPM",
        "Tune down and check the three D strings against each other.",
        "Play D, Dsus4 and Dm slowly and name the note that changes.",
        "Play the progression with one strum per bar.",
        "Pick the strings one by one and leave the open strings ringing between chords.")
    goal("You can tune to DADGAD by ear and change between D, G and A without looking.")
}

private fun irish5() = lesson(5, "Open Strings, Drones and Voicings") {
    p("This lesson is in DADGAD.")
    h("Words to know")
    b(
        "Drone, or pedal tone:: a note that stays while the harmony moves. Pipes do this all the time.",
        "Suspended chord:: the third is replaced by the second or the fourth.",
        "Open fifth:: only root and fifth, without a third. It fits major and minor tunes."
    )
    p("If you do not know whether a tune is major or minor at some point, an open fifth is safe. A wrong third is heard at once.")
    h("Melody over two drones")
    grid("Let the low D and the A ring", "D+D E F# G A+F# E D A", "1 & 2 & 3 & 4 &",
        "d 0245420.",
        "A .......0",
        "G ........",
        "D ........",
        "A ....0...",
        "D 0.......",
        tuning = Tuning.DADGAD)
    p("The melody stays on the first string, so the bass notes are never interrupted. Play the bass with the thumb and the melody with i and m, or use a pick and fingers.")
    chords("Voicings with drones", "D5" to "00020x", "Gadd9" to "550400", "A7sus4" to "x02000", tuning = Tuning.DADGAD)
    h("When drones fight")
    p("Over a D drone, the note C# rubs strongly and Eb even more. A short passing C# is fine. If the melody rests on it, stop the drone or change the bass to A. Listen to the long notes, because short ones rarely cause trouble.")
    neck("D major on DADGAD, all notes over the drone", "D E F# G A B C#", "D", "F# A", 0..5, tuning = Tuning.DADGAD)
    practice("65 BPM",
        "Play only the two bass notes, D on 1 and A on 3.",
        "Add the melody.",
        "Keep the bass and invent a new melody on the first string.",
        "Hold C# over the D drone for a whole bar. Then resolve it to D.",
        "Replace F# with F and listen to the minor version.")
    goal("The drones ring without a break under two different melodies.")
}

// ── Dance rhythms ────────────────────────────────────────────────────────────

private fun irish6() = lesson(6, "Irish Reels") {
    p("Back to standard tuning.")
    h("Fast notes, slow pulse")
    p("A reel is written in 4/4 with streams of eighth notes, but dancers feel two large beats in a bar. Tap your foot on 1 and 3. This makes fast tempos feel calm.")
    beats("The large pulse", "1 & 2 & 3 & 4 &", "1 5")
    h("A fragment in D")
    grid("Eight eighth notes, strict down-up picking", "G A B C# D C# B A", "1 & 2 & 3 & 4 &",
        "B ..02320.",
        "G 02.....2")
    grid("A contrasting phrase that goes home", "F# A B A F# E D", "1 & 2 & 3 & 4 &",
        "B ..0.....",
        "G .2.2....",
        "D 4...420.")
    h("Accompaniment")
    chart("Loop", "D | D | G | A")
    chords("Chords", "D" to "xx0232", "G" to "320033", "A" to "x02220")
    grid("Bass and strum over D", "D A+D+F# A A+D+F#", "1 2 3 4",
        "e .2.2",
        "B .3.3",
        "G .2.2",
        "D 0...",
        "A ..0.")
    p("This is one possibility and not the reel rhythm. Listen to the tune: some phrases want a strong start of the bar, and others flow across it. Accompanists often keep the right hand moving in eighths and accent what the melody accents.")
    practice("Quarter note = 90",
        "Play the first phrase until all notes are equal, then accent 1 and 3 slightly.",
        "Add the second phrase.",
        "Record both and accompany them with bass and strum.",
        "Write your own contrasting phrase that ends on D.",
        "Raise the tempo only while the pulse is steady.")
    goal("You play eighth notes and tap only two beats per bar.")
}

private fun irish7() = lesson(7, "Irish Jigs") {
    h("Two groups of three")
    p("A double jig is in 6/8. Count ONE-two-three FOUR-five-six. There are two beats in the bar, and each contains three eighth notes. A tempo of 60 means 60 of these long beats per minute.")
    beats("6/8", "1 2 3 4 5 6", "1 4")
    h("Picking directions")
    b(
        "D-U-D D-U-D:: both groups start with a downstroke. This is the usual jig picking and gives a natural accent on 1 and 4.",
        "D-U-D U-D-U:: strict alternation. It is easier at first, but the second group starts with a weaker upstroke."
    )
    p("In the first pattern there are two downstrokes in a row, on 3 and 4. Practice this spot slowly.")
    grid("A fragment in D", "D F# A B C# D", "1 2 3 4 5 6",
        "B ...023",
        "G ..2...",
        "D 04....")
    grid("An answer", "B A F# E D", "1 2 3 4 5 6",
        "B 0.....",
        "G .2....",
        "D ..420.")
    h("Accompaniment: bass, light, light")
    chart("One chord per bar", "D | G | D | A")
    grid("Over D", "D A+D+F# A+D+F# A A+D+F# A+D+F#", "1 2 3 4 5 6",
        "e .22.22",
        "B .33.33",
        "G .22.22",
        "D 0.....",
        "A ...0..")
    p("Do not play all six notes equally loud. The light strums can be very soft, or missing.")
    practice("Dotted quarter = 55, later up to 80",
        "Say ONE-two-three FOUR-five-six and tap your foot on 1 and 4.",
        "Play the fragment with both picking patterns.",
        "Play the accompaniment on D.",
        "Change chords and keep the two-beat feel.")
    goal("The chords change, but the lilt of two beats with three parts each never stops.")
}

private fun irish8() = lesson(8, "Slip Jigs") {
    h("One group more")
    p("A slip jig is in 9/8: three groups of three. Count ONE-two-three FOUR-five-six SEVEN-eight-nine. With three beats in the bar, the movement is flowing and graceful.")
    beats("9/8", "1 2 3 4 5 6 7 8 9", "1 4 7")
    beats("A regular jig bar for comparison", "1 2 3 4 5 6", "1 4")
    h("A melody")
    grid("Nine eighth notes", "D F# A B A F# E F# D", "1 2 3 4 5 6 7 8 9",
        "B ...0.....",
        "G ..2.2....",
        "D 04...4240")
    p("The melody climbs in the first group, turns in the second and comes home in the third. Pick each group down-up-down.")
    h("Accompaniment")
    grid("Bass on group 1, light chord on group 2, low A on group 3", "D A+D+F# A", "1 2 3 4 5 6 7 8 9",
        "e ...2.....",
        "B ...3.....",
        "G ...2.....",
        "D 0........",
        "A ......0..")
    chart("One chord per bar", "D | G | A | D")
    chords("Chords", "D" to "xx0232", "G" to "320033", "A" to "x02220")
    p("Three events in a bar are enough. When this is steady, add a soft strum on 3, 6 and 9 that leads into the next beat.")
    practice("Dotted quarter = 50",
        "Count to nine and clap on 1, 4 and 7.",
        "Play the melody four times without a gap.",
        "Play the accompaniment and count aloud.",
        "Alternate two bars of 6/8 with two bars of 9/8 and feel the extra group.")
    goal("You can hear whether a recording is a jig or a slip jig by counting its beats.")
}

private fun irish9() = lesson(9, "Hornpipes and Polkas") {
    h("Hornpipe: a stately swing")
    p("A hornpipe is in 4/4 and slower than a reel. The eighth notes are often uneven, long and short. How uneven varies with the player, the region and the tempo. Do not turn it into a stiff dotted rhythm.")
    grid("Play it straight, and then with a lilt", "D E F# G A F# D", "1 & 2 & 3 & 4 &",
        "G ...02...",
        "D 024..40.")
    beats("Many hornpipe phrases end with three strong beats", "1 2 3 4", "1 2 3")
    h("Polka: quick and light")
    p("A polka is in 2/4 with a brisk pulse. It is especially at home in the southwest of Ireland. The off-beat gives it the lift.")
    beats("Bass on the beat, light strum on the &", "1 & 2 &", "2 4")
    grid("Polka accompaniment in D", "D A+D+F# A A+D+F#", "1 & 2 &",
        "e .2.2",
        "B .3.3",
        "G .2.2",
        "D 0...",
        "A ..0.")
    chart("One loop for both", "D | A | G | D")
    chords("Chords", "D" to "xx0232", "A" to "x02220", "G" to "320033")
    h("Feel before notation")
    p("On paper, a reel and a hornpipe look alike. The difference is in the tempo, the weight of the beats and the inequality of the eighths. Learn dance rhythms from recordings and from dancers.")
    practice("Hornpipe: 70 BPM. Polka: 100 BPM",
        "Play the melody with even eighths and then with long-short eighths.",
        "Try a very light lilt, between the two.",
        "Play the polka accompaniment for two minutes.",
        "Record the same four chords as hornpipe and as polka.")
    goal("Someone else can name the dance from your accompaniment, without seeing the meter.")
}

// ── Melody ───────────────────────────────────────────────────────────────────

private fun irish10() = lesson(10, "Flatpicking Irish Melodies") {
    h("The pick")
    p("Use a fairly stiff pick and small wrist movements. Downstrokes fall on the strong eighths and upstrokes on the weak ones. The hand keeps moving down-up, even across long notes.")
    h("Position and string changes")
    b(
        "Open position:: open strings ring and make fast tunes easier. The sound is bright.",
        "Closed position:: every note is fretted. Notes are even and can be moved to another key.",
        "String crossing:: the most common cause of mistakes. Practice the two notes before and after a change."
    )
    grid("Phrase 1, strict alternate picking", "F# A B C# D C# B A", "1 & 2 & 3 & 4 &",
        "B ..02320.",
        "G .2.....2",
        "D 4.......")
    grid("Phrase 2, ending on D", "G F# E D E F# D", "1 & 2 & 3 & 4 &",
        "G 0.......",
        "D .420240.")
    neck("D major, open position", "D E F# G A B C#", "D", "F# A", 0..4)
    h("Keep the accents of the tune")
    p("Even picking does not mean that all notes are equal. Lean lightly on the first note of each group of four. A tune played without any accents sounds like an exercise, and one with too many sounds like a march.")
    chart("Harmony", "D | D | G | D")
    practice("75 BPM",
        "Play phrase 1 slowly and watch the picking directions.",
        "Loop the change from the D string to the G string and to the B string.",
        "Add phrase 2 without a pause.",
        "Begin one phrase with an upstroke as an experiment, and compare the feel.",
        "Raise the tempo while every note stays clear.")
    goal("Sixteen beats without a stumble, with every note clear and the pulse audible.")
}

private fun irish11() = lesson(11, "Celtic Ornamentation") {
    h("Borrowed from other instruments")
    p("Cuts, taps and rolls come from pipes, flute, whistle and fiddle. There a finger interrupts the note for an instant, almost without a pitch of its own. A guitar cannot do exactly the same. We look for something that gives a similar rhythm and lift.")
    h("Four tools")
    tab("Hammer-on and pull-off, like a short roll: A B A", "A B A",
        "G|-2h4p2-|")
    tab("Picked triplet on one beat, like a fiddle treble", "A A A",
        "G|-2-2-2-|")
    tab("Slide into a note", "E F#",
        "D|-2/4-|")
    tab("Grace note: B for an instant before A", "B A",
        "G|-4p2-|")
    p("The triplet is picked down-up-down, and the next note is again a downstroke. The hand must be loose. It is a rhythmic effect, like a small drum roll.")
    h("Inside the time")
    p("The ornament takes its time from the note it decorates. The next note is not late. If the beat moves, the ornament is too long or the tempo is too high.")
    grid("Plain phrase", "D F# A A B A F# D", "1 & 2 & 3 & 4 &",
        "B ....0...",
        "G ..22.2..",
        "D 04....40")
    tab("The same phrase with one ornament", "D F# A B A A B A F# D",
        "B|-------------0-------|",
        "G|-----2h4p2-2---2-----|",
        "D|-0-4-------------4-0-|")
    chart("Harmony", "D | D | A | D")
    h("How many")
    p("One or two ornaments in a phrase are plenty. They show the important notes, and the listener can still follow the tune.")
    practice("60 BPM",
        "Play each tool ten times on its own.",
        "Play the plain phrase four times.",
        "Add only the A B A ornament.",
        "Decorate two other notes instead.",
        "Record a plain and a decorated version and compare the pulse.")
    goal("The decorated phrase takes exactly as long as the plain one.")
}

private fun irish12() = lesson(12, "Celtic Fingerstyle Guitar") {
    h("Bass, middle, melody")
    p("p = thumb, i = index, m = middle, a = ring. The thumb plays an alternating bass, i and m fill in, and a brings out the melody on the first string.")
    grid("D: p-i-m-a, twice", "D A D F# A A D F#", "p i m a p i m a",
        "e ...2...2",
        "B ..3...3.",
        "G .2...2..",
        "D 0.......",
        "A ....0...")
    grid("G", "G G D G D G D G", "p i m a p i m a",
        "e ...3...3",
        "B ..3...3.",
        "G .0...0..",
        "D ....0...",
        "E 3.......")
    grid("A", "A A C# E E A C# E", "p i m a p i m a",
        "e ...0...0",
        "B ..2...2.",
        "G .2...2..",
        "A 0.......",
        "E ....0...")
    chart("Progression", "D | G | A | D")
    chords("Chords", "D" to "xx0232", "G" to "320033", "A" to "x02220")
    h("A melody from the top notes")
    p("The first string gives F#, G and E. That is already a small melody. Add notes: over D, use fret 2, then 5, then 3 and 2, and keep the lower strings as they are.")
    tab("Melody for four bars", "F# A G G F# E F#",
        "    D   G   A   D",
        "e|-2-5-3-3-2-0-2-|")
    h("Practice the layers")
    p("Play only the bass, and touch the other strings without sounding them. Then play only the melody. When you put the parts together, the melody should be the loudest and the inner notes the softest.")
    practice("60 BPM",
        "Play each chord for one minute.",
        "Bass only through the progression.",
        "Melody only through the progression.",
        "All together, with changing melody notes.")
    goal("The melody sings above the pattern, and all notes ring until the chord changes.")
}

private fun irish13() = lesson(13, "Irish Ballads and Slow Airs") {
    h("Two kinds of slow")
    b(
        "Ballad:: a song with a story and usually a regular meter. The accompaniment keeps the time.",
        "Slow air:: an instrumental version of a song, often from the Irish-language tradition. Time follows the breath and the words, not a metronome."
    )
    h("With a meter")
    chart("Ballad progression", "D | Bm | G | A")
    chords("Chords", "D" to "xx0232", "Bm" to "x24432", "G" to "320033", "A" to "x02220")
    p("Pluck a bass note and then two or three soft notes of the chord. When the singer holds a note, you can move. When the singer has many words, stay simple.")
    h("Without a meter")
    tab("Play this over a ringing open D string", "F# E D A B A F# E D",
        "    Breath  Breath  End",
        "e|-2-0---|-------|-------|",
        "B|-----3-|---0---|-------|",
        "G|-------|-2---2-|-------|",
        "D|-------|-------|-4-2-0-|")
    p("There are three short phrases. Hold the last note of each for as long as one slow breath. The first D sounds like a question, A stays open, and the low D is the end.")
    h("Expression")
    b(
        "Slides:: a short one into F# is enough.",
        "Dynamics:: grow toward the highest note of the phrase.",
        "Silence:: let the note fade before you go on.",
        "Bends:: wide blues bends usually sound foreign here. Use a slide or a gentle vibrato."
    )
    p("If the air belongs to a song, read the words, even in translation. They tell you where to breathe.")
    practice("Ballad: 65 BPM. Air: no metronome",
        "Play the progression with a simple pattern.",
        "Sing the free melody before you play it.",
        "Play it over the D drone, breathing between the phrases.",
        "Play it again with different long notes.",
        "Record both kinds and compare how time moves.")
    goal("The free version breathes naturally, and it is not just a slow version in strict time.")
}

// ── Accompaniment and variation ──────────────────────────────────────────────

private fun irish14() = lesson(14, "Bass Runs and Moving Voicings") {
    h("Connecting chords")
    grid("From D to G", "D E F# G", "1 2 3 4",
        "G ...0",
        "D 024.")
    grid("The same run on the low strings, from D down to G", "D C# B G", "1 2 3 4",
        "A 542.",
        "E ...3")
    tab("From G to A with a chromatic step", "G G# A",
        "A|-----0-|",
        "E|-3-4---|")
    p("G# is not in D major. As a quick passing note it is exciting. If the melody has a long G at that moment, the two clash, so leave it out.")
    h("Inversions")
    chords("Other notes in the bass", "D" to "xx0232", "D/F#" to "200232", "G" to "320033", "G/B" to "x20003")
    chart("A bass that climbs", "D | D/F# | G | A")
    chart("A bass that falls", "D | G/B | A | D")
    p("The harmony is still D, G and A, but the bass becomes a melody of its own. When a tune repeats the same phrase, a new bass line makes it fresh without disturbing it.")
    neck("D major on the low strings", "D E F# G A B C#", "D", "F# A", 0..5)
    h("When to run")
    p("Use a run at the end of a phrase or before the B part. During a busy melody, a simple bass is better.")
    practice("70 BPM",
        "Play each run and arrive on beat 1.",
        "Play both progressions and sing the bass.",
        "Accompany the A part from Lesson 1 with D and G. Use inversions in the repeat.",
        "Take out every run that is not needed.")
    goal("The first A is simple, the second has a moving bass, and both support the tune.")
}

private fun irish15() = lesson(15, "Modal Improvisation and Melody Variations") {
    h("Variation, not solo")
    p("In rock and jazz a soloist may leave the melody. In traditional Irish music players keep the tune recognizable and change small things: a different ornament, another rhythm, a few other notes. A good listener notices and smiles.")
    chart("Harmony", "Em | D | A | Em")
    neck("E Dorian over Em", "E F# G A B C# D", "E", "G B", 0..4)
    b(
        "Over Em:: aim for E, G or B",
        "Over D:: D, F# or A",
        "Over A:: A, C# or E. C# is the Dorian color."
    )
    h("The theme")
    grid("Two bars, quarter notes", "E G A B A G F# E", "1 2 3 4 1 2 3 4",
        "B ...0|....",
        "G .02.|20..",
        "D 2...|..42")
    h("Three ways to vary it")
    grid("1. Rhythm: the same notes, fuller", "E E G A B A B A G F# E", "1 & 2 & 3 & 4 & 1 & 2 & 3 & 4 &",
        "B ....0.0.|........",
        "G ..02.2..|2.0.....",
        "D 22......|....4.2.")
    tab("2. Ornament: A becomes A B A", "E G A B A B A G F# E",
        "B|-----------0-|---------|",
        "G|---0-2h4p2---|-2-0-----|",
        "D|-2-----------|-----4-2-|")
    grid("3. A new ending that rises into E from below", "E G A B A F# D E", "1 2 3 4 1 2 3 4",
        "B ...0|....",
        "G .02.|2...",
        "D 2...|.402")
    h("Keep the outline")
    p("The theme goes up to B and comes back to E. As long as this outline and the main beats remain, the listener recognizes the tune.")
    practice("75 BPM",
        "Play the theme eight times without changes. Boring, but necessary.",
        "Play each variation, always returning to the theme.",
        "Use C# in a variation over the A chord.",
        "Create three variations of your own and record them in a row.")
    goal("Three variations that a listener recognizes as the same tune.")
}

private fun irish16() = lesson(16, "Accompanying Traditional Instruments") {
    h("Listen first")
    p("At a session, listen to a tune once before you play. Find the home note, the mode and the form. One accompanist at a time is usually enough, so ask before you join a session where a guitarist is already playing.")
    h("Know your place in the sound")
    b(
        "Fiddle and whistle:: they play high, so the guitar has room below.",
        "Flute:: softer and lower. Play less.",
        "Pipes:: their drones and low notes share your range. Avoid thick low chords.",
        "Bass or bouzouki:: use higher shapes and fewer notes."
    )
    h("Three textures")
    grid("Drone: open fifth in D", "D+A D+A", "1 2 3 4",
        "G 2.2.",
        "D 0.0.")
    grid("Rhythmic chords", "D A+D+F# A A+D+F#", "1 2 3 4",
        "e .2.2",
        "B .3.3",
        "G .2.2",
        "D 0...",
        "A ..0.")
    grid("Bass run into the next chord", "D E F# G", "1 2 3 4",
        "G ...0",
        "D 024.")
    h("A plan for one tune")
    b(
        "First A:: listen, or play only a drone",
        "Second A:: rhythmic chords",
        "First B:: more energy, with inversions",
        "Second B:: a bass run that leads back to A or into the next tune"
    )
    chart("Practice harmony, A part", "D | D | G | A", "D | D | G A | D")
    chords("Chords", "D" to "xx0232", "G" to "320033", "A" to "x02220")
    p("Not every tune has parts of eight bars, and some have three or more parts. Count, but listen more than you count.")
    h("Changing tunes")
    p("Before a change the melody players often nod or call out the key. Have the first chord ready and play it simply. A wrong chord in the first bar of a new tune is what everyone remembers.")
    practice("90 BPM",
        "Record the melody of Lesson 1 twice, as AA.",
        "Wait through the first A and enter in the second.",
        "Play all three textures over the recording.",
        "Record an AABB tune of your own and accompany it without stopping.")
    goal("You enter after one A part and follow the form to the end.")
}

// ── Players and final workshop ───────────────────────────────────────────────

private fun irish17() = lesson(17, "Guitarists and Playing Styles") {
    p("These short portraits describe general features. Players change their approach and tuning, so check each recording with your ears.")
    h("John Doyle: drive")
    p("A Dublin-born guitarist and singer and a founding member of the group Solas. The playing is powerful and rhythmic, with a moving bass and often a dropped low D.")
    grid("Exercise in Drop D: a strong pulse with a few bass notes", "D+A+D D+A+D F# G D+A+D", "1 & 2 & 3 & 4 &",
        "e ........",
        "B ........",
        "G ........",
        "D 0.0...0.",
        "A 0.0...0.",
        "D 0.0.450.",
        tuning = Tuning.DROP_D)
    h("Dáithí Sproule: DADGAD")
    p("From Derry, a member of Altan and one of the first to use DADGAD for Irish music. Expect sustained drones and few chord changes.")
    chords("Exercise in DADGAD: change slowly between these", "Dsus4" to "000000", "Gadd9" to "550400", tuning = Tuning.DADGAD)
    h("Arty McGlynn: harmony")
    p("From Omagh, a sensitive accompanist with a wide harmonic vocabulary. Exercise: support one melody first with root chords and then with inversions.")
    chart("Standard tuning", "D | D/F# | G | A")
    h("Steve Cooney: energy")
    p("Born in Australia and long active in Ireland. Rhythmic power, drones and imagination. Exercise: play eight bars with one stroke per bar and then eight bars with full drive.")
    h("Tony McManus: solo melody")
    p("A Scottish player who puts fiddle and pipe tunes on solo guitar, with their ornaments. Exercise: play a melody on the high strings over one bass note per bar.")
    h("Pierre Bensusan: flow")
    p("A French guitarist who has made DADGAD a personal language. The music goes far beyond the Irish tradition. Exercise: let the notes of a scale ring into each other whenever the melody changes string.")
    grid("Cross-string scale in DADGAD", "D E F# G A B D", "1 & 2 & 3 & 4 &",
        "d ......0.",
        "A ....02..",
        "G ...0....",
        "D 024.....",
        "A ........",
        "D ........",
        tuning = Tuning.DADGAD)
    h("Listening")
    p("Solas and Altan for group playing, and solo recordings by McManus and Bensusan. Listen for rhythm, texture, tuning and phrasing. Do not try to copy whole performances.")
    practice("70 BPM",
        "Choose two players who are very different.",
        "Listen to one piece by each and write down three features.",
        "Practice the matching exercises for ten minutes.",
        "Accompany the same melody in both ways.")
    goal("Two versions of one accompaniment that clearly show two different approaches.")
}

private fun irish18() = lesson(18, "Final Arrangement Workshop") {
    h("Write a tune")
    p("Compose an original tune in D major or E Dorian with the form AABB. Eight bars per part are a good size. The B part often starts higher than the A part.")
    grid("Idea for an A part in E Dorian, reel time", "E G A B A G F# E", "1 & 2 & 3 & 4 &",
        "B ...0....",
        "G .02.20..",
        "D 2.....42")
    grid("Idea for a B part, higher", "B C# D E D C# B A", "1 & 2 & 3 & 4 &",
        "e ...0....",
        "B 023.320.",
        "G .......2")
    chart("Harmony in E Dorian", "Em | D | A | Em")
    chords("Chords", "Em" to "022000", "D" to "xx0232", "A" to "x02220")
    h("Three arrangements")
    b(
        "Flatpicked melody:: clear, with a steady pulse",
        "Ensemble accompaniment:: chords, drone and bass runs for a recorded melody",
        "Solo fingerstyle:: melody and bass together, in standard tuning or DADGAD"
    )
    h("Requirements")
    b(
        "At least one version as a reel or a jig. To make a jig, regroup the notes in threes.",
        "A modal drone in at least four bars",
        "One or two tasteful ornaments",
        "A clear ending"
    )
    h("Crossover (optional)")
    p("You can combine the tune with blues or country phrasing. That can be good music, but call it a crossover and not traditional playing.")
    practice("A comfortable tempo",
        "Write the A part, then the B part. Sing both.",
        "Record the flatpicked version.",
        "Record an accompaniment over it.",
        "Make a fingerstyle version of the A part.",
        "Listen for pulse, clear melody, clean changes, fitting harmony and balance.")
    goal("One tune of your own in three arrangements, each with the full AABB form.")
}
