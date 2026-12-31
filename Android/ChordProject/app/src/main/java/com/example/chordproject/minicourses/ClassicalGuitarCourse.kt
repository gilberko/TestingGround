package com.example.chordproject.minicourses

fun classicalGuitarCourse() = MiniCourse(
    id = "classical_guitar",
    title = "Classical Guitar",
    subtitle = "20 lessons: technique, twelve composers, interpretation and composition",
    intro = "For intermediate players who know chords and scales. You do not need to read music. A nylon-string guitar is " +
        "recommended, and standard tuning is used throughout. The course concentrates on music written for the guitar, not " +
        "on transcriptions. All TABs are original exercises and not excerpts from the composers named; the works are " +
        "listening references. Practice for 15 to 25 minutes, and stop if anything hurts.",
    sections = listOf(
        CourseSection("Before you start", listOf(classicalNotation())),
        CourseSection("Part I: Foundations", listOf(
            classical1(), classical2(), classical3(), classical4(), classical5()
        )),
        CourseSection("Part II: Classical-Period Composers", listOf(
            classical6(), classical7(), classical8(), classical9()
        )),
        CourseSection("Part III: Romantic and Latin American Composers", listOf(classical10(), classical11(), classical12())),
        CourseSection("Part IV: The Twentieth Century and After", listOf(
            classical13(), classical14(), classical15(), classical16(), classical17()
        )),
        CourseSection("Part V: Performance", listOf(classical18(), classical19(), classical20())),
        CourseSection("After the lessons", listOf(classicalListening()))
    )
)

private fun classicalNotation() = lesson(null, "Notation") {
    h("Fingers")
    b(
        "Picking hand:: p = thumb, i = index, m = middle, a = ring",
        "Fretting hand:: 1 = index, 2 = middle, 3 = ring, 4 = little finger, 0 = open string"
    )
    h("TAB in this course")
    p("The top line is the high e string. Letters or counts above a TAB show the time slots. Let notes ring unless the text says otherwise. A number in angle brackets, such as <12>, is a natural harmonic: touch the string above the fret wire without pressing.")
    h("Staff notation in one minute")
    b(
        "Lines, from bottom to top:: E G B D F",
        "Spaces, from bottom to top:: F A C E",
        "Open strings:: the high E is in the top space, B on the middle line and G on the second line. D, A and low E are below the staff.",
        "Octave:: guitar music sounds an octave lower than it is written.",
        "Voices:: stems up belong to the melody and stems down to the bass. This is something TAB does not show."
    )
    p("The app shows note names under every TAB. Read them aloud while you play. Knowing the names is the first step to reading notation.")
}

// ── Foundations ──────────────────────────────────────────────────────────────

private fun classical1() = lesson(1, "Classical Guitar Fundamentals") {
    h("The instrument and the sound")
    p("Nylon strings are plucked with the fingers, usually with a mix of nail and skin. The guitar is played without an amplifier, so tone and volume come entirely from your hands.")
    h("Posture")
    b(
        "Support:: a footstool under the left foot, or a modern support on the thigh. Both raise the neck. Choose what keeps your back straight.",
        "Shoulders:: low and even. The right forearm rests on the edge of the guitar.",
        "Left hand:: the thumb is behind the neck and does not squeeze.",
        "Right hand:: the wrist is straight and the fingers hang loosely over the strings."
    )
    h("Three broad periods")
    b(
        "Classical, about 1770-1830:: balance, clear phrases, light textures",
        "Romantic, about 1830-1910:: song-like melody, rich color, flexible time",
        "Twentieth century and today:: new rhythms and harmonies, influences from everywhere"
    )
    p("The borders are not sharp. Many composers belong to more than one group.")
    h("Melody and accompaniment")
    chart("Harmony", "C | G7 | G7 | C")
    grid("A four-bar phrase. The bass rings for the whole bar", "C+E G E G+F D B G+D F D C+C", "1 2 3 4 1 2 3 4 1 2 3 4 1 2 3 4",
        "e 030.|1...|.1..|....",
        "B ....|.30.|3.3.|1...",
        "A 3...|....|....|3...",
        "E ....|3...|3...|....")
    p("The first bar opens the phrase, the G and the high F are its peak, and the final C closes it.")
    practice("60 BPM",
        "Play the melody alone.",
        "Add the bass more quietly.",
        "Play near the bridge, then over the soundhole. Describe both sounds.",
        "Grow louder toward bar 2 and softer toward bar 4.")
    goal("A listener can point to the beginning, the climax and the end of the phrase.")
}

