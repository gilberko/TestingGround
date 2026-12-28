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

@Composable
fun FirstWordsScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        FWNote("The first words to learn. Palestinian forms come first; where Lebanese, Syrian or Jordanian speakers say it differently, the variant is shown too. Arabic changes words for talking to a man (m) or a woman (f) — both forms are shown wherever they differ.")

        FWSectionHeader("Pronouns — I, You, He, She, We, You (pl.), They")
        FWWord("I — أنا — ana  (same for a man and a woman)")
        FWExample("ana ta3baan (m) / ana ta3baane (f) — أنا تعبان / أنا تعبانة — I'm tired.")
        FWSmall("The word ana doesn't change, but adjectives and participles after it do: add -e / -a for a woman.")
        FWWord("you (to a man) — إنتَ — inta")
        FWWord("you (to a woman) — إنتِ — inti")
        FWExample("inta mnii7? (m) / inti mnii7a? (f) — إنت منيح؟ / إنتِ منيحة؟ — Are you well?")
        FWWord("he — هو — huwwe  (Lebanese/Syrian also huwwe / hu)")
        FWWord("she — هي — hiyye  (Lebanese/Syrian also hiyye / hi)")
        FWWord("we — **إحنا** — **i7na**  (same for men and women;  Lebanese **نحنا** — **ni7na**)")
        FWWord("you (plural) — إنتو — intu  (same for men and women)")
        FWWord("they — همّ — humme  (Palestinian;  also humma)  /  هنّي — hinne  (Lebanese/Syrian)  — same for men and women")
        FWNote("Masculine vs feminine: in the singular, 'you' has two forms (inta / inti) and 'he/she' are different words (huwwe / hiyye). In the plural, spoken Levantine Arabic uses ONE form for both genders: i7na, intu, humme/hinne cover men, women and mixed groups.\nMSA (formal Arabic) still has separate forms — antum (m) / antunna (f), hum (m) / hunna (f) — you'll see them in writing and news, but not in everyday speech.")

        FWSectionHeader("Having — I Have, I Don't Have")
        FWWord("I have — عندي — 3indi")
        FWExample("3indi su2aal — عندي سؤال — I have a question.")
        FWWord("I don't have — ما عندي — ma 3indi  (Palestinian also ما عنديش — ma 3indiish)")
        FWExample("ma 3indi wa2t — ما عندي وقت — I don't have time.")
        FWSmall("3indi doesn't change for gender — the same for a man and a woman. 3indak (you have, m) / 3indik (you have, f).")

        FWSectionHeader("Basic Words")
        FWWord("yes — آه — ah;  أيوه — aywa;  نعم — na3am (formal)")
        FWWord("no — لا — la2  (Lebanese/Syrian also la)")
        FWWord("correct — صحّ — sa77;  مزبوط — mazbuut")
        FWWord("sure / of course — أكيد — akiid;  طبعاً — tab3an")
        FWWord("exactly — بالزبط — bizzabt;  بالضبط — bid-dabt;  تماماً — tamaaman")
        FWWord("suddenly — فجأة — faj2a")
        FWExample("faj2a ija — فجأة إجا — Suddenly he came.")
        FWWord("really — عن جد — 3an jadd;  also: فعلاً — fi3lan;  والله — walla")
        FWExample("3an jadd? — عن جد؟ — Really? / Seriously?  ·  el-akl 3an jadd zaaki — الأكل عن جد زاكي — The food is really tasty.")
        FWWord("in reality / actually — بالحقيقة — bil-7a2ii2a  (Leb bel-7a2ii2a)")
        FWExample("bil-7a2ii2a, ma b7ibb el-2ahwe — بالحقيقة، ما بحبّ القهوة — Actually, I don't like coffee.")
        FWWord("especially — خصوصاً — khuSuuSan")
        FWExample("b7ibb el-7elu, khuSuuSan el-knaafe — بحبّ الحلو، خصوصاً الكنافة — I love sweets, especially knaafe.")
        FWWord("surprisingly — الغريب إنّه — el-ghariib inno  (\"the strange thing is that…\");  formal: بشكل مفاجئ — bi-shakl mufaaji2")
        FWExample("el-ghariib inno ma ija — الغريب إنّه ما إجا — Surprisingly, he didn't come.  ·  tfaaja2t — تفاجأت — I was surprised")
        FWSmall("There is no single everyday word for \"surprisingly\". These wordings are not confirmed by a source.")
        FWWord("well (how you do something) — منيح — mnii7")
        FWExample("hiyye bti7ki 3arabi mnii7 — هي بتحكي عربي منيح — She speaks Arabic well.")
        FWSmall("As \"well\", mnii7 never changes. As \"good\" it agrees: mnii7 (m) / mnii7a (f). \"Well, …\" at the start of a sentence = طيّب Tayyib.")
        FWWord("but / only / when / enough! — بس — bas  (one word, four meanings)")
        FWSmall("1. but (more formal: لكن — laakin)")
        FWExample("biddi aruu7, bas ta3baan — بدّي أروح، بس تعبان — I want to go, but I'm tired. (m)")
        FWExample("el-beit 7ilu, bas ghaali — البيت حلو، بس غالي — The house is nice, but expensive.")
        FWSmall("2. only / just")
        FWExample("bas khams da2aayi2 — بس خمس دقايق — only five minutes")
        FWExample("ma3i bas 3ashara shekel — معي بس عشرة شيكل — I only have ten shekels on me.")
        FWSmall("3. when / as soon as (= לכש, ברגע ש). For the future, the verb after it has no b-.")
        FWExample("bas tooSal, 2elli — بس توصل، قلّي — When you arrive, tell me. (to m)")
        FWExample("bas akhalliS esh-shughl, battasel fiik — بس اخلّص الشغل، بتّصل فيك — As soon as I finish work, I'll call you. (to m)")
        FWSmall("4. enough! / stop!")
        FWExample("bas! shbi3t — بس! شبعت — Enough! I'm full.")
        FWSmall("How to tell: bas + verb at the start of the sentence, with a second part after it, is usually \"when\", and you can swap it with لمّا — lamma. Between two sentences it's \"but\". Next to a number or a noun it's \"only\".")
        FWWord("if — إذا — iza  (real conditions);  لو — law  (unreal / wishes)")
        FWExample("iza biddak, ta3aal — إذا بدّك، تعال — If you want, come.")
        FWWord("maybe — يمكن — yimkin;  ممكن — mumkin  (more in Still, Already, Maybe below)")
        FWWord("or — أو — aw (statements);  ولّا — willa (questions)")
        FWExample("shai willa 2ahwe? — شاي ولّا قهوة؟ — Tea or coffee?")
        FWWord("not — مش — mish (before adjectives, nouns;  Lebanese also mush);  ما — ma (before verbs)")
        FWExample("mish ta3baan — مش تعبان — not tired  ·  ma ba3rif — ما بعرف — I don't know")
        FWWord("ma, not only \"not\" — ما — ma  (the same little word also joins words and verbs)")
        FWSmall("1. not: ma ba3rif = I don't know. Everything below is a different ma, with no \"not\" in it.")
        FWSmall("2. After before / after / every / like, when a verb follows (like Hebrew ש in אחרי ש):")
        FWExample("2abl ma truu7 — قبل ما تروح — before you go (m)  ·  ba3d ma raa7 — بعد ما راح — after he left")
        FWExample("kull ma ashuufo, bad7ak — كل ما أشوفه، بضحك — Every time I see him, I laugh.")
        FWExample("mitl ma biddak — متل ما بدّك — as you like (m;  Pal also zayy ma biddak — زيّ ما بدّك)")
        FWSmall("3. \"-ever\", after a question word:")
        FWExample("shu ma 2aal — شو ما قال — whatever he said  ·  wein ma biddak — وين ما بدّك — wherever you want  ·  emta ma biddak — إمتى ما بدّك — whenever you want")
        FWSmall("4. as much as: قدّ ما — 2add ma")
        FWExample("2add ma biddak — قدّ ما بدّك — as much as you want  ·  2add ma ba2dar — قدّ ما بقدر — as much as I can")
        FWExample("2add ma mumken — قدّ ما ممكن — as much as possible")
        FWSmall("2add ma mumken is not confirmed by a source; check it with your teacher. More: Learning → As Much As Possible.")
        FWSmall("5. how …! (like Hebrew מה in מה יפית):")
        FWExample("ma a7laaha! — ما أحلاها! — How beautiful she is!  ·  ma a7la hal-beit! — ما أحلى هالبيت! — What a lovely house!")
        FWSmall("6. but he did! (contradicting someone):")
        FWExample("leish ma raa7? — ليش ما راح؟ — Why didn't he go?  ·  ma huwwe raa7! — ما هو راح! — But he did go!")
        FWSmall("Compare: ma biddak = you don't want, but 2add ma biddak = as much as you want. More \"-ever\" words: Learning → Other Pronouns.")
        FWWord("I don't know — **ما بعرف** — **ma ba3rif**;  **مش عارف** / **مش عارفة** — **mish 3aarif** (m) / **mish 3aarfe** (f)")
        FWWord("question — سؤال — su2aal")
        FWInfo("m · 2: سؤالين su2aalein · pl: أسئلة as2ile")
        FWWord("answer — جواب — jawaab")
        FWInfo("m · 2: جوابين jawaabein · pl: أجوبة ajwibe")

        FWSectionHeader("This, That, Now")
        FWWord("this (m) — هاد / هادا — haad / haada  (Palestinian);  هيدا — hayda  (Lebanese/Syrian)")
        FWExample("haada beiti — هادا بيتي — This is my house.  ·  Lebanese: hayda beiti — هيدا بيتي")
        FWWord("this (f) — هاي / هادي — haay / haadi  (Palestinian);  هيدي — haydi  (Lebanese/Syrian; Lebanese say it like \"hayde\")")
        FWExample("haay sayyarti — هاي سيارتي — This is my car.  ·  Lebanese: haydi sayyarti — هيدي سيارتي")
        FWSmall("You may hear \"haytha\" — but the spoken word has a d, not a th: hayda / haydi. The th belongs to formal Arabic هذا (haadha) / هذه (haadhihi).")
        FWWord("now / right now — هلّق / هلأ — halla2 / hala2;  Jordanian also هسّا — hassa")
        FWExample("ana mashghuul halla2 — أنا مشغول هلّق — I'm busy right now.")
        FWWord("until now / so far — لهلّق — la-halla2  (also لحدّ هلّق — la-7add halla2)")
        FWExample("la-halla2 ma ija — لهلّق ما إجا — He hasn't come yet (until now he didn't come).")
        FWWord("time — وقت — wa2t  (Leb wa2et)")
        FWExample("ma fi wa2t — ما في وقت — There's no time.  ·  2addeish es-saa3a? — قدّيش الساعة؟ — What time is it?")
        FWSmall("Three different \"times\": wa2t = time in general, saa3a = hour / clock time, marra = one time (once).")
        FWWord("free time — وقت فراغ — wa2t faraagh")
        FWExample("shu bti3mal b-wa2t el-faraagh? — شو بتعمل بوقت الفراغ؟ — What do you do in your free time? (to m)  ·  ana faaDi / faaDye — أنا فاضي / فاضية — I'm free (m / f)")
        FWWord("I'm going to watch TV — رح أتفرّج عالتلفزيون — ra7 atfarraj 3at-telfizyon  (most common in Palestinian)")
        FWWord("I'm going to watch TV — رح أحضر تلفزيون — ra7 a7Dar telfizyon  (Lebanese/Syrian/Jordanian)")
        FWSmall("Both mean the same. tfarraj 3ala = watch (lit. look at); 7iDir = watch (TV / a film / a match) or attend, with no preposition. 3al + t → 3at- (the l blends into the sun letter t). ra7 = going to (future).")

        FWSectionHeader("Still, Already, Not Yet, Meanwhile, Maybe")
        FWWord("still (עדיין) — لسّا — lissa  (Palestinian/Jordanian);  بعد — ba3d + ending  (Lebanese/Syrian)")
        FWExample("lissa naayim — لسّا نايم — He's still asleep.  ·  Lebanese: ba3do naayim — بعدو نايم")
        FWSmall("Lebanese/Syrian ba3d takes a person ending: ba3dni (I'm still), ba3dak/ba3dik (you're still), ba3do (he), ba3da (she), ba3dkon (you pl.).")
        FWWord("not yet (עדיין לא) — **لسّا ما** + past — **lissa ma** …;  Lebanese/Syrian **بعد ما** — **ba3d ma** …")
        FWExample("lissa ma akalt — لسّا ما أكلت — I haven't eaten yet.  ·  Lebanese: ba3d ma akalt")
        FWExample("Short answer: \"lissa\" — لسّا — Not yet.")
        FWWord("already (כבר) — خلص — khalas (after the verb, \"done\");  صار — saar + past (\"it has come to\")")
        FWExample("akalt khalas — أكلت خلص — I already ate.  ·  saar wa2t — صار وقت — it's already time")
        FWSmall("There's no single word for כבר in spoken Levantine — it's said several ways and varies by region. Formal/MSA: بالفعل — bil-fi3l / قد — 2ad.")
        FWWord("meanwhile / in the meantime (בינתיים) — بهالأثناء — bi-hal-2asnaa2;  for now — لهلّق — la-halla2")
        FWExample("bi-hal-2asnaa2 ishrab 2ahwe — بهالأثناء اشرب قهوة — Meanwhile, drink a coffee.  ·  la-halla2 kull shi tamaam — so far, all is fine")
        FWSmall("Forms vary by region; la-halla2 is closer to \"for now / so far\".")
        FWWord("maybe (אולי) — يمكن — yimkin;  ممكن — mumkin")
        FWExample("yimkin baaji bukra — يمكن باجي بكرا — Maybe I'll come tomorrow.")
        FWWord("could be / it's possible (יכול להיות) — ممكن — mumkin;  بيجوز — bijuuz")
        FWExample("mumkin! — ممكن! — Could be!  ·  bijuuz ykuun ta3baan — بيجوز يكون تعبان — Could be he's tired.")
        FWSmall("bijuuz (\"it's allowed / it may be\") is common everyday speech; yimkin and mumkin are understood everywhere.")

        FWSectionHeader("About Me")
        FWWord("I am from ___ — أنا من ___ — ana min ___")
        FWExample("ana min Yaafa — أنا من يافا — I'm from Jaffa.")
        FWWord("I am ___ years old — عمري ___ سنة — 3umri ___ sane  (lit. 'my age is ___ years')")
        FWExample("3umri 3ishriin sane — عمري عشرين سنة — I'm twenty years old.")
        FWExample("3umri khamas sniin — عمري خمس سنين — I'm five years old.  (3–10 take the plural sniin)")
        FWWord("I am a man — أنا زلمة — ana zalame;  also أنا رجّال — ana rajjaal (Palestinian/Jordanian)")
        FWInfo("zalame — m · 2: زلمتين zalamtein · pl: زلام zlaam")
        FWWord("I am a woman — أنا مرا — ana mara;  also أنا ست — ana sitt (polite: lady)")
        FWInfo("mara — f · 2: مرتين martein (rare) · pl: نسوان niswaan")
        FWWord("old (person) — كبير بالعمر — kbiir bil-3umr (m) / kbiire bil-3umr (f);  ختيار — khitiyaar (m) / ختيارة — khitiyaara (f) (an old man / woman)")
        FWWord("old (thing) — قديم — 2adiim (m) / قديمة — 2adiime (f)")
        FWSmall("For people use kbiir (bil-3umr) or khitiyaar; for things use 2adiim. Saying a person is 2adiim sounds like they're an antique!")
        FWWord("young — صغير — zghiir (m) / zghiire (f);  شاب — shabb (a young man) / صبيّة — sabiyye (a young woman)")
        FWWord("tired — تعبان — ta3baan (m) / تعبانة — ta3baane (f)")
        FWWord("Where are you from? — من وين إنت؟ — min wein inta? (m) / min wein inti? (f)")
        FWWord("How old are you? — قديش عمرك؟ — 2addeish 3umrak? (m) / 2addeish 3umrik? (f);  also كم عمرك؟ — kam 3umrak / 3umrik?")

        FWSectionHeader("Work Today")
        FWWord("When did you start working today? — إمتى بلّشت الشغل اليوم؟ — emta ballasht esh-shughl el-yoom? (to m) / إمتى بلّشتِ الشغل اليوم؟ — emta ballashti esh-shughl el-yoom? (to f)")
        FWSmall("Also with a verb: emta ballasht tishtghil? (m) / emta ballashti tishtighli? (f). ballash = to start (no b- on the verb after it).")
        FWExample("ballasht es-saa3a tmaanye — بلّشت الساعة تمانية — I started at eight.")
        FWWord("When did you finish working today? — إمتى خلّصت الشغل اليوم؟ — emta khallast esh-shughl el-yoom? (to m) / إمتى خلّصتِ الشغل اليوم؟ — emta khallasti esh-shughl el-yoom? (to f)")
        FWExample("khallast es-saa3a khamse — خلّصت الساعة خمسة — I finished at five.")
        FWWord("How many hours did you work? — كم ساعة اشتغلت؟ — kam saa3a shtaghalt? (to m) / كم ساعة اشتغلتِ؟ — kam saa3a shtaghalti? (to f)")
        FWExample("shtaghalt tamaan saa3aat — اشتغلت تمان ساعات — I worked eight hours.")
        FWSmall("kam (how many) takes a SINGULAR noun: kam saa3a, kam yoom — unlike Hebrew כמה שעות. 2addeish also works: 2addeish saa3a shtaghalt?")

        FWSectionHeader("How Often")
        FWWord("usually — عادةً — 3aadatan;  بالعادة — bil-3aade")
        FWExample("3aadatan bashrab 2ahwe es-sub7 — عادةً بشرب قهوة الصبح — I usually drink coffee in the morning.")
        FWWord("always — دايماً — daayman;  also عطول — 3a-tuul (all the time)")
        FWExample("daayman mit2akhkhir! — دايماً متأخّر! — (You're) always late! (to m)")
        FWWord("never — أبداً — abadan  (with ma + verb);  عمري ما — 3umri ma… (never in my life)")
        FWExample("ma bashrab abadan — ما بشرب أبداً — I never drink.  ·  3umri ma shuft-o — عمري ما شفته — I've never seen him (in my life).")
        FWSmall("3umri = 'my life / my age', so 3umri ma shuft = 'my life, I didn't see'. For you: 3umrak ma… (m) / 3umrik ma… (f).")
        FWWord("sometimes — أحياناً — a7yaanan;  مرّات — marraat (more everyday)")
        FWExample("marraat baruu7 3al-ba7r — مرّات بروح عالبحر — Sometimes I go to the sea.")
        FWWord("occasionally / from time to time — من وقت لوقت — min wa2t la-wa2t")
        FWWord("every so often / every now and then — كل فترة — kull fatra  (Leb kell fatra);  also: كل فترة وفترة — kull fatra w fatra")
        FWExample("bashuufo kull fatra — بشوفه كل فترة — I see him every so often.")
        FWSmall("fatra (f, pl fatraat) = a period, a while. The word is in the dictionary; the whole phrase is not confirmed by a source.")
        FWWord("rarely — نادراً — naadiran;  everyday: مش كتير — mish ktiir / قليل لما — 2aliil lamma… (it's rare that…)")
        FWExample("2aliil lamma baruu7 3as-siinama — قليل لما بروح عالسينما — I rarely go to the cinema.")
        FWWord("a time / once — مرّة — marra")
        FWSmall("Two r's: marra = once. One r: مرا — mara = a woman.")
        FWWord("twice — مرّتين — marrtein")
        FWWord("times — مرّات — marraat;  three times: تلت مرّات — tlat marraat")
        FWInfo("f · 2: مرّتين marrtein · pl: مرّات marraat")
        FWSmall("You remembered it right: marra (one time) → marrtein (dual, two times) → marraat (plural, 3 to 10 times). From 11 up it's singular again: 3ashar marraat but 11 marra. marraat on its own also means \"sometimes\".")
        FWWord("the first time — أوّل مرّة — awwal marra")
        FWExample("hay awwal marra bzuur libnaan — هاي أوّل مرّة بزور لبنان — This is the first time I'm visiting Lebanon.  ·  awwal marra shuftak — أوّل مرّة شفتك — the first time I saw you")
        FWWord("the last time — آخر مرّة — aakhir marra")
        FWExample("aakhir marra ba2ullak! — آخر مرّة بقلّك! — I'm telling you for the last time!  ·  eemta aakhir marra shuftu? — إيمتى آخر مرّة شفته؟ — When did you last see him?")
        FWWord("this time — هالمرّة — hal-marra;  next time — المرّة الجاي — el-marra ej-jaaye")
        FWExample("hal-marra ana badfa3, w el-marra ej-jaaye inta — هالمرّة أنا بدفع، والمرّة الجاي إنت — This time I'll pay, and next time you.")
        FWWord("once (one day, in the past) — مرّة — marra")
        FWExample("marra ru7t 3a-7alab — مرّة رحت عَ حلب — Once I went to Aleppo.")
        FWWord("at once / all in one go — مرّة وحدة — marra wa7de")
        FWExample("ma ba2dar a3mil kull shi marra wa7de — ما بقدر اعمل كل شي مرّة وحدة — I can't do everything at once.")
        FWWord("at all / completely — بالمرّة — bil-marra  (Leb bel-marra)")
        FWExample("ma b7ibbo bil-marra — ما بحبّه بالمرّة — I don't like it at all.  ·  nsiit bil-marra — نسيت بالمرّة — I completely forgot.")
        FWSmall("With a negative bil-marra = \"at all\"; without one = \"completely\". More in Learning → Negation.")
        FWWord("every time — كل مرّة — kull marra;  not even once — ولا مرّة — wala marra;  several times — كذا مرّة — kaza marra")
        FWExample("kull marra baji, inta mish hon — كل مرّة بجي، إنت مش هون — Every time I come, you're not here.  ·  ma ija wala marra — ما إجا ولا مرّة — He didn't come even once.")
        FWSmall("More marra phrases in Learning → Every, Some, . . .")
        FWWord("once a week — مرّة بالجمعة — marra bil-jum3a;  also: مرّة بالأسبوع — marra bil-usbuu3")
        FWWord("twice a week — مرّتين بالجمعة — marrtein bil-jum3a")
        FWWord("three times a week — تلت مرّات بالجمعة — tlat marraat bil-jum3a")
        FWExample("baruu7 3an-naadi marrtein bil-jum3a — بروح عالنادي مرّتين بالجمعة — I go to the gym twice a week.")
        FWWord("yesterday — مبارح — mbaari7")
        FWWord("tomorrow — بكرا — bukra")
        FWExample("mbaari7 shtaghalt w bukra kamaan — مبارح اشتغلت وبكرا كمان — I worked yesterday and tomorrow too.")

        FWSectionHeader("Depending, Enough, Without, Except")
        FWWord("depending on — حسب — 7asab")
        FWWord("depending on the week and on the mood — حسب الأسبوع وحسب المزاج — 7asab el-usbuu3 w 7asab el-mazaaj")
        FWExample("kam marra bitruu7 3an-naadi? — 7asab el-usbuu3 w 7asab el-mazaaj — How often do you go to the gym? — Depends on the week and on my mood.")
        FWWord("it depends — حسب — 7asab;  also: على حسب — 3ala 7asab")
        FWWord("to depend on / rely on — اعتمد على — i3tamad 3ala  (Leb 3tamad 3a)")
        FWInfo("I depend on — بعتمد على — ba3timid 3ala  (Leb be3temed 3a)  ·  we depend on — منعتمد على — bni3timid 3ala  (Leb mne3temed 3a)")
        FWExample("ba3timid 3aleik — بعتمد عليك — I'm depending on you. (to m; to f: 3aleiki)  ·  fiina ni3timid 3aleih? — فينا نعتمد عليه؟ — Can we rely on him?")
        FWSmall("ne3temed / ni3timid (no b-) = \"we depend\" after another verb: biddna ni3timid. 7asab = \"it depends\" on circumstances; i3tamad 3ala = rely on someone or something. All persons: Examples → More Elaborate Verb Examples.")
        FWWord("enough / that's enough! — بكفّي — bikaffi")
        FWExample("bikaffi, shukran — بكفّي، شكراً — That's enough, thanks.  ·  bikaffi! — بكفّي! — Stop it! / Enough!")
        FWWord("without — بلا — bala (shared Levantine, very Lebanese);  also: بدون — biduun;  من دون — min duun")
        FWExample("2ahwe bala sukkar — قهوة بلا سكر — coffee without sugar")
        FWSmall("biduun and min duun mean the same: b- + duun, min + duun. With endings: biduuni / min duuni (without me), biduunak (you m), biduunik (you f), biduuno (him), biduunha (her). With bala: balaay, balaak, balaaki, balaa, balaaha.")
        FWExample("ma btiTla3 min duun maftaa7 — ما بتطلع من دون مفتاح — You don't go out without a key.")
        FWWord("apart from / except / other than — غير — gheer")
        FWExample("kull shi gheer hek — كل شي غير هيك — anything but that  ·  ma fi 7ada gheeri — ما في حدا غيري — There's no one but me.")
        FWSmall("gheer also means \"different / other\": hada shi gheer = that's something else.")

        FWSectionHeader("I Know, I Remember, I'm Sure")
        FWWord("in my opinion — برأيي — bi-ra2yi  (Leb also b-raayi)")
        FWWord("in your opinion — برأيك — bi-ra2yak (to m) / bi-ra2yik (to f)  (Leb also b-raayak / b-raayik)")
        FWExample("bi-ra2yi, hayy fikra mnii7a — برأيي، هاي فكرة منيحة — In my opinion, this is a good idea.  ·  shu ra2yak? — شو رأيك؟ — What do you think? (to m)")
        FWSmall("ra2i = opinion, so bi-ra2yi = \"in my opinion\" (Hebrew לדעתי). Others: bi-ra2yo (his), bi-ra2yha (her), bi-ra2yna (our). The forms without the 2 are not confirmed by a source.")
        FWWord("I don't know — ما بعرف — ma ba3ref;  also: مش عارف — mish 3aarif (m) / مش عارفة — mish 3aarfe (f)")
        FWWord("I don't remember — مش فاكر — mish faakir (m) / مش فاكرة — mish faakra (f);  also: مش متذكّر — mish mitzakkir (m) / mitzakkra (f)")
        FWWord("I'm not sure — مش متأكد — mish mit2akkid (m) / مش متأكدة — mish mit2akkde (f);  also: مش أكيد — mish akiid (it's not certain)")
        FWExample("ma ba3ref, mish mit2akkid — ما بعرف، مش متأكد — I don't know, I'm not sure. (m)")

        FWSectionHeader("Wanting, Loving, Liking")
        FWWord("I want — بدّي — biddi (more in Courtesy below)")
        FWWord("I love — بحبّ — ba7ibb")
        FWExample("ba7ibb el-ba7r — بحبّ البحر — I love the sea.  ·  ba7ibbak (to m) / ba7ibbik (to f) — I love you.")
        FWWord("I like — بحبّ — ba7ibb (also = like);  عاجبني — 3aajibni (it pleases me)")
        FWExample("el-film 3aajibni — الفيلم عاجبني — I like the movie.  ·  el-blouze 3aajbetni — البلوزة عاجبتني — I like the blouse. (f thing)")
        FWSmall("3aajibni works like Hebrew מוצא חן בעיניי: the thing is the subject. It agrees with the thing: 3aajibni (m), 3aajbetni (f), 3aajbinni (pl).")

        FWSectionHeader("Some- and Every- Words")
        FWWord("someone — حدا — 7ada")
        FWExample("fi 7ada bil-beit? — في حدا بالبيت؟ — Is anyone home?")
        FWWord("everyone / everybody — كل الناس — kull en-naas;  الكل — el-kull;  كل واحد — kull wa7ad (each one)")
        FWWord("everywhere — بكل مكان — b-kull makaan;  also بكل مطرح — b-kull matra7")
        FWWord("somewhere — شي مكان — shi makaan;  شي مطرح — shi matra7  (Palestinian also ishi = something)")
        FWWord("some time — at some point: شي مرّة — shi marra / شي يوم — shi yoom;  a bit of time: شويّة وقت — shwayyet wa2t")
        FWSmall("More (nobody, nothing, nowhere…): Learning The Language → Every, Some, . . .")

        FWSectionHeader("Going")
        FWWord("go home — روح عالبيت — ruu7 3al-beit (to m) / روحي عالبيت — ruu7i 3al-beit (to f)")
        FWExample("ra7 aruu7 3al-beit — رح أروح عالبيت — I'm going (to go) home.")
        FWWord("go outside — اطلع برّا — itla3 barra (to m) / اطلعي برّا — itla3i barra (to f)")
        FWWord("go away — روح من هون — ruu7 min hon (to m) / روحي من هون — ruu7i min hon (to f)")
        FWSmall("Blunt. امشي imshi! (same for m and f) = 'get lost!' — rude, use with care.")

        FWSectionHeader("So, Have To — fa, lezem")
        FWWord("so / then / therefore — ف — fa  (joined to the next word in writing)")
        FWExample("kaan ta3baan, fa naam — كان تعبان، فنام — He was tired, so he slept.")
        FWWord("that's why / therefore — لهيك — la-heek  (very common in speech)")
        FWExample("3endi shughl, la-heek ma fiini ejii — عندي شغل، لهيك ما فيني إجي — I have work, that's why I can't come.")
        FWWord("because — لأنّه — la2inno  (Leb la2enno)")
        FWWord("although / even though — مع إنّه — ma3 inno  (Leb ma3 enno)")
        FWExample("ma ijiit la2inni ta3baan — ما إجيت لأنّي تعبان — I didn't come because I'm tired.  ·  ijiit ma3 inni ta3baan — إجيت مع إنّي تعبان — I came although I'm tired. (m)")
        FWSmall("Yes, they are related: both are a small word + inno (that). la- (for) + inno = because; ma3 (with) + inno = although. The ending says who, and it is the same for both:")
        FWInfo("I — لأنّي / مع إنّي — la2inni / ma3 inni")
        FWInfo("you (m) — لأنّك / مع إنّك — la2innak / ma3 innak  ·  you (f) — la2innik / ma3 innik")
        FWInfo("he — لأنّه / مع إنّه — la2inno / ma3 inno  ·  she — لأنّها / مع إنّها — la2inha / ma3 inha  (Leb la2enna / ma3 enna)")
        FWInfo("we — لأنّا / مع إنّا — la2inna / ma3 inna  ·  you (pl) — لأنّكم / مع إنّكم — la2inkum / ma3 inkum  ·  they — لأنّهم / مع إنّهم — la2inhum / ma3 inhum  (Leb la2ennon / ma3 ennon)")
        FWSmall("Don't confuse it with Lebanese manno (مانّو) = \"he is not\": manno hon = he's not here.")
        FWWord("have to / must — لازم — lezem (Lebanese) / laazim (Palestinian)")
        FWSmall("lezem never changes. The verb after it loses its b- (bruu7 → ruu7). Lebanese first, Palestinian after the slash:")
        FWInfo("I have to go — لازم روح / أروح — lezem rou7 / laazim aruu7")
        FWInfo("you (m) have to go — لازم تروح — lezem trou7 / laazim truu7")
        FWInfo("you (f) have to go — لازم تروحي — lezem trou7e / laazim truu7i")
        FWInfo("he has to go — لازم يروح — lezem yrou7 / laazim yruu7")
        FWInfo("she has to go — لازم تروح — lezem trou7 / laazim truu7")
        FWInfo("we have to go — لازم نروح — lezem nrou7 / laazim nruu7")
        FWInfo("you (pl) have to go — لازم تروحوا — lezem trou7o / laazim truu7u")
        FWInfo("they have to go — لازم يروحوا — lezem yrou7o / laazim yruu7u")
        FWSmall("Negatives: مش لازم تروح — mesh lezem trou7 — you don't have to go;  لازم ما تروح — lezem ma trou7 — you mustn't go.")

        FWSectionHeader("Next / Last")
        FWWord("next week — الأسبوع الجاي — el-usbuu3 ej-jaay;  also الجمعة الجاية — ej-jum3a ej-jaaye")
        FWWord("next year — السنة الجاية — es-sane ej-jaaye")
        FWWord("last week — الأسبوع اللي فات — el-usbuu3 elli faat;  also الأسبوع الماضي — el-usbuu3 el-maadi")
        FWWord("last year — السنة اللي فاتت — es-sane elli faatat;  also السنة الماضية — es-sane el-maadye")
        FWSmall("jaay / jaaye = 'coming' (m / f), elli faat / faatat = 'that passed'. The ending follows the noun: usbuu3 is m, sane is f. jum3a means both 'Friday' and 'week' in spoken Levantine.")

        FWSectionHeader("Meetings")
        FWWord("meeting — اجتماع — ijtimaa3")
        FWInfo("m · 2: اجتماعين ijtimaa3ein · pl: اجتماعات ijtimaa3aat")
        FWWord("I have a meeting next week — عندي اجتماع الأسبوع الجاي — 3indi ijtimaa3 el-usbuu3 ej-jaay")
        FWWord("I had a meeting last year — كان عندي اجتماع السنة اللي فاتت — kaan 3indi ijtimaa3 es-sane elli faatat")
        FWWord("I have a meeting now — عندي اجتماع هلّق — 3indi ijtimaa3 halla2")
        FWWord("I have a meeting in two hours — عندي اجتماع بعد ساعتين — 3indi ijtimaa3 ba3d saa3tein")
        FWSmall("'in two hours' = ba3d saa3tein (lit. 'after two hours'). saa3tein is the dual of saa3a. In 5 minutes = ba3d khams da2aayi2.")

        FWSectionHeader("I Have, I Had, I Used To Have, I Will Have")
        FWWord("I have ___ — عندي ___ — 3indi ___")
        FWExample("3indi sayyaara — عندي سيّارة — I have a car.")
        FWWord("I had ___ — كان عندي ___ — kaan 3indi ___")
        FWExample("kaan 3indi wa2t — كان عندي وقت — I had time.")
        FWWord("I used to have ___ — كان عندي ___ — kaan 3indi ___  (+ زمان zamaan / من زمان min zamaan = 'back then')")
        FWExample("zamaan kaan 3indi kalb — زمان كان عندي كلب — I used to have a dog (back then).")
        FWWord("I will have ___ — رح يكون عندي ___ — ra7 ykuun 3indi ___")
        FWExample("bukra ra7 ykuun 3indi wa2t — بكرا رح يكون عندي وقت — Tomorrow I'll have time.")
        FWSmall("Exactly like Hebrew: יש לי / היה לי / יהיה לי. 'had' and 'used to have' are the same words in both languages (היה לי = kaan 3indi); context or zamaan shows it was a habit.")

        FWSectionHeader("There Is (like Hebrew יש)")
        FWWord("there is / there are — في — fi  (= יש)")
        FWExample("fi 2ahwe? — في قهوة؟ — Is there coffee?  ·  fi naas hon — في ناس هون — There are people here.")
        FWWord("there isn't / there aren't — ما في — ma fi  (= אין;  Palestinian also ما فيش — ma fiish)")
        FWExample("ma fi mushkile — ما في مشكلة — No problem (there's no problem).")
        FWWord("there was — كان في — kaan fi  (= היה / היו)")
        FWWord("there will be — رح يكون في — ra7 ykuun fi  (= יהיה)")
        FWSmall("fi = something exists. For owning use 3indi: 'I have coffee' = 3indi 2ahwe (יש לי), 'there's coffee' = fi 2ahwe (יש קפה).")

        FWSectionHeader("Prices")
        FWWord("What is the price of this? — شو سعر هاد؟ — shu si3r hada? (m thing) / شو سعر هادي؟ — shu si3r hadi? (f thing)")
        FWSmall("si3r hada is a construct (iDaafa): si3r 'price' + hada 'this' = 'the price of this'. si3r takes no el- — it's already definite through what follows (like Hebrew smichut). hada / hadi = this;  hadaak / hadiik = that.")
        FWWord("What's the price? — شو السعر؟ — shu es-si3r?")
        FWWord("What's its price? — شو سعره؟ — shu si3ro? (m) / شو سعرها؟ — shu si3rha? (f);  Lebanese style: shu si3ra? (f)")
        FWSmall("Why no el- in si3ro / si3rha / si3ra? The ending -o / -ha / -a ('its') already makes the noun definite, and Arabic never puts el- together with a possessive ending (es-si3ra is wrong). Same as Hebrew: מחירו / מחירה, never המחירו. Use el- only when there's no ending: shu es-si3r? = 'what's the price?'")
        FWWord("How much does it cost? — قديش بكلّف؟ — 2addeish bikallif? (m) / قديش بتكلّف؟ — 2addeish bitkallif? (f)")
        FWWord("How much is it? — قديش حقّه؟ — 2addeish 7a22o? (m) / قديش حقّها؟ — 2addeish 7a22ha? (f);  also قديش سعره؟ — 2addeish si3ro? / si3rha?")
        FWWord("How much is it? (Lebanese) — قدّيه حقّه؟ — 2addeh 7a22o? (m) / قدّيه حقّها؟ — 2addeh 7a22a? (f)")
        FWSmall("Here m / f refer to the THING you're asking about (el-ktaab is m, el-blouze is f), not to the person you're talking to. 2addeish 7a22o is the most common way at the market in Palestine, Syria and Lebanon. 2addeh (often written 'adde' / 'addeh') is the Lebanese short form of 2addeish. Lebanese also tends to drop the h of -ha ('her / its'), so 7a22a = 7a22ha and si3ra = si3rha.")

        FWWord("The price is 300 dollars per night — السعر تلت مية دولار بالليلة — es-si3r tlat miit dollaar bil-leile")
        FWSmall("tlat miyye (300) becomes tlat miit before a noun. \"per night / per month\" = bi- + el-: bil-leile, bish-shahr.")

        FWWord("money — مصاري — maSaari  (the everyday word everywhere in the Levant;  formal: فلوس — fluus / مال — maal)")
        FWInfo("pl. in form, used as plural: el-maSaari mish ma3i — the money isn't on me")
        FWExample("ma3ak maSaari? — معك مصاري؟ — Do you have money on you? (to m)  ·  ma 3indi maSaari — ما عندي مصاري — I don't have money.")
        FWWord("small change / coins — فراطة — fraaTa")
        FWInfo("f · uncountable")
        FWExample("ma3ak fraaTa? — معك فراطة؟ — Do you have small change? (to m)  ·  ma ma3i fraaTa — ما معي فراطة — I don't have change.")
        FWExample("fiik tfikkli miit dollaar? — فيك تفكّلي مية دولار؟ — Can you break a hundred dollars for me? (fakk = to break a note into change)")
        FWSmall("fraaTa is small, loose change (coins, small notes). The change you get back after paying is el-baa2i: khalli el-baa2i — keep the change. More in Simple Dictionary → Money.")

        FWSectionHeader("Greetings")
        FWWord("hi / hello — مرحبا — marhaba;  أهلا — ahlan;  هلا — hala  (Lebanese also hai)")
        FWExample("reply to marhaba: marhabtein — مرحبتين (lit. 'two hellos');  reply to ahlan: ahlein — أهلين")
        FWWord("good morning — صباح الخير — sabaa7 el-kheir")
        FWWord("    reply: صباح النور — sabaa7 en-nuur  (lit. 'morning of light')")
        FWWord("good evening — مسا الخير — masa el-kheir")
        FWWord("    reply: مسا النور — masa en-nuur  (lit. 'evening of light')")
        FWNote("You remembered these correctly! Greetings in Arabic work as call and response: the first person says … el-kheir (… of goodness) and the other answers … en-nuur (… of light). In Arabizi: sabaa7 el-kheir / sabaa7 en-nuur, masa el-kheir / masa en-nuur. Many people also reply sabaa7 el-kheir back, or add fancier replies like sabaa7 el-ward (morning of roses).")
        FWWord("good day / have a nice day — نهارك سعيد — nhaarak sa3iid (to m) / nhaarik sa3iid (to f)")
        FWWord("    reply: نهارك سعيد ومبارك — nhaarak sa3iid w-mbaarak (to m) / nhaarik sa3iid w-mbaarak (to f)")
        FWWord("How are you? — كيفك؟ — kiifak? (m) / kiifik? (f) / kiifkom? (pl);  also كيف حالك؟ — kiif 7aalak / 7aalik?;  Jordanian/Syrian also شلونك؟ — shloonak / shloonik?")

        FWSectionHeader("How Are You? — Answers")
        FWWord("I'm well — منيح — mnii7 (m) / منيحة — mnii7a (f);  الحمدلله — el-7amdilla (thank God)")
        FWExample("mnii7, el-7amdilla, w-inta? — منيح، الحمدلله، وإنت؟ — Good, thank God, and you?")
        FWWord("I'm super / great — ممتاز — mumtaaz (m) / ممتازة — mumtaaze (f);  عالآخر — 3al-2aakhir (lit. 'to the max', both)")
        FWWord("Not so good — مش كتير منيح — mish ktiir mnii7 (m) / mish ktiir mnii7a (f);  نصّ نصّ — nuss nuss (so-so, both)")
        FWWord("Thanks for asking — تسلم عالسؤال — tislam 3as-su2aal (to m) / تسلمي عالسؤال — tislami 3as-su2aal (to f);  also الله يسلّمك — allah ysallmak (m) / ysallmik (f)")

        FWSectionHeader("Courtesy")
        FWWord("thank you — شكراً — shukran;  يسلمو — yislamu (very common, warm);  Lebanese also ميرسي — merci")
        FWExample("reply: 3afwan — عفواً — You're welcome.")
        FWWord("please — من فضلك — min fadlak (to m) / min fadlik (to f);  لو سمحت — law sama7t (to m) / law sama7ti (to f)")
        FWWord("What do you want? — **شو بدّك؟** — **shu biddak?** (to m) / **shu biddik?** (to f);  Palestinian also **eish biddak?**")
        FWWord("I want ___ — بدّي ___ — biddi ___  (same for a man and a woman)")
        FWExample("biddi 2ahwe, min fadlak — بدّي قهوة، من فضلك — I want a coffee, please.")
        FWExample("biddi aruu7 3al-beit — بدّي أروح عالبيت — I want to go home.")
        FWWord("Can I help you? — بقدر أساعدك؟ — ba2dar asaa3dak? (to m) / asaa3dik? (to f);  Lebanese/Syrian: فيني ساعدك؟ — fiini saa3dak?")
        FWWord("excuse me — لو سمحت — law sama7t (to m) / law sama7ti (to f);  عن إذنك — 3an iznak / 3an iznik (excuse me, I'm passing / leaving);  Lebanese also: pardon")
        FWWord("sorry — آسف — aasif (m speaker) / آسفة — aasfe (f speaker);  Lebanese also: sorry")
        FWWord("never mind / it's OK / sorry — معلش — ma3leesh")
        FWSmall("ma3leesh has three uses: (1) never mind / it's fine: ma3leesh, ma fi mushkile. (2) a light \"sorry\" for something small: ma3leesh, ta2akhkhart. (3) \"would you mind\": ma3leesh tsakkir esh-shubbaak? = would you mind closing the window?")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun FWSectionHeader(text: String) {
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
private fun FWWord(text: String) {
    Text(
        text = richText(boldEnglishHead(boldHeadwordLine(text))),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
    )
}

@Composable
private fun FWInfo(text: String) {
    Text(
        text = fixArabizi("    $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun FWExample(text: String) {
    Text(
        text = fixArabizi("    e.g. $text"),
        style = MaterialTheme.typography.bodyMedium,
        fontStyle = FontStyle.Italic,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun FWSmall(text: String) {
    Text(
        text = fixArabizi("    $text"),
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun FWNote(text: String) {
    Spacer(modifier = Modifier.height(8.dp))
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Text(
            text = fixArabizi(text),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(12.dp)
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}
