package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Markup: **x** = bold (see RichText.kt).
// Tables: "pronoun — Arabic — **Palestinian** / **Lebanese**".

@Composable
fun SpecialVerbsScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        SVBody("A handful of very common words don't behave like normal verbs. Some are irregular (**kaan** = to be, **raa7** = to go), and some aren't verbs at all: **3ind-** (have), **bidd-** (want) and **fii-** (can) are little words with a pronoun ending, like Hebrew **יש לי**. The last section covers \"need\" and \"must\" (**i7taaj**, **majbuur**, **laazim**). This screen puts them side by side, Palestinian first and Lebanese second, and explains why your lessons and the app sometimes spell the same word differently.")
        SVNote("More on fi / 3indi / biddi in Learning → Verbs And Tenses → Exists, Have, Want, and on the future in Future Tense.")

        // ───────────── WHY THE SPELLINGS DIFFER ─────────────
        SVSection("Why ken, beddi, 3endi?")
        SVBody("Most of the app's forms are Palestinian. Your teacher is Lebanese, and Lebanese has two sound habits that change the same word:")
        SVExample("**Imala** — a long **aa** is raised towards **ee**: Pal **kaan** → Leb **ken / keen**, Pal **kaanat** → Leb **kenet**.")
        SVExample("**Raised a / final -e** — short a before a double consonant sounds like e, and a final -i often sounds like -e: Leb **baddi** is heard as **beddi / bedde**, **baddak** as **beddak**. That's the \"bede, bedak\" from class: the same word as Pal **biddi, biddak**.")
        SVBody("None of these are mistakes, and they don't change the Arabic spelling. Learn the one your teacher uses, and recognise the other.")

        // ───────────── TO BE ─────────────
        SVSection("1. To Be — كان kaan")
        SVSub("Present: no verb")
        SVBody("Just like Hebrew, the present has no \"am / is / are\": **ana ta3baan** = I (am) tired, **hiyye bil-beit** = she (is) at home. Negative with **mish**: **ana mish ta3baan**.")
        SVBody("The present form **bakuun** exists, but only for habits (**daayman bakuun ta3baan** = I'm always tired), after **biddi / laazim** (**biddi akuun daktoor** = I want to be a doctor) and for \"will be\" with ra7. Don't use it for a simple \"I am\".")
        SVSub("Past: kunt / kint")
        SVTable("ana (I) — كنت — **kunt** / **kint**")
        SVTable("inta (you, m) — كنت — **kunt** / **kint**")
        SVTable("inti (you, f) — كنتِ — **kunti** / **kinte**")
        SVTable("huwwe (he) — كان — **kaan** / **ken**")
        SVTable("hiyye (she) — كانت — **kaanat** / **kenet**")
        SVTable("i7na (we) — كنّا — **kunna** / **kinna**")
        SVTable("intu (you, pl) — كنتوا — **kuntu** / **kinto**")
        SVTable("hinne (they) — كانوا — **kaanu** / **keno**")
        SVBody("So yes, there are two pronunciations. Palestinian (and Syrian) say **kunt**, Lebanese say **kint**. **ken** is Lebanese \"he was\" and **kenet** is \"she was\". It's not \"I was\" (that's **kint**).")
        SVExample("كنت بالبيت — **kunt** bil-beit (Leb **kint** bil-beit) — I was at home")
        SVExample("كانت تعبانة — **kaanat** ta3baane (Leb **kenet** ta3bene) — She was tired")
        SVExample("ما كنّا هون — **ma kunna** hon (Leb **ma kinna** hon) — We weren't here")
        SVSub("Future: yes — ra7 akuun")
        SVTable("ana — رح اكون — **ra7 akuun** / **ra7 kuun**")
        SVTable("inta — رح تكون — **ra7 tkuun**")
        SVTable("inti — رح تكوني — **ra7 tkuuni** / **ra7 tkuune**")
        SVTable("huwwe — رح يكون — **ra7 ykuun**")
        SVTable("hiyye — رح تكون — **ra7 tkuun**")
        SVTable("i7na — رح نكون — **ra7 nkuun**")
        SVTable("intu — رح تكونوا — **ra7 tkuunu** / **ra7 tkuuno**")
        SVTable("hinne — رح يكونوا — **ra7 ykuunu** / **ra7 ykuuno**")
        SVExample("بكرا رح اكون بالشغل — bukra **ra7 akuun** bish-shughl — Tomorrow I'll be at work")
        SVExample("ما رح اكون هون — **ma ra7 akuun** hon — I won't be here")
        SVNote("Lebanese drops the a- of \"I\" after ra7: ra7 kuun, ra7 ruu7 (Pal ra7 akuun, ra7 aruu7).")

        // ───────────── HAVE ─────────────
        SVSection("2. To Have — عندي 3indi")
        SVBody("Not a verb: **عند 3ind** = \"at\" + the possessive ending, so **3indi** = \"at me (there is)\", exactly like Hebrew **יש לי**. Palestinian says **3indi**, Lebanese **3andi**; in fast speech the vowel often sounds like **3endi**, somewhere between the two.")
        SVBody("You can add the subject pronoun in front for emphasis (**ana 3indi** = I have), but the ending already tells you who.")
        SVSub("Present · Past · Future")
        SVTable("ana — عندي — **3indi** · **kaan 3indi** · **ra7 ykuun 3indi**")
        SVTable("inta — عندك — **3indak** · **kaan 3indak** · **ra7 ykuun 3indak**")
        SVTable("inti — عندِك — **3indik** · **kaan 3indik** · **ra7 ykuun 3indik**")
        SVTable("huwwe — عنده — **3indo** · **kaan 3indo** · **ra7 ykuun 3indo**")
        SVTable("hiyye — عندها — **3indha** · **kaan 3indha** · **ra7 ykuun 3indha**")
        SVTable("i7na — عنّا — **3inna** · **kaan 3inna** · **ra7 ykuun 3inna**")
        SVTable("intu — عندكم — **3indkum** · **kaan 3indkum** · **ra7 ykuun 3indkum**")
        SVTable("hinne — عندهم — **3indhum** · **kaan 3indhum** · **ra7 ykuun 3indhum**")
        SVBody("Notice that **kaan** and **ykuun** stay in the \"he\" form for every person: **kaan 3indi**, **kaan 3inna**, never \"kunt 3indi\". (You'll sometimes hear kaan agree with the thing you have, like **kaanat 3indi sayyaara**, but the plain kaan is always fine.) Lebanese: **ken 3andi**, **ra7 ykuun 3andi**.")
        SVSub("Negative")
        SVExample("ما عندي وقت — **ma 3indi** wa2t — I don't have time")
        SVExample("ما كان عندي مصاري — **ma kaan 3indi** masaari — I didn't have money")
        SVExample("ما رح يكون عنّا وقت — **ma ra7 ykuun 3inna** wa2t — We won't have time")
        SVSub("Examples with subject pronouns")
        SVExample("أنا عندي أخ وأخت — **ana 3indi** akh w-ukht — I have a brother and a sister")
        SVExample("هي كان عندها كلب — **hiyye kaan 3indha** kalb — She had a dog")
        SVExample("إحنا رح يكون عنّا ضيوف — **i7na ra7 ykuun 3inna** dyuuf — We'll have guests")

        // ───────────── WANT ─────────────
        SVSection("3. To Want — بدّي biddi / baddi")
        SVBody("Also not a verb: **bidd-** + the possessive ending. Palestinian **biddi**, Lebanese **baddi**, pronounced **beddi / bedde** (see the top of this screen). **biddi**, **baddi** and your teacher's **bede** are all the same word.")
        SVTable("ana — بدّي — **biddi** / **baddi** (beddi)")
        SVTable("inta — بدّك — **biddak** / **baddak** (beddak)")
        SVTable("inti — بدِّك — **biddik** / **baddek**")
        SVTable("huwwe — بدّه — **biddo** / **baddo**")
        SVTable("hiyye — بدها — **bidha** / **badda**")
        SVTable("i7na — بدنا — **bidna** / **badna**")
        SVTable("intu — بدكم — **biddkum** / **baddkon**")
        SVTable("hinne — بدهم — **biddhum** / **baddon**")
        SVBody("Followed by a verb **without b-**: **biddi ashrab** (not bashrab) = I want to drink. Past = **kaan biddi** (Leb **ken baddi**) = I wanted. Future (**ra7 ykuun biddi**) exists but is rare. Negative: **ma biddi** = I don't want.")
        SVExample("بدّي قهوة — **biddi** 2ahwe (Leb **baddi** 2ahwe) — I want coffee")
        SVExample("شو بدّك تاكل؟ — shu **biddak** taakul? — What do you (m) want to eat?")
        SVExample("كان بدّي اجي بس ما قدرت — **kaan biddi** aaji bass ma 2dirt — I wanted to come but I couldn't")
        SVNote("bidd- can also mean \"about to\": bidha tshatti = it's about to rain.")

        // ───────────── CAN ─────────────
        SVSection("4. Can — فيني fiini and قدر 2idir")
        SVBody("There are two ways to say \"can\", and you'll meet both:")
        SVSub("a) fii- + ending (Lebanese / Syrian)")
        SVBody("Like 3indi, this is not a verb: **في fii** + the object ending, then a verb **without b-**. The \"feha\" you heard is **fiiha** = she can (fiiha also means \"in it\", from the same little word).")
        SVTable("ana — فيني — **fiini** (also **fiyyi**) — I can")
        SVTable("inta — فيك — **fiik**")
        SVTable("inti — فيكي — **fiiki**")
        SVTable("huwwe — فيه — **fii**")
        SVTable("hiyye — فيها — **fiiha**")
        SVTable("i7na — فينا — **fiina**")
        SVTable("intu — فيكن — **fiikon**")
        SVTable("hinne — فيهن — **fiihon**")
        SVBody("Negative **ma fiini** = I can't. Past **kaan fiini** (Leb **ken fiini**) = I could. Future **ra7 ykuun fiini**.")
        SVExample("فيني ساعدك — **fiini** saa3dak — I can help you")
        SVExample("ما فيها تيجي اليوم — **ma fiiha** tiiji el-yoom — She can't come today")
        SVSub("b) The regular verb قدر 2idir (everywhere)")
        SVBody("A normal verb (qaf → glottal stop). Palestinians mostly use this one; Lebanese and Syrians use both.")
        SVTable("ana — **ba2dar** · past **2dirt** (Leb **2dert**) · future **ra7 a2dar**")
        SVTable("inta — **bti2dar** · **2dirt** · **ra7 ti2dar**")
        SVTable("inti — **bti2dari** · **2dirti** · **ra7 ti2dari**")
        SVTable("huwwe — **byi2dar** · **2idir** · **ra7 yi2dar**")
        SVTable("hiyye — **bti2dar** · **2idrat** · **ra7 ti2dar**")
        SVTable("i7na — **min2dar** · **2dirna** · **ra7 ni2dar**")
        SVTable("intu — **bti2daru** · **2dirtu** · **ra7 ti2daru**")
        SVTable("hinne — **byi2daru** · **2idru** · **ra7 yi2daru**")
        SVExample("ما بقدر اجي — **ma ba2dar** aaji — I can't come")
        SVExample("ما قدرت انام — **ma 2dirt** anaam — I couldn't sleep")
        SVNote("مُمكن mumkin = maybe / is it possible: mumkin tsaa3idni? = could you help me? It's handy when you aren't sure which \"can\" to use.")

        // ───────────── GO + FUTURE ─────────────
        SVSection("5. To Go — راح raa7, and the future with رح ra7")
        SVSub("The verb raa7 (to go)")
        SVTable("ana — **baruu7** · past **ru7t** (Leb **ri7t / re7et**) · **ra7 aruu7**")
        SVTable("inta — **bitruu7** · **ru7t** (Leb **ri7t**)")
        SVTable("inti — **bitruu7i** · **ru7ti** (Leb **ri7te**)")
        SVTable("huwwe — **biruu7** · **raa7**")
        SVTable("hiyye — **bitruu7** · **raa7at** (Leb **raa7et**)")
        SVTable("i7na — **minruu7** · **ru7na** (Leb **ri7na**)")
        SVTable("intu — **bitruu7u** · **ru7tu** (Leb **ri7to**)")
        SVTable("hinne — **biruu7u** · **raa7u**")
        SVBody("Imperative: **ruu7!** (m) / **ruu7i!** (f) / **ruu7u!** (pl) = go! Right now / on my way = the participle **raayi7** (m) / **raay7a** (f) / **raay7iin** (pl): **ana raayi7 3al-beit** = I'm going home.")
        SVSub("ra7 + verb = will")
        SVBody("The future word **رح ra7** looks like raa7 (went), and it's usually explained as coming from the \"going\" word, like English \"I'm going to…\". Today it's a separate little word: short **ra7**, it **never changes** for the person, and the verb after it has **no b-**.")
        SVTable("ana — رح اروح — **ra7 aruu7** (Leb **ra7 ruu7**) — I'll go")
        SVTable("inta — رح تروح — **ra7 truu7**")
        SVTable("inti — رح تروحي — **ra7 truu7i**")
        SVTable("huwwe — رح يروح — **ra7 yruu7**")
        SVTable("hiyye — رح تروح — **ra7 truu7**")
        SVTable("i7na — رح نروح — **ra7 nruu7**")
        SVTable("intu — رح تروحوا — **ra7 truu7u**")
        SVTable("hinne — رح يروحوا — **ra7 yruu7u**")
        SVBody("It works with every verb: **ra7 ashrab** = I'll drink, **ra7 ykuun** = he'll be. Negative: **ma ra7 aruu7** = I won't go.")
        SVExample("راح يشتري خبز — **raa7** yishtri khubz — He went to buy bread (raa7 = went)")
        SVExample("رح يشتري خبز — **ra7** yishtri khubz — He will buy bread (ra7 = will)")
        SVExample("بكرا رح نروح عالبحر — bukra **ra7 nruu7** 3al-ba7r — Tomorrow we'll go to the sea")
        SVNote("Variants: Lebanese also say la7 (la7 ruu7); Palestinian, Jordanian and some Syrian speakers shorten it to 7a- (7aruu7). For fixed plans you can also use the plain present: bukra baruu7 3ash-shughl = tomorrow I'm going to work.")

        // ───────────── NEED AND MUST ─────────────
        SVSection("6. Need and Must — احتاج i7taaj, مجبور majbuur, لازم laazim")
        SVBody("Three common ways to say \"need / have to\", and all three are everyday words in Palestinian and Lebanese. They're three different kinds of word: **i7taaj** is a real verb, **majbuur** is a participle (like an adjective), and **laazim** is a fixed word that never changes.")

        SVSub("a) احتاج i7taaj — to need (a real verb)")
        SVBody("A normal verb (Form VIII, root ح-و-ج, the same root as **7aaje** = a need / thing). It takes the usual present prefixes. Follow it with a **noun** (ba7taaj musaa3ade = I need help) or a **b-less verb** (ba7taaj anaam = I need to sleep). Lebanese often raises the vowel: **b7tej**, **bti7tej**.")
        SVTable("ana — بحتاج — **ba7taaj** (Leb **b7tej**) · past **i7tajt** · **ra7 a7taaj**")
        SVTable("inta — بتحتاج — **bti7taaj** (Leb **bti7tej**) · **i7tajt**")
        SVTable("inti — بتحتاجي — **bti7taaji** (Leb **bti7teje**) · **i7tajti**")
        SVTable("huwwe — بيحتاج — **byi7taaj** · **i7taaj**")
        SVTable("hiyye — بتحتاج — **bti7taaj** · **i7taajat**")
        SVTable("i7na — منحتاج — **min7taaj** · **i7tajna**")
        SVTable("intu — بتحتاجوا — **bti7taaju** · **i7tajtu**")
        SVTable("hinne — بيحتاجوا — **byi7taaju** · **i7taaju**")
        SVBody("The participle **محتاج mi7taaj** (m) / **mi7taaje** (f) / **mi7taajiin** (pl) = \"in need (of)\", for a state right now: **ana mi7taaj maSaari** = I need money (I'm in need of money). It also means \"needy, poor\".")
        SVExample("بحتاج مساعدة — **ba7taaj** musaa3ade — I need help")
        SVExample("بتحتاج شي؟ — **bti7taaj** shi? — Do you (m) need anything?")
        SVExample("منحتاج نرتاح شوي — **min7taaj** nirtaa7 shwayy — We need to rest a bit")
        SVExample("هي محتاجة وقت — hiyye **mi7taaje** wa2t — She needs time")
        SVNote("These forms are standard Levantine but come from general knowledge; no source we checked spelled them out. In casual Palestinian speech you'll often hear laazim or bidd- instead (see below and the Need, Must, Ask, Have… dictionary page).")

        SVSub("b) مجبور majbuur — have to, forced (a passive participle)")
        SVBody("A **passive participle** of **جبر jabar** (to force), so literally \"forced\". Like an adjective, it agrees with the person: **majbuur** (m) / **majbuura** (f) / **majbuuriin** (pl). Then a **b-less verb**. It's stronger than laazim: \"I have no choice\".")
        SVTable("ana — **majbuur / majbuura** aruu7 — I (m/f) have to go")
        SVTable("inta — **majbuur** truu7")
        SVTable("inti — **majbuura** truu7i")
        SVTable("huwwe — **majbuur** yruu7")
        SVTable("hiyye — **majbuura** truu7")
        SVTable("i7na — **majbuuriin** nruu7")
        SVTable("intu — **majbuuriin** truu7u")
        SVTable("hinne — **majbuuriin** yruu7u")
        SVExample("آسف، مجبور اروح هلّأ — aasif, **majbuur** aruu7 halla2 — Sorry, I have to go now")
        SVExample("كنت مجبورة اشتغل يوم السبت — kunt **majbuura** ashtghil yoom es-sabt — I (f) had to work on Saturday")
        SVExample("مش مجبور تيجي — **mish majbuur** tiiji (Leb **mesh majbuur**) — You don't have to come (nobody's forcing you)")
        SVNote("Hebrew: אני נאלץ / אני מוכרח ללכת. Same idea, a passive \"I am forced\".")

        SVSub("c) لازم laazim / lezem — must (never changes)")
        SVBody("**laazim** (Lebanese **lezem**, your teacher's form) never changes for the person. Only the verb after it changes, and it has **no b-**. Hebrew mirror: laazim + verb ≈ **חובה ש…** + future, or naturally **צריך ל…**.")
        SVTable("ana — لازم اروح — **laazim aruu7** / **lezem ruu7** — חובה שאלך")
        SVTable("inta — لازم تروح — **laazim truu7** / **lezem truu7** — חובה שתלך")
        SVTable("inti — لازم تروحي — **laazim truu7i** / **lezem truu7e** — חובה שתלכי")
        SVTable("huwwe — لازم يروح — **laazim yruu7** / **lezem yruu7** — חובה שילך")
        SVTable("hiyye — لازم تروح — **laazim truu7** / **lezem truu7** — חובה שתלך")
        SVTable("i7na — لازم نروح — **laazim nruu7** / **lezem nruu7** — חובה שנלך")
        SVTable("intu — لازم تروحوا — **laazim truu7u** / **lezem truu7o** — חובה שתלכו")
        SVTable("hinne — لازم يروحوا — **laazim yruu7u** / **lezem yruu7o** — חובה שילכו")
        SVBody("Your example, checked: **lezem trou7o** is right, but it means \"**you (pl)** have to go\" = חובה שתלכו. \"**They** have to go\" = **lezem yrou7o** = חובה שילכו. The t- / y- prefixes match Hebrew ת- / י-.")
        SVExample("لازم نحكي — **laazim ni7ki** — We need to talk")
        SVExample("مش لازم تدفع — **mish laazim** tidfa3 (Leb **mesh lezem**) — You don't have to pay (no need)")
        SVExample("لازم ما تتأخّر — **laazim ma** tit2akhkhar — You must not be late")
        SVExample("كان لازم اقلّك — **kaan laazim** a2ullak (Leb **ken lezem**) — I should have told you / I had to tell you")
        SVExample("لازم يكون بالبيت — **laazim ykuun** bil-beit — He must be at home (a guess)")
        SVNote("mish laazim = it's not necessary; laazim ma = it's necessary NOT to. Different meanings, just like Hebrew לא חייב vs חייב שלא.")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun SVSection(text: String) {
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
private fun SVSub(text: String) {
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
private fun SVBody(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun SVTable(text: String) {
    Text(
        text = richText("  $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun SVExample(text: String) {
    Text(
        text = richText("• $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(start = 8.dp, top = 2.dp, bottom = 2.dp)
    )
}

@Composable
private fun SVNote(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodySmall,
        fontStyle = FontStyle.Italic,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(vertical = 3.dp)
    )
}
