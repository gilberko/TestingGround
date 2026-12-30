package com.example.chordproject.minicourses

fun spanishGuitarCourse() = MiniCourse(
    id = "spanish_guitar",
    title = "Spanish Guitar",
    subtitle = "17 lessons: flamenco and classical techniques, harmony and compás",
    intro = "For intermediate players who know basic chords and scales but may be new to fingerstyle and flamenco. " +
        "A nylon-string guitar is recommended, though most exercises work on other guitars. Spanish classical guitar " +
        "and flamenco are two different traditions, and this course keeps them apart. Standard tuning. All TABs are original.",
    sections = listOf(
        CourseSection("Before you start", listOf(notation())),
        CourseSection("Lessons", listOf(
            spanish1(), spanish2(), spanish3(), spanish4(), spanish5(), spanish6(), spanish7(), spanish8(), spanish9(),
            spanish10(), spanish11(), spanish12(), spanish13(), spanish14(), spanish15(), spanish16(), spanish17()
        )),
        CourseSection("After the lessons", listOf(listeningGuide(), finalAssessment()))
    )
)

private fun notation() = lesson(null, "Notation") {
    h("Picking hand")
    b("p:: thumb (pulgar)", "i:: index", "m:: middle", "a:: ring (anular)")
    h("TAB")
    b(
        "Lines:: the top line is the high e string and the bottom line the low E string",
        "h:: hammer-on",
        "p between two fret numbers:: pull-off. Do not confuse it with p for thumb.",
        "/:: slide",
        "x:: muted string"
    )
    p("TABs show the order of the notes. The text explains the rhythm.")
    h("Roman numerals")
    p("They show a chord's place in the key. The same chords can be read in two ways: in A minor, E is the V chord and leads home to Am. In flamenco, E is often the home chord itself. Lesson 2 explains this.")
}

private fun spanish1() = lesson(1, "Introduction to Spanish Guitar Styles") {
    h("Three traditions")
    b(
        "Classical guitar:: written music, played as the composer wrote it. A rounded, singing tone and many shades of color.",
        "Flamenco:: an art of song, dance and guitar from Andalusia, in which Roma communities have a central role. Rhythmic cycles, a percussive attack and improvisation within a tradition.",
        "Rumba flamenca:: a lighter, dance-like style with strummed 4/4 patterns, influenced by Cuban music."
    )
    h("The sound")
    p("Nylon strings have a warm attack and a fairly short sustain. Flamenco guitars usually have lower strings and a drier, brighter sound than classical ones. Playing near the bridge is brighter, and near the soundhole warmer.")
    h("Two ways to pluck")
    b(
        "Tirando (free stroke):: the finger passes over the next string without touching it. Good for arpeggios, because the other strings keep ringing.",
        "Apoyando (rest stroke):: the finger comes to rest on the next string. A fuller sound, good for melodies."
    )
    chart("Progression", "Am | Am | E7 | Am")
    chords("Chords", "Am" to "x02210", "E7" to "020100")
    tab("A short melody for comparing strokes. One note per beat, hold the last", "A C B G# A",
        "B|---1-0-----|",
        "G|-2-----1-2-|")
    p("A and C belong to Am. B and G# belong to E7. G# is a half step below A, so it leads back home.")
    practice("80 BPM. Start at 40 if needed",
        "Play the melody with free strokes, alternating i and m.",
        "Play it with rest strokes.",
        "Record both. Describe the difference in attack and length.",
        "Change the rhythm but keep the same notes.")
    goal("You can switch between the two strokes on purpose and hear which one you used.")
}

