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
fun OtherPronounsScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        OPSection("1. Who / Which / That — اللي illi")
        OPBody("**اللي — illi** (also **elli**, short **lli**) joins a description to a noun: \"the man **who**…\", \"the book **that**…\". It's like Hebrew **ש** / **אשר**.")
        OPBody("It never changes: same for m, f and plural, people and things.")
        OPExample("ez-zalame **illi** 3emel hek — الزلمة اللي عمل هيك — the man who did this")
        OPExample("el-bint **illi** saakne foo2 — البنت اللي ساكنة فوق — the girl who lives upstairs")
        OPExample("el-ktaab **illi** 2areito — الكتاب اللي قريتو — the book (that) I read")
        OPExample("en-naas **illi** shefnaahon — الناس اللي شفناهن — the people (that) we saw")

        OPSection("2. yalli, halli — Regional Forms")
        OPBody("**يللي — yalli** means exactly the same as illi. It's typical of **Lebanese and Syrian** (northern Levantine): el-bint **yalli** shefta — the girl I saw.")
        OPBody("Palestinian and Jordanian mostly say **illi / elli**. Syrian also has **هللي — halli**. Egyptian and Gulf use illi too (MSA: الذي alladhi / التي allati / الذين alladhiin).")
        OPBody("At the start of a phrase, Lebanese often use yalli for \"whoever / the one who\": **yalli** baddo yiji, yfaDDal — whoever wants to come, welcome.")

        OPSection("3. The Returning Pronoun — Just Like Hebrew")
        OPBody("When the noun isn't the subject of the description, a pronoun points back to it, exactly like Hebrew **המקום שראיתי אותו בו**:")
        OPExample("el-matra7 **illi** shefto **fi** — المطرح اللي شفتو فيه — the place where I saw him (lit. that I saw him in it)")
        OPExample("el-bint **illi** 7kiit **ma3a** — البنت اللي حكيت معها — the girl I talked with (lit. that I talked with her)")
        OPExample("el-ktaab **illi** 2areit**o** — the book that I read (lit. that I read it) — Hebrew הספר שקראתי (אותו)")
        OPExample("el-beit **illi** saaknin **fi** — البيت اللي ساكنين فيه — the house we live in")

        OPSection("4. No illi After \"a / an\"")
        OPBody("After an indefinite noun (\"a man\", \"a book\") speakers usually leave illi out, like MSA:")
        OPExample("shefet zalame bi7ki 3arabi — شفت زلمة بيحكي عربي — I saw a man (who) speaks Arabic")
        OPExample("baddi beit fi 7adii2a — بدّي بيت فيه حديقة — I want a house (that) has a garden")
        OPNote("This is a tendency, not a strict rule: you will hear illi after an indefinite noun too, especially in Syrian.")

        OPSection("5. Question Words: Where They Work and Where They Don't")
        OPBody("In English \"who\", \"where\", \"when\" can follow a noun: \"the man who…\", \"the place where…\". In Arabic, after a noun you use **illi**, not a question word:")
        OPExample("✔ ez-zalame **illi** 3emel hek — the man who did this   ✘ ez-zalame miin 3emel hek")
        OPExample("✔ el-matra7 **illi** shefet fi hayda — the place where I saw that   ✘ el-matra7 wein shefet hayda")
        OPExample("✔ el-yoom **illi** t3arrafna fi — the day (when) we met   ✘ el-yoom emta t3arrafna")
        Spacer(modifier = Modifier.height(8.dp))
        OPSub("a. Hidden questions — YES (no noun before them)")
        OPBody("A question inside a sentence uses the normal question word, just like English and Hebrew:")
        OPExample("ba3ref **miin** 3emela — بعرف مين عملها — I know who did it")
        OPExample("ba3ref **wein** saaken — بعرف وين ساكن — I know where he lives")
        OPExample("ma ba3ref **shu** Saar — ما بعرف شو صار — I don't know what happened")
        OPExample("2elli **emta** jaay — قلّي إمتى جاي — tell me when you're coming (to m; to f: jaaye)")
        OPExample("ma fhemet **kiif** 3emelha — ما فهمت كيف عملها — I didn't understand how he did it")
        OPExample("ma bta3ref **leish** za3laan — ما بتعرف ليش زعلان — you don't know why he's upset")
        OPExample("shu baddak? 3mel **shu** baddak — اعمل شو بدّك — do whatever you want")
        Spacer(modifier = Modifier.height(8.dp))
        OPSub("b. \"-ever\" words — question word + ما ma")
        OPExample("**miin ma** kaan — مين ما كان — whoever (it is)")
        OPExample("**shu ma** kaan — شو ما كان — whatever")
        OPExample("**wein ma** kaan — وين ما كان — wherever  ·  ruu7 **wein ma** baddak — go wherever you want")
        OPExample("**emta ma** baddak — إمتى ما بدّك — whenever you want")
        OPExample("**kiif ma** baddak — كيف ما بدّك — however you want")
        OPExample("**2add ma** — قدّ ما — however much: 2add ma Darast, ma fhemet — however much I studied, I didn't understand")
        Spacer(modifier = Modifier.height(8.dp))
        OPSub("c. \"when\" in a sentence — لمّا lamma")
        OPBody("For \"when\" that isn't a question, use **لمّا — lamma** (not emta):")
        OPExample("**lamma** shefto, 3reftu — لمّا شفتو، عرفتو — when I saw him, I recognized him")
        OPExample("2elli **lamma** tooSal — قلّي لمّا توصل — tell me when you arrive")

        OPNote("Summary: after a noun → **illi / yalli** (+ a returning pronoun). Inside a sentence with no noun before it → the question word (miin, shu, wein, emta, kiif, leish). \"-ever\" → question word + **ma**. Non-question \"when\" → **lamma**.")
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun OPSection(text: String) {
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
private fun OPSub(text: String) {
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
private fun OPBody(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun OPExample(text: String) {
    Text(
        text = richText("• $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(start = 8.dp, top = 2.dp, bottom = 2.dp)
    )
}

@Composable
private fun OPNote(text: String) {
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