private fun classical2() = lesson(2, "Right-Hand Technique") {
    h("Who plays what")
    b(
        "p:: usually strings 6, 5 and 4",
        "i:: string 3",
        "m:: string 2",
        "a:: string 1"
    )
    p("This is a starting point for chords and arpeggios. In scales, i and m alternate on every string.")
    h("The stroke")
    p("Move the finger from the large knuckle toward the palm, not away from the guitar. After the stroke it returns by itself. The hand does not bounce. The thumb moves in front of the fingers and does not collide with them.")
    h("i-m alternation")
    tab("C major, one octave up", "C D E F G A B C",
        "B|-------------0-1-|",
        "G|---------0-2-----|",
        "D|---0-2-3---------|",
        "A|-3---------------|")
    tab("And down", "C B A G F E D C",
        "B|-1-0-------------|",
        "G|-----2-0---------|",
        "D|---------3-2-0---|",
        "A|---------------3-|")
    neck("C major, open position", "C D E F G A B", "C", "E G", 0..3)
    p("Never use the same finger twice in a row. The dangerous places are the string changes.")
    practice("60 BPM",
        "Alternate i and m on the open high e string.",
        "Play the scale with one note per click and say the finger names.",
        "Start with m instead of i.",
        "Play two notes per click.")
    goal("Even volume for 30 seconds of scales, with no repeated finger.")
}

private fun classical3() = lesson(3, "Tirando and Apoyando") {
    h("Free stroke: tirando")
    p("The finger plucks and passes just above the next string. Neighboring strings keep ringing. This is the normal stroke for arpeggios, chords and music with several voices.")
    h("Rest stroke: apoyando")
    p("The finger pushes through the string and comes to rest on the next lower one. The tone is fuller and stronger. It suits single-line melodies.")
    p("There is a price: the string you land on is stopped. If another voice is sounding there, a rest stroke cuts it off.")
    h("One melody, two strokes")
    tab("One note per beat", "C D E G",
        "e|-----0-3-|",
        "B|-1-3-----|")
    h("Melody over arpeggio")
    grid("The first note of each group is the melody. Try it with a rest stroke with the a finger", "A+E A C A A C", "1 2 3 4 5 6",
        "e 0.....",
        "B ..1..1",
        "G .2..2.",
        "A 0..0..")
    p("A rest stroke on the high e lands on the B string, which has not been played yet, so nothing is lost.")
    practice("60 BPM",
        "Play the four notes with free strokes, then with rest strokes.",
        "Record both and compare length and strength.",
        "Accent only the third note, first with one stroke and then with the other.",
        "Play the arpeggio and bring out the high E.")
    goal("You can accent one melody note without speeding up.")
}

private fun classical4() = lesson(4, "Classical Arpeggios") {
    h("A chord spread in time")
    chart("Progression, 4/4", "Am | Dm | E7 | Am")
    chords("Chords", "Am" to "x02210", "Dm" to "xx0231", "E7" to "020130")
    h("p-i-m-a-m-i-m-i")
    grid("Am and Dm", "A A C E C A C A D A D F D A D A", "p i m a m i m i p i m a m i m i",
        "e ...0....|...1....",
        "B ..1.1.1.|..3.3.3.",
        "G .2...2.2|.2...2.2",
        "D ........|0.......",
        "A 0.......|........")
    grid("E7", "E G# D E D G# D G#", "p i m a m i m i",
        "e ...0....",
        "B ..3.3.3.",
        "G .1...1.1",
        "E 0.......")
    p("Place the whole chord before the bar begins, and leave the fingers down until the next chord. The thumb moves to string 5, 4 or 6, wherever the root is.")
    h("Three families")
    b(
        "Ascending:: p-i-m-a",
        "Descending:: p-a-m-i",
        "Alternating:: p-m-i-m or p-i-m-i"
    )
    p("The a finger plays the highest note once in the bar, and the ear takes it as melody: E, F, E, E. Give it a little more weight.")
    practice("60 BPM in eighth notes",
        "Play the pattern on Am until all notes are equal.",
        "Change chords and listen for gaps.",
        "Accent only the a finger.",
        "Replace the pattern with p-a-m-i, two groups per bar.")
    goal("Four loops at 70 BPM without a gap between the chords.")
}

private fun classical5() = lesson(5, "Independent Voices and Counterpoint") {
    h("More than chords")
    p("In polyphony two or more melodies sound together, and each makes sense alone. A chord is a group of notes heard as one. Voices are lines that continue from chord to chord.")
    b(
        "Voice leading:: each voice moves to a near note.",
        "Contrary motion:: one voice goes up while another goes down. This makes them sound independent.",
        "Duration:: a held note must stay down, even while other fingers move."
    )
    h("Two voices")
    grid("Quarter notes above, half notes in the bass", "C+E F C+G E G+F E G+D B C+C+E", "1 2 3 4 1 2 3 4 1",
        "e 0130|10..|0",
        "B ....|..30|1",
        "A 3.3.|....|3",
        "E ....|3.3.|.")
    p("In bar 2 the melody walks down through F, E, D and B. E is a passing note over G7. The B rises to C at the end, a half step that closes the phrase.")
    h("How to practice")
    p("Learn the upper voice with the fingers that you will use later. Then learn the bass with the thumb and count its full length. Only then combine them. If the bass stops too early, find the finger that let go.")
    practice("50 BPM",
        "Play the upper voice and sing the bass.",
        "Play the bass and sing the upper voice.",
        "Play both, with the melody louder.",
        "Play both, with the bass louder. This is harder and shows real control.")
    goal("The upper voice is louder, and each bass note lasts exactly two beats.")
}

