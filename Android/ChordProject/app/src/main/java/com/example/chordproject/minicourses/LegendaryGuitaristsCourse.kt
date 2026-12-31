package com.example.chordproject.minicourses

fun legendaryGuitaristsCourse() = MiniCourse(
    id = "legendary_guitarists",
    title = "Legendary Guitarists",
    subtitle = "30 lessons: style and technique of ten rock and metal players",
    intro = "Ten players, three lessons each: style and vocabulary, technique workshop, improvisation lab. " +
        "The aim is to learn musical ideas you can use in your own playing, not to copy solos. " +
        "All TABs are short original exercises. Song titles are listening references only, tone settings are " +
        "starting points and not descriptions of exact historical equipment, and the artists do not endorse this course. " +
        "TABs show the order of notes, not exact durations. Standard tuning. Stop if anything hurts.",
    sections = listOf(
        hendrix(), schenker(), walsh(), blackmore(), frusciante(),
        page(), clapton(), frehley(), downing(), tipton(),
        CourseSection("Final Workshop", listOf(finalWorkshop()))
    )
)

/** Three lessons with the same outline; everything specific to the player is passed in. */
internal fun artist(
    part: Int,
    name: String,
    style: LessonBuilder.() -> Unit,
    technique: LessonBuilder.() -> Unit,
    lab: LessonBuilder.() -> Unit
): CourseSection {
    val first = (part - 1) * 3 + 1
    return CourseSection("Part $part: $name", listOf(
        lesson(first, "$name: Style and Vocabulary", style),
        lesson(first + 1, "$name: Technique Workshop", technique),
        lesson(first + 2, "$name: Improvisation Lab", lab)
    ))
}

private fun hendrix() = artist(1, "Jimi Hendrix",
    style = {
        h("Core style")
        p("Blues and psychedelic rock in which rhythm and lead are one part. A chord is held for a moment, decorated with hammer-ons, answered by a short fill, and then returns.")
        h("Scales and harmony")
        b(
            "E minor pentatonic:: E G A B D. The base for riffs and fills.",
            "E major pentatonic:: E F# G# B C#. Sweeter, good for chord decoration.",
            "E blues:: minor pentatonic plus Bb, which wants to move to A or B.",
            "E Mixolydian:: E F# G# A B C# D. Matches E7 exactly."
        )
        neck("E minor pentatonic over E7#9", "E G A B D", "E", "B D G", 12..15)
        p("E7#9 has both G# and a high G (written F## in strict spelling). It contains the major third and the sound of the minor third at the same time. That is why the minor pentatonic fits over it so well. Over A7 aim for C#, and over B7 for D#; the scale alone does not contain them.")
        h("Practice progression")
        chart("One bar per chord, 4/4. The last bar is split", "E7#9 | A7 | E7#9 | B7 A7")
        chords("Voicings", "E7#9" to "x7678x", "A7" to "5x56xx", "B7" to "x21202")
        h("Listening")
        b("Little Wing", "Purple Haze", "Red House")
        p("Listen for chord fragments answered by melodic fills, wide bends, and phrases that begin in unexpected places in the bar.")
        practice("60 BPM",
            "Play the progression with one strum per bar and name the third of each chord.",
            "Find every E in the scale diagram.",
            "Choose one of the songs and write down one place where a fill answers a chord.")
        goal("You can explain why G natural works over E7#9.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Thumb over the neck (optional):: fret the low E string with the thumb so the other fingers are free. Drill: hold only the root of an F chord with the thumb and hammer notes above it. Use a normal barre if your hand is small or it feels tight.",
            "Hammer-ons inside chords:: hold the shape and add one finger. See the first drill.",
            "Muted strums:: rest the fretting hand on the strings and strum sixteenths. You should hear a click, not a note.",
            "Unison bends:: bend one string until it matches the note on the next. When it is in tune, the wavering sound stops.",
            "Controlled feedback:: at higher volume, a held note near the amplifier may start to sing. Change your distance and angle to control it. Protect your ears. With a clean or quiet setup, use long vibrato instead."
        )
        tab("Original exercise in E", "G A G E D E",
            "B|--8h10--8----------|",
            "G|-----------9--7h9--|")
        tab("Drill: hammer-on inside an E chord at fret 9", "D+G# E E+G#",
            "B|-9-----9-|",
            "G|-7h9---9-|")
        tab("Combine: chord hammer-on, then a unison bend", "D+G# E A+B B",
            "B|-9-----12----|",
            "G|-7h9---14b16-|")
        h("Tone starting point")
        p("Medium gain or fuzz, wah, and optionally a Uni-Vibe type of effect. Turn the guitar's volume down to clean up. Practice the drills clean as well, because fuzz hides uneven hammer-ons.")
        practice("Start at 60 BPM",
            "Play the main exercise one note per beat, then as eighth notes.",
            "Play B on B-string fret 12 alone, then match it with the bend on the G string.",
            "Loop the hardest two notes, not the whole line.",
            "Raise the tempo by 5 BPM only after three clean repetitions.")
        goal("The hammer-on is as loud as the picked note and the unison bend stops wavering.")
    },
    lab = {
        h("The challenge")
        p("Alternate an E chord fragment with a two-beat fill and keep the groove going. The listener should feel the beat even while you play the fill.")
        chart("Progression", "E7#9 | A7 | E7#9 | B7 A7")
        tab("A two-beat fill to try after the chord", "G A G E",
            "B|-8h10-8---|",
            "G|--------9-|")
        practice("60, 80 or 100 BPM. Record the chords first",
            "Chorus 1: chord on beats 1 and 2, silence on 3 and 4. Tap your foot through the silence.",
            "Chorus 2: fill beats 3 and 4 using only E, G and A.",
            "Chorus 3: develop one motif with hammer-ons and one unison bend.",
            "Record two choruses, one mainly rhythm and one mainly melody.",
            "Listen for timing after each fill, and choose one thing to improve.")
        goal("The chord after each fill arrives exactly on time.")
    })

