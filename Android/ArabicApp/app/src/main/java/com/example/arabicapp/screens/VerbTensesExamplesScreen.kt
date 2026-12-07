package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Each verb: 8 forms per tense, separated by "|", in this subject order:
// I · you (m) · you (f) · he / it (m) · she / it (f) · we · you (pl) · they
// Palestinian first, Lebanese after the ·  (Lebanese plural ending -o, f ending -e).

private val VT_SUBJECTS = listOf(
    "I — أنا ana (m & f)",
    "you (m) — إنت inta · Leb enta",
    "you (f) — إنتِ inti · Leb enti",
    "he / it (m) — هو huwwe",
    "she / it (f) — هي hiyye",
    "we — إحنا i7na · Leb ne7na",
    "you (pl) — إنتو intu · Leb into",
    "they — همّ humme · Leb hinne"
)

private val VT_KAAN_AR = "كنت|كنت|كنتي|كان|كانت|كنّا|كنتو|كانو".split("|")
private val VT_KAAN_PAL = "kunt|kunt|kunti|kaan|kaanat|kunna|kuntu|kaanu".split("|")
private val VT_KAAN_LEB = "ken(e)t|ken(e)t|kente|keen|kenet|kenna|kento|keeno".split("|")

private data class VTVerb(
    val chip: String,
    val title: String,
    val intro: String,
    val presentNote: String? = null,
    val presAr: String, val presPal: String, val presLeb: String,
    // present continuous: null = normal 3am + present table
    val contNote: String? = null,
    val contTable: Triple<String, String, String>? = null,
    val contUsesTable: Boolean = true,
    val subjAr: String, val subjPal: String, val subjLeb: String,
    val futureNote: String? = null,
    val pastAr: String, val pastPal: String, val pastLeb: String,
    val pastNote: String? = null,
    val pastContNote: String? = null,
    val pastContWith3am: Boolean = true,
    val impAr: String, val impPal: String, val impLeb: String,
    val impNote: String? = null,
    val examples: List<String> = emptyList()
)

