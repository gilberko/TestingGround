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
fun AsMuchAsPossibleScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        AMPSection("1. mumken — Possible")
        AMPBody("**ممكن — mumken** (also said **mumkin**) = **possible**. It also works as \"maybe\" and \"can / may\".")
        AMPExample("mumken — ممكن — possible / maybe")
        AMPExample("mish mumken — مش ممكن — impossible / it can't be!")
        AMPExample("mumken aaji bukra? — ممكن آجي بكرا؟ — can I come tomorrow?")
        AMPBody("**شي ممكن — shi mumken** = \"a possible thing\". The order is thing + possible, because an Arabic adjective comes after its noun. Palestinian: **إشي ممكن — ishi mumken**.")
        AMPSection("2. The Best Possible… — No yalli")
        AMPBody("For \"the best price **that is possible**\", don't translate \"that is\". Use this pattern:")
        AMPBody("**a7san (best) + noun + mumken**")
        AMPExample("a7san shi mumken — أحسن شي ممكن — the best thing possible  ·  Pal: a7san ishi mumken — أحسن إشي ممكن")
        AMPExample("a7san si3r mumken — أحسن سعر ممكن — the best possible price")
        AMPExample("a2all si3r mumken — أقلّ سعر ممكن — the lowest possible price")
        AMPExample("akbar beit mumken — أكبر بيت ممكن — the biggest possible house")
        AMPExample("a2rab maT3am mumken — أقرب مطعم ممكن — the nearest possible restaurant")
        AMPExample("b-asra3 wa2t mumken — بأسرع وقت ممكن — as soon as possible (lit. \"in the fastest time possible\")")
        AMPNote("Two things to notice: the noun has no el- (a7san si3r, not a7san es-si3r), and with a feminine noun mumken usually becomes **ممكنة — mumkine**: a7san Tarii2a mumkine (أحسن طريقة ممكنة) = the best possible way. Hebrew says it with ש: המחיר הכי טוב **ש**אפשר. Arabic needs no such word here.")
        AMPSection("3. With yalli — The Best Price That I Can Pay")
        AMPBody("When a whole sentence follows (\"that **I can pay**\"), you can use **يللي — yalli** (Pal **illi**):")
        AMPExample("a7san si3r **yalli** fiyyi idfa3**o** — أحسن سعر يللي فيّي ادفعه — the best price that I can pay (Leb)")
        AMPExample("a7san si3r **illi** ba2dar adfa3**o** — أحسن سعر اللي بقدر ادفعه — the best price that I can pay (Pal)")
        AMPBody("You can also leave yalli out, because the noun has no el-:")
        AMPExample("a7san si3r fiyyi idfa3**o** — أحسن سعر فيّي ادفعه — the best price I can pay")
        AMPExample("a7san film shuft**o** — أحسن فيلم شفته — the best film I've seen")
        AMPBody("If the noun does have el-, yalli / illi is needed: **es-si3r yalli** fiyyi idfa3o — السعر يللي فيّي ادفعه — the price that I can pay.")
        AMPNote("The **-o** at the end of idfa3**o** means \"it\" and points back to the price: \"the best price that I can pay it\". fiyyi / fiini = \"I can\" in Lebanese; the verb after it has no b-. Both versions, with and without yalli, exist. We found no source that says which is more common, so it's a good question for your teacher.")
        AMPSection("4. What Does 2add Mean?")
        AMPBody("**قدّ — 2add** = **amount, size, extent**. With something after it, it means \"as much as / as big as\", like Hebrew **כמו** or **בגודל של**. You already know it from other words:")
        AMPExample("2addeish? — قدّيش؟ — how much? (2add + eish \"what\" = \"what amount?\")")
        AMPExample("huwwe 2addi — هو قدّي — he's my size / my age")
        AMPExample("hal-2add — هالقدّ — this much / that much")
        AMPExample("el-2amiiS 3ala 2addak — القميص على قدّك — the shirt is exactly your size (to m)")
        AMPExample("ba7ibbak 2add ed-dinya — بحبّك قدّ الدنيا — I love you as much as the whole world (to m)")
        AMPSection("5. 2add ma + Verb — As Much As I Can")
        AMPBody("Before a verb, add **ما — ma**: **قدّ ما — 2add ma** = \"as much as\". This ma does **not** mean \"not\"; it only joins 2add to the verb, like ש in Hebrew **כמה ש**אני יכול.")
        AMPExample("2add ma ba2dar — قدّ ما بقدر — as much as I can  ·  Leb: 2add ma be2dar")
        AMPExample("2add ma bti2dar — قدّ ما بتقدر — as much as you can (m)")
        AMPExample("2add ma bti2dari — قدّ ما بتقدري — as much as you can (f)")
        AMPExample("2add ma bi2dar — قدّ ما بيقدر — as much as he can")
        AMPExample("2add ma bti2dar — قدّ ما بتقدر — as much as she can")
        AMPExample("2add ma bni2dar — قدّ ما بنقدر — as much as we can")
        AMPExample("2add ma bti2daru — قدّ ما بتقدرو — as much as you can (pl)")
        AMPExample("2add ma bi2daru — قدّ ما بيقدرو — as much as they can")
        AMPNote("Careful with be2dar: in Lebanese be2dar / bi2dar is \"I can\", but in Palestinian bi2dar is \"he can\" and \"I can\" is ba2dar. You will also hear the verb without b- (2add ma a2dar), and **3ala** in front: **على قدّ ما — 3ala 2add ma**, with the same meaning.")
        AMPSub("The Lebanese \"can\": fiyyi, fiik")
        AMPExample("2add ma fiyyi — قدّ ما فيّي — as much as I can")
        AMPExample("2add ma fiik — قدّ ما فيك — as much as you can (m)")
        AMPExample("2add ma fiiki — قدّ ما فيكي — as much as you can (f)")
        AMPSub("With other words")
        AMPExample("2add ma biddak — قدّ ما بدّك — as much as you want (m)  ·  Leb: 2add ma baddak")
        AMPExample("2add ma 2dirt — قدّ ما قدرت — as much as I could")
        AMPSection("6. As Much As Possible")
        AMPBody("With no person at all (\"as much as possible\", not \"as much as **I can**\"):")
        AMPExample("2add el-imkaan — قدّ الإمكان — as much as possible (imkaan = possibility; more formal. MSA: قدر الإمكان — qadr al-imkaan)")
        AMPExample("2add ma mumken — قدّ ما ممكن — as much as possible")
        AMPNote("**2add ma mumken is not confirmed.** The meaning is clear, but we found no source that uses it, so please check it with your teacher. In everyday speech, naming the person is the safe choice: 2add ma ba2dar, 2add ma bti2dar, 2add ma fiik.")
        AMPSection("7. More Examples")
        AMPExample("khood 2add ma biddak — خود قدّ ما بدّك — take as much as you want (to m)")
        AMPExample("kul 2add ma bti2dar — كُل قدّ ما بتقدر — eat as much as you can (to m)")
        AMPExample("ra7 asaa3dak 2add ma ba2dar — رح اساعدك قدّ ما بقدر — I'll help you as much as I can (to m)")
        AMPExample("7aawli 3ala 2add ma bti2dari — حاولي على قدّ ما بتقدري — try as much as you can (to f)")
        AMPExample("ishtaghalt 2add ma 2dirt — اشتغلت قدّ ما قدرت — I worked as much as I could")
        AMPExample("naam 2add ma biddak — نام قدّ ما بدّك — sleep as much as you want (to m)")
        AMPExample("bi7ki 3arabi 2add ma bi2dar — بيحكي عربي قدّ ما بيقدر — he speaks Arabic as much as he can")
        AMPExample("ma ba2dar adfa3 hal-2add — ما بقدر ادفع هالقدّ — I can't pay that much")
        AMPExample("biddi a7san si3r mumken — بدّي أحسن سعر ممكن — I want the best possible price")
        AMPExample("haada a7san ishi mumken — هادا أحسن إشي ممكن — this is the best thing possible  ·  Leb: hayda a7san shi mumken")
        AMPExample("biddi arja3 b-asra3 wa2t mumken — بدّي ارجع بأسرع وقت ممكن — I want to go back as soon as possible")
        AMPExample("biddi adfa3 a2all shi mumken — بدّي ادفع أقلّ شي ممكن — I want to pay as little as possible")
        AMPSection("8. Quick Reference")
        AMPBody("the best … possible: **a7san + noun + mumken** (a7san si3r mumken)")
        AMPBody("the best … that I can …: **a7san + noun + (yalli / illi) + sentence** (a7san si3r yalli fiyyi idfa3o)")
        AMPBody("as much as I can: **2add ma ba2dar** (Leb **2add ma be2dar / fiyyi**)")
        AMPBody("as much as you want: **2add ma biddak** (m) / **2add ma biddik** (f)")
        AMPBody("as much as possible: **2add el-imkaan** (more formal)")
        AMPBody("as soon as possible: **b-asra3 wa2t mumken**")
        AMPNote("See also: This and That, Here and There (yalli), Comparisons (a7san, a2all), and Simple Dictionary → First Words (the uses of ma).")
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun AMPSection(text: String) {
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
private fun AMPSub(text: String) {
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
private fun AMPBody(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun AMPExample(text: String) {
    Text(
        text = richText("• " + boldExampleLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(start = 8.dp, top = 2.dp, bottom = 2.dp)
    )
}

@Composable
private fun AMPNote(text: String) {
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