// ── Classical period ─────────────────────────────────────────────────────────

private fun classical6() = lesson(6, "Fernando Sor") {
    h("Style")
    p("Sor (1778-1839) was born in Barcelona and worked mostly in Paris and London. The writing is economical: few notes, clear phrases and careful voice leading, as in a small string ensemble.")
    h("Balanced phrases")
    p("A question of two bars is followed by an answer of the same length. The question ends on G7 and stays open. The answer comes back to C.")
    chart("Harmony", "C | G7 | G7 | C")
    tab("Question in thirds, over C and G7", "C+E D+F E+G D+F",
        "    C   G7",
        "e|-0-1-3-1-|",
        "B|-1-3-5-3-|")
    tab("Answer in sixths, over G7 and C", "B+G A+F G+E",
        "    G7  C",
        "e|-3-1-0-|",
        "G|-4-2-0-|")
    p("Thirds sound close and sweet, sixths open and warm. In sixths, skip the string in the middle: pluck with i and a, or with p and a.")
    chords("The two chords", "C" to "x32010", "G7" to "320001")
    h("Listening")
    b(
        "Study in B minor, Op. 35 No. 22:: a quiet melody hidden inside an arpeggio",
        "Variations on a Theme by Mozart, Op. 9:: written for guitar, on a melody from The Magic Flute"
    )
    practice("60 BPM",
        "Play the top notes alone, then the lower notes alone.",
        "Play question and answer without a break.",
        "Shape the question louder and the answer softer. Then reverse it.",
        "Write another answer that ends on C.")
    goal("The two phrases have different shapes but exactly the same tempo.")
}

private fun classical7() = lesson(7, "Mauro Giuliani") {
    h("Style")
    p("Giuliani (1781-1829) was an Italian virtuoso who made a career in Vienna. The music combines brilliant arpeggios with melodies like those of Italian opera.")
    h("The right hand as an engine")
    p("The 120 right-hand studies, Op. 1, use only two chords, C and G7, and change the finger pattern each time. The idea is simple: with an easy left hand, all attention goes to the right. The exercise below uses the same idea with other chords.")
    chart("Progression", "G | D7 | G | G")
    chords("Chords", "G" to "320003", "D7" to "xx0212")
    grid("p-i-m-a, then p-a-m-i. G and D7", "G G B G G G B G D A C F# D F# C A", "p i m a p a m i p i m a p a m i",
        "e ...3.3..|...2.2..",
        "B ..0...0.|..1...1.",
        "G .0.....0|.2.....2",
        "D ........|0...0...",
        "E 3...3...|........")
    h("Operatic melody")
    tab("A singing line for G and D7. Lean on the long first note", "D B G F# A G",
        "    G     D7  G",
        "e|-----3-2-5-3-|",
        "B|-3-0---------|")
    p("Singers do not give all notes the same weight. Find the most important note of the phrase and lead to it.")
    h("Listening")
    b("Grand Overture, Op. 61", "Guitar Concerto No. 1, Op. 30, for guitar and orchestra")
    practice("60 BPM in sixteenths when ready",
        "Play p-i-m-a on G for a minute, then p-a-m-i.",
        "Alternate the two patterns every beat.",
        "Add D7 without a pause.",
        "Listen only to the thumb. Is it regular?")
    goal("The bass pulse does not change when the finger pattern does.")
}

private fun classical8() = lesson(8, "Ferdinando Carulli") {
    h("Style")
    p("Carulli (1770-1841) came from Naples and taught in Paris. The pieces are friendly to learners, with a simple melody, a light bass and clear cadences. Many are duets.")
    chart("Harmony, eight bars", "C | C | F | C", "G7 | G7 | C | C")
    h("Part 1: melody")
    grid("Bars 1-4, two notes per bar", "E G E C F A G E", "1 3 1 3 1 3 1 3",
        "e 03|0.|15|30",
        "B ..|.1|..|..")
    grid("Bars 5-8. Hold the last note", "F D B D C E C", "1 3 1 3 1 3 1 3",
        "e 1.|..|.0|..",
        "B .3|03|1.|1.")
    h("Part 2: accompaniment")
    grid("C, then G7", "C G+C G G+C G G+B D G+B", "1 2 3 4 1 2 3 4",
        "B .1.1|.0.0",
        "G .0.0|.0.0",
        "D ....|..0.",
        "A 3...|....",
        "E ..3.|3...")
    chords("Chords", "C" to "x32010", "F" to "xx3211", "G7" to "320001")
    h("Playing together")
    p("The accompaniment sets the pulse and stays below the melody in volume. Breathe in together before the first note. Good duo players also end notes together, which is harder than starting together.")
    h("Listening")
    p("Selected pieces from the Méthode complète, Op. 241.")
    practice("60 BPM",
        "Learn the melody and sing the note names.",
        "Record the accompaniment and play the melody over it.",
        "Change roles: record the melody and accompany yourself.",
        "Listen for the release of each long note.")
    goal("Both parts start and stop together for all eight bars.")
}

