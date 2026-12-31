package com.example.chordproject.minicourses

fun rockAndMetalCourse() = MiniCourse(
    id = "rock_metal",
    title = "Classic Rock, Hard Rock & Metal",
    subtitle = "30 lessons: riffs, power chords, solos, tone and arranging in three styles",
    intro = "For intermediate players. Part I covers classic rock, Part II hard rock, Part III heavy metal, and Part IV " +
        "puts everything together. Standard tuning, except Lesson 23, which uses Drop D. All TABs are original exercises, " +
        "and artists are named as listening suggestions only. TABs show the order of notes, not exact durations, unless " +
        "counts are written above them. Raise the tempo by 5 BPM only after three clean repetitions. Stop if anything hurts.",
    sections = listOf(
        CourseSection("Part I: Classic Rock", listOf(rock1(), rock2(), rock3(), rock4(), rock5(), rock6(), rock7())),
        CourseSection("Part II: Hard Rock", listOf(
            rock8(), rock9(), rock10(), rock11(), rock12(), rock13(), rock14(), rock15()
        )),
        CourseSection("Part III: Heavy Metal", listOf(
            rock16(), rock17(), rock18(), rock19(), rock20(), rock21(), rock22(), rock23(), rock24(), rock25(), rock26()
        )),
        CourseSection("Part IV: Putting It All Together", listOf(rock27(), rock28(), rock29(), rock30())),
        CourseSection("After the lessons", listOf(rockAssessment()))
    )
)

// ── Classic rock ─────────────────────────────────────────────────────────────

private fun rock1() = lesson(1, "The Musical Language of Classic Rock") {
    h("Blues chords, louder")
    p("Classic rock grew out of blues, rhythm and blues, country and folk. Much of it still rests on the I, IV and V chords. In E these are E, A and B.")
    chart("Progression, one bar per chord", "E | A | B | E")
    chords("Open and barre voicings", "E" to "022100", "A" to "x02220", "B" to "x24442")
    h("Two scales over one chord")
    b(
        "E minor pentatonic:: E G A B D (1, b3, 4, 5, b7). Tough and bluesy.",
        "E major pentatonic:: E F# G# B C# (1, 2, 3, 5, 6). Bright and open."
    )
    p("Rock players often use the minor scale over major chords. The G rubs against the G# in the chord, and that friction is part of the style. To sound settled, land on a note of the chord: G# or B over E, C# or E over A, D# or F# over B.")
    neck("E minor pentatonic, open position", "E G A B D", "E", "G B", 0..3)
    h("Question and answer")
    p("A two-bar phrase works like a conversation. The question ends on a note that wants to continue, and the answer ends at home. The silence between them is part of the phrase.")
    tab("Question ends on D, answer ends on E", "E G A B D D B A G E",
        "    Question    Answer",
        "D|---------0-|-0---------|",
        "A|-----0-2---|---2-0-----|",
        "E|-0-3-------|-------3-0-|")
    h("Listening")
    p("Led Zeppelin, Cream and The Rolling Stones. Notice how often the band leaves a hole, and what fills it.")
    practice("60 BPM",
        "Strum the progression in quarter notes.",
        "Play the question, count one full silent beat, and play the answer.",
        "Keep the question and invent three different answers that end on E.",
        "Replace every G with G# and compare the mood.")
    goal("Your two-bar conversation includes a full beat of real silence.")
}

private fun rock2() = lesson(2, "Blues-Based Rock Chord Progressions") {
    h("Twelve bars")
    chart("12-bar blues in A", "A7 | A7 | A7 | A7", "D7 | D7 | A7 | A7", "E7 | D7 | A7 | E7")
    chords("Voicings", "A7" to "5x56xx", "D7" to "x5453x", "E7" to "x7675x")
    p("Countless rock songs use this form or cut pieces out of it. All three chords are dominant sevenths, so the harmony never sounds completely at rest.")
    h("The shuffle")
    tab("Fifth, then sixth, over A. Play long-short", "A+E A+E A+F# A+F# A+E A+E A+F# A+F#",
        "D|-2-2-4-4-2-2-4-4-|",
        "A|-0-0-0-0-0-0-0-0-|")
    h("Minor third, major third")
    p("The main scale is A minor pentatonic: A C D E G. Over A7, C is the minor third and C# the major third. Moving from C to C# tells the listener that you heard the chord. Over D7 aim for F#, and there keep C natural, which is its seventh.")
    tab("A lick for A7 and one for D7", "A C C# E C D F# A",
        "    A7        D7",
        "e|---------|-------5-|",
        "B|-------5-|-----7---|",
        "G|---5-6---|-5-7-----|",
        "D|-7-------|---------|")
    neck("A minor pentatonic with C# and F# added", "A C C# D E F# G", "A", "C# E G", 5..8)
    h("Listening")
    p("Eric Clapton and ZZ Top. Compare a loose shuffle with a tight one.")
    practice("70 BPM, shuffle feel",
        "Record two choruses of the shuffle.",
        "Over the recording, play only C# on A7 and F# on D7.",
        "Add C before C# as a quick hammer-on.",
        "Improvise a chorus in which each line of four bars has one idea.")
    goal("You can hear and play the difference between C and C# over A7 on purpose.")
}

private fun rock3() = lesson(3, "Riff Construction and Open-String Riffs") {
    h("What makes a riff")
    b(
        "Short:: one or two bars that can be repeated many times.",
        "Rhythm first:: a listener should recognize it from the rhythm alone.",
        "An anchor:: one note that keeps returning. Here it is the open low E.",
        "A twist:: something that changes near the end, so the repeat feels new."
    )
    chart("Harmony", "E5 | G5 | A5 | E5")
    chords("Power chords", "E5" to "022xxx", "G5" to "355xxx", "A5" to "x022xx")
    p("Power chords have a root and a fifth but no third. They are neither major nor minor, so the riff notes decide the mood.")
    h("An open E riff")
    grid("Eighth notes, one bar", "E E G E B E G E", "1 & 2 & 3 & 4 &",
        "A ....2...",
        "E 0030.030")
    p("The B on beat 3 is the highest note and becomes the natural accent. Everything else circles around the open string.")
    grid("Variation: a new final beat", "E E G E B E A G", "1 & 2 & 3 & 4 &",
        "A ....2.0.",
        "E 0030.0.3")
    neck("E minor pentatonic for riffs", "E G A B D", "E", "G B", 0..5)
    h("Listening")
    p("AC/DC and Deep Purple. Clap a riff's rhythm without the guitar. Can someone still name the song?")
    practice("60 BPM",
        "Clap the rhythm, then play it.",
        "Play the first riff three times and the variation once. This makes a four-bar phrase.",
        "Move the B to a different beat and listen to how the accent moves.",
        "Write your own riff with an open E pedal and no more than four pitches.")
    goal("You have an original riff that you can loop for one minute without a mistake.")
}

