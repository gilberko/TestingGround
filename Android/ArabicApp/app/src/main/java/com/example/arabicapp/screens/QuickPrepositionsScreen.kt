package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Markup: **x** = bold (see RichText.kt).

@Composable
fun QuickPrepositionsScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        QPBody("The most common place, time and person words, plus the basic joining words. Palestinian first, Lebanese after the · when it differs. For many more: Prepositions - Expanded.")

        QPSection("What Is a Preposition? What Is a Conjunction?")
        QPBody("A **preposition** links a noun (or pronoun) to the rest of the sentence. It tells you where, when, with whom, how: **in** the house, **on** the table, **with** you, **like** him. In Arabic, prepositions take pronoun endings: **ma3ak** (with you), **fiiha** (in it / her), **mitlo** (like him).")
        QPBody("A **conjunction** joins words or whole sentences: tea **and** coffee, tea **or** coffee, I want to come **but** I'm busy, I stayed home **because** I was tired. Conjunctions (w, aw, willa, bass, maadaam) never take pronoun endings — 3ashaan is a borderline case: as \"because\" it's a conjunction, but 3ashaanak (for you) works like a preposition.")
        QPExample("Easy test: if you can glue -ak (you) onto it, it's a preposition: ma3ak, fiik, mitlak. There is no \"w-ak\" or \"bass-ak\" — those are conjunctions.")

        QPSection("Place")
        QPSub("in / at (with, by) — بـ — b- / bi-")
        QPBody("**بـ — b-** is joined to the next word. b- + el- → **bil-**.")
        QPExample("ana **bil-beit** — أنا بالبيت — I'm at home  ·  **b-beirut** — in Beirut")
        QPExample("It means \"on\" only in a few set phrases: **bil-baaS** — on the bus. (On the phone is 3a: **3at-talifoon / 3al-telefon**.)")
        QPSub("on — على / عـ — 3ala / 3a")
        QPBody("**على — 3ala** is the full form; in speech it's usually **عـ — 3a**. 3a + el- → **3al-** (and 3at-, 3ash-… before sun letters).")
        QPExample("el-ktaab **3at-tawle** — الكتاب عالطاولة — the book is on the table")
        QPExample("raayi7 **3al-beit** — رايح عالبيت — going home (3a also = to, toward)")
        QPSub("under — تحت — ta7t · Leb ta7et")
        QPBody("The h is ح (7), not ه: **ta7t**.")
        QPExample("el-quTTa **ta7t** el-kanabe — القطة تحت الكنبة — the cat is under the sofa")
        QPSub("over / above / upstairs — فوق — foo2")
        QPExample("huwwe **foo2** — هو فوق — he's upstairs  ·  **foo2** el-beit — above the house")
        QPSub("in front of — قدّام — 2uddaam · Leb 2eddeem")
        QPExample("stannaani **2uddaam** el-maT3am — استنّاني قدّام المطعم — wait for me in front of the restaurant")
        QPSub("behind — ورا — wara")
        QPExample("es-sayyaara **wara** el-beit — السيارة ورا البيت — the car is behind the house")
        QPSub("next to — جنب — jamb (written janb) · Leb also حدّ — 7add")
        QPExample("saaken **jamb** el-jaam3a — ساكن جنب الجامعة — he lives next to the university  ·  Leb: **7add** el-jaam3a")
        QPSub("between — بين — bein")
        QPExample("**bein** el-bank w el-maT3am — بين البنك والمطعم — between the bank and the restaurant")
        QPSub("opposite / across from — قبال — 2baal  ·  also مقابل — m2aabel")
        QPExample("eS-Saydaliyye **2baal** el-jaame3 — الصيدلية قبال الجامع — the pharmacy is opposite the mosque")
        QPBody("**مواجه — mwaajeh** means \"facing\" (from MSA muwaajih) and is more formal. For everyday \"opposite\", 2baal is the safe choice.")

        QPSection("Time")
        QPSub("after — بعد — ba3d")
        QPExample("**ba3d** esh-shughl — بعد الشغل — after work  ·  **ba3d** bukra — the day after tomorrow")
        QPSub("before — قبل — 2abl · Leb 2abel")
        QPExample("**2abl** el-akel — قبل الأكل — before eating  ·  **2abel** saa3a — an hour ago (Leb)")

        QPSection("Person")
        QPSub("for / to (someone) — لـ — la- / li-")
        QPBody("Joined to the next word. With pronouns it becomes **il-**: ilak (for you m), ilik (f), ilo (him), ila (her).")
        QPExample("hayda **la-ilak** (Leb) / haada **ilak** (Pal) — this is for you (m)")
        QPExample("**2ultillo** — قلتلّو — I told him (2ult + l- + o: l- joins the verb)")
        QPSub("with — مع — ma3")
        QPBody("With endings: **ma3i** (with me) · **ma3ak** (you m) · **ma3ik** (you f) · **ma3o** (him) · **ma3a** (her) · **ma3na** (us) · **ma3kon / ma3kum** (you pl) · **ma3hon / ma3hum** (them).")
        QPExample("baaji **ma3ak** — باجي معك — I'll come with you (m)  ·  2ahwe **ma3 7aliib** — coffee with milk")
        QPExample("**ma3i** maSaari — معي مصاري — I have money on me (ma3i = \"with me\" = I have it on me)")
        QPSub("without — بلا / بدون — bala / bidoon")
        QPBody("**بلا — bala** is the everyday one in both dialects; **بدون — bidoon** (Leb **bdoon**) is also common and a bit more formal.")
        QPExample("2ahwe **bala** sukkar — قهوة بلا سكّر — coffee without sugar")
        QPExample("**bala ma** t7ess — بلا ما تحس — without (you) noticing  ·  **bidoon ma** yi7ki — without him saying anything  (bala ma / bidoon ma + verb)")
        QPSub("like — مثل / متل — mitl · Leb metl  ·  Pal also زيّ — zayy")
        QPBody("Yes — **metl** (written مثل, said متل) means \"like / similar to\", and it's a preposition: it goes before a noun and takes endings: **mitli** (like me) · **mitlak** (you m) · **mitlik** (you f) · **mitlo** (him) · **mitla** (her) · **mitilna** (us) · **mitilkon** (you pl) · **mitilhon** (them). Lebanese: metle, metlak, metlik, metlo, metla…")
        QPBody("Palestinian also uses **زيّ — zayy** in the same way: zayyi, zayyak, zayyo… Lebanese mostly metl. **mitl ma** (\"the way that / just as\") joins a whole sentence: mitl ma bidd(ak) — as you wish.")
        QPExample("bi7ki **mitl** abuu — بيحكي متل أبوه — he talks like his father  ·  Pal: **zayy** abuu")
        QPExample("**mitl ma** 2ult — متل ما قلت — just as I said  ·  **mish mitlak** — not like you (m)")

        QPSection("fi + Pronoun — fiiha, fiyyi, fiik …")
        QPBody("**فيها — fiiha** (often heard as \"feha\") is a real and very common word. It is **في — fi** (in — a preposition) + **ـها — -ha** (her / it-f). So it's a preposition with a pronoun ending — not a conjunction — and it literally means \"in it / in her\", not \"at it\".")
        QPBody("All persons: **fiyyi / fiini** (me) · **fiik** (you m) · **fiiki** (you f) · **fii** (him / it-m) · **fiiha** (her / it-f) · **fiina** (us) · **fiikon / fiikum** (you pl) · **fiihon / fiihum** (them). Lebanese: fiyye, fiike, fiyon.")
        QPBody("It has three uses:")
        QPExample("1. **in it / in her**: el-ghurfe **fiiha** shubbaakein — الغرفة فيها شبّاكين — the room has (lit. \"in it\") two windows")
        QPExample("2. **there is** (bare fii): **fii** 2ahwe? — is there coffee?  ·  **fiiha shi?** — is something wrong with it / her?  ·  **shu fii?** — what's up?")
        QPExample("3. **can** (ability / permission): **fiyyi** saa3dak? — can I help you (m)?  ·  **ma fiyyi** — I can't  ·  hiyye **ma fiiha** tiiji — she can't come")
        QPNote("Where it's used: fii (there is) and fiiha (in it) are the same all over the Levant. The \"can\" meaning (fiyyi, fiik, fiiha…) is everyday Lebanese and Syrian, and is also heard in Palestinian, where **ba2dar / bti2dar** (I can / you can) is very common too. Source for the \"can\" use: Wikivoyage Lebanese phrasebook — fiyyé esta3mil telephonak? (can I use your phone?).")

        QPSection("Conjunctions — and, or, but, because, as long as")
        QPSub("and — و — w- / wa")
        QPBody("**و — w** is written joined to the next word; before two consonants it's said **wi-** or **u-**.")
        QPExample("shaay **w** 2ahwe — شاي وقهوة — tea and coffee  ·  ana **w-**inti — me and you (f)")
        QPSub("or — أو / ولّا — aw / willa")
        QPBody("**أو — aw** in statements; **ولّا — willa** (Leb **walla**) in questions, when you ask someone to choose.")
        QPExample("bukra **aw** ba3do — بكرا أو بعده — tomorrow or the day after")
        QPExample("shaay **willa** 2ahwe? — شاي ولّا قهوة؟ — tea or coffee?")
        QPBody("**aw** often sounds like **ow** in fast speech (especially Lebanese) — same word. **willa** is really w + illa, \"and if not\", so it also means **or else**:")
        QPExample("jaay ma3i **willa** la2? — جاي معي ولّا لأ؟ — are you coming with me or not?")
        QPExample("isra3 **willa** bitfuutak el-baaS — إسرع ولّا بتفوتك الباص — hurry or (else) you'll miss the bus")
        QPExample("biddak shaay **aw** 2ahwe? — بدّك شاي أو قهوة؟ — would you like tea or coffee (something to drink)? — answer: ah / la2, not a choice")
        QPExample("**ya** bukra **ya** ba3do — يا بكرا يا بعده — either tomorrow or the day after")
        QPBody("Don't confuse **ولّا willa/walla** (or) with **والله wallah** (by God / really). More in Prepositions - Expanded → Two Words, Same Meaning.")
        QPSub("but — بس / لكن — bass / laakin")
        QPBody("**بس — bass** is the everyday \"but\" (it also means \"only\" and \"enough!\"). **لكن — laakin** is more formal.")
        QPExample("biddi aaji **bass** mashghuul — بدّي آجي بس مشغول — I want to come but I'm busy")
        QPExample("**bass** hek — only this  ·  **bass!** — enough!")
        QPSub("because / so that / for — عشان — 3ashaan · Leb 3ashen")
        QPBody("**عشان — 3ashaan** (often written **3ashan**) is the everyday Palestinian word for \"because\" and \"so that / in order to\". Lebanese stretch the vowel toward e, so you hear **3ashen**. Lebanese/Syrian also say **منشان — minshaan / mishaan** (Leb **minshen**), and everyone says **لأنّه — la2anno** for \"because\" (Leb **la2enno**).")
        QPExample("ma jiit **3ashaan** kunt ta3baan — ما جيت عشان كنت تعبان — I didn't come because I was tired (m)")
        QPExample("Leb: ma jiit **la2enno** kenet ta3baan — same meaning")
        QPExample("bat3allam 3arabi **3ashaan** a7ki ma3 el-m3allme — بتعلّم عربي عشان أحكي مع المعلّمة — I'm learning Arabic so (that) I can talk with the teacher")
        QPExample("haada **3ashaanak** — هاد عشانك — this is for you / for your sake (m)  ·  Leb: hayda **minshaanak**")
        QPBody("With a pronoun ending (**3ashaani, 3ashaanak, 3ashaanik…**) it means \"for (the sake of) me / you\" — so it can act like a preposition too.")
        QPSub("as long as / since (given that) — مادام — maadaam · Leb madem")
        QPBody("**مادام — maadaam** (Leb **madem**) = \"as long as\" or \"since / seeing that\". It joins a whole sentence; the second part often tells someone what to do. Also **طالما — Taalama** (more formal).")
        QPExample("**madem** inta hon, saa3edni — مادام إنت هون، ساعدني — since you're here, help me (to m)")
        QPExample("**maadaam** ma fi wa2t, khalliina nruu7 bukra — مادام ما في وقت، خلّينا نروح بكرا — since there's no time, let's go tomorrow")
        QPExample("**madem** 3am tshatte, ma fi ba7er — مادام عم تشتّي، ما في بحر — as long as it's raining, no beach (Leb)")
        QPBody("Sources online were thin for both words; they are standard everyday Levantine, but check the exact Lebanese sound with your teacher.")

        QPNote("**The letter q (ق)**\n" +
            "You're right: in Lebanese — and in city Palestinian (Jerusalem, Jaffa, Haifa, Nablus) and Damascus Syrian — ق is said as a glottal stop, written **2** in arabizi: 2uddaam/2eddeem, foo2, 2abl/2abel, 2baal.\n" +
            "But not everywhere: village (fellaHi) Palestinian often says **k** (kaal, fook, kuddaam), Bedouin and southern speakers say **g** (gaal), and Druze speakers keep a real **q**.\n" +
            "And not every word: words taken from MSA keep q in every dialect — qaanuun (law), thaqaafe (culture), qur2aan.")
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun QPSection(text: String) {
    Spacer(modifier = Modifier.height(20.dp))
    Text(
        text = fixArabizi(text),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(8.dp))
    HorizontalDivider()
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun QPSub(text: String) {
    Spacer(modifier = Modifier.height(10.dp))
    Text(
        text = fixArabizi(text),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun QPBody(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun QPExample(text: String) {
    Text(
        text = richText("• $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(start = 8.dp, top = 2.dp, bottom = 2.dp)
    )
}

@Composable
private fun QPNote(text: String) {
    Spacer(modifier = Modifier.height(6.dp))
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Text(
            text = richText(text),
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(12.dp)
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}
