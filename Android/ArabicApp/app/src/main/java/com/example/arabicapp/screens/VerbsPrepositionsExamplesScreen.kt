package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Markup: **x** = bold, __x__ = bold + underline (the preposition).
// Attached prefixes (بـ / لـ / عـ) are marked on the whole Arabic word so the letters keep joining.

@Composable
fun VerbsPrepositionsExamplesScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ExBody("How verbs and prepositions work together. The preposition is __underlined__, and the note under each sentence says which one it is and why. Palestinian first; **Leb** = Lebanese where it differs.")
        ExNote("Learn a verb together with its preposition: it is often not the one English uses, and sometimes Arabic uses none at all. A pronoun is attached to the preposition as an ending: **ma3** (with) → **ma3o** (with him).")

        ExSection("To or For a Person — la-")
        ExItem(
            "I'm telling you.",
            "to m: عم __بقلّك__ — 3am ba2ul__lak__  ·  to f: عم __بقلّك__ — 3am ba2ul__lik__",
            "**Leb** 3am 2el__lak__ (m)  ·  3am 2el__lik__ (f)",
            note = "Preposition: **la-** (to). \"Tell\" = 2aal la- = say TO, exactly like Hebrew אמר ל־. The la- joins the verb, and the vowel of 2uul gets short."
        )
        ExItem(
            "He told me.",
            "__قلّي__ — 2al__li__  (Leb 2al__le__)",
            "also: خبّرني — khabbarni",
            note = "Preposition: **la-** + me = -li. The second verb, khabbar (inform), takes the person directly, with **no preposition**: khabbar-ni."
        )
        ExItem(
            "I told them the truth.",
            "__قلتلهم__ الحقيقة — 2ult__ilhum__ el-7a2ii2a",
            "**Leb** 2elt__ellon__ el-7a2ii2a",
            note = "Preposition: **la-** + them = -ilhum."
        )
        ExItem(
            "I prepared this for you.",
            "to m: __حضّرتلك__ هاد — 7aDDart__illak__ haad  ·  to f: 7aDDart__illik__ haad",
            "**Leb** 7aDDart__ellak__ hayda (m)  ·  7aDDart__ellik__ hayda (f)",
            note = "Preposition: **la-** (for). The same la- covers both \"to\" and \"for\" a person, like Hebrew ל־."
        )
        ExItem(
            "I bought it for her.",
            "اشتريته __إلها__ — ishtareito __ilha__",
            "**Leb** shtareito __ela__",
            note = "Preposition: **la-**, here as a separate word (il- + ending), because the verb already carries -o (it). The thing bought is m; for a f thing: ishtareitha ilha."
        )

        ExSection("Watching and Looking — 3ala, or Nothing")
        ExItem(
            "I watched him.",
            "تفرّجت __عليه__ — tfarrajt __3aleih__  (Leb tfarrajet __3lei__)",
            note = "Preposition: **3ala** (on) + him. tfarraj means watch what someone or something is doing. If you mean \"I saw him\", use shaaf with **no preposition**: shufto (Leb shefto)."
        )
        ExItem(
            "I'm watching TV.",
            "عم بتفرّج __عالتلفزيون__ — 3am batfarraj __3at__-telfizyoon",
            "or: عم بحضر تلفزيون — 3am ba7Dar telfizyoon",
            note = "tfarraj needs **3ala** (3a + el + t → 3at-). The verb 7iDir (watch, attend) takes **no preposition**."
        )
        ExItem(
            "Look at me!",
            "to m: اطّلّع __عليّ__! — iTTalla3 __3alayy__!  ·  to f: iTTall3i __3alayy__!",
            note = "Preposition: **3ala** (on), where English says \"at\". Commonly heard; not confirmed by a source."
        )

        ExSection("With — ma3")
        ExItem(
            "I arrived with him.",
            "وصلت __معه__ — wSilt __ma3o__  (Leb wSelet __ma3o__)",
            note = "Preposition: **ma3** (with) + -o (him)."
        )
        ExItem(
            "I arrived with them.",
            "وصلت __معهم__ — wSilt __ma3hum__",
            "**Leb** wSelet __ma3on__",
            note = "Preposition: **ma3** + them. The verb does not change; only the ending on ma3 does."
        )
        ExItem(
            "I talked with her about work.",
            "حكيت __معها__ __عن__ الشغل — 7akeit __ma3ha__ __3an__ esh-shughl",
            "**Leb** 7akeit __ma3a__ __3an__ esh-shoghel",
            note = "Two prepositions with one verb: **ma3** for the person, **3an** (about) for the subject."
        )

        ExSection("Without — bala, biduun, min duun")
        ExItem(
            "He likes coffee without sugar.",
            "بيحبّ القهوة __بلا__ سكّر — bi7ibb el-2ahwe __bala__ sukkar",
            "also: __بدون__ سكّر — __biduun__ sukkar  ·  __من دون__ سكّر — __min duun__ sukkar",
            note = "Preposition: **bala** (without). All three mean the same. The verb 7abb (like, love) itself takes **no preposition**. Note el-2ahwe: a general liking uses the article."
        )
        ExItem(
            "I couldn't have done this without you.",
            "to m: ما كنت قدرت أعمل هاد __بلاك__ — ma kunt 2dirt a3mal haad __balaak__",
            "to f: ما كنت قدرت أعمل هاد __بلاكي__ — ma kunt 2dirt a3mal haad __balaaki__",
            "**Leb** ma kenet 2deret a3mel hayda __balaak__ (m)  ·  __balaaki__ (f)",
            note = "Preposition: **bala** + you. **ma kunt + past verb** = I wouldn't have / couldn't have. The endings are confirmed by a dictionary; the whole sentence is not confirmed by a source."
        )
        ExItem(
            "I couldn't have done this without her.",
            "ما كنت قدرت أعمل هاد __بلاها__ — ma kunt 2dirt a3mal haad __balaaha__",
            "also: __من دونها__ — __min duunha__  ·  __بدونها__ — __biduunha__",
            note = "Preposition: **bala** + her."
        )
        ExItem(
            "I couldn't have done this without him.",
            "ما كنت قدرت أعمل هاد __بلاه__ — ma kunt 2dirt a3mal haad __balaa__",
            "also: __من دونه__ — __min duuno__  ·  __بدونه__ — __biduuno__",
            note = "Preposition: **bala** + him. The h is written but barely heard, so balaa sounds almost like bala; min duuno is clearer."
        )

        ExSection("Where Things Are — by, near, behind, under, in")
        ExItem(
            "The car is parked by your house.",
            "السيارة صافّة __جنب__ بيتك — es-sayyaara Saaffe __janb__ beitak  (to f: beitik)",
            "**Leb** es-sayyaara Saaffe __7add__ beitak",
            note = "Preposition: **janb** (next to, by); Lebanese also **7add**. sayyaara is f, so the participle is Saaffe (m: Saaff / Saafif)."
        )
        ExItem(
            "The car is near the school.",
            "السيارة __قريبة من__ المدرسة — es-sayyaara __2ariibe min__ el-madrase",
            "**Leb** es-sayyaara __2ariibe men__ el-madrase",
            note = "Preposition: **min** (from): Arabic says \"near FROM\", like far from = b3iid 3an. 2ariib is an adjective, so with a f noun it is 2ariibe."
        )
        ExItem(
            "The US is north of Mexico.",
            "أميركا __شمال__ المكسيك — Ameerka __shamaal__ el-Meksiik",
            note = "**No preposition** for \"of\": shamaal (north) goes straight before the noun, like Hebrew צפון מקסיקו. In speech also shmaal."
        )
        ExItem(
            "This book fell behind the table.",
            "هالكتاب وقع __ورا__ الطاولة — hal-ktaab wi2i3 __wara__ eT-Taawle",
            "**Leb** hal-kteeb we2e3 __wara__ eT-Taawle",
            note = "Preposition: **wara** (behind). Off or from the table would be 3an: wi2i3 3an eT-Taawle."
        )
        ExItem(
            "The notebook is under the book.",
            "الدفتر __تحت__ الكتاب — ed-daftar __ta7t__ el-ktaab",
            "**Leb** ed-daftar __ta7t__ el-kteeb",
            note = "Preposition: **ta7t** (under), like Hebrew תחת. No verb \"is\" in the present."
        )
        ExItem(
            "The pencil is in the drawer.",
            "قلم الرصاص __بالجارور__ — 2alam er-rSaaS __bij__-jaaruur",
            "**Leb** 2alam er-rSaaS __bej__-jaaruur",
            note = "Preposition: **bi-** (in). bi + el + j → bij-. 2alam alone = pen; er-rSaaS (lead) makes it a pencil. jaaruur (drawer) is not confirmed by a source."
        )

        ExSection("From, To, Into")
        ExItem(
            "He is from Givatayim.",
            "هو __من__ جفعتايم — huwwe __min__ Givatayim  (Leb __men__)",
            note = "Preposition: **min** (from), like Hebrew מ־."
        )
        ExItem(
            "He is going to Haifa.",
            "هو رايح __على__ حيفا — huwwe raayi7 __3a__-7eifa  (Leb raaye7)",
            "also: رايح __لحيفا__ — raayi7 __la__-7eifa",
            note = "Preposition: **3ala**, short **3a-** (literally \"on\"), the usual word for going to a place. **la-** works too."
        )
        ExItem(
            "Put the key in the lock.",
            "to m: حطّ المفتاح __بالقفل__ — 7uTT el-miftaa7 __bil__-2ifl",
            "to f: حطّي المفتاح __بالقفل__ — 7uTTi el-miftaa7 __bil__-2ifl",
            "**Leb** 7eTT (m) / 7eTTe (f) el-meftee7 __bel__-2efel",
            note = "Preposition: **bi-** (in). Arabic does not separate \"in\" and \"into\": the verb already shows the movement. On the table would be 3a-: 7uTTo 3aT-Taawle."
        )
        ExItem(
            "We're going into the cave.",
            "إحنا فايتين __عالمغارة__ — i7na faaytiin __3al__-mghaara",
            "**Leb** ne7na feeytiin __3al__-mghaara",
            note = "Preposition: **3a-** (to). \"Go in / enter\" is one verb, faat, so \"into\" is already in it. juwwa (inside) can be added: faaytiin la-juwwa = we're going inside."
        )

        ExSection("About — 3an")
        ExItem(
            "I have never heard of this movie.",
            "عمري ما سمعت __عن__ هالفيلم — 3umri ma smi3t __3an__ hal-film",
            "**Leb** 3omre ma sme3et __3an__ hal-film",
            note = "Preposition: **3an** (about), like Hebrew שמע על. Without 3an, smi3t means you heard the thing itself: smi3t el-ghinniyye = I heard the song."
        )
        ExItem(
            "I read a book about the war.",
            "قريت كتاب __عن__ الحرب — 2areit ktaab __3an__ el-7arb",
            "**Leb** 2ariit kteeb __3an__ el-7areb",
            note = "Preposition: **3an** (about). Here it belongs to the noun: a book about."
        )
        ExItem(
            "He asked about you.",
            "to m: سأل __عنّك__ — sa2al __3annak__  ·  to f: sa2al __3annik__",
            note = "Preposition: **3an**. But asking a person takes **no preposition**: sa2alni = he asked me."
        )

        ExSection("Depending, Waiting, Fearing")
        ExItem(
            "I'm depending on you.",
            "to m: بعتمد __عليك__ — ba3timid __3aleik__  ·  to f: ba3timid __3aleiki__",
            "**Leb** be3temed __3leik__ (m)  ·  __3leike__ (f)",
            note = "Preposition: **3ala** (on), the same as English."
        )
        ExItem(
            "I'm waiting for you.",
            "عم بستنّاك — 3am bastannaak  (to f: bastannaaki)",
            note = "**No preposition**: Arabic says \"I wait you\"."
        )
        ExItem(
            "I'm afraid of dogs.",
            "بخاف __من__ الكلاب — bakhaaf __min__ el-klaab",
            note = "Preposition: **min** (from), like Hebrew מפחד מ־."
        )

        ExSection("Quick Reference — Verb + Preposition")
        ExBody("**la-** (to, for): 2aal la- (tell) · 7aDDar la- (prepare for) · ishtara la- (buy for) · dafa3 la- (pay someone)")
        ExBody("**3ala** (on, to, at): tfarraj 3ala (watch) · i3tamad 3ala (depend on) · raa7 3ala (go to) · wiSil 3ala (arrive at)")
        ExBody("**3an** (about): 7aka 3an (talk about) · simi3 3an (hear of) · sa2al 3an (ask about) · khabbar 3an (tell about)")
        ExBody("**min** (from): khaaf min (be afraid of) · t2akkad min (make sure of) · 2ariib min (near)")
        ExBody("**bi-** (in, with): 7aTT bi- (put in) · 7ass bi- (feel) · baddal … bi- (replace with)")
        ExBody("**ma3** (with): wiSil ma3 (arrive with) · 7aka ma3 (talk with) · tkhaana2 ma3 (argue with)")
        ExBody("**No preposition**: shaaf (see) · 7iDir (watch, attend) · khabbar (tell someone) · sa2al (ask someone) · stanna (wait for) · 7abb (love)")

        ExSection("The Endings — me, you, him, her, us, them")
        ExBody("Order: me · you (m) · you (f) · him · her · us · you (pl) · them")
        ExBody("**la-** — ili · ilak · ilik · ilo · ilha · ilna · ilkum · ilhum")
        ExBody("**ma3** — ma3i · ma3ak · ma3ik · ma3o · ma3ha · ma3na · ma3kum · ma3hum")
        ExBody("**3an** — 3anni · 3annak · 3annik · 3anno · 3anha · 3anna · 3ankum · 3anhum")
        ExBody("**min** — minni · minnak · minnik · minno · minha · minna · minkum · minhum")
        ExBody("**3ala** — 3alayy · 3aleik · 3aleiki · 3aleih · 3aleiha · 3aleina · 3aleikum · 3aleihum")
        ExBody("**bala** — balaay · balaak · balaaki · balaa · balaaha · balaana · balaakum · balaahum")
        ExNote("Lebanese usually drops the h: ma3**a** (with her), ma3**on** (with them), 3ann**a**, 3ann**on**.")

        Spacer(modifier = Modifier.height(24.dp))
    }
}