private fun spanish2() = lesson(2, "The Andalusian Cadence") {
    h("Four chords going down")
    chart("Andalusian cadence", "Am | G | F | E")
    chords("Chords", "Am" to "x02210", "G" to "320003", "F" to "133211", "E" to "022100")
    h("Two ways to hear it")
    b(
        "In A minor:: i-VII-VI-V. E is a question and Am is the answer.",
        "In E flamenco:: iv-III-II-I. E is home. F, a half step above, leads down to it."
    )
    p("Stop on E and wait. If you want to hear Am next, you are hearing A minor. If E feels final, you are hearing the flamenco way. The notes do not change, only their center.")
    h("The role of G#")
    p("G# is the major third of E. When the music goes on to Am, G# is pulled up to A. When E is home, G# is a stable chord tone, and A or F lead to it or to E.")
    tab("Descending melody, one note per chord", "A G F E",
        "    Am G F E",
        "G|-2-0-----|",
        "D|-----3-2-|")
    tab("E Phrygian dominant line to play over the final E", "F G# A B C D E F E",
        "e|----------------0-1-0--|",
        "B|----------0-1-3--------|",
        "G|----1-2----------------|",
        "D|-3---------------------|")
    practice("80 BPM. Start at 40 if needed",
        "Play one chord per bar.",
        "Play the melody A G F E over the chords.",
        "Improvise a new descending line that touches the same four notes on beat 1.",
        "Play the cadence twice. End once on E and once on Am, and compare.")
    goal("You can explain both interpretations and make E sound like a question or like home.")
}

private fun spanish3() = lesson(3, "Phrygian and Phrygian Dominant") {
    h("One note of difference")
    b(
        "E Phrygian:: E F G A B C D",
        "E Phrygian dominant:: E F G# A B C D"
    )
    p("Both have F, a half step above the root, which gives the Spanish color. G makes the scale minor and dark. G# makes it major and leaves a wide gap between F and G#. Phrygian dominant is the fifth mode of A harmonic minor: the same notes, starting on E.")
    neck("E Phrygian", "E F G A B C D", "E", "G B", 0..3)
    neck("E Phrygian dominant over E", "E F G# A B C D", "E", "G# B", 0..3)
    h("When to use which")
    p("Flamenco uses both G and G#. A simple guide is to follow the chord:")
    b(
        "Over Am and G:: G natural",
        "Over F:: either, as a passing note",
        "Over E:: G#, because it is the third of the chord"
    )
    p("G is also common on the way down, even near an E chord. Listen for it.")
    chart("Vamp", "F | E | F | E")
    chart("Cadence", "Am | G | F | E")
    tab("With G#", "F G# A B C D E F E",
        "e|----------------0-1-0--|",
        "B|----------0-1-3--------|",
        "G|----1-2----------------|",
        "D|-3---------------------|")
    tab("With G natural", "F G A B C D E F E",
        "e|----------------0-1-0--|",
        "B|----------0-1-3--------|",
        "G|----0-2----------------|",
        "D|-3---------------------|")
    p("Play even eighth notes and hold the last E.")
    practice("75 BPM. Start at 40 if needed",
        "Let the low E ring and play both versions slowly.",
        "Over F-E, end every phrase with F falling to E.",
        "Over the cadence, play G on the G chord and G# on the E chord.",
        "Keep the notes of the TAB and change the rhythm.")
    goal("You can choose between G and G# because of the chord, not by accident.")
}

private fun spanish4() = lesson(4, "Spanish Chord Voicings") {
    h("Letting open strings ring")
    p("The open high e and B strings are the root and fifth of E. If they keep ringing while the lower notes move, each new chord gets extra color. A note that stays the same is called a drone.")
    chords("From E to F and back", "E" to "022100", "Fmaj7" to "xx3210", "Fmaj7#11 (open B)" to "xx3200")
    p("Fmaj7 is an F chord with E on top. In the third shape, open B is the raised fourth of F. E and F, or B and C, are a half step apart, so they rub against each other. In this music that dissonance is welcome, because it relaxes when the chord returns to E.")
    chart("Vamp", "E | Fmaj7 | E | E")
    h("Inversions")
    p("Any chord tone can be the lowest note. Play the Am shape with open A in the bass, then with the C on the A string (fret 3). The chord is the same but feels lighter and less final.")
    chords("Am with A and with C in the bass", "Am" to "x02210", "Am (C in bass)" to "x3221x")
    h("Resolving by half step")
    tab("Over F, then E", "F E C B A G# E E",
        "    F           E",
        "e|-1-0-------|-----------|",
        "B|-----1-0---|-----------|",
        "G|---------2-|-1---------|",
        "D|-----------|---2-------|",
        "E|-----------|-----0-----|")
    p("F falls to E, C falls to B and A falls to G#. Each pair moves a half step from the F chord to a note of E major.")
    practice("70 BPM. Start at 35 if needed",
        "Move between E and Fmaj7 and keep the high e ringing without a break.",
        "Play each chord one string at a time and listen to the dissonance.",
        "Play the TAB, vary its timing, and leave silence after the last note.",
        "Find the three half-step pairs in your own order.")
    goal("The high e never stops while the chords change, and you can point out each half-step resolution.")
}

