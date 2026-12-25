package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// More Elaborate Verb Examples: one full sentence per person, in present / past / ra7-future / 3am-continuous.
//
// Verb forms are "|"-separated, either 8 parts in this order:
//   I · you (m) · you (f) · you (pl) · he · she · we · they
// or 12 parts (when m and f really differ, e.g. participles and adjectives):
//   I m · I f · you m · you f · you pl m · you pl f · he · she · we m · we f · they m · they f
// A complement with no "|" is the same for every person.

private class EnV(val base: String, val s3: String, val past: String, val ing: String)

private class C(
    val ar: String, val pal: String, val en: String,
    val leb: String? = null,      // Lebanese arabizi, when it differs
    val lebAr: String? = null     // Lebanese Arabic, when it differs
)

private class T(
    val ar: String, val pal: String, val leb: String, val en: String, val c: C,
    val lebAr: String? = null     // Lebanese Arabic verb forms, when Lebanese uses another verb
)

private class EV(
    val key: String, val tr: String, val ar: String, val en: String,
    val intro: String,
    val present: T?, val past: T?, val future: T?, val cont: T?,
    val presentNote: String? = null, val pastNote: String? = null,
    val futureNote: String? = null, val contNote: String? = null
) {
    val label get() = "$tr — $ar — $en"
}

private data class EVRow(val label: String, val ar: String, val pal: String, val leb: String, val lebAr: String?, val en: String)

private fun join(a: String, b: String) = if (b.isBlank()) a else "$a $b"

private val SLOT8 = intArrayOf(0, 0, 1, 2, 3, 3, 4, 5, 6, 6, 7, 7)

private fun expand(s: String): List<String> {
    val p = s.split("|")
    return when (p.size) {
        12 -> p
        8 -> SLOT8.map { p[it] }
        1 -> List(12) { p[0] }
        else -> error("Elaborate verbs: expected 1, 8 or 12 forms, got ${p.size}: $s")
    }
}

private fun pre(prefix: String, forms: String): String =
    forms.split("|").joinToString("|") { prefix + it }

private fun enPres(e: EnV) = listOf(e.base, e.base, e.base, e.base, e.s3, e.s3, e.base, e.base).joinToString("|")
private fun enPast(e: EnV) = List(8) { e.past }.joinToString("|")
private fun enFut(e: EnV) = List(8) { "will ${e.base}" }.joinToString("|")
private fun enCont(e: EnV) = listOf("am", "are", "are", "are", "is", "is", "are", "are").joinToString("|") { "$it ${e.ing}" }

private val PRON_AR = "أنا|إنت|إنتِ|إنتو|هو|هي|إحنا|همّ".split("|")
private val PRON_PAL = "ana|inta|inti|intu|huwwe|hiyye|i7na|humme".split("|")
private val PRON_LEB = "ana|enta|enti|ento|huwwe|hiyye|ne7na|hinne".split("|")
private val PRON_LEB_AR = "أنا|إنت|إنتِ|إنتو|هو|هي|نحنا|هنّي".split("|")
private val PRON_EN = listOf("I", "You", "You", "You (all)", "He", "She", "We", "They")

private val SLOT_LABEL = listOf(
    "I (m)", "I (f)", "you (m)", "you (f)", "you, plural (m)", "you, plural (f)",
    "he / it (m)", "she / it (f)", "we (m)", "we (f)", "they (m)", "they (f)"
)
private val MERGED_LABEL = mapOf(
    0 to "I (m & f — same)", 4 to "you, plural (m & f — same)",
    8 to "we (m & f — same)", 10 to "they (m & f — same)"
)

// Regular verb: future = ra7 + form without b-; continuous = 3am + b-present (Pal) / 3am + form without b- (Leb).
private fun verb(
    key: String, tr: String, ar: String, en: String, intro: String, e: EnV,
    presAr: String, presPal: String, presLeb: String,
    subjAr: String, subjPal: String, subjLeb: String,
    pastAr: String, pastPal: String, pastLeb: String,
    cPres: C, cPast: C, cFut: C, cCont: C?,
    lebAr: Triple<String, String, String>? = null,   // Lebanese Arabic: present, form without b-, past
    contOverride: T? = null,
    presentNote: String? = null, pastNote: String? = null,
    futureNote: String? = null, contNote: String? = null
) = EV(
    key, tr, ar, en, intro,
    present = T(presAr, presPal, presLeb, enPres(e), cPres, lebAr?.first),
    past = T(pastAr, pastPal, pastLeb, enPast(e), cPast, lebAr?.third),
    future = T(pre("رح ", subjAr), pre("ra7 ", subjPal), pre("ra7 ", subjLeb), enFut(e), cFut, lebAr?.second?.let { pre("رح ", it) }),
    cont = contOverride ?: cCont?.let {
        T(pre("عم ", presAr), pre("3am ", presPal), pre("3am ", subjLeb), enCont(e), it, lebAr?.second?.let { s -> pre("عم ", s) })
    },
    presentNote = presentNote, pastNote = pastNote, futureNote = futureNote, contNote = contNote
)

// Participle used for "right now" (sitting / standing / sleeping / going): m and f differ even for "I".
private fun participle(ar: String, pal: String, leb: String, ing: String, c: C): T {
    fun twelve(m: String, f: String, pl: String) = listOf(m, f, m, f, pl, pl, m, f, pl, pl, pl, pl).joinToString("|")
    val a = ar.split("|"); val p = pal.split("|"); val l = leb.split("|")
    val en = listOf("am", "am", "are", "are", "are", "are", "is", "is", "are", "are", "are", "are").joinToString("|") { "$it $ing" }
    return T(twelve(a[0], a[1], a[2]), twelve(p[0], p[1], p[2]), twelve(l[0], l[1], l[2]), en, c)
}

