package com.example.chordproject.minicourses

fun moreGuitaristsCourse() = MiniCourse(
    id = "more_guitarists",
    title = "More Legendary Guitarists",
    subtitle = "34 lessons: eleven more players and bands, from country and jazz to arena rock and fusion",
    intro = "The second volume of Legendary Guitarists. Eleven players and bands, three lessons each: style and vocabulary, " +
        "technique workshop, improvisation lab. The band parts cover selected guitarists and not complete line-ups. All TABs " +
        "are short original exercises. Song titles are listening references only, tone settings are starting points, and " +
        "the artists do not endorse this course. TABs show the order of notes, not exact durations. Standard tuning. Stop if anything hurts.",
    sections = listOf(
        paisley(), montgomery(), may(), gilbert(), skynyrd(), mollyHatchet(), moore(), boston(), goldenEarring(), muse(), henderson(),
        CourseSection("Final Crossover Workshop", listOf(crossoverWorkshop()))
    )
)

private fun paisley() = artist(1, "Brad Paisley",
    style = {
        h("Core style")
        p("Modern country played on a Telecaster: a bright, articulate twang, blues colors, and a playful way of moving phrases against the beat. Humor is part of it.")
        h("Scales and harmony")
        b(
            "A major pentatonic:: A B C# E F#. The sweet country base.",
            "A Mixolydian:: A B C# D E F# G. Fits A7 exactly.",
            "Blue note:: C natural, always on its way to C#",
            "Chord tones:: C# and G over A7, F# and C over D7, G# and D over E7"
        )
        neck("A major pentatonic with the blue note C", "A B C C# E F#", "A", "C# E", 2..5)
        p("Country players follow the chords closely. When D7 arrives, the lick changes to D7 notes. C is a passing note over A7 but the seventh of D7, so there it can stay.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "A7 | D7 | A7 | E7")
        chords("Voicings", "A7" to "5x56xx", "D7" to "x5453x", "E7" to "x7675x")
        h("Listening")
        b("Mud on the Tires", "The Nervous Breakdown", "Huckleberry Jam")
        p("Listen for short, snappy notes, phrases that start in odd places, and the empty space around the voice.")
        practice("60 BPM",
            "Play the third of each chord on beat 1: C#, F#, C#, G#.",
            "Approach each third from a half step below.",
            "Play a two-beat idea and move it one eighth note later.")
        goal("Your line changes with the chords and is not one scale for everything.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Hybrid picking:: the pick plays the lower string and the middle finger the higher one. Drill: the main exercise.",
            "Chicken pickin':: mute the string with the left hand or the pick right after the finger snaps it. The note clucks.",
            "Open-string cascades:: alternate fretted and open strings so that the notes run into each other.",
            "Pedal-steel bends:: one string is bent while another holds its note."
        )
        tab("Original exercise in A. Pick the G string, pluck the B string", "C# E C# B A",
            "B|-2-5-2-----|",
            "G|-------4-2-|")
        tab("Drill: an open-string cascade in A", "E C# B A F# E",
            "e|-0-----------|",
            "B|---2-0-------|",
            "G|-------2-----|",
            "D|---------4-2-|")
        tab("Drill: a pedal-steel bend. Bend B up to C# while E holds, then check", "B+E C# C#+E",
            "B|-5---5-|",
            "G|-4b6-6-|")
        tab("Combine: muted plucks, then the bend resolves", "E C# A B C#",
            "B|-5-2-------|",
            "G|-----2-4b6-|")
        p("In the bend, only the G string moves. Hold the B string firmly with another finger, and check the result: C# and E belong to A major.")
        h("Tone starting point")
        p("Clean and bright, bridge pickup, light compression and a short slapback echo.")
        practice("Start at 60 BPM",
            "Alternate pick and middle finger on two open strings.",
            "Play the main exercise ringing, then with muted attacks.",
            "Tune the bend against G-string fret 6.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Plucked and picked notes are equally strong, and the bend is in tune.")
    },
    lab = {
        h("The challenge")
        p("Answer a short A7 lick with a phrase made of D7 chord tones, and land on G# when E7 arrives.")
        chart("Progression", "A7 | D7 | A7 | E7")
        tab("One idea in three versions", "C C# E C D F# B A G#",
            "    A7    D7      E7",
            "e|-------|-----2-|-------|",
            "B|-----5-|-1-3---|-------|",
            "G|-5-6---|-------|-4-2-1-|")
        practice("60, 80 or 100 BPM with a country groove",
            "Chorus 1: use only the notes C, C# and E over A7, and rest over the other chords.",
            "Chorus 2: answer over D7 with C, D and F#.",
            "Chorus 3: add chicken pickin' and one bend.",
            "Record two choruses, one simple and one with all techniques.",
            "Check timing, tuning of the bends, and whether G# comes with E7.")
        goal("Without the backing, a listener can still hear where D7 and E7 begin.")
    })

private fun montgomery() = artist(2, "Wes Montgomery",
    style = {
        h("Core style")
        p("Warm, swinging jazz guitar. Montgomery played with the thumb instead of a pick. A solo often grew in three stages: single notes, then octaves, then chords.")
        h("Scales and harmony")
        b(
            "Dm7:: D Dorian, D E F G A B C",
            "G7:: G Mixolydian, G A B C D E F",
            "Cmaj7:: C major, C D E F G A B"
        )
        p("All three are the same seven notes with a different center. What shows the chords are the guide tones, the thirds and sevenths. F and C over Dm7 become F and B over G7, and E and B over Cmaj7.")
        neck("D Dorian over Dm7", "D E F G A B C", "D", "F A C", 5..8)
        h("Practice progression")
        chart("One bar per chord, 4/4 swing", "Dm7 | G7 | Cmaj7 | Cmaj7")
        chords("Voicings", "Dm7" to "x5756x", "G7" to "3x343x", "Cmaj7" to "x3545x")
        h("Listening")
        b("Four on Six", "West Coast Blues", "Bumpin' on Sunset")
        p("Listen for the soft attack, the relaxed time, and the moment when octaves replace single notes.")
        practice("80 BPM swing, click on 2 and 4",
            "Play the guide tones F, B, E in half and whole notes.",
            "Add the second line C, B, B.",
            "Connect the guide tones with scale notes.")
        goal("You can hear the progression in two guide tones per chord.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Thumb picking:: strike down with the fleshy side of the thumb. The hand rests lightly on the guitar.",
            "Octave shapes:: from strings 6 and 5, the octave is two strings and two frets higher. From strings 4 and 3, it is two strings and three frets higher.",
            "Muted middle string:: the underside of the index finger touches it, so that you can strum through.",
            "Swing:: long-short eighths with a light accent on the short one.",
            "Chord melody:: the melody is the highest note of each chord."
        )
        tab("Original exercise: octaves G A B C. x = muted", "G+G A+A B+B C+C",
            "D|-5-7-9-10-|",
            "A|-x-x-x-x--|",
            "E|-3-5-7-8--|")
        tab("Drill: the same melody as single notes", "G A B C",
            "D|-5-7-9-10-|")
        tab("Drill: octaves on the D and B strings", "G+G F+F E+E D+D",
            "B|-8-6-5-3-|",
            "G|-x-x-x-x-|",
            "D|-5-3-2-0-|")
        tab("Combine: single notes, then octaves", "D E F G+G A+A",
            "D|-------5-7-|",
            "A|-5-7-8-x-x-|",
            "E|-------3-5-|")
        h("Tone starting point")
        p("Clean, neck pickup, treble turned down, hardly any effects. Thicker strings help the warm sound.")
        practice("Start at 60 BPM",
            "Play one octave shape twenty times. Only two pitches should sound.",
            "Move the shape along the main exercise.",
            "Compare thumb and pick on the same line.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The octaves are clean although the thumb strikes three strings.")
    },
    lab = {
        h("The challenge")
        p("Build a solo in three stages: single notes, octaves, and then a few chords. Resolve F to E, and stay on or return to B, when G7 moves to Cmaj7. If you end on C, let B rise to it.")
        chart("Progression", "Dm7 | G7 | Cmaj7 | Cmaj7")
        tab("A line for stage 1", "D F A C B G F D E",
            "    Dm7       G7        C",
            "B|---------|---------|-5-|",
            "G|-----2-5-|-4-0-----|---|",
            "D|-0-3-----|-----3-0-|---|")
        practice("60, 80 or 100 BPM, swing",
            "Chorus 1: single notes, not more than five different pitches.",
            "Chorus 2: the same melody in octaves.",
            "Chorus 3: one or two chords per bar, with rests.",
            "Record all three in a row and listen for growth.",
            "Check whether F resolves to E at the start of bar 3.")
        goal("The solo grows in weight without getting faster.")
    })

private fun may() = artist(3, "Brian May",
    style = {
        h("Core style")
        p("Rock guitar that thinks like an orchestra. Lead parts are melodic and sung, and layers of guitars form harmonies like a choir. May's home-built guitar and the use of a coin as a pick are part of the sound.")
        h("Scales and harmony")
        b(
            "E major:: E F# G# A B C# D#",
            "E major pentatonic:: E F# G# B C#",
            "C# minor:: the same notes as E major, with C# as home",
            "Diatonic thirds:: E-G#, F#-A, G#-B, A-C#, B-D#",
            "Sixths:: turn a third upside down"
        )
        neck("E major", "E F# G# A B C# D#", "E", "G# B", 4..9)
        p("A melody note that is stable over one chord can be tense over the next. G# is the third of E, the fifth of C#m, a tense note over A, and the sixth of B.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "E | B | C#m | A")
        chords("Voicings", "E" to "022100", "B" to "x24442", "C#m" to "x46654", "A" to "x02220")
        h("Listening")
        b("Bohemian Rhapsody", "Brighton Rock", "Killer Queen")
        p("Count the guitar parts in a harmonized passage. Which one is the melody?")
        practice("60 BPM",
            "Play one long note per chord: G#, F#, E, C#.",
            "Sing it, and play it again the way you sang it.",
            "Find a third above each note.")
        goal("You can play a singable line and name its harmony notes.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Layered harmonies:: record one voice at a time and match the phrasing.",
            "Precise bends:: in a harmony, a bend that is slightly flat is heard at once.",
            "Sustained vibrato:: slow and even, and the same in all voices.",
            "Volume control:: turn the guitar down for the verse and up for the lead. Or swell a note from silence with the little finger on the knob."
        )
        tab("Voice 1, the melody", "E F# G# A",
            "B|-5-7-9-10-|")
        tab("Voice 2, a third above", "G# A B C#",
            "e|-4-5-7-9-|")
        tab("Both voices, for checking", "E+G# F#+A G#+B A+C#",
            "e|-4-5-7-9--|",
            "B|-5-7-9-10-|")
        tab("Drill: bend to the third of E and check it", "F# G# G#",
            "B|-7b9-9-|")
        tab("Combine: melody with a bend at the end", "B A G# F# G#",
            "B|-12-10-9-7b9-|")
        h("Tone starting point")
        p("Overdrive with strong mids, a treble boost in front, and optionally a delay that answers your phrases.")
        practice("Start at 60 BPM",
            "Play voice 1 until it is even, and record it.",
            "Record voice 2 over it.",
            "Listen to beginnings and endings of notes.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The two voices sound like one wide instrument.")
    },
    lab = {
        h("The challenge")
        p("Write a melody of four notes and harmonize it in thirds. Then adjust the harmony notes that do not fit the chord.")
        chart("Progression", "E | B | C#m | A")
        tab("Melody: one note per chord", "G# F# E E",
            "    E B C#m A",
            "B|-9-7-5-5-|")
        tab("Harmony above it", "B B G# A",
            "    E B C#m A",
            "e|-7-7-4-5-|")
        p("Over B, a strict third above F# would be A, but A does not belong to B major. So the harmony takes B instead. Over A, G# would rub against the root, and A is better. The rule is: chord first, interval second.")
        practice("60, 80 or 100 BPM",
            "Play the melody and hold each note.",
            "Record it and add the harmony.",
            "Write your own four notes and harmonize them.",
            "Change every harmony note that sounds wrong and write down why.",
            "Record a version with three voices if you can.")
        goal("Every long harmony note belongs to its chord.")
    })

private fun gilbert() = artist(4, "Paul Gilbert",
    style = {
        h("Core style")
        p("Very precise fast picking joined with melodic hard rock, blues phrasing and a sense of fun. Even the fastest lines are built from simple, rhythmic patterns.")
        h("Scales and harmony")
        b(
            "A natural minor:: A B C D E F G",
            "A minor pentatonic:: A C D E G",
            "C major:: the same notes as A natural minor, heard from C",
            "Triads:: Am (A C E), F (F A C), C (C E G), G (G B D)"
        )
        neck("A natural minor", "A B C D E F G", "A", "C E", 5..8)
        p("A sequence is a small pattern that repeats from the next scale note. It turns a scale into music, because the ear follows the pattern. Finish it on a chord tone.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "Am | F | C | G")
        chords("Voicings", "Am" to "577555", "F" to "133211", "C" to "x35553", "G" to "355433")
        h("Listening")
        b("Technical Difficulties, with Racer X", "Scarified, with Racer X", "Colorado Bulldog, with Mr. Big")
        p("Listen for groups of notes. Fast playing is easier to understand when you hear the first note of each group.")
        practice("60 BPM",
            "Play the scale in groups of three: A B C, B C D, C D E.",
            "Play it in groups of four.",
            "End each sequence on a note of the current chord.")
        goal("You can play one sequence and stop it on the third of any of the four chords.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Alternate picking:: strict down-up, small motion from the wrist.",
            "String crossing:: loop only the last note on one string and the first on the next.",
            "Three notes per string:: the same picking pattern on every string.",
            "Legato:: pick the first note on a string and hammer the others. Compare it with the picked version.",
            "Rhythmic accents:: play an accent on every third or every fourth note."
        )
        tab("Original exercise in A minor: six notes", "E F G A B C",
            "e|-------5-7-8-|",
            "B|-5-6-8-------|")
        tab("Drill: crossing only", "G A G A",
            "e|---5---5-|",
            "B|-8---8---|")
        tab("Drill: the same notes with legato", "E F G A B C",
            "e|-------5h7h8-|",
            "B|-5h6h8-------|")
        tab("Combine: up picked, down with pull-offs", "E F G A B C B A G",
            "e|-------5-7-8p7p5---|",
            "B|-5-6-8-----------8-|")
        p("Start once with a downstroke and once with an upstroke. The crossing from G to A then changes from outside to inside picking, or the reverse. Find out which is weaker, and practice that one.")
        h("Tone starting point")
        p("Moderate gain and a clear attack, with little delay. Too much gain hides uneven picking.")
        practice("Start at 60 BPM, one note per click",
            "Play the six notes with strict alternate picking.",
            "Accent notes 1 and 4.",
            "Start with an upstroke.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("You hear six equal notes, with accents only where you want them.")
    },
    lab = {
        h("The challenge")
        p("Alternate one burst of six fast notes with a slow, melodic answer. End each answer on a chord tone.")
        chart("Progression", "Am | F | C | G")
        tab("A burst, then an answer over Am", "E F G A B C A G E",
            "    Burst         Answer",
            "e|-------5-7-8-|-5-----|",
            "B|-5-6-8-------|---8-5-|")
        p("The contrast makes the burst impressive. If everything is fast, nothing sounds fast.")
        practice("60, 80 or 100 BPM",
            "Chorus 1: only slow answers, with chord tones on beat 1.",
            "Chorus 2: one burst per bar, always on the same beat.",
            "Chorus 3: bursts in different places, answers of different lengths.",
            "Record two choruses and count the notes you could leave out.",
            "Check that each burst ends exactly on a beat.")
        goal("Fast and slow parts take turns, and both are in time.")
    })

private fun skynyrd() = artist(5, "Lynyrd Skynyrd",
    style = {
        h("Core style")
        p("Classic Southern rock with three guitars. Rhythm parts are layered, leads are rooted in blues and country, and the parts are arranged so that they do not collide.")
        h("The guitarists")
        b(
            "Gary Rossington:: expressive slide and blues phrasing",
            "Allen Collins:: energetic, long lead solos",
            "Ed King:: melodic riffs with a country flavor",
            "Steve Gaines:: fluid blues and country lead and rhythm",
            "Also:: Rickey Medlocke and Hughie Thomasson in later line-ups"
        )
        h("Scales and harmony")
        b(
            "G major pentatonic:: G A B D E",
            "G minor pentatonic:: G Bb C D F",
            "G Mixolydian:: G A B C D E F. For passages where F natural fits.",
            "Thirds:: B over G, E over C, F# over D"
        )
        neck("G major pentatonic", "G A B D E", "G", "B D", 2..5)
        p("Over the D chord play F# and not F. The major pentatonic avoids the question, because it contains neither.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "G | C | D | G")
        chords("Voicings", "G" to "320003", "C" to "x32010", "D" to "xx0232")
        h("Listening")
        b("Free Bird", "Sweet Home Alabama", "That Smell")
        p("Try to follow one guitar at a time, left, right and center.")
        practice("70 BPM",
            "Play B, E, F#, B, one note per chord.",
            "Improvise with the major pentatonic, then with the minor.",
            "Write down what each guitar does in eight bars of one song.")
        goal("You can describe three separate guitar parts in one passage.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Three-guitar arranging:: one low part, one in the middle, one high.",
            "Slide intonation:: the slide is directly above the fret wire. Drill: the second TAB.",
            "Contrasting riffs:: when one guitar plays long notes, the other plays short ones.",
            "Harmonized leads:: two guitars play the melody in thirds."
        )
        tab("Original exercise in G", "D E D B A",
            "B|-3-5-3-----|",
            "G|-------4-2-|")
        tab("Drill: slide from B to D and back", "B D B",
            "G|-4/7\\4-|")
        tab("Drill: guitar 1, low groove on G", "G+D G+D G+E G+D",
            "A|-5-5-7-5-|",
            "E|-3-3-3-3-|")
        tab("Drill: guitar 2, high triads for G and C", "D+G+B E+G+C",
            "e|-7-8-|",
            "B|-8-8-|",
            "G|-7-9-|")
        tab("Combine: the lead in thirds", "B+D C+E B+D A+C G+B",
            "B|-3-5-3-1-0-|",
            "G|-4-5-4-2-0-|")
        h("Tone starting point")
        p("Rhythm guitars at the edge of breakup, and the lead with a little more overdrive. Give each guitar a different pickup position.")
        practice("Start at 60 BPM",
            "Record the low groove for eight bars.",
            "Add the high triads with rests between them.",
            "Play the main exercise as lead on top.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("All three parts can be heard separately in your recording.")
    },
    lab = {
        h("The challenge")
        p("Give each of three tracks its own register, and trade solos of two bars. While one lead plays, the other is silent or very simple.")
        chart("Progression", "G | C | D | G")
        tab("Lead A, two bars", "B D E G E",
            "    G       C",
            "e|-----0-3-|-0-|",
            "B|-0-3-----|---|")
        tab("Lead B answers, two bars", "F# A F# D B",
            "    D       G",
            "e|-2-5-2---|---|",
            "B|-------3-|-0-|")
        practice("60, 80 or 100 BPM",
            "Record the low and the middle part.",
            "Play Lead A and leave two bars empty.",
            "Fill the empty bars with Lead B in a different sound.",
            "Replace both leads with your own.",
            "Listen for places where two parts are in the same register, and move one.")
        goal("A small three-guitar arrangement in which nobody gets in the way.")
    })

private fun mollyHatchet() = artist(6, "Molly Hatchet",
    style = {
        h("Core style")
        p("Heavy Southern rock: muscular boogie riffs, three guitars and harmonized leads. The classic line-up had Dave Hlubek, Steve Holland and Duane Roland. We study the sound of the group and do not assign licks to single players.")
        p("Later line-ups include the guitarist Bobby Ingram. John Galvin, often named with the band, plays keyboards.")
        h("Scales and harmony")
        b(
            "E minor pentatonic:: E G A B D",
            "E blues:: E G A Bb B D",
            "E Mixolydian:: E F# G# A B C# D. Fits E7 and boogie riffs with a major third.",
            "Power chords:: no third, so riffs can mix G and G#"
        )
        neck("E blues", "E G A Bb B D", "E", "G B", 0..3)
        h("Practice progression")
        chart("One bar per chord, 4/4", "E5 | A5 | G5 | B5")
        chords("Voicings", "E5" to "022xxx", "A5" to "x022xx", "G5" to "355xxx", "B5" to "x244xx")
        p("B5 is the V chord and leads back to E5. Over it, B and F# are safe. D# adds the major third and more pull, and D sounds bluesy.")
        h("Listening")
        b("Flirtin' with Disaster", "Gator Country", "Dreams I'll Never See, a version of a song by the Allman Brothers Band")
        p("Listen for how tightly the guitars start and stop together.")
        practice("80 BPM",
            "Play the progression in strong eighth notes.",
            "Improvise with E minor pentatonic and find a good last note for B5.",
            "Mark in one song where the guitars play the same thing and where they split.")
        goal("You can tell a doubled riff from a harmonized one by ear.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Palm-muted boogie:: mute lightly, so that the pitch of both notes stays clear.",
            "Double-stops:: two notes with one finger or two. See the first TAB.",
            "Twin leads:: two guitars in thirds with the same phrasing.",
            "Riff synchronization:: record the same riff twice, and compare starts and stops."
        )
        tab("Original exercise: B below, a moving voice above", "B+E B+E B+F# B+E B+G B+F#",
            "D|-2-2-4-2-5-4-|",
            "A|-2-2-2-2-2-2-|")
        tab("Drill: classic boogie on E", "E+B E+B E+C# E+C# E+D E+D E+C# E+C#",
            "A|-2-2-4-4-5-5-4-4-|",
            "E|-0-0-0-0-0-0-0-0-|")
        tab("Drill: twin lead in E minor", "G+B A+C B+D A+C G+B",
            "e|-7-8--10-8--7-|",
            "B|-8-10-12-10-8-|")
        tab("Combine: riff, then a high answer", "E+B E+B E+C# E+B D E G E",
            "B|-------------8---|",
            "G|---------7-9---9-|",
            "A|-2-2-4-2---------|",
            "E|-0-0-0-0---------|")
        h("Tone starting point")
        p("Crunch with medium to high gain and firm mids. Low strings should growl and not boom.")
        practice("Start at 60 BPM",
            "Play the main exercise with a light palm mute.",
            "Record the boogie twice and pan the takes left and right.",
            "Overdub a high answer. Do not double the whole riff.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Two takes of the riff sound like one big guitar.")
    },
    lab = {
        h("The challenge")
        p("Build an arrangement for three guitars: a riff, short chord accents and a lead. Harmonize the last phrase.")
        chart("Progression", "E5 | A5 | G5 | B5")
        beats("Accents for guitar 2, while guitar 1 plays the riff", "1 & 2 & 3 & 4 &", "1 4")
        tab("Lead: last phrase over B5, then E5", "D B A F# E",
            "    B5        E5",
            "B|-3-0-----|---|",
            "G|-----2---|---|",
            "D|-------4-|-2-|")
        practice("60, 80 or 100 BPM",
            "Record the riff through all four chords.",
            "Add accents with a second guitar.",
            "Improvise a lead with four notes, then with more.",
            "Harmonize the last phrase in thirds. Check F# and D# over B5.",
            "Listen for tight stops.")
        goal("The band stops together, and the harmonized ending is in tune.")
    })

private fun moore() = artist(7, "Gary Moore",
    style = {
        h("Core style")
        p("Intense blues-rock and melodic hard rock. Notes are held for a long time with wide, controlled vibrato, and phrases move from a whisper to full force.")
        h("Scales and harmony")
        b(
            "A minor pentatonic:: A C D E G",
            "A blues:: adds Eb",
            "A natural minor:: A B C D E F G. Fits Am, F and Dm.",
            "Over E7:: G# instead of G, as in A harmonic minor",
            "Major pentatonic:: over dominant chords in a major blues, for example A major pentatonic over A7"
        )
        neck("A natural minor", "A B C D E F G", "A", "C E", 5..8)
        p("Good targets are C over Am, A over F, F over Dm and G# over E7. G# to A at the return is the emotional center of this progression.")
        h("Practice progression")
        chart("One bar per chord, slow 4/4", "Am | F | Dm | E7")
        chords("Voicings", "Am" to "577555", "F" to "133211", "Dm" to "x57765", "E7" to "020100")
        h("Listening")
        b("Still Got the Blues", "Parisienne Walkways", "The Loner")
        p("Listen for the length of the notes and for what happens to a note while it is held.")
        practice("60 BPM",
            "Play one target note per chord and hold it for four beats.",
            "Add vibrato only in the second half of each note.",
            "Connect the targets with one or two notes.")
        goal("Four held notes tell the story of the progression.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Accurate bends:: hear the target before you bend.",
            "Sustained vibrato:: bend to the pitch, wait, and then move around it.",
            "Dynamic attack:: the same note from very soft to very hard.",
            "Legato:: hammer-ons and pull-offs that connect the big notes.",
            "Long melodic arcs:: one phrase over two or four bars, with one highest point."
        )
        tab("Original exercise in A. Add vibrato to the bent note", "G A G E D",
            "B|-8b10-8-5---|",
            "G|----------7-|")
        tab("Drill: bend, then compare with fret 10", "G A A",
            "B|-8b10-10-|")
        tab("Drill: legato into a long note", "A C D E",
            "B|-------5-|",
            "G|---5h7---|",
            "D|-7-------|")
        tab("Combine: a long arc that ends on G#", "E A C B A G#",
            "    Am        E7",
            "e|---5-8-7-5-|-4-|",
            "B|-5---------|---|")
        p("When you add vibrato to a bent note, the pitch goes a little down and returns to the target. It should never go above it by much, or the note sounds sharp.")
        h("Tone starting point")
        p("Overdrive with long sustain, neck pickup, moderate reverb. Practice the drills clean too, because bends need to be right without help.")
        practice("Start at 60 BPM",
            "Bend and hold for four beats without vibrato.",
            "Add slow, even vibrato.",
            "Play the main exercise at three volumes.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The bent note stays in tune for four beats, with and without vibrato.")
    },
    lab = {
        h("The challenge")
        p("For the first eight bars use only four notes. Build intensity with volume, length and vibrato, not with speed. Aim for G# over E7.")
        chart("Progression", "Am | F | Dm | E7")
        tab("Four notes to use: A C D E, and G# for bar 4", "A C D E G#",
            "B|-------5-9-|",
            "G|---5-7-----|",
            "D|-7---------|")
        practice("60 BPM, slow blues-rock feel",
            "Bars 1 to 4: very soft, with much space.",
            "Bars 5 to 8: the same notes, louder and longer.",
            "Second chorus: add bends and a higher register.",
            "Place the highest note just before the last E7.",
            "Record and listen: did you speed up when it got louder?")
        goal("The solo grows for eight bars with only four notes.")
    })

private fun boston() = artist(8, "Boston",
    style = {
        h("Core style")
        p("Melodic arena rock, built layer by layer. Clean arpeggios open into huge distorted chords, and lead guitars sing in close harmony.")
        h("The guitarists")
        b(
            "Tom Scholz:: main composer, engineer and guitarist. Studio layering, sustained harmonized leads and careful arrangements",
            "Barry Goudreau:: lead and rhythm guitar in the classic period",
            "Also:: Gary Pihl, and Fran Cosmo as singer and guitarist"
        )
        h("Scales and harmony")
        b(
            "D major:: D E F# G A B C#",
            "B minor pentatonic:: B D E F# A. It fits all four chords.",
            "Diatonic thirds in D:: D-F#, E-G, F#-A, G-B, A-C#"
        )
        neck("D major", "D E F# G A B C#", "D", "F# A", 2..5)
        h("Practice progression")
        chart("One bar per chord, 4/4", "D | A | Bm | G")
        chords("Clean version", "D" to "xx0232", "A" to "x02220", "Bm" to "x24432", "G" to "320033")
        chords("Distorted version", "D5" to "x577xx", "A5" to "577xxx", "B5" to "799xxx", "G5" to "355xxx")
        p("With power chords the thirds are gone. The harmonized leads bring them back: F# over D, C# over A, D over Bm and B over G.")
        h("Listening")
        b("More Than a Feeling", "Peace of Mind", "Hitch a Ride")
        p("Listen for the change from clean to distorted, and count the layers in the loudest part.")
        practice("70 BPM",
            "Play the progression as clean arpeggios.",
            "Play it with power chords.",
            "Play the thirds F#, C#, D, B as a slow melody.")
        goal("You can switch between the clean and the distorted version without losing time.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Multitracked harmonies:: record each line separately with the same phrasing.",
            "Clean to distorted:: end the clean part early enough to change the sound without a hole.",
            "Power chords:: long, even and well muted.",
            "Precise overdubs:: match the beginning and the end of every note."
        )
        tab("Lower line", "D E F# G",
            "B|-3-5-7-8-|")
        tab("Upper line, a third above", "F# G A B",
            "e|-2-3-5-7-|")
        tab("Both lines together", "D+F# E+G F#+A G+B",
            "e|-2-3-5-7-|",
            "B|-3-5-7-8-|")
        grid("Drill: clean arpeggio on D", "D A D F# D A D A", "1 & 2 & 3 & 4 &",
            "e ...2....",
            "B ..3.3.3.",
            "G .2...2.2",
            "D 0.......")
        tab("Combine: arpeggio, power chord, lead", "D A D F# D+A+D A G F#",
            "e|-------2-------5-3-2-|",
            "B|-----3---------------|",
            "G|---2-------7---------|",
            "D|-0---------7---------|",
            "A|-----------5---------|")
        h("Tone starting point")
        p("Smooth, compressed overdrive with clear mids. A light chorus or a doubled take makes it wide.")
        practice("Start at 60 BPM",
            "Record the lower line and listen to the note lengths.",
            "Record the upper line over it.",
            "Correct the note with the worst timing and record again.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("Attack and release of the two lines match.")
    },
    lab = {
        h("The challenge")
        p("Arrange four layers: clean arpeggios, distorted rhythm and two harmony leads. The melody must stay in front.")
        chart("Progression", "D | A | Bm | G")
        tab("Lead melody: chord thirds with connections", "F# E C# D B",
            "    D   A   Bm  G",
            "e|-2-0---------|",
            "B|-----2---3-0-|")
        b(
            "Bars 1-4:: arpeggios only",
            "Bars 5-8:: rhythm guitars enter, arpeggios get quieter",
            "Bars 9-12:: lead melody",
            "Bars 13-16:: the harmony line joins"
        )
        practice("60, 80 or 100 BPM",
            "Record the layers in the order of the plan.",
            "When the lead enters, turn the rhythm guitars down a little.",
            "Write a harmony line and check it against each chord.",
            "Mute one layer at a time. Do you miss it? If not, take it out.",
            "Compare the first and last mix.")
        goal("Four layers, and the melody is still the first thing a listener notices.")
    })

private fun goldenEarring() = artist(9, "Golden Earring",
    style = {
        h("Core style")
        p("Dutch hard rock driven by riffs and groove, with strong dynamics and long, tense build-ups. George Kooymans was the main guitarist and one of the songwriters. Barry Hay was mainly the singer and also played guitar and flute, so this is not a band with two equal lead guitarists.")
        h("Scales and harmony")
        b(
            "E minor pentatonic:: E G A B D",
            "E Dorian:: E F# G A B C# D. C# is the third of A major.",
            "E blues:: adds Bb"
        )
        neck("E Dorian over A", "E F# G A B C# D", "A", "C# E", 0..4)
        p("The A chord in this progression is major. If you play C natural over it, it clashes with C#. The pentatonic scale has neither, so it is always safe. Dorian adds the brighter color.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "Em | G | A | Em")
        chords("Voicings", "Em" to "022000", "G" to "320003", "A" to "x02220")
        h("Listening")
        b("Radar Love", "Twilight Zone", "When the Lady Smiles")
        p("Listen to the bass and drums first. Often they carry the riff, and the guitar adds short comments.")
        practice("90 BPM",
            "Play the root of each chord in steady eighth notes.",
            "Play C# over A and G over Em.",
            "Improvise with not more than four notes per bar.")
        goal("Your guitar comments on the groove and does not cover it.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Syncopated riffs:: start a phrase on the & and leave beat 1 to the drums.",
            "Muted strums:: rest the left hand on the strings and keep the right hand moving.",
            "Dynamic contrast:: the same riff very quietly and then at full volume.",
            "Short responses:: two or three notes at the end of a bar."
        )
        tab("Original exercise in E minor", "B D E G E",
            "D|-----2-5-2-|",
            "A|-2-5-------|")
        grid("Drill: the same notes with rests", "B D E G E", "1 & 2 & 3 & 4 &",
            "D ...2.52.",
            "A .25.....")
        grid("Drill: muted strums with one open accent. x = muted", "E+B+E", "1 & 2 & 3 & 4 &",
            "D xxx2xxxx",
            "A xxx2xxxx",
            "E xxx0xxxx")
        tab("Combine: driving low E, then the response", "E E E E D E G",
            "D|---------0-2-5-|",
            "E|-0-0-0-0-------|")
        h("Tone starting point")
        p("Crunch with medium gain. A delay can fill the gaps in quiet passages.")
        practice("Start at 60 BPM",
            "Play the main exercise in even eighths and accent every other note.",
            "Play the version with rests and tap your foot through them.",
            "Alternate one bar of muted strums and one bar of riff.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The rests are as exact as the notes.")
    },
    lab = {
        h("The challenge")
        p("Keep a bass groove going without change and vary a short guitar motif above it. Create tension with silence.")
        chart("Progression", "Em | G | A | Em")
        grid("Bass groove to record", "E E E G E", "1 & 2 & 3 & 4 &",
            "E 0.00.30.")
        tab("Guitar motif", "E G B",
            "e|-----7-|",
            "B|-5-8---|")
        practice("60, 80 or 100 BPM",
            "Record the groove for two minutes.",
            "Play the motif once every two bars, and nothing else.",
            "Change only its rhythm, then only its last note.",
            "Leave four whole bars empty. Then come back.",
            "Finish with the motif at full volume.")
        goal("The moment when you return after the silence is the strongest of the piece.")
    })

private fun muse() = artist(10, "Muse",
    style = {
        h("Core style")
        p("Dramatic modern rock. Matt Bellamy is the guitarist and singer. Chris Wolstenholme is the bassist, and the distorted bass lines are central to the sound. Morgan Nicholls has supported the band on tour on several instruments, including guitar.")
        p("In a trio, guitar and bass share the work. Often the bass plays the riff, and the guitar is free for high lines, noise or chords.")
        h("Scales and harmony")
        b(
            "E natural minor:: E F# G A B C D",
            "E harmonic minor:: D# instead of D. Use it over B7.",
            "Chromatic riffs:: half steps that lead to a chord tone",
            "Octaves:: one melody in two registers"
        )
        neck("E harmonic minor over B7", "E F# G A B C D#", "B", "D# F# A", 7..11)
        h("Practice progression")
        chart("One bar per chord, 4/4", "Em | C | Am | B7")
        chords("Voicings", "Em" to "022000", "C" to "x32010", "Am" to "x02210", "B7" to "x21202")
        p("Em, C and Am belong to E natural minor. B7 brings D#, which leads to E. The sound recalls Romantic piano music, one of the influences on the band.")
        h("Listening")
        b("Plug In Baby", "Hysteria", "Stockholm Syndrome")
        p("First follow the bass through the whole song. Then ask what the guitar adds.")
        practice("80 BPM",
            "Play the arpeggio of each chord slowly.",
            "Play D over Em and D# over B7.",
            "Resolve D# to E when the progression begins again.")
        goal("You know when the bass has the riff and when the guitar has it.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Octave riffs:: two strings sound and the one between them is muted.",
            "Fuzz:: play simple lines, because chords with many notes turn to noise.",
            "Syncopation:: accents between the beats, together with the bass.",
            "Arpeggios:: broken chords in even sixteenths, like a keyboard part.",
            "Pitch effects:: an octave pedal or whammy effect for single notes.",
            "Dynamics:: from almost nothing to everything."
        )
        tab("Original exercise in E minor. x = muted", "E+E G+G F#+F# E+E",
            "D|-2-5-4-2-|",
            "A|-x-x-x-x-|",
            "E|-0-3-2-0-|")
        tab("Drill: a chromatic riff to B", "E G A A# B",
            "A|-----0-1-2-|",
            "E|-0-3-------|")
        tab("Drill: arpeggios for Em and B7", "E G B G D# F# A F#",
            "    Em        B7",
            "e|-----7---|-----5---|",
            "B|-5-8---8-|-4-7---7-|")
        tab("Combine: octaves, then the chromatic step", "E+E G+G A+A A# B",
            "G|-----2-----|",
            "D|-2-5-------|",
            "A|-x-x-0-1-2-|",
            "E|-0-3-------|")
        h("Tone starting point")
        p("Fuzz or high gain, optionally with an octave effect. Practice clean first. Fuzz covers mistakes only until someone listens closely.")
        practice("Start at 60 BPM",
            "Play the octaves and check that the middle string is silent.",
            "Record a simple bass rhythm on low E and play over it.",
            "Put rests into the main exercise.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The octaves are clean even with fuzz.")
    },
    lab = {
        h("The challenge")
        p("Write a riff with a chromatic step to B. Then play a lead that resolves D# to E when B7 returns to Em.")
        chart("Progression", "Em | C | Am | B7")
        tab("An ending for the lead", "B A F# D# E",
            "    B7        Em",
            "e|-7-5-2---|-0-|",
            "B|-------4-|---|")
        practice("60, 80 or 100 BPM",
            "Record your riff as if you were the bassist.",
            "Over it, play only long high notes in the first chorus.",
            "Second chorus: arpeggios.",
            "Third chorus: the riff in octaves together with the bass.",
            "Use the ending each time and check the D#.")
        goal("The return from B7 to Em is dramatic and exactly in time.")
    })

private fun henderson() = artist(11, "Scott Henderson",
    style = {
        h("Core style")
        p("Jazz fusion with a deep blues feeling. The harmony is modern and often steps outside the key, but the sound, the bends and the phrasing remain those of a blues player.")
        h("Scales and harmony")
        b(
            "A Dorian over Am7:: A B C D E F# G",
            "D Mixolydian over D7:: D E F# G A B C. These are the same notes.",
            "A minor pentatonic:: A C D E G. The blues base.",
            "Chromatic approach:: a note outside the scale, a half step from its target"
        )
        neck("D Mixolydian over D7", "D E F# G A B C", "D", "F# A C", 5..8)
        p("When Am7 moves to D7, G falls to F#. This half step shows the change better than any scale. Outside notes work when the listener knows where home is, so establish it first.")
        h("Practice progression")
        chart("One bar per chord, 4/4", "Am7 | D7 | Am7 | D7")
        chords("Voicings", "Am7" to "5x555x", "D7" to "x5453x")
        h("Listening")
        b("Dolemite", "Tore Down House", "Dog Party")
        p("Listen for the moment when a phrase leaves the harmony, and for how it comes back.")
        practice("70 BPM",
            "Play G over Am7 and F# over D7.",
            "Improvise with A minor pentatonic and use F# only over D7.",
            "Approach each F# once from F and once from G.")
        goal("The half step from G to F# appears at every change.")
    },
    technique = {
        h("Techniques and a drill for each")
        b(
            "Legato:: long lines with few pick strokes.",
            "Hybrid picking:: pick and middle finger, for wide leaps.",
            "Intervallic lines:: fourths, fifths and sixths instead of scale steps.",
            "Chromatic enclosure:: surround the target from above and below.",
            "Rhythmic displacement:: the same phrase, starting an eighth note later."
        )
        tab("Original exercise: F# surrounded by G and F", "E F# G F F#",
            "B|-5-7-8-6-7-|")
        tab("Drill: enclose A, the fifth of D7", "Bb G# A",
            "e|-6------|",
            "B|---9-10-|")
        tab("Drill: a chain of fourths that ends on F#", "E A D G C F#",
            "e|---------8---|",
            "B|-------8---7-|",
            "G|-----7-------|",
            "D|---7---------|",
            "A|-7-----------|")
        beats("Displacement: a three-note idea that starts on 1, then on & of 2, then on 4", "1 & 2 & 3 & 4 &", "1 4 7")
        tab("Combine: legato into the enclosure", "C D E G F F#",
            "B|-------8-6-7-|",
            "G|-5h7h9-------|")
        h("Tone starting point")
        p("Medium gain from an amplifier that reacts to touch, with a light delay. Soft picking should be almost clean.")
        practice("Start at 60 BPM",
            "Play the main exercise and make F# the longest note.",
            "Start it an eighth note later in each repetition.",
            "Enclose other chord tones in the same way.",
            "Raise the tempo by 5 BPM after three clean repetitions.")
        goal("The chromatic notes sound like a decision and lead clearly to F#.")
    },
    lab = {
        h("The challenge")
        p("Begin inside the harmony, add one chromatic enclosure, and resolve clearly to F# over D7.")
        chart("Progression", "Am7 | D7 | Am7 | D7")
        tab("Inside, outside, home", "A C E G F F#",
            "    Am7           D7",
            "B|-----5-8-6-|-7-|",
            "G|-2-5-------|---|")
        p("G and F come at the end of the Am7 bar, and F# arrives on beat 1 of D7. F is outside the scale. It works because it lasts only a moment and because F# follows.")
        practice("60, 80 or 100 BPM, relaxed fusion groove",
            "Chorus 1: only A minor pentatonic, with blues phrasing.",
            "Chorus 2: add F# over D7.",
            "Chorus 3: one enclosure before every D7.",
            "Chorus 4: displace a phrase by an eighth note.",
            "Record it and mark every outside note. Did each one resolve?")
        goal("A listener feels tension and release, and never thinks that you hit a wrong note.")
    })

private fun crossoverWorkshop() = lesson(34, "Final Crossover Workshop") {
    h("One progression, three styles")
    chart("Country, blues-rock and fusion", "A7 | D7 | A7 | E7")
    chords("Voicings", "A7" to "5x56xx", "D7" to "x5453x", "E7" to "x7675x")
    b(
        "Country:: short, bright, plucked notes and chord tones, as with Paisley",
        "Blues-rock:: long bends and vibrato, as with Moore",
        "Fusion:: one chromatic enclosure per chord, as with Henderson"
    )
    tab("A phrase for all three. Change only the way you play it", "C C# E G F F#",
        "    A7        D7",
        "B|-----5-8-6-|-7-|",
        "G|-5-6-------|---|")
    h("Two more fields")
    chart("Jazz: octaves and guide tones", "Dm7 | G7 | Cmaj7 | Cmaj7")
    chart("Melodic rock and shred: sequences and targets", "Am | F | C | G")
    h("Two productions")
    b(
        "Southern rock:: three guitars in three registers over G, C, D, G",
        "Arena rock:: clean arpeggios, power chords and a harmonized lead over D, A, Bm, G"
    )
    h("Your vocabulary")
    p("Choose five techniques from this course that you want to keep. For each, write down one exercise, one phrase of your own and one song you will use it in. A small vocabulary that you really use is worth more than a large one that you only know.")
    practice("80 BPM, then your choice",
        "Play the A7 progression in the three styles, one chorus each.",
        "Play one chorus of the jazz progression in octaves.",
        "Record one of the two productions.",
        "Compare the recordings after a day.",
        "Write your list of five techniques.")
    goal("A recording in at least three styles, and a list of five techniques that are now yours.")
}
