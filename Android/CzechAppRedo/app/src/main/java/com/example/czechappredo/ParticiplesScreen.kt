package com.example.czechappredo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParticiplesScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Participles", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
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
            PCPNote("A **participle** is a form of a verb that behaves like an adjective (\"a **written** letter\", \"a **sleeping** child\") or helps build a tense (\"I **have written**\").")
            PCPNote("Czech has two big families:")
            PCPRow("Passive participles", "příčestí trpné: what was DONE TO something (napsaný dopis = a written letter)")
            PCPRow("Active participles", "what someone/something DOES or DID: the l-form (psal), -ící adjectives (spící = sleeping), -vší adjectives and the old přechodníky")
            PCPNote("We start with the passive ones, because they are the most useful in everyday Czech (signs, news, the passive voice), and then move to the active ones.")

            // ══════════════════ PART A — PASSIVE ══════════════════
            PCPPart("Part A — Passive Participles (příčestí trpné)")

            PCPSection("1. How to Build Them — by Verb Type")
            PCPNote("The passive participle is built from the infinitive. There are three endings: **-án**, **-en** and **-t**. Which one depends on the verb type. (Here we show the short form, e.g. dělán. The long adjective form dělaný comes in section 5.)")

            PCPSub("-at → -án")
            PCPRow("dělat → dělán", "done / made")
            PCPRow("udělat → udělán", "done (finished)")
            PCPRow("psát → psán", "written (being written)")
            PCPRow("napsat → napsán", "written (finished)")
            PCPRow("zavolat → zavolán", "called")
            PCPRow("poslat → poslán", "sent")
            PCPRow("hrát → hrán", "played")
            PCPRow("přát → přán", "wished")

            PCPSub("-ovat → -ován")
            PCPRow("kupovat → kupován", "(being) bought")
            PCPRow("zkontrolovat → zkontrolován", "checked")
            PCPRow("pozorovat → pozorován", "observed")
            PCPRow("zorganizovat → zorganizován", "organised")
            PCPRow("milovat → milován", "loved")

            PCPSub("-it / -et / -ět → -en (often with a consonant change)")
            PCPNote("Before -en, the last consonant often softens: **t → c**, **d → z**, **s → š**, **z → ž**, **st → šť**. Learn them as pairs.")
            PCPRow("koupit → koupen", "bought")
            PCPRow("vrátit → vrácen", "returned  (t → c)")
            PCPRow("zaplatit → zaplacen", "paid  (t → c)")
            PCPRow("ztratit → ztracen", "lost  (t → c)")
            PCPRow("vyhodit → vyhozen", "thrown out  (d → z)")
            PCPRow("narodit se → narozen", "born  (d → z)")
            PCPRow("prosit → prošen", "asked / begged  (s → š)")
            PCPRow("nosit → nošen", "carried / worn  (s → š)")
            PCPRow("pustit → puštěn", "let go / switched on  (st → šť)")
            PCPRow("vidět → viděn", "seen")
            PCPRow("slyšet → slyšen", "heard")
            PCPRow("vyrobit → vyroben", "produced, manufactured")

            PCPSub("Consonant-stem verbs (-st, -ct, -ci) → -en")
            PCPRow("nést → nesen", "carried")
            PCPRow("vést → veden", "led")
            PCPRow("číst → čten", "read")
            PCPRow("péct → pečen", "baked  (k → č)")
            PCPRow("říct → řečen", "said  (k → č)")

            PCPSub("-nout → -nut (with a few -en exceptions)")
            PCPRow("zapomenout → zapomenut", "forgotten")
            PCPRow("rozhodnout → rozhodnut", "decided")
            PCPRow("zamknout → zamčen", "locked  (k → č, takes -en)")
            PCPRow("obléknout → oblečen", "dressed  (also obléknut)")
            PCPRow("tisknout → tištěn", "printed  (traditional; the newer tisknut is spreading)")

            PCPSub("-ít / -ýt / -out / -át (short root verbs) → -t")
            PCPRow("pít → pit,  vypít → vypit", "drunk")
            PCPRow("umýt → umyt", "washed")
            PCPRow("zabít → zabit", "killed")
            PCPRow("zakrýt → zakryt", "covered")
            PCPRow("zout → zut", "taken off (shoes)")
            PCPRow("ohřát → ohřát", "warmed up  (same form as the infinitive!)")
            PCPRow("začít → začat", "begun")
            PCPRow("vzít → vzat", "taken")

            PCPSub("-řít → -řen")
            PCPRow("otevřít → otevřen", "opened")
            PCPRow("zavřít → zavřen", "closed")
            PCPRow("zapřít → zapřen", "denied")

            PCPNote("See also: Verbs and Tenses → Passive Voice for more about choosing between -án, -en and -t.")

            PCPSection("2. Short Form + být = The Passive Voice")
            PCPNote("The short form agrees with the subject in gender and number, like the past tense does:")
            PCPTable(
                header = listOf("", "Singular", "Plural"),
                rows = listOf(
                    listOf("Masc. animate", "napsán / zaplacen", "napsáni / zaplaceni"),
                    listOf("Masc. inanimate", "napsán / zaplacen", "napsány / zaplaceny"),
                    listOf("Feminine", "napsána / zaplacena", "napsány / zaplaceny"),
                    listOf("Neuter", "napsáno / zaplaceno", "napsána / zaplacena")
                ),
                weights = listOf(1f, 1.2f, 1.2f)
            )
            PCPRow("Dům byl postaven v roce 1900.", "The house was built in 1900.")
            PCPRow("Dopis je už napsán.", "The letter is already written.")
            PCPRow("Faktura byla zaplacena.", "The invoice was paid.")
            PCPRow("Zloději byli zatčeni.", "The thieves were arrested.  (masc. anim. pl. -i)")
            PCPRow("Okna jsou zavřena.", "The windows are closed.  (neuter pl. -a)")
            PCPRow("Narodil jsem se / Jsem narozen v Praze.", "I was born in Prague.  (the first is the everyday way)")
            PCPRow("Film bude promítán v kině.", "The film will be shown in the cinema.")
            PCPSub("Aspect matters")
            PCPRow("Most byl stavěn deset let.", "The bridge was being built for ten years.  (imperfective = process)")
            PCPRow("Most byl postaven v roce 2010.", "The bridge was built (completed) in 2010.  (perfective = result)")
            PCPNote("In everyday speech Czechs prefer an active sentence or the se-passive (Dům se staví = The house is being built). The být-passive sounds formal: news, official texts, instructions.")

            PCPSection("3. The Neuter -o Form on Its Own — Signs and \"It Was …\"")
            PCPNote("The neuter short form (-áno / -eno / -to) is used with no subject at all. You see it on doors and signs everywhere:")
            PCPRow("Otevřeno", "Open")
            PCPRow("Zavřeno", "Closed")
            PCPRow("Vyprodáno", "Sold out")
            PCPRow("Obsazeno", "Occupied / Engaged (toilet, phone)")
            PCPRow("Zakázáno", "Forbidden")
            PCPRow("Rezervováno", "Reserved")
            PCPRow("Je zakázáno kouřit.", "Smoking is forbidden.")
            PCPRow("Bylo rozhodnuto, že…", "It was decided that…")
            PCPRow("Je dokázáno, že…", "It is proven that…")
            PCPRow("Je známo, že…", "It is known that…")
            PCPNote("Lookalike: **Hotovo!** (Done!) has the same -o, but it comes from the plain adjective hotový, not from a verb.")

            PCPSection("4. mít + Participle — \"I Have It Done\"")
            PCPNote("**mít** + the neuter participle describes a finished state that you \"have\". Very common in speech:")
            PCPRow("Mám zaplaceno.", "I've (already) paid.")
            PCPRow("Máme otevřeno do 18:00.", "We are open until 6 pm.")
            PCPRow("Máš uklizeno?", "Have you tidied up?")
            PCPRow("Mám uvařeno.", "I've got the cooking done.")
            PCPRow("Mám to napsané.", "I have it written down.  (long neuter form agreeing with \"to\")")
            PCPRow("Máme to zařízené.", "We have it arranged / sorted.")

            PCPSection("5. Long Form -ný / -ený / -tý — Passive Adjectives")
            PCPNote("Add the adjective ending to the participle and you get a normal adjective that goes **before a noun** and declines like mladý. Note: **-án** shortens to **-aný** (napsán → napsaný).")
            PCPRow("napsaný dopis", "a written letter")
            PCPRow("otevřené okno", "an open(ed) window")
            PCPRow("zavřený obchod", "a closed shop")
            PCPRow("vařené vejce", "a boiled egg")
            PCPRow("smažený sýr", "fried cheese")
            PCPRow("ztracený klíč", "a lost key")
            PCPRow("zakázané ovoce", "forbidden fruit")
            PCPRow("prodaný dům", "a sold house")
            PCPRow("umytá auta", "washed cars")
            PCPRow("zabitý drak", "a slain dragon")
            PCPRow("rozbitý telefon", "a broken phone")
            PCPRow("kupované pečivo", "shop-bought pastry (as opposed to home-made)")
            PCPRow("v zavřené místnosti", "in a closed room  (declined: locative)")
            PCPNote("Spoken Czech often uses the long form where written Czech uses the short one: **Je to zavřený.** (spoken) = **Je zavřeno.** (written) = It's closed.")

            PCPSection("6. Passive Participles as Nouns")
            PCPRow("obžalovaný", "the defendant (the accused)")
            PCPRow("raněný", "a wounded person")
            PCPRow("zatčený", "an arrested person")
            PCPRow("pozvaný", "an invited guest")
            PCPRow("milovaný / milovaná", "beloved (one)")
            PCPRow("vyvolený", "the chosen one")
            PCPRow("nezaměstnaný", "an unemployed person")

            // ══════════════════ PART B — ACTIVE ══════════════════
            PCPPart("Part B — Active Participles")

            PCPSection("1. The l-Participle (příčestí minulé)")
            PCPNote("You already use this one every day: it is the past tense form. Drop -t from the infinitive and add -l, with gender/number endings **-l, -la, -lo, -li, -ly, -la**.")
            PCPRow("dělat → dělal", "Dělal jsem to. = I did it.")
            PCPRow("být → byl", "Byla doma. = She was at home.")
            PCPRow("spát → spal", "long á shortens: spát → spal")
            PCPRow("nést → nesl,  moci → mohl,  říct → řekl", "consonant stems add -l directly")
            PCPRow("dělal bych", "I would do  (conditional = l-form + bych)")
            PCPNote("See also: Verbs and Tenses → Past Tense for the full rules.")

            PCPSection("2. -lý Adjectives — Something That Has Changed")
            PCPNote("Some verbs of change (wilting, freezing, falling…) turn their l-form into an adjective with **-lý**: \"something that has (by itself) become X\".")
            PCPRow("zvadnout → zvadlý", "zvadlá květina = a wilted flower")
            PCPRow("zmrznout → zmrzlý", "zmrzlé jezero = a frozen lake")
            PCPRow("uschnout → uschlý", "uschlý strom = a dried-up tree")
            PCPRow("spadnout → spadlý", "spadlé listí = fallen leaves")
            PCPRow("zkysnout → zkyslý", "zkyslé mléko = soured milk")
            PCPRow("opuchnout → opuchlý", "opuchlý kotník = a swollen ankle")
            PCPRow("zestárnout → zestárlý", "zestárlý muž = a man grown old")
            PCPRow("zbýt → zbylý", "zbylé peníze = the remaining money")
            PCPRow("vzniknout → vzniklý", "vzniklá situace = the situation that has arisen")
            PCPRow("minout → minulý", "minulý týden = last week  (now just an adjective)")
            PCPRow("dospět → dospělý", "dospělý = adult  (\"one who has grown up\")")
            PCPNote("Compare: **zmrzlý** (frozen by itself — active) vs **zmražený** (frozen by someone — passive): zmražená zelenina = frozen vegetables.")

            PCPSection("3. Present Active Adjectives -ící / -oucí — \"-ing\"")
            PCPNote("These mean \"who/which is doing X right now\". Take the **3rd person plural** (oni form) of an **imperfective** verb and add **-cí**:")
            PCPTable(
                header = listOf("Infinitive", "oni …", "Participle"),
                rows = listOf(
                    listOf("dělat", "dělají", "dělající"),
                    listOf("pracovat", "pracují", "pracující"),
                    listOf("mluvit", "mluví", "mluvící"),
                    listOf("spát", "spí", "spící"),
                    listOf("psát", "píšou / píší", "píšící"),
                    listOf("nést", "nesou", "nesoucí"),
                    listOf("jít", "jdou", "jdoucí"),
                    listOf("růst", "rostou", "rostoucí"),
                    listOf("vědět", "vědí", "vědoucí"),
                    listOf("být (future)", "budou", "budoucí")
                ),
                weights = listOf(1f, 1f, 1f)
            )
            PCPNote("Rule of thumb: **-ou → -oucí**, **-í → -ící** (dělají → dělající, mluví → mluvící).")
            PCPRow("spící dítě", "a sleeping child")
            PCPRow("mluvící papoušek", "a talking parrot")
            PCPRow("rostoucí ceny", "rising prices")
            PCPRow("následující den", "the following day")
            PCPRow("hořící dům", "a burning house")
            PCPRow("létající talíř", "a flying saucer")
            PCPRow("vroucí voda", "boiling water")
            PCPRow("budoucí manželka", "future wife  (budou → budoucí)")
            PCPRow("žena čekající na autobus", "a woman waiting for the bus  (can go after the noun with its own complement)")
            PCPSub("As nouns")
            PCPRow("vedoucí", "manager, head  (\"the one leading\", from vést)")
            PCPRow("cestující", "passenger")
            PCPRow("kupující / prodávající", "buyer / seller")
            PCPRow("vyučující", "teacher (official)")
            PCPRow("pracující", "working people")
            PCPRow("začínající", "beginner")
            PCPNote("Lookalike: **prací prášek** (washing powder) has a SHORT -í- and means \"for doing X\", not \"doing X\". See Verbs and Related Nouns, Adjectives, Adverbs → Purpose Adjectives.")

            PCPSection("4. Past Active Adjectives -vší / -ší — Bookish")
            PCPNote("\"Who/which HAS DONE X\". Built from **perfective** verbs. You will meet them in newspapers and literature, but almost never in speech.")
            PCPRow("udělat → udělavší", "having done")
            PCPRow("zvítězit → zvítězivší", "strana zvítězivší ve volbách = the party that won the election")
            PCPRow("vrátit se → vrátivší se", "vojáci vrátivší se z války = soldiers who returned from the war")
            PCPRow("přinést → přinesší", "having brought  (consonant stem: -ší)")
            PCPRow("zemřít → zemřevší", "deceased, having died")
            PCPNote("In normal speech use a **který** clause instead: strana, **která zvítězila** ve volbách.")

            PCPSection("5. Transgressives (přechodníky) — Old, But Not Dead")
            PCPNote("A transgressive is an adverb-like participle: \"(while) doing X\" or \"having done X\". They are archaic today, but you will meet them in literature, in jokes imitating old style, and in fixed phrases everybody uses.")
            PCPSub("Present transgressive (imperfective verbs) — \"while doing\"")
            PCPTable(
                header = listOf("Verb", "he", "she / it", "they"),
                rows = listOf(
                    listOf("dělat", "dělaje", "dělajíc", "dělajíce"),
                    listOf("nést", "nesa", "nesouc", "nesouce"),
                    listOf("prosit", "prose", "prosíc", "prosíce")
                ),
                weights = listOf(1f, 1f, 1f, 1f)
            )
            PCPRow("Sedě u okna, četl noviny.", "Sitting by the window, he read the newspaper.")
            PCPSub("Past transgressive (perfective verbs) — \"having done\"")
            PCPTable(
                header = listOf("Verb", "he", "she / it", "they"),
                rows = listOf(
                    listOf("udělat", "udělav", "udělavši", "udělavše"),
                    listOf("přinést", "přines", "přinesši", "přinesše")
                ),
                weights = listOf(1f, 1f, 1f, 1f)
            )
            PCPRow("Udělav úkol, šel ven.", "Having done his homework, he went out.")
            PCPNote("Today you would say: **Když udělal úkol, šel ven.**")
            PCPSub("Still alive in fixed phrases")
            PCPRow("chtě nechtě", "willy-nilly, like it or not")
            PCPRow("tak říkajíc", "so to speak")
            PCPRow("takřka", "almost, virtually  (lit. \"so saying\")")
            PCPRow("nehledě na + acc.", "regardless of")
            PCPRow("nemluvě o + loc.", "not to mention")
            PCPRow("počínaje … konče …", "starting with … ending with …")
            PCPRow("vyjma + gen./acc.", "except  (from vyjmout = to take out)")
            PCPRow("vleže, vsedě, vestoje", "lying down, sitting, standing  (frozen transgressives turned into adverbs)")

            // ══════════════════ SUMMARY ══════════════════
            PCPSection("Summary Table")
            PCPTable(
                header = listOf("Type", "Built from", "Ending", "Example", "Use"),
                rows = listOf(
                    listOf("Passive short", "infinitive", "-án, -en, -t", "dopis je napsán", "passive voice; formal"),
                    listOf("Passive long", "short passive + adj. ending", "-aný, -ený, -tý", "napsaný dopis", "adjective; everyday"),
                    listOf("Neuter, no subject", "short passive", "-áno, -eno, -to", "Zavřeno, Je zakázáno", "signs; \"it is …\""),
                    listOf("mít + passive", "short / long neuter", "-o / -é", "Mám zaplaceno", "finished state; spoken"),
                    listOf("l-participle", "infinitive minus -t", "-l, -la, -lo, -li, -ly", "dělal", "past tense, conditional"),
                    listOf("-lý adjective", "l-form of change verbs", "-lý", "zvadlá květina", "result of a change"),
                    listOf("Present active", "oni form, imperfective", "-ící, -oucí", "spící dítě", "\"-ing\"; common"),
                    listOf("Past active", "perfective verbs", "-vší, -ší", "strana zvítězivší", "bookish / news"),
                    listOf("Present transgressive", "imperfective verbs", "-a/-e, -c, -ce", "sedě, nesouc", "archaic; fixed phrases"),
                    listOf("Past transgressive", "perfective verbs", "-v, -vši, -vše", "udělav", "archaic")
                ),
                weights = listOf(1.1f, 1.2f, 1f, 1.1f, 1f),
                fontSize = 11
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

private fun pcpBold(text: String): AnnotatedString = buildAnnotatedString {
    val parts = text.split("**")
    parts.forEachIndexed { i, part ->
        if (i % 2 == 1) {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color.Black)) { append(part) }
        } else {
            append(part)
        }
    }
}