private val EV_VERBS: List<EV> = listOf(
    // ───────────── to be ─────────────
    EV(
        key = "be", tr = "kaan · Leb keen", ar = "كان", en = "to be",
        intro = "Dictionary form **كان — kaan** (Leb **keen / ken**) = he was. In the present there is NO verb \"to be\" — just like Hebrew אני שמח. So the present table uses an adjective, and the adjective agrees: here **I (m)** and **I (f)** really differ.",
        present = T(
            ar = "مبسوط|مبسوطة|مبسوط|مبسوطة|مبسوطين|مبسوطين|مبسوط|مبسوطة|مبسوطين|مبسوطين|مبسوطين|مبسوطين",
            pal = "mabsuuT|mabsuuTa|mabsuuT|mabsuuTa|mabsuuTiin|mabsuuTiin|mabsuuT|mabsuuTa|mabsuuTiin|mabsuuTiin|mabsuuTiin|mabsuuTiin",
            leb = "mabsuuT|mabsuuTa|mabsuuT|mabsuuTa|mabsuuTiin|mabsuuTiin|mabsuuT|mabsuuTa|mabsuuTiin|mabsuuTiin|mabsuuTiin|mabsuuTiin",
            en = "am|am|are|are|are|are|is|is|are|are|are|are",
            c = C("اليوم", "el-yoom", "happy today", leb = "el-yom")
        ),
        presentNote = "No verb: **ana mabsuuT** = I (am) happy. For a group of women only, some speakers say mabsuuTaat, but mabsuuTiin for everyone is the everyday norm.",
        past = T(
            ar = "كنت|كنت|كنتي|كنتو|كان|كانت|كنّا|كانو",
            pal = "kunt|kunt|kunti|kuntu|kaan|kaanat|kunna|kaanu",
            leb = "ken(e)t|ken(e)t|kente|kento|keen|kenet|kenna|keeno",
            en = "was|were|were|were|was|was|were|were",
            c = C("بالبيت مبارح", "bil-beit mbaari7", "at home yesterday", leb = "bel-beit mbeere7")
        ),
        pastNote = "Lebanese says the long a as ee: keen, keeno. With an adjective, the adjective still agrees: kunt ta3baan (m) / ta3baane (f) — I was tired.",
        future = T(
            ar = "رح اكون|رح تكون|رح تكوني|رح تكونو|رح يكون|رح تكون|رح نكون|رح يكونو",
            pal = "ra7 akuun|ra7 tkuun|ra7 tkuuni|ra7 tkuunu|ra7 ykuun|ra7 tkuun|ra7 nkuun|ra7 ykuunu",
            leb = "ra7 kuun|ra7 tkuun|ra7 tkuune|ra7 tkuuno|ra7 ykuun|ra7 tkuun|ra7 nkuun|ra7 ykuuno",
            en = "will be|will be|will be|will be|will be|will be|will be|will be",
            c = C("بالبيت بكرا", "bil-beit bukra", "at home tomorrow", leb = "bel-beit bukra")
        ),
        cont = null,
        contNote = "Does not exist: there is no \"I am being\" with 3am. The b-form **bkuun / bakuun** means \"I'm (usually)\" or \"I'll be\": bakuun bil-beit es-saa3a sitte — I'll be home at six."
    ),

    // ───────────── to have ─────────────
    EV(
        key = "have", tr = "3indi · Leb 3ande", ar = "عندي", en = "to have",
        intro = "Not a real verb: **عند — 3ind** means \"at\", plus a pronoun ending: **3indi** = at me = I have — exactly like Hebrew יש לי. Lebanese says **3ande, 3andak…** (a instead of i). Negative: **ma 3indi** (Leb **ma 3ande**) = I don't have.",
        present = T(
            ar = "عندي|عندك|عندك|عندكم|عنده|عندها|عنّا|عندهم",
            pal = "3indi|3indak|3indik|3indkum|3indo|3inda|3inna|3indhum",
            leb = "3ande|3andak|3andik|3andkon|3ando|3anda|3anna|3andon",
            en = enPres(EnV("have", "has", "had", "having")),
            c = C("سيارة", "sayyaara", "a car")
        ),
        past = T(
            ar = pre("كان ", "عندي|عندك|عندك|عندكم|عنده|عندها|عنّا|عندهم"),
            pal = pre("kaan ", "3indi|3indak|3indik|3indkum|3indo|3inda|3inna|3indhum"),
            leb = pre("keen ", "3ande|3andak|3andik|3andkon|3ando|3anda|3anna|3andon"),
            en = enPast(EnV("have", "has", "had", "having")),
            c = C("سيارة زمان", "sayyaara zamaan", "a car back then")
        ),
        pastNote = "Past = kaan + 3indi. kaan does NOT change with the person (kaan 3indi, kaan 3inna…). Many speakers make it agree with the thing instead: kaanat 3indi sayyaara (sayyaara is f) — both are heard.",
        future = T(
            ar = pre("رح يكون ", "عندي|عندك|عندك|عندكم|عنده|عندها|عنّا|عندهم"),
            pal = pre("ra7 ykuun ", "3indi|3indak|3indik|3indkum|3indo|3inda|3inna|3indhum"),
            leb = pre("ra7 ykuun ", "3ande|3andak|3andik|3andkon|3ando|3anda|3anna|3andon"),
            en = enFut(EnV("have", "has", "had", "having")),
            c = C("سيارة جديدة", "sayyaara jdiide", "a new car")
        ),
        cont = null,
        contNote = "No continuous: 3indi already means \"I have (now)\". For \"I'm having (a meal / a party)\" Arabic uses another verb: 3am baakul (I'm eating), 3aamil 7afle (I'm throwing a party)."
    ),

    // ───────────── to want ─────────────
    EV(
        key = "want", tr = "biddi · Leb baddi", ar = "بدّي", en = "to want",
        intro = "Like 3indi, not a real verb: **بدّ — bidd** + pronoun ending. Palestinian **biddi, biddak…**, Lebanese **baddi, baddak…**. After it comes a noun (biddi 2ahwe — I want coffee) or a verb without b- (biddi aruu7 — I want to go). Negative: **ma biddi** / Leb **ma baddi**.",
        present = T(
            ar = "بدّي|بدّك|بدّك|بدكم|بدّه|بدها|بدنا|بدهم",
            pal = "biddi|biddak|biddik|biddkum|biddo|bidda|bidna|biddhum",
            leb = "baddi|baddak|baddik|baddkon|baddo|badda|badna|baddon",
            en = enPres(EnV("want", "wants", "wanted", "wanting")),
            c = C("قهوة", "2ahwe", "coffee")
        ),
        past = T(
            ar = pre("كان ", "بدّي|بدّك|بدّك|بدكم|بدّه|بدها|بدنا|بدهم"),
            pal = pre("kaan ", "biddi|biddak|biddik|biddkum|biddo|bidda|bidna|biddhum"),
            leb = pre("keen ", "baddi|baddak|baddik|baddkon|baddo|badda|badna|baddon"),
            en = enPast(EnV("want", "wants", "wanted", "wanting")),
            c = C("قهوة بس ما كان في", "2ahwe bass ma kaan fii", "coffee but there wasn't any", leb = "2ahwe bass ma keen fi")
        ),
        pastNote = "Past = kaan + biddi; kaan stays kaan for every person. kaan biddi aruu7 also means \"I was going to go / I meant to go\".",
        future = null,
        futureNote = "No real future: biddi already covers \"I'll want\" and plans (biddi asaafir bukra — I want to / I'm going to travel tomorrow). ra7 ykuun biddi exists but is rare.",
        cont = null,
        contNote = "No continuous: biddi already means \"I want (now)\"."
    ),

    // ───────────── to think ─────────────
    verb(
        key = "think", tr = "fakkar", ar = "فكّر", en = "to think",
        intro = "Dictionary form **فكّر — fakkar** = he thought. Noun: **فكرة — fikra** (idea). \"I think that…\" = **bafakkir inno…** (Leb **bfakker enno…**); Lebanese also says **ba3te2ed enno…** (I believe).",
        e = EnV("think", "thinks", "thought", "thinking"),
        presAr = "بفكّر|بتفكّر|بتفكّري|بتفكّرو|بيفكّر|بتفكّر|منفكّر|بيفكّرو",
        presPal = "bafakkir|btfakkir|btfakkri|btfakkru|bifakkir|btfakkir|bnfakkir|bifakkru",
        presLeb = "bfakker|btfakker|btfakkre|btfakkro|bifakker|btfakker|mnfakker|bifakkro",
        subjAr = "افكّر|تفكّر|تفكّري|تفكّرو|يفكّر|تفكّر|نفكّر|يفكّرو",
        subjPal = "afakkir|tfakkir|tfakkri|tfakkru|yfakkir|tfakkir|nfakkir|yfakkru",
        subjLeb = "fakker|tfakker|tfakkre|tfakkro|yfakker|tfakker|nfakker|yfakkro",
        pastAr = "فكّرت|فكّرت|فكّرتي|فكّرتو|فكّر|فكّرت|فكّرنا|فكّرو",
        pastPal = "fakkart|fakkart|fakkarti|fakkartu|fakkar|fakkarat|fakkarna|fakkaru",
        pastLeb = "fakkar(e)t|fakkar(e)t|fakkarte|fakkarto|fakkar|fakkaret|fakkarna|fakkaro",
        cPres = C("إنّو الفيلم حلو", "inno el-film 7ilu", "that the movie is good", leb = "enno el-film 7elo"),
        cPast = C("إنّو المطعم مسكّر", "inno el-maT3am msakkar", "that the restaurant was closed", leb = "enno el-maT3am msakkar"),
        cFut = C("بالموضوع بكرا", "bil-mawDuu3 bukra", "about it tomorrow", leb = "bel-mawDuu3 bukra"),
        cCont = C("بالموضوع هلّق", "bil-mawDuu3 halla2", "about it now", leb = "bel-mawDuu3 hala2"),
        pastNote = "fakkart inno… often means \"I thought that… (and I was wrong)\"."
    ),

    // ───────────── to go ─────────────
    verb(
        key = "go", tr = "raa7", ar = "راح", en = "to go",
        intro = "Dictionary form **راح — raa7** = he went. The \"rou7 / ruu7\" you hear is the stem: **biruu7** (he goes), **ruu7!** (go!). The future word **رح — ra7** actually comes from this verb.",
        e = EnV("go", "goes", "went", "going"),
        presAr = "بروح|بتروح|بتروحي|بتروحو|بيروح|بتروح|منروح|بيروحو",
        presPal = "baruu7|btruu7|btruu7i|btruu7u|biruu7|btruu7|bnruu7|biruu7u",
        presLeb = "bruu7|btruu7|btruu7e|btruu7o|byruu7|btruu7|mnruu7|byruu7o",
        subjAr = "اروح|تروح|تروحي|تروحو|يروح|تروح|نروح|يروحو",
        subjPal = "aruu7|truu7|truu7i|truu7u|yruu7|truu7|nruu7|yruu7u",
        subjLeb = "ruu7|truu7|truu7e|truu7o|yruu7|truu7|nruu7|yruu7o",
        pastAr = "رحت|رحت|رحتي|رحتو|راح|راحت|رحنا|راحو",
        pastPal = "ru7t|ru7t|ru7ti|ru7tu|raa7|raa7at|ru7na|raa7u",
        pastLeb = "re7(e)t|re7(e)t|re7te|re7to|raa7|raa7et|re7na|raa7o",
        cPres = C("عالسوق كل يوم", "3as-suu2 kull yoom", "to the market every day", leb = "3as-suu2 kell yom"),
        cPast = C("عالبحر مبارح", "3al-ba7r mbaari7", "to the beach yesterday", leb = "3al-ba7er mbeere7"),
        cFut = C("عبيروت بكرا", "3a-beiruut bukra", "to Beirut tomorrow"),
        cCont = null,
        contOverride = participle(
            "رايح|رايحة|رايحين", "raayi7|raay7a|raay7iin", "raaye7|raay7a|raay7iin", "going",
            C("عالشغل هلّق", "3ash-shughl halla2", "to work now", leb = "3ash-shoghl hala2")
        ),
        contNote = "\"I'm going (right now / on my way)\" uses the participle **raayi7 / raay7a / raay7iin**, not 3am — so here a man and a woman say \"I\" differently. 3am baruu7 means \"I've been going (lately)\": 3am baruu7 3an-naadi kull yoom."
    ),

    // ───────────── to buy ─────────────
    verb(
        key = "buy", tr = "ishtara · Leb shtara", ar = "اشترى", en = "to buy",
        intro = "Dictionary form **اشترى — ishtara** (Leb **shtara**) = he bought. Its last letter is a vowel, so **you (m)** and **you (f)** sound the same in the present: btishtri (Leb bteshtere).",
        e = EnV("buy", "buys", "bought", "buying"),
        presAr = "بشتري|بتشتري|بتشتري|بتشترو|بيشتري|بتشتري|منشتري|بيشترو",
        presPal = "bashtri|btishtri|btishtri|btishtru|bishtri|btishtri|bnishtri|bishtru",
        presLeb = "beshtere|bteshtere|bteshtere|bteshtero|byeshtere|bteshtere|mneshtere|byeshtero",
        subjAr = "اشتري|تشتري|تشتري|تشترو|يشتري|تشتري|نشتري|يشترو",
        subjPal = "ashtri|tishtri|tishtri|tishtru|yishtri|tishtri|nishtri|yishtru",
        subjLeb = "eshtere|teshtere|teshtere|teshtero|yeshtere|teshtere|neshtere|yeshtero",
        pastAr = "اشتريت|اشتريت|اشتريتي|اشتريتو|اشترى|اشترت|اشترينا|اشترو",
        pastPal = "ishtareit|ishtareit|ishtareiti|ishtareitu|ishtara|ishtarat|ishtareina|ishtaru",
        pastLeb = "shtareit|shtareit|shtareite|shtareito|shtara|shtaret|shtareina|shtaro",
        cPres = C("خبز كل يوم", "khubz kull yoom", "bread every day", leb = "khebez kell yom"),
        cPast = C("سيارة جديدة مبارح", "sayyaara jdiide mbaari7", "a new car yesterday", leb = "sayyaara jdiide mbeere7"),
        cFut = C("هدية بكرا", "hdiyye bukra", "a present tomorrow"),
        cCont = C("خضرة هلّق", "khuDra halla2", "vegetables now", leb = "khoDra hala2")
    ),

    // ───────────── to sell ─────────────
    verb(
        key = "sell", tr = "baa3", ar = "باع", en = "to sell",
        intro = "Dictionary form **باع — baa3** = he sold. A hollow verb like raa7: the long vowel shortens in the past (bi3t, Leb be3t). Careful: **بعت — ba3att** (with a doubled t) means \"I sent\" — a different verb.",
        e = EnV("sell", "sells", "sold", "selling"),
        presAr = "ببيع|بتبيع|بتبيعي|بتبيعو|بيبيع|بتبيع|منبيع|بيبيعو",
        presPal = "babii3|btbii3|btbii3i|btbii3u|bibii3|btbii3|bnbii3|bibii3u",
        presLeb = "bbii3|btbii3|btbii3e|btbii3o|bibii3|btbii3|mnbii3|bibii3o",
        subjAr = "ابيع|تبيع|تبيعي|تبيعو|يبيع|تبيع|نبيع|يبيعو",
        subjPal = "abii3|tbii3|tbii3i|tbii3u|ybii3|tbii3|nbii3|ybii3u",
        subjLeb = "bii3|tbii3|tbii3e|tbii3o|ybii3|tbii3|nbii3|ybii3o",
        pastAr = "بعت|بعت|بعتي|بعتو|باع|باعت|بعنا|باعو",
        pastPal = "bi3t|bi3t|bi3ti|bi3tu|baa3|baa3at|bi3na|baa3u",
        pastLeb = "be3(e)t|be3(e)t|be3te|be3to|baa3|baa3et|be3na|baa3o",
        cPres = C("فواكه بالسوق", "fawaake bis-suu2", "fruit at the market", leb = "fawaake bes-suu2"),
        cPast = C("السيارة القديمة", "es-sayyaara el-2adiime", "the old car"),
        cFut = C("البيت السنة الجاية", "el-beit es-sane ej-jaaye", "the house next year", leb = "el-beit es-sene ej-jeye"),
        cCont = C("غراض عالإنترنت", "ghraaD 3al-internet", "things online", leb = "gharaaD 3al-internet")
    ),

    // ───────────── to open ─────────────
    verb(
        key = "open", tr = "fata7", ar = "فتح", en = "to open",
        intro = "Dictionary form **فتح — fata7** = he opened. The opposite, \"to close\", is **سكّر — sakkar**, and \"closed\" is **msakkar**; \"open\" (adjective) is **مفتوح — maftuu7** (Hebrew פתוח — same root).",
        e = EnV("open", "opens", "opened", "opening"),
        presAr = "بفتح|بتفتح|بتفتحي|بتفتحو|بيفتح|بتفتح|منفتح|بيفتحو",
        presPal = "bafta7|btifta7|btifta7i|btifta7u|bifta7|btifta7|bnifta7|bifta7u",
        presLeb = "befta7|btefta7|btefta7e|btefta7o|byefta7|btefta7|mnefta7|byefta7o",
        subjAr = "افتح|تفتح|تفتحي|تفتحو|يفتح|تفتح|نفتح|يفتحو",
        subjPal = "afta7|tifta7|tifta7i|tifta7u|yifta7|tifta7|nifta7|yifta7u",
        subjLeb = "efta7|tefta7|tefta7e|tefta7o|yefta7|tefta7|nefta7|yefta7o",
        pastAr = "فتحت|فتحت|فتحتي|فتحتو|فتح|فتحت|فتحنا|فتحو",
        pastPal = "fata7t|fata7t|fata7ti|fata7tu|fata7|fat7at|fata7na|fat7u",
        pastLeb = "fata7(e)t|fata7(e)t|fata7te|fata7to|fata7|fat7et|fata7na|fat7o",
        cPres = C("الشبّاك كل صبح", "esh-shubbaak kull Sub7", "the window every morning", leb = "esh-shebbaak kell Sob7"),
        cPast = C("الباب للضيوف", "el-baab liD-Dyuuf", "the door for the guests", leb = "el-beeb liD-Dyuuf"),
        cFut = C("محل جديد بكرا", "ma7all jdiid bukra", "a new shop tomorrow"),
        cCont = C("الهدية هلّق", "el-hdiyye halla2", "the present now", leb = "el-hdiyye hala2")
    ),

    // ───────────── to see ─────────────
    verb(
        key = "see", tr = "shaaf", ar = "شاف", en = "to see",
        intro = "Dictionary form **شاف — shaaf** = he saw. It also means \"to look / check\": **shuuf!** = look! **ra7 nshuuf** = we'll see. Hollow verb: past shuft (Leb shefet).",
        e = EnV("see", "sees", "saw", "looking at"),
        presAr = "بشوف|بتشوف|بتشوفي|بتشوفو|بيشوف|بتشوف|منشوف|بيشوفو",
        presPal = "bashuuf|btshuuf|btshuufi|btshuufu|bishuuf|btshuuf|bnshuuf|bishuufu",
        presLeb = "bshuuf|btshuuf|btshuufe|btshuufo|bishuuf|btshuuf|mnshuuf|bishuufo",
        subjAr = "اشوف|تشوف|تشوفي|تشوفو|يشوف|تشوف|نشوف|يشوفو",
        subjPal = "ashuuf|tshuuf|tshuufi|tshuufu|yshuuf|tshuuf|nshuuf|yshuufu",
        subjLeb = "shuuf|tshuuf|tshuufe|tshuufo|yshuuf|tshuuf|nshuuf|yshuufo",
        pastAr = "شفت|شفت|شفتي|شفتو|شاف|شافت|شفنا|شافو",
        pastPal = "shuft|shuft|shufti|shuftu|shaaf|shaafat|shufna|shaafu",
        pastLeb = "shefet|shefet|shefte|shefto|shaaf|shaafet|shefna|shaafo",
        cPres = C("البحر من الشبّاك", "el-ba7r min esh-shubbaak", "the sea from the window", leb = "el-ba7er men esh-shebbaak"),
        cPast = C("فيلم حلو مبارح", "film 7ilu mbaari7", "a good movie yesterday", leb = "film 7elo mbeere7"),
        cFut = C("المدير بكرا", "el-mudiir bukra", "the manager tomorrow"),
        cCont = C("الصور هلّق", "eS-Suwar halla2", "the photos now", leb = "eS-Sowar hala2"),
        contNote = "3am bashuuf = \"I'm looking at / checking\" right now (English \"I'm seeing\" sounds odd, so the English says \"looking at\")."
    ),

    // ───────────── to talk ─────────────
    verb(
        key = "talk", tr = "7aka", ar = "حكى", en = "to talk / speak",
        intro = "Dictionary form **حكى — 7aka** = he talked / spoke / told. Used for languages too: **bti7ki 3arabi?** = do you speak Arabic? Like ishtara, it ends in a vowel, so **you (m)** and **you (f)** sound the same in the present.",
        e = EnV("speak", "speaks", "spoke", "speaking"),
        presAr = "بحكي|بتحكي|بتحكي|بتحكو|بيحكي|بتحكي|منحكي|بيحكو",
        presPal = "ba7ki|bti7ki|bti7ki|bti7ku|bi7ki|bti7ki|bni7ki|bi7ku",
        presLeb = "be7ke|bte7ke|bte7ke|bte7ko|bye7ke|bte7ke|mne7ke|bye7ko",
        subjAr = "احكي|تحكي|تحكي|تحكو|يحكي|تحكي|نحكي|يحكو",
        subjPal = "a7ki|ti7ki|ti7ki|ti7ku|yi7ki|ti7ki|ni7ki|yi7ku",
        subjLeb = "e7ke|te7ke|te7ke|te7ko|ye7ke|te7ke|ne7ke|ye7ko",
        pastAr = "حكيت|حكيت|حكيتي|حكيتو|حكى|حكت|حكينا|حكو",
        pastPal = "7akeit|7akeit|7akeiti|7akeitu|7aka|7akat|7akeina|7aku",
        pastLeb = "7akeit|7akeit|7akeite|7akeito|7aka|7aket|7akeina|7ako",
        cPres = C("عربي منيح", "3arabi mnii7", "Arabic well", leb = "3arabe mnii7"),
        cPast = C("مع المدير مبارح", "ma3 el-mudiir mbaari7", "with the manager yesterday", leb = "ma3 el-mudiir mbeere7"),
        cFut = C("مع المعلّم بكرا", "ma3 el-m3allim bukra", "with the teacher tomorrow", leb = "ma3 el-m3allem bukra"),
        cCont = C("عالتلفون هلّق", "3at-talifoon halla2", "on the phone now", leb = "3at-telefon hala2")
    ),

    // ───────────── to listen ─────────────
    verb(
        key = "listen", tr = "simi3 · Leb seme3", ar = "سمع", en = "to listen / hear",
        intro = "Dictionary form **سمع — simi3** (Leb **seme3**) = he heard / listened. One verb covers both \"hear\" and \"listen to\" (Hebrew שמע — same root). **isma3!** (Leb **sma3!**) = listen! For music, the thing comes straight after the verb: basma3 musiiqa.",
        e = EnV("listen", "listens", "listened", "listening"),
        presAr = "بسمع|بتسمع|بتسمعي|بتسمعو|بيسمع|بتسمع|منسمع|بيسمعو",
        presPal = "basma3|btisma3|btisma3i|btisma3u|bisma3|btisma3|bnisma3|bisma3u",
        presLeb = "besma3|btesma3|btesma3e|btesma3o|byesma3|btesma3|mnesma3|byesma3o",
        subjAr = "اسمع|تسمع|تسمعي|تسمعو|يسمع|تسمع|نسمع|يسمعو",
        subjPal = "asma3|tisma3|tisma3i|tisma3u|yisma3|tisma3|nisma3|yisma3u",
        subjLeb = "esma3|tesma3|tesma3e|tesma3o|yesma3|tesma3|nesma3|yesma3o",
        pastAr = "سمعت|سمعت|سمعتي|سمعتو|سمع|سمعت|سمعنا|سمعو",
        pastPal = "smi3t|smi3t|smi3ti|smi3tu|simi3|sim3at|smi3na|sim3u",
        pastLeb = "sme3(e)t|sme3(e)t|sme3te|sme3to|seme3|sem3et|sme3na|sem3o",
        cPres = C("موسيقى بالسيارة", "musiiqa bis-sayyaara", "to music in the car", leb = "musii2a bes-sayyaara"),
        cPast = C("الأخبار مبارح", "el-akhbaar mbaari7", "to the news yesterday", leb = "el-akhbaar mbeere7"),
        cFut = C("فيروز بكرا", "fayruuz bukra", "to Fairuz tomorrow"),
        cCont = C("بودكاست هلّق", "podcast halla2", "to a podcast now", leb = "podcast hala2")
    ),

    // ───────────── to watch ─────────────
    verb(
        key = "watch", tr = "tfarraj", ar = "تفرّج", en = "to watch",
        intro = "Dictionary form **تفرّج — tfarraj** = he watched, used with **3ala / 3a** (on): tfarraj 3al-film. Palestinians also simply say **shaaf** (saw) a movie. Same in Lebanon: **tfarraj 3a…**. Another verb, **حضر — 7iDir**, also means watch and takes no preposition: ba7Dar telfizyoon (see its own button).",
        e = EnV("watch", "watches", "watched", "watching"),
        presAr = "بتفرّج|بتتفرّج|بتتفرّجي|بتتفرّجو|بيتفرّج|بتتفرّج|منتفرّج|بيتفرّجو",
        presPal = "batfarraj|btitfarraj|btitfarraji|btitfarraju|bitfarraj|btitfarraj|bnitfarraj|bitfarraju",
        presLeb = "betfarraj|btetfarraj|btetfarraje|btetfarrajo|byetfarraj|btetfarraj|mnetfarraj|byetfarrajo",
        subjAr = "اتفرّج|تتفرّج|تتفرّجي|تتفرّجو|يتفرّج|تتفرّج|نتفرّج|يتفرّجو",
        subjPal = "atfarraj|titfarraj|titfarraji|titfarraju|yitfarraj|titfarraj|nitfarraj|yitfarraju",
        subjLeb = "etfarraj|tetfarraj|tetfarraje|tetfarrajo|yetfarraj|tetfarraj|netfarraj|yetfarrajo",
        pastAr = "تفرّجت|تفرّجت|تفرّجتي|تفرّجتو|تفرّج|تفرّجت|تفرّجنا|تفرّجو",
        pastPal = "tfarrajt|tfarrajt|tfarrajti|tfarrajtu|tfarraj|tfarrajat|tfarrajna|tfarraju",
        pastLeb = "tfarraj(e)t|tfarraj(e)t|tfarrajte|tfarrajto|tfarraj|tfarrajet|tfarrajna|tfarrajo",
        cPres = C("عالتلفزيون كل ليلة", "3at-talfizyoon kull leile", "TV every night", leb = "3at-televizyon kell leile"),
        cPast = C("عفيلم مبارح", "3a film mbaari7", "a movie yesterday", leb = "3a film mbeere7"),
        cFut = C("عالمباراة بكرا", "3al-mabaraa bukra", "the match tomorrow", leb = "3al-match bukra"),
        cCont = C("عمسلسل هلّق", "3a musalsal halla2", "a series now", leb = "3a mosalsal hala2")
    ),

    // ───────────── to make ─────────────
    verb(
        key = "make", tr = "3imil · Leb 3emel", ar = "عمل", en = "to make / do",
        intro = "Dictionary form **عمل — 3imil** (Leb **3emel**) = he made / did. The everyday \"what are you doing?\" is this verb: **shu 3am bti3mal?** (Leb **shu 3am ta3mel?**). Palestinian has a in the present (ba3mal), Lebanese e (ba3mel).",
        e = EnV("make", "makes", "made", "making"),
        presAr = "بعمل|بتعمل|بتعملي|بتعملو|بيعمل|بتعمل|منعمل|بيعملو",
        presPal = "ba3mal|bti3mal|bti3mali|bti3malu|bi3mal|bti3mal|bni3mal|bi3malu",
        presLeb = "ba3mel|bta3mel|bta3mle|bta3mlo|bya3mel|bta3mel|mna3mel|bya3mlo",
        subjAr = "اعمل|تعمل|تعملي|تعملو|يعمل|تعمل|نعمل|يعملو",
        subjPal = "a3mal|ti3mal|ti3mali|ti3malu|yi3mal|ti3mal|ni3mal|yi3malu",
        subjLeb = "a3mel|ta3mel|ta3mle|ta3mlo|ya3mel|ta3mel|na3mel|ya3mlo",
        pastAr = "عملت|عملت|عملتي|عملتو|عمل|عملت|عملنا|عملو",
        pastPal = "3milt|3milt|3milti|3miltu|3imil|3imlat|3milna|3imlu",
        pastLeb = "3mel(e)t|3mel(e)t|3melte|3melto|3emel|3emlet|3melna|3emlo",
        cPres = C("قهوة كل صبح", "2ahwe kull Sub7", "coffee every morning", leb = "2ahwe kell Sob7"),
        cPast = C("كيكة مبارح", "keike mbaari7", "a cake yesterday", leb = "keike mbeere7"),
        cFut = C("عشا بكرا", "3asha bukra", "dinner tomorrow"),
        cCont = C("سلطة هلّق", "salaTa halla2", "a salad now", leb = "salaTa hala2")
    ),

    // ───────────── to eat ─────────────
    verb(
        key = "eat", tr = "akal", ar = "أكل", en = "to eat",
        intro = "Dictionary form **أكل — akal** = he ate (Hebrew אכל — same root). The noun **akl** (Leb **akel**) = food. Imperative drops the a-: **kul!** (Leb **kool!**) = eat!",
        e = EnV("eat", "eats", "ate", "eating"),
        presAr = "باكل|بتاكل|بتاكلي|بتاكلو|بياكل|بتاكل|مناكل|بياكلو",
        presPal = "baakul|btaakul|btaakli|btaaklu|byaakul|btaakul|bnaakul|byaaklu",
        presLeb = "baakol|btaakol|btaakle|btaaklo|byaakol|btaakol|mnaakol|byaaklo",
        subjAr = "آكل|تاكل|تاكلي|تاكلو|ياكل|تاكل|ناكل|ياكلو",
        subjPal = "aakul|taakul|taakli|taaklu|yaakul|taakul|naakul|yaaklu",
        subjLeb = "aakol|taakol|taakle|taaklo|yaakol|taakol|naakol|yaaklo",
        pastAr = "أكلت|أكلت|أكلتي|أكلتو|أكل|أكلت|أكلنا|أكلو",
        pastPal = "akalt|akalt|akalti|akaltu|akal|akalat|akalna|akalu",
        pastLeb = "akal(e)t|akal(e)t|akalte|akalto|akal|akalet|akalna|akalo",
        cPres = C("فلافل كل جمعة", "falaafel kull jum3a", "falafel every Friday", leb = "falaafel kell jem3a"),
        cPast = C("بمطعم لبناني مبارح", "b-maT3am libnaani mbaari7", "at a Lebanese restaurant yesterday", leb = "b-maT3am lebneene mbeere7"),
        cFut = C("بالبيت بكرا", "bil-beit bukra", "at home tomorrow", leb = "bel-beit bukra"),
        cCont = C("فطور هلّق", "fuTuur halla2", "breakfast now", leb = "terwii2a hala2", lebAr = "ترويقة هلّق"),
        contNote = "Breakfast: Palestinian **فطور — fuTuur**, Lebanese **ترويقة — terwii2a**."
    ),

    // ───────────── to drink ─────────────
    verb(
        key = "drink", tr = "shirib · Leb shereb", ar = "شرب", en = "to drink",
        intro = "Dictionary form **شرب — shirib** (Leb **shereb**) = he drank. The vowel changes: past has i (shirib), present has a (bashrab). **shirib** is also used for smoking: bashrab sajaayer.",
        e = EnV("drink", "drinks", "drank", "drinking"),
        presAr = "بشرب|بتشرب|بتشربي|بتشربو|بيشرب|بتشرب|منشرب|بيشربو",
        presPal = "bashrab|btishrab|btishrabi|btishrabu|bishrab|btishrab|bnishrab|bishrabu",
        presLeb = "beshrab|bteshrab|bteshrabe|bteshrabo|byeshrab|bteshrab|mneshrab|byeshrabo",
        subjAr = "اشرب|تشرب|تشربي|تشربو|يشرب|تشرب|نشرب|يشربو",
        subjPal = "ashrab|tishrab|tishrabi|tishrabu|yishrab|tishrab|nishrab|yishrabu",
        subjLeb = "eshrab|teshrab|teshrabe|teshrabo|yeshrab|teshrab|neshrab|yeshrabo",
        pastAr = "شربت|شربت|شربتي|شربتو|شرب|شربت|شربنا|شربو",
        pastPal = "shribt|shribt|shribti|shribtu|shirib|shirbat|shribna|shirbu",
        pastLeb = "shreb(e)t|shreb(e)t|shrebte|shrebto|shereb|sherbet|shrebna|sherbo",
        cPres = C("شاي بعد الأكل", "shaay ba3d el-akl", "tea after the meal", leb = "shay ba3d el-akel"),
        cPast = C("قهوة مع الجيران مبارح", "2ahwe ma3 ej-jiiraan mbaari7", "coffee with the neighbours yesterday", leb = "2ahwe ma3 ej-jiraan mbeere7"),
        cFut = C("عصير بكرا", "3aSiir bukra", "juice tomorrow"),
        cCont = C("مي هلّق", "mayy halla2", "water now", leb = "may hala2")
    ),

    // ───────────── to work ─────────────
    verb(
        key = "work", tr = "ishtaghal · Leb shtaghal", ar = "اشتغل", en = "to work",
        intro = "Dictionary form **اشتغل — ishtaghal** (Leb **shtaghal**) = he worked. Noun: **شغل — shughl** (Leb **shoghl**) = work / job. It also means \"to function\": el-makiine ma btishtghil — the machine doesn't work.",
        e = EnV("work", "works", "worked", "working"),
        presAr = "بشتغل|بتشتغل|بتشتغلي|بتشتغلو|بيشتغل|بتشتغل|منشتغل|بيشتغلو",
        presPal = "bashtghil|btishtghil|btishtghili|btishtghilu|bishtghil|btishtghil|bnishtghil|bishtghilu",
        presLeb = "beshteghel|bteshteghel|bteshteghle|bteshteghlo|byeshteghel|bteshteghel|mneshteghel|byeshteghlo",
        subjAr = "اشتغل|تشتغل|تشتغلي|تشتغلو|يشتغل|تشتغل|نشتغل|يشتغلو",
        subjPal = "ashtghil|tishtghil|tishtghili|tishtghilu|yishtghil|tishtghil|nishtghil|yishtghilu",
        subjLeb = "eshteghel|teshteghel|teshteghle|teshteghlo|yeshteghel|teshteghel|neshteghel|yeshteghlo",
        pastAr = "اشتغلت|اشتغلت|اشتغلتي|اشتغلتو|اشتغل|اشتغلت|اشتغلنا|اشتغلو",
        pastPal = "ishtaghalt|ishtaghalt|ishtaghalti|ishtaghaltu|ishtaghal|ishtaghalat|ishtaghalna|ishtaghalu",
        pastLeb = "shtaghal(e)t|shtaghal(e)t|shtaghalte|shtaghalto|shtaghal|shtaghalet|shtaghalna|shtaghalo",
        cPres = C("بشركة كبيرة", "b-sharike kbiire", "at a big company", leb = "b-sherke kbiire"),
        cPast = C("لالساعة عشرة مبارح", "la-s-saa3a 3ashra mbaari7", "until ten o'clock yesterday", leb = "la-s-se3a 3ashra mbeere7"),
        cFut = C("من البيت بكرا", "min el-beit bukra", "from home tomorrow", leb = "men el-beit bukra"),
        cCont = C("على مشروع جديد هلّق", "3ala mashruu3 jdiid halla2", "on a new project now", leb = "3a mashruu3 jdiid hala2")
    ),

    // ───────────── to sit ─────────────
    verb(
        key = "sit", tr = "2a3ad", ar = "قعد", en = "to sit",
        intro = "Dictionary form **قعد — 2a3ad** = he sat (down) (q → 2 in the city accent). For \"I'm sitting\" Levantine uses the participle **قاعد — 2aa3id**, which changes for m / f. 2aa3id also means \"staying / still\": 2aa3id bil-beit — I'm staying home.",
        e = EnV("sit", "sits", "sat", "sitting"),
        presAr = "بقعد|بتقعد|بتقعدي|بتقعدو|بيقعد|بتقعد|منقعد|بيقعدو",
        presPal = "ba23ud|bti23ud|bti23di|bti23du|bi23ud|bti23ud|bni23ud|bi23du",
        presLeb = "bo23od|bto23od|bto23de|bto23do|byo23od|bto23od|mno23od|byo23do",
        subjAr = "اقعد|تقعد|تقعدي|تقعدو|يقعد|تقعد|نقعد|يقعدو",
        subjPal = "a23ud|ti23ud|ti23di|ti23du|yi23ud|ti23ud|ni23ud|yi23du",
        subjLeb = "o23od|to23od|to23de|to23do|yo23od|to23od|no23od|yo23do",
        pastAr = "قعدت|قعدت|قعدتي|قعدتو|قعد|قعدت|قعدنا|قعدو",
        pastPal = "2a3adt|2a3adt|2a3adti|2a3adtu|2a3ad|2a3dat|2a3adna|2a3du",
        pastLeb = "2a3ad(e)t|2a3ad(e)t|2a3adte|2a3adto|2a3ad|2a3adet|2a3adna|2a3ado",
        cPres = C("جنب الشبّاك", "janb esh-shubbaak", "next to the window", leb = "7add esh-shebbaak", lebAr = "حدّ الشبّاك"),
        cPast = C("بالمقهى مبارح", "bil-ma2ha mbaari7", "in the café yesterday", leb = "bel-ma2ha mbeere7"),
        cFut = C("هون بكرا", "hoon bukra", "here tomorrow", leb = "hon bukra"),
        cCont = null,
        contOverride = participle(
            "قاعد|قاعدة|قاعدين", "2aa3id|2aa3de|2aa3diin", "2aa3ed|2aa3de|2aa3diin", "sitting",
            C("عالكنبة هلّق", "3al-kanabe halla2", "on the sofa now", leb = "3al-kanabe hala2")
        ),
        presentNote = "Present vowels vary by town (ba23ud / bu23ud; Leb bo23od). Lebanese often says **7add** for \"next to\", Palestinian **janb**.",
        contNote = "\"I'm sitting (right now)\" = participle **2aa3id (m) / 2aa3de (f) / 2aa3diin (pl)** — not 3am."
    ),

    // ───────────── to stand ─────────────
    verb(
        key = "stand", tr = "wi2if · Leb we2ef", ar = "وقف", en = "to stand",
        intro = "Dictionary form **وقف — wi2if** (Leb **we2ef**) = he stood (up) / stopped. **wi2if!** = stop! (Leb **o2af!**). \"I'm standing\" = participle **واقف — waa2if**, which changes for m / f.",
        e = EnV("stand", "stands", "stood", "standing"),
        presAr = "بوقف|بتوقف|بتوقفي|بتوقفو|بيوقف|بتوقف|منوقف|بيوقفو",
        presPal = "bu2af|btu2af|btu2afi|btu2afu|byu2af|btu2af|bnu2af|byu2afu",
        presLeb = "bo2af|bto2af|bto2afe|bto2afo|byo2af|bto2af|mno2af|byo2afo",
        subjAr = "اوقف|توقف|توقفي|توقفو|يوقف|توقف|نوقف|يوقفو",
        subjPal = "u2af|tu2af|tu2afi|tu2afu|yu2af|tu2af|nu2af|yu2afu",
        subjLeb = "o2af|to2af|to2afe|to2afo|yo2af|to2af|no2af|yo2afo",
        pastAr = "وقفت|وقفت|وقفتي|وقفتو|وقف|وقفت|وقفنا|وقفو",
        pastPal = "w2ift|w2ift|w2ifti|w2iftu|wi2if|wi2fat|w2ifna|wi2fu",
        pastLeb = "w2ef(e)t|w2ef(e)t|w2efte|w2efto|we2ef|we2fet|w2efna|we2fo",
        cPres = C("بالباص كل يوم", "bil-baaS kull yoom", "on the bus every day", leb = "bel-baaS kell yom"),
        cPast = C("ساعة بالبرد مبارح", "saa3a bil-bard mbaari7", "for an hour in the cold yesterday", leb = "se3a bel-bard mbeere7"),
        cFut = C("جنب الباب بكرا", "janb el-baab bukra", "next to the door tomorrow", leb = "7add el-beeb bukra", lebAr = "حدّ الباب بكرا"),
        cCont = null,
        contOverride = participle(
            "واقف|واقفة|واقفين", "waa2if|waa2fe|waa2fiin", "waa2ef|waa2fe|waa2fiin", "standing",
            C("بالدور هلّق", "bid-door halla2", "in line now", leb = "bel-dor hala2")
        ),
        presentNote = "The vowels of the present vary a lot by region (bu2af / bo2af / ba2af); the pattern stays the same.",
        contNote = "\"I'm standing (right now)\" = participle **waa2if (m) / waa2fe (f) / waa2fiin (pl)**."
    ),

    // ───────────── to sleep ─────────────
    verb(
        key = "sleep", tr = "naam", ar = "نام", en = "to sleep",
        intro = "Dictionary form **نام — naam** = he slept / went to bed. Hollow verb: past nimt (Leb nemet). \"I'm asleep / sleeping\" = participle **نايم — naayim**, which changes for m / f. **tuSba7 3ala kheir** = good night (lit. wake up to good).",
        e = EnV("sleep", "sleeps", "slept", "sleeping"),
        presAr = "بنام|بتنام|بتنامي|بتنامو|بينام|بتنام|مننام|بينامو",
        presPal = "banaam|btnaam|btnaami|btnaamu|binaam|btnaam|mnnaam|binaamu",
        presLeb = "bnaam|btnaam|btnaame|btnaamo|binaam|btnaam|mnnaam|binaamo",
        subjAr = "انام|تنام|تنامي|تنامو|ينام|تنام|ننام|ينامو",
        subjPal = "anaam|tnaam|tnaami|tnaamu|ynaam|tnaam|nnaam|ynaamu",
        subjLeb = "naam|tnaam|tnaame|tnaamo|ynaam|tnaam|nnaam|ynaamo",
        pastAr = "نمت|نمت|نمتي|نمتو|نام|نامت|نمنا|نامو",
        pastPal = "nimt|nimt|nimti|nimtu|naam|naamat|nimna|naamu",
        pastLeb = "nemet|nemet|nemte|nemto|naam|naamet|nemna|naamo",
        cPres = C("بكّير كل ليلة", "bakkiir kull leile", "early every night", leb = "bakkiir kell leile"),
        cPast = C("منيح مبارح", "mnii7 mbaari7", "well yesterday", leb = "mnii7 mbeere7"),
        cFut = C("بالأوتيل بكرا", "bil-uteil bukra", "at the hotel tomorrow", leb = "bel-otel bukra"),
        cCont = null,
        contOverride = participle(
            "نايم|نايمة|نايمين", "naayim|naayme|naaymiin", "naayem|naayme|naaymiin", "asleep",
            C("هلّق", "halla2", "now", leb = "hala2")
        ),
        contNote = "\"I'm sleeping / asleep\" = participle **naayim (m) / naayme (f) / naaymiin (pl)**. 3am banaam is used for a habit: 3am banaam bakkiir hal-iyyaam — I've been sleeping early these days."
    ),

    // ───────────── to be able ─────────────
    EV(
        key = "able", tr = "2idir · Leb fiyyi", ar = "قدر", en = "to be able / can",
        intro = "Palestinian: **قدر — 2idir** = he could, present **ba2dar** = I can. Lebanese (and Syrian) mostly say **فيّي — fiyyi** = I can (lit. \"in me\"), with pronoun endings like 3indi: fiyyi, fiik, fiiki… Lebanese also uses **be2der**. After it comes a verb without b-, which changes with the person.",
        present = T(
            ar = "بقدر|بتقدر|بتقدري|بتقدرو|بيقدر|بتقدر|منقدر|بيقدرو",
            pal = "ba2dar|bti2dar|bti2dari|bti2daru|bi2dar|bti2dar|bni2dar|bi2daru",
            leb = "fiyyi|fiik|fiiki|fiikon|fii|fiiha|fiina|fiyon",
            lebAr = "فيّي|فيك|فيكي|فيكن|فيه|فيها|فينا|فيهن",
            en = "can|can|can|can|can|can|can|can",
            c = C(
                ar = "اروح لهناك|تروح لهناك|تروحي لهناك|تروحو لهناك|يروح لهناك|تروح لهناك|نروح لهناك|يروحو لهناك",
                pal = "aruu7 la-hunaak|truu7 la-hunaak|truu7i la-hunaak|truu7u la-hunaak|yruu7 la-hunaak|truu7 la-hunaak|nruu7 la-hunaak|yruu7u la-hunaak",
                en = "go there",
                leb = "ruu7 la-hunik|truu7 la-hunik|truu7e la-hunik|truu7o la-hunik|yruu7 la-hunik|truu7 la-hunik|nruu7 la-hunik|yruu7o la-hunik",
                lebAr = "روح لهونيك|تروح لهونيك|تروحي لهونيك|تروحو لهونيك|يروح لهونيك|تروح لهونيك|نروح لهونيك|يروحو لهونيك"
            )
        ),
        presentNote = "Negative: **ma ba2dar** (Pal also ma ba2darsh) / Leb **ma fiyyi** = I can't. Lebanese with the verb: be2der, bte2der, bte2dre, bte2dro, bye2der, bte2der, mne2der, bye2dro.",
        past = T(
            ar = "قدرت|قدرت|قدرتي|قدرتو|قدر|قدرت|قدرنا|قدرو",
            pal = "2dirt|2dirt|2dirti|2dirtu|2idir|2idrat|2dirna|2idru",
            leb = "2der(e)t|2der(e)t|2derte|2derto|2eder|2edret|2derna|2edro",
            en = "was able|were able|were able|were able|was able|was able|were able|were able",
            c = C(
                ar = "اروح لهناك|تروح لهناك|تروحي لهناك|تروحو لهناك|يروح لهناك|تروح لهناك|نروح لهناك|يروحو لهناك",
                pal = "aruu7 la-hunaak|truu7 la-hunaak|truu7i la-hunaak|truu7u la-hunaak|yruu7 la-hunaak|truu7 la-hunaak|nruu7 la-hunaak|yruu7u la-hunaak",
                en = "to go there",
                leb = "ruu7 la-hunik|truu7 la-hunik|truu7e la-hunik|truu7o la-hunik|yruu7 la-hunik|truu7 la-hunik|nruu7 la-hunik|yruu7o la-hunik",
                lebAr = "روح لهونيك|تروح لهونيك|تروحي لهونيك|تروحو لهونيك|يروح لهونيك|تروح لهونيك|نروح لهونيك|يروحو لهونيك"
            )
        ),
        pastNote = "The past is usually 2idir in both dialects (fiyyi has no past of its own; Lebanese can say keen fiyyi = I could / I was able).",
        future = T(
            ar = "رح اقدر|رح تقدر|رح تقدري|رح تقدرو|رح يقدر|رح تقدر|رح نقدر|رح يقدرو",
            pal = "ra7 a2dar|ra7 ti2dar|ra7 ti2dari|ra7 ti2daru|ra7 yi2dar|ra7 ti2dar|ra7 ni2dar|ra7 yi2daru",
            leb = "ra7 e2der|ra7 te2der|ra7 te2dre|ra7 te2dro|ra7 ye2der|ra7 te2der|ra7 ne2der|ra7 ye2dro",
            en = "will be able|will be able|will be able|will be able|will be able|will be able|will be able|will be able",
            c = C(
                ar = "اروح لهناك|تروح لهناك|تروحي لهناك|تروحو لهناك|يروح لهناك|تروح لهناك|نروح لهناك|يروحو لهناك",
                pal = "aruu7 la-hunaak|truu7 la-hunaak|truu7i la-hunaak|truu7u la-hunaak|yruu7 la-hunaak|truu7 la-hunaak|nruu7 la-hunaak|yruu7u la-hunaak",
                en = "to go there",
                leb = "ruu7 la-hunik|truu7 la-hunik|truu7e la-hunik|truu7o la-hunik|yruu7 la-hunik|truu7 la-hunik|nruu7 la-hunik|yruu7o la-hunik",
                lebAr = "روح لهونيك|تروح لهونيك|تروحي لهونيك|تروحو لهونيك|يروح لهونيك|تروح لهونيك|نروح لهونيك|يروحو لهونيك"
            )
        ),
        cont = null,
        contNote = "No continuous: \"can\" is a state. ba2dar / fiyyi already means \"I can (now)\"."
    ),

    // ───────────── to decide ─────────────
    verb(
        key = "decide", tr = "2arrar", ar = "قرّر", en = "to decide",
        intro = "Dictionary form **قرّر — 2arrar** = he decided (q → 2). Noun: **قرار — 2araar** = decision. Same in Palestinian and Lebanese apart from the usual i / e vowel.",
        e = EnV("decide", "decides", "decided", "deciding"),
        presAr = "بقرّر|بتقرّر|بتقرّري|بتقرّرو|بيقرّر|بتقرّر|منقرّر|بيقرّرو",
        presPal = "ba2arrir|bt2arrir|bt2arrri|bt2arrru|bi2arrir|bt2arrir|bn2arrir|bi2arrru",
        presLeb = "b2arrer|bt2arrer|bt2arrre|bt2arrro|bi2arrer|bt2arrer|mn2arrer|bi2arrro",
        subjAr = "اقرّر|تقرّر|تقرّري|تقرّرو|يقرّر|تقرّر|نقرّر|يقرّرو",
        subjPal = "a2arrir|t2arrir|t2arrri|t2arrru|y2arrir|t2arrir|n2arrir|y2arrru",
        subjLeb = "2arrer|t2arrer|t2arrre|t2arrro|y2arrer|t2arrer|n2arrer|y2arrro",
        pastAr = "قرّرت|قرّرت|قرّرتي|قرّرتو|قرّر|قرّرت|قرّرنا|قرّرو",
        pastPal = "2arrart|2arrart|2arrarti|2arrartu|2arrar|2arrarat|2arrarna|2arraru",
        pastLeb = "2arrar(e)t|2arrar(e)t|2arrarte|2arrarto|2arrar|2arraret|2arrarna|2arraro",
        cPres = C("بسرعة", "bi-sur3a", "quickly", leb = "bi-sor3a"),
        cPast = C("إنّو الحفلة بكرا", "inno el-7afle bukra", "that the party is tomorrow", leb = "enno el-7afle bukra"),
        cFut = C("بعد الاجتماع", "ba3d el-ijtimaa3", "after the meeting", leb = "ba3d el-ejtimaa3"),
        cCont = C("هلّق", "halla2", "now", leb = "hala2")
    ),

    // ───────────── to shout ─────────────
    verb(
        key = "shout", tr = "Sarrakh · Leb 3ayyaT", ar = "صرّخ", en = "to shout",
        intro = "Palestinian: **صرّخ — Sarrakh** = he shouted / screamed (understood everywhere, also used in Lebanon). Lebanese everyday: **عيّط — 3ayyaT** = he shouted / yelled (3ayyeTlo = call out to him). Careful: in Egyptian (and some Palestinian speech) 3ayyaT means \"to cry\". The Lebanese use is commonly heard but not confirmed by a dictionary source. Shout AT someone = **3ala**: Sarrakh 3alei.",
        e = EnV("shout", "shouts", "shouted", "shouting"),
        presAr = "بصرّخ|بتصرّخ|بتصرّخي|بتصرّخو|بيصرّخ|بتصرّخ|منصرّخ|بيصرّخو",
        presPal = "baSarrikh|btSarrikh|btSarrkhi|btSarrkhu|biSarrikh|btSarrikh|bnSarrikh|biSarrkhu",
        presLeb = "b3ayyeT|bt3ayyeT|bt3ayyTe|bt3ayyTo|bi3ayyeT|bt3ayyeT|mn3ayyeT|bi3ayyTo",
        subjAr = "اصرّخ|تصرّخ|تصرّخي|تصرّخو|يصرّخ|تصرّخ|نصرّخ|يصرّخو",
        subjPal = "aSarrikh|tSarrikh|tSarrkhi|tSarrkhu|ySarrikh|tSarrikh|nSarrikh|ySarrkhu",
        subjLeb = "3ayyeT|t3ayyeT|t3ayyTe|t3ayyTo|y3ayyeT|t3ayyeT|n3ayyeT|y3ayyTo",
        pastAr = "صرّخت|صرّخت|صرّختي|صرّختو|صرّخ|صرّخت|صرّخنا|صرّخو",
        pastPal = "Sarrakht|Sarrakht|Sarrakhti|Sarrakhtu|Sarrakh|Sarrakhat|Sarrakhna|Sarrakhu",
        pastLeb = "3ayyaT(e)t|3ayyaT(e)t|3ayyaTte|3ayyaTto|3ayyaT|3ayyaTet|3ayyaTna|3ayyaTo",
        lebAr = Triple(
            "بعيّط|بتعيّط|بتعيّطي|بتعيّطو|بيعيّط|بتعيّط|منعيّط|بيعيّطو",
            "عيّط|تعيّط|تعيّطي|تعيّطو|يعيّط|تعيّط|نعيّط|يعيّطو",
            "عيّطت|عيّطت|عيّطتي|عيّطتو|عيّط|عيّطت|عيّطنا|عيّطو"
        ),
        cPres = C("عالولاد", "3al-wlaad", "at the kids", leb = "3al-wleed"),
        cPast = C("بالمباراة مبارح", "bil-mabaraa mbaari7", "at the match yesterday", leb = "bel-match mbeere7", lebAr = "بالماتش مبارح"),
        cFut = C("بالحفلة بكرا", "bil-7afle bukra", "at the party tomorrow", leb = "bel-7afle bukra"),
        cCont = C("عالكلب هلّق", "3al-kalb halla2", "at the dog now", leb = "3al-kalb hala2")
    ),

    // ───────────── to finish ─────────────
    verb(
        key = "finish", tr = "khallaS", ar = "خلّص", en = "to finish",
        intro = "Dictionary form **خلّص — khallaS** = he finished (something). The same in Palestinian and Lebanese. **khalaS!** = that's it / enough! When the thing itself ends, use **خلص — khiliS** (Leb **khelleS / khiliS**): el-film khiliS — the movie is over.",
        e = EnV("finish", "finishes", "finished", "finishing"),
        presAr = "بخلّص|بتخلّص|بتخلّصي|بتخلّصو|بيخلّص|بتخلّص|منخلّص|بيخلّصو",
        presPal = "bakhalliS|btkhalliS|btkhallSi|btkhallSu|bikhalliS|btkhalliS|bnkhalliS|bikhallSu",
        presLeb = "bkhalleS|btkhalleS|btkhallSe|btkhallSo|bikhalleS|btkhalleS|mnkhalleS|bikhallSo",
        subjAr = "اخلّص|تخلّص|تخلّصي|تخلّصو|يخلّص|تخلّص|نخلّص|يخلّصو",
        subjPal = "akhalliS|tkhalliS|tkhallSi|tkhallSu|ykhalliS|tkhalliS|nkhalliS|ykhallSu",
        subjLeb = "khalleS|tkhalleS|tkhallSe|tkhallSo|ykhalleS|tkhalleS|nkhalleS|ykhallSo",
        pastAr = "خلّصت|خلّصت|خلّصتي|خلّصتو|خلّص|خلّصت|خلّصنا|خلّصو",
        pastPal = "khallaSt|khallaSt|khallaSti|khallaStu|khallaS|khallaSat|khallaSna|khallaSu",
        pastLeb = "khallaS(e)t|khallaS(e)t|khallaSte|khallaSto|khallaS|khallaSet|khallaSna|khallaSo",
        cPres = C("الشغل الساعة خمسة", "esh-shughl es-saa3a khamse", "work at five o'clock", leb = "esh-shoghl es-se3a khamse"),
        cPast = C("الواجب مبارح", "el-waajib mbaari7", "the homework yesterday", leb = "el-waajeb mbeere7"),
        cFut = C("المشروع بكرا", "el-mashruu3 bukra", "the project tomorrow"),
        cCont = C("الأكل هلّق", "el-akl halla2", "the food now", leb = "el-akel hala2")
    ),

    // ───────────── to start ─────────────
    verb(
        key = "start", tr = "ballash", ar = "بلّش", en = "to start",
        intro = "Everyday Palestinian and Lebanese: **بلّش — ballash** = he started. The more formal **بدا — bada** (present byibda, Leb byebda) is also used everywhere, especially in Palestinian. Both are followed by a noun or by a verb without b-: ballasht ashtghil — I started working.",
        e = EnV("start", "starts", "started", "starting"),
        presAr = "ببلّش|بتبلّش|بتبلّشي|بتبلّشو|بيبلّش|بتبلّش|منبلّش|بيبلّشو",
        presPal = "baballish|btballish|btballshi|btballshu|biballish|btballish|bnballish|biballshu",
        presLeb = "bballesh|btballesh|btballshe|btballsho|biballesh|btballesh|mnballesh|biballsho",
        subjAr = "ابلّش|تبلّش|تبلّشي|تبلّشو|يبلّش|تبلّش|نبلّش|يبلّشو",
        subjPal = "aballish|tballish|tballshi|tballshu|yballish|tballish|nballish|yballshu",
        subjLeb = "ballesh|tballesh|tballshe|tballsho|yballesh|tballesh|nballesh|yballsho",
        pastAr = "بلّشت|بلّشت|بلّشتي|بلّشتو|بلّش|بلّشت|بلّشنا|بلّشو",
        pastPal = "ballasht|ballasht|ballashti|ballashtu|ballash|ballashat|ballashna|ballashu",
        pastLeb = "ballash(e)t|ballash(e)t|ballashte|ballashto|ballash|ballashet|ballashna|ballasho",
        cPres = C("الشغل الساعة تمانية", "esh-shughl es-saa3a tamaanye", "work at eight o'clock", leb = "esh-shoghl es-se3a tmeene"),
        cPast = C("دروس عربي مبارح", "druus 3arabi mbaari7", "Arabic lessons yesterday", leb = "druus 3arabe mbeere7"),
        cFut = C("شغل جديد بكرا", "shughl jdiid bukra", "a new job tomorrow", leb = "shoghl jdiid bukra"),
        cCont = C("الاجتماع هلّق", "el-ijtimaa3 halla2", "the meeting now", leb = "el-ejtimaa3 hala2")
    ),

    // ───────────── to visit ─────────────
    verb(
        key = "visit", tr = "zaar", ar = "زار", en = "to visit",
        intro = "Dictionary form **زار — zaar** = he visited. Hollow verb like raa7: past zurt (Leb zert). Noun: **زيارة — ziyaara** (a visit); visitor = **zaayir**, guest = **Deif**.",
        e = EnV("visit", "visits", "visited", "visiting"),
        presAr = "بزور|بتزور|بتزوري|بتزورو|بيزور|بتزور|منزور|بيزورو",
        presPal = "bazuur|btzuur|btzuuri|btzuuru|bizuur|btzuur|bnzuur|bizuuru",
        presLeb = "bzuur|btzuur|btzuure|btzuuro|bizuur|btzuur|mnzuur|bizuuro",
        subjAr = "ازور|تزور|تزوري|تزورو|يزور|تزور|نزور|يزورو",
        subjPal = "azuur|tzuur|tzuuri|tzuuru|yzuur|tzuur|nzuur|yzuuru",
        subjLeb = "zuur|tzuur|tzuure|tzuuro|yzuur|tzuur|nzuur|yzuuro",
        pastAr = "زرت|زرت|زرتي|زرتو|زار|زارت|زرنا|زارو",
        pastPal = "zurt|zurt|zurti|zurtu|zaar|zaarat|zurna|zaaru",
        pastLeb = "zer(e)t|zer(e)t|zerte|zerto|zaar|zaaret|zerna|zaaro",
        cPres = C("العيلة كل جمعة", "el-3eile kull jum3a", "the family every Friday", leb = "el-3ayle kell jem3a"),
        cPast = C("المتحف مبارح", "el-mat7af mbaari7", "the museum yesterday", leb = "el-mat7af mbeere7"),
        cFut = C("بيروت بكرا", "beiruut bukra", "Beirut tomorrow"),
        cCont = C("القدس هالأسبوع", "el-2uds hal-usbuu3", "Jerusalem this week", leb = "el-2ods hal-esbuu3")
    ),

    // ───────────── to throw ─────────────
    verb(
        key = "throw", tr = "rama · Leb zatt", ar = "رمى", en = "to throw",
        intro = "Palestinian: **رمى — rama** (present birmi) = he threw. Lebanese (and northern Levantine) everyday: **زتّ — zatt** (present byzitt) — zittiya barra = throw it outside. rama is understood in Lebanon too. Throw away / pour out = **كبّ — kabb** in both: kabb ez-zbaale — he threw out the trash.",
        e = EnV("throw", "throws", "threw", "throwing"),
        presAr = "برمي|بترمي|بترمي|بترمو|بيرمي|بترمي|منرمي|بيرمو",
        presPal = "barmi|btirmi|btirmi|btirmu|birmi|btirmi|bnirmi|birmu",
        presLeb = "bzitt|btzitt|btzitte|btzitto|byzitt|btzitt|mnzitt|byzitto",
        subjAr = "ارمي|ترمي|ترمي|ترمو|يرمي|ترمي|نرمي|يرمو",
        subjPal = "armi|tirmi|tirmi|tirmu|yirmi|tirmi|nirmi|yirmu",
        subjLeb = "zitt|tzitt|tzitte|tzitto|yzitt|tzitt|nzitt|yzitto",
        pastAr = "رميت|رميت|رميتي|رميتو|رمى|رمت|رمينا|رمو",
        pastPal = "rameit|rameit|rameiti|rameitu|rama|ramat|rameina|ramu",
        pastLeb = "zatteit|zatteit|zatteite|zatteito|zatt|zattet|zatteina|zatto",
        lebAr = Triple(
            "بزتّ|بتزتّ|بتزتّي|بتزتّو|بيزتّ|بتزتّ|منزتّ|بيزتّو",
            "زتّ|تزتّ|تزتّي|تزتّو|يزتّ|تزتّ|نزتّ|يزتّو",
            "زتّيت|زتّيت|زتّيتي|زتّيتو|زتّ|زتّت|زتّينا|زتّو"
        ),
        cPres = C("الطابة للكلب", "eT-Taabe lal-kalb", "the ball to the dog"),
        cPast = C("المفاتيح من الشبّاك", "el-mafatii7 min esh-shubbaak", "the keys from the window", leb = "el-mafetii7 men esh-shebbaak"),
        cFut = C("الغراض القديمة بكرا", "el-ghraaD el-2adiime bukra", "the old stuff tomorrow", leb = "el-gharaaD el-2adiime bukra"),
        cCont = C("حجار عالبحر هلّق", "7jaar 3al-ba7r halla2", "stones into the sea now", leb = "7jaar 3al-ba7er hala2")
    ),

    // ───────────── to get ─────────────
    verb(
        key = "get", tr = "7aSSal", ar = "حصّل", en = "to get / obtain",
        intro = "\"Get\" has no single Arabic verb. For getting / obtaining something (a grade, a visa, a salary): **حصّل — 7aSSal** (also formal **7aSal 3ala**). For \"get = take / receive\" people simply use **akhad** (took). For \"get = bring\": **jaab** (he brought).",
        e = EnV("get", "gets", "got", "getting"),
        presAr = "بحصّل|بتحصّل|بتحصّلي|بتحصّلو|بيحصّل|بتحصّل|منحصّل|بيحصّلو",
        presPal = "ba7aSSil|bt7aSSil|bt7aSSli|bt7aSSlu|bi7aSSil|bt7aSSil|bn7aSSil|bi7aSSlu",
        presLeb = "b7aSSel|bt7aSSel|bt7aSSle|bt7aSSlo|bi7aSSel|bt7aSSel|mn7aSSel|bi7aSSlo",
        subjAr = "احصّل|تحصّل|تحصّلي|تحصّلو|يحصّل|تحصّل|نحصّل|يحصّلو",
        subjPal = "a7aSSil|t7aSSil|t7aSSli|t7aSSlu|y7aSSil|t7aSSil|n7aSSil|y7aSSlu",
        subjLeb = "7aSSel|t7aSSel|t7aSSle|t7aSSlo|y7aSSel|t7aSSel|n7aSSel|y7aSSlo",
        pastAr = "حصّلت|حصّلت|حصّلتي|حصّلتو|حصّل|حصّلت|حصّلنا|حصّلو",
        pastPal = "7aSSalt|7aSSalt|7aSSalti|7aSSaltu|7aSSal|7aSSalat|7aSSalna|7aSSalu",
        pastLeb = "7aSSal(e)t|7aSSal(e)t|7aSSalte|7aSSalto|7aSSal|7aSSalet|7aSSalna|7aSSalo",
        cPres = C("معاش منيح", "ma3aash mnii7", "a good salary"),
        cPast = C("علامة منيحة بالامتحان", "3alaame mnii7a bil-imti7aan", "a good grade on the exam", leb = "3alaame mnii7a bel-emti7aan"),
        cFut = C("الفيزا بكرا", "el-viiza bukra", "the visa tomorrow"),
        cCont = C("خبرة هلّق", "khibra halla2", "experience now", leb = "khebra hala2")
    ),

    // ───────────── to give ─────────────
    verb(
        key = "give", tr = "a3Ta", ar = "أعطى", en = "to give",
        intro = "Dictionary form **أعطى — a3Ta** = he gave (Palestinian also **3aTa**). Ends in a vowel, so **you (m)** and **you (f)** sound the same in the present. Give me = **a3Tiini** (Leb **a3Tiine**); Lebanese also says **taa** / **3aTiini** casually.",
        e = EnV("give", "gives", "gave", "giving"),
        presAr = "بعطي|بتعطي|بتعطي|بتعطو|بيعطي|بتعطي|منعطي|بيعطو",
        presPal = "ba3Ti|bta3Ti|bta3Ti|bta3Tu|bya3Ti|bta3Ti|bna3Ti|bya3Tu",
        presLeb = "ba3Te|bta3Te|bta3Te|bta3To|bya3Te|bta3Te|mna3Te|bya3To",
        subjAr = "أعطي|تعطي|تعطي|تعطو|يعطي|تعطي|نعطي|يعطو",
        subjPal = "a3Ti|ta3Ti|ta3Ti|ta3Tu|ya3Ti|ta3Ti|na3Ti|ya3Tu",
        subjLeb = "a3Te|ta3Te|ta3Te|ta3To|ya3Te|ta3Te|na3Te|ya3To",
        pastAr = "أعطيت|أعطيت|أعطيتي|أعطيتو|أعطى|أعطت|أعطينا|أعطو",
        pastPal = "a3Teit|a3Teit|a3Teiti|a3Teitu|a3Ta|a3Tat|a3Teina|a3Tu",
        pastLeb = "a3Teit|a3Teit|a3Teite|a3Teito|a3Ta|a3Tet|a3Teina|a3To",
        cPres = C("مصاري للولاد", "maSaari lal-wlaad", "money to the kids", leb = "maSaari lal-wleed"),
        cPast = C("هدية للمعلّمة مبارح", "hdiyye lal-m3allme mbaari7", "a present to the teacher yesterday", leb = "hdiyye lal-m3allme mbeere7"),
        cFut = C("المفاتيح للجار بكرا", "el-mafatii7 lal-jaar bukra", "the keys to the neighbour tomorrow", leb = "el-mafetii7 lal-jaar bukra"),
        cCont = C("درس هلّق", "dars halla2", "a lesson now", leb = "dars hala2")
    ),

    // ───────────── to put ─────────────
    verb(
        key = "put", tr = "7aTT", ar = "حطّ", en = "to put",
        intro = "Dictionary form **حطّ — 7aTT** = he put. A doubled verb: the past adds -eit (7aTTeit = I put). The present vowel differs: Palestinian **ba7uTT** (u), Lebanese **b7eTT** (e; b7oTT is also heard). Put it here = **7uTTo hoon** (Leb **7eTTo hon**).",
        e = EnV("put", "puts", "put", "putting"),
        presAr = "بحطّ|بتحطّ|بتحطّي|بتحطّو|بيحطّ|بتحطّ|منحطّ|بيحطّو",
        presPal = "ba7uTT|bt7uTT|bt7uTTi|bt7uTTu|bi7uTT|bt7uTT|bn7uTT|bi7uTTu",
        presLeb = "b7eTT|bt7eTT|bt7eTTe|bt7eTTo|bi7eTT|bt7eTT|mn7eTT|bi7eTTo",
        subjAr = "احطّ|تحطّ|تحطّي|تحطّو|يحطّ|تحطّ|نحطّ|يحطّو",
        subjPal = "a7uTT|t7uTT|t7uTTi|t7uTTu|y7uTT|t7uTT|n7uTT|y7uTTu",
        subjLeb = "7eTT|t7eTT|t7eTTe|t7eTTo|y7eTT|t7eTT|n7eTT|y7eTTo",
        pastAr = "حطّيت|حطّيت|حطّيتي|حطّيتو|حطّ|حطّت|حطّينا|حطّو",
        pastPal = "7aTTeit|7aTTeit|7aTTeiti|7aTTeitu|7aTT|7aTTat|7aTTeina|7aTTu",
        pastLeb = "7aTTeit|7aTTeit|7aTTeite|7aTTeito|7aTT|7aTTet|7aTTeina|7aTTo",
        cPres = C("سكّر بالقهوة", "sukkar bil-2ahwe", "sugar in the coffee", leb = "sekkar bel-2ahwe"),
        cPast = C("المفاتيح عالطاولة", "el-mafatii7 3aT-Taawle", "the keys on the table", leb = "el-mafetii7 3aT-Taawle"),
        cFut = C("السيارة بالكراج بكرا", "es-sayyaara bil-karaaj bukra", "the car in the garage tomorrow", leb = "es-sayyaara bel-garaaj bukra"),
        cCont = C("الغراض بالشنطة هلّق", "el-ghraaD bish-shanTa halla2", "the things in the bag now", leb = "el-gharaaD besh-shanTa hala2")
    ),

    // ───────────── to pick up ─────────────
    verb(
        key = "pickup", tr = "shaal", ar = "شال", en = "to pick up / lift",
        intro = "Dictionary form **شال — shaal** = he picked up / lifted / carried / took away. For picking things up off the floor, people also say **لمّ — lamm** (to gather): lamm el-ghraaD. Picking someone up from a place is NOT shaal: use **jaab** (brought) or **marr 3ala** (passed by): ra7 marr 3aleik — I'll pick you up.",
        e = EnV("pick up", "picks up", "picked up", "picking up"),
        presAr = "بشيل|بتشيل|بتشيلي|بتشيلو|بيشيل|بتشيل|منشيل|بيشيلو",
        presPal = "bashiil|btshiil|btshiili|btshiilu|bishiil|btshiil|bnshiil|bishiilu",
        presLeb = "bshiil|btshiil|btshiile|btshiilo|bishiil|btshiil|mnshiil|bishiilo",
        subjAr = "اشيل|تشيل|تشيلي|تشيلو|يشيل|تشيل|نشيل|يشيلو",
        subjPal = "ashiil|tshiil|tshiili|tshiilu|yshiil|tshiil|nshiil|yshiilu",
        subjLeb = "shiil|tshiil|tshiile|tshiilo|yshiil|tshiil|nshiil|yshiilo",
        pastAr = "شلت|شلت|شلتي|شلتو|شال|شالت|شلنا|شالو",
        pastPal = "shilt|shilt|shilti|shiltu|shaal|shaalat|shilna|shaalu",
        pastLeb = "shelt|shelt|shelte|shelto|shaal|shaalet|shelna|shaalo",
        cPres = C("الصحون بعد الأكل", "eS-S7uun ba3d el-akl", "the plates after the meal", leb = "eS-S7uun ba3d el-akel"),
        cPast = C("الغراض عن الأرض", "el-ghraaD 3an el-arD", "the things off the floor", leb = "el-gharaaD 3an el-arD"),
        cFut = C("الشنط بكرا", "esh-shunaT bukra", "the bags tomorrow", leb = "esh-shenaT bukra"),
        cCont = C("الولد هلّق", "el-walad halla2", "the boy now", leb = "el-walad hala2")
    ),

    // ───────────── to take ─────────────
    verb(
        key = "take", tr = "akhad", ar = "أخد", en = "to take",
        intro = "Dictionary form **أخد — akhad** = he took (MSA أخذ akhadha). Like akal, the a- turns into a long aa in the present: baakhud (Leb baakhod). Imperative: **khud!** (Leb **khod!**) = take!",
        e = EnV("take", "takes", "took", "taking"),
        presAr = "باخد|بتاخد|بتاخدي|بتاخدو|بياخد|بتاخد|مناخد|بياخدو",
        presPal = "baakhud|btaakhud|btaakhdi|btaakhdu|byaakhud|btaakhud|bnaakhud|byaakhdu",
        presLeb = "baakhod|btaakhod|btaakhde|btaakhdo|byaakhod|btaakhod|mnaakhod|byaakhdo",
        subjAr = "آخد|تاخد|تاخدي|تاخدو|ياخد|تاخد|ناخد|ياخدو",
        subjPal = "aakhud|taakhud|taakhdi|taakhdu|yaakhud|taakhud|naakhud|yaakhdu",
        subjLeb = "aakhod|taakhod|taakhde|taakhdo|yaakhod|taakhod|naakhod|yaakhdo",
        pastAr = "أخدت|أخدت|أخدتي|أخدتو|أخد|أخدت|أخدنا|أخدو",
        pastPal = "akhadt|akhadt|akhadti|akhadtu|akhad|akhdat|akhadna|akhadu",
        pastLeb = "akhad(e)t|akhad(e)t|akhadte|akhadto|akhad|akhadet|akhadna|akhado",
        cPres = C("الباص عالشغل", "el-baaS 3ash-shughl", "the bus to work", leb = "el-baaS 3ash-shoghl"),
        cPast = C("تكسي مبارح", "taksi mbaari7", "a taxi yesterday", leb = "taxi mbeere7"),
        cFut = C("عطلة بكرا", "3uTle bukra", "a day off tomorrow", leb = "3oTle bukra"),
        cCont = C("دوا هلّق", "dawa halla2", "medicine now", leb = "dawa hala2")
    ),

    // ───────────── to know ─────────────
    verb(
        key = "know", tr = "3irif · Leb 3eref", ar = "عرف", en = "to know",
        intro = "Dictionary form **عرف — 3irif** (Leb **3eref**) = he knew / found out. **I don't know** = ما بعرف — ma ba3raf. The participle also means know: ana **3aarif** (m) / **3aarfe** (f). Knowing a person uses the same verb: ba3rafo = I know him (Hebrew has two verbs, יודע / מכיר).",
        e = EnV("know", "knows", "knew", "knowing"),
        presAr = "بعرف|بتعرف|بتعرفي|بتعرفو|بيعرف|بتعرف|منعرف|بيعرفو",
        presPal = "ba3raf|bti3raf|bti3rafi|bti3rafu|bi3raf|bti3raf|bni3raf|bi3rafu",
        presLeb = "ba3ref|bta3ref|bta3rfe|bta3rfo|bya3ref|bta3ref|mna3ref|bya3rfo",
        subjAr = "اعرف|تعرف|تعرفي|تعرفو|يعرف|تعرف|نعرف|يعرفو",
        subjPal = "a3raf|ti3raf|ti3rafi|ti3rafu|yi3raf|ti3raf|ni3raf|yi3rafu",
        subjLeb = "a3ref|ta3ref|ta3rfe|ta3rfo|ya3ref|ta3ref|na3ref|ya3rfo",
        pastAr = "عرفت|عرفت|عرفتي|عرفتو|عرف|عرفت|عرفنا|عرفو",
        pastPal = "3rift|3rift|3rifti|3riftu|3irif|3irfat|3rifna|3irfu",
        pastLeb = "3ref(e)t|3ref(e)t|3refte|3refto|3eref|3erfet|3refna|3erfo",
        cPres = C("الجواب", "el-jawaab", "the answer", leb = "el-jaweeb"),
        cPast = C("الحقيقة مبارح", "el-7a2ii2a mbaari7", "the truth yesterday", leb = "el-7a2ii2a mbeere7"),
        cFut = C("النتيجة بكرا", "en-natiije bukra", "the result tomorrow"),
        cCont = null,
        presentNote = "Palestinian also says ba3rif, bti3rif… with i.",
        pastNote = "The past often means \"found out\". For \"I knew all along\" use kunt ba3raf (Leb kenet ba3ref).",
        futureNote = "ra7 a3raf = I'll know / I'll find out.",
        contNote = "Knowing is a state, so there is no 3am here, just as English has no \"I am knowing\". Use the plain present (ba3raf) or the participle 3aarif / 3aarfe / 3aarfiin."
    ),

    // ───────────── to feel ─────────────
    verb(
        key = "feel", tr = "7ass", ar = "حسّ", en = "to feel",
        intro = "Dictionary form **حسّ — 7ass** = he felt. A doubled verb like 7aTT, so the past adds -eit (7asseit). Feel a thing = **7ass bi-**: ba7iss **bil**-bard (I feel the cold). Feel that… = 7ass **inno**: ba7iss inno zi3il = I feel that he got upset.",
        e = EnV("feel", "feels", "felt", "feeling"),
        presAr = "بحسّ|بتحسّ|بتحسّي|بتحسّو|بيحسّ|بتحسّ|منحسّ|بيحسّو",
        presPal = "ba7iss|bt7iss|bt7issi|bt7issu|bi7iss|bt7iss|bn7iss|bi7issu",
        presLeb = "b7ess|bt7ess|bt7esse|bt7esso|bi7ess|bt7ess|mn7ess|bi7esso",
        subjAr = "احسّ|تحسّ|تحسّي|تحسّو|يحسّ|تحسّ|نحسّ|يحسّو",
        subjPal = "a7iss|t7iss|t7issi|t7issu|y7iss|t7iss|n7iss|y7issu",
        subjLeb = "7ess|t7ess|t7esse|t7esso|y7ess|t7ess|n7ess|y7esso",
        pastAr = "حسّيت|حسّيت|حسّيتي|حسّيتو|حسّ|حسّت|حسّينا|حسّو",
        pastPal = "7asseit|7asseit|7asseiti|7asseitu|7ass|7assat|7asseina|7assu",
        pastLeb = "7asseit|7asseit|7asseite|7asseito|7ass|7asset|7asseina|7asso",
        cPres = C("بالبرد بالليل", "bil-bard bil-leil", "the cold at night", leb = "bel-bared bel-leil"),
        cPast = C("بالتعب مبارح", "bit-ta3ab mbaari7", "tired yesterday", leb = "bet-ta3ab mbeere7"),
        cFut = C("بالفرق بكرا", "bil-far2 bukra", "the difference tomorrow", leb = "bel-fare2 bukra"),
        cCont = C("بالوجع هلّق", "bil-waja3 halla2", "the pain now", leb = "bel-waja3 hala2"),
        contNote = "For \"right now\" the participle is also very common: ana 7aases (m) / 7aasse (f) = I'm feeling. The table shows the 3am form."
    ),

    // ───────────── to say ─────────────
    verb(
        key = "say", tr = "2aal", ar = "قال", en = "to say",
        intro = "Dictionary form **قال — 2aal** = he said (q → 2). With a person add **la-**: 2aal**li** = he said to me = he told me; 2ult**illo** = I told him. So 2aal la- also covers \"to tell\". Imperative: **2uul!** (m) / **2uuli!** (f).",
        e = EnV("say", "says", "said", "saying"),
        presAr = "بقول|بتقول|بتقولي|بتقولو|بيقول|بتقول|منقول|بيقولو",
        presPal = "ba2uul|bt2uul|bt2uuli|bt2uulu|bi2uul|bt2uul|bn2uul|bi2uulu",
        presLeb = "b2uul|bt2uul|bt2uule|bt2uulo|bi2uul|bt2uul|mn2uul|bi2uulo",
        subjAr = "أقول|تقول|تقولي|تقولو|يقول|تقول|نقول|يقولو",
        subjPal = "a2uul|t2uul|t2uuli|t2uulu|y2uul|t2uul|n2uul|y2uulu",
        subjLeb = "2uul|t2uul|t2uule|t2uulo|y2uul|t2uul|n2uul|y2uulo",
        pastAr = "قلت|قلت|قلتي|قلتو|قال|قالت|قلنا|قالو",
        pastPal = "2ult|2ult|2ulti|2ultu|2aal|2aalat|2ulna|2aalu",
        pastLeb = "2elt|2elt|2elte|2elto|2aal|2aalet|2elna|2aalo",
        cPres = C("مرحبا للجيران", "mar7aba lal-jiiraan", "hello to the neighbours", leb = "mar7aba lal-jiraan"),
        cPast = C("الحقيقة مبارح", "el-7a2ii2a mbaari7", "the truth yesterday", leb = "el-7a2ii2a mbeere7"),
        cFut = C("لأ بكرا", "la2 bukra", "no tomorrow"),
        cCont = C("شي مهم هلّق", "ishi muhimm halla2", "something important now", leb = "shi mhemm hala2")
    ),

    // ───────────── to tell / inform ─────────────
    verb(
        key = "tell", tr = "khabbar", ar = "خبّر", en = "to tell / inform",
        intro = "Dictionary form **خبّر — khabbar** = he told / informed / let know. The person is a direct object, **no preposition**: khabbar**ni** = he told me; khabbirni! = tell me! The thing told takes **3an** (about): khabbirni **3an** esh-shughl. The other everyday way is **2aal la-** (said to). Noun: khabar (news item), pl. akhbaar.",
        e = EnV("tell", "tells", "told", "telling"),
        presAr = "بخبّر|بتخبّر|بتخبّري|بتخبّرو|بيخبّر|بتخبّر|منخبّر|بيخبّرو",
        presPal = "bakhabbir|btkhabbir|btkhabbri|btkhabbru|bikhabbir|btkhabbir|bnkhabbir|bikhabbru",
        presLeb = "bkhabber|btkhabber|btkhabbre|btkhabbro|bikhabber|btkhabber|mnkhabber|bikhabbro",
        subjAr = "اخبّر|تخبّر|تخبّري|تخبّرو|يخبّر|تخبّر|نخبّر|يخبّرو",
        subjPal = "akhabbir|tkhabbir|tkhabbri|tkhabbru|ykhabbir|tkhabbir|nkhabbir|ykhabbru",
        subjLeb = "khabber|tkhabber|tkhabbre|tkhabbro|ykhabber|tkhabber|nkhabber|ykhabbro",
        pastAr = "خبّرت|خبّرت|خبّرتي|خبّرتو|خبّر|خبّرت|خبّرنا|خبّرو",
        pastPal = "khabbart|khabbart|khabbarti|khabbartu|khabbar|khabbarat|khabbarna|khabbaru",
        pastLeb = "khabbar(e)t|khabbar(e)t|khabbarte|khabbarto|khabbar|khabbaret|khabbarna|khabbaro",
        cPres = C("الجيران كل شي", "ej-jiiraan kull ishi", "the neighbours everything", leb = "ej-jiraan kell shi"),
        cPast = C("المعلّم عن المشكلة مبارح", "el-m3allim 3an el-mushkile mbaari7", "the teacher about the problem yesterday", leb = "el-m3allem 3an el-meshkle mbeere7"),
        cFut = C("إمّي بكرا", "immi bukra", "my mother tomorrow", leb = "emme bukra"),
        cCont = C("الولاد قصّة هلّق", "el-wlaad 2iSSa halla2", "the kids a story now", leb = "el-wleed 2oSSa hala2")
    ),

    // ───────────── to argue ─────────────
    verb(
        key = "argue", tr = "tkhaana2", ar = "تخانق", en = "to argue",
        intro = "Dictionary form **تخانق — tkhaana2** = he argued / quarrelled, with **ma3** (with) and **3ala** (about). It can also mean a real fight: tkhaana2na = we had a fight. It takes two sides; one person going at another is **خانق — khaana2** (no preposition). A calmer, more formal argument is **جادل — jaadal 3ala** = he argued / debated about.",
        e = EnV("argue", "argues", "argued", "arguing"),
        presAr = "بتخانق|بتتخانق|بتتخانقي|بتتخانقو|بيتخانق|بتتخانق|منتخانق|بيتخانقو",
        presPal = "batkhaana2|btitkhaana2|btitkhaana2i|btitkhaana2u|bitkhaana2|btitkhaana2|bnitkhaana2|bitkhaana2u",
        presLeb = "betkhaana2|btetkhaana2|btetkhaana2e|btetkhaana2o|byetkhaana2|btetkhaana2|mnetkhaana2|byetkhaana2o",
        subjAr = "اتخانق|تتخانق|تتخانقي|تتخانقو|يتخانق|تتخانق|نتخانق|يتخانقو",
        subjPal = "atkhaana2|titkhaana2|titkhaana2i|titkhaana2u|yitkhaana2|titkhaana2|nitkhaana2|yitkhaana2u",
        subjLeb = "etkhaana2|tetkhaana2|tetkhaana2e|tetkhaana2o|yetkhaana2|tetkhaana2|netkhaana2|yetkhaana2o",
        pastAr = "تخانقت|تخانقت|تخانقتي|تخانقتو|تخانق|تخانقت|تخانقنا|تخانقو",
        pastPal = "tkhaana2t|tkhaana2t|tkhaana2ti|tkhaana2tu|tkhaana2|tkhaana2at|tkhaana2na|tkhaana2u",
        pastLeb = "tkhaana2(e)t|tkhaana2(e)t|tkhaana2te|tkhaana2to|tkhaana2|tkhaana2et|tkhaana2na|tkhaana2o",
        cPres = C("مع المدير كل يوم", "ma3 el-mudiir kull yoom", "with the manager every day", leb = "ma3 el-mudiir kell yom"),
        cPast = C("مع الجار مبارح", "ma3 ej-jaar mbaari7", "with the neighbour yesterday", leb = "ma3 ej-jaar mbeere7"),
        cFut = C("مع الشوفير بكرا", "ma3 esh-shofeer bukra", "with the driver tomorrow"),
        cCont = C("عالسياسة هلّق", "3as-siyaase halla2", "about politics now", leb = "3as-siyeese hala2")
    ),

    // ───────────── to convince / persuade ─────────────
    verb(
        key = "convince", tr = "a2na3 · Leb 2ana3", ar = "أقنع", en = "to convince / persuade",
        intro = "Dictionary form **أقنع — a2na3** (Leb **قنع — 2ana3**, present ye2na3) = he convinced / persuaded. **One Arabic verb covers both English verbs**, like Hebrew שכנע. The person is a direct object: a2na3**ni** (Leb 2ana3**ne**) = he convinced me. Convince someone OF something = **bi-**: a2na3ni **bil**-fikra. In Palestinian the q is often kept in careful speech: aqna3. I'm convinced = ana mi2tini3 (m) / mi2tin3a (f).",
        e = EnV("convince", "convinces", "convinced", "convincing"),
        presAr = "بقنع|بتقنع|بتقنعي|بتقنعو|بيقنع|بتقنع|منقنع|بيقنعو",
        presPal = "ba2ni3|bti2ni3|bti2ni3i|bti2ni3u|bi2ni3|bti2ni3|bni2ni3|bi2ni3u",
        presLeb = "be2na3|bte2na3|bte2na3e|bte2na3o|bye2na3|bte2na3|mne2na3|bye2na3o",
        subjAr = "اقنع|تقنع|تقنعي|تقنعو|يقنع|تقنع|نقنع|يقنعو",
        subjPal = "a2ni3|ti2ni3|ti2ni3i|ti2ni3u|yi2ni3|ti2ni3|ni2ni3|yi2ni3u",
        subjLeb = "e2na3|te2na3|te2na3e|te2na3o|ye2na3|te2na3|ne2na3|ye2na3o",
        pastAr = "أقنعت|أقنعت|أقنعتي|أقنعتو|أقنع|أقنعت|أقنعنا|أقنعو",
        pastPal = "a2na3t|a2na3t|a2na3ti|a2na3tu|a2na3|a2na3at|a2na3na|a2na3u",
        pastLeb = "2ana3(e)t|2ana3(e)t|2ana3te|2ana3to|2ana3|2an3et|2ana3na|2ana3o",
        cPres = C("الزباين بسهولة", "ez-zabaayin bi-suhuule", "the customers easily", leb = "ez-zabeeyen bi-shuule"),
        cPast = C("أهلي مبارح", "ahli mbaari7", "my parents yesterday", leb = "ahle mbeere7"),
        cFut = C("المدير بكرا", "el-mudiir bukra", "the manager tomorrow"),
        cCont = C("الولاد هلّق", "el-wlaad halla2", "the kids now", leb = "el-wleed hala2"),
        lebAr = Triple("بقنع|بتقنع|بتقنعي|بتقنعو|بيقنع|بتقنع|منقنع|بيقنعو", "اقنع|تقنع|تقنعي|تقنعو|يقنع|تقنع|نقنع|يقنعو", "قنعت|قنعت|قنعتي|قنعتو|قنع|قنعت|قنعنا|قنعو")
    ),

    // ───────────── to watch / attend ─────────────
    verb(
        key = "watch2", tr = "7iDir · Leb 7eDer", ar = "حضر", en = "to watch / attend",
        intro = "Dictionary form **حضر — 7iDir** = he watched (TV, a film, a match) or attended (a lesson, a party, a meeting). It takes **no preposition**: ba7Dar telfizyoon — but tfarraj needs 3ala: batfarraj **3a**t-telfizyoon. Both mean \"I watch TV\". Both senses are in the South Levantine dictionary and in a Lebanese verb list. Don't mix it up with **حضّر — 7aDDar** = to prepare (doubled D).",
        e = EnV("watch", "watches", "watched", "watching"),
        presAr = "بحضر|بتحضر|بتحضري|بتحضرو|بيحضر|بتحضر|منحضر|بيحضرو",
        presPal = "ba7Dar|bti7Dar|bti7Dari|bti7Daru|bi7Dar|bti7Dar|bni7Dar|bi7Daru",
        presLeb = "be7Dar|bte7Dar|bte7Dare|bte7Daro|bye7Dar|bte7Dar|mne7Dar|bye7Daro",
        subjAr = "احضر|تحضر|تحضري|تحضرو|يحضر|تحضر|نحضر|يحضرو",
        subjPal = "a7Dar|ti7Dar|ti7Dari|ti7Daru|yi7Dar|ti7Dar|ni7Dar|yi7Daru",
        subjLeb = "e7Dar|te7Dar|te7Dare|te7Daro|ye7Dar|te7Dar|ne7Dar|ye7Daro",
        pastAr = "حضرت|حضرت|حضرتي|حضرتو|حضر|حضرت|حضرنا|حضرو",
        pastPal = "7Dirt|7Dirt|7Dirti|7Dirtu|7iDir|7iDrat|7Dirna|7iDru",
        pastLeb = "7Der(e)t|7Der(e)t|7Derte|7Derto|7eDer|7eDret|7Derna|7eDro",
        cPres = C("تلفزيون كل ليلة", "telfizyoon kull leile", "TV every night", leb = "televizyon kell leile"),
        cPast = C("فيلم مبارح", "film mbaari7", "a movie yesterday", leb = "film mbeere7"),
        cFut = C("المباراة بكرا", "el-mabaraa bukra", "the match tomorrow", leb = "el-match bukra"),
        cCont = C("مسلسل هلّق", "musalsal halla2", "a series now", leb = "mosalsal hala2")
    ),

    // ───────────── to depend / rely on ─────────────
    verb(
        key = "depend", tr = "i3tamad · Leb 3tamad", ar = "اعتمد", en = "to depend / rely on",
        intro = "Dictionary form **اعتمد — i3tamad** (Leb **3tamad**) = he depended / relied, always with **3ala / 3a** (on): ba3timid **3aleik** = I depend on you. The form you may hear, **ne3temed 3ala**, is **we** depend. Different from **حسب — 7asab** = \"it depends\" (on circumstances): that is not a verb.",
        e = EnV("depend", "depends", "depended", "depending"),
        presAr = "بعتمد|بتعتمد|بتعتمدي|بتعتمدو|بيعتمد|بتعتمد|منعتمد|بيعتمدو",
        presPal = "ba3timid|bti3timid|bti3timdi|bti3timdu|bi3timid|bti3timid|bni3timid|bi3timdu",
        presLeb = "be3temed|bte3temed|bte3temde|bte3temdo|bye3temed|bte3temed|mne3temed|bye3temdo",
        subjAr = "اعتمد|تعتمد|تعتمدي|تعتمدو|يعتمد|تعتمد|نعتمد|يعتمدو",
        subjPal = "a3timid|ti3timid|ti3timdi|ti3timdu|yi3timid|ti3timid|ni3timid|yi3timdu",
        subjLeb = "e3temed|te3temed|te3temde|te3temdo|ye3temed|te3temed|ne3temed|ye3temdo",
        pastAr = "اعتمدت|اعتمدت|اعتمدتي|اعتمدتو|اعتمد|اعتمدت|اعتمدنا|اعتمدو",
        pastPal = "i3tamadt|i3tamadt|i3tamadti|i3tamadtu|i3tamad|i3tamdat|i3tamadna|i3tamadu",
        pastLeb = "3tamad(e)t|3tamad(e)t|3tamadte|3tamadto|3tamad|3tamadet|3tamadna|3tamado",
        cPres = C("عالباص كل يوم", "3al-baaS kull yoom", "on the bus every day", leb = "3al-baaS kell yom"),
        cPast = C("عالخريطة مبارح", "3al-khariiTa mbaari7", "on the map yesterday", leb = "3al-khariiTa mbeere7"),
        cFut = C("عهالخطّة بكرا", "3a-hal-khuTTa bukra", "on this plan tomorrow", leb = "3a-hal-kheTTa bukra"),
        cCont = C("عهالشغل هلّق", "3a-hash-shughl halla2", "on this job now", leb = "3a-hash-shoghel hala2")
    ),

    // ───────────── to try (out) ─────────────
    verb(
        key = "try", tr = "jarrab", ar = "جرّب", en = "to try (out)",
        intro = "Dictionary form **جرّب — jarrab** = he tried: tried out, tasted, tried on. **jarrib!** (Leb **jarreb!**) = try it! Trying hard to do something is usually the other verb, **حاول — 7aawal** (see its own button). The dictionary gives both as \"to try\", so they overlap.",
        e = EnV("try", "tries", "tried", "trying"),
        presAr = "بجرّب|بتجرّب|بتجرّبي|بتجرّبو|بيجرّب|بتجرّب|منجرّب|بيجرّبو",
        presPal = "bajarrib|btjarrib|btjarrbi|btjarrbu|bijarrib|btjarrib|bnjarrib|bijarrbu",
        presLeb = "bjarreb|btjarreb|btjarrbe|btjarrbo|bijarreb|btjarreb|mnjarreb|bijarrbo",
        subjAr = "اجرّب|تجرّب|تجرّبي|تجرّبو|يجرّب|تجرّب|نجرّب|يجرّبو",
        subjPal = "ajarrib|tjarrib|tjarrbi|tjarrbu|yjarrib|tjarrib|njarrib|yjarrbu",
        subjLeb = "jarreb|tjarreb|tjarrbe|tjarrbo|yjarreb|tjarreb|njarreb|yjarrbo",
        pastAr = "جرّبت|جرّبت|جرّبتي|جرّبتو|جرّب|جرّبت|جرّبنا|جرّبو",
        pastPal = "jarrabt|jarrabt|jarrabti|jarrabtu|jarrab|jarrabat|jarrabna|jarrabu",
        pastLeb = "jarrab(e)t|jarrab(e)t|jarrabte|jarrabto|jarrab|jarrabet|jarrabna|jarrabo",
        cPres = C("أكل جديد كل جمعة", "akl jdiid kull jum3a", "new food every week", leb = "akel jdiid kell jem3a"),
        cPast = C("المطعم الجديد مبارح", "el-maT3am ej-jdiid mbaari7", "the new restaurant yesterday", leb = "el-maT3am ej-jdiid mbeere7"),
        cFut = C("السيارة بكرا", "es-sayyaara bukra", "the car tomorrow"),
        cCont = C("القميص هلّق", "el-2amiiS halla2", "the shirt on now", leb = "el-2amiiS hala2")
    ),

    // ───────────── to try / attempt ─────────────
    verb(
        key = "attempt", tr = "7aawal", ar = "حاول", en = "to try / attempt",
        intro = "Dictionary form **حاول — 7aawal** = he tried / made an effort. The next verb comes **without b-** and agrees with the same person: ba7aawil **a**7ki = I try to speak, bi7aawil **yi**7ki = he tries to speak. The tables use a noun instead of a second verb (try again, try with someone). Noun: mu7aawale = an attempt.",
        e = EnV("try", "tries", "tried", "trying"),
        presAr = "بحاول|بتحاول|بتحاولي|بتحاولو|بيحاول|بتحاول|منحاول|بيحاولو",
        presPal = "ba7aawil|bt7aawil|bt7aawli|bt7aawlu|bi7aawil|bt7aawil|bn7aawil|bi7aawlu",
        presLeb = "b7aawel|bt7aawel|bt7aawle|bt7aawlo|bi7aawel|bt7aawel|mn7aawel|bi7aawlo",
        subjAr = "احاول|تحاول|تحاولي|تحاولو|يحاول|تحاول|نحاول|يحاولو",
        subjPal = "a7aawil|t7aawil|t7aawli|t7aawlu|y7aawil|t7aawil|n7aawil|y7aawlu",
        subjLeb = "7aawel|t7aawel|t7aawle|t7aawlo|y7aawel|t7aawel|n7aawel|y7aawlo",
        pastAr = "حاولت|حاولت|حاولتي|حاولتو|حاول|حاولت|حاولنا|حاولو",
        pastPal = "7aawalt|7aawalt|7aawalti|7aawaltu|7aawal|7aawalat|7aawalna|7aawalu",
        pastLeb = "7aawal(e)t|7aawal(e)t|7aawalte|7aawalto|7aawal|7aawalet|7aawalna|7aawalo",
        cPres = C("كل يوم", "kull yoom", "every day", leb = "kell yom"),
        cPast = C("مرّتين مبارح", "marrtein mbaari7", "twice yesterday", leb = "marrtein mbeere7"),
        cFut = C("كمان مرّة بكرا", "kamaan marra bukra", "again tomorrow", leb = "kameen marra bukra"),
        cCont = C("هلّق", "halla2", "now", leb = "hala2")
    ),

    // ───────────── to check / examine ─────────────
    verb(
        key = "check", tr = "fa7aS", ar = "فحص", en = "to check / examine",
        intro = "Dictionary form **فحص — fa7aS** = he checked / examined / tested (a doctor, a mechanic). Everyday, from English: **شيّك — shayyak 3ala**: shayyik 3al-imeil = check the email. To check that something is true = **t2akkad** (see to verify). Noun: fa7S = a check-up, a test.",
        e = EnV("check", "checks", "checked", "checking"),
        presAr = "بفحص|بتفحص|بتفحصي|بتفحصو|بيفحص|بتفحص|منفحص|بيفحصو",
        presPal = "baf7aS|btif7aS|btif7aSi|btif7aSu|bif7aS|btif7aS|bnif7aS|bif7aSu",
        presLeb = "bef7aS|btef7aS|btef7aSe|btef7aSo|byef7aS|btef7aS|mnef7aS|byef7aSo",
        subjAr = "افحص|تفحص|تفحصي|تفحصو|يفحص|تفحص|نفحص|يفحصو",
        subjPal = "af7aS|tif7aS|tif7aSi|tif7aSu|yif7aS|tif7aS|nif7aS|yif7aSu",
        subjLeb = "ef7aS|tef7aS|tef7aSe|tef7aSo|yef7aS|tef7aS|nef7aS|yef7aSo",
        pastAr = "فحصت|فحصت|فحصتي|فحصتو|فحص|فحصت|فحصنا|فحصو",
        pastPal = "fa7aSt|fa7aSt|fa7aSti|fa7aStu|fa7aS|fa7Sat|fa7aSna|fa7aSu",
        pastLeb = "fa7aS(e)t|fa7aS(e)t|fa7aSte|fa7aSto|fa7aS|fa7Set|fa7aSna|fa7aSo",
        cPres = C("السيارة كل شهر", "es-sayyaara kull shaher", "the car every month", leb = "es-sayyaara kell shaher"),
        cPast = C("الكمبيوتر مبارح", "el-kompyuuter mbaari7", "the computer yesterday", leb = "el-kompyuuter mbeere7"),
        cFut = C("الفرامل بكرا", "el-faraamil bukra", "the brakes tomorrow", leb = "el-fraamel bukra"),
        cCont = C("الماتور هلّق", "el-motoor halla2", "the engine now", leb = "el-motoor hala2")
    ),

    // ───────────── to verify / make sure ─────────────
    verb(
        key = "verify", tr = "t2akkad", ar = "تأكّد", en = "to verify / make sure",
        intro = "Dictionary form **تأكّد — t2akkad** = he verified / made sure, with **min** (of): t2akkad **min** el-3unwaan = verify the address. That something is so = **inno**. The participle means \"sure\": mit2akkid (m) / mit2akkde (f). Same root as akiid = sure, of course.",
        e = EnV("make sure", "makes sure", "made sure", "making sure"),
        presAr = "بتأكّد|بتتأكّد|بتتأكّدي|بتتأكّدو|بيتأكّد|بتتأكّد|منتأكّد|بيتأكّدو",
        presPal = "bat2akkad|btit2akkad|btit2akkadi|btit2akkadu|bit2akkad|btit2akkad|bnit2akkad|bit2akkadu",
        presLeb = "bet2akkad|btet2akkad|btet2akkade|btet2akkado|byet2akkad|btet2akkad|mnet2akkad|byet2akkado",
        subjAr = "اتأكّد|تتأكّد|تتأكّدي|تتأكّدو|يتأكّد|تتأكّد|نتأكّد|يتأكّدو",
        subjPal = "at2akkad|tit2akkad|tit2akkadi|tit2akkadu|yit2akkad|tit2akkad|nit2akkad|yit2akkadu",
        subjLeb = "et2akkad|tet2akkad|tet2akkade|tet2akkado|yet2akkad|tet2akkad|net2akkad|yet2akkado",
        pastAr = "تأكّدت|تأكّدت|تأكّدتي|تأكّدتو|تأكّد|تأكّدت|تأكّدنا|تأكّدو",
        pastPal = "t2akkadt|t2akkadt|t2akkadti|t2akkadtu|t2akkad|t2akkadat|t2akkadna|t2akkadu",
        pastLeb = "t2akkad(e)t|t2akkad(e)t|t2akkadte|t2akkadto|t2akkad|t2akkadet|t2akkadna|t2akkado",
        cPres = C("من العنوان قبل كل مشوار", "min el-3unwaan 2abl kull mishwaar", "of the address before every trip", leb = "men el-3enween 2abel kell meshwaar"),
        cPast = C("من السعر مبارح", "min es-si3r mbaari7", "of the price yesterday", leb = "men es-se3er mbeere7"),
        cFut = C("من الموعد بكرا", "min el-maw3ed bukra", "of the appointment tomorrow", leb = "men el-maw3ed bukra"),
        cCont = C("من الاسم هلّق", "min el-isim halla2", "of the name now", leb = "men el-esem hala2")
    ),

    // ───────────── to distinguish / tell apart ─────────────
    verb(
        key = "distinguish", tr = "mayyaz", ar = "ميّز", en = "to distinguish / tell apart",
        intro = "Dictionary form **ميّز — mayyaz** = he distinguished, with **bein … w …** (between … and …): bamayyiz **bein** eS-Sa77 **w** el-ghalaT. Another verb with the same meaning: **فرّق — farra2 bein** = tell apart (the noun far2 = difference, Hebrew הפרש / הבדל).",
        e = EnV("distinguish", "distinguishes", "distinguished", "distinguishing"),
        presAr = "بميّز|بتميّز|بتميّزي|بتميّزو|بيميّز|بتميّز|منميّز|بيميّزو",
        presPal = "bamayyiz|btmayyiz|btmayyzi|btmayyzu|bimayyiz|btmayyiz|bnmayyiz|bimayyzu",
        presLeb = "bmayyez|btmayyez|btmayyze|btmayyzo|bimayyez|btmayyez|mnmayyez|bimayyzo",
        subjAr = "اميّز|تميّز|تميّزي|تميّزو|يميّز|تميّز|نميّز|يميّزو",
        subjPal = "amayyiz|tmayyiz|tmayyzi|tmayyzu|ymayyiz|tmayyiz|nmayyiz|ymayyzu",
        subjLeb = "mayyez|tmayyez|tmayyze|tmayyzo|ymayyez|tmayyez|nmayyez|ymayyzo",
        pastAr = "ميّزت|ميّزت|ميّزتي|ميّزتو|ميّز|ميّزت|ميّزنا|ميّزو",
        pastPal = "mayyazt|mayyazt|mayyazti|mayyaztu|mayyaz|mayyazat|mayyazna|mayyazu",
        pastLeb = "mayyaz(e)t|mayyaz(e)t|mayyazte|mayyazto|mayyaz|mayyazet|mayyazna|mayyazo",
        cPres = C("بين الصحّ والغلط", "bein eS-Sa77 w el-ghalaT", "between right and wrong"),
        cPast = C("بين الصوتين مبارح", "bein eS-Sootein mbaari7", "between the two voices yesterday", leb = "bein eS-Sawtein mbeere7"),
        cFut = C("بين اللهجات بعد سنة", "bein el-lahjaat ba3d sane", "between the dialects after a year", leb = "bein el-lahjeet ba3d sene"),
        cCont = C("بين اللونين هلّق", "bein el-loonein halla2", "between the two colours now", leb = "bein el-lawnein hala2")
    ),

    // ───────────── to arrive ─────────────
    verb(
        key = "arrive", tr = "wiSil · Leb weSel", ar = "وصل", en = "to arrive",
        intro = "Dictionary form **وصل — wiSil** (Leb **weSel**, also said wuSel) = he arrived. Arrive at a place = **3ala / 3a** or **la-**: wSilt **3al**-beit. Arrive with someone = **ma3**: wSilt ma3o. The w melts into a long uu in the present: btuuSal. Doubled S changes the meaning: **waSSal** = to take / drive someone somewhere.",
        e = EnV("arrive", "arrives", "arrived", "arriving"),
        presAr = "بوصل|بتوصل|بتوصلي|بتوصلو|بيوصل|بتوصل|منوصل|بيوصلو",
        presPal = "bawSal|btuuSal|btuuSali|btuuSalu|buuSal|btuuSal|bnuuSal|buuSalu",
        presLeb = "buuSal|btuuSal|btuuSale|btuuSalo|byuuSal|btuuSal|mnuuSal|byuuSalo",
        subjAr = "اوصل|توصل|توصلي|توصلو|يوصل|توصل|نوصل|يوصلو",
        subjPal = "awSal|tuuSal|tuuSali|tuuSalu|yuuSal|tuuSal|nuuSal|yuuSalu",
        subjLeb = "uuSal|tuuSal|tuuSale|tuuSalo|yuuSal|tuuSal|nuuSal|yuuSalo",
        pastAr = "وصلت|وصلت|وصلتي|وصلتو|وصل|وصلت|وصلنا|وصلو",
        pastPal = "wSilt|wSilt|wSilti|wSiltu|wiSil|wiSlat|wSilna|wiSlu",
        pastLeb = "wSel(e)t|wSel(e)t|wSelte|wSelto|weSel|weSlet|wSelna|weSlo",
        cPres = C("عالشغل بكّير", "3ash-shughl bakkiir", "at work early", leb = "3ash-shoghel bakkiir"),
        cPast = C("عالبيت متأخّر مبارح", "3al-beit mit2akhkhir mbaari7", "home late yesterday", leb = "3al-beit met2akhkher mbeere7"),
        cFut = C("على حيفا بكرا", "3a-7eifa bukra", "in Haifa tomorrow"),
        cCont = null,
        presentNote = "Palestinian I-form: bawSal or buuSal, both heard.",
        contOverride = participle("واصل|واصلة|واصلين", "waaSil|waaSle|waaSliin", "waaSel|waaSle|waaSliin", "arriving", C("بعد خمس دقايق", "ba3d khams da2aayi2", "in five minutes", leb = "ba3d khams d2eeye2")),
        contNote = "Like go, this uses the participle, not 3am — so I (m) and I (f) differ. On its own waaSil can also mean \"has arrived / is here\"."
    ),

    // ───────────── to prepare ─────────────
    verb(
        key = "prepare", tr = "7aDDar", ar = "حضّر", en = "to prepare",
        intro = "Dictionary form **حضّر — 7aDDar** = he prepared / got ready (food, a lesson, documents). For someone = **la-**: 7aDDart**illak** = I prepared for you. Also **جهّز — jahhaz**. Same root as **حضر — 7iDir** (watch / attend), but here the D is doubled.",
        e = EnV("prepare", "prepares", "prepared", "preparing"),
        presAr = "بحضّر|بتحضّر|بتحضّري|بتحضّرو|بيحضّر|بتحضّر|منحضّر|بيحضّرو",
        presPal = "ba7aDDir|bt7aDDir|bt7aDDri|bt7aDDru|bi7aDDir|bt7aDDir|bn7aDDir|bi7aDDru",
        presLeb = "b7aDDer|bt7aDDer|bt7aDDre|bt7aDDro|bi7aDDer|bt7aDDer|mn7aDDer|bi7aDDro",
        subjAr = "احضّر|تحضّر|تحضّري|تحضّرو|يحضّر|تحضّر|نحضّر|يحضّرو",
        subjPal = "a7aDDir|t7aDDir|t7aDDri|t7aDDru|y7aDDir|t7aDDir|n7aDDir|y7aDDru",
        subjLeb = "7aDDer|t7aDDer|t7aDDre|t7aDDro|y7aDDer|t7aDDer|n7aDDer|y7aDDro",
        pastAr = "حضّرت|حضّرت|حضّرتي|حضّرتو|حضّر|حضّرت|حضّرنا|حضّرو",
        pastPal = "7aDDart|7aDDart|7aDDarti|7aDDartu|7aDDar|7aDDarat|7aDDarna|7aDDaru",
        pastLeb = "7aDDar(e)t|7aDDar(e)t|7aDDarte|7aDDarto|7aDDar|7aDDaret|7aDDarna|7aDDaro",
        cPres = C("الأكل كل يوم", "el-akl kull yoom", "the food every day", leb = "el-akel kell yom"),
        cPast = C("العشا مبارح", "el-3asha mbaari7", "dinner yesterday", leb = "el-3asha mbeere7"),
        cFut = C("الشنط بكرا", "esh-shunaT bukra", "the bags tomorrow", leb = "esh-shenaT bukra"),
        cCont = C("القهوة هلّق", "el-2ahwe halla2", "the coffee now", leb = "el-2ahwe hala2")
    ),

    // ───────────── to fix / repair ─────────────
    verb(
        key = "fix", tr = "Salla7", ar = "صلّح", en = "to fix / repair",
        intro = "Dictionary form **صلّح — Salla7** = he fixed / repaired / corrected. Also **زبّط — zabbaT** = he fixed / adjusted / got it to work, very common in speech. For someone = **la-**: Salla7**li** es-sayyaara = he fixed the car for me.",
        e = EnV("fix", "fixes", "fixed", "fixing"),
        presAr = "بصلّح|بتصلّح|بتصلّحي|بتصلّحو|بيصلّح|بتصلّح|منصلّح|بيصلّحو",
        presPal = "baSalli7|btSalli7|btSall7i|btSall7u|biSalli7|btSalli7|bnSalli7|biSall7u",
        presLeb = "bSalle7|btSalle7|btSall7e|btSall7o|biSalle7|btSalle7|mnSalle7|biSall7o",
        subjAr = "اصلّح|تصلّح|تصلّحي|تصلّحو|يصلّح|تصلّح|نصلّح|يصلّحو",
        subjPal = "aSalli7|tSalli7|tSall7i|tSall7u|ySalli7|tSalli7|nSalli7|ySall7u",
        subjLeb = "Salle7|tSalle7|tSall7e|tSall7o|ySalle7|tSalle7|nSalle7|ySall7o",
        pastAr = "صلّحت|صلّحت|صلّحتي|صلّحتو|صلّح|صلّحت|صلّحنا|صلّحو",
        pastPal = "Salla7t|Salla7t|Salla7ti|Salla7tu|Salla7|Salla7at|Salla7na|Salla7u",
        pastLeb = "Salla7(e)t|Salla7(e)t|Salla7te|Salla7to|Salla7|Salla7et|Salla7na|Salla7o",
        cPres = C("سيارات بالكراج", "sayyaaraat bil-karaaj", "cars in the garage", leb = "sayyaaraat bel-garaaj"),
        cPast = C("الباب مبارح", "el-baab mbaari7", "the door yesterday", leb = "el-beeb mbeere7"),
        cFut = C("التلفون بكرا", "et-talifoon bukra", "the phone tomorrow", leb = "et-telefon bukra"),
        cCont = C("الحنفية هلّق", "el-7anafiyye halla2", "the tap now", leb = "el-7anafiyye hala2")
    ),

    // ───────────── to break ─────────────
    verb(
        key = "break", tr = "kasar", ar = "كسر", en = "to break",
        intro = "Dictionary form **كسر — kasar** = he broke (something). When a thing breaks by itself use **انكسر — inkasar** = it broke / got broken: el-kaase inkasrat = the glass broke. A machine that stopped working is not \"broken\" with this verb: it is **خربان — kharbaan**. Doubled: kassar = smashed to pieces.",
        e = EnV("break", "breaks", "broke", "breaking"),
        presAr = "بكسر|بتكسر|بتكسري|بتكسرو|بيكسر|بتكسر|منكسر|بيكسرو",
        presPal = "baksir|btiksir|btiksiri|btiksiru|biksir|btiksir|bniksir|biksiru",
        presLeb = "beksor|bteksor|bteksre|bteksro|byeksor|bteksor|mneksor|byeksro",
        subjAr = "اكسر|تكسر|تكسري|تكسرو|يكسر|تكسر|نكسر|يكسرو",
        subjPal = "aksir|tiksir|tiksiri|tiksiru|yiksir|tiksir|niksir|yiksiru",
        subjLeb = "eksor|teksor|teksre|teksro|yeksor|teksor|neksor|yeksro",
        pastAr = "كسرت|كسرت|كسرتي|كسرتو|كسر|كسرت|كسرنا|كسرو",
        pastPal = "kasart|kasart|kasarti|kasartu|kasar|kasrat|kasarna|kasaru",
        pastLeb = "kasar(e)t|kasar(e)t|kasarte|kasarto|kasar|kasret|kasarna|kasaro",
        cPres = C("صحون كل مرّة", "S7uun kull marra", "plates every time", leb = "S7uun kell marra"),
        cPast = C("الشبّاك مبارح", "esh-shubbaak mbaari7", "the window yesterday", leb = "esh-shebbeek mbeere7"),
        cFut = C("الرقم القياسي بكرا", "er-raqam el-qiyaasi bukra", "the record tomorrow"),
        cCont = C("البيض هلّق", "el-beiD halla2", "the eggs now", leb = "el-beiD hala2")
    ),

    // ───────────── to pay ─────────────
    verb(
        key = "pay", tr = "dafa3", ar = "دفع", en = "to pay",
        intro = "Dictionary form **دفع — dafa3** = he paid (also: he pushed). Pay a person = **la-**: dafa3t **lal**-jarsoon. Pay for a thing = **3ala** or 7a22 (the price of): dafa3t 7a22 el-akl. By card = bil-biTaa2a, in cash = kaash.",
        e = EnV("pay", "pays", "paid", "paying"),
        presAr = "بدفع|بتدفع|بتدفعي|بتدفعو|بيدفع|بتدفع|مندفع|بيدفعو",
        presPal = "badfa3|btidfa3|btidfa3i|btidfa3u|bidfa3|btidfa3|bnidfa3|bidfa3u",
        presLeb = "bedfa3|btedfa3|btedfa3e|btedfa3o|byedfa3|btedfa3|mnedfa3|byedfa3o",
        subjAr = "ادفع|تدفع|تدفعي|تدفعو|يدفع|تدفع|ندفع|يدفعو",
        subjPal = "adfa3|tidfa3|tidfa3i|tidfa3u|yidfa3|tidfa3|nidfa3|yidfa3u",
        subjLeb = "edfa3|tedfa3|tedfa3e|tedfa3o|yedfa3|tedfa3|nedfa3|yedfa3o",
        pastAr = "دفعت|دفعت|دفعتي|دفعتو|دفع|دفعت|دفعنا|دفعو",
        pastPal = "dafa3t|dafa3t|dafa3ti|dafa3tu|dafa3|daf3at|dafa3na|dafa3u",
        pastLeb = "dafa3(e)t|dafa3(e)t|dafa3te|dafa3to|dafa3|daf3et|dafa3na|dafa3o",
        cPres = C("الإيجار كل شهر", "el-iijaar kull shaher", "the rent every month", leb = "el-iijaar kell shaher"),
        cPast = C("الحساب مبارح", "el-7isaab mbaari7", "the bill yesterday", leb = "el-7seeb mbeere7"),
        cFut = C("الفاتورة بكرا", "el-faatuura bukra", "the invoice tomorrow"),
        cCont = C("كاش هلّق", "kaash halla2", "in cash now", leb = "kaash hala2")
    ),

    // ───────────── to earn / gain ─────────────
    verb(
        key = "earn", tr = "kisib · Leb kasab", ar = "كسب", en = "to earn / gain",
        intro = "Dictionary form **كسب — kisib** (Leb **kasab**) = he earned / gained / won. For earning a salary, the Lebanese verb is **قبض — 2abaD** = he got paid (present ye2baD): 2abaDt mbeere7 = I got paid yesterday. Winning a game or making a profit is also **ربح — ribi7**. Making money = **Talla3 maSaari**.",
        e = EnV("earn", "earns", "earned", "earning"),
        presAr = "بكسب|بتكسب|بتكسبي|بتكسبو|بيكسب|بتكسب|منكسب|بيكسبو",
        presPal = "baksab|btiksab|btiksabi|btiksabu|biksab|btiksab|bniksab|biksabu",
        presLeb = "beksab|bteksab|bteksabe|bteksabo|byeksab|bteksab|mneksab|byeksabo",
        subjAr = "اكسب|تكسب|تكسبي|تكسبو|يكسب|تكسب|نكسب|يكسبو",
        subjPal = "aksab|tiksab|tiksabi|tiksabu|yiksab|tiksab|niksab|yiksabu",
        subjLeb = "eksab|teksab|teksabe|teksabo|yeksab|teksab|neksab|yeksabo",
        pastAr = "كسبت|كسبت|كسبتي|كسبتو|كسب|كسبت|كسبنا|كسبو",
        pastPal = "ksibt|ksibt|ksibti|ksibtu|kisib|kisbat|ksibna|kisbu",
        pastLeb = "kasab(e)t|kasab(e)t|kasabte|kasabto|kasab|kasabet|kasabna|kasabo",
        cPres = C("مصاري منيحة", "maSaari mnii7a", "good money"),
        cPast = C("ألف دولار مبارح", "alf dolaar mbaari7", "a thousand dollars yesterday", leb = "alf dolaar mbeere7"),
        cFut = C("أكتر السنة الجاي", "aktar es-sane ej-jaaye", "more next year", leb = "aktar es-sene ej-jeeye"),
        cCont = C("كتير هلّق", "ktiir halla2", "a lot now", leb = "ktiir hala2")
    ),

    // ───────────── to exchange (with each other) ─────────────
    verb(
        key = "exchange", tr = "tbaadal", ar = "تبادل", en = "to exchange (with each other)",
        intro = "Dictionary form **تبادل — tbaadal** = he exchanged, a swap between two sides: phone numbers, ideas, gifts. With someone = **ma3**. Exchanging one thing for another in a shop is **baddal** (see to replace). Changing money is **صرّف — Sarraf**: biddi aSarrif dolaar = I want to change dollars.",
        e = EnV("exchange", "exchanges", "exchanged", "exchanging"),
        presAr = "بتبادل|بتتبادل|بتتبادلي|بتتبادلو|بيتبادل|بتتبادل|منتبادل|بيتبادلو",
        presPal = "batbaadal|btitbaadal|btitbaadali|btitbaadalu|bitbaadal|btitbaadal|bnitbaadal|bitbaadalu",
        presLeb = "betbaadal|btetbaadal|btetbaadale|btetbaadalo|byetbaadal|btetbaadal|mnetbaadal|byetbaadalo",
        subjAr = "اتبادل|تتبادل|تتبادلي|تتبادلو|يتبادل|تتبادل|نتبادل|يتبادلو",
        subjPal = "atbaadal|titbaadal|titbaadali|titbaadalu|yitbaadal|titbaadal|nitbaadal|yitbaadalu",
        subjLeb = "etbaadal|tetbaadal|tetbaadale|tetbaadalo|yetbaadal|tetbaadal|netbaadal|yetbaadalo",
        pastAr = "تبادلت|تبادلت|تبادلتي|تبادلتو|تبادل|تبادلت|تبادلنا|تبادلو",
        pastPal = "tbaadalt|tbaadalt|tbaadalti|tbaadaltu|tbaadal|tbaadalat|tbaadalna|tbaadalu",
        pastLeb = "tbaadal(e)t|tbaadal(e)t|tbaadalte|tbaadalto|tbaadal|tbaadalet|tbaadalna|tbaadalo",
        cPres = C("الأفكار مع الفريق", "el-afkaar ma3 el-farii2", "ideas with the team"),
        cPast = C("الأرقام مع الجار مبارح", "el-ar2aam ma3 ej-jaar mbaari7", "numbers with the neighbour yesterday", leb = "el-ar2aam ma3 ej-jaar mbeere7"),
        cFut = C("الهدايا معهم بكرا", "el-hadaaya ma3hum bukra", "gifts with them tomorrow", leb = "el-hadeeya ma3on bukra"),
        cCont = C("الرسايل معها هلّق", "er-rasaayil ma3ha halla2", "messages with her now", leb = "er-raseeyel ma3a hala2")
    ),

    // ───────────── to replace / swap ─────────────
    verb(
        key = "replace", tr = "baddal", ar = "بدّل", en = "to replace / swap",
        intro = "Dictionary form **بدّل — baddal** = he replaced / exchanged. Replace X **with** Y = baddal X **bi-** Y: biddi abaddil hal-2amiiS **bi**-nimra azghar = I want to exchange this shirt for a smaller size. Also **غيّر — ghayyar** = to change. Related: **بدل — badal** = instead of.",
        e = EnV("replace", "replaces", "replaced", "replacing"),
        presAr = "ببدّل|بتبدّل|بتبدّلي|بتبدّلو|بيبدّل|بتبدّل|منبدّل|بيبدّلو",
        presPal = "babaddil|btbaddil|btbaddli|btbaddlu|bibaddil|btbaddil|bnbaddil|bibaddlu",
        presLeb = "bbaddel|btbaddel|btbaddle|btbaddlo|bibaddel|btbaddel|mnbaddel|bibaddlo",
        subjAr = "ابدّل|تبدّل|تبدّلي|تبدّلو|يبدّل|تبدّل|نبدّل|يبدّلو",
        subjPal = "abaddil|tbaddil|tbaddli|tbaddlu|ybaddil|tbaddil|nbaddil|ybaddlu",
        subjLeb = "baddel|tbaddel|tbaddle|tbaddlo|ybaddel|tbaddel|nbaddel|ybaddlo",
        pastAr = "بدّلت|بدّلت|بدّلتي|بدّلتو|بدّل|بدّلت|بدّلنا|بدّلو",
        pastPal = "baddalt|baddalt|baddalti|baddaltu|baddal|baddalat|baddalna|baddalu",
        pastLeb = "baddal(e)t|baddal(e)t|baddalte|baddalto|baddal|baddalet|baddalna|baddalo",
        cPres = C("الفلتر كل شهر", "el-filter kull shaher", "the filter every month", leb = "el-filter kell shaher"),
        cPast = C("البطّارية مبارح", "el-baTTaariyye mbaari7", "the battery yesterday", leb = "el-baTTaariyye mbeere7"),
        cFut = C("القميص بكرا", "el-2amiiS bukra", "the shirt tomorrow"),
        cCont = C("اللمبة هلّق", "el-lamba halla2", "the light bulb now", leb = "el-lamba hala2")
    )
)

