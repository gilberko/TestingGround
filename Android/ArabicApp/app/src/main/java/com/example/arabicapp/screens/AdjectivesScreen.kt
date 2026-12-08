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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AdjectivesScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ADJSectionHeader("Adjectives in Palestinian Arabic — الصفات (is-sifaat)")
        ADJBodyText("Adjectives in Arabic FOLLOW the noun they describe (unlike English where they come before). They must also agree with the noun in gender (masculine or feminine) and in definiteness (whether it has the article الـ il- or not).")

        ADJSectionHeader("Gender Agreement — Masculine and Feminine")
        ADJBodyText("Masculine adjectives end in a consonant. Feminine adjectives add -a or -e at the end:")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("كبير (kbir) = big (m)  →  كبيرة (kbiire) = big (f)")
        ADJBodyText("جديد (jdiid) = new (m)  →  جديدة (jdiide) = new (f)")
        ADJBodyText("حلو (7ilu) = nice/beautiful (m)  →  حلوة (7ilwe) = nice (f)")
        ADJBodyText("منيح (mni7) = good (m)  →  منيحة (mni7a) = good (f)")
        ADJBodyText("طويل (tawil) = tall/long (m)  →  طويلة (tawiila) = tall (f)")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("Examples with nouns:")
        ADJBodyText("• بيت كبير — beit kbir — a big house  (بيت is masculine)")
        ADJBodyText("• سيارة كبيرة — sayyaara kbiire — a big car  (سيارة is feminine)")
        ADJBodyText("• رجّال منيح — rajjaal mni7 — a good man")
        ADJBodyText("• بنت منيحة — bint mni7a — a good girl")
        ADJBodyText("• فيلم طويل — film tawil — a long movie")
        ADJBodyText("• قصة طويلة — 2issa tawiila — a long story  (قصة is feminine)")

        ADJSectionHeader("Indefinite — \"A Green Apple\"")
        ADJBodyText("Arabic has no word for \"a\" — an unmodified noun is already indefinite (meaning \"a ___\"). The adjective simply follows the noun with no article:")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("تفاحة (tuffa7a) = an apple")
        ADJBodyText("تفاحة خضرا (tuffa7a khadra) = a green apple")
        ADJBodyText("  (خضرا khadra is the feminine form of أخضر akhdar, agreeing with تفاحة tuffa7a which is feminine)")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("More indefinite examples:")
        ADJBodyText("• بيت قديم — beit 2adiim — an old house")
        ADJBodyText("• كتاب مهم — ktaab muhimm — an important book")
        ADJBodyText("• فيلم حلو — film 7ilu — a nice movie")
        ADJBodyText("• بنت طويلة — bint tawiila — a tall girl")
        ADJBodyText("• يوم حار — yoom 7arr — a hot day")
        ADJBodyText("• سيارة سريعة — sayyaara srii3a — a fast car")

        ADJSectionHeader("Definite — \"The Green Apple\"")
        ADJBodyText("To say \"the green apple\" (a specific one), BOTH the noun AND the adjective take the definite article il- (الـ il-):")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("التفاحة الخضرا — it-tuffa7a il-khadra — the green apple")
        ADJBodyText("البيت الكبير — il-beit il-kbir — the big house")
        ADJBodyText("السيارة الجديدة — is-sayyaara il-jdiide — the new car")
        ADJBodyText("الكتاب المهم — il-ktaab il-muhimm — the important book")
        ADJBodyText("الولد الطويل — il-walad it-tawil — the tall boy")
        ADJBodyText("البنت الحلوة — il-bint il-7ilwe — the nice/beautiful girl")

        ADJSectionHeader("The Key Distinction — Attribute vs Predicate")
        ADJBodyText("This is one of the most important rules in Arabic adjectives. Whether the adjective has the definite article or not (when the noun is definite) changes the ENTIRE meaning:")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("البيت الكبير — il-beit il-kbir — the big house  (attribute: describing the house)")
        ADJBodyText("البيت كبير — il-beit kbir — the house IS big  (predicate: stating a fact)")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("The rule:")
        ADJBodyText("• BOTH noun and adjective have il- → noun phrase: \"the big house\"")
        ADJBodyText("• Only the noun has il-, adjective has no article → predicate: \"the house IS big\" (no verb needed — Arabic drops \"is\")")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("More examples of the distinction:")
        ADJBodyText("• الجو منيح — il-jaw mni7 — the weather IS good  (predicate)")
        ADJBodyText("• الجو المنيح — il-jaw il-mni7 — the good weather  (attribute)")
        ADJBodyText("• التفاحة خضرا — it-tuffa7a khadra — the apple IS green  (predicate)")
        ADJBodyText("• التفاحة الخضرا — it-tuffa7a il-khadra — the green apple  (attribute)")
        ADJBodyText("• السيارة غالية — is-sayyaara ghaalie — the car IS expensive  (predicate)")
        ADJBodyText("• السيارة الغالية — is-sayyaara il-ghaalie — the expensive car  (attribute)")

        ADJSectionHeader("Plural Adjectives")
        ADJBodyText("For people (and some animals), adjectives use a sound plural by adding -iin:")
        Spacer(modifier = Modifier.height(4.dp))
        ADJBodyText("تعبان (ta3baan) = tired → تعبانين (ta3baaniin) = tired (plural)")
        ADJBodyText("كويس (kwayyis) = good → كويسين (kwayyisiin) = good/well (plural)")
        ADJBodyText("مبسوط (mabsuut) = happy → مبسوطين (mabsuutiin) = happy (plural)")
        ADJBodyText("طويل (tawil) = tall → طوال (twaal) = tall (plural, broken plural)")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("Examples:")
        ADJBodyText("• الولاد تعبانين — il-wlaad ta3baaniin — the boys are tired")
        ADJBodyText("• هم كويسين — humme kwayyisiin — they are doing well")
        ADJBodyText("• الناس مبسوطين — in-naas mabsuutiin — the people are happy")
        ADJBodyText("• الأولاد طوال — il-awlaad twaal — the boys are tall")
        Spacer(modifier = Modifier.height(4.dp))
        ADJBodyText("For inanimate objects (things), Arabic typically uses a feminine singular adjective form for plurals — but this is complex and varies. In everyday Palestinian speech, this rule is often relaxed.")

        ADJSectionHeader("Singular, Dual and Plural — Men, Women, Mixed, Things")
        ADJBodyText("The adjective matches the noun in number too. The full picture:")
        Spacer(modifier = Modifier.height(4.dp))
        ADJBodyText("**One man / one woman** — m / f singular:")
        ADJBodyText("• الزلمة تعبان — ez-zalame **ta3baan** — the man is tired  ·  المرا تعبانة — el-mara **ta3baane** — the woman is tired")
        ADJBodyText("**Men, or a mixed group** — plural -iin, or a broken plural:")
        ADJBodyText("• الشباب تعبانين — esh-shabaab **ta3baaniin** — the guys are tired  ·  الولاد زغار — el-wlaad **zghaar** — the kids are small")
        ADJBodyText("**Only women** — in everyday Levantine speech the SAME -iin form is the usual one:")
        ADJBodyText("• البنات تعبانين — el-banaat **ta3baaniin** — the girls are tired")
        ADJBodyText("• A feminine plural in -aat (البنات تعبانات — el-banaat **ta3baanaat**) also exists — it's the MSA form and is heard in some areas, but it varies by region and speaker.")
        ADJBodyText("• Broken plurals don't change for gender at all: البنات طوال — el-banaat **Twaal** — the girls are tall;  كبار / زغار — **kbaar / zghaar**.")
        ADJBodyText("This fits the rest of Levantine Arabic: in the plural, pronouns (humme, intu) and verbs (byiktbu) don't mark gender either. MSA does: mu3allimuun (m) vs mu3allimaat (f).")
        Spacer(modifier = Modifier.height(4.dp))
        ADJBodyText("**Two (dual)** — the noun has a dual form, but the adjective is PLURAL (there is no dual adjective in speech):")
        ADJBodyText("• بيتين كبار — beitein **kbaar** — two big houses  ·  بنتين حلوين — bintein **7ilwiin** — two pretty girls")
        ADJBodyText("**Things (non-human plurals)** — the default is the FEMININE SINGULAR; a plural adjective is also heard:")
        ADJBodyText("• البيوت كبيرة — el-byuut **kbiire** — the houses are big  (also: el-byuut kbaar)")
        ADJBodyText("• السيارات غالية — es-sayyaaraat **ghaalye** — the cars are expensive")
        ADJBodyText("• المحلات مسكّرة — el-ma7allaat **msakkara** — the shops are closed")

        ADJSectionHeader("Very, A Bit, Really — Where Do They Go?")
        ADJBodyText("Words like very (מאוד), a bit (קצת) and really (ממש) don't change form — no gender, no plural. What matters is where they stand:")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("كتير — ktiir — very (מאוד)")
        ADJBodyText("  Most common in Palestinian: AFTER the adjective → حلو كتير — 7ilu ktiir — very nice")
        ADJBodyText("  Also heard BEFORE, especially Lebanese/Syrian → كتير حلو — ktiir 7ilu — very nice. Both are understood everywhere.")
        ADJBodyText("  • البيت كبير كتير — el-beit kbiir ktiir — the house is very big")
        ADJBodyText("  • هي تعبانة كتير — hiyye ta3baane ktiir — she is very tired")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("شوي — shwayy — a bit / a little (קצת)")
        ADJBodyText("  Usually BEFORE the adjective (like Hebrew קצת עייף); after is also fine:")
        ADJBodyText("  • أنا شوي تعبان — ana shwayy ta3baan — I'm a bit tired  (also: ana ta3baan shwayy)")
        ADJBodyText("  • الأكل شوي مالح — el-akl shwayy maali7 — the food is a bit salty")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("عن جد — 3an jadd — really / seriously (ממש)")
        ADJBodyText("  Usually right BEFORE the adjective or at the end of the sentence:")
        ADJBodyText("  • الفيلم عن جد حلو — el-film 3an jadd 7ilu — the movie is really good")
        ADJBodyText("  Another way to say ממש: double the very → حلو كتير كتير — 7ilu ktiir ktiir — really, really nice")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("More of these words:")
        ADJBodyText("• مش كتير — mish ktiir — not very:  مش كتير غالي — mish ktiir ghaali — not very expensive")
        ADJBodyText("• تماماً — tamaaman — completely (after):  جاهز تماماً — jaahiz tamaaman — completely ready")
        ADJBodyText("• زيادة — zyaade — too (much) (after):  غالي زيادة — ghaali zyaade — too expensive")
        ADJBodyText("• شوي كتير — shwayy ktiir — a bit too much:  هاد شوي كتير — haad shwayy ktiir — that's a bit much")
        ADJBodyText("• جداً — jiddan — very (formal/MSA, ALWAYS after):  مهم جداً — muhimm jiddan — very important")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("Worked example — הספר הזה ממש מוגזם (this book is really over the top):")
        ADJBodyText("• الكتاب هاد عن جد مبالغ فيه — el-ktaab haad 3an jadd mbaalagh fii — this book is really exaggerated")
        ADJBodyText("• الكتاب هاد زيادة كتير — el-ktaab haad zyaade ktiir — this book is way too much  (everyday way to say מוגזם)")
        ADJBodyText("  Word order: el-ktaab haad = הספר הזה (noun first, then \"this\" — like Hebrew). Short form: هالكتاب — hal-ktaab — this book (ha- + el-, a bit like Hebrew ה-).")

        ADJSectionHeader("Types of Adjectives")
        ADJBodyText("Your split is a real one: **state** adjectives (tired, happy, hungry — true right now) vs **property** adjectives (tall, smart — true about someone in general). That's a difference of MEANING. Arabic grammar also sorts adjectives by FORM (the pattern they're built on) — and the two often line up:")
        Spacer(modifier = Modifier.height(8.dp))
        ADJBodyText("**1) Basic adjectives** (الصفة المشبّهة — es-sifa el-mushabbaha) — built on a few patterns:")
        ADJBodyText("• **CaCiiC / CCiiC** — mostly lasting PROPERTIES: كبير kbiir (big), طويل Tawiil (tall), صغير zghiir (small), جديد jdiid (new), ذكي zaki (smart), حزين 7aziin (sad)")
        ADJBodyText("   m / f / pl: Tawiil / Tawiile / Twaal")
        ADJBodyText("• **CaCCaan** — mostly temporary STATES of the body or mood: تعبان ta3baan (tired), جوعان joo3aan (hungry), عطشان 3aTshaan (thirsty), زعلان za3laan (upset), نعسان na3saan (sleepy), بردان bardaan (cold), شبعان shab3aan (full)")
        ADJBodyText("   m / f / pl: ta3baan / ta3baane / ta3baaniin")
        ADJBodyText("• **aCCaC / CaCCa** — colors and physical traits: أحمر a7mar / حمرا 7amra / حمر 7umr (red), أطرش aTrash / طرشا Tarsha (deaf), أعمى a3ma (blind)")
        Spacer(modifier = Modifier.height(6.dp))
        ADJBodyText("**2) Active participles** — the one DOING the action, used as an adjective: نايم naayim (sleeping), راقص raa2iS (dancing), قاعد 2aa3id (sitting), عارف 3aarif (knowing)")
        ADJBodyText("   m / f / pl: naayim / naayme / naaymiin")
        ADJBodyText("**3) Passive participles** — the RESULT of an action done to something: مسكّر msakkar (closed), مفتوح maftuu7 (open), مكسور maksuur (broken), مشغول mashghuul (busy). Note: مبسوط mabsuuT (happy) is a passive participle in form, but a state in meaning.")
        ADJBodyText("   m / f / pl: maksuur / maksuura / maksuuriin")
        ADJBodyText("   → Both participles have their own screen: Learning The Language → Active and Passive Participles.")
        Spacer(modifier = Modifier.height(6.dp))
        ADJBodyText("**4) Nisba adjectives (-i)** — \"related to\": add -i to a noun: فلسطيني falasTiini (Palestinian), لبناني lubnaani (Lebanese), عربي 3arabi (Arab/Arabic), يومي yoomi (daily), طبيعي Tabii3i (natural)")
        ADJBodyText("   m / f / pl: lubnaani / lubnaaniyye / lubnaaniyyiin  — like Hebrew -י: ישראלי, יומי")
        ADJBodyText("**5) Comparative (af3al)** — أكبر akbar (bigger), أطول aTwal (taller), أحسن a7san (better) — it doesn't change for gender or number. See Learning The Language → Comparisons.")
        ADJBodyText("**6) Intensive (fa33aal)** — someone who does something A LOT: كذّاب kazzaab (liar), أكّال akkaal (big eater), حكّاي 7akkaay (chatterbox). The same pattern gives trades: khabbaaz (baker), najjaar (carpenter).")
        Spacer(modifier = Modifier.height(6.dp))
        ADJBodyText("So: state / property are kinds of MEANING; participles, nisba, comparative and intensive are kinds of FORM. The rules for agreement (gender, number, il-) are the same for all of them — except the comparative, which never changes.")

        ADJSectionHeader("Quick Summary")
        ADJBodyText("1. Adjective follows noun: بيت كبير (not كبير بيت)")
        ADJBodyText("2. Adjective agrees in gender: add -a/-e for feminine nouns")
        ADJBodyText("3. No article on both = indefinite phrase: بيت كبير = a big house")
        ADJBodyText("4. Article on both = definite phrase: البيت الكبير = the big house")
        ADJBodyText("5. Article only on noun = \"IS\" statement: البيت كبير = the house IS big")
        ADJBodyText("6. Very / a bit: حلو كتير (7ilu ktiir) or كتير حلو · شوي تعبان (shwayy ta3baan)")
        ADJBodyText("7. Plural people → -iin (also for women in speech) or broken plural; two → plural adjective; things → feminine singular")
        ADJBodyText("8. Types: basic (property / state), active participle, passive participle, nisba -i, comparative af3al, intensive fa33aal")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ADJSectionHeader(text: String) {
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
private fun ADJBodyText(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