private fun spanish5() = lesson(5, "Fingerstyle and Arpeggios") {
    h("Basic position")
    p("The thumb (p) plays the bass strings. Usually i takes the G string, m the B string and a the high e. The fingers move from the large knuckle, and the hand stays still.")
    b(
        "p-i-m-a:: up through the chord. Four notes.",
        "p-i-m-a-m-i:: up and back down. Six notes, often two groups of three."
    )
    chart("Progression", "Am | Dm | E7 | Am")
    chords("Chords", "Am" to "x02210", "Dm" to "xx0231", "E7" to "020130")
    tab("p-i-m-a, one note per beat", "A A C E D A D F E G# D E A A C E",
        "    Am        Dm        E7        Am",
        "e|------0---|------1---|------0---|------0---|",
        "B|----1-----|----3-----|----3-----|----1-----|",
        "G|--2-------|--2-------|--1-------|--2-------|",
        "D|----------|0---------|----------|----------|",
        "A|0---------|----------|----------|0---------|",
        "E|----------|----------|0---------|----------|")
    p("In the E7 bar the B string is at fret 3. That note is D, the seventh of the chord. With the open B you would have a plain E chord.")
    h("Two voices at once")
    p("The bass is one line and the top notes are another. Let each bass note ring for the whole bar. To bring out the melody, give the a finger a little more weight. To check evenness, close your eyes: no finger should stand out by accident.")
    practice("65 BPM. Start at 35 if needed",
        "Play open strings only, p-i-m-a, until the sound is even.",
        "Play the TAB with one note per beat, then as eighth notes.",
        "Add the way back: p-i-m-a-m-i.",
        "Make the a finger louder without speeding up.")
    goal("All four fingers sound equal, and you can then bring one of them out on purpose.")
}

private fun spanish6() = lesson(6, "Rasgueado") {
    h("What it is")
    p("Rasgueado is strumming with separate fingers that open outward one after another. The nails strike the strings, so one motion makes several quick attacks.")
    h("A first fan")
    b(
        "Prepare:: close the hand loosely and rest the thumb on the low E string for support.",
        "Open:: a, then m, then i, each brushing down across the strings.",
        "Return:: i brushes back up."
    )
    p("This gives four attacks: a-m-i down and i up. Aim for four equal sixteenth notes in one beat.")
    beats("One beat", "a m i i-up", "1")
    p("Do not force the fingers to open. Let them fall out with little effort, and shake the hand if it gets tight. Stop at the first pain. Speed comes from relaxation.")
    chart("Progression", "Am | G | F | E")
    practice("60 BPM. Start at 40 if needed",
        "Mute the strings with the fretting hand and play one slow fan. Listen for four separate clicks.",
        "Play one fan on beat 1 and rest for the other three beats.",
        "Play one fan per beat, still muted.",
        "Add the chords, one bar each.",
        "Variation: a fan on beats 1 and 3 and a simple downstroke with i on 2 and 4.")
    goal("The four attacks are equally loud and equally spaced, and the hand stays loose.")
}

private fun spanish7() = lesson(7, "Picado") {
    h("What it is")
    p("Picado is a single-note line played with rest strokes, alternating i and m. The tone is strong and short.")
    b(
        "Strict alternation:: i-m-i-m, also when you change string. Never use the same finger twice in a row.",
        "Small motions:: each finger rests on the next string and returns as the other one plays.",
        "String crossing:: the whole hand moves a little, so that the fingers keep the same angle on every string.",
        "Synchronization:: the fretting finger must land just before the stroke. If you hear a buzz or a double attack, slow down."
    )
    neck("A harmonic minor, open position", "A B C D E F G#", "A", "C E", 0..3)
    tab("Ascending", "A B C D E F G# A",
        "G|-------------1-2-|",
        "D|-------0-2-3-----|",
        "A|-0-2-3-----------|")
    tab("Descending", "A G# F E D C B A",
        "G|-2-1-------------|",
        "D|-----3-2-0-------|",
        "A|-----------3-2-0-|")
    chart("Progression", "Am | E7 | Am | E7")
    p("Over Am the notes A, C and E sound stable. Over E7 the stable ones are E, G#, B and D. The step from F to G# is wider than the others and gives the scale its color.")
    practice("60 BPM in eighth notes. Start at 40",
        "Alternate i and m on one open string for a minute.",
        "Play the scale and say i-m aloud.",
        "Repeat, starting with m.",
        "Loop only the string crossings.",
        "Variation: play each note twice, then in groups of three.")
    goal("You can play the scale both ways with strict alternation, starting with either finger.")
}