private fun rock4() = lesson(4, "Major and Minor Pentatonic Combinations") {
    h("Two scales on one root")
    b(
        "A major pentatonic:: A B C# E F#",
        "A minor pentatonic:: A C D E G"
    )
    p("They share only A and E. Together they give nine notes, so the choice of when to use each matters more than knowing the shapes.")
    neck("A major pentatonic", "A B C# E F#", "A", "C# E", 5..8)
    neck("A minor pentatonic", "A C D E G", "A", "E", 5..8)
    h("Follow the chords")
    chart("Progression", "A | D | E | A")
    b(
        "Over A:: both work. C# is settled, C is tense.",
        "Over D:: C natural suggests D7. F#, from the major scale, is its third.",
        "Over E:: G# is the third but neither scale has it. Add it yourself, or stay on B and E."
    )
    h("From dark to bright")
    tab("Start in minor, end on the major third and the root", "E G A G E C C# A",
        "e|-----5-----------|",
        "B|-5-8---8-5-------|",
        "G|-----------5-6---|",
        "D|---------------7-|")
    p("Try sliding or hammering from C to C#. A slow bend also works: play C and push it up a quarter tone, so that it sits between the two.")
    h("Listening")
    p("Jimi Hendrix and Joe Walsh. Listen for the moment when a phrase turns from minor to major.")
    practice("65 BPM",
        "Improvise over A with the minor scale only, then with the major only.",
        "Start each phrase in minor and end it in major.",
        "Do the reverse and compare.",
        "Play the whole progression and hit F# when D arrives.")
    goal("A listener can tell which of the two colors you chose.")
}

private fun rock5() = lesson(5, "Double-Stops, Bends and Expressive Vibrato") {
    h("Two notes at once")
    p("A double-stop is thicker than a single note and lighter than a chord. On the B and e strings, playing both at the same fret gives a fourth, a classic rock and roll sound.")
    chart("Progression", "G | C | D | G")
    tab("Double-stops around G. The first pair slides or hammers into the chord", "D+G D+G Bb+D B+D",
        "e|-3-3-----|",
        "B|-3-3-3-3-|",
        "G|-----3-4-|")
    p("Bb to B is the minor third moving to the major third of G. Do it while D stays on top.")
    neck("G major pentatonic with Bb added", "G A Bb B D E", "G", "B D", 3..5)
    h("Bends that arrive")
    tab("Bend A up to B, then check it", "A B B",
        "G|-2b4-4-|")
    tab("Blues-rock bend. Match fret 12", "A B A G E",
        "B|-10b12r10-8---|",
        "G|------------9-|")
    p("First play the target note at the higher fret and remember it. Then bend until you hear that same pitch. Support the bending finger with the fingers behind it. r means release the bend.")
    h("Vibrato")
    p("Vibrato is a series of small, equal bends that return to the same pitch. Let the note settle, then begin. Slow and wide sounds relaxed, fast and narrow sounds nervous. Both are useful, but uneven vibrato sounds like a mistake.")
    h("Listening")
    p("Chuck Berry for double-stops, Gary Moore for bends and vibrato.")
    practice("60 BPM",
        "Play the double-stops in a steady shuffle.",
        "Bend and check: ten bends, each compared with the fretted note.",
        "Hold a note for four beats. Add vibrato only in beats 3 and 4.",
        "Improvise with one double-stop phrase and one bend phrase per chorus.")
    goal("Eight of ten bends match the fretted target.")
}

private fun rock6() = lesson(6, "Chord Embellishments and Rhythm Guitar") {
    h("Chords that move")
    p("A rhythm part can hold one chord for a whole bar and still be interesting. Add or remove one note and return. The usual choices are the fourth (sus4) and the second (sus2), because both want to fall back to the third or the root.")
    chart("Progression", "E | A | B | E")
    chords("Plain and suspended", "E" to "022100", "Esus4" to "022200", "A" to "x02220", "Asus4" to "x02230", "Asus2" to "x02200", "B" to "x24442")
    h("One-finger changes")
    tab("In A: third, fourth, third, second, third", "C# D C# B C#",
        "B|-2-3-2-0-2-|")
    tab("In E: hammer into the third", "G G# A G#",
        "G|-0h1-2-1-|")
    p("Keep the rest of the chord ringing underneath. Only one finger moves.")
    h("Muted strums")
    grid("Chord, click, chord. x is a muted strum", "A+C#+E A+C#+E A+D+E A+C#+E", "1 & 2 & 3 & 4 &",
        "e 0x.x0x00",
        "B 2x.x2x32",
        "G 2x.x2x22")
    h("Where the strum falls")
    beats("Accents on 1, & of 2 and 4", "1 & 2 & 3 & 4 &", "1 4 7")
    p("The hand goes down on the numbers and up on the &. It keeps moving even where nothing sounds, and that is what keeps the time.")
    h("Listening")
    p("Jimi Hendrix and The Rolling Stones. Follow one rhythm guitar through a whole song and ignore the solo.")
    practice("70 BPM",
        "Strum muted eighth notes for one minute.",
        "Add the A chord on the three accents.",
        "Decorate A with sus4 and sus2 at the end of the bar.",
        "Take the pattern through all four bars, with a different decoration on E.")
    goal("The decorations never interrupt the strumming hand.")
}

private fun rock7() = lesson(7, "Classic Rock Solo Construction") {
    h("A solo is a small story")
    b(
        "State:: play a motif of three to five notes.",
        "Repeat:: play it again, so the listener learns it.",
        "Develop:: change the rhythm, the ending or the register.",
        "Resolve:: end on a chord tone and leave space."
    )
    chart("Progression", "Am | F | C | G")
    chords("Voicings", "Am" to "577555", "F" to "133211", "C" to "x35553", "G" to "355433")
    h("Scale and targets")
    p("A natural minor is A B C D E F G. All four chords come from it. Strong landing notes are the thirds: C over Am, A over F, E over C, B over G.")
    neck("A natural minor", "A B C D E F G", "A", "C E", 5..8)
    h("One motif, four chords")
    tab("Same rhythm, new endings", "E D C E D A G E E D C B",
        "    Am      F       C       G",
        "B|-5-----|-5-----|-8-5-5-|-------|",
        "G|---7-5-|---7---|-------|-7-5-4-|",
        "D|-------|-----7-|-------|-------|")
    p("Every bar has three notes and ends on the third of its chord. You can hear the progression in the melody alone.")
    h("Listening")
    p("David Gilmour and Jimmy Page. Try to sing the first phrase of a solo after one hearing. If you can, the motif is strong.")
    practice("60 BPM",
        "Play the four-bar melody with one note per beat and one beat of rest.",
        "Change its rhythm but not its notes.",
        "In the second chorus, move the first note of each bar up to a higher chord tone.",
        "Record three choruses: state, develop, resolve.")
    goal("Someone who listens can hum your motif after the solo.")
}

// ── Hard rock ────────────────────────────────────────────────────────────────