private fun classical9() = lesson(9, "Matteo Carcassi") {
    h("Style")
    p("Carcassi (1792-1853) was born in Florence and worked in Paris. The 25 studies of Op. 60 each concentrate on one technical problem, but they are also real music with shape and expression.")
    p("The lesson for your own practice: separate the problem from the piece, solve it, and put it back.")
    chart("Progression", "C | Am | Dm | G7")
    chords("Chords", "C" to "x32010", "Am" to "x02210", "Dm" to "xx0231", "G7" to "320001")
    h("Problem 1: a scale that runs into a chord")
    grid("Scale fragment, then an arpeggio of Am", "C D E F G A A A C E", "1 & 2 & 3 & 1 2 3 4",
        "e ......|...0",
        "B ......|..1.",
        "G ....02|.2..",
        "D .023..|....",
        "A 3.....|0...")
    p("Prepare the Am chord during the last scale note. The chord must be ready before the thumb plays.")
    h("Problem 2: a change of position")
    tab("Shift from first to fifth position with finger 1", "E F G A B C",
        "e|-0-1-3-5-7-8-|")
    p("Between G and A the hand moves up. Look at the new fret first, release the pressure, move, and only then press. The thumb travels with the hand.")
    h("Listening")
    b("Étude No. 1, Op. 60: scales and arpeggios in C", "Étude No. 7, Op. 60: repeated notes and tremolo-like figures")
    practice("50 BPM",
        "Find the two beats around each problem and loop only those.",
        "Play the first TAB slowly and stop just before Am. Is the chord ready?",
        "Shift between frets 3 and 5 ten times without sound from the slide.",
        "Play whole phrases again.")
    goal("Three clean repetitions in a row before you raise the tempo.")
}

// ── Romantic and Latin American ──────────────────────────────────────────────

private fun classical10() = lesson(10, "Francisco Tárrega") {
    h("Style")
    p("Tárrega (1852-1909) is a central figure of the Spanish guitar. The music is intimate and lyrical, with warm tone, slides between melody notes and touches of Spanish harmony.")
    h("Minor and major")
    chart("E minor", "Em | Em | B7 | Em")
    chart("E major", "E | E | B7 | E")
    chords("Chords", "Em" to "022000", "E" to "022100", "B7" to "x21202")
    tab("Melody in E minor", "B A G F# D# E",
        "    Em    B7  Em",
        "e|-7-5-3-2---0-|",
        "B|---------4---|")
    tab("The same melody in E major", "B A G# F# D# E",
        "    E     B7  E",
        "e|-7-5-4-2---0-|",
        "B|---------4---|")
    p("Only G changes to G#. D# stays in both, because B7 is the dominant of E minor and of E major. It pulls up to E.")
    h("The expressive slide")
    tab("A portamento from G to B. / is a slide", "G B",
        "e|-3/7-|")
    p("Keep a light contact with the string and let the ear follow the way up. Use slides rarely and only where a singer would do it.")
    h("Warm tone")
    p("Play over the soundhole, turn the hand a little so that the string slides over the fingertip and nail, and use melody notes on the second string high up the neck instead of the first.")
    h("Listening")
    b("Lágrima", "Adelita", "Capricho árabe", "Recuerdos de la Alhambra, the famous tremolo piece. Lesson 18 introduces the technique.")
    practice("55 BPM, with some freedom",
        "Play the minor melody as if you were singing it.",
        "Play the major version and describe the change of mood.",
        "Add one slide in each version, not more.",
        "Add a quiet bass: low E for the tonic chord and B (A string, fret 2) for B7.")
    goal("The melody sustains clearly above a quiet accompaniment.")
}