private val VT_VERBS = listOf(
    VTVerb(
        chip = "Work",
        title = "to work — اشتغل — ishtaghal",
        intro = "Arabic has no infinitive like \"to work\". The dictionary form is the past \"he\" form: **اشتغل — ishtaghal** (Leb **shtaghal**) = he worked. The noun \"work\" is **شغل — shughl** (Leb **shoghl**). Same root: **مشغول — mashghuul** = busy.",
        presAr = "بشتغل|بتشتغل|بتشتغلي|بيشتغل|بتشتغل|منشتغل|بتشتغلو|بيشتغلو",
        presPal = "bashtghil|btishtghil|btishtghili|bishtghil|btishtghil|bnishtghil / mnishtghil|btishtghilu|bishtghilu",
        presLeb = "beshteghel|bteshteghel|bteshteghle|byeshteghel|bteshteghel|mneshteghel|bteshteghlo|byeshteghlo",
        subjAr = "اشتغل|تشتغل|تشتغلي|يشتغل|تشتغل|نشتغل|تشتغلو|يشتغلو",
        subjPal = "ashtghil|tishtghil|tishtghili|yishtghil|tishtghil|nishtghil|tishtghilu|yishtghilu",
        subjLeb = "eshteghel|teshteghel|teshteghle|yeshteghel|teshteghel|neshteghel|teshteghlo|yeshteghlo",
        pastAr = "اشتغلت|اشتغلت|اشتغلتي|اشتغل|اشتغلت|اشتغلنا|اشتغلتو|اشتغلو",
        pastPal = "ishtaghalt|ishtaghalt|ishtaghalti|ishtaghal|ishtaghalat|ishtaghalna|ishtaghaltu|ishtaghalu",
        pastLeb = "shtaghal(e)t|shtaghal(e)t|shtaghalte|shtaghal|shtaghalet|shtaghalna|shtaghalto|shtaghalo",
        impAr = "اشتغل|اشتغلي|اشتغلو",
        impPal = "ishtghil|ishtghili|ishtghilu",
        impLeb = "shteghel|shteghle|shteghlo",
        examples = listOf(
            "وين بتشتغل؟ — wein btishtghil? · Leb wein bteshteghel? — Where do you (m) work?",
            "بشتغل بشركة هايتك — bashtghil b-sharikat haaytek — I work at a hi-tech company",
            "الماكينة ما بتشتغل — el-makiine ma btishtghil — the machine doesn't work (ishtaghal also = to function)"
        )
    ),
    VTVerb(
        chip = "Do",
        title = "to do / make — عمل — 3imil · Leb 3emel",
        intro = "Dictionary form **عمل — 3imil** (Leb **3emel**) = he did / made. Noun: **عمل — 3amal** (deed, work — more formal). The everyday question \"what are you doing?\" uses this verb: **shu 3am bti3mal?**",
        presAr = "بعمل|بتعمل|بتعملي|بيعمل|بتعمل|منعمل|بتعملو|بيعملو",
        presPal = "ba3mal|bti3mal|bti3mali|bi3mal|bti3mal|bni3mal / mni3mal|bti3malu|bi3malu",
        presLeb = "ba3mel|bta3mel|bta3mle|bya3mel|bta3mel|mna3mel|bta3mlo|bya3mlo",
        presentNote = "Palestinian also ba3mil, bti3mil… (village/northern). Lebanese uses a: bta3mel, bya3mel.",
        subjAr = "اعمل|تعمل|تعملي|يعمل|تعمل|نعمل|تعملو|يعملو",
        subjPal = "a3mal|ti3mal|ti3mali|yi3mal|ti3mal|ni3mal|ti3malu|yi3malu",
        subjLeb = "a3mel|ta3mel|ta3mle|ya3mel|ta3mel|na3mel|ta3mlo|ya3mlo",
        pastAr = "عملت|عملت|عملتي|عمل|عملت|عملنا|عملتو|عملو",
        pastPal = "3milt|3milt|3milti|3imil|3imlat|3milna|3miltu|3imlu",
        pastLeb = "3mel(e)t|3mel(e)t|3melte|3emel|3emlet|3melna|3melto|3emlo",
        impAr = "اعمل|اعملي|اعملو",
        impPal = "i3mal|i3mali|i3malu",
        impLeb = "3mol / 3mel|3mile|3milo",
        impNote = "Lebanese 3mol ma3ruuf / 3mel ma3ruuf = please (lit. \"do a favor\"). The Lebanese f/pl forms 3mile / 3milo are commonly heard; not confirmed by a dictionary source.",
        examples = listOf(
            "شو عم بتعمل؟ — shu 3am bti3mal? · Leb shu 3am ta3mel? — What are you (m) doing?",
            "شو عملتي مبارح؟ — shu 3milti mbaari7? · Leb shu 3melte mbeere7? — What did you (f) do yesterday?"
        )
    ),
    VTVerb(
        chip = "Eat",
        title = "to eat — أكل — akal",
        intro = "Dictionary form **أكل — akal** = he ate. The same letters as a noun: **أكل — akl** (Leb **akel**) = food. Hebrew parallel: אכל / אוכל.",
        presAr = "باكل|بتاكل|بتاكلي|بياكل|بتاكل|مناكل|بتاكلو|بياكلو",
        presPal = "baakul|btaakul|btaakli|byaakul|btaakul|bnaakul / mnaakul|btaaklu|byaaklu",
        presLeb = "baakol (also bekol)|btaakol|btaakle|byaakol|btaakol|mnaakol|btaaklo|byaaklo",
        subjAr = "آكل|تاكل|تاكلي|ياكل|تاكل|ناكل|تاكلو|ياكلو",
        subjPal = "aakul|taakul|taakli|yaakul|taakul|naakul|taaklu|yaaklu",
        subjLeb = "aakol (also ekol)|taakol|taakle|yaakol|taakol|naakol|taaklo|yaaklo",
        pastAr = "أكلت|أكلت|أكلتي|أكل|أكلت|أكلنا|أكلتو|أكلو",
        pastPal = "akalt|akalt|akalti|akal|akalat / akalit|akalna|akaltu|akalu",
        pastLeb = "akal(e)t|akal(e)t|akalte|akal|akalet|akalna|akalto|akalo",
        impAr = "كول|كلي|كلو",
        impPal = "kul|kuli|kulu",
        impLeb = "kool|kéli|kélu",
        impNote = "The imperative drops the a-: kul (eat!), not akul.",
        examples = listOf(
            "إنتِ بتاكلي لحمة؟ — inti btaakli la7me? · Leb enti btaakle la7me? — Do you (f) eat meat?",
            "أكلنا بمطعم لبناني — akalna b-maT3am libnaani — We ate at a Lebanese restaurant"
        )
    ),
    VTVerb(
        chip = "Drink",
        title = "to drink — شرب — shirib · Leb shereb",
        intro = "Dictionary form **شرب — shirib** (Leb **shereb**) = he drank. Noun: **شرب — shurb** (drinking) and **مشروب — mashruub** (a drink). Note the vowel: past has i (shirib), present has a (yishrab).",
        presAr = "بشرب|بتشرب|بتشربي|بيشرب|بتشرب|منشرب|بتشربو|بيشربو",
        presPal = "bashrab|btishrab|btishrabi|bishrab|btishrab|bnishrab / mnishrab|btishrabu|bishrabu",
        presLeb = "beshrab|bteshrab|bteshrabe|byeshrab|bteshrab|mneshrab|bteshrabo|byeshrabo",
        subjAr = "اشرب|تشرب|تشربي|يشرب|تشرب|نشرب|تشربو|يشربو",
        subjPal = "ashrab|tishrab|tishrabi|yishrab|tishrab|nishrab|tishrabu|yishrabu",
        subjLeb = "eshrab|teshrab|teshrabe|yeshrab|teshrab|neshrab|teshrabo|yeshrabo",
        pastAr = "شربت|شربت|شربتي|شرب|شربت|شربنا|شربتو|شربو",
        pastPal = "shribt|shribt|shribti|shirib|shirbat / shirbit|shribna|shribtu|shirbu",
        pastLeb = "shreb(e)t|shreb(e)t|shrebte|shereb|sherbet|shrebna|shrebto|sherbo",
        impAr = "اشرب|اشربي|اشربو",
        impPal = "ishrab|ishrabi|ishrabu",
        impLeb = "eshrab|eshrabe|eshrabo",
        examples = listOf(
            "شو بتشربي؟ — shu btishrabi? · Leb shu bteshrabe? — What will you (f) drink? / What do you drink?",
            "شرب قهوة وراح — shirib 2ahwe w-raa7 · Leb shereb 2ahwe w-raa7 — He drank coffee and left",
            "شرب also = to smoke: بشرب سجاير — bashrab sajaayer — I smoke cigarettes"
        )
    ),
    VTVerb(
        chip = "Know",
        title = "to know — عرف — 3irif · Leb 3eref",
        intro = "Dictionary form **عرف — 3irif** (Leb **3eref**) = he knew / found out. Noun: **معرفة — ma3rife** (knowledge, acquaintance). Also the participle **مش عارف — mish 3aarif** = I don't know.",
        presAr = "بعرف|بتعرف|بتعرفي|بيعرف|بتعرف|منعرف|بتعرفو|بيعرفو",
        presPal = "ba3raf|bti3raf|bti3rafi|bi3raf|bti3raf|bni3raf / mni3raf|bti3rafu|bi3rafu",
        presLeb = "ba3ref|bta3ref|bta3rfe|bya3ref|bta3ref|mna3ref|bta3rfo|bya3rfo",
        presentNote = "Palestinian also says ba3rif, bti3rif… Very common negative: ما بعرف — ma ba3raf (Pal ma ba3rafsh) — I don't know. Also the participle: ana 3aarif (m) / 3aarfe (f) — I know — here I (m) and I (f) DO differ.",
        contUsesTable = false,
        contNote = "\"Know\" is a state, not an action, so there is no \"I am knowing\": 3am ba3raf is not used. Just use the plain present: ba3raf = I know (now). The participle 3aarif / 3aarfe / 3aarfiin also means \"I know (it)\".",
        subjAr = "اعرف|تعرف|تعرفي|يعرف|تعرف|نعرف|تعرفو|يعرفو",
        subjPal = "a3raf|ti3raf|ti3rafi|yi3raf|ti3raf|ni3raf|ti3rafu|yi3rafu",
        subjLeb = "a3ref|ta3ref|ta3rfe|ya3ref|ta3ref|na3ref|ta3rfo|ya3rfo",
        futureNote = "ra7 ta3ref = you'll find out / you'll see.",
        pastAr = "عرفت|عرفت|عرفتي|عرف|عرفت|عرفنا|عرفتو|عرفو",
        pastPal = "3rift|3rift|3rifti|3irif|3irfat|3rifna|3riftu|3irfu",
        pastLeb = "3ref(e)t|3ref(e)t|3refte|3eref|3erfet|3refna|3refto|3erfo",
        pastNote = "The past usually means \"found out / realized\": 3rift = I found out. For \"I knew (all along)\", use kunt + present (below).",
        pastContWith3am = false,
        pastContNote = "No 3am here either. kaan + present = \"knew / used to know\": kunt ba3raf = I knew.",
        impAr = "اعرف|اعرفي|اعرفو",
        impPal = "i3raf|i3rafi|i3rafu",
        impLeb = "3ref|3erfe|3erfo",
        impNote = "Rare. Used mainly as \"know that… / be aware\": i3raf inno… = know (that)…",
        examples = listOf(
            "بتعرف وين المحطة؟ — bti3raf wein el-ma7aTTa? · Leb bta3ref wein el-ma7aTTa? — Do you (m) know where the station is?",
            "كنت بعرف إنّو رح ييجي — kunt ba3raf innu ra7 yiiji — I knew he would come"
        )
    ),
    VTVerb(
        chip = "Think",
        title = "to think — فكّر — fakkar",
        intro = "Dictionary form **فكّر — fakkar** = he thought (about). Noun: **فكرة — fikra** (an idea) and **تفكير — tafkiir** (thinking). The doubled kk (shadda) stays in every form.",
        presAr = "بفكّر|بتفكّر|بتفكّري|بيفكّر|بتفكّر|منفكّر|بتفكّرو|بيفكّرو",
        presPal = "bafakkir / bfakkir|btfakkir|btfakkri|bifakkir|btfakkir|bnfakkir / mnfakkir|btfakkru|bifakkru",
        presLeb = "bfakker|btfakker|btfakkre|bifakker|btfakker|mnfakker|btfakkro|bifakkro",
        presentNote = "\"I think that…\" (an opinion): bfakkir inno… works everywhere. Palestinian also says baftkir inno… (from iftakar) and Lebanese ba3te2ed inno… (I believe) — both commonly heard.",
        subjAr = "افكّر|تفكّر|تفكّري|يفكّر|تفكّر|نفكّر|تفكّرو|يفكّرو",
        subjPal = "afakkir|tfakkir|tfakkri|yfakkir|tfakkir|nfakkir|tfakkru|yfakkru",
        subjLeb = "fakker|tfakker|tfakkre|yfakker|tfakker|nfakker|tfakkro|yfakkro",
        pastAr = "فكّرت|فكّرت|فكّرتي|فكّر|فكّرت|فكّرنا|فكّرتو|فكّرو",
        pastPal = "fakkart|fakkart|fakkarti|fakkar|fakkarat|fakkarna|fakkartu|fakkaru",
        pastLeb = "fakkar(e)t|fakkar(e)t|fakkarte|fakkar|fakkaret|fakkarna|fakkarto|fakkaro",
        pastNote = "fakkart inno… = I thought that… (and I was wrong): fakkartak inta! — I thought it was you (m)!",
        impAr = "فكّر|فكّري|فكّرو",
        impPal = "fakkir|fakkri|fakkru",
        impLeb = "fakker|fakkre|fakkro",
        examples = listOf(
            "عم بفكّر بالموضوع — 3am bfakkir bil-mawDuu3 · Leb 3am fakker bel-mawDuu3 — I'm thinking about it",
            "فكّري منيح قبل ما تقرّري — fakkri mnii7 2abl ma t2arrri — think (f) well before you decide"
        )
    ),
    VTVerb(
        chip = "Go",
        title = "to go — راح — raa7",
        intro = "Dictionary form **راح — raa7** = he went. A hollow verb: the middle letter is a long vowel, so it shortens in the past (ru7t). Don't confuse it with **رح — ra7** (will), the future word — which actually comes from this verb!",
        presAr = "بروح|بتروح|بتروحي|بيروح|بتروح|منروح|بتروحو|بيروحو",
        presPal = "baruu7 / bruu7|btruu7|btruu7i|biruu7|btruu7|bnruu7 / mnruu7|btruu7u|biruu7u",
        presLeb = "bruu7|btruu7|btruu7e|byruu7|btruu7|mnruu7|btruu7o|byruu7o",
        contNote = "For \"I'm going (now / on my way)\" Levantine uses the participle, not 3am: **رايح — raayi7** (m) / **رايحة — raay7a** (f) / **رايحين — raay7iin** (pl). Here \"I\" changes with gender: a man says ana raayi7, a woman says ana raay7a. 3am bruu7 means \"I've been going (these days)\": 3am bruu7 3an-naadi kull yoom.",
        contTable = Triple(
            "رايح / رايحة|رايح|رايحة|رايح|رايحة|رايحين|رايحين|رايحين",
            "raayi7 (m) / raay7a (f)|raayi7|raay7a|raayi7|raay7a|raay7iin|raay7iin|raay7iin",
            "raaye7 (m) / raay7a (f)|raaye7|raay7a|raaye7|raay7a|raay7iin|raay7iin|raay7iin"
        ),
        subjAr = "اروح|تروح|تروحي|يروح|تروح|نروح|تروحو|يروحو",
        subjPal = "aruu7|truu7|truu7i|yruu7|truu7|nruu7|truu7u|yruu7u",
        subjLeb = "ruu7|truu7|truu7e|yruu7|truu7|nruu7|truu7o|yruu7o",
        futureNote = "ra7 aruu7 — \"I will go\". The participle also works for plans: ana raayi7 3a-beirut bukra — I'm going to Beirut tomorrow.",
        pastAr = "رحت|رحت|رحتي|راح|راحت|رحنا|رحتو|راحو",
        pastPal = "ru7t|ru7t|ru7ti|raa7|raa7at|ru7na|ru7tu|raa7u",
        pastLeb = "re7(e)t|re7(e)t|re7te|raa7|raa7et|re7na|re7to|raa7o",
        pastContNote = "\"I was going (on my way)\" is usually kunt raayi7 / raay7a: kunt raayi7 3ash-shughl lamma shuftak — I was on my way to work when I saw you.",
        impAr = "روح|روحي|روحو",
        impPal = "ruu7|ruu7i|ruu7u",
        impLeb = "ruu7|ruu7e|ruu7o",
        impNote = "ruu7 is often \"go away / go on\". For \"come\": ta3a / ta3i / ta3u (see Imperative).",
        examples = listOf(
            "وين رايحة؟ — wein raay7a? — Where are you (f) going?",
            "رحنا عالبحر مبارح — ru7na 3al-ba7er mbaari7 · Leb re7na 3al-ba7er mbeere7 — We went to the beach yesterday"
        )
    ),
    VTVerb(
        chip = "Be",
        title = "to be — كان — kaan",
        intro = "Dictionary form **كان — kaan** = he was. In the present there is NO verb \"to be\": **ana ta3baan** = I (am) tired — just like Hebrew אני עייף. kaan appears in the past, the future, \"used to\", and in the b-present with a special meaning.",
        presentNote = "Present = no verb. The adjective after the pronoun agrees — so here \"I (m)\" and \"I (f)\" DO differ. Table: \"I am happy\" with مبسوط mabsuuT. Below that: the b-form bkuun, which means \"I'm (usually)\" or \"I'll be\" — not \"I am\" right now.",
        presAr = "أنا مبسوط / مبسوطة|إنت مبسوط|إنتِ مبسوطة|هو مبسوط|هي مبسوطة|إحنا مبسوطين|إنتو مبسوطين|همّ مبسوطين",
        presPal = "ana mabsuuT (m) / mabsuuTa (f)|inta mabsuuT|inti mabsuuTa|huwwe mabsuuT|hiyye mabsuuTa|i7na mabsuuTiin|intu mabsuuTiin|humme mabsuuTiin",
        presLeb = "ana mabsuuT / mabsuuTa|enta mabsuuT|enti mabsuuTa|huwwe mabsuuT|hiyye mabsuuTa|ne7na mabsuuTiin|into mabsuuTiin|hinne mabsuuTiin",
        contUsesTable = false,
        contNote = "Does not exist: there is no \"I am being\". The b-present (habitual / near future) is used instead:\n" +
            "بكون — Pal **bakuun / bkuun** · Leb **bkuun** — I'm (usually) / I'll be;  btkuun (you m / she) · btkuuni, Leb btkuune (you f) · bikuun (he) · mnkuun (we) · btkuunu, Leb btkuuno (you pl) · bikuunu, Leb bikuuno (they).\n" +
            "e.g. bakuun bil-beit es-saa3a sitte — I'll be home at six.  ·  ya3ni bikuun ta3baan — he's probably tired.",
        subjAr = "اكون|تكون|تكوني|يكون|تكون|نكون|تكونو|يكونو",
        subjPal = "akuun|tkuun|tkuuni|ykuun|tkuun|nkuun|tkuunu|ykuunu",
        subjLeb = "kuun|tkuun|tkuune|ykuun|tkuun|nkuun|tkuuno|ykuuno",
        futureNote = "ra7 akuun hunaak — I'll be there.",
        pastAr = "كنت|كنت|كنتي|كان|كانت|كنّا|كنتو|كانو",
        pastPal = "kunt|kunt|kunti|kaan|kaanat|kunna|kuntu|kaanu",
        pastLeb = "ken(e)t|ken(e)t|kente|keen|kenet|kenna|kento|keeno",
        pastNote = "kunt ta3baan / ta3baane — I was tired (m / f). Lebanese says the long a as ee: keen, keeno.",
        pastContWith3am = false,
        pastContNote = "Not used for \"to be\": the plain past already covers \"was / used to be\": kunt mabsuuT hunaak — I was (used to be) happy there. For a repeated state, kaan + bikuun is possible: kaan bikuun ta3baan ba3d esh-shughl — he used to be tired after work.",
        impAr = "كون|كوني|كونو",
        impPal = "kuun|kuuni|kuunu",
        impLeb = "kuun|kuune|kuuno",
        impNote = "kuun mnii7! — be good (m)! · kuuni 7aassa — be careful (f). More often the negative: la tkuun / ma tkuun…",
        examples = listOf(
            "كان في ناس كتير — kaan fii naas ktiir — There were a lot of people (kaan fii = there was)",
            "رح يكون في حفلة — ra7 ykuun fii 7afle — There will be a party"
        )
    )
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VerbTensesExamplesScreen() {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val v = VT_VERBS[selected]
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ExBody("Pick a verb. Each one is shown in every tense for every person. Palestinian first; **Leb** = Lebanese. In verbs, \"I\" is the same for a man and a woman; the difference shows in **you (m) / you (f)** and **he / she**, and in participles and adjectives.")
        ExBody("Arabic has no neuter \"it\": every thing is either m (huwwe) or f (hiyye), so \"it\" uses the he or she form — el-ktaab (m) → huwwe; es-sayyaara (f) → hiyye.")
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            VT_VERBS.forEachIndexed { i, verb ->
                FilterChip(
                    selected = i == selected,
                    onClick = { selected = i },
                    label = { Text(verb.chip) }
                )
            }
        }

        ExSection(v.title)
        ExBody(v.intro)

        // 1. Present
        ExSection(if (v.chip == "Be") "Present — no verb" else "Present — b- + verb")
        if (v.presentNote != null) ExNote(v.presentNote)
        VTTable(v.presAr, v.presPal, v.presLeb)

        // 2. Present continuous
        ExSection("Present Continuous — 3am")
        if (v.contUsesTable && v.contTable == null) {
            ExBody("عم 3am + the present = happening right now. Lebanese often drops the b-: 3am eshrab, 3am yeshrab (both are heard).")
            VTTable(
                prefixAll("عم ", v.presAr),
                prefixAll("3am ", v.presPal),
                prefixAll("3am ", v.presLeb)
            )
        }
        if (v.contNote != null) ExNote(v.contNote)
        v.contTable?.let { VTTable(it.first, it.second, it.third) }

        // 3. Future
        ExSection("Future — ra7 + verb (no b-)")
        ExBody("رح ra7 + the verb without b-. Palestinian also uses the shorter **7a-** (7a-ashrab), and **biddi** + verb (\"I want to / I'm going to\").")
        if (v.futureNote != null) ExNote(v.futureNote)
        VTTable(prefixAll("رح ", v.subjAr), prefixAll("ra7 ", v.subjPal), prefixAll("ra7 ", v.subjLeb))

        // 4. Past
        ExSection("Past")
        if (v.pastNote != null) ExNote(v.pastNote)
        VTTable(v.pastAr, v.pastPal, v.pastLeb)

        // 5. Past continuous
        ExSection("Past Continuous — kaan (+ 3am) + present")
        if (v.pastContNote != null) ExNote(v.pastContNote)
        if (v.chip != "Be") {
            ExBody(
                if (v.pastContWith3am)
                    "kaan (conjugated) + 3am + present = \"was …ing\". Without 3am it also means \"used to\": kunt + present."
                else
                    "kaan (conjugated) + present:"
            )
            val mid = if (v.pastContWith3am) " عم " else " "
            val midL = if (v.pastContWith3am) " 3am " else " "
            VTTable(
                combine(VT_KAAN_AR, mid, v.presAr),
                combine(VT_KAAN_PAL, midL, v.presPal),
                combine(VT_KAAN_LEB, midL, v.presLeb)
            )
        }

        // 6. Imperative
        ExSection("Imperative — commands")
        if (v.impNote != null) ExNote(v.impNote)
        VTImperative(v.impAr, v.impPal, v.impLeb)
        ExBody("Negative command = ما / لا + the you-form without b-: ma tishrab! (Pal also la tishrab!) — don't drink (m).")

        if (v.examples.isNotEmpty()) {
            ExSection("In Sentences")
            v.examples.forEach { ExBody("• $it") }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

private fun prefixAll(prefix: String, forms: String): String =
    forms.split("|").joinToString("|") { f ->
        // "a / b" alternatives each get the prefix
        f.split(" / ").joinToString(" / ") { prefix + it }
    }

private fun combine(kaan: List<String>, mid: String, forms: String): String =
    forms.split("|").mapIndexed { i, f -> kaan[i] + mid + f.substringBefore(" (").substringBefore(" / ") }.joinToString("|")

@Composable
private fun VTTable(ar: String, pal: String, leb: String) {
    val a = ar.split("|")
    val p = pal.split("|")
    val l = leb.split("|")
    Column(modifier = Modifier.fillMaxWidth()) {
        VT_SUBJECTS.forEachIndexed { i, subj ->
            Column(modifier = Modifier.padding(top = 6.dp)) {
                Text(
                    text = richText("**$subj**"),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
                val lebPart = if (l[i] == p[i]) "" else "  ·  **Leb** ${l[i]}"
                Text(
                    text = richText("    ${a[i]} — ${p[i]}$lebPart"),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun VTImperative(ar: String, pal: String, leb: String) {
    val a = ar.split("|")
    val p = pal.split("|")
    val l = leb.split("|")
    val who = listOf("to a man (m)", "to a woman (f)", "to a group (pl)")
    Column(modifier = Modifier.fillMaxWidth()) {
        who.forEachIndexed { i, w ->
            Column(modifier = Modifier.padding(top = 6.dp)) {
                Text(
                    text = richText("**$w**"),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
                val lebPart = if (l[i] == p[i]) "" else "  ·  **Leb** ${l[i]}"
                Text(
                    text = richText("    ${a[i]} — ${p[i]}$lebPart"),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