private fun rock8() = lesson(8, "Hard Rock Harmony and Power Chords") {
    h("Why power chords")
    p("Distortion adds many extra tones to whatever you play. A full major chord then sounds muddy, while a root and a fifth stay clear. That is why the third is left out.")
    chart("Progression", "E5 | C5 | D5 | E5")
    chords("Two-note shapes", "E5" to "02xxxx", "C5" to "x35xxx", "D5" to "x57xxx")
    chords("With the octave added", "E5" to "022xxx", "C5" to "x355xx", "D5" to "x577xx")
    p("Two notes sound lean and tight and are good for fast riffs. The octave makes the chord bigger and suits long, ringing accents.")
    h("The scale tells you the mood")
    p("E natural minor is E F# G A B C D. The roots E, C and D are all in it, so the progression sounds minor although no chord contains a third. If you add G over E5, you confirm it.")
    neck("E natural minor", "E F# G A B C D", "E", "G B", 0..3)
    h("Muting")
    b(
        "Index finger:: its tip touches the string below the root, and its underside lies lightly on the higher strings.",
        "Picking hand:: the palm covers the low strings you do not use.",
        "Test:: strum all six strings hard. Only the power chord should sound."
    )
    tab("Chords with a short melody as answer", "E+B+E C+G+C D+A+D G F# E",
        "G|---5-7-------|",
        "D|-2-5-7-5-4-2-|",
        "A|-2-3-5-------|",
        "E|-0-----------|")
    h("Listening")
    p("AC/DC and Scorpions. Listen for how short many of the chords are, and how much silence is between them.")
    practice("70 BPM",
        "Play the progression with two notes, then with three.",
        "Strum all six strings on purpose and check your muting.",
        "Stop every chord exactly on beat 4.",
        "Add the answer G F# E at the end of the last bar.")
    goal("Hard strums across all strings give a clean two- or three-note chord.")
}

private fun rock9() = lesson(9, "Pedal Notes and Driving Guitar Riffs") {
    h("The engine under the chords")
    p("A pedal note is one low note that repeats while the chords above it change. It gives the riff its drive and also tension, because the pedal does not always belong to the chord.")
    chart("Progression", "A5 | G5 | F5 | A5")
    chords("Power chords", "A5" to "x022xx", "G5" to "355xxx", "F5" to "133xxx")
    h("Open A against moving chords")
    grid("Eighth notes. Mute the open A, let the chords ring", "A A A+E+A A A G+D A A",
        "1 & 2 & 3 & 4 &",
        "G ..2..7..",
        "D ..2..5..",
        "A 00000.00")
    p("The G chord here is a two-note version on the D and G strings. The chord accents fall on 2 and on the & of 3. Because they are not evenly spaced, the riff seems to lean forward.")
    neck("A natural minor on the low strings", "A B C D E F G", "A", "C E", 0..3)
    h("Moving the accents")
    beats("Accents as written", "1 & 2 & 3 & 4 &", "3 6")
    beats("A variation: accents on 1, & of 2 and 4", "1 & 2 & 3 & 4 &", "1 4 7")
    p("With the same notes, new accents create a new riff. Over F5 the A pedal is the third of the chord, so F5 with A sounds like a full F major.")
    h("Listening")
    p("Deep Purple and UFO. Find the pedal note first and then listen to what moves above it.")
    practice("70 BPM",
        "Play only the open A in muted eighth notes with strict downstrokes.",
        "Add the chords in the places shown.",
        "Try the second accent pattern.",
        "Use F5 in the last bar and return to A5 on beat 1.")
    goal("The pedal notes are short and even, and the chords are clearly louder.")
}

private fun rock10() = lesson(10, "Palm Muting, Syncopation and Accents") {
    h("The palm mute")
    p("Rest the edge of the picking hand on the strings, right where they leave the bridge. Closer to the neck the pitch disappears, and too far back the note rings. A good palm mute is short but still has a pitch.")
    chart("Progression", "E5 | G5 | A5 | E5")
    h("Muted eighths, ringing accents")
    grid("Mute the low E. Let the two-note chords ring", "E E E E+B E E E E+B", "1 & 2 & 3 & 4 &",
        "A ...2...2",
        "E 00000000")
    p("The accents are on the & of 2 and the & of 4. Accents between the beats are called syncopation. They only work if the listener can feel the beat, so tap your foot on the numbers.")
    h("Chords that arrive early")
    p("Play the next chord on the & of 4 instead of on beat 1 and hold it over the bar line. This is called an anticipation, or a push. The band seems to jump forward together.")
    beats("The push on the & of 4", "1 & 2 & 3 & 4 &", "1 8")
    h("A melody over it")
    tab("Short answer in E minor pentatonic", "B D E G E",
        "B|-------8---|",
        "G|-4-7-9---9-|")
    neck("E minor pentatonic, 12th position", "E G A B D", "E", "G B", 12..15)
    h("Listening")
    p("Van Halen and AC/DC. Tap the beat and notice which accents miss your foot.")
    practice("65 BPM",
        "Palm mute the low E for one minute. Look for the hand position with the clearest pitch.",
        "Add accents on the & of 2 and the & of 4.",
        "Take the pattern through the progression.",
        "Push each new chord by an eighth note.")
    goal("Your foot stays on the beat while the accents fall between the beats.")
}

private fun rock11() = lesson(11, "Natural Minor, Dorian and Harmonic Minor") {
    h("Three scales, two notes of difference")
    b(
        "A natural minor:: A B C D E F G",
        "A Dorian:: A B C D E F# G",
        "A harmonic minor:: A B C D E F G#"
    )
    h("Let the chord decide")
    chart("Dorian vamp", "Am | D | Am | D")
    chart("Harmonic minor cadence", "Am | F | E | Am")
    chords("Voicings", "Am" to "577555", "D" to "x57775", "F" to "133211", "E" to "022100")
    p("D major contains F#, so F natural would clash with it: use Dorian. F major contains F natural: use natural minor. E major contains G#: use harmonic minor, but only while the E chord sounds.")
    neck("A Dorian over D", "A B C D E F# G", "D", "F# A", 4..8)
    neck("A harmonic minor over E", "A B C D E F G#", "E", "G# B", 4..8)
    h("Hear the difference")
    tab("Over D: F# is the bright note", "A C D F# E D",
        "B|-------7-5---|",
        "G|---5-7-----7-|",
        "D|-7-----------|")
    tab("Over F and E, home to Am: G# rises to A", "C A F E B G# A",
        "    F       E       Am",
        "e|-------|---7-4-|-5-|",
        "B|-------|-5-----|---|",
        "G|-5-2---|-------|---|",
        "D|-----3-|-------|---|")
    h("Listening")
    p("Ritchie Blackmore for harmonic minor, Michael Schenker for natural minor melody.")
    practice("60 BPM",
        "Loop Am and D and play a phrase that ends on F#.",
        "Loop Am, F, E and play F over F, and G# over E.",
        "Resolve G# to A when Am returns.",
        "Play F over D on purpose once. Remember that sound, so you can avoid it.")
    goal("You change from F# to F, and from G to G#, because of the chord.")
}