private fun spanish8() = lesson(8, "Golpe and Percussion") {
    h("The tap")
    p("A golpe is a tap on the soundboard, usually with the nail of the ring finger just below the strings. It adds a drum-like accent, either together with a strum or alone.")
    p("Protect the guitar first. Flamenco guitars have a thin plastic plate, the golpeador. Without one, nails will damage the wood, so replace the tap with a muted strum.")
    h("Fitting it into a strum")
    b(
        "Together:: the index finger strums down while the ring finger taps.",
        "Alone:: a tap on a beat where no chord sounds.",
        "Muted strum:: touch the strings with the fretting hand and strum. This works on every guitar."
    )
    beats("Bass on 1, strum on 2, percussion on 3, strum on 4", "1 2 3 4", "3")
    chart("Progression", "Am | G | F | E")
    practice("75 BPM. Start at 40 if needed",
        "Play the pattern on one chord and count aloud.",
        "Play it through the progression, one bar per chord.",
        "Move the percussion to beat 4, then to beats 2 and 4.",
        "Add a tap together with the strum on beat 4.")
    goal("The pulse stays the same whether a chord, a bass note or a tap falls on the beat.")
}

private fun spanish9() = lesson(9, "Rumba Flamenca") {
    h("Background")
    p("Rumba flamenca took shape in Spain under the influence of Cuban music. It is not the same as Cuban rumba, which is a separate tradition of percussion, song and dance.")
    h("A simplified pattern")
    p("Count eight eighth notes and accent 1, the & of 2, and 4. The accents are 3, 3 and 2 eighth notes apart, and that uneven grouping creates the drive.")
    beats("Accents: 1, & of 2, 4", "1 & 2 & 3 & 4 &", "1 4 7")
    b(
        "Bass accent:: play the bass note clearly on 1.",
        "Muted stroke:: slap the strings lightly with the open hand to stop them. Try it on beat 3.",
        "Steady subdivision:: the hand keeps moving down-up on all eighths, also where nothing sounds."
    )
    p("This is an introductory exercise. Real rumba patterns have more strokes and vary from player to player.")
    chart("Progression", "Am | G | F | E")
    practice("95 BPM. Start at 50 if needed",
        "Clap the accents while counting all eight eighths.",
        "Strum muted strings with the same accents.",
        "Add Am, then the whole progression.",
        "Add the slap on beat 3.",
        "Variation: change one accent and return to the basic pattern.")
    goal("The 3-3-2 accents stay clear for two minutes without speeding up.")
}

private fun spanish10() = lesson(10, "Soleá and Compás") {
    h("What compás means")
    p("Compás is the rhythmic cycle of a flamenco form, with its accents and its feel. Soleá is slow and serious, and it uses a cycle of 12 counts.")
    beats("Common accents: 3, 6, 8, 10, 12", "1 2 3 4 5 6 7 8 9 10 11 12", "3 6 8 10 12")
    p("Notice the spacing: 3, 3, 2, 2, 2. The first half feels like groups of three, and the second half like groups of two.")
    p("This is a map, not a complete accompaniment. Players leave accents out, move them and follow the singer or dancer. Learn the count first and then listen to real performances.")
    h("Harmony")
    chart("Simple outline over the cycle", "E | F | E")
    chords("Chords", "E" to "022100", "Fmaj7" to "xx3210")
    p("E is home here. A common gesture is to move to F in the first part of the cycle and arrive on E near count 10. Counts 11 and 12 then complete the phrase.")
    practice("90 counts per minute. Start at 50",
        "Count to 12 aloud and clap the accents.",
        "Tap your foot steadily and clap only the accents.",
        "Play muted strings on the accents.",
        "Play E on 1, F on 3 and E on 10. Let the rest breathe.",
        "Variation: a short bass note between 6 and 10.")
    goal("You can repeat the cycle ten times, always arriving on E at count 10.")
}