private fun classical11() = lesson(11, "Agustín Barrios Mangoré") {
    h("Style")
    p("Barrios (1885-1944), from Paraguay, was a virtuoso and one of the great composers for the guitar. The music joins Romantic harmony, the polyphony of Bach and Latin American dances.")
    h("A flowing 6/8")
    chart("Main section", "D | Bm | G | A7")
    beats("6/8: two beats of three", "1 2 3 4 5 6", "1 4")
    grid("p-i-m-a-m-i over D and Bm", "D A D F# D A B B D F# D B", "p i m a m i p i m a m i",
        "e ...2..|...2..",
        "B ..3.3.|..3.3.",
        "G .2...2|.4...4",
        "D 0.....|......",
        "A ......|2.....")
    grid("Over G and A7", "G G D G D G A G C# E C# G", "p i m a m i p i m a m i",
        "e ...3..|...0..",
        "B ..3.3.|..2.2.",
        "G .0...0|.0...0",
        "A ......|0.....",
        "E 3.....|......")
    p("D and Bm share the notes D and F#. Keep those fingers down and move only the others. The harmony changes, and the top line floats.")
    h("A contrasting section")
    chart("In B minor", "Bm | Em | F# | Bm")
    p("F# major contains A#, a half step below B. It makes the minor key convincing. Play this section darker and a little slower.")
    chords("Chords", "D" to "xx0232", "Bm" to "x24432", "G" to "320033", "A7" to "x02020", "Em" to "022000", "F#" to "244322")
    h("Quiet shifts")
    p("The bass strings are wound with metal and squeak under a sliding finger. Lift the finger slightly from the string before you move, or use an open string to cover the shift.")
    h("Listening")
    b("La Catedral, in three movements", "Julia Florida, a barcarolle", "Una limosna por el amor de Dios, a tremolo piece")
    practice("50 beats per minute, one beat for three notes",
        "Hold each chord for the whole bar.",
        "Bring out the top note, F# F# G E.",
        "Practice only the change from D to Bm.",
        "Join both sections and make the contrast clear.")
    goal("Bass and melody continue through each change without squeaks or gaps.")
}

private fun classical12() = lesson(12, "Heitor Villa-Lobos") {
    h("Style")
    p("Villa-Lobos (1887-1959) of Brazil knew the guitar from inside and from the street musicians of Rio de Janeiro. Typical features are repeating patterns, ringing open strings, and one left-hand shape that travels along the neck.")
    chart("Progression", "Em | Am | B7 | Em")
    h("Melody in the bass")
    grid("The thumb sings, the fingers answer quietly", "E G+B+E G G+B+E B G+B+E G G+B+E", "1 & 2 & 3 & 4 &",
        "e .0.0.0.0",
        "B .0.0.0.0",
        "G .0.0.0.0",
        "A ....2...",
        "E 0.3...3.")
    h("The roles reversed")
    grid("The melody is on top, over a quiet bass", "E+G B F# B E+E B B", "1 & 2 & 3 & 4 &",
        "e 3.2.0...",
        "B .0.0.0.0",
        "E 0...0...")
    p("The notes on the open strings hardly change. What changes is which voice you make important. That is a decision of your right hand.")
    h("Chromatic approach")
    tab("Into A for Am, and into B for B7", "G G# A A A# B",
        "    to Am   to B7",
        "A|-----0-|-0-1-2-|",
        "E|-3-4---|-------|")
    h("One shape, many places")
    p("Hold an E major shape and move it up one fret at a time, while the open B and high e strings keep ringing. Some positions are sweet and others are strongly dissonant. Villa-Lobos often used this effect. Arpeggiate slowly and listen.")
    h("Listening")
    b("Étude No. 1: one arpeggio pattern from beginning to end", "Prelude No. 1: a melody on the low strings", "Chôros No. 1: a Brazilian urban dance style")
    practice("60 BPM",
        "Play the bass melody alone with a full tone.",
        "Add the chords, much quieter.",
        "Play the reversed version.",
        "Alternate the two every bar.",
        "Take the first pattern through the progression, adding chromatic steps.")
    goal("The melody is clear in both versions, whether it is above or below.")
}

// ── Twentieth century and after ──────────────────────────────────────────────

private fun classical13() = lesson(13, "Joaquín Rodrigo") {
    h("Style")
    p("Rodrigo (1901-1999) was a Spanish composer who was not a guitarist but wrote some of the best-known music for the instrument. Expect bright rhythm, Spanish modes, and sharp dissonances that melt into simple chords.")
    h("Two modes on E")
    neck("E Phrygian", "E F G A B C D", "E", "G B", 0..3)
    neck("E Phrygian dominant over E", "E F G# A B C D", "E", "G# B", 0..3)
    p("F, a half step above E, gives both their Spanish color. G is darker, and G# matches the E major chord.")
    chart("Vamp", "F | E | F | E")
    chords("With open strings that rub", "E" to "022100", "Fmaj7#11 (open B)" to "xx3200")
    h("Dissonance and release")
    tab("E Phrygian dominant cell. Let a low E ring below", "E F G# A G# F E",
        "e|-0-1-4-5-4-1-0-|")
    tab("Motif over F, rhythmic answer over E", "A G F E F G# F E",
        "    F       E",
        "e|-5-3-1-|-----------|",
        "G|-------|-----1-----|",
        "D|-------|-2-3---3-2-|")
    h("Listening")
    b(
        "En los trigales, for solo guitar",
        "Invocación y danza, for solo guitar",
        "Concierto de Aranjuez, for guitar and orchestra. In the slow movement, follow the dialogue of the guitar and the cor anglais."
    )
    practice("70 BPM",
        "Play the cell with G#, then replace it with G.",
        "Play the motif with short, dry notes and the answer with long ones.",
        "Write a two-bar motif that ends on F, and a two-bar answer that ends on E.",
        "Change the rhythm of the answer and keep its notes.")
    goal("A four-bar idea with a rhythmic answer and a final E that sounds like home.")
}