private fun rock12() = lesson(12, "Legato, Fast Pentatonic Runs and Repeating Licks") {
    h("Smooth and fast")
    p("With legato, the fretting hand makes most of the notes. A hammer-on needs a quick, precise finger, and a pull-off a slight sideways pluck. The result is smooth, and the picking hand has less to do.")
    chart("Progression", "Am | G | F | G")
    neck("A minor pentatonic, 5th position", "A C D E G", "A", "C E", 5..8)
    h("A repeating lick")
    tab("Three-note cell: C, A, G", "C A G C A G C A G",
        "e|-8p5---8p5---8p5---|",
        "B|-----8-----8-----8-|")
    p("In triplets the cell starts on every beat and sounds stable. In sixteenth notes it starts in a new place each time, so the same three notes suddenly sound restless.")
    beats("Three-note cell in sixteenths: where each cell starts", "1 e & a 2 e & a 3 e & a", "1 4 7 10")
    h("A run down the scale")
    tab("Pick once per string", "C A G E D C A G",
        "e|-8p5-------------|",
        "B|-----8p5---------|",
        "G|---------7p5-----|",
        "D|-------------7p5-|")
    p("Over G and F the lick needs a good last note: B or D for G, A or C for F. Speed does not hide a weak ending.")
    h("Listening")
    p("Jimmy Page and Eddie Van Halen. Which repeated licks change their rhythm, and which only repeat?")
    practice("60 BPM",
        "Play the cell in triplets for one minute, with equal volume on all three notes.",
        "Play it in sixteenths and keep your foot on the beat.",
        "Play the run slowly without picking at all except for the first note of each string.",
        "End the run on a chord tone of the current chord.")
    goal("Hammered and pulled notes are as loud as picked ones, and the cell stays in time in both rhythms.")
}

private fun rock13() = lesson(13, "Pinch Harmonics and Guitar Feedback") {
    h("The squeal")
    p("In a pinch harmonic the side of the thumb brushes the string just after the pick strikes it. The low part of the sound disappears and a high overtone remains.")
    b(
        "Grip:: hold the pick so that only a small tip shows, with the thumb close to the string.",
        "Motion:: the pick goes down through the string and the thumb touches it at once and leaves.",
        "Place:: every fretted note has several good spots between the bridge and the neck. Move the picking hand by a few millimeters until a harmonic jumps out.",
        "Help:: some gain and the bridge pickup make it easier. Add vibrato to keep it singing."
    )
    chart("Progression", "E5 | E5 | A5 | E5")
    chords("Voicings", "E5" to "022xxx", "A5" to "x022xx")
    tab("Notes to try. Pinch the last one of each group", "E G A A B D",
        "    Group 1 Group 2",
        "G|-------|-----7-|",
        "D|-2-5-7-|-7-9---|")
    h("Feedback")
    p("Feedback happens when the sound from the amplifier makes the string vibrate again. Stand close to the speaker, hold a note, and turn the guitar slowly. The angle and distance decide which overtone wins. When you want it to stop, mute all the strings.")
    p("Loud amplifiers can damage hearing quickly. Use moderate volume and ear protection, and keep sessions short. At home, a sustained note with vibrato is a good substitute.")
    neck("E minor pentatonic", "E G A B D", "E", "G B", 5..9)
    h("Listening")
    p("Billy Gibbons and Zakk Wylde for pinch harmonics.")
    practice("60 BPM",
        "Hold one note on the G string and search for harmonics with the picking hand.",
        "Mark the best spot by remembering which pickup it is near.",
        "Play a normal note, then the same note pinched, four times each.",
        "Use one pinch harmonic at the end of a two-bar riff.")
    goal("Five of ten attempts on the same note give a clear harmonic.")
}

private fun rock14() = lesson(14, "Harmonized Guitar Leads") {
    h("Two guitars, one melody")
    p("A second guitar plays the same melody a third higher. A diatonic third stays inside the scale, so it is sometimes a major third (four frets) and sometimes a minor third (three frets).")
    chart("Progression", "Am | F | G | Am")
    b(
        "Scale:: A B C D E F G",
        "Thirds:: A-C, B-D, C-E, D-F, E-G, F-A, G-B"
    )
    neck("A natural minor on the top strings", "A B C D E F G", "A", "C E", 5..10)
    h("Melody and harmony")
    tab("Guitar 1", "A B C D C B A",
        "G|-2-4-5-7-5-4-2-|")
    tab("Guitar 2, a third above", "C D E F E D C",
        "B|-1-3-5-6-5-3-1-|")
    tab("Both parts together, for checking", "A+C B+D C+E D+F C+E B+D A+C",
        "B|-1-3-5-6-5-3-1-|",
        "G|-2-4-5-7-5-4-2-|")
    h("Adjusting to the chord")
    p("Check only the long notes. Over G, a long A in the melody would have C as its harmony, and C rubs against the B in the chord. Move the harmony to B or D, or change the melody note. Passing notes do not need this care.")
    h("Making it tight")
    b(
        "Same attack:: both guitars pick, slide and bend in the same places.",
        "Same vibrato:: or none at all.",
        "Slightly quieter harmony:: the ear should still follow the melody."
    )
    h("Listening")
    p("Thin Lizzy and Boston. Try to sing the lower part and then the upper part.")
    practice("60 BPM",
        "Record Guitar 1 and play it back.",
        "Play Guitar 2 over it. Listen for notes that start together.",
        "Write a four-note melody and work out its thirds on paper first.",
        "Check each long note against the chord.")
    goal("The two recorded parts start and stop together like one instrument.")
}

private fun rock15() = lesson(15, "Hard Rock Solo Construction") {
    h("Shape the energy")
    p("Think of a curve. Begin low and calm, raise the intensity, reach one high point, and come down. A solo that starts at full speed has nowhere to go.")
    chart("Progression", "Em | C | G | D")
    chords("Voicings", "Em" to "022000", "C" to "x32010", "G" to "320003", "D" to "xx0232")
    h("Ways to raise intensity")
    b(
        "Register:: higher notes",
        "Density:: more notes per beat",
        "Length:: longer sustained notes with vibrato",
        "Volume and attack:: harder picking",
        "Harmony:: stronger tension before the resolution"
    )
    neck("E natural minor, 12th position", "E F# G A B C D", "E", "G B", 12..15)
    h("Three stages")
    tab("Stage 1: motif in the low register", "E G A B",
        "G|-----2-4-|",
        "D|-2-5-----|")
    tab("Stage 2: the same notes an octave higher, with a way back", "E G A B A G E",
        "B|-5-8-10-12-10-8-5-|")
    tab("Stage 3: the climax. Bend D up to E and hold", "B D E D B G",
        "B|-12-15b17-15-12----|",
        "G|----------------12-|")
    p("Targets for each chord: G over Em, E over C, B over G, F# over D. Whatever stage you are in, land on one of them when the chord changes.")
    h("Listening")
    p("Michael Schenker and Gary Moore. Draw the energy of a solo as a line on paper. Where is the peak?")
    practice("70 BPM",
        "Play four bars of stage 1 only.",
        "Add four bars of stage 2.",
        "Place the climax in bar 11 or 12, not earlier.",
        "End with one long E and vibrato.")
    goal("Your recorded solo has one clear peak and a calm ending.")
}

// ── Heavy metal ──────────────────────────────────────────────────────────────

