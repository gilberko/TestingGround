package com.example.czechappredo

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

private val FPCases = listOf(
    "1. Nominativ", "2. Genitiv", "3. Dativ", "4. Akuzativ",
    "5. Vokativ", "6. Lokál", "7. Instrumentál"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FourteenPatternsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("14 Patterns Of Conjugation", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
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
            FPNote("Czech nouns change their ending in 7 cases, singular and plural. Grammar books organise all of this around 14 model nouns called **vzory** (patterns). Every regular noun declines like one of them, so once you know which pattern a noun belongs to, you know all of its 14 forms.")
            FPNote("Strictly speaking this is noun **declension** (skloňování); 'conjugation' is the word for verbs. In everyday talk both words are used, and the rest of this app also says 'Noun Conjugation'.")

            // ── Step 1 ─────────────────────────────────────────────
            FPSection("Step 1 — Gender, and Animate or Inanimate")
            FPNote("First ask: is the noun **masculine, feminine or neuter**? For masculine nouns ask one more question: is it **animate** (a person or an animal) or **inanimate** (a thing)? This splits the 14 patterns into 4 groups:")
            FPGroup("Masculine animate (4)", "pán · muž · předseda · soudce")
            FPGroup("Masculine inanimate (2)", "hrad · stroj")
            FPGroup("Feminine (4)", "žena · růže · píseň · kost")
            FPGroup("Neuter (4)", "město · moře · kuře · stavení")
            FPNote("4 + 2 + 4 + 4 = 14. Feminine and neuter nouns are not split by animate / inanimate — žena (a person) and kost (a thing) are both just feminine.")

            // ── Step 2 ─────────────────────────────────────────────
            FPSection("Step 2 — How Does the Word End?")
            FPNote("Inside each group, look at the ending of the basic form (nominative singular).")
            FPSub("A) It ends in a consonant → hard or soft")
            FPNote("**Hard** consonants: h, ch, k, r, d, t, n.  **Soft** consonants: ž, š, č, ř, c, j, ď, ť, ň.")
            FPRow("pán, hrad", "hard consonant → masculine animate / inanimate HARD pattern")
            FPRow("muž, stroj", "soft consonant → masculine animate / inanimate SOFT pattern")
            FPNote("Two catches:")
            FPNote("• The **'either' consonants** (obojetné): b, f, l, m, p, s, v, z can behave hard or soft. stůl → gen. **stolu** (like hrad), but cíl → gen. **cíle** (like stroj). For these the ending alone is not enough — check the genitive (see Other Ways To Tell, below).")
            FPNote("• **Feminine nouns ending in a consonant** (píseň, kost): hard / soft does not decide here. píseň → gen. **písně** (-e) but kost → gen. **kosti** (-i). This is learned per word, with some strong hints (-ost words → kost).")
            FPSub("B) It does not end in a consonant → mostly -a or -e")
            FPRow("předseda", "-a, masculine (a person) → předseda")
            FPRow("žena", "-a, feminine → žena")
            FPRow("soudce", "-e, masculine (a person) → soudce")
            FPRow("růže", "-e, feminine → růže")
            FPRow("moře / kuře", "-e, neuter → moře or kuře (see Step 3)")
            FPNote("Neuter adds two more vowel endings, so the full set is **-a, -e/-ě, -o, -í**:")
            FPRow("město", "-o, neuter → město")
            FPRow("stavení", "-í, neuter → stavení")
            FPNote("Notice that -e is shared by FOUR patterns (soudce, růže, moře, kuře) — that is why Step 1 (gender) always comes first.")

            FPSub("Summary — gender × ending → pattern")
            FPSummary("Masc. animate", "hard cons. → pán · soft cons. → muž · -a → předseda · -e → soudce")
            FPSummary("Masc. inanimate", "hard cons. → hrad · soft cons. → stroj")
            FPSummary("Feminine", "-a → žena · -e/-ě → růže · cons. + gen. -e → píseň · cons. + gen. -i → kost")
            FPSummary("Neuter", "-o → město · -e (stem stays) → moře · -e/-ě (stem grows) → kuře · -í → stavení")

            // ── Step 3 ─────────────────────────────────────────────
            FPSection("Step 3 — moře vs kuře (both neuter, both -e)")
            FPNote("**moře** has a **stable stem**: moř- never changes, only the ending after it changes.")
            FPNote("**kuře** has an **expanding stem**: in the singular it grows **-et-** (kuř**et**e), in the plural it grows **-at-** (kuř**at**a). Then ordinary endings come after it.")
            FPCompare(
                listOf(
                    Triple("Nom. sg", "moř**e**", "kuř**e**"),
                    Triple("Gen. sg", "moř**e**", "kuř**et**e"),
                    Triple("Dat. sg", "moř**i**", "kuř**et**i"),
                    Triple("Ins. sg", "moř**em**", "kuř**et**em"),
                    Triple("Nom. pl", "moř**e**", "kuř**at**a"),
                    Triple("Gen. pl", "moř**í**", "kuř**at**"),
                    Triple("Dat. pl", "moř**ím**", "kuř**at**ům"),
                    Triple("Ins. pl", "moř**i**", "kuř**at**y")
                )
            )
            FPNote("Other moře nouns (stable stem): pole (field) → pole, poli; srdce (heart) → srdce, srdci; letiště (airport) → na letišti; hřiště (playground); slunce (sun) → na slunci.")
            FPNote("Other kuře nouns (expanding stem) — mostly **young animals and beings**: kotě (kitten) → koťata; štěně (puppy) → štěňata; zvíře (animal) → zvířete, zvířata; prase (pig) → prasete, prasata; and a few things: rajče (tomato) → rajčata, koště (broom) → košťata.")
            FPNote("dítě (child) is kuře-type in the singular (dítěte, dítěti) but its plural **děti** is irregular and declines like kost (dětí, dětem, dětmi).")
            FPNote("Quick test: if the genitive singular **equals** the nominative (moře → moře), it is moře. If the genitive **grows a syllable** (kuře → kuřete), it is kuře.")

            // ── Is this method right? ──────────────────────────────
            FPSection("Is This Method Right?")
            FPCheck("✔", "Gender first, then animate / inanimate for masculine — correct, and it gives exactly 4 + 2 + 4 + 4 = 14.")
            FPCheck("✔", "Consonant ending = hard or soft — correct for most masculine nouns. Exceptions: the 'either' consonants (b f l m p s v z), and feminine consonant nouns (píseň vs kost), where the genitive decides.")
            FPCheck("◐", "Non-consonant ending = -a or -e — true for masculine and feminine, but neuter also has -o (město) and -í (stavení).")
            FPCheck("✔", "moře has a stable stem, kuře an expanding stem (-et- singular, -at- plural) — correct.")

            // ── Other ways ─────────────────────────────────────────
            FPSection("Other Ways To Tell the Pattern")
            FPSub("1. The genitive singular")
            FPNote("Czech dictionaries list every noun with its genitive: **kuře, -ete · kost, -i · píseň, -sně · stůl, stolu · cíl, -e**. The genitive settles almost every doubtful case: píseň vs kost, moře vs kuře, hrad vs stroj for the 'either' consonants.")
            FPSub("2. Meaning and suffixes")
            FPNote("• **-ost / -est** → kost: radost (joy), bolest (pain), also věc (thing), řeč (speech), noc (night).")
            FPNote("• **Young animals / beings in -e/-ě** → kuře.")
            FPNote("• **-í** (many made from verbs: stavení, cvičení, psaní; also nádraží, náměstí) → stavení.")
            FPNote("• **Masculine nouns in -a / -e are people**: předseda, kolega, turista → předseda; soudce, průvodce (guide), správce → soudce.")
            FPNote("• **Animate masculine** shows in the accusative: Vidím pána. (= genitive form) but Vidím hrad. (= nominative form).")
            FPSub("3. Mixing and variants")
            FPNote("Some nouns sit between two patterns: stať (article) → gen. stati or statě; pán-type nouns take -ovi or -u in dative / locative (pánovi / pánu). Patterns are models, not walls — but the vast majority of nouns follow one of them cleanly.")

            // ── History ────────────────────────────────────────────
            FPSection("Historical Background — Where the Patterns Come From")
            FPNote("The 14 vzory are a school system, but they continue the old noun classes ('stems') of Proto-Slavic, the common ancestor of Czech, Polish, Russian and the other Slavic languages:")
            FPRow("pán, hrad, město", "old o-stems — the 'hard' type")
            FPRow("muž, stroj, moře, stavení", "old jo- / je-stems — a j once followed the stem and softened it: *morje → moře, *mǫžь → muž")
            FPRow("žena, předseda", "old a-stems")
            FPRow("růže, soudce", "old ja-stems — the soft partner of the a-stems")
            FPRow("kost", "old i-stems")
            FPRow("píseň", "a newer, mixed type: in Old Czech some i-stem feminines (píseň itself, from *pěsnь) and some soft ja-stems that lost their final vowel came together and took soft růže-like endings (písně). That is why píseň and kost look alike and still waver (stati / statě).")
            FPNote("**Why kuře grows:** kuře comes from an old **nt-stem** (roughly *kurę, gen. *kuręte). Slavic dropped consonants at the end of words, so the nominative lost its -t-, but in every other case an ending followed and the -t- survived: kuř**et**e. The old nasal vowel ę developed differently depending on the next vowel: -e- in the singular (kuř**et**e) and -a- in the plural (kuř**at**a). moře never had a hidden consonant, so its stem never grows.")
            FPNote("Other fossils of old consonant stems: kámen (stone) → gen. **kamene** (n-stem; literary — colloquially kamenu), nebe (sky) → pl. **nebesa** (s-stem), slovo → old slovesa (still in sloveso = verb).")
            FPNote("(Historical background is from standard historical grammar; the modern patterns above are what you need for speaking.)")

            // ── Tables ─────────────────────────────────────────────
            FPSection("The 14 Patterns — Full Tables")
            FPGroupHeader("Masculine Animate")
            FPWord("pán  (lord / sir / gentleman)", "hard consonant ending, person / animal",
                listOf("pán", "pána", "pánovi / pánu", "pána", "pane", "pánovi / pánu", "pánem"),
                listOf("pánové / páni", "pánů", "pánům", "pány", "pánové / páni", "pánech", "pány"))
            FPWord("muž  (man / husband)", "soft consonant ending, person / animal",
                listOf("muž", "muže", "mužovi / muži", "muže", "muži", "mužovi / muži", "mužem"),
                listOf("muži / mužové", "mužů", "mužům", "muže", "muži / mužové", "mužích", "muži"))
            FPWord("předseda  (chairman)", "-a ending, person",
                listOf("předseda", "předsedy", "předsedovi", "předsedu", "předsedo", "předsedovi", "předsedou"),
                listOf("předsedové", "předsedů", "předsedům", "předsedy", "předsedové", "předsedech", "předsedy"))
            FPWord("soudce  (judge)", "-e ending, person",
                listOf("soudce", "soudce", "soudcovi / soudci", "soudce", "soudce", "soudcovi / soudci", "soudcem"),
                listOf("soudci / soudcové", "soudců", "soudcům", "soudce", "soudci / soudcové", "soudcích", "soudci"))

            FPGroupHeader("Masculine Inanimate")
            FPWord("hrad  (castle)", "hard consonant ending, thing",
                listOf("hrad", "hradu", "hradu", "hrad", "hrade", "hradě / hradu", "hradem"),
                listOf("hrady", "hradů", "hradům", "hrady", "hrady", "hradech", "hrady"))
            FPWord("stroj  (machine)", "soft consonant ending, thing",
                listOf("stroj", "stroje", "stroji", "stroj", "stroji", "stroji", "strojem"),
                listOf("stroje", "strojů", "strojům", "stroje", "stroje", "strojích", "stroji"))

            FPGroupHeader("Feminine")
            FPWord("žena  (woman / wife)", "-a ending",
                listOf("žena", "ženy", "ženě", "ženu", "ženo", "ženě", "ženou"),
                listOf("ženy", "žen", "ženám", "ženy", "ženy", "ženách", "ženami"))
            FPWord("růže  (rose)", "-e / -ě ending",
                listOf("růže", "růže", "růži", "růži", "růže", "růži", "růží"),
                listOf("růže", "růží", "růžím", "růže", "růže", "růžích", "růžemi"))
            FPWord("píseň  (song)", "consonant ending, genitive -e",
                listOf("píseň", "písně", "písni", "píseň", "písni", "písni", "písní"),
                listOf("písně", "písní", "písním", "písně", "písně", "písních", "písněmi"))
            FPWord("kost  (bone)", "consonant ending, genitive -i",
                listOf("kost", "kosti", "kosti", "kost", "kosti", "kosti", "kostí"),
                listOf("kosti", "kostí", "kostem", "kosti", "kosti", "kostech", "kostmi"))

            FPGroupHeader("Neuter")
            FPWord("město  (town / city)", "-o ending",
                listOf("město", "města", "městu", "město", "město", "městě / městu", "městem"),
                listOf("města", "měst", "městům", "města", "města", "městech", "městy"))
            FPWord("moře  (sea)", "-e ending, stable stem",
                listOf("moře", "moře", "moři", "moře", "moře", "moři", "mořem"),
                listOf("moře", "moří", "mořím", "moře", "moře", "mořích", "moři"))
            FPWord("kuře  (chick / chicken)", "-e ending, expanding stem kuřet- / kuřat-",
                listOf("kuře", "kuřete", "kuřeti", "kuře", "kuře", "kuřeti", "kuřetem"),
                listOf("kuřata", "kuřat", "kuřatům", "kuřata", "kuřata", "kuřatech", "kuřaty"))
            FPWord("stavení  (building / farmhouse)", "-í ending, most forms identical",
                listOf("stavení", "stavení", "stavení", "stavení", "stavení", "stavení", "stavením"),
                listOf("stavení", "stavení", "stavením", "stavení", "stavení", "staveních", "staveními"),
                lastWord = true)

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

private fun fpBold(text: String): AnnotatedString = buildAnnotatedString {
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
private fun FPSection(text: String) {
    Spacer(modifier = Modifier.height(20.dp))
    Text(text = text, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
    Spacer(modifier = Modifier.height(6.dp))
}

@Composable
private fun FPSub(text: String) {
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = text, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.Black)
    Spacer(modifier = Modifier.height(2.dp))
}

@Composable
private fun FPNote(text: String) {
    Text(
        text = fpBold(text),
        fontSize = 14.sp,
        color = Color.DarkGray,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

@Composable
private fun FPRow(czech: String, explanation: String) {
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
private fun FPGroup(label: String, nouns: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp)
            .background(Color(0xFFE3F2FD), RoundedCornerShape(8.dp))
            .padding(10.dp)
    ) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
        Text(text = nouns, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
    }
}

@Composable
private fun FPSummary(label: String, text: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(
            text = label,
            modifier = Modifier.weight(0.35f),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ButtonBlue
        )
        Text(text = text, modifier = Modifier.weight(0.65f), fontSize = 14.sp, color = Color.Black)
    }
    HorizontalDivider()
}

@Composable
private fun FPCompare(rows: List<Triple<String, String, String>>) {
    Spacer(modifier = Modifier.height(4.dp))
    Row(modifier = Modifier.fillMaxWidth()) {
        Text("Case", Modifier.weight(0.3f), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
        Text("moře (stable)", Modifier.weight(0.35f), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
        Text("kuře (expanding)", Modifier.weight(0.35f), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
    }
    HorizontalDivider(modifier = Modifier.padding(vertical = 3.dp))
    rows.forEach { (case, a, b) ->
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
            Text(case, Modifier.weight(0.3f), fontSize = 15.sp, color = Color.DarkGray)
            Text(fpBold(a), Modifier.weight(0.35f), fontSize = 15.sp, color = Color.DarkGray)
            Text(fpBold(b), Modifier.weight(0.35f), fontSize = 15.sp, color = Color.DarkGray)
        }
    }
    Spacer(modifier = Modifier.height(6.dp))
}

@Composable
private fun FPCheck(mark: String, text: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(
            text = mark,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = if (mark == "✔") Color(0xFF2E7D32) else Color(0xFFEF6C00),
            modifier = Modifier.width(28.dp)
        )
        Text(text = text, fontSize = 14.sp, color = Color.DarkGray)
    }
}

@Composable
private fun FPGroupHeader(text: String) {
    Spacer(modifier = Modifier.height(12.dp))
    Text(
        text = text.uppercase(),
        fontSize = 15.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Gray,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun FPWord(
    noun: String,
    type: String,
    sing: List<String>,
    plural: List<String>,
    lastWord: Boolean = false
) {
    Text(text = noun, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
    Text(text = type, fontSize = 13.sp, color = Color.Gray, fontStyle = FontStyle.Italic)
    Spacer(modifier = Modifier.height(8.dp))
    FPTable("Singular", sing)
    Spacer(modifier = Modifier.height(12.dp))
    FPTable("Plural", plural)
    Spacer(modifier = Modifier.height(20.dp))
    if (!lastWord) {
        HorizontalDivider(modifier = Modifier.padding(bottom = 20.dp))
    }
}

@Composable
private fun FPTable(label: String, forms: List<String>) {
    Text(text = label, fontSize = 13.sp, color = Color.Gray, fontStyle = FontStyle.Italic)
    Spacer(modifier = Modifier.height(4.dp))
    Row(modifier = Modifier.fillMaxWidth()) {
        Text("Case", Modifier.weight(1f), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
        Text("Form", Modifier.weight(0.8f), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
    }
    HorizontalDivider(modifier = Modifier.padding(vertical = 3.dp))
    FPCases.zip(forms).forEach { (caseName, form) ->
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
            Text(caseName, Modifier.weight(1f), fontSize = 15.sp, color = Color.DarkGray)
            Text(form, Modifier.weight(0.8f), fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}