private fun classical14() = lesson(14, "Manuel Ponce") {
    h("Style")
    p("Ponce (1882-1948), from Mexico, worked closely with Andrés Segovia. The guitar works range from Romantic to neoclassical, that is, modern music that uses older forms. Several are large: sonatas and sets of variations.")
    h("A bass that descends")
    chart("Progression", "Am | E7/G# | Am/G | D/F#", "F | E7 | Am | Am")
    chords("Chords with a moving bass", "Am" to "x02210", "E7/G#" to "4x2430", "Am/G" to "3x2210", "D/F#" to "2x0232", "F" to "133211", "E7" to "020100")
    tab("The bass line alone", "A G# G F# F E",
        "A|-0-----------|",
        "E|---4-3-2-1-0-|")
    p("The bass moves down by half steps from A to E. The chords above only fill it in. This is chromatic voice leading: small steps create a strong sense of direction.")
    h("Theme and answer")
    tab("Theme over the first four chords", "E C B D C E F# D",
        "    Am  E7  Am  D",
        "e|-0---------0-2---|",
        "B|---1-0-3-1-----3-|")
    p("A contrasting answer can start high, use longer notes, or go up where the theme goes down. At the end the theme returns, and the listener recognizes it.")
    h("Listening")
    b("Sonata III", "Sonata romántica", "Variations and Fugue on La Folia. The theme is an old and simple chord pattern. Follow it through the variations.")
    practice("55 BPM",
        "Play the bass line and sing it.",
        "Play each chord with the bass a little stronger.",
        "Play the theme, two notes per chord.",
        "Write a four-bar answer and return to the theme.")
    goal("Theme, contrast and return can each be recognized.")
}

private fun classical15() = lesson(15, "Leo Brouwer") {
    h("Style")
    p("Brouwer (born 1939) is a Cuban composer, guitarist and conductor. The music is built from small rhythmic cells, repeated figures, and strong contrasts of color. Afro-Cuban rhythm and the modern avant-garde meet in it.")
    h("The ostinato")
    p("An ostinato is a short figure that repeats and does not give way. Here it is E and B in the bass. Against it, one upper note changes.")
    beats("Eight eighth notes as 3 + 3 + 2", "1 2 3 1 2 3 1 2", "1 4 7")
    grid("Bar 1", "E B G E B A E B", "1 2 3 1 2 3 1 2",
        "G ..0..2..",
        "A .2..2..2",
        "E 0..0..0.")
    grid("Bar 2: the dissonance A#", "E B A E B A# E B", "1 2 3 1 2 3 1 2",
        "G ..2..3..",
        "A .2..2..2",
        "E 0..0..0.")
    p("A# is a tritone above E and a half step below the B in the bass figure. It is not a mistake that needs correcting but a color. Repetition makes the ear accept it.")
    h("Timbre as structure")
    b(
        "Sul ponticello:: near the bridge, thin and metallic",
        "Sul tasto:: over the fingerboard, soft and round",
        "Pizzicato:: palm on the strings near the bridge, thumb plays, short and dull"
    )
    chart("The harmony is only a drone", "E5 | E5 | E5 | E5")
    h("Listening")
    b("Estudios sencillos: short studies, very good to begin with", "Elogio de la danza", "El decamerón negro")
    practice("Eighth note = 120",
        "Clap 3 + 3 + 2.",
        "Play only the bass figure until it runs by itself.",
        "Add the upper notes, first softly and then with accents.",
        "Repeat bar 1 four times with four different tone colors.",
        "Get louder over four bars and then suddenly quiet.")
    goal("The ostinato stays steady while accents and volume change.")
}

