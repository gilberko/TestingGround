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
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private class VerbTab(val label: String, val content: @Composable () -> Unit)

private val VERB_TABS = listOf(
    VerbTab("go — ra7") { VerbGo() },
    VerbTab("come — ja") { VerbCome() },
    VerbTab("work — shtaghal") { VerbWork() },
    VerbTab("know — 3araf") { VerbKnow() },
    VerbTab("eat — akal") { VerbEat() },
    VerbTab("drink — shirib") { VerbDrink() },
    VerbTab("pay — dafa3") { VerbPay() },
    VerbTab("see — shaaf") { VerbSee() },
    VerbTab("speak — 7aka") { VerbSpeak() },
    VerbTab("watch — tfarraj") { VerbWatch() },
    VerbTab("hear — simi3") { VerbHear() },
    VerbTab("read — 2ara") { VerbRead() },
    VerbTab("write — katab") { VerbWrite() },
    VerbTab("return — raja3") { VerbReturn() },
    VerbTab("be — kaan") { VerbBe() },
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SimpleConjugatedVerbsScreen() {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    // The chips scroll with the content, so a tap on one always happens at the top of the page.
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        CVBodyText("Tap a verb to see its past, present, future and imperative.")
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            VERB_TABS.forEachIndexed { i, tab ->
                FilterChip(
                    selected = selected == i,
                    onClick = { selected = i },
                    label = { Text(fixArabizi(tab.label)) }
                )
            }
        }
        VERB_TABS[selected].content()
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun VerbGo() {
    Column {
        CVSectionHeader("راح — ra7 — to go")
        CVBodyText("Hollow verb (root r-w-7). Note: راح is ALSO used as the future particle — context distinguishes the two uses.")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا رحت — ana ru7t — I went")
        CVBodyText("إنت رحت — inta ru7t — you (m) went")
        CVBodyText("إنتِ رحتِ — inti ru7ti — you (f) went")
        CVBodyText("هو راح — huwwe ra7 — he went")
        CVBodyText("هي راحت — hiyye raa7at — she went")
        CVBodyText("إحنا رحنا — i7na ru7na — we went")
        CVBodyText("إنتو رحتو — intu ru7tu — you (pl) went")
        CVBodyText("هم راحو — humme raa7u — they went")
        CVSubHeader("Present")
        CVBodyText("أنا بروح — ana baru7 — I go")
        CVBodyText("إنت بتروح — inta btaru7 — you (m) go")
        CVBodyText("إنتِ بتروحي — inti btaru7i — you (f) go")
        CVBodyText("هو بيروح — huwwe byiru7 — he goes")
        CVBodyText("هي بتروح — hiyye btaru7 — she goes")
        CVBodyText("إحنا بنروح — i7na bnaru7 — we go")
        CVBodyText("إنتو بتروحو — intu btaru7u — you (pl) go")
        CVBodyText("هم بيروحو — humme byiru7u — they go")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بروح — 3am baru7 — I am going")
        CVBodyText("إنت عم بتروح — 3am btaru7 — you (m) are going")
        CVBodyText("إنتِ عم بتروحي — 3am btaru7i — you (f) are going")
        CVBodyText("هو عم بيروح — 3am byiru7 — he is going")
        CVBodyText("هي عم بتروح — 3am btaru7 — she is going")
        CVBodyText("إحنا عم بنروح — 3am bnaru7 — we are going")
        CVBodyText("إنتو عم بتروحو — 3am btaru7u — you (pl) are going")
        CVBodyText("هم عم بيروحو — 3am byiru7u — they are going")
        CVSubHeader("Future")
        CVBodyText("أنا راح روح — ra7 ru7 — I will go")
        CVBodyText("إنت راح تروح — ra7 tru7 — you (m) will go")
        CVBodyText("إنتِ راح تروحي — ra7 tru7i — you (f) will go")
        CVBodyText("هو راح يروح — ra7 yiru7 — he will go")
        CVBodyText("هي راح تروح — ra7 tru7 — she will go")
        CVBodyText("إحنا راح نروح — ra7 nru7 — we will go")
        CVBodyText("إنتو راح تروحو — ra7 tru7u — you (pl) will go")
        CVBodyText("هم راح يروحو — ra7 yiru7u — they will go")
    }
}

@Composable
private fun VerbCome() {
    Column {
        CVSectionHeader("جا — ja — to come")
        CVBodyText("Irregular verb. Present stem: yiji.")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا جيت — ana jiit — I came")
        CVBodyText("إنت جيت — inta jiit — you (m) came")
        CVBodyText("إنتِ جيتِ — inti jiiti — you (f) came")
        CVBodyText("هو جا — huwwe ja — he came")
        CVBodyText("هي جات — hiyye jaat — she came")
        CVBodyText("إحنا جينا — i7na jiina — we came")
        CVBodyText("إنتو جيتو — intu jiitu — you (pl) came")
        CVBodyText("هم جاو — humme jaau — they came")
        CVSubHeader("Present")
        CVBodyText("أنا بجي — ana bajji — I come")
        CVBodyText("إنت بتجي — inta btijji — you (m) come")
        CVBodyText("إنتِ بتجي — inti btijji — you (f) come")
        CVBodyText("هو بيجي — huwwe byiji — he comes")
        CVBodyText("هي بتجي — hiyye btiji — she comes")
        CVBodyText("إحنا بنجي — i7na bnjii — we come")
        CVBodyText("إنتو بتجو — intu btiju — you (pl) come")
        CVBodyText("هم بيجو — humme byiju — they come")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بجي — 3am bajji — I am coming")
        CVBodyText("إنت عم بتجي — 3am btijji — you (m) are coming")
        CVBodyText("إنتِ عم بتجي — 3am btijji — you (f) are coming")
        CVBodyText("هو عم بيجي — 3am byiji — he is coming")
        CVBodyText("هي عم بتجي — 3am btiji — she is coming")
        CVBodyText("إحنا عم بنجي — 3am bnjii — we are coming")
        CVBodyText("إنتو عم بتجو — 3am btiju — you (pl) are coming")
        CVBodyText("هم عم بيجو — 3am byiju — they are coming")
        CVSubHeader("Future")
        CVBodyText("أنا راح جي — ra7 ji — I will come")
        CVBodyText("إنت راح تجي — ra7 tiji — you (m) will come")
        CVBodyText("إنتِ راح تجي — ra7 tiji — you (f) will come")
        CVBodyText("هو راح يجي — ra7 yiji — he will come")
        CVBodyText("هي راح تجي — ra7 tiji — she will come")
        CVBodyText("إحنا راح نجي — ra7 nji — we will come")
        CVBodyText("إنتو راح تجو — ra7 tiju — you (pl) will come")
        CVBodyText("هم راح يجو — ra7 yiju — they will come")
    }
}

@Composable
private fun VerbWork() {
    Column {
        CVSectionHeader("اشتغل — shtaghal — to work")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا اشتغلت — ana shtaghalt — I worked")
        CVBodyText("إنت اشتغلت — inta shtaghalt — you (m) worked")
        CVBodyText("إنتِ اشتغلتِ — inti shtaghalti — you (f) worked")
        CVBodyText("هو اشتغل — huwwe shtaghal — he worked")
        CVBodyText("هي اشتغلت — hiyye shtaghalat — she worked")
        CVBodyText("إحنا اشتغلنا — i7na shtaghalna — we worked")
        CVBodyText("إنتو اشتغلتو — intu shtaghaltu — you (pl) worked")
        CVBodyText("هم اشتغلو — humme shtaghalu — they worked")
        CVSubHeader("Present")
        CVBodyText("أنا بشتغل — ana bishtaghil — I work")
        CVBodyText("إنت بتشتغل — inta btishtaghil — you (m) work")
        CVBodyText("إنتِ بتشتغلي — inti btishtaghli — you (f) work")
        CVBodyText("هو بيشتغل — huwwe byishtaghil — he works")
        CVBodyText("هي بتشتغل — hiyye btishtaghil — she works")
        CVBodyText("إحنا بنشتغل — i7na bnishtaghil — we work")
        CVBodyText("إنتو بتشتغلو — intu btishtaghlu — you (pl) work")
        CVBodyText("هم بيشتغلو — humme byishtaghlu — they work")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بشتغل — 3am bishtaghil — I am working")
        CVBodyText("إنت عم بتشتغل — 3am btishtaghil — you (m) are working")
        CVBodyText("إنتِ عم بتشتغلي — 3am btishtaghli — you (f) are working")
        CVBodyText("هو عم بيشتغل — 3am byishtaghil — he is working")
        CVBodyText("هي عم بتشتغل — 3am btishtaghil — she is working")
        CVBodyText("إحنا عم بنشتغل — 3am bnishtaghil — we are working")
        CVBodyText("إنتو عم بتشتغلو — 3am btishtaghlu — you (pl) are working")
        CVBodyText("هم عم بيشتغلو — 3am byishtaghlu — they are working")
        CVSubHeader("Future")
        CVBodyText("أنا راح اشتغل — ra7 ashtaghil — I will work")
        CVBodyText("إنت راح تشتغل — ra7 tishtaghil — you (m) will work")
        CVBodyText("إنتِ راح تشتغلي — ra7 tishtaghli — you (f) will work")
        CVBodyText("هو راح يشتغل — ra7 yishtaghil — he will work")
        CVBodyText("هي راح تشتغل — ra7 tishtaghil — she will work")
        CVBodyText("إحنا راح نشتغل — ra7 nishtaghil — we will work")
        CVBodyText("إنتو راح تشتغلو — ra7 tishtaghlu — you (pl) will work")
        CVBodyText("هم راح يشتغلو — ra7 yishtaghlu — they will work")
    }
}

@Composable
private fun VerbKnow() {
    Column {
        CVSectionHeader("عرف — 3araf — to know / to find out")
        CVBodyText("In Arabic, عرف (3irif) covers both \"to know\" and \"to find out / learn\" — they are the same verb.")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا عرفت — ana 3araft — I knew / found out")
        CVBodyText("إنت عرفت — inta 3araft — you (m) knew")
        CVBodyText("إنتِ عرفتِ — inti 3arafti — you (f) knew")
        CVBodyText("هو عرف — huwwe 3araf — he knew")
        CVBodyText("هي عرفت — hiyye 3arafat — she knew")
        CVBodyText("إحنا عرفنا — i7na 3arafna — we knew")
        CVBodyText("إنتو عرفتو — intu 3araftu — you (pl) knew")
        CVBodyText("هم عرفو — humme 3arafu — they knew")
        CVSubHeader("Present")
        CVBodyText("أنا بعرف — ana ba3rif — I know")
        CVBodyText("إنت بتعرف — inta bta3rif — you (m) know")
        CVBodyText("إنتِ بتعرفي — inti bta3rfi — you (f) know")
        CVBodyText("هو بيعرف — huwwe byi3rif — he knows")
        CVBodyText("هي بتعرف — hiyye bta3rif — she knows")
        CVBodyText("إحنا بنعرف — i7na bna3rif — we know")
        CVBodyText("إنتو بتعرفو — intu bta3rifu — you (pl) know")
        CVBodyText("هم بيعرفو — humme byi3rifu — they know")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بعرف — 3am ba3rif — I am finding out")
        CVBodyText("إنت عم بتعرف — 3am bta3rif — you (m) are finding out")
        CVBodyText("إنتِ عم بتعرفي — 3am bta3rfi — you (f) are finding out")
        CVBodyText("هو عم بيعرف — 3am byi3rif — he is finding out")
        CVBodyText("هي عم بتعرف — 3am bta3rif — she is finding out")
        CVBodyText("إحنا عم بنعرف — 3am bna3rif — we are finding out")
        CVBodyText("إنتو عم بتعرفو — 3am bta3rifu — you (pl) are finding out")
        CVBodyText("هم عم بيعرفو — 3am byi3rifu — they are finding out")
        CVSubHeader("Future")
        CVBodyText("أنا راح اعرف — ra7 a3rif — I will know / find out")
        CVBodyText("إنت راح تعرف — ra7 ta3rif — you (m) will know")
        CVBodyText("إنتِ راح تعرفي — ra7 ta3rfi — you (f) will know")
        CVBodyText("هو راح يعرف — ra7 yi3rif — he will know")
        CVBodyText("هي راح تعرف — ra7 ta3rif — she will know")
        CVBodyText("إحنا راح نعرف — ra7 na3rif — we will know")
        CVBodyText("إنتو راح تعرفو — ra7 ta3rifu — you (pl) will know")
        CVBodyText("هم راح يعرفو — ra7 yi3rifu — they will know")
    }
}

@Composable
private fun VerbEat() {
    Column {
        CVSectionHeader("أكل — akal — to eat")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا أكلت — ana akalt — I ate")
        CVBodyText("إنت أكلت — inta akalt — you (m) ate")
        CVBodyText("إنتِ أكلتِ — inti akalti — you (f) ate")
        CVBodyText("هو أكل — huwwe akal — he ate")
        CVBodyText("هي أكلت — hiyye akalit — she ate")
        CVBodyText("إحنا أكلنا — i7na akalna — we ate")
        CVBodyText("إنتو أكلتو — intu akaltu — you (pl) ate")
        CVBodyText("هم أكلو — humme akalu — they ate")
        CVSubHeader("Present")
        CVBodyText("أنا باكل — ana baakol — I eat")
        CVBodyText("إنت بتاكل — inta btaakol — you (m) eat")
        CVBodyText("إنتِ بتاكلي — inti btaakli — you (f) eat")
        CVBodyText("هو بياكل — huwwe byaakol — he eats")
        CVBodyText("هي بتاكل — hiyye btaakol — she eats")
        CVBodyText("إحنا بناكل — i7na bnaakol — we eat")
        CVBodyText("إنتو بتاكلو — intu btaaklu — you (pl) eat")
        CVBodyText("هم بياكلو — humme byaaklu — they eat")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم باكل — 3am baakol — I am eating")
        CVBodyText("إنت عم بتاكل — 3am btaakol — you (m) are eating")
        CVBodyText("إنتِ عم بتاكلي — 3am btaakli — you (f) are eating")
        CVBodyText("هو عم بياكل — 3am byaakol — he is eating")
        CVBodyText("هي عم بتاكل — 3am btaakol — she is eating")
        CVBodyText("إحنا عم بناكل — 3am bnaakol — we are eating")
        CVBodyText("إنتو عم بتاكلو — 3am btaaklu — you (pl) are eating")
        CVBodyText("هم عم بياكلو — 3am byaaklu — they are eating")
        CVSubHeader("Future")
        CVBodyText("أنا راح آكل — ra7 aakol — I will eat")
        CVBodyText("إنت راح تاكل — ra7 taakol — you (m) will eat")
        CVBodyText("إنتِ راح تاكلي — ra7 taakli — you (f) will eat")
        CVBodyText("هو راح ياكل — ra7 yaakol — he will eat")
        CVBodyText("هي راح تاكل — ra7 taakol — she will eat")
        CVBodyText("إحنا راح ناكل — ra7 naakol — we will eat")
        CVBodyText("إنتو راح تاكلو — ra7 taaklu — you (pl) will eat")
        CVBodyText("هم راح ياكلو — ra7 yaaklu — they will eat")
    }
}

@Composable
private fun VerbDrink() {
    Column {
        CVSectionHeader("شرب — shirib — to drink")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا شربت — ana shiribt — I drank")
        CVBodyText("إنت شربت — inta shiribt — you (m) drank")
        CVBodyText("إنتِ شربتِ — inti shiribti — you (f) drank")
        CVBodyText("هو شرب — huwwe shirib — he drank")
        CVBodyText("هي شربت — hiyye shirbit — she drank")
        CVBodyText("إحنا شربنا — i7na shiribna — we drank")
        CVBodyText("إنتو شربتو — intu shiribtu — you (pl) drank")
        CVBodyText("هم شربو — humme shirbu — they drank")
        CVSubHeader("Present")
        CVBodyText("أنا بشرب — ana bishrab — I drink")
        CVBodyText("إنت بتشرب — inta btishrab — you (m) drink")
        CVBodyText("إنتِ بتشربي — inti btishrabi — you (f) drink")
        CVBodyText("هو بيشرب — huwwe byishrab — he drinks")
        CVBodyText("هي بتشرب — hiyye btishrab — she drinks")
        CVBodyText("إحنا بنشرب — i7na bnishrab — we drink")
        CVBodyText("إنتو بتشربو — intu btishrabu — you (pl) drink")
        CVBodyText("هم بيشربو — humme byishrabu — they drink")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بشرب — 3am bishrab — I am drinking")
        CVBodyText("إنت عم بتشرب — 3am btishrab — you (m) are drinking")
        CVBodyText("إنتِ عم بتشربي — 3am btishrabi — you (f) are drinking")
        CVBodyText("هو عم بيشرب — 3am byishrab — he is drinking")
        CVBodyText("هي عم بتشرب — 3am btishrab — she is drinking")
        CVBodyText("إحنا عم بنشرب — 3am bnishrab — we are drinking")
        CVBodyText("إنتو عم بتشربو — 3am btishrabu — you (pl) are drinking")
        CVBodyText("هم عم بيشربو — 3am byishrabu — they are drinking")
        CVSubHeader("Future")
        CVBodyText("أنا راح اشرب — ra7 ashrab — I will drink")
        CVBodyText("إنت راح تشرب — ra7 tishrab — you (m) will drink")
        CVBodyText("إنتِ راح تشربي — ra7 tishrabi — you (f) will drink")
        CVBodyText("هو راح يشرب — ra7 yishrab — he will drink")
        CVBodyText("هي راح تشرب — ra7 tishrab — she will drink")
        CVBodyText("إحنا راح نشرب — ra7 nishrab — we will drink")
        CVBodyText("إنتو راح تشربو — ra7 tishrabu — you (pl) will drink")
        CVBodyText("هم راح يشربو — ra7 yishrabu — they will drink")
    }
}

@Composable
private fun VerbPay() {
    Column {
        CVSectionHeader("دفع — dafa3 — to pay")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا دفعت — ana dafa3t — I paid")
        CVBodyText("إنت دفعت — inta dafa3t — you (m) paid")
        CVBodyText("إنتِ دفعتِ — inti dafa3ti — you (f) paid")
        CVBodyText("هو دفع — huwwe dafa3 — he paid")
        CVBodyText("هي دفعت — hiyye dafa3at — she paid")
        CVBodyText("إحنا دفعنا — i7na dafa3na — we paid")
        CVBodyText("إنتو دفعتو — intu dafa3tu — you (pl) paid")
        CVBodyText("هم دفعو — humme dafa3u — they paid")
        CVSubHeader("Present")
        CVBodyText("أنا بدفع — ana bidfa3 — I pay")
        CVBodyText("إنت بتدفع — inta btidfa3 — you (m) pay")
        CVBodyText("إنتِ بتدفعي — inti btidfa3i — you (f) pay")
        CVBodyText("هو بيدفع — huwwe byidfa3 — he pays")
        CVBodyText("هي بتدفع — hiyye btidfa3 — she pays")
        CVBodyText("إحنا بندفع — i7na bnidfa3 — we pay")
        CVBodyText("إنتو بتدفعو — intu btidfa3u — you (pl) pay")
        CVBodyText("هم بيدفعو — humme byidfa3u — they pay")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بدفع — 3am bidfa3 — I am paying")
        CVBodyText("إنت عم بتدفع — 3am btidfa3 — you (m) are paying")
        CVBodyText("إنتِ عم بتدفعي — 3am btidfa3i — you (f) are paying")
        CVBodyText("هو عم بيدفع — 3am byidfa3 — he is paying")
        CVBodyText("هي عم بتدفع — 3am btidfa3 — she is paying")
        CVBodyText("إحنا عم بندفع — 3am bnidfa3 — we are paying")
        CVBodyText("إنتو عم بتدفعو — 3am btidfa3u — you (pl) are paying")
        CVBodyText("هم عم بيدفعو — 3am byidfa3u — they are paying")
        CVSubHeader("Future")
        CVBodyText("أنا راح ادفع — ra7 adfa3 — I will pay")
        CVBodyText("إنت راح تدفع — ra7 tidfa3 — you (m) will pay")
        CVBodyText("إنتِ راح تدفعي — ra7 tidfa3i — you (f) will pay")
        CVBodyText("هو راح يدفع — ra7 yidfa3 — he will pay")
        CVBodyText("هي راح تدفع — ra7 tidfa3 — she will pay")
        CVBodyText("إحنا راح ندفع — ra7 nidfa3 — we will pay")
        CVBodyText("إنتو راح تدفعو — ra7 tidfa3u — you (pl) will pay")
        CVBodyText("هم راح يدفعو — ra7 yidfa3u — they will pay")
    }
}

@Composable
private fun VerbSee() {
    Column {
        CVSectionHeader("شاف — shaaf — to look / to see")
        CVBodyText("Hollow verb (root sh-y-f). Covers both \"to see\" and \"to look at\" in everyday Palestinian speech.")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا شفت — ana shift — I saw / looked")
        CVBodyText("إنت شفت — inta shift — you (m) saw")
        CVBodyText("إنتِ شفتِ — inti shifti — you (f) saw")
        CVBodyText("هو شاف — huwwe shaaf — he saw")
        CVBodyText("هي شافت — hiyye shaafat — she saw")
        CVBodyText("إحنا شفنا — i7na shifna — we saw")
        CVBodyText("إنتو شفتو — intu shiftu — you (pl) saw")
        CVBodyText("هم شافو — humme shaafu — they saw")
        CVSubHeader("Present")
        CVBodyText("أنا بشوف — ana bishuf — I see / look")
        CVBodyText("إنت بتشوف — inta btishuf — you (m) see")
        CVBodyText("إنتِ بتشوفي — inti btishufi — you (f) see")
        CVBodyText("هو بيشوف — huwwe byishuf — he sees")
        CVBodyText("هي بتشوف — hiyye btishuf — she sees")
        CVBodyText("إحنا بنشوف — i7na bnishuf — we see")
        CVBodyText("إنتو بتشوفو — intu btishufu — you (pl) see")
        CVBodyText("هم بيشوفو — humme byishufu — they see")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بشوف — 3am bishuf — I am watching / looking")
        CVBodyText("إنت عم بتشوف — 3am btishuf — you (m) are watching")
        CVBodyText("إنتِ عم بتشوفي — 3am btishufi — you (f) are watching")
        CVBodyText("هو عم بيشوف — 3am byishuf — he is watching")
        CVBodyText("هي عم بتشوف — 3am btishuf — she is watching")
        CVBodyText("إحنا عم بنشوف — 3am bnishuf — we are watching")
        CVBodyText("إنتو عم بتشوفو — 3am btishufu — you (pl) are watching")
        CVBodyText("هم عم بيشوفو — 3am byishufu — they are watching")
        CVSubHeader("Future")
        CVBodyText("أنا راح اشوف — ra7 ashuuf — I will see / look")
        CVBodyText("إنت راح تشوف — ra7 tshuuf — you (m) will see")
        CVBodyText("إنتِ راح تشوفي — ra7 tshuufi — you (f) will see")
        CVBodyText("هو راح يشوف — ra7 yishuuf — he will see")
        CVBodyText("هي راح تشوف — ra7 tshuuf — she will see")
        CVBodyText("إحنا راح نشوف — ra7 nshuuf — we will see")
        CVBodyText("إنتو راح تشوفو — ra7 tshuufu — you (pl) will see")
        CVBodyText("هم راح يشوفو — ra7 yishuufu — they will see")
    }
}

@Composable
private fun VerbSpeak() {
    Column {
        CVSectionHeader("حكى — 7aka — to speak / to talk")
        CVBodyText("Final-y verb: you (f) present form is the same as you (m) — no extra -i added.")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا حكيت — ana 7akeet — I spoke")
        CVBodyText("إنت حكيت — inta 7akeet — you (m) spoke")
        CVBodyText("إنتِ حكيتِ — inti 7akeeti — you (f) spoke")
        CVBodyText("هو حكى — huwwe 7aka — he spoke")
        CVBodyText("هي حكت — hiyye 7akit — she spoke")
        CVBodyText("إحنا حكينا — i7na 7akeena — we spoke")
        CVBodyText("إنتو حكيتو — intu 7akeetu — you (pl) spoke")
        CVBodyText("هم حكو — humme 7aku — they spoke")
        CVSubHeader("Present")
        CVBodyText("أنا بحكي — ana ba7ki — I speak")
        CVBodyText("إنت بتحكي — inta bta7ki — you (m) speak")
        CVBodyText("إنتِ بتحكي — inti bta7ki — you (f) speak  ← same as masculine")
        CVBodyText("هو بيحكي — huwwe bya7ki — he speaks")
        CVBodyText("هي بتحكي — hiyye bta7ki — she speaks")
        CVBodyText("إحنا بنحكي — i7na bna7ki — we speak")
        CVBodyText("إنتو بتحكو — intu bta7ku — you (pl) speak")
        CVBodyText("هم بيحكو — humme bya7ku — they speak")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بحكي — 3am ba7ki — I am talking")
        CVBodyText("إنت عم بتحكي — 3am bta7ki — you (m) are talking")
        CVBodyText("إنتِ عم بتحكي — 3am bta7ki — you (f) are talking")
        CVBodyText("هو عم بيحكي — 3am bya7ki — he is talking")
        CVBodyText("هي عم بتحكي — 3am bta7ki — she is talking")
        CVBodyText("إحنا عم بنحكي — 3am bna7ki — we are talking")
        CVBodyText("إنتو عم بتحكو — 3am bta7ku — you (pl) are talking")
        CVBodyText("هم عم بيحكو — 3am bya7ku — they are talking")
        CVSubHeader("Future")
        CVBodyText("أنا راح احكي — ra7 a7ki — I will speak")
        CVBodyText("إنت راح تحكي — ra7 ta7ki — you (m) will speak")
        CVBodyText("إنتِ راح تحكي — ra7 ta7ki — you (f) will speak")
        CVBodyText("هو راح يحكي — ra7 ya7ki — he will speak")
        CVBodyText("هي راح تحكي — ra7 ta7ki — she will speak")
        CVBodyText("إحنا راح نحكي — ra7 na7ki — we will speak")
        CVBodyText("إنتو راح تحكو — ra7 ta7ku — you (pl) will speak")
        CVBodyText("هم راح يحكو — ra7 ya7ku — they will speak")
    }
}

@Composable
private fun VerbWatch() {
    Column {
        CVSectionHeader("تفرّج — tfarraj — to watch")
        CVBodyText("Form V verb. Used specifically for watching something (TV, a game, a show). Use with على: تفرّج على = to watch.")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا تفرّجت — ana tfarrajt — I watched")
        CVBodyText("إنت تفرّجت — inta tfarrajt — you (m) watched")
        CVBodyText("إنتِ تفرّجتِ — inti tfarrajti — you (f) watched")
        CVBodyText("هو تفرّج — huwwe tfarraj — he watched")
        CVBodyText("هي تفرّجت — hiyye tfarrajat — she watched")
        CVBodyText("إحنا تفرّجنا — i7na tfarrajna — we watched")
        CVBodyText("إنتو تفرّجتو — intu tfarrajtu — you (pl) watched")
        CVBodyText("هم تفرّجو — humme tfarraju — they watched")
        CVSubHeader("Present")
        CVBodyText("أنا بتفرّج — ana bitfarraj — I watch")
        CVBodyText("إنت بتتفرّج — inta btitfarraj — you (m) watch")
        CVBodyText("إنتِ بتتفرّجي — inti btitfarraji — you (f) watch")
        CVBodyText("هو بيتفرّج — huwwe byitfarraj — he watches")
        CVBodyText("هي بتتفرّج — hiyye btitfarraj — she watches")
        CVBodyText("إحنا بنتفرّج — i7na bnitfarraj — we watch")
        CVBodyText("إنتو بتتفرّجو — intu btitfarraju — you (pl) watch")
        CVBodyText("هم بيتفرّجو — humme byitfarraju — they watch")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بتفرّج — 3am bitfarraj — I am watching")
        CVBodyText("إنت عم بتتفرّج — 3am btitfarraj — you (m) are watching")
        CVBodyText("إنتِ عم بتتفرّجي — 3am btitfarraji — you (f) are watching")
        CVBodyText("هو عم بيتفرّج — 3am byitfarraj — he is watching")
        CVBodyText("هي عم بتتفرّج — 3am btitfarraj — she is watching")
        CVBodyText("إحنا عم بنتفرّج — 3am bnitfarraj — we are watching")
        CVBodyText("إنتو عم بتتفرّجو — 3am btitfarraju — you (pl) are watching")
        CVBodyText("هم عم بيتفرّجو — 3am byitfarraju — they are watching")
        CVSubHeader("Future")
        CVBodyText("أنا راح اتفرّج — ra7 atfarraj — I will watch")
        CVBodyText("إنت راح تتفرّج — ra7 titfarraj — you (m) will watch")
        CVBodyText("إنتِ راح تتفرّجي — ra7 titfarraji — you (f) will watch")
        CVBodyText("هو راح يتفرّج — ra7 yitfarraj — he will watch")
        CVBodyText("هي راح تتفرّج — ra7 titfarraj — she will watch")
        CVBodyText("إحنا راح نتفرّج — ra7 nitfarraj — we will watch")
        CVBodyText("إنتو راح تتفرّجو — ra7 titfarraju — you (pl) will watch")
        CVBodyText("هم راح يتفرّجو — ra7 yitfarraju — they will watch")
    }
}

@Composable
private fun VerbHear() {
    Column {
        CVSectionHeader("سمع — simi3 — to listen / to hear")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا سمعت — ana simi3t — I listened / heard")
        CVBodyText("إنت سمعت — inta simi3t — you (m) heard")
        CVBodyText("إنتِ سمعتِ — inti simi3ti — you (f) heard")
        CVBodyText("هو سمع — huwwe simi3 — he heard")
        CVBodyText("هي سمعت — hiyye simi3at — she heard")
        CVBodyText("إحنا سمعنا — i7na simi3na — we heard")
        CVBodyText("إنتو سمعتو — intu simi3tu — you (pl) heard")
        CVBodyText("هم سمعو — humme simi3u — they heard")
        CVSubHeader("Present")
        CVBodyText("أنا بسمع — ana bisma3 — I listen / hear")
        CVBodyText("إنت بتسمع — inta btisma3 — you (m) listen")
        CVBodyText("إنتِ بتسمعي — inti btisma3i — you (f) listen")
        CVBodyText("هو بيسمع — huwwe byisma3 — he listens")
        CVBodyText("هي بتسمع — hiyye btisma3 — she listens")
        CVBodyText("إحنا بنسمع — i7na bnisma3 — we listen")
        CVBodyText("إنتو بتسمعو — intu btisma3u — you (pl) listen")
        CVBodyText("هم بيسمعو — humme byisma3u — they listen")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بسمع — 3am bisma3 — I am listening")
        CVBodyText("إنت عم بتسمع — 3am btisma3 — you (m) are listening")
        CVBodyText("إنتِ عم بتسمعي — 3am btisma3i — you (f) are listening")
        CVBodyText("هو عم بيسمع — 3am byisma3 — he is listening")
        CVBodyText("هي عم بتسمع — 3am btisma3 — she is listening")
        CVBodyText("إحنا عم بنسمع — 3am bnisma3 — we are listening")
        CVBodyText("إنتو عم بتسمعو — 3am btisma3u — you (pl) are listening")
        CVBodyText("هم عم بيسمعو — 3am byisma3u — they are listening")
        CVSubHeader("Future")
        CVBodyText("أنا راح اسمع — ra7 asma3 — I will listen")
        CVBodyText("إنت راح تسمع — ra7 tisma3 — you (m) will listen")
        CVBodyText("إنتِ راح تسمعي — ra7 tisma3i — you (f) will listen")
        CVBodyText("هو راح يسمع — ra7 yisma3 — he will listen")
        CVBodyText("هي راح تسمع — ra7 tisma3 — she will listen")
        CVBodyText("إحنا راح نسمع — ra7 nisma3 — we will listen")
        CVBodyText("إنتو راح تسمعو — ra7 tisma3u — you (pl) will listen")
        CVBodyText("هم راح يسمعو — ra7 yisma3u — they will listen")
    }
}

@Composable
private fun VerbRead() {
    Column {
        CVSectionHeader("قرأ — 2ara — to read")
        CVBodyText("The letter ق (qaf) → glottal stop in Palestinian Arabic, so قرأ sounds like 2ara (not qara). This is the standard urban Palestinian pronunciation.")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا قرأت — ana 2areet — I read")
        CVBodyText("إنت قرأت — inta 2areet — you (m) read")
        CVBodyText("إنتِ قرأتِ — inti 2areeti — you (f) read")
        CVBodyText("هو قرأ — huwwe 2ara — he read")
        CVBodyText("هي قرأت — hiyye 2arat — she read")
        CVBodyText("إحنا قرأنا — i7na 2areena — we read")
        CVBodyText("إنتو قرأتو — intu 2areetu — you (pl) read")
        CVBodyText("هم قرأو — humme 2arau — they read")
        CVSubHeader("Present")
        CVBodyText("أنا بقرأ — ana bi2ra — I read")
        CVBodyText("إنت بتقرأ — inta bti2ra — you (m) read")
        CVBodyText("إنتِ بتقرأي — inti bti2rai — you (f) read")
        CVBodyText("هو بيقرأ — huwwe byi2ra — he reads")
        CVBodyText("هي بتقرأ — hiyye bti2ra — she reads")
        CVBodyText("إحنا بنقرأ — i7na bni2ra — we read")
        CVBodyText("إنتو بتقرأو — intu bti2rau — you (pl) read")
        CVBodyText("هم بيقرأو — humme byi2rau — they read")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بقرأ — 3am bi2ra — I am reading")
        CVBodyText("إنت عم بتقرأ — 3am bti2ra — you (m) are reading")
        CVBodyText("إنتِ عم بتقرأي — 3am bti2rai — you (f) are reading")
        CVBodyText("هو عم بيقرأ — 3am byi2ra — he is reading")
        CVBodyText("هي عم بتقرأ — 3am bti2ra — she is reading")
        CVBodyText("إحنا عم بنقرأ — 3am bni2ra — we are reading")
        CVBodyText("إنتو عم بتقرأو — 3am bti2rau — you (pl) are reading")
        CVBodyText("هم عم بيقرأو — 3am byi2rau — they are reading")
        CVSubHeader("Future")
        CVBodyText("أنا راح اقرأ — ra7 a2ra — I will read")
        CVBodyText("إنت راح تقرأ — ra7 ti2ra — you (m) will read")
        CVBodyText("إنتِ راح تقرأي — ra7 ti2rai — you (f) will read")
        CVBodyText("هو راح يقرأ — ra7 yi2ra — he will read")
        CVBodyText("هي راح تقرأ — ra7 ti2ra — she will read")
        CVBodyText("إحنا راح نقرأ — ra7 ni2ra — we will read")
        CVBodyText("إنتو راح تقرأو — ra7 ti2rau — you (pl) will read")
        CVBodyText("هم راح يقرأو — ra7 yi2rau — they will read")
    }
}

@Composable
private fun VerbWrite() {
    Column {
        CVSectionHeader("كتب — katab — to write")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا كتبت — ana katabt — I wrote")
        CVBodyText("إنت كتبت — inta katabt — you (m) wrote")
        CVBodyText("إنتِ كتبتِ — inti katabti — you (f) wrote")
        CVBodyText("هو كتب — huwwe katab — he wrote")
        CVBodyText("هي كتبت — hiyye katabit — she wrote")
        CVBodyText("إحنا كتبنا — i7na katabna — we wrote")
        CVBodyText("إنتو كتبتو — intu katabtu — you (pl) wrote")
        CVBodyText("هم كتبو — humme katabu — they wrote")
        CVSubHeader("Present")
        CVBodyText("أنا بكتب — ana buktub — I write")
        CVBodyText("إنت بتكتب — inta btiktib — you (m) write")
        CVBodyText("إنتِ بتكتبي — inti btiktibi — you (f) write")
        CVBodyText("هو بيكتب — huwwe byiktib — he writes")
        CVBodyText("هي بتكتب — hiyye btiktib — she writes")
        CVBodyText("إحنا بنكتب — i7na bniktib — we write")
        CVBodyText("إنتو بتكتبو — intu btiktibu — you (pl) write")
        CVBodyText("هم بيكتبو — humme byiktibu — they write")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم بكتب — 3am buktub — I am writing")
        CVBodyText("إنت عم بتكتب — 3am btiktib — you (m) are writing")
        CVBodyText("إنتِ عم بتكتبي — 3am btiktibi — you (f) are writing")
        CVBodyText("هو عم بيكتب — 3am byiktib — he is writing")
        CVBodyText("هي عم بتكتب — 3am btiktib — she is writing")
        CVBodyText("إحنا عم بنكتب — 3am bniktib — we are writing")
        CVBodyText("إنتو عم بتكتبو — 3am btiktibu — you (pl) are writing")
        CVBodyText("هم عم بيكتبو — 3am byiktibu — they are writing")
        CVSubHeader("Future")
        CVBodyText("أنا راح اكتب — ra7 aktib — I will write")
        CVBodyText("إنت راح تكتب — ra7 tiktib — you (m) will write")
        CVBodyText("إنتِ راح تكتبي — ra7 tiktibi — you (f) will write")
        CVBodyText("هو راح يكتب — ra7 yiktib — he will write")
        CVBodyText("هي راح تكتب — ra7 tiktib — she will write")
        CVBodyText("إحنا راح نكتب — ra7 niktib — we will write")
        CVBodyText("إنتو راح تكتبو — ra7 tiktibu — you (pl) will write")
        CVBodyText("هم راح يكتبو — ra7 yiktibu — they will write")
    }
}

@Composable
private fun VerbReturn() {
    Column {
        CVSectionHeader("رجع — raja3 — to return")
        Spacer(modifier = Modifier.height(6.dp))
        CVSubHeader("Past")
        CVBodyText("أنا رجعت — ana raja3t — I returned")
        CVBodyText("إنت رجعت — inta raja3t — you (m) returned")
        CVBodyText("إنتِ رجعتِ — inti raja3ti — you (f) returned")
        CVBodyText("هو رجع — huwwe raja3 — he returned")
        CVBodyText("هي رجعت — hiyye raja3at — she returned")
        CVBodyText("إحنا رجعنا — i7na raja3na — we returned")
        CVBodyText("إنتو رجعتو — intu raja3tu — you (pl) returned")
        CVBodyText("هم رجعو — humme raja3u — they returned")
        CVSubHeader("Present")
        CVBodyText("أنا برجع — ana birja3 — I return")
        CVBodyText("إنت بترجع — inta btirja3 — you (m) return")
        CVBodyText("إنتِ بترجعي — inti btirja3i — you (f) return")
        CVBodyText("هو بيرجع — huwwe byirja3 — he returns")
        CVBodyText("هي بترجع — hiyye btirja3 — she returns")
        CVBodyText("إحنا بنرجع — i7na bnirja3 — we return")
        CVBodyText("إنتو بترجعو — intu btirja3u — you (pl) return")
        CVBodyText("هم بيرجعو — humme byirja3u — they return")
        CVSubHeader("Present Continuous")
        CVBodyText("أنا عم برجع — 3am birja3 — I am returning")
        CVBodyText("إنت عم بترجع — 3am btirja3 — you (m) are returning")
        CVBodyText("إنتِ عم بترجعي — 3am btirja3i — you (f) are returning")
        CVBodyText("هو عم بيرجع — 3am byirja3 — he is returning")
        CVBodyText("هي عم بترجع — 3am btirja3 — she is returning")
        CVBodyText("إحنا عم بنرجع — 3am bnirja3 — we are returning")
        CVBodyText("إنتو عم بترجعو — 3am btirja3u — you (pl) are returning")
        CVBodyText("هم عم بيرجعو — 3am byirja3u — they are returning")
        CVSubHeader("Future")
        CVBodyText("أنا راح ارجع — ra7 arja3 — I will return")
        CVBodyText("إنت راح ترجع — ra7 tirja3 — you (m) will return")
        CVBodyText("إنتِ راح ترجعي — ra7 tirja3i — you (f) will return")
        CVBodyText("هو راح يرجع — ra7 yirja3 — he will return")
        CVBodyText("هي راح ترجع — ra7 tirja3 — she will return")
        CVBodyText("إحنا راح نرجع — ra7 nirja3 — we will return")
        CVBodyText("إنتو راح ترجعو — ra7 tirja3u — you (pl) will return")
        CVBodyText("هم راح يرجعو — ra7 yirja3u — they will return")
    }
}

@Composable
private fun VerbBe() {
    Column {
        CVSectionHeader("كان — kaan — to be")
        CVBodyText("Special verb. In the present tense, Arabic has NO verb for \"am / is / are\" — the present copula is zero. You simply say: أنا تعبان (ana ta3ban) = I am tired, هو طالب (huwwe Talib) = he is a student.")
        Spacer(modifier = Modifier.height(4.dp))
        CVBodyText("For \"there is / there are\" use في (fi): في ناس هون (fi naas hon) = there are people here.")
        Spacer(modifier = Modifier.height(4.dp))
        CVBodyText("Present Continuous of \"to be\" = N/A (\"is being\" is not used in Arabic.)")
        Spacer(modifier = Modifier.height(8.dp))
        CVSubHeader("Past")
        CVBodyText("أنا كنت — ana kunt — I was")
        CVBodyText("إنت كنت — inta kunt — you (m) were")
        CVBodyText("إنتِ كنتِ — inti kunti — you (f) were")
        CVBodyText("هو كان — huwwe kaan — he was")
        CVBodyText("هي كانت — hiyye kaanat — she was")
        CVBodyText("إحنا كنّا — i7na kunna — we were")
        CVBodyText("إنتو كنتو — intu kuntu — you (pl) were")
        CVBodyText("هم كانو — humme kaanu — they were")
        CVSubHeader("Present (habitual — bakuun)")
        CVBodyText("Not for \"am / is / are\" right now (that has no verb). Used for habits (\"I'm usually…\"), after biddi / laazim / mumkin (without b-), and after lamma / iza.")
        CVBodyText("أنا بكون — ana bakuun — I am (usually)")
        CVBodyText("إنت بتكون — inta btkuun — you (m) are (usually)")
        CVBodyText("إنتِ بتكوني — inti btkuuni — you (f) are (usually)")
        CVBodyText("هو بيكون — huwwe bikuun — he is (usually)")
        CVBodyText("هي بتكون — hiyye btkuun — she is (usually)")
        CVBodyText("إحنا بنكون — i7na bnkuun — we are (usually)")
        CVBodyText("إنتو بتكونو — intu btkuunu — you (pl) are (usually)")
        CVBodyText("هم بيكونو — humme bikuunu — they are (usually)")
        CVBodyText("e.g. دايماً بكون بالبيت الساعة ستة — daayman bakuun bil-beit es-saa3a sitte — I'm always home at six")
        CVBodyText("e.g. بدّي اكون منيح — biddi akuun mnii7 — I want to be good")
        CVSubHeader("Future")
        CVBodyText("أنا راح كون — ra7 kuun — I will be")
        CVBodyText("إنت راح تكون — ra7 tkuun — you (m) will be")
        CVBodyText("إنتِ راح تكوني — ra7 tkuuni — you (f) will be")
        CVBodyText("هو راح يكون — ra7 yikuun — he will be")
        CVBodyText("هي راح تكون — ra7 tkuun — she will be")
        CVBodyText("إحنا راح نكون — ra7 nkuun — we will be")
        CVBodyText("إنتو راح تكونو — ra7 tkuunu — you (pl) will be")
        CVBodyText("هم راح يكونو — ra7 yikuunu — they will be")
        CVSubHeader("Imperative")
        CVBodyText("كون — kuun — be! (to a man)")
        CVBodyText("كوني — kuuni — be! (to a woman)")
        CVBodyText("كونو — kuunu — be! (to a group)")
        CVBodyText("e.g. كون منيح — kuun mnii7 — Be good  ·  كوني هادية — kuuni haadye — Be calm (to a woman)")
    }
}

@Composable
private fun CVSectionHeader(text: String) {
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
private fun CVSubHeader(text: String) {
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = fixArabizi(text),
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
    )
}

@Composable
private fun CVBodyText(text: String) {
    Text(
        text = richText(boldHeadwordLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
