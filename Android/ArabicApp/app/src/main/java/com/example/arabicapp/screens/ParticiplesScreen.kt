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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ParticiplesScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        PTSection("I Closed the Door — The Door Is Closed")
        PTBody("Start with two pairs of sentences. The first of each pair is an ACTION (a verb); the second describes the STATE the action left behind:")
        PTEx("**سكّرت الباب — sakkart el-baab** — I closed the door  (סגרתי את הדלת)")
        PTEx("**الباب مسكّر — el-baab msakkar** — the door is closed  (הדלת סגורה)")
        PTEx("**فتحت الباب — fata7t el-baab** — I opened the door  (פתחתי את הדלת)")
        PTEx("**الباب مفتوح — el-baab maftuu7** — the door is open / opened  (הדלת פתוחה)")
        PTBody("**msakkar** and **maftuu7** are **passive participles** (اسم المفعول — ism el-maf3uul): words made from a verb that describe the thing the action was done TO. They work like adjectives — no verb \"is\" is needed, just like Hebrew הדלת סגורה.")
        PTBody("Notice the root: maftuu7 comes from ف-ت-ح f-t-7 — the same root as Hebrew פ-ת-ח (פתוח). Arabic maf3uul and Hebrew pa'ul (פָּעוּל: פתוח, סגור, כתוב) are the same idea.")
        PTBody("Why msakkar and not \"maskuur\"? Because \"to close\" in speech is **سكّر sakkar**, a Form II verb (doubled middle letter). Form II makes its passive participle with **m-**: sakkar → **msakkar** (f **msakkara**). Form I verbs like fata7 use **ma-…-uu-**: fata7 → **maftuu7**.")
        PTNote("Is there \"maskuur\"? Not for \"closed\" — I found no source using it in spoken Levantine. The word you want is **مسكّر msakkar / مسكّرة msakkara**. (The root s-k-r also gives سكران sakraan = drunk, so avoid guessing other forms.)")

        PTSection("Your Examples — Checked")
        PTWord("**مكتوب — maktuub** — written  (katab = to write)  ✓")
        PTEx("ir-risaale maktuube bil-3arabi — the letter is written in Arabic.  As a noun: maktuub = a letter, and also \"fate\" (what is written): **maktuub!** — it was meant to be (like Hebrew \"כך היה כתוב\")")
        PTWord("**مفتوح — maftuu7** — open, opened  (fata7 = to open)  ✓")
        PTEx("el-ma7al maftuu7 la-saa3a 10 — the shop is open until 10")
        PTWord("**مفهوم — mafhuum** — understood  (fihim = to understand)  ✓")
        PTEx("**mafhuum?** — understood? got it?  ·  As a noun: mafhuum = a concept (pl mafaahiim) — like Hebrew מובן / מושג")
        PTWord("**مجنون — majnuun** — crazy  ✓")
        PTEx("Literally \"possessed by a jinn\" (جِنّ) — the passive participle of janna. Used as adjective and noun: inta majnuun? — are you crazy?  ·  pl majaaniin (crazy people)")
        PTWord("**معقول — ma3quul** — reasonable, logical  (3aqal = to reason; 3a2l = mind)  ✓")
        PTEx("**ma3quul?!** — really?! is that possible?  ·  **mish ma3quul!** — unbelievable!  ·  es-si3r ma3quul — the price is reasonable")
        PTWord("**مسكور — maskuur** — ✗ not used for \"closed\" → **msakkar** (see above)")

        PTSection("Many More Passive Participles")
        PTSub("Form I — the ma-C-C-uu-C pattern (maf3uul)")
        PTWord("**مبسوط — mabsuuT** — happy, pleased  (lit. \"spread out, opened up\")")
        PTWord("**مشغول — mashghuul** — busy  (lit. \"occupied\"; shaghal = to occupy)")
        PTWord("**معروف — ma3ruuf** — known, famous  (3irif = to know);  noun: a favor — a3mil ma3ruuf = do a favor")
        PTWord("**ممنوع — mamnuu3** — forbidden  (mana3 = to forbid) — mamnuu3 et-tadkhiin = no smoking")
        PTWord("**مكسور — maksuur** — broken  (kasar = to break)")
        PTWord("**مسموح — masmuu7** — allowed  (sama7 = to allow)")
        PTWord("**موجود — mawjuud** — present, available, here  (wajad = to find; lit. \"found\")")
        PTWord("**محبوب — ma7buub** — loved, popular;  noun: sweetheart (ma7buubi / ma7buubti)")
        PTWord("**مشهور — mashhuur** — famous")
        PTWord("**مطلوب — maTluub** — wanted, required  (Talab = to ask for / order)")
        PTWord("**مبلول — mabluul** — wet  (balal = to wet)")
        PTWord("**مطبوخ — maTbuukh** — cooked  (Tabakh = to cook)")
        PTWord("**مسروق — masruu2** — stolen  (sara2 = to steal)")
        PTWord("**مدفوع — madfuu3** — paid  (dafa3 = to pay)")
        PTWord("**محجوز — ma7juuz** — reserved, booked  (7ajaz = to reserve)")
        PTWord("**مقفول — ma2fuul** — locked, shut  (2afal = to lock)")
        PTWord("**مشروب — mashruub** — drunk (liquid);  noun: a drink, pl mashruubaat")
        PTSub("Verbs whose last letter is weak (y/w) → ma-C-C-i")
        PTWord("**منسي — mansi** — forgotten  (nisi = to forget)")
        PTWord("**محكي — ma7ki** — spoken, said  (7aka = to speak) — el-3arabi el-ma7ki = spoken Arabic")
        PTWord("**مبني — mabni** — built  (bana = to build)")
        PTWord("**مشوي — mashwi** — grilled  (shawa = to grill) — la7me mashwiyye = grilled meat")
        PTSub("Doubled verbs")
        PTWord("**محبوب — ma7buub** (7abb = to love)  ·  **محطوط — ma7TuuT** — placed, put (7aTT = to put)")
        PTSub("Derived forms (II–X) — m- + the verb with **a**")
        PTWord("**مسكّر — msakkar** — closed  (sakkar, Form II)")
        PTWord("**مرتّب — mrattab** — tidy, organized  (rattab = to arrange)")
        PTWord("**مجهّز — mjahhaz** — ready, equipped  (jahhaz = to prepare)")
        PTWord("**مكسّر — mkassar** — smashed, broken to pieces  (kassar, Form II of kasar)")
        PTWord("**مجوّز — mjawwaz** — married  (Leb/Syr; jawwaz = to marry off);  Palestinian more often **متجوّز — mitjawwiz** (Form V, active)")
        PTWord("**مستعمل — mista3mal** — used, second-hand  (ista3mal = to use, Form X)")
        PTWord("**مكيّف — mkayyaf** — air-conditioned  (kayyaf)")
        PTWord("**منظّم — mnaZZam** — organized  (naZZam)")
        PTWord("**موظّف — mwaZZaf** — employee  (lit. \"the one who was employed\" — waZZaf = to employ)")

        PTSection("Adjective or Noun? Both")
        PTBody("Most of the time a passive participle is an **adjective**: it follows the noun and agrees with it like any adjective — add -a/-e for feminine, -iin for plural people:")
        PTEx("el-maktab **msakkar** — the office is closed (m)")
        PTEx("el-maktabe **msakkara** — the library is closed (f)")
        PTEx("el-baab **maftuu7** / esh-shubbaak **maftuu7** / el-bwaab **maftuu7a** — doors (things) usually take the feminine singular; maftuu7iin is also heard")
        PTEx("ana **mashghuul** (m) / ana **mashghuule** (f) / i7na **mashghuuliin** — I'm busy / we're busy")
        PTEx("el-wlaad **mabsuuTiin** — the kids are happy  ·  el-banaat **mabsuuTiin** — the girls are happy")
        PTBody("Many are also **nouns** — then they get their own plurals (often broken plurals):")
        PTEx("**maktuub** → **makaatiib** — letters")
        PTEx("**mashruub** → **mashruubaat** — drinks")
        PTEx("**mafhuum** → **mafaahiim** — concepts")
        PTEx("**majnuun** → **majaaniin** — madmen")
        PTEx("**mawDuu3** → **mawaaDii3** — topics (lit. \"something placed\", from waDa3 = to put)")
        PTEx("**mwaZZaf** → **mwaZZafiin** — employees  ·  **ma7buub / ma7buube** — sweetheart (m/f)")
        PTBody("Hebrew does the same: כתוב, סגור, פתוח (pa'ul) and מלומד (pu'al) are adjectives; מושג, ממתק are nouns built the same way.")

        PTSection("How To Build the Passive Participle")
        PTWord("**Form I (simple verbs): ma + C1 C2 + uu + C3**  →  pattern مفعول maf3uul")
        PTEx("k-t-b (katab) → **ma-kt-uu-b** → maktuub  ·  f-t-7 → maftuu7  ·  k-s-r → maksuur  ·  sh-gh-l → mashghuul")
        PTWord("**Last letter weak (y/w): ma + C1 C2 + i**")
        PTEx("nisi → mansi  ·  7aka → ma7ki  ·  bana → mabni  ·  shawa → mashwi")
        PTWord("**Doubled verbs:** same maf3uul pattern — 7abb → ma7buub, 7aTT → ma7TuuT")
        PTWord("**Hollow verbs** (middle letter long a: baa3 = sell, 2aal = say)")
        PTEx("MSA gives mabyuu3 (sold), but speech often uses a different form: el-beit **mbaa3** / **mabyuu3** — the house is sold. These are less regular — learn them as words.")
        PTWord("**Forms II–X: m- (MSA mu-) + the present stem, with \"a\" before the last consonant**")
        PTEx("bisakkir (he closes) → **msakkar**  ·  bista3mil (he uses) → **mista3mal**  ·  bi3allim (he teaches) → **m3allam** (taught, trained)")
        PTNote("Only verbs that take an object have a passive participle. naam (to sleep) or raa7 (to go) can't be \"done to\" something, so they have none — but they DO have an active participle (naayim, raayi7). That's next.")

        PTSection("Active Participles — The One Doing It")
        PTBody("The **active participle** (اسم الفاعل — ism el-faa3il) describes the one DOING the action. Take katab (to write):")
        PTWord("**كاتب — kaatib** (Leb kaateb) — writing / has written / a writer")
        PTEx("As a noun: **kaatib** = a writer, an author (pl kuttaab) — yes, \"writer\" IS the active participle.")
        PTEx("As a verb-like word: **ana kaatib er-risaale** — I've written the letter (the result is still there)")
        PTBody("Hebrew parallel: the Hebrew present tense IS the active participle (בינוני). כותב is exactly kaatib — \"writes / writing / writer\". Arabic uses its participle a lot like that, but for the present tense it has a separate verb (byiktib).")

        PTSection("The Dancing Man vs a Dancer")
        PTBody("Dance = **رقص ra2aS** (present **byur2uS / bir2os**). Its active participle is **راقص raa2iS** (MSA raaqiS) = dancing:")
        PTEx("**الزلمة الراقص — ez-zalame er-raa2iS** — the dancing man (correct, a bit formal / written)")
        PTEx("In everyday speech you'd more often say: **ez-zalame elli 3am yur2uS** — the man who is dancing (like Hebrew האיש שרוקד vs האיש הרוקד)")
        PTBody("**A dancer** (the profession, or someone who dances a lot) is a DIFFERENT word: **رقّاص ra22aaS** (m) / **رقّاصة ra22aaSa** (f). It's built on the **fa33aal** pattern — the pattern of professions and habits:")
        PTEx("huwwe **ra22aaS** — he is a dancer  (הוא רקדן)  ·  ez-zalame **er-raa2iS** — the dancing man  (האיש הרוקד)")
        PTBody("So Arabic, like Hebrew and English, has two words. And the fa33aal pattern is a close cousin of Hebrew קַטָּל (טבח, נגר, חייט):")
        PTEx("**najjaar** (carpenter) · **Tabbaakh** (cook) · **khabbaaz** (baker, from khubz) · **7allaa2** (barber) · **sawwaa2** (driver) · **khayyaaT** (tailor) · **kazzaab** (liar) · **akkaal** (big eater)")
        PTNote("Formal / MSA also uses **راقص raaqiS / راقصة raaqiSa** for a dancer (raaqiSat baaleeh — a ballet dancer). In speech, ra22aaSa often suggests a belly dancer / nightlife performer — sources on this nuance are thin, so take it as a tendency.")

        PTSection("Active Participles in Everyday Speech")
        PTBody("In Levantine Arabic the active participle is used ALL the time, and agrees with the subject (m / f / pl): **naayim / naayme / naaymiin**. It's negated with **mish**: mish faahim — I don't get it.")
        PTSub("1) A position or ongoing state (often where English uses -ing)")
        PTEx("**naayim** — asleep, sleeping · **2aa3id** — sitting · **waa2if** — standing · **raayi7** — going · **jaay** — coming · **msaafir** — travelling / abroad")
        PTEx("el-walad naayim — the boy is asleep  ·  ana raay7a 3as-suu2 — I'm (f) going to the market")
        PTSub("2) A result — \"have done\" (like the English perfect)")
        PTEx("**ana maakil** — I've eaten (I'm full) · **ana maakhid el-mafaatii7** — I've taken the keys · **shu 3aamil?** — what have you done? / how are you doing?")
        PTSub("3) Knowing, seeing, remembering")
        PTEx("**3aarif** — know · **faahim** — understand · **shaayif** — see · **mitzakkir** — remember")
        PTEx("inti 3aarfe weino? — do you (f) know where he is?  ·  mish shaayif shi — I don't see anything")
        PTSub("4) A planned near future")
        PTEx("**ana msaafir bukra** — I'm travelling tomorrow")
        PTSub("5) Nouns — many jobs and roles are active participles")
        PTEx("**kaatib** (writer) · **saakin** (resident) · **7aaris** (guard) · **taajir** (merchant) · **Taalib** (student, lit. \"seeker\") · **3aamil** (worker) · **laa3ib** (player) · **saa2i2** (driver)")
        PTEx("Derived forms: **mu3allim / m3allim** (teacher) · **mudarris** (teacher) · **muhandis** (engineer) · **mumarriD** (nurse) · **mumassil** (actor) · **msaa3id** (assistant) — see Simple Dictionary → Jobs and Occupations")

        PTSection("How To Build the Active Participle")
        PTWord("**Form I: C1 + aa + C2 + i + C3**  →  pattern فاعل faa3il")
        PTEx("k-t-b → **kaatib** · sh-r-b → shaarib · f-h-m → faahim · 3-r-f → 3aarif · r-q-S → raa2iS")
        PTWord("**Hollow verbs** (naam, shaaf, raa7): the middle letter becomes **y**")
        PTEx("naam → **naayim** · shaaf → **shaayif** · raa7 → **raayi7** · 2aal → **2aayil**")
        PTWord("**Last letter weak:** ends in **-i**")
        PTEx("7aka → **7aaki** · nisi → **naasi** · mashi → **maashi**  ·  jaa (come) → **jaay**")
        PTWord("**First letter hamza (akal, akhad):** in Levantine it starts with **m-**")
        PTEx("akal → **maakil** (Leb maakel) — having eaten · akhad → **maakhid** — having taken")
        PTWord("**Forms II–X: m- (MSA mu-) + the present stem, with \"i\" before the last consonant**")
        PTEx("bi3allim → **m3allim** (teacher) · bisaafir → **msaafir** (travelling) · byista3jil → **mista3jil** (in a hurry) · byistanna → **mistanni** (waiting)")

        PTSection("How They Connect to the Verb Forms")
        PTBody("Every verb form (I–X, see Verbs And Tenses → Verb Forms) has its own pair of participles. Form I uses faa3il / maf3uul; all the others use **m- + the stem**, and only the LAST VOWEL tells them apart: **i = active (doer), a = passive (done to)**.")
        PTTable("Form", "Verb", "Active (doer)", "Passive (done to)")
        PTTable("I", "katab — write", "kaatib — writer", "maktuub — written")
        PTTable("II", "3allam — teach", "m3allim — teacher", "m3allam — taught, trained")
        PTTable("III", "saa3ad — help", "msaa3id — assistant", "msaa3ad — helped")
        PTTable("IV", "aslam — submit", "muslim — Muslim", "—")
        PTTable("V", "t3allam — learn", "mit3allim — educated", "— (no object)")
        PTTable("VI", "t3aawan — cooperate", "mit3aawin — cooperative", "—")
        PTTable("VII", "inkasar — get broken", "minkisir — broken (heart)", "—")
        PTTable("VIII", "i7taram — respect", "mi7tirim — respectful", "mi7taram — respected")
        PTTable("X", "ista3mal — use", "mista3mil — user", "mista3mal — used")
        Spacer(modifier = Modifier.height(6.dp))
        PTBody("Pairs worth memorizing: **mi7tirim** (respectful) vs **mi7taram** (respected) · **mista3mil** (user) vs **mista3mal** (used, second-hand) · **m3allim** (teacher) vs **m3allam** (trained).")
        PTBody("Hebrew does exactly this with the מ- prefix of the binyanim: מְלַמֵּד (teaches) vs מְלֻמָּד (learned, educated) · מַסְבִּיר vs מֻסְבָּר · מְכַבֵּד vs מְכֻבָּד. Arabic m- = Hebrew מ-.")
        PTNote("Forms V, VI and VII usually have no object (they're reflexive or passive in meaning already), so they have no passive participle. Form VII is itself the everyday passive — see Verbs And Tenses → Passive Voice.")

        PTSection("Quick Summary")
        PTBody("• **Passive participle** = the state after the action: el-baab **msakkar** / **maftuu7**. Form I: **maf3uul** (maktuub). Others: **m- … a** (msakkar, mista3mal).")
        PTBody("• **Active participle** = the doer / doing: **kaatib**, **naayim**, **raa2iS**. Form I: **faa3il**. Others: **m- … i** (m3allim, mista3jil).")
        PTBody("• Both work as adjectives (agree m / f / pl) and many are nouns (kaatib = writer, maktuub = letter).")
        PTBody("• A profession often uses a different pattern: **ra22aaS** (dancer) vs **raa2iS** (dancing) — like רקדן vs רוקד.")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun PTSection(text: String) {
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
private fun PTSub(text: String) {
    Text(
        text = fixArabizi(text),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 10.dp, bottom = 4.dp)
    )
}

@Composable
private fun PTBody(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 3.dp)
    )
}

@Composable
private fun PTWord(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
    )
}

@Composable
private fun PTEx(text: String) {
    Text(
        text = richText("• $text"),
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(start = 12.dp, top = 1.dp, bottom = 1.dp)
    )
}

@Composable
private fun PTNote(text: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Text(
            text = richText(text),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(12.dp)
        )
    }
}

@Composable
private fun PTTable(c1: String, c2: String, c3: String, c4: String) {
    val header = c1 == "Form"
    Text(
        text = richText(if (header) "**$c1  ·  $c2  ·  $c3  ·  $c4**" else "**$c1**  ·  $c2  ·  $c3  ·  $c4"),
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