private fun classical16() = lesson(16, "Roland Dyens") {
    h("Style")
    p("Dyens (1955-2016) was a French guitarist, composer and arranger, born in Tunisia. Classical technique, jazz harmony and the spirit of improvisation come together, and concerts often began with a free improvisation.")
    chart("Progression", "Dm7 | G7 | Cmaj7 | A7")
    chords("Compact voicings. Pluck the bass with p, the rest with i-m-a", "Dm7" to "x5756x", "G7" to "3x343x", "Cmaj7" to "x3545x", "A7" to "5x565x")
    p("A7 is not in the key of C. Its C# leads to D, so the progression can start again. This is called a turnaround.")
    h("Melody from the thirds")
    tab("The third of each chord", "F B E C#",
        "    Dm7 G7 Cmaj7 A7",
        "B|-6---5---|",
        "G|---4---6-|")
    tab("Each third approached from a half step below", "E F A# B D# E C C#",
        "B|-5-6-----4-5-----|",
        "G|-----3-4-----5-6-|")
    p("The approach note is dissonant for a moment and then resolves. Put the target on the beat and the approach before it.")
    h("Sevenths")
    p("The seventh of Dm7 is C and falls to B, the third of G7. The seventh of G7 is F and falls to E, the third of Cmaj7. If your melody follows these two lines, it will always fit.")
    h("Syncopation")
    beats("Chords before the beat: 1, & of 2, 4", "1 & 2 & 3 & 4 &", "1 4 7")
    h("Listening")
    b("Tango en Skaï", "Libra Sonatine")
    practice("60 BPM",
        "Play the voicings in half notes.",
        "Record them and play the thirds on top.",
        "Add the approach notes.",
        "Improvise with thirds and sevenths only.",
        "Play the roots with the thumb and a short melody above them, one chord at a time.")
    goal("A short improvised melody over a bass that never stops.")
}

private fun classical17() = lesson(17, "Andrew York") {
    h("Style")
    p("York (born 1958) is an American composer and performer and a former member of the Los Angeles Guitar Quartet. Folk, jazz and classical influences meet in tuneful pieces full of ringing open strings.")
    chart("Progression", "D | Gadd9 | Bm7 | Asus4")
    chords("Voicings with open strings", "D" to "xx0232", "Gadd9" to "320203", "Bm7" to "x20202", "Asus4" to "x02230")
    p("Sus4 and add9 chords have an open, unfinished quality. Asus4 has D instead of C#. If you replace D with C#, the progression closes more firmly.")
    h("A recurring arpeggio")
    grid("D and Gadd9", "D A D F# D A G A B G B A", "p i m a m i p i m a m i",
        "e ...2..|...3..",
        "B ..3.3.|..0.0.",
        "G .2...2|.2...2",
        "D 0.....|......",
        "E ......|3.....")
    p("Leave the fingers down so that the notes run into each other. The A on the G string is in both chords, so finger 1 or 2 can stay.")
    h("A melody on top")
    tab("One melody note per bar, then a turn", "F# G F# E D",
        "    D Gadd9 Bm7 Asus4",
        "e|-2-3-2-0---|",
        "B|---------3-|")
    p("Keep the arpeggio pattern and change only the note played by a. The piece then has unity and also movement.")
    h("Listening")
    b("Sunburst", "Home", "Andecy")
    practice("70 BPM",
        "Play the arpeggio on all four chords.",
        "Place the melody notes under the a finger.",
        "Change the melody in the second round.",
        "Write an eight-bar piece: four bars, and four bars with a new ending.")
    goal("An eight-bar piece with one arpeggio pattern and a melody that changes.")
}

// ── Performance ──────────────────────────────────────────────────────────────

private fun classical18() = lesson(18, "Tremolo, Harmonics and Advanced Technique") {
    h("Tremolo: p-a-m-i")
    p("The thumb plays one bass note, and a, m and i repeat one melody note. When all four are even, the melody seems to be sustained.")
    grid("Four groups: Am, Am, E, Am", "A A A A A A A A E G# G# G# A A A A", "p a m i p a m i p a m i p a m i",
        "e .555.555.444.555",
        "D ....7...........",
        "A 0...........0...",
        "E ........0.......")
    p("Start at 40 BPM with one group per beat, or slower. Uneven tremolo usually has a gap after the thumb. Prepare a on the string while the thumb plays.")
    h("Natural harmonics")
    tab("Touch the string above the fret wire", "E B E",
        "e|-<12>-<7>-<5>-|")
    p("At fret 12 the string is divided into two parts, at 7 into three and at 5 into four. Lift the finger right after the pluck, so that the bell-like note can ring.")
    h("Slurs")
    tab("Hammer-on and pull-off on E", "E F E G F E",
        "e|-0h1p0-3p1p0-|")
    p("In a pull-off the finger moves toward the palm and plucks the string. All notes should be equally loud.")
    h("Shifts and barres")
    b(
        "Shift:: use a guide finger that stays on its string without pressure.",
        "Half barre:: cover only the strings you need. Often two or three are enough.",
        "Barre pressure:: comes from the weight of the arm and not from the thumb.",
        "Rest:: release the hand after every barre."
    )
    practice("40 BPM for the tremolo",
        "Play only a-m-i on one string, evenly.",
        "Add the thumb.",
        "Play the harmonics and let each ring for four beats.",
        "Play the slurs on every string.",
        "Stop at the first pain or stiffness.")
    goal("Even spacing and relaxed fingers. Speed does not count here.")
}