private fun spanish11() = lesson(11, "Tangos Flamencos") {
    h("Not the Argentine tango")
    p("Tangos is a flamenco form with a four-beat compás. It is lively and earthy. It shares its name with the Argentine tango, but the rhythm, dance and harmony are different.")
    h("The groove")
    beats("Starting exercise: accents on 2 and 4", "1 2 3 4", "2 4")
    p("This is simplified. In many tangos patterns beat 1 is left empty, so the phrase begins after it. Try to feel beat 1 without playing it.")
    b(
        "Space:: a silent beat is part of the pattern.",
        "Palmas:: hand clapping. Sordas are soft claps with cupped hands, and claras are bright claps with the fingers on the palm. Clapping is a skill of its own and not just accompaniment."
    )
    chart("Progression", "Am | G | F | E")
    p("As in Lesson 2, E is home. The line of roots A-G-F-E walks down to it.")
    practice("100 BPM. Start at 50 if needed",
        "Tap your foot on all four beats and clap 2 and 4.",
        "Strum muted strings: rest, strum, strum, strum.",
        "Add the chords, one bar each.",
        "Add a golpe or a muted strum on beat 4.",
        "Variation: play only two strums per bar and keep the groove.")
    goal("The groove remains clear when beat 1 is silent.")
}

private fun spanish12() = lesson(12, "Bulerías Fundamentals") {
    h("Fast, playful and flexible")
    p("Bulerías is related to soleá and also uses 12 counts, but it is usually much faster. Players often count from 12, because that accent feels like the beginning.")
    beats("Common pattern, starting on 12", "12 1 2 3 4 5 6 7 8 9 10 11", "1 4 7 9 11")
    p("The accents are 12, 3, 6, 8 and 10. In practice there are many variations, and phrases often use groups of six counts. For example:")
    beats("A six-count group felt in threes", "12 1 2 3 4 5", "1 4")
    beats("The other half felt in twos", "6 7 8 9 10 11", "1 3 5")
    p("Together these two halves give the full pattern. This contrast of threes and twos is the engine of bulerías.")
    chart("Harmony", "E | F | E")
    tab("Short phrase. Place the last note on count 10", "A G# F E",
        "G|-2-1-----|",
        "D|-----3-2-|")
    p("Start the phrase on count 7 and play one note per count: 7, 8, 9, 10. The final E lands on the accent.")
    practice("120 counts per minute. Start at 60",
        "Count from 12 to 11 aloud and clap the accents.",
        "Clap only the first half, then only the second, then both.",
        "Mute the strings and strum the accents.",
        "Insert the phrase on 7-8-9-10. Leave 11 empty.",
        "Variation: change the notes but still end on 10.")
    goal("You can leave the pattern to play a phrase, and come back without losing the count.")
}

private fun spanish13() = lesson(13, "Alzapúa and Thumb Techniques") {
    h("The thumb as a pick")
    p("Alzapúa is a flamenco technique in which the thumb plays both down and up. A basic unit has three strokes:")
    b(
        "1:: the thumb plays a single bass note and comes to rest on the next string.",
        "2:: the thumb strums down over two or three strings.",
        "3:: the thumb strums up over the same strings."
    )
    tab("One unit over E. Down-strum, then up-strum", "E E+G# E+G#",
        "G|---1-1-|",
        "D|---2-2-|",
        "E|-0-----|")
    p("The motion comes from a small rotation of the forearm. Keep the wrist relaxed, with the side of the thumbnail and the skin touching the string. If the wrist is stiff, the upstroke will scratch.")
    chart("Progression", "E | F | E | E")
    tab("The same unit over F", "F F+A F+A",
        "G|---2-2-|",
        "D|---3-3-|",
        "E|-1-----|")
    p("Only a half step separates the two shapes, so the F unit falls into the E unit.")
    practice("55 BPM in triplets. Start at 40",
        "Play only the bass note with a rest stroke.",
        "Play down-up on muted strings.",
        "Join the three strokes, one triplet per beat.",
        "Alternate two units on F and two on E.",
        "Variation: put the bass note on a different string.")
    goal("Three even notes per beat, a clear bass and a relaxed wrist.")
}