private fun rock16() = lesson(16, "Traditional Heavy Metal Harmony") {
    h("i, bVI, bVII")
    chart("Progression", "E5 | C5 | D5 | E5")
    chords("Voicings", "E5" to "022xxx", "C5" to "x355xx", "D5" to "x577xx")
    p("In E minor, C is the flat sixth and D the flat seventh. They climb by whole steps back to E. The movement sounds heroic, and early metal bands used it often because it needs no V chord.")
    neck("E natural minor for riffs", "E F# G A B C D", "E", "G B", 0..3)
    h("Riff and answer")
    p("A four-bar metal riff often says something in bars 1 and 2, repeats it, and changes the ending. The answer should differ in at least one way: higher, longer or with other chords.")
    grid("Bars 1 and 2: the riff", "E E G E A G E E G F# E",
        "1 & 2 & 3 & 4 & 1 & 2 & 3 & 4 &",
        "A .....0..|........",
        "E 003.0.3.|003.2.0.")
    tab("Bars 3 and 4: the answer in long chords", "C+G+C D+A+D E+B+E",
        "    C5  D5  E5",
        "G|-5-|-7-|---|",
        "D|-5-|-7-|-2-|",
        "A|-3-|-5-|-2-|",
        "E|---|---|-0-|")
    h("What makes it metal")
    b(
        "Tight rhythm:: notes start and stop together with bass and drums.",
        "Low register:: the melody is often in the riff.",
        "Minor colors:: b3, b6 and b7, and later b2 and b5."
    )
    h("Listening")
    p("Black Sabbath and Judas Priest. Compare a slow, heavy riff with a fast, sharp one.")
    practice("70 BPM",
        "Loop the riff until the open notes are short and equal.",
        "Add the answer and hold each chord for its full length.",
        "Write a new answer that uses the same rhythm as the riff.",
        "Write one with a completely different rhythm. Which is stronger?")
    goal("You have a four-bar riff whose second half clearly answers the first.")
}

private fun rock17() = lesson(17, "Galloping Rhythms and Downpicking") {
    h("The gallop")
    p("A gallop is one eighth note followed by two sixteenths. Say da, da-da. Pick it down, down-up. The first note of each group carries the accent.")
    beats("One bar. Each beat is long, short, short", "1 & a 2 & a 3 & a 4 & a", "1 4 7 10")
    grid("Gallop on the low E, in sixteenth slots", "E E E E E E E E E E E E",
        "1 e & a 2 e & a 3 e & a 4 e & a",
        "E 0.000.000.000.00")
    h("Downpicking")
    p("Playing eighth notes with downstrokes only gives every note the same weight. It sounds harder than alternate picking, and it is tiring. Use small wrist motions, and stop when the forearm gets tight. Endurance grows over weeks.")
    h("The dark second note")
    chart("Progression", "E5 | F5 | G5 | E5")
    chords("Voicings", "E5" to "022xxx", "F5" to "133xxx", "G5" to "355xxx")
    p("E Phrygian is E F G A B C D. The F is only a half step above E and sounds threatening. This half step is one of the most typical metal sounds.")
    neck("E Phrygian", "E F G A B C D", "E", "G B", 0..3)
    grid("A Phrygian ending for the bar", "E E E E E E F G F E",
        "1 e & a 2 e & a 3 e & a 4 e & a",
        "E 0.000.001.3.1.0.")
    h("Listening")
    p("Iron Maiden for gallops, Metallica for downpicking.")
    practice("60 BPM",
        "Play the gallop muted, one beat at a time, with a rest after each beat.",
        "Join two beats, then four.",
        "Play straight eighths with downstrokes for 30 seconds, then rest.",
        "Gallop through the progression, one bar per chord.")
    goal("The two short notes are equally loud, and you can gallop for one minute without tension.")
}

private fun rock18() = lesson(18, "Thrash Metal Riff Construction") {
    h("Tight, fast, with holes")
    p("Thrash riffs combine three elements: a muted pedal note, short chord accents, and sudden rests. The rests are what makes them hit hard.")
    chart("Progression", "E5 | F5 | Bb5 | E5")
    chords("Voicings", "E5" to "022xxx", "F5" to "133xxx", "Bb5" to "x133xx")
    p("Bb is a tritone away from E, exactly half an octave. It is the most unstable interval above the root. E Phrygian contains B natural, so Bb is an added chromatic note.")
    neck("E Phrygian with Bb added", "E F G A Bb B C D", "E", "G B", 0..3)
    h("Building the riff")
    grid("Pedal notes, then accents. The empty slots are rests", "E E E F+C E E Bb+F", "1 & 2 & 3 & 4 &",
        "D ......3.",
        "A ...3..1.",
        "E 000100..")
    p("Stop both chords right after they sound. Rest both hands on the strings, so that the gap is truly silent.")
    tab("A chromatic answer", "E Bb A G F E",
        "A|---1-0-------|",
        "E|-0-----3-1-0-|")
    h("Building a longer section")
    b(
        "Play the riff three times.",
        "The fourth time, replace the second half with the chromatic answer.",
        "Then play the same riff at half speed. The change of feel is as effective as a new riff."
    )
    h("Listening")
    p("Metallica and Megadeth. Listen to the silence between the chords.")
    practice("70 BPM",
        "Play only the pedal notes and count the rests aloud.",
        "Add the accents and choke them immediately.",
        "Join the riff and the chromatic answer.",
        "Speed up only while the rests stay silent.")
    goal("Nothing rings in the rests.")
}

private fun rock19() = lesson(19, "Phrygian, Harmonic Minor and Diminished Sounds") {
    p("These three dark colors belong to different chords. Practice each in its own context before you mix them.")
    h("1. Phrygian: the flat second")
    chart("Context", "Em | F | Em | F")
    tab("F falls to E", "G F E B E",
        "D|-5-3-2---2-|",
        "A|-------2---|")
    h("2. Harmonic minor: the raised seventh")
    chart("Context", "Am | E7 | Am | E7")
    neck("A harmonic minor over E7", "A B C D E F G#", "E", "G# B D", 4..7)
    tab("G# rises to A", "E F G# A",
        "e|-----4-5-|",
        "B|-5-6-----|")
    p("The gap from F to G# is three frets wide. It gives the scale its classical and Middle Eastern flavor.")
    h("3. Half-whole diminished: symmetry")
    chart("Context", "Em | B7 | Em | B7")
    p("Over B7 used as a dominant chord, play B C D D# F F# G# A. The steps alternate half, whole, half, whole. The scale contains the notes of B7 (B D# F# A) and tense notes around them.")
    neck("B half-whole diminished over B7", "B C D D# F F# G# A", "B", "D# F# A", 6..10)
    p("Because of the symmetry, any idea can move up three frets and still fit. That is easy to play and exciting, but it hides the root. Resolve to Em clearly.")
    tab("A two-note shape moved up by three frets, twice, then home", "B D# D F# F A D# E",
        "e|---------------11-12-|",
        "B|---4---7----10-------|",
        "G|-4---7---10----------|")
    chords("Chords", "Em" to "022000", "F" to "133211", "Am" to "577555", "E7" to "020100", "B7" to "x21202")
    h("Listening")
    p("Ritchie Blackmore and Yngwie Malmsteen, mainly for harmonic minor.")
    practice("60 BPM",
        "Improvise two minutes in each context separately.",
        "Name the characteristic note aloud before you play it: F, G#, C.",
        "Resolve each one: F to E, G# to A, D# to E.",
        "Only then play Em, F, B7, Em and choose the right color for each chord.")
    goal("You can name the chord that each of the three scales belongs to.")
}

