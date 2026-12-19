package com.example.czechappredo

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PsychologyScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Psychology", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            PSYNote("Verbs are shown as imperfective / perfective where both are common. Nouns are shown as singular / plural when the plural is the useful form.")

            // ── The Field and the People ─────────────────────────────────
            PSYSection("The Field and the People")
            PSYRow("psychologie", "psychology", "feminine: Studuje psychologii. = She studies psychology.")
            PSYRow("psycholog / psycholožka", "psychologist (m / f)", "g → ž in the feminine, like biolog → bioložka")
            PSYRow("psychiatr / psychiatrička", "psychiatrist (m / f)", "a medical doctor — can prescribe medication; a psycholog can't")
            PSYRow("terapeut / terapeutka", "therapist (m / f)", "also psychoterapeut / psychoterapeutka")
            PSYRow("terapie", "therapy", "chodit na terapii = to go to therapy (na + accusative)")
            PSYRow("sezení", "session", "lit. 'a sitting'; neuter, same form in the plural. Also: konzultace")
            PSYRow("prášky / léky", "pills / medication", "prášek = pill (colloquial), lék = medicine. Prášky na spaní = sleeping pills")
            PSYRow("rodiče", "parents", "plural of rodič; vztah s rodiči = relationship with (one's) parents")
            PSYRow("vztah / vztahy", "relationship / relationships", "vztah k + dative = relationship to: vztah k otci")

            // ── Mind and Inner World ─────────────────────────────────────
            PSYSection("Mind and Inner World")
            PSYRow("myšlenka / myšlenky", "thought / thoughts", "negativní myšlenky = negative thoughts")
            PSYRow("nápad / nápady", "idea / ideas", "nápad = an idea that comes to you; myšlenka = a thought or an idea you consider")
            PSYRow("přesvědčení", "belief / beliefs", "neuter, same form in sg. and pl.; also = conviction")
            PSYRow("emoce", "emotion / emotions", "feminine, same form in sg. and pl.")
            PSYRow("pocit / pocity", "feeling / feelings", "Mám pocit, že... = I have a feeling that...")
            PSYRow("vnímání", "perception / perceptions", "from vnímat = to perceive")
            PSYRow("očekávání", "expectation / expectations", "from očekávat = to expect; same form in sg. and pl.")
            PSYRow("paměť", "memory (the ability)", "feminine: mám špatnou paměť = I have a bad memory")
            PSYRow("vzpomínka / vzpomínky", "a memory / memories (of something)", "vzpomínky na dětství = childhood memories (na + accusative)")
            PSYRow("dětství", "childhood", "v dětství = in childhood")
            PSYRow("sen / sny", "dream / dreams", "zdát se = to dream (at night): Zdál se mi sen. = I had a dream. snít = to daydream, to dream of")
            PSYRow("potenciál", "potential", "naplnit svůj potenciál = to fulfill one's potential (naplňovat / naplnit)")

            // ── Fear, Anxiety and Panic ──────────────────────────────────
            PSYSection("Fear, Anxiety and Panic")
            PSYRow("strach / obavy", "fear / fears, worries", "strach is usually singular; for 'fears' Czech often uses obavy. mít strach z + genitive = to be afraid of")
            PSYRow("bát se", "to be afraid", "+ genitive: Bojím se tmy. = I'm afraid of the dark. Present: bojím se, bojíš se...")
            PSYRow("úzkost", "anxiety", "feminine; also úzkosti in the plural = anxieties")
            PSYRow("mít úzkost / být úzkostný", "to be anxious", "Mám úzkost. = I feel anxious. úzkostný / úzkostná = anxious (as a trait)")
            PSYRow("panika", "panic")
            PSYRow("panikařit / propadnout panice", "to panic", "panikařit is everyday (Nepanikař! = Don't panic!); propadnout panice = to fall into panic")
            PSYRow("záchvat paniky / panická ataka", "panic attack", "both are used; panická ataka is the more clinical one")
            PSYRow("starost / obava", "a worry", "starosti (pl.) = worries, troubles")
            PSYRow("dělat si starosti / trápit se", "to worry", "Nedělej si starosti. = Don't worry. dělat si starosti o + accusative = to worry about")
            PSYRow("nervózní", "nervous", "soft adjective — same ending for all genders: Jsem nervózní.")

            // ── Body Symptoms ────────────────────────────────────────────
            PSYSection("Body Symptoms")
            PSYRow("pot", "sweat", "masculine")
            PSYRow("potit se", "to sweat", "Potím se. = I'm sweating.")
            PSYRow("nevolnost", "nausea", "everyday: Je mi zle. / Je mi špatně. = I feel sick.")
            PSYRow("dýchání / dýchat", "breathing / to breathe", "zhluboka dýchat = to breathe deeply")
            PSYRow("slzy", "tears", "singular slza")
            PSYRow("plakat / brečet", "to cry", "pláču, pláčeš... ; brečet is colloquial")
            PSYRow("smát se", "to laugh", "směju se / směji se")
            PSYRow("křičet / zakřičet", "to shout", "křičím, křičíš...")

            // ── Sleep ────────────────────────────────────────────────────
            PSYSection("Sleep")
            PSYRow("spánek / spát", "sleep / to sleep", "spím, spíš... ; poruchy spánku = sleep disorders")
            PSYRow("nespavost", "insomnia")
            PSYRow("probdělé noci", "sleepless nights", "probdělý = spent awake; also bezesné noci")
            PSYRow("Nemůžu usnout.", "I can't fall asleep.", "usínat / usnout = to fall asleep")
            PSYRow("budit se / probudit se", "to wake up", "Budím se ve tři ráno. = I wake up at three in the morning.")

            // ── Conditions and Problems ──────────────────────────────────
            PSYSection("Conditions and Problems")
            PSYRow("trauma", "trauma", "neuter, declines like téma: traumatu, traumata")
            PSYRow("porucha", "disorder", "obsedantně-kompulzivní porucha (OCD), úzkostná porucha = anxiety disorder")
            PSYRow("posedlost / obsese", "obsession", "posedlý + instrumental = obsessed with")
            PSYRow("zvyk / návyk", "habit", "zvyk = habit, custom; návyk = a (learned, often bad) habit, also addiction")
            PSYRow("deprese", "depression", "feminine, same form in sg. and pl.")
            PSYRow("smutek", "sadness", "smutný = sad")
            PSYRow("selhání / neúspěch", "failure", "selhání = failing, breakdown; neúspěch = lack of success")
            PSYRow("potíže / problémy", "trouble / issues, problems", "mít potíže se spánkem = to have trouble sleeping")
            PSYRow("nutkání", "urge, compulsion", "nutkání + infinitive: nutkání si umýt ruce = the urge to wash one's hands")
            PSYRow("potřeba", "need", "mít potřebu + infinitive = to feel a need to")
            PSYRow("nával", "rush, surge", "nával adrenalinu / emocí = a rush of adrenaline / emotions. A rush = hurry is spěch.")

            // ── Useful Verbs ─────────────────────────────────────────────
            PSYSection("Useful Verbs")
            PSYRow("říkat / říct", "to tell, to say", "říct někomu (dative) něco = to tell someone something")
            PSYRow("věřit", "to believe", "+ dative (person / thing): věřím ti; věřit v + accusative = believe in")
            PSYRow("myslet (si)", "to think", "myslet na + accusative = think about; myslím si, že... = I think that...")
            PSYRow("cítit (se)", "to feel", "cítit = to feel / smell something; cítit se = to feel (a state): Cítím se lépe.")
            PSYRow("soustředit se", "to concentrate", "+ na + accusative: Nemůžu se soustředit na práci.")
            PSYRow("pamatovat si / zapamatovat si", "to remember", "pamatovat si = keep in memory; zapamatovat si = memorize")
            PSYRow("zapomínat / zapomenout", "to forget", "zapomněl jsem (irregular past)")
            PSYRow("měnit / změnit", "to change", "měnit se / změnit se = to change (oneself)")
            PSYRow("pozměnit", "to alter", "change a little, modify")
            PSYRow("kontrola", "control, check", "mít něco pod kontrolou = to have something under control")
            PSYRow("ovládat / kontrolovat", "to control", "ovládat se = to control oneself; kontrolovat also = to check")
            PSYRow("fungovat", "to function", "funguju / funguji; normálně fungovat = to function normally")

            // ── Describing ───────────────────────────────────────────────
            PSYSection("Describing")
            PSYRow("optimistický / pesimistický", "optimistic / pessimistic", "also optimista / pesimista = an optimist / pessimist")
            PSYRow("něco dobrého / něco špatného", "something good / something bad", "after něco the adjective is genitive: něco nového, něco zajímavého")
            PSYRow("těžký / obtížný", "difficult", "těžký is everyday (also = heavy); obtížný more formal")
            PSYRow("neustálý / stálý", "constant", "neustálý = never stopping; stálý = steady, permanent. Adverb: neustále")
            PSYRow("denní / každodenní", "daily", "denní rutina = daily routine; každý den = every day")
            PSYRow("rutina", "routine")
            PSYRow("normální", "normal", "soft adjective — same ending for all genders")
            PSYRow("šílený / bláznivý", "crazy", "blázen = a crazy person (noun): Nejsem blázen. = I'm not crazy.")
            PSYRow("zvláštní / divný", "strange", "zvláštní = unusual, special; divný = weird")

            // ── In Therapy — Tools and Techniques ────────────────────────
            PSYSection("In Therapy — Tools and Techniques")
            PSYRow("nástroj / nástroje", "tool / tools")
            PSYRow("technika / techniky", "technique / techniques", "relaxační techniky = relaxation techniques")
            PSYRow("meditace", "meditation", "meditovat = to meditate")
            PSYRow("dechové cvičení", "breathing exercise", "plural: dechová cvičení")
            PSYRow("snížit úzkost", "to reduce anxiety", "snižovat / snížit = to reduce")
            PSYRow("zvládat stres", "to cope with stress", "zvládat / zvládnout = to manage, cope with")
            PSYRow("Jak se cítíte?", "How do you feel?")
            PSYRow("Odkdy to trvá?", "How long has this been going on?", "lit. 'Since when does it last?'")

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PSYSection(text: String) {
    Spacer(modifier = Modifier.height(20.dp))
    Text(text = text, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
    Spacer(modifier = Modifier.height(6.dp))
}

@Composable
private fun PSYNote(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        fontStyle = FontStyle.Italic,
        color = Color.Gray,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun PSYRow(czech: String, english: String, note: String = "") {
    Column(modifier = Modifier.padding(vertical = 3.dp)) {
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)) {
                    append(czech)
                }
                withStyle(SpanStyle(fontSize = 16.sp, color = Color.DarkGray)) {
                    append("  —  $english")
                }
            }
        )
        if (note.isNotEmpty()) {
            Text(
                text = note,
                fontSize = 13.sp,
                fontStyle = FontStyle.Italic,
                color = Color.Gray,
                modifier = Modifier.padding(start = 4.dp, top = 1.dp)
            )
        }
    }
}
