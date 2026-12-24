package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
        intro = "Dictionary form **تفرّج — tfarraj** = he watched, used with **3ala / 3a** (on): tfarraj 3al-film. Palestinians also simply say **shaaf** (saw) a movie. Same in Lebanon: **tfarraj 3a…**.",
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
    )
)

// ───────────────────────── Screens ─────────────────────────

@Composable
fun ElaborateVerbsMenuScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ExNote(
            "Arabic has no infinitive (\"to go\"). Each button shows the **dictionary form** = \"he did\" (past, he): **raa7** = he went. " +
                "Each verb screen has a full sentence for every person in the **present**, **past**, **future (ra7)** and **present continuous (3am)**. " +
                "Palestinian first, then **Leb** (Lebanese) whenever it is different."
        )
        EV_VERBS.forEach { v ->
            Button(
                onClick = { navController.navigate("examples_elaborate_verb/${v.key}") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                Text(fixArabizi(v.label), textAlign = TextAlign.Center)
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