private fun rock20() = lesson(20, "Alternate Picking and Tremolo Picking") {
    h("Down, up, always")
    p("In alternate picking the hand never plays two strokes in the same direction. The motion is small and comes from the wrist. Use only the tip of the pick, tilted slightly, so that it slides over the string.")
    chart("Progression", "Em | Em | C | C")
    neck("E natural minor", "E F# G A B C D", "E", "G B", 7..10)
    h("Two kinds of string change")
    b(
        "Outside:: the pick goes around the two strings. Down on the lower string, then up on the higher one. Usually easier.",
        "Inside:: the pick is between the two strings. It needs more control."
    )
    tab("Three notes per string, down-up throughout", "B C D E F# G",
        "B|-------5-7-8-|",
        "G|-4-5-7-------|")
    h("Tremolo picking")
    p("Tremolo picking repeats one note in fast, even strokes, so that it sounds like one long singing or buzzing note. A slow melody on top of fast picking is a typical metal color.")
    tab("Four strokes per melody note. Over Em, then C", "G G G G F# F# F# F# E E E E",
        "B|-8-8-8-8-7-7-7-7-5-5-5-5-|")
    p("Start with measured sixteenths, exactly four per beat. If your arm tightens at a tempo, you have found your limit for today. Go 10 BPM slower.")
    h("Listening")
    p("Paul Gilbert and Marty Friedman. Listen for how clear each single note is, not for speed.")
    practice("60 BPM in sixteenths",
        "Pick one open string for a minute with small, equal strokes.",
        "Play the six-note pattern, starting with a downstroke, then with an upstroke.",
        "Loop only the string change.",
        "Play the tremolo melody and change frets exactly on the beat.")
    goal("Your hand feels the same after one minute as at the beginning.")
}

private fun rock21() = lesson(21, "Sweep Picking and Arpeggios") {
    h("One stroke, several strings")
    p("In a sweep the pick falls through neighboring strings in a single motion, as in a very slow strum. The fretting hand lifts each finger right after its note, so the notes follow one another and never ring as a chord.")
    chart("Progression", "Am | F | E | Am")
    chords("Shapes that contain the arpeggios", "Am" to "577555", "F" to "133211", "E" to "022100")
    h("Triads on three strings")
    tab("A minor: C E A E C", "C E A E C",
        "e|-----5-----|",
        "B|---5---5---|",
        "G|-5-------5-|")
    tab("F major: C F A F C", "C F A F C",
        "e|-----5-----|",
        "B|---6---6---|",
        "G|-5-------5-|")
    tab("E major: B E G# E B", "B E G# E B",
        "e|-----4-----|",
        "B|---5---5---|",
        "G|-4-------4-|")
    p("From Am to F only the E moves, up to F. From F to E all three notes fall by a half step. This makes the progression smooth even at slow speed.")
    neck("A minor arpeggio", "A C E", "A", "C E", 5..9)
    h("Three details")
    b(
        "Even time:: the pick must not fall faster than the beat. Rest it on the next string before you play that string.",
        "Rolling:: in the A minor shape all three notes are at fret 5. Roll the finger from string to string instead of holding a barre.",
        "Turning around:: the top note is played once, and then the pick changes direction."
    )
    h("Listening")
    p("Jason Becker and Yngwie Malmsteen.")
    practice("50 BPM, one note per beat at first",
        "Play three strings down and stop. Check that only one note rings at a time.",
        "Add the way back.",
        "Change from A minor to F to E without a pause.",
        "Play in triplets only when quarter notes and eighths are clean.")
    goal("No two notes ring together, and all notes have the same length.")
}

private fun rock22() = lesson(22, "Tapping and Extended Legato") {
    h("A third hand position")
    p("Tapping means hammering a note with a finger of the picking hand. T marks a tapped note. The finger then pulls off sideways to the note held by the fretting hand.")
    chart("Progression", "Am | F | G | Am")
    tab("A minor cell: A C E C A", "A C E C A",
        "e|-5h8T12p8p5-|")
    h("Follow the chords")
    p("Keep the rhythm and the technique and change the notes, so that each cell spells its chord.")
    tab("F: A C F C A", "A C F C A",
        "e|-5h8T13p8p5-|")
    tab("G: G B D B G", "G B D B G",
        "e|-3h7T10p7p3-|")
    neck("Chord tones of Am on the top strings", "A C E", "A", "C E", 5..12)
    p("Only the tapped note changes from Am to F: E becomes F. For G the whole hand moves down.")
    h("Keeping it clean")
    b(
        "Damping:: rest the palm on the lower strings, or lay a soft band across the strings near the nut for practice.",
        "Tap straight down:: next to the fret wire, with the middle finger if you want to keep holding the pick.",
        "Pull sideways:: a straight lift makes the next note weak.",
        "Triplets:: E, C, A in a circle. The tapped note falls on the beat."
    )
    h("Listening")
    p("Eddie Van Halen and Steve Vai. Notice that good tapping follows the harmony like any other melody.")
    practice("60 BPM in triplets",
        "Play only the fretting-hand hammer-on and pull-off, A C A.",
        "Add the tap and loop the circle E C A.",
        "Change to F and back without losing the beat.",
        "Play the whole progression, one bar per chord.")
    goal("The volume is equal, and a listener can hear the chord change in the tapping alone.")
}

private fun rock23() = lesson(23, "Drop Tunings and Modern Metal Riffs") {
    h("Retuning")
    p("In Drop D only the sixth string changes. Lower it by a whole step, from E to D. Compare it with the open D string: they are an octave apart. The three lowest strings are now D, A and D.")
    p("Every power chord can now be played with one finger across three strings. On the sixth string all notes are two frets higher than before: G is at fret 5, not 3.")
    chart("Progression", "D5 | F5 | G5 | D5")
    chords("One-finger power chords", "D5" to "000xxx", "F5" to "333xxx", "G5" to "555xxx", tuning = Tuning.DROP_D)
    grid("A riff with rests", "D+A+D D+A+D F+C+F D+A+D G+D+G F+C+F D+A+D", "1 & 2 & 3 & 4 &",
        "e ........",
        "B ........",
        "G ........",
        "D 00.30530",
        "A 00.30530",
        "D 00.30530",
        tuning = Tuning.DROP_D)
    h("Minor melody over it")
    p("D natural minor is D E F G A Bb C. F is the minor third, and Bb and C are the dark sixth and seventh.")
    neck("D natural minor in Drop D", "D E F G A Bb C", "D", "F A", 0..5, tuning = Tuning.DROP_D)
    h("Modern sound")
    b(
        "Rests:: leave whole beats empty and let the drums answer.",
        "Less gain than you expect:: low chords turn to mud when there is too much distortion.",
        "Lower tunings:: heavier strings help, because loose strings go sharp when you pick hard."
    )
    p("Before other lessons, tune the string back up to E.")
    h("Listening")
    p("Tool and modern metal bands. Find the rests before you find the notes.")
    practice("65 BPM",
        "Tune down and check the octave with the open D string.",
        "Play D5, F5, G5 with one finger and mute the three high strings.",
        "Play the riff and count the silent beat 2 aloud.",
        "Write a riff that uses only two chords and at least two rests.")
    goal("One finger gives a clean chord, and the rests are as precise as the notes.")
}