// Menu tabs. A verb missing from every category still shows up under "Other".
private val EV_CATEGORIES: List<Pair<String, List<EV>>> = listOf(
    "Be, Have, Want, Can" to "be have want able",
    "Mind and Feelings" to "think decide know feel depend",
    "Trying and Checking" to "try attempt check verify distinguish",
    "Seeing and Hearing" to "see listen watch watch2",
    "Talking" to "talk say tell argue convince shout",
    "Moving and Position" to "go arrive visit sit stand",
    "Eating and Sleeping" to "eat drink sleep",
    "Work and Doing" to "work make prepare fix break start finish",
    "Hands and Things" to "give take get put pickup throw open",
    "Money and Exchange" to "buy sell pay earn exchange replace"
).map { (name, keys) -> name to keys.split(" ").mapNotNull { k -> EV_VERBS.firstOrNull { it.key == k } } }
    .let { cats ->
        val placed = cats.flatMap { it.second }.toSet()
        val rest = EV_VERBS.filter { it !in placed }
        if (rest.isEmpty()) cats else cats + ("Other" to rest)
    }

// ───────────────────────── Screens ─────────────────────────

private const val ALL_VERBS = "All"

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ElaborateVerbsMenuScreen(navController: NavController) {
    var selected by rememberSaveable { mutableStateOf(ALL_VERBS) }
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ExNote(
            "Tap a category to see only its verbs. Arabic has no infinitive (\"to go\"). Each button shows the **dictionary form** = \"he did\" (past, he): **raa7** = he went. " +
                "Each verb screen has a full sentence for every person in the **present**, **past**, **future (ra7)** and **present continuous (3am)**. " +
                "Palestinian first, then **Leb** (Lebanese) whenever it is different."
        )
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selected == ALL_VERBS,
                onClick = { selected = ALL_VERBS },
                label = { Text("All (${EV_VERBS.size})") }
            )
            EV_CATEGORIES.forEach { (name, _) ->
                FilterChip(selected = selected == name, onClick = { selected = name }, label = { Text(name) })
            }
        }
        EV_CATEGORIES.filter { selected == ALL_VERBS || it.first == selected }.forEach { (name, verbs) ->
            ExSection(name)
            verbs.forEach { v ->
                Button(
                    onClick = { navController.navigate("examples_elaborate_verb/${v.key}") },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Text(fixArabizi(v.label), textAlign = TextAlign.Center)
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

internal fun elaborateVerbTitle(key: String?): String =
    EV_VERBS.firstOrNull { it.key == key }?.en ?: "Verb"

@Composable
fun ElaborateVerbScreen(key: String?) {
    val v = EV_VERBS.firstOrNull { it.key == key } ?: EV_VERBS.first()
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = richText("**${v.label}**"),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        ExBody(v.intro)
        ExNote(
            "In Levantine verbs, **I**, **we**, **you (plural)** and **they** are the same for men and women — so those rows say \"m & f — same\". " +
                "The old feminine plural (MSA antunna / hunna) is gone (some villages and Bedouin dialects still keep -in). " +
                "There is no neuter \"it\": a thing is either m (huwwe) or f (hiyye). The pronoun (ana, inta…) is optional — the verb already shows who."
        )

        EVTense("Present — b- + verb (habits, facts)", v.present, v.presentNote)
        EVTense("Past", v.past, v.pastNote)
        EVTense("Future — رح ra7 + verb without b-", v.future, v.futureNote)
        EVTense(
            "Present Continuous — عم 3am (right now)", v.cont,
            v.contNote ?: if (v.cont != null)
                "Palestinian keeps the b-: 3am bashrab. Lebanese very often drops it: 3am eshrab (3am beshrab is heard too)."
            else null
        )
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun EVTense(title: String, t: T?, note: String?) {
    ExSection(title)
    if (note != null) ExNote(note)
    if (t == null) return

    val ar = expand(t.ar); val pal = expand(t.pal); val leb = expand(t.leb); val en = expand(t.en)
    val lebAr = t.lebAr?.let(::expand)
    val cAr = expand(t.c.ar); val cPal = expand(t.c.pal); val cEn = expand(t.c.en)
    val cLeb = expand(t.c.leb ?: t.c.pal)
    val cLebAr = expand(t.c.lebAr ?: t.c.ar)
    val showLebAr = t.lebAr != null || t.c.lebAr != null


    val rows = (0 until 12).map { s ->
        val p = SLOT8[s]
        EVRow(
            label = SLOT_LABEL[s],
            ar = join("${PRON_AR[p]} ${ar[s]}", cAr[s]),
            pal = join("${PRON_PAL[p]} ${pal[s]}", cPal[s]),
            leb = join("${PRON_LEB[p]} ${leb[s]}", cLeb[s]),
            lebAr = if (showLebAr) join("${PRON_LEB_AR[p]} ${(lebAr ?: ar)[s]}", cLebAr[s]) else null,
            en = join("${PRON_EN[p]} ${en[s]}", cEn[s]) + "."
        )
    }
    val shown = mutableListOf<EVRow>()
    var s = 0
    while (s < 12) {
        val pair = MERGED_LABEL[s]
        if (pair != null && rows[s].copy(label = "") == rows[s + 1].copy(label = "")) {
            shown += rows[s].copy(label = pair)
            s += 2
        } else {
            shown += rows[s]
            s += 1
        }
    }

    shown.forEach { r ->
        Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            Text(
                text = richText("**${r.label}**"),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = richText("    ${r.ar} — ${r.pal}"),
                style = MaterialTheme.typography.bodyMedium
            )
            if (r.leb != r.pal || r.lebAr != null) {
                val lebLine = if (r.lebAr != null) "${r.lebAr} — ${r.leb}" else r.leb
                Text(
                    text = richText("    **Leb** $lebLine"),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Text(
                text = richText("    ${r.en}"),
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