private fun classical19() = lesson(19, "Interpretation and Musical Expression") {
    h("What the page does not say")
    b(
        "Phrasing:: where a thought begins and ends",
        "Articulation:: connected (legato) or short (staccato)",
        "Dynamics:: loud and soft, and the way between them",
        "Rubato:: giving and taking time. A phrase that slows down here moves forward there",
        "Tone color:: bright or warm, chosen for a reason",
        "Breathing:: a small lift between phrases"
    )
    h("Find tension and release")
    chart("Harmony", "Am | Dm | E7 | Am")
    tab("A melody to interpret", "E F D B C",
        "    Am Dm  E7 Am",
        "e|-0-1-------|",
        "B|-----3-0-1-|")
    p("F over Dm is the highest note. B over E7 is the most tense, and it resolves to C. The phrase could therefore grow to F, hold back slightly on B, and relax on C. Another player may find a different way and be just as right.")
    h("Order of work")
    p("First play in strict time. Then add expression. Rubato without a steady pulse underneath is only uneven playing.")
    b(
        "Mark the phrase boundaries with commas.",
        "Mark the strongest point of each phrase.",
        "Mark one place for a change of tone color.",
        "Decide where time may bend, and where it may not."
    )
    h("Listening")
    p("Choose one piece written for guitar and find two performances. Compare the tempo, the longest notes, the changes of color and the final chord. Write down three differences.")
    practice("60 BPM, then without a metronome",
        "Play the melody in strict time.",
        "Play it with a crescendo to F and a decrescendo to C.",
        "Add a little time on B.",
        "Record two very different versions.",
        "Explain in words what you changed and why.")
    goal("Two recordings with clearly different characters, and reasons for each choice.")
}

private fun classical20() = lesson(20, "Composition and Final Performance") {
    h("A miniature in 16 bars")
    b(
        "A, bars 1-4:: the main idea",
        "A varied, bars 5-8:: the same idea with a new bass, rhythm or ending",
        "B, bars 9-12:: contrast: another key area, register or texture",
        "A returns, bars 13-16:: home, with a clear ending"
    )
    h("Choose a harmonic world")
    chart("Classical", "C | G7 | G7 | C")
    chart("Romantic", "Em | Am | B7 | Em")
    chart("Spanish", "Am | G | F | E")
    chart("Contemporary", "D | Gadd9 | Bm7 | Asus4")
    h("Requirements")
    b(
        "A bass that moves independently in at least four bars",
        "A melody that you can sing from memory",
        "One arpeggio pattern from this course",
        "A clear cadence at the end"
    )
    tab("A cadence you can borrow: C major", "G+F G+D C+E",
        "    G7    C",
        "e|-1-----0-|",
        "B|---3-----|",
        "A|-------3-|",
        "E|-3-3-----|")
    h("Or perform a piece")
    p("Instead of composing, you can prepare a short piece written for guitar at a level you can manage comfortably. A simple piece played beautifully is better than a hard one that barely survives.")
    practice("Your own tempo",
        "Sketch the melody first, then the bass.",
        "Fill in the inner voices only where they are needed.",
        "Play it for one listener or for a camera, without stopping.",
        "Judge rhythm, accuracy, balance of voices, tone, phrasing and continuity.")
    goal("A complete performance from the first note to the last, mistakes included, without a restart.")
}

private fun classicalListening() = lesson(null, "Performers and Listening Lab") {
    p("Look for performances of music written for guitar. Listen for one thing at a time. Not all of these players are active today; some belong to history.")
    h("Players")
    b(
        "Ana Vidović:: clear articulation and long, lyrical lines",
        "David Russell:: beautiful tone and balance between voices",
        "John Williams:: rhythmic precision. The recordings of Barrios helped to make that music known.",
        "Julian Bream:: strong contrasts of color. Benjamin Britten wrote the Nocturnal for Bream.",
        "Miloš Karadaglić:: lyrical phrasing and a modern presentation",
        "Marcin Dylla:: clear large-scale structure and wide dynamics",
        "Xuefei Yang:: varied tone and expressive melody",
        "Berta Rojas:: Barrios and other Latin American music",
        "Sérgio and Odair Assad:: a duo that breathes like one player",
        "Sharon Isbin:: contemporary works and concertos",
        "Andrew York:: a composer performing original music with open-string textures",
        "Roland Dyens:: improvisation and jazz harmony"
    )
    h("Questions")
    b(
        "Can you follow the bass as a separate line?",
        "Where does the tone color change, and why there?",
        "Which notes are longest or loudest?",
        "Does the time bend? Where is it given back?",
        "How does the piece end?"
    )
    h("A practice plan")
    b(
        "5 minutes:: technique",
        "5 minutes:: one difficult passage",
        "10 minutes:: repertoire or composition",
        "Sometimes:: record and listen"
    )
    p("Move on when a passage is consistent, relaxed and clear. Speed alone is not a reason to go on.")
}