private fun rock24() = lesson(24, "Progressive Metal and Odd Time Signatures") {
    h("Counting seven")
    p("In 7/8 a bar has seven eighth notes. Nobody feels seven equal beats. Players group them in twos and threes. Here the groups are 2 + 2 + 3: say one-two, one-two, one-two-three.")
    beats("7/8 as 2 + 2 + 3", "1 2 1 2 1 2 3", "1 3 5")
    beats("4/4 for comparison", "1 & 2 & 3 & 4 &", "1 3 5 7")
    p("Seven is just one eighth note less than 4/4. The next bar therefore seems to come too early, and that gives the riff its push.")
    chart("Progression", "E5 | G5 | A5 | E5")
    chords("Voicings", "E5" to "022xxx", "G5" to "355xxx", "A5" to "x022xx")
    h("A riff in seven")
    grid("Accents on the first note of each group", "E E G G A G E", "1 2 1 2 1 2 3",
        "A ....0..",
        "E 0033.30")
    grid("The same riff stretched to 4/4", "E E G G A G E E", "1 & 2 & 3 & 4 &",
        "A ....0...",
        "E 0033.300")
    neck("E natural minor", "E F# G A B C D", "E", "G B", 0..3)
    h("Making it musical")
    b(
        "Repeat:: the ear needs time to learn an odd bar.",
        "Contrast:: follow four bars of 7/8 with four bars of 4/4.",
        "Melody on top:: slow, long notes make a complicated rhythm easier to follow."
    )
    h("Listening")
    p("Dream Theater and Tool. Clap the groups, not every single note.")
    practice("Eighth note = 140",
        "Clap 2 + 2 + 3 while you speak the count.",
        "Play the riff on one muted string.",
        "Play it with the notes, eight times without stopping.",
        "Alternate four bars of 7/8 with four bars of 4/4.")
    goal("You can feel where bar 1 begins without counting aloud.")
}

private fun rock25() = lesson(25, "Melodic Metal and Twin-Guitar Harmonies") {
    chart("Progression", "Em | C | D | Em")
    h("Thirds in E minor")
    p("E natural minor is E F# G A B C D. A third above gives E-G, F#-A, G-B, A-C, B-D, C-E, D-F#.")
    tab("Lead 1", "E F# G A",
        "B|-5-7-8-10-|")
    tab("Lead 2, a third above", "G A B C",
        "e|-3-5-7-8-|")
    neck("E natural minor on the top strings", "E F# G A B C D", "E", "G B", 3..10)
    h("Sixths")
    p("If you put the harmony note an octave lower, the third becomes a sixth. Sixths are wider and warmer. For the melody E F# G A, the lower voice is G A B C.")
    tab("Lead 1 on B, sixths on D", "G+E A+F# B+G C+A",
        "B|-5-7-8-10-|",
        "G|----------|",
        "D|-5-7-9-10-|")
    h("Check against the bass")
    b(
        "Over Em:: G and B are safe long notes.",
        "Over C:: E and G. A long F# is tense, because it is the raised fourth.",
        "Over D:: F# and A. A long G wants to fall to F#."
    )
    p("When a harmony note fights with the chord, change the harmony note and keep the melody.")
    h("Listening")
    p("Iron Maiden and Judas Priest. Notice how the rhythm guitars and bass become simpler when the twin lead begins.")
    practice("70 BPM",
        "Record Lead 1 over the chords.",
        "Add Lead 2 and match the length of every note.",
        "Replace the thirds with sixths and compare.",
        "Write an eight-bar twin melody that ends on E and G.")
    goal("The harmony follows the chords, and both leads breathe in the same places.")
}

private fun rock26() = lesson(26, "Metal Solo Construction") {
    chart("Progression", "Am | F | E7 | Am")
    chords("Voicings", "Am" to "577555", "F" to "133211", "E7" to "020100")
    h("Three materials")
    b(
        "Melody:: a motif people can remember. Use it at the beginning and at the end.",
        "Arpeggios:: they show the harmony, especially when the chord changes.",
        "Speed:: short bursts that lead to a long note. One beat of fast notes is often enough."
    )
    neck("A natural minor", "A B C D E F G", "A", "C E", 5..8)
    neck("Over E7: A harmonic minor", "A B C D E F G#", "E", "G# B D", 4..7)
    h("A four-bar plan")
    tab("Bar 1: motif over Am", "A C B A E",
        "e|-5-8-7-5---|",
        "B|---------5-|")
    tab("Bar 2: arpeggio over F", "C F A F C",
        "e|-----5-----|",
        "B|---6---6---|",
        "G|-5-------5-|")
    tab("Bar 3: burst over E7", "B C D E F G#",
        "e|-----------4-|",
        "B|-------5-6---|",
        "G|-4-5-7-------|")
    tab("Bar 4: resolve and hold", "A",
        "e|-5-|")
    p("The last note of bar 3 is G# and the first of bar 4 is A. This half step is the strongest moment of the phrase. Place it exactly on the chord change.")
    h("Listening")
    p("Glenn Tipton and Marty Friedman. Mark where a solo is melody, where arpeggio and where speed.")
    practice("60 BPM",
        "Learn each bar on its own.",
        "Connect bars 3 and 4 and loop the G# to A.",
        "Play all four bars without a gap.",
        "Replace one bar at a time with your own idea.")
    goal("The solo makes sense without backing, and G# resolves to A on time.")
}

// ── Putting it all together ──────────────────────────────────────────────────

private fun rock27() = lesson(27, "Guitar Tone, Amplifiers and Effects") {
    h("The chain")
    p("Your hands come first, then the guitar, the pedals, the amplifier and the speaker. A change near the beginning affects everything after it.")
    b(
        "Clean:: every detail and every mistake can be heard.",
        "Crunch:: light distortion that reacts to how hard you pick. The home of classic rock.",
        "High gain:: long sustain and compression. Quiet noises become loud, so muting is essential."
    )
    h("Settings to start with")
    b(
        "Bass:: less than you think. The bass guitar has that range.",
        "Mids:: turn them up to be heard in a band. Low mids sound big alone and disappear in a mix.",
        "Treble and presence:: enough for clear attacks, but not harsh.",
        "Gain:: raise it until the riff sustains, then turn it back a little."
    )
    h("Effects")
    b(
        "Wah:: before distortion in most setups.",
        "Delay and reverb:: usually after distortion, so the repeats stay clear.",
        "Noise gate:: cleans the pauses at high gain, but does not replace muting."
    )
    h("A test phrase")
    chart("Harmony", "E5 | E5 | A5 | E5")
    tab("Chord, muted notes, melody", "E+B+E E E G A B",
        "G|-----------4-|",
        "D|-2-----5-7---|",
        "A|-2-----------|",
        "E|-0-0-0-------|")
    p("Our ears prefer the louder of two sounds. When you compare tones, first set them to the same loudness.")
    h("Listening")
    p("Brian May and Tony Iommi. Describe each tone with three words, such as warm, thick, sharp, dry or wide.")
    practice("70 BPM",
        "Record the phrase clean, with crunch and with high gain.",
        "Match the volume of the three recordings.",
        "In which one can you hear every note of the chord?",
        "Lower the gain on the third until the notes become clear again.")
    goal("You can say which setting serves the riff, and why.")
}

