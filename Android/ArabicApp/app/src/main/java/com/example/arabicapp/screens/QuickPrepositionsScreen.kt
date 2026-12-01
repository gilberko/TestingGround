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
        QPBody("The most common place and time words, short. Palestinian first, Lebanese after the · when it differs. For many more (and conjunctions): Prepositions - Expanded.")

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