@Composable
private fun PCPPart(text: String) {
    Spacer(modifier = Modifier.height(24.dp))
    Text(
        text = text,
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        modifier = Modifier
            .fillMaxWidth()
            .background(ButtonBlue, RoundedCornerShape(8.dp))
            .padding(10.dp)
    )
}

@Composable
private fun PCPSection(text: String) {
    Spacer(modifier = Modifier.height(20.dp))
    Text(text = text, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
    Spacer(modifier = Modifier.height(6.dp))
}

@Composable
private fun PCPSub(text: String) {
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = text, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.Black)
    Spacer(modifier = Modifier.height(2.dp))
}

@Composable
private fun PCPNote(text: String) {
    Text(
        text = pcpBold(text),
        fontSize = 14.sp,
        color = Color.DarkGray,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

@Composable
private fun PCPRow(czech: String, explanation: String) {
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color.Black)) { append(czech) }
            withStyle(SpanStyle(color = Color.DarkGray)) { append("  —  $explanation") }
        },
        fontSize = 15.sp,
        modifier = Modifier.padding(vertical = 3.dp)
    )
}

@Composable
private fun PCPTable(
    header: List<String>,
    rows: List<List<String>>,
    weights: List<Float>? = null,
    fontSize: Int = 13
) {
    val w = weights ?: List(header.size) { 1f }
    Spacer(modifier = Modifier.height(6.dp))
    Column(modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray)) {
        Row(modifier = Modifier.fillMaxWidth().background(ButtonBlue)) {
            header.forEachIndexed { j, h ->
                Text(
                    text = h,
                    fontSize = fontSize.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.weight(w[j]).padding(5.dp)
                )
            }
        }
        rows.forEachIndexed { i, row ->
            Row(modifier = Modifier.fillMaxWidth().background(if (i % 2 == 0) Color.White else Color(0xFFF2F6FB))) {
                row.forEachIndexed { j, cell ->
                    Text(
                        text = cell,
                        fontSize = fontSize.sp,
                        fontWeight = if (j == 0) FontWeight.Bold else FontWeight.Normal,
                        color = Color.Black,
                        modifier = Modifier.weight(w[j]).padding(5.dp)
                    )
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(6.dp))
}