private fun schenker() = artist(2, "Michael Schenker",
    style = {
        h("Core style")
        p("Melodic hard rock with lead lines that sound sung. Themes are clear, bends are exact, and fast runs lead somewhere.")
        h("Scales and harmony")
        b(
            "A minor pentatonic:: A C D E G",
            "A natural minor:: A B C D E F G. Fits Am, F and G completely.",
            "A Dorian:: has F# instead of F. Use it over Am-D progressions, not over an F chord.",
            "Triad arpeggios:: Am (A C E), F (F A C), G (G B D)"
        )
        neck("A natural minor", "A B C D E F G", "A", "C E", 5..8)
        p("The scale fits all three chords, but its notes change meaning. B is a passing note over Am and the third of G. F is tense over Am and the root of F. Land on A, C or E over Am; A or C over F; B or D over G.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "Am | F | G | Am")
        chords("Voicings", "Am" to "577555", "F" to "133211", "G" to "355433")
        h("Listening")
        b("Rock Bottom", "Doctor Doctor", "Into the Arena")
        p("Listen for long melodic themes, precise bends and fast connecting runs.")
        practice("60 BPM",
            "Play one long note per chord: C, C, B, C.",
            "Play it again with A, A, D, A and compare.",
            "Hum a melody over the chords before you find it on the guitar.")
        goal("You can choose a chord tone for each chord without stopping the melody.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Controlled wide vibrato:: play D on G-string fret 7 and move it in even waves for four beats. Every wave returns to the same pitch.",
            "Alternate picking:: down-up without a break on one note, then across two strings.",
            "Legato:: pick once per string and let hammer-ons and pull-offs do the rest.",
            "Melodic sequencing:: repeat a small pattern from the next scale note. See the second TAB.",
            "Position shifts:: slide on one finger into the new position and land in time."
        )
        tab("Original exercise in A", "A C D C A G",
            "B|--10--13b15--13--10-----|",
            "G|--------------------12--|")
        tab("Drill: a descending sequence", "G E D E D C",
            "B|-8-5---5-----|",
            "G|-----7---7-5-|")
        tab("Combine: legato, a shift and a bend", "E G A C D",
            "B|-5h8/10-13b15-|")
        h("Tone starting point")
        p("British-style overdrive with strong mids. A wah pedal left in one position is optional and gives a vocal, nasal tone. Practice clean too.")
        practice("Start at 60 BPM",
            "Check the bend from C: D must match B-string fret 15.",
            "Play the sequence with strict alternate picking, then with pull-offs.",
            "Loop only the slide from fret 8 to fret 10.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Bends are in tune and position shifts do not disturb the rhythm.")
    },
    lab = {
        h("The challenge")
        p("Compose a four-note motif and develop it over the progression, landing on chord tones.")
        chart("Progression", "Am | F | G | Am")
        tab("Example motif over Am, ending on E", "A C D E",
            "B|-------5-|",
            "G|---5-7---|",
            "D|-7-------|")
        p("To fit G, keep the rhythm and the rising shape but end on D or B. The listener hears the same idea with a new ending.")
        practice("60, 80 or 100 BPM",
            "Play a chorus with your four notes only.",
            "Change the last note for each chord.",
            "Add one bend and one fast connecting run in the last bar.",
            "Record a calm chorus and an energetic one.",
            "Check the bends against fretted notes, and choose one improvement.")
        goal("The motif is easy to recognize in all four bars.")
    })

private fun walsh() = artist(3, "Joe Walsh",
    style = {
        h("Core style")
        p("Blues-rock groove, slide guitar and phrases that sound like conversation. The spaces are as important as the notes.")
        h("Scales and harmony")
        b(
            "A major pentatonic:: A B C# E F#",
            "A minor pentatonic:: A C D E G",
            "A Mixolydian:: A B C# D E F# G",
            "Chord tones:: C# and G over A7, F# and C over D7, G# and D over E7"
        )
        neck("A major pentatonic", "A B C# E F#", "A", "C# E", 9..12)
        p("Over A7 the major pentatonic sounds friendly and C natural adds grit. Over D7, use C natural instead of holding C#, because C is the seventh of that chord.")
        h("Practice progression")
        chart("One bar per chord, 4/4. The last bar is split", "A7 | D7 | A7 | E7 D7")
        chords("Voicings", "A7" to "5x56xx", "D7" to "x5453x", "E7" to "x7675x")
        h("Listening")
        b("Rocky Mountain Way", "Funk #49", "Life's Been Good")
        p("Listen for rhythmic space, syncopation and how well in tune the slide is.")
        practice("60 BPM",
            "Clap a rhythm with one full beat of silence in every bar.",
            "Play that rhythm on A7 only.",
            "Take it through the progression.")
        goal("Your rhythm part has a gap you can point to.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Slide in standard tuning:: touch the string without pressing it to the fret. The slide must be directly above the metal fret, not behind it. Drill: slide to fret 12 and compare with the harmonic there.",
            "Muting behind the slide:: rest the fingers behind the slide lightly on the strings. The picking hand mutes the strings you do not use.",
            "Double-stops:: the D, G and B strings form a major triad at every fret. Two of them are enough.",
            "Staccato riffs:: release each note as soon as it has sounded.",
            "Call and response:: a riff asks and the slide answers."
        )
        tab("Original exercise in A. / is a slide", "A B A F# E",
            "B|--10/12--10----------|",
            "G|------------11--9----|")
        tab("Drill: double-stops with the slide on A, D and A", "A+C# D+F# A+C#",
            "B|-2---7---2-|",
            "G|-2---7---2-|")
        tab("Combine: short riff, slide answer", "A G A A B A",
            "B|-------10/12-10-|",
            "D|-7-5-7----------|")
        h("Tone starting point")
        p("Moderate overdrive, with an optional compressor or talk box. Your touch matters more than the effect. Slide practice with a clean tone shows every tuning problem.")
        practice("Start at 60 BPM",
            "Without a slide, play the main exercise with a finger slide.",
            "With a slide, hold each target note for two beats and correct the pitch slowly.",
            "Play the riff with clear silence between its notes.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Slide notes arrive in tune, and unused strings are silent.")
    },
    lab = {
        h("The challenge")
        p("Play a short syncopated riff, answer it with a slide phrase, and leave one full beat of silence.")
        chart("Progression", "A7 | D7 | A7 | E7 D7")
        beats("A rhythm to try: riff on 1, & of 2, 3. Silence on 4", "1 & 2 & 3 & 4 &", "1 4 5")
        practice("60, 80 or 100 BPM",
            "Play a chorus with A, C# and E only.",
            "Riff for one bar, slide answer for the next.",
            "Over D7, end the answer on F# or C.",
            "Record a rhythm chorus and a melody chorus.",
            "Listen for the silent beat. Was it really silent?")
        goal("The answer sounds like a reaction to the riff.")
    })

private fun blackmore() = artist(4, "Ritchie Blackmore",
    style = {
        h("Core style")
        p("Hard rock with blues roots and melodies influenced by classical music. Expect driving riffs, repeated patterns and strong resolutions.")
        h("Scales and harmony")
        b(
            "A minor pentatonic:: A C D E G",
            "A natural minor:: A B C D E F G",
            "A harmonic minor:: A B C D E F G#. Use it over E7.",
            "Triads:: Am, G, F and E outline the progression clearly"
        )
        neck("A harmonic minor over E7", "A B C D E F G#", "E", "G# B D", 4..7)
        p("E7 contains G#, a half step below A. Over the G chord play G natural, because G# would clash with the root. The change from G to G# is what gives this progression its drama.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "Am | G | F | E7")
        chords("Voicings", "Am" to "577555", "G" to "355433", "F" to "133211", "E7" to "020100")
        h("Listening")
        b("Highway Star", "Burn", "Stargazer")
        p("Listen for repeated rhythmic motifs, pedal notes, and the moment when the dominant chord resolves home.")
        practice("60 BPM",
            "Play one note per chord: A, G, F, E. Then C, B, A, G#.",
            "Loop E7 to Am and resolve G# to A in as many places as you can find.",
            "Compare G and G# over E7.")
        goal("You know exactly when to change G to G#.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Alternate picking:: keep the same down-up motion even when a finger moves.",
            "Pull-offs:: pluck the string slightly sideways as the finger leaves it.",
            "Pedal-point patterns:: return to one note between moving notes. A is the pedal in the first TAB.",
            "Fourth-based riffs:: two neighboring strings at the same fret, such as D and G.",
            "Precise bends:: check the target with a fretted note first."
        )
        tab("Original exercise in A", "A C A B A C A B",
            "e|--5-8-5-7-5-8-5-7--|")
        tab("Drill: pull-offs", "C A B A",
            "e|-8p5-7p5-|")
        tab("Drill: a riff in fourths", "E+A G+C A+D G+C",
            "G|-2-5-7-5-|",
            "D|-2-5-7-5-|")
        tab("Combine: pedal pattern with a harmonic minor ending", "A C A B A G# A",
            "e|-5-8-5-7-5-4-5-|")
        h("Tone starting point")
        p("Bright British crunch with moderate gain, and optionally a treble booster. Keep the gain low enough to hear each pick stroke.")
        practice("Start at 60 BPM",
            "Play the pedal pattern with all notes picked, then with pull-offs.",
            "Accent the moving notes C and B, not the pedal.",
            "Play the fourths with a tight, short sound.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The moving line can be heard above the pedal.")
    },
    lab = {
        h("The challenge")
        p("Sequence a motif over Am, then resolve G# to A when E7 moves back to Am.")
        chart("Progression", "Am | G | F | E7")
        tab("An ending for bar 4", "E D B G# A",
            "    E7        Am",
            "e|---------4-5-|",
            "B|-5---3-0-----|")
        practice("60, 80 or 100 BPM",
            "Play a chorus with three notes: A, B and C.",
            "Move the motif down one scale step for each new chord.",
            "In bar 4 use G# and resolve it on beat 1 of the next chorus.",
            "Record one chorus of riffs and one of melody.",
            "Check that no G# appears over the G chord.")
        goal("The return to Am sounds inevitable.")
    })

private fun frusciante() = artist(5, "John Frusciante",
    style = {
        h("Core style")
        p("Funk-rock rhythm, few but well-chosen lead notes, and strong dynamics. The guitar leaves space for bass and drums.")
        h("Scales and harmony")
        b(
            "E minor pentatonic:: E G A B D",
            "E Dorian:: E F# G A B C# D. Fits both Em7 and A7, because C# is the third of A7.",
            "Triads:: Em (E G B), A (A C# E) and their inversions"
        )
        neck("E Dorian over A7", "E F# G A B C# D", "A", "C# E G", 7..10)
        p("When Em7 changes to A7, D falls to C# and the other notes can stay. One small move is enough to show the new chord.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "Em7 | A7 | Em7 | A7")
        chords("Voicings", "Em7" to "x7978x", "A7" to "5x565x")
        h("Listening")
        b("Under the Bridge", "Can't Stop", "Scar Tissue")
        p("Listen for muted sixteenth notes, small chord voicings and melodies that hold back.")
        practice("60 BPM",
            "Play only the note D over Em7 and C# over A7.",
            "Find an Em and an A triad on the top three strings, near fret 7.",
            "Play both chords as quietly as you can, then loudly, at the same tempo.")
        goal("You can show the chord change by moving one note.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Left-hand muting:: lift the fingers slightly but keep them on the strings. The strum becomes a click.",
            "Continuous strumming:: the hand moves down-up in sixteenths all the time, even when it misses the strings.",
            "Triad embellishments:: hold a triad and add or remove one note.",
            "Slides:: slide into a melody note from two or three frets below.",
            "Dynamic control:: play one bar soft and one bar loud without changing the tempo."
        )
        tab("Original exercise in E. x = muted", "G+B G+B G+C# G+B",
            "e|--7-x-7-x--9-x-7-x--|",
            "B|--8-x-8-x--8-x-8-x--|")
        p("G and B belong to Em. Raising B to C# gives G and C#, two notes of A7. So this small movement already outlines both chords.")
        tab("Drill: embellish the triad", "G+B C# B",
            "e|-7h9-7-|",
            "B|-8-----|")
        tab("Combine: muted strum, embellishment, slide", "G+B G+B C# E G",
            "e|-7-x-7h9-x-------|",
            "B|-8-x-8---x-5/8---|")
        h("Tone starting point")
        p("Clean or just at the edge of breakup, with optional light chorus and compression. This style is good clean practice, because nothing hides the rhythm.")
        practice("Start at 60 BPM",
            "Strum only muted sixteenths for one minute.",
            "Let one chord sound on beat 1 and keep the hand moving.",
            "Move the sounding chord to a different sixteenth in every bar.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The hand never stops, and only the chosen strums sound.")
    },
    lab = {
        h("The challenge")
        p("Keep the sixteenth-note motion going while only selected accents sound. Then answer with a sparse melody.")
        chart("Progression", "Em7 | A7 | Em7 | A7")
        beats("One beat pattern in sixteenths: accent 1 and the a", "1 e & a", "1 4")
        tab("A sparse answer: four notes over two bars", "B D C# A",
            "    Em7   A7",
            "B|-----------10-|",
            "G|-4---7---6----|")
        practice("60, 80 or 100 BPM",
            "Two bars of muted rhythm with two accents per bar.",
            "Two bars of melody with no more than four notes.",
            "Move D to C# when A7 arrives.",
            "Record a rhythm chorus and a melody chorus.",
            "Listen back. Which note could you remove?")
        goal("The groove is still felt while the melody rests.")
    })

private fun page() = artist(6, "Jimmy Page",
    style = {
        h("Core style")
        p("Blues-rock riffs, layers of different guitars, and dramatic phrasing. The playing can sound loose, but the parts are carefully arranged.")
        h("Scales and harmony")
        b(
            "E minor pentatonic:: E G A B D",
            "E blues:: adds Bb between A and B",
            "E major pentatonic:: E F# G# B C#. A brighter contrast.",
            "Modal riffs:: a riff over an E drone can borrow F# or C# (Dorian) or G# and D (Mixolydian)"
        )
        neck("E minor pentatonic", "E G A B D", "E", "G B", 7..10)
        p("Power chords have no third, so they do not say major or minor. Your melody decides: G makes E5 sound minor and G# makes it sound major. Over G5 the notes G, B and D are strong, and over A5, A and E.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "E5 | G5 | A5 | E5")
        chords("Voicings", "E5" to "022xxx", "G5" to "355xxx", "A5" to "x022xx")
        h("Listening")
        b("Whole Lotta Love", "Since I've Been Loving You", "Achilles Last Stand")
        p("Listen for how a riff develops, phrasing that sounds free but is intentional, and guitar layers that contrast.")
        practice("60 BPM",
            "Play the progression and add G over E5. Then try G#.",
            "Count how many guitar parts you can hear in one of the songs.",
            "Write down what each part does: riff, chord, melody or color.")
        goal("You can make E5 sound major or minor with a single added note.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Pull-offs:: see the open-string drill below.",
            "Rakes:: drag the pick over muted strings into the target note.",
            "Bends:: bend A on the G string up to B, then check with fret 4.",
            "Syncopated riffs:: leave beat 1 of the second bar empty and enter on the &.",
            "Open-string drones:: let the low E or the D string ring under a moving line.",
            "Double-tracking:: record the same part twice, played separately, and pan left and right. Small differences make it wide."
        )
        tab("Original exercise in E", "D E D B A E",
            "G|--7h9--7------------|",
            "D|---------9--7-------|",
            "A|--------------7-----|")
        tab("Drill: pull-offs to open strings", "D B A G",
            "B|-3p0-----|",
            "G|-----2p0-|")
        tab("Drill: bend and check", "A B B",
            "G|-2b4---4-|")
        tab("Combine: riff, then a pull-off answer", "E G A B D B A",
            "B|---------3p0---|",
            "G|-------------2-|",
            "A|-----0-2-------|",
            "E|-0-3-----------|")
        h("Tone starting point")
        p("Moderate British crunch. Use the guitar's volume control to move between clean and dirty, and add delay if you like. Practice clean first.")
        practice("Start at 60 BPM",
            "Play the main exercise evenly and then with a lazy, late feel. Keep your foot steady.",
            "Play the riff alone for eight bars, always the same.",
            "Record the riff twice and listen in stereo.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Two recorded takes of the riff fit together.")
    },
    lab = {
        h("The challenge")
        p("Record a riff and improvise a contrasting answer. If the riff is low and short, make the answer high and long. Vary dynamics too.")
        chart("Progression", "E5 | G5 | A5 | E5")
        tab("A long answer, starting high", "E D B",
            "B|-5---3-0-|")
        practice("60, 80 or 100 BPM",
            "Play a chorus using only the riff notes E, G and A.",
            "Record two bars of riff and leave two bars empty. Repeat.",
            "Fill the empty bars with long notes, bends and a rake.",
            "Record a chorus that starts quietly and ends loudly.",
            "Check whether the riff and the answer are really different.")
        goal("The answer contrasts with the riff in range, length or volume.")
    })

private fun clapton() = artist(7, "Eric Clapton",
    style = {
        h("Core style")
        p("Expressive electric blues that tells a story with few notes. Phrases breathe like a singer's.")
        h("Scales and harmony")
        b(
            "A minor pentatonic:: A C D E G",
            "A major pentatonic:: A B C# E F#",
            "A blues:: minor pentatonic plus Eb",
            "Chord tones:: C# over A7, F# over D7, G# over E7"
        )
        neck("A minor pentatonic with the major third C# added", "A C C# D E G", "A", "C# E G", 5..8)
        p("C over A7 is tense and C# is settled. Moving from one to the other is a complete little story. Over D7, stay on C, which is its seventh.")
        h("Practice progression")
        chart("One bar per chord, 4/4. The last bar is split", "A7 | D7 | A7 | E7 D7")
        chords("Voicings", "A7" to "5x56xx", "D7" to "x5453x", "E7" to "x7675x")
        h("Listening")
        b("Crossroads", "Badge", "Old Love")
        p("Listen for accurate bends, the contrast between major and minor, and the pauses between phrases.")
        practice("60 BPM",
            "Sing a short phrase, breathe, and sing an answer.",
            "Play the same phrases and pause wherever you breathed.",
            "Mark where C and C# fit in the progression.")
        goal("You can hear the difference between ending on C and ending on C#.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Targeted bends:: decide the pitch before you bend. Drill: the first extra TAB.",
            "Finger vibrato:: hold the note and move it with a relaxed hand. Start the vibrato after the note has settled.",
            "Call and response:: one bar asks and the next answers.",
            "Repeated motifs:: play the same three notes in three different rhythms.",
            "Major-third resolution:: hammer from C to C# over A7."
        )
        tab("Original exercise in A", "G A G E D C#",
            "B|--8b10--8--5--------|",
            "G|-------------7--6---|")
        tab("Drill: bend, then check the pitch", "G A A",
            "B|-8b10---10-|")
        tab("Drill: minor to major third", "C C# A",
            "G|-5h6---|",
            "D|-----7-|")
        tab("Combine: bend and major-third resolution", "G A G E C C#",
            "B|-8b10-8-5------|",
            "G|-----------5h6-|")
        h("Tone starting point")
        p("Warm overdrive, with the neck pickup and the tone control rolled back if you like. Play clean as well to check your vibrato.")
        practice("Start at 60 BPM",
            "Bend to A ten times and check each one.",
            "Hold A for four beats: two still, two with vibrato.",
            "Play the main exercise and let C# ring over A7.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Every bend reaches its target and C# sounds like an arrival.")
    },
    lab = {
        h("The challenge")
        p("Alternate minor and major pentatonic phrases over A7, and resolve C to C# on purpose.")
        chart("Progression", "A7 | D7 | A7 | E7 D7")
        tab("Minor phrase", "E D C A",
            "B|-5-------|",
            "G|---7-5---|",
            "D|-------7-|")
        tab("Major answer", "E F# E C# A",
            "B|-5-7-5-----|",
            "G|-------6---|",
            "D|---------7-|")
        practice("60, 80 or 100 BPM",
            "Play a chorus with A, C and E only.",
            "Bar 1 minor, bar 3 major. Use C over D7 in bar 2.",
            "Repeat one three-note motif through the whole chorus.",
            "Record a sparse chorus and a busier one.",
            "Listen for phrases that never breathe, and shorten one.")
        goal("The change from minor to major sounds planned.")
    })

private fun frehley() = artist(8, "Ace Frehley",
    style = {
        h("Core style")
        p("Hard rock lead guitar built on hooks. The solos are short, direct and easy to sing back.")
        h("Scales and harmony")
        b(
            "A minor pentatonic:: A C D E G",
            "A blues:: adds Eb",
            "A natural minor:: A B C D E F G",
            "Power chords:: root and fifth only, so the scale has plenty of freedom"
        )
        neck("A minor pentatonic", "A C D E G", "A", "C E", 5..8)
        p("The scale fits all the chords here, but strong endings differ: A or E over A5, G or D over G5, D or A over D5.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "A5 | G5 | D5 | A5")
        chords("Voicings", "A5" to "577xxx", "G5" to "355xxx", "D5" to "x577xx")
        h("Listening")
        b("Shock Me", "Detroit Rock City", "Cold Gin")
        p("Listen for short memorable hooks, repeated bends and confident rhythm.")
        practice("60 BPM",
            "Listen to one solo and sing back the phrase you remember best.",
            "Tap its rhythm without the notes.",
            "Use a similar energy, but your own notes, in the diagram above.")
        goal("You can say what makes one phrase easy to remember.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Unison bends:: hold E on the B string and bend D on the G string up to it.",
            "Pentatonic pull-offs:: high e string, fret 8 to 5. Keep the index finger down.",
            "Repeated licks:: loop three notes against the beat, so the accent moves.",
            "Slides:: slide into the first note of a phrase from below.",
            "Strong vibrato:: wide and even, on the last note of the phrase."
        )
        tab("Original exercise in A", "G A G A E D",
            "B|--8b10--8b10--5-----|",
            "G|----------------7---|")
        tab("Drill: unison bend on E", "D+E E",
            "B|-5---|",
            "G|-7b9-|")
        tab("Drill: repeating three-note lick", "C A G C A G",
            "e|-8p5---8p5---|",
            "B|-----8-----8-|")
        tab("Combine: pull-off lick into a unison bend", "C A G C A D+E E",
            "e|-8p5---8p5------|",
            "B|-----8-----5----|",
            "G|-----------7b9--|")
        h("Tone starting point")
        p("Bridge humbucker, classic rock crunch and an optional short delay. Turn the gain down to check that both strings of a unison bend sound.")
        practice("Start at 60 BPM",
            "Play the two bends in the main exercise so that they sound identical.",
            "Loop the three-note lick as eighth notes and tap the beat.",
            "Then play it as triplets and hear how the accent changes.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The repeated lick stays in time for four bars.")
    },
    lab = {
        h("The challenge")
        p("Create a two-bar hook and repeat it with a changed ending. Do not add more notes.")
        chart("Progression", "A5 | G5 | D5 | A5")
        tab("Hook with ending 1, on D", "C A G D",
            "e|-8-5-----|",
            "B|-----8-3-|")
        tab("Ending 2, on A", "C A G A",
            "e|-8-5---5-|",
            "B|-----8---|")
        practice("60, 80 or 100 BPM",
            "Write a hook with three or four different notes.",
            "Play it over bars 1-2, and with a new ending over bars 3-4.",
            "Add a unison bend or strong vibrato to the last note.",
            "Record a rhythm chorus and a lead chorus.",
            "Play the recording to someone. Can they hum the hook?")
        goal("The hook can be sung after one hearing.")
    })

private fun downing() = artist(9, "K.K. Downing",
    style = {
        h("Core style")
        p("Aggressive heavy metal rhythm and lead playing full of texture: sharp attacks, dramatic pitch effects and contrast with a second guitar.")
        h("Scales and harmony")
        b(
            "E natural minor:: E F# G A B C D",
            "E minor pentatonic:: E G A B D",
            "E Phrygian:: E F G A B C D. Has F instead of F#."
        )
        neck("E Phrygian over E5", "E F G A B C D", "E", "B", 0..3)
        p("The F5 chord in this progression contains F natural, so the Phrygian sound fits. F is a half step above E, which makes it dark and tense. Over a progression with F# in the harmony, use natural minor instead.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "E5 | F5 | G5 | E5")
        chords("Voicings", "E5" to "022xxx", "F5" to "133xxx", "G5" to "355xxx")
        h("Listening")
        b("Victim of Changes", "The Sentinel", "Painkiller")
        p("Listen for aggressive articulation, dramatic pitch effects and two guitars that do different things.")
        practice("60 BPM",
            "Play E, F, G, F, E slowly over a low E.",
            "Replace F with F# and compare the mood.",
            "In one of the songs, try to separate the left and right guitars.")
        goal("You can explain why F, and not F#, fits this progression.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Palm muting:: the hand rests exactly at the bridge. Too far forward and the pitch disappears.",
            "Alternate picking:: small motions from the wrist. Drill: the second TAB.",
            "Pinch harmonics:: let the side of the thumb touch the string just after the pick. Move the picking hand to find the points that squeal. More gain helps.",
            "Tremolo arm:: lower a held note slowly and return in tune. Without an arm, use a slow bend and release or a slide down the neck.",
            "String noise:: mute with both hands. The picking palm covers low strings, and the fretting fingers cover high ones."
        )
        tab("Original exercise in E. Palm-mute the low E notes", "E E E B C B E F",
            "A|--------2-3-2-------|",
            "E|--0-0-0-------0-1---|")
        tab("Drill: alternate picking on one string", "E F G F E",
            "E|-0-1-3-1-0-|")
        tab("Combine: muted pedal, then a sustained note with vibrato", "E E E E B",
            "D|---------9~~~-|",
            "E|-0-0-0-0------|")
        h("Tone starting point")
        p("High-gain British-style tone with controlled bass and a noise gate if needed. Use less gain than you think. Practice unplugged or clean to check the picking.")
        practice("Start at 60 BPM",
            "Play the low E in eighths, muted, for one minute.",
            "Play the main exercise and make the A-string notes louder.",
            "Look for one strong pinch harmonic on G-string fret 5.",
            "Stop completely after each phrase. Is there noise?",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Muted notes are tight, and the silence between phrases is clean.")
    },
    lab = {
        h("The challenge")
        p("Play the low E pedal with tight muting, then contrast it with a sustained lead phrase.")
        chart("Progression", "E5 | F5 | G5 | E5")
        tab("Lead phrase with long notes", "B C B G E",
            "G|-4-5-4-0---|",
            "D|---------2-|")
        practice("60, 80 or 100 BPM",
            "Two bars of muted E pedal, two bars of long notes.",
            "Hold C over F5, where it is the fifth, and B over G5, where it is the third.",
            "Add one effect only: a pinch harmonic, a slide or the tremolo arm.",
            "Record a rhythm chorus and a lead chorus, and play them together.",
            "Check whether the rhythm speeds up when you change to lead.")
        goal("Rhythm and lead sound like two different voices at the same tempo.")
    })

private fun tipton() = artist(10, "Glenn Tipton",
    style = {
        h("Core style")
        p("Structured heavy metal melody, precise lead playing and harmonized guitars. Solos often feel composed, with clear sections.")
        h("Scales and harmony")
        b(
            "E natural minor:: E F# G A B C D. Fits Em, C and D.",
            "E harmonic minor:: E F# G A B C D#. Use it over B7.",
            "E minor pentatonic:: E G A B D",
            "Arpeggios:: Em (E G B), C (C E G), D (D F# A), B7 (B D# F# A)"
        )
        neck("E harmonic minor over B7", "E F# G A B C D#", "B", "D# F# A", 7..11)
        p("D# is the third of B7 and rises a half step to E. Over the D chord play D natural.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "Em | C | D | B7")
        chords("Voicings", "Em" to "022000", "C" to "x32010", "D" to "xx0232", "B7" to "x21202")
        h("Listening")
        b("Beyond the Realms of Death", "Electric Eye", "Painkiller")
        p("Listen for melodic development, clearly articulated fast runs and harmonized lines.")
        practice("60 BPM",
            "Play one chord tone per bar: G, G, F#, F#.",
            "Then play B, C, D, D# and hear the line climb toward E.",
            "Divide one solo into sections and describe each in a word.")
        goal("You know which chord needs D and which needs D#.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Alternate picking:: play the main exercise with strict down-up strokes.",
            "Legato:: play it again and pick only when you change string.",
            "Arpeggio transitions:: one note per string. Lift each finger after its note, so that the notes do not ring together.",
            "Melodic sequencing:: play a three-note group, then the same shape from the next scale note.",
            "Harmony in thirds:: a second guitar plays two scale steps higher."
        )
        tab("Original exercise in E", "B C D C B A G",
            "e|--7-8-10-8-7--------|",
            "B|-------------10-8---|")
        tab("Drill: Em arpeggio", "B E G B",
            "e|-------7-|",
            "B|-----8---|",
            "G|---9-----|",
            "D|-9-------|")
        tab("Drill: thirds in E minor. Two guitars, or one as double-stops", "E+G F#+A G+B A+C",
            "e|-3-5-7-8--|",
            "B|-5-7-8-10-|")
        p("The distance between the voices changes: E-G is a minor third, F#-A minor, G-B major, A-C minor. Following the key is correct. Copying the melody exactly three or four frets higher is not.")
        tab("Combine: legato and picking in one phrase", "B C D B A",
            "e|-7h8-10p7-----|",
            "B|-----------10-|")
        h("Tone starting point")
        p("Focused high gain, clear mids and an optional lead delay. Practice dry and clean first, because delay hides uneven timing.")
        practice("Start at 60 BPM",
            "Play the main exercise picked, then legato. The rhythm must be the same.",
            "Loop the arpeggio slowly with separate notes.",
            "Record the lower voice of the thirds and play the upper one over it.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Picked and legato versions have the same timing, and the thirds are in tune.")
    },
    lab = {
        h("The challenge")
        p("Write a melody in E minor and record a second part a diatonic third above. Adjust notes where the chord needs it.")
        chart("Progression", "Em | C | D | B7")
        tab("Example over B7: B harmonized with D#, then resolving", "B+D# B+E",
            "    B7  Em",
            "B|-4---5-|",
            "G|-4---4-|")
        p("The scale would give D above B. Over B7 the harmony note becomes D#, because that is the third of the chord.")
        practice("60, 80 or 100 BPM",
            "Write a four-bar melody with no more than eight notes.",
            "Find the note two scale steps above each one.",
            "Check every long note against its chord and correct it if needed.",
            "Record both parts and match vibrato and bends.",
            "Listen to them together. Which note stands out?")
        goal("The two guitars sound like one harmonized voice.")
    })

private fun finalWorkshop() = lesson(null, "Compare and Combine") {
    h("Hendrix and Frusciante")
    p("Both mix rhythm and lead. Hendrix decorates chords with hammer-ons and fills. Frusciante often makes the rhythm percussive, with muted sixteenths and very small voicings. Play Em7-A7 both ways.")
    h("Clapton, Walsh, Page and Frehley")
    p("All four start from blues vocabulary, and each uses it differently:")
    b(
        "Clapton:: space, bends and major/minor contrast",
        "Walsh:: slide and conversational rhythm",
        "Page:: riffs and layered parts",
        "Frehley:: short hooks that repeat"
    )
    p("Take one lick, for example C D C A, and play it in all four ways.")
    h("Schenker and Blackmore")
    p("Both write melodies in minor keys and use sequences. Schenker leans toward long singing lines. Blackmore leans toward classical colors such as harmonic minor and pedal notes. Compare G and G# before returning to Am.")
    h("Downing and Tipton")
    p("Twin guitars can alternate, contrast or play in harmony. As a rough guide, Downing's leads are often wild and textural and Tipton's more structured. Their roles overlap, so do not assign every technique or solo to one player.")
    h("Your own 16 bars")
    chart("A possible plan in E minor", "Em | Em | C | D", "Em | Em | C | D", "Em | C | D | B7", "Em | C | D | Em")
    b(
        "Bars 1-4:: a riff",
        "Bars 5-8:: the riff with a small change",
        "Bars 9-12:: a melodic solo. Use D# over B7.",
        "Bars 13-16:: a harmonized ending in thirds"
    )
    practice("Your choice",
        "Write the riff first and play it until it is steady.",
        "Record the rhythm guitar, then the solo, then the two harmony parts.",
        "Use at least three techniques from the course.",
        "Listen after a day. Does it sound like one piece of music?")
    goal("A piece that holds together. Judge it as music, not by how closely it imitates someone.")
}