private fun spanish14() = lesson(14, "Classical and Flamenco Tremolo") {
    h("An illusion")
    p("A plucked note fades. If you repeat it quickly enough, the ear joins the attacks into one long melody note, while the thumb plays a slower bass line below.")
    b(
        "Classical:: p-a-m-i. One bass note and three melody notes.",
        "Flamenco:: p-i-a-m-i. One bass note and four melody notes."
    )
    tab("Classical: p-a-m-i over Am", "A E E E",
        "e|---0-0-0-|",
        "A|-0-------|")
    tab("Flamenco: p-i-a-m-i over Am", "A E E E E",
        "e|---0-0-0-0-|",
        "A|-0---------|")
    h("Changing the bass")
    chart("Progression", "Am | Dm | E7 | Am")
    p("Keep E on top and change only the bass: A, D, E, A. The high E is the fifth of Am and the root of E7. Over Dm it is the ninth, a gentle dissonance. For a more settled sound over Dm, play F at fret 1.")
    h("Evenness first")
    p("Usually one finger is weaker or one gap is longer. Practice slowly, with each finger returning to the string before it plays. The bass should support the melody, not cover it.")
    practice("50 BPM. Start with one note per beat",
        "Play p-a-m-i on one string.",
        "Hold Am and play the classical pattern, four notes per beat when ready.",
        "Accent a, then m, then i, to make the fingers equal.",
        "Play the flamenco pattern and fit five notes evenly into the beat.",
        "Change the bass with the chords.")
    goal("A listener hears one continuous melody and a separate bass line.")
}

private fun spanish15() = lesson(15, "Melodic Phrasing and Improvisation") {
    h("Notes that belong")
    chart("Progression", "Am | G | F | E")
    b(
        "Over Am:: aim for C, the minor third",
        "Over G:: B, the major third",
        "Over F:: A, the major third",
        "Over E:: G#, the major third, or E, the root"
    )
    tab("The four targets", "C B A G#",
        "    Am G F E",
        "B|-1-0-----|",
        "G|-----2-1-|")
    p("These thirds form a line that goes down by steps. Even without chords you can hear the cadence.")
    neck("E Phrygian dominant over E", "E F G# A B C D", "E", "G# B", 0..3)
    h("Ways to shape a phrase")
    b(
        "Half-step resolution:: F to E, C to B, A to G#",
        "Repetition:: play an idea twice before you change it",
        "Slides, hammer-ons and pull-offs:: join two notes into one gesture",
        "Space:: end the phrase early and let it ring"
    )
    tab("Ornament: quick hammer-on and pull-off on E", "E F E",
        "e|-0h1p0-|")
    tab("Resolution line, F to E", "F E C B A G# E E",
        "    F           E",
        "e|-1-0-------|-----------|",
        "B|-----1-0---|-----------|",
        "G|---------2-|-1---------|",
        "D|-----------|---2-------|",
        "E|-----------|-----0-----|")
    h("Question and answer")
    p("Play two bars over Am and G and end on B, so that it sounds open. Then play two bars over F and E with the same rhythm and end on E or G#.")
    practice("85 BPM. Start at 45 if needed",
        "Play only the four target notes on beat 1.",
        "Lead into each target with one or two notes.",
        "Create the two-bar question and answer.",
        "Use the E Phrygian dominant line from Lesson 3 in the last bar.",
        "Repeat the question with a new answer.")
    goal("Your melody follows the chords, and the answer is clearly related to the question.")
}