private fun rock28() = lesson(28, "Comparing Classic Rock, Hard Rock and Metal") {
    p("The three styles share chords and scales. The difference lies in rhythm, length of notes, tone and the way phrases are built.")
    chart("The same progression for all three", "E5 | G5 | A5 | E5")
    h("Classic rock: loose")
    p("Swing the eighths slightly, let chords ring, and leave small imperfections. Light crunch.")
    grid("Boogie with a sixth", "E+B E+B E+C# E+C# E+B E+B E+C# E+C#", "1 & 2 & 3 & 4 &",
        "A 22442244",
        "E 00000000")
    h("Hard rock: straight and strong")
    p("Even eighths, big accents, and clear space for the snare on 2 and 4. More gain, but still open.")
    grid("Accents and rests", "E+B+E E+B+E E E G+D+G A+E+A",
        "1 & 2 & 3 & 4 &",
        "D 2..2..57",
        "A 2..2..57",
        "E 0..00035")
    h("Metal: tight")
    p("Palm-muted, precise and dark. High gain, with silence between the notes.")
    grid("Gallop with a minor ending", "E E E E E E G F# E",
        "1 e & a 2 e & a 3 e & a 4 e & a",
        "E 0.000.003.2.0...")
    h("Scales")
    neck("E natural minor, which includes the minor pentatonic", "E F# G A B C D", "E", "G B", 0..3)
    b(
        "Classic rock:: minor and major pentatonic, blues bends",
        "Hard rock:: minor pentatonic with some natural minor",
        "Metal:: natural minor, Phrygian and harmonic minor"
    )
    p("These are tendencies, not rules. Many bands belong to more than one style.")
    h("Listening")
    p("Led Zeppelin, AC/DC and Judas Priest. Compare the drums as well as the guitars.")
    practice("80 BPM for all three",
        "Play the progression in each style for four bars.",
        "Join the three versions without stopping.",
        "Solo over each with the same three notes and change only the phrasing.",
        "Record everything and ask someone to name the styles.")
    goal("The three versions are easy to tell apart although the chords are the same.")
}

private fun rock29() = lesson(29, "Songwriting, Riff Development and Arrangement") {
    h("A whole song from one motif")
    chart("Harmony", "Em | C | G | D")
    chords("Voicings", "Em" to "022000", "C" to "x32010", "G" to "320003", "D" to "xx0232")
    tab("The motif", "E G A",
        "A|-----0-|",
        "E|-0-3---|")
    h("Four sections")
    b(
        "Intro:: the motif alone, with one guitar",
        "Verse:: the motif muted and quiet, with space for the voice",
        "Chorus:: open chords. The motif becomes a melody on top",
        "Bridge:: the motif starting on another note, or at half speed"
    )
    tab("For the chorus: the motif in a high register", "E G A B",
        "e|-0-3-5-7-|")
    tab("For the bridge: the same shape from A", "A C D",
        "D|-----0-|",
        "A|-0-3---|")
    neck("E natural minor", "E F# G A B C D", "E", "G B", 0..5)
    h("Arrangement")
    b(
        "One idea at a time:: if the voice is busy, the guitar should be simple.",
        "Different registers:: two guitars playing the same thing in the same place sound like one.",
        "Contrast:: a loud chorus needs a quieter verse before it.",
        "Silence:: stopping for one beat before the chorus makes it seem louder."
    )
    p("Test a riff with the smallest arrangement first. If it works on one unplugged guitar, it will work with a band.")
    h("Listening")
    p("Boston and Black Sabbath. Write down the order of the sections and what each guitar does in them.")
    practice("80 BPM",
        "Write the motif in four versions, one for each section.",
        "Record the intro and verse. Then add the chorus.",
        "Add a second guitar only in the chorus.",
        "Remove one part that nobody would miss.")
    goal("A rough recording with four sections that clearly belong to the same song.")
}

private fun rock30() = lesson(30, "Final Improvisation and Composition Workshop") {
    h("The material")
    chart("Progression", "Am | F | G | E7")
    chords("Voicings", "Am" to "577555", "F" to "133211", "G" to "355433", "E7" to "020100")
    p("Use A natural minor over the first three chords and A harmonic minor over E7. G natural belongs to the G chord and G# to E7, and they are only one bar apart. Handle that change with care.")
    neck("A natural minor", "A B C D E F G", "A", "C E", 5..8)
    neck("A harmonic minor over E7", "A B C D E F G#", "E", "G# B D", 4..7)
    tab("A guide line: one note per chord, then home", "C C B G# A",
        "    Am  F   G   E7  Am",
        "G|-5-|-5-|-4-|-1-|-2-|")
    h("Three arrangements")
    b(
        "Classic rock:: ringing chords, a loose groove, and a pentatonic solo with bends",
        "Hard rock:: power chords with accents, a riff with an A pedal, and a solo that builds up",
        "Metal:: palm mutes and gallops, a twin melody, and harmonic minor over E7"
    )
    h("Endings")
    p("Decide how each version ends before you record. You can stop together on one chord, slow down, or repeat the last bar three times. A fade-out is not an ending you can play.")
    practice("80 BPM, then your choice for each version",
        "Record a rhythm guitar for each of the three styles.",
        "Improvise three solos over each. Keep the best one.",
        "Play the guide line somewhere in every solo.",
        "Record the final versions with their endings.")
    goal("Three short, finished recordings of the same progression in three styles.")
}

private fun rockAssessment() = lesson(null, "Final Assessment") {
    p("Create an original piece of 60 to 90 seconds in each of the three styles. Use the same motif in all of them, so that the differences come from the style.")
    h("Listen for")
    b(
        "Timing:: do riffs and drums or metronome agree?",
        "Muting:: is it silent where it should be?",
        "Intonation:: do the bends reach their notes?",
        "Melody:: is the motif developed, or only repeated?",
        "Harmony:: do the phrases end on chord tones, and does G# resolve?",
        "Contrast:: could a listener name the three styles?"
    )
    p("Speed is not on the list. A slow, clean and well-shaped performance passes.")
    h("Two ways to practice")
    b(
        "Rhythm day:: riffs, muting, gallops, tone",
        "Lead day:: scales over chords, bends, phrasing, solos"
    )
}