private fun spanish16() = lesson(16, "Spanish Guitar Duets") {
    h("Two roles")
    p("The accompaniment gives rhythm, bass and harmony. The melody needs room above it. If both are busy at once, neither is heard. When the melody holds a note, the accompaniment can move, and the reverse.")
    chart("Progression, one bar each", "Am | Dm | G | C", "F | E7 | Am | Am")
    chords("Chords", "Am" to "x02210", "Dm" to "xx0231", "G" to "320003", "C" to "x32010", "F" to "133211", "E7" to "020100")
    p("Am-Dm-G-C-F moves through roots a fourth apart. Each chord leads easily to the next. E7 then brings the music back to Am with G#.")
    h("A second voice")
    p("Add the note two scale steps above for a third, or put it an octave lower for a sixth.")
    tab("Thirds from A minor", "C+E D+F E+G",
        "e|-0-1-3-|",
        "B|-1-3-5-|")
    tab("Sixths", "G+E A+F B+G",
        "e|-0-1-3-|",
        "G|-0-2-4-|")
    p("Check long notes against the chord. C and E fit Am and C. D and F fit Dm. Over E7, change G to G#: use G# and B, or B and D.")
    practice("75 BPM. Start at 40 if needed",
        "Record a p-i-m-a accompaniment of the whole progression.",
        "Improvise a simple melody over it, with one or two notes per bar.",
        "Write the melody down and add a voice in thirds.",
        "Record it again with sixths in the second half.",
        "Exchange roles with a friend if you can.")
    goal("Accompaniment, melody and second voice can each be heard clearly.")
}

private fun spanish17() = lesson(17, "Composition and Final Workshop") {
    h("A plan for 16 bars")
    chart("Section A: Andalusian cadence, twice", "Am | G | F | E", "Am | G | F | E")
    chart("Section B: A minor, twice", "Am | Dm | E7 | Am", "Am | Dm | E7 | Am")
    b(
        "Bars 1-4:: arpeggio introduction, quiet",
        "Bars 5-8:: rhythmic section with rasgueado or a rumba pattern",
        "Bars 9-12:: melodic solo",
        "Bars 13-16:: the melody returns, slows down and ends"
    )
    p("Section A ends on E, which can sound like home. Section B treats E7 as a dominant and ends on Am. The contrast gives your piece direction. If you prefer a flamenco ending, finish with F and E.")
    h("Two interpretations")
    b(
        "Classical approach:: connected notes, careful tone color, gradual changes of volume and flexible tempo",
        "Flamenco approach:: steady compás, sharp attacks, golpe and sudden stops"
    )
    practice("Your choice. Keep it slow enough to stay relaxed",
        "Sketch the melody by singing it over the chords.",
        "Choose two contrasting right-hand techniques.",
        "Write the piece down as TAB or make a rough recording.",
        "Record it once with a classical approach and once with a flamenco approach.",
        "Compare the two, and note what changed besides the speed.")
    goal("A complete 16-bar piece with a beginning, a contrast and an ending, in two versions.")
}

private fun listeningGuide() = lesson(null, "Listening Guide") {
    p("Listen to complete performances, and focus on one question at a time.")
    h("Flamenco")
    b(
        "Sabicas:: clear picado and strong solo playing",
        "Paco de Lucía:: rhythm, speed and new harmony within the tradition",
        "Vicente Amigo:: lyrical melodies and modern harmony"
    )
    h("Classical")
    b(
        "Andrés Segovia:: tone color and expressive phrasing",
        "Francisco Tárrega:: a composer. Look for recordings of his music by different players, and compare them."
    )
    h("Questions")
    b(
        "Rhythm:: can you find the compás? Where is the space?",
        "Tone:: is it bright or warm, and does it change?",
        "Phrasing:: where does the player breathe, and which notes are longest?",
        "Technique:: which strokes from this course can you recognize?"
    )
}

private fun finalAssessment() = lesson(null, "Final Assessment") {
    p("Record yourself, so that you can judge calmly afterward.")
    practice("",
        "Play an Andalusian cadence in time, four times without stopping.",
        "Improvise a melody that follows its chord changes.",
        "Show two contrasting right-hand techniques, for example arpeggio and rasgueado.",
        "Play a short original piece from beginning to end.")
    h("Listen for")
    b(
        "Timing:: does the pulse hold when the technique changes?",
        "Tone:: is every note intended?",
        "Relaxation:: are the hands and shoulders loose?",
        "Resolution:: do the phrases arrive on chord tones?",
        "Style:: could a listener tell which tradition each part refers to?"
    )
    goal("Judge all five points, not only speed. Choose the weakest and return to its lesson.")
}
