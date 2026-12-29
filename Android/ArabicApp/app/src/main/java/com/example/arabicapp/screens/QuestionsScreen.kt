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
fun QuestionsScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        QSectionHeader("How Questions Work in Palestinian and Levantine Arabic")
        QBodyText("Palestinian Arabic (and Levantine Arabic in general) forms questions in two main ways:")
        Spacer(modifier = Modifier.height(4.dp))
        QBodyText("1. Yes/No questions — same word order as a statement, but with a rising intonation at the end.")
        QBodyText("   • btishrab 2ahwe? — بتشرب قهوة؟ — Do you drink coffee?")
        QBodyText("   • huwwe hoon? — هو هون؟ — Is he here?")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("2. Wh-questions — use a question word (see below). The question word usually comes at the beginning of the sentence.")
        QBodyText("   • __shu__ biddak? — __شو__ بدّك؟ — What do you want?")
        QBodyText("   • __wein__ raa7? — __وين__ راح؟ — Where did he go?")
        QNote("Answering tip: in an answer you normally just replace the question word with the information and keep the rest of the sentence — or drop everything and give only the new information, exactly like in English.\n• __wein__ raa7? → raa7 3al-beit. / 3al-beit. — Where did he go? → He went home. / Home.")

        QSectionHeader("Yes / No Questions — Sample Answers")
        QBodyText("btishrab 2ahwe? — بتشرب قهوة؟ — Do you drink coffee?")
        QAnswer("ah, bashrab — آه، بشرب — Yes, I drink (it).")
        QAnswer("la2, ma bashrab 2ahwe — لا، ما بشرب قهوة — No, I don't drink coffee.")
        QAnswer("ah, akiid! — آه، أكيد! — Yes, sure!")
        QBodyText("huwwe hoon? — هو هون؟ — Is he here?")
        QAnswer("ah, hoon — آه، هون — Yes, (he's) here.")
        QAnswer("la2, mish hoon — لا، مش هون — No, he isn't here.")
        QNote("Answer yes/no by repeating the verb or word from the question: ah + the same verb, or la2 + the negated verb (ma…  for verbs, mish for everything else). Just ah / la2 alone is fine too, but repeating the verb sounds more natural.")

        QSectionHeader("What — شو / إيش (shu / eish)")
        QBodyText("**شو — shu** — What (the most common Palestinian and Levantine form)")
        QBodyText("**إيش — eish** — What (also common in Palestinian and Jordanian Arabic; in Lebanon and Syria shu dominates)")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __shu__ ismak? / __shu__ ismik? — __شو__ اسمك؟ — What is your name? (m / f)")
        QBodyText("• __shu__ fi? — __شو__ في؟ — What is there? / What's going on?")
        QBodyText("• __shu__ biddak tishrab? — __شو__ بدّك تشرب؟ — What do you want to drink?")
        QBodyText("• __eish__ bitsawwi? — __إيش__ بتسوّي؟ — What are you doing?")
        QSubHeader("Sample answers")
        QAnswer("__shu__ ismak? → ismi Ahmad — اسمي أحمد — My name is Ahmad.")
        QAnswer("__shu__ fi? → wala shi — ولا شي — Nothing.  /  fi 3aj2a — في عجقة — There's traffic.")
        QAnswer("__shu__ biddak tishrab? → biddi 2ahwe, min fadlak — بدّي قهوة، من فضلك — I want coffee, please.")
        QAnswer("__eish__ bitsawwi? → bashtghil — بشتغل — I'm working.")
        QNote("Answer a 'what' question with a noun (ismi…, 2ahwe) or a verb in the present (bashtghil). wala shi (nothing) is the most common short answer.")

        QSectionHeader("When — إيمتى (emta)")
        QBodyText("**إيمتى — emta** — When  (same across Levantine Arabic; Lebanese/Syrian also aymta / 2eemta)")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __emta__ btiiji? — __إيمتى__ بتيجي؟ — When are you coming?")
        QBodyText("• __emta__ el-akel? — __إيمتى__ الأكل؟ — When is the food?")
        QBodyText("• __emta__ tla3tu? — __إيمتى__ طلعتو؟ — When did you (pl.) leave?")
        QSubHeader("Sample answers")
        QAnswer("bukra — بكرا — Tomorrow.")
        QAnswer("ba3d saa3a — بعد ساعة — In an hour (lit. after an hour).")
        QAnswer("es-saa3a tamaanye — الساعة تمانية — At eight o'clock.")
        QAnswer("tla3na mbaari7 — طلعنا مبارح — We left yesterday.")
        QAnswer("ma ba3rif lissa — ما بعرف لسّا — I don't know yet.")
        QNote("For time answers use a time word (bukra, mbaari7, hala2), ba3d + amount (ba3d saa3a = in an hour), 2abl + amount (2abl yoomein = two days ago) or es-saa3a + number for clock time.")

        QSectionHeader("Since When / Until When")
        QBodyText("**من إيمتى؟ — min emta?** — Since when?")
        QBodyText("**لإيمتى؟ — la-emta?** — Until when?  (Lebanese/Syrian also la-2eemta / la-aymta;  la-7add emta? is also heard)")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __min emta__ saakin hoon? — __من إيمتى__ ساكن هون؟ — Since when have you lived here?")
        QBodyText("• __min emta__ btishtghil hoon? — __من إيمتى__ بتشتغل هون؟ — Since when have you been working here?")
        QBodyText("• __la-emta__ ra7 tu23od? — __لإيمتى__ رح تقعد؟ — Until when will you stay?")
        QBodyText("• __la-emta__ el-ma7al faate7? — __لإيمتى__ المحل فاتح؟ — Until when is the shop open?")
        QSubHeader("Sample answers")
        QAnswer("min 2010 — من ٢٠١٠ — Since 2010.  (min + time)")
        QAnswer("min lamma tkharrajt — من لمّا تخرّجت — Since I graduated.  (min lamma + sentence)")
        QAnswer("la-bukra — لبكرا — Until tomorrow.  (la + time)")
        QAnswer("la-7add es-saa3a 3ashra — لحدّ الساعة عشرة — Until ten o'clock.")
        QAnswer("7atta yikhlas esh-shughl — حتى يخلص الشغل — Until the work is finished.  (7atta + sentence)")
        QBodyText("Related — 'how long have you been…?':")
        QBodyText("• __2addeish__ sar-lak hoon? — __قديش__ صارلك هون؟ — How long have you been here? (m)  ·  sar-lik (f)")
        QAnswer("sar-li sane — صارلي سنة — I've been (here) a year.")
        QAnswer("sar-li shahrein bat3allam 3arabi — صارلي شهرين بتعلّم عربي — I've been learning Arabic for two months.")
        QNote("sar-li / sar-lak / sar-lik / sar-lo / sar-la (lit. 'it has become to me…') is the everyday Levantine way to say 'for (a period) up to now'. It's used in Palestine, Jordan, Syria and Lebanon alike.")

        QSectionHeader("Where — وين (wein)")
        QBodyText("**وين — wein** — Where")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __wein__ el-beit? — __وين__ البيت؟ — Where is the house?")
        QBodyText("• __wein__ raa7? — __وين__ راح؟ — Where did he go?")
        QBodyText("• __wein__ btishtghil? — __وين__ بتشتغل؟ — Where do you work?")
        QSubHeader("Sample answers")
        QAnswer("hoon — هون — Here.  /  hunaak — هناك — There.")
        QAnswer("el-beit janb el-jaame3 — البيت جنب الجامع — The house is next to the mosque.")
        QAnswer("bashtghil b-7eifa — بشتغل بحيفا — I work in Haifa.")
        QNote("For place answers use a place word (hoon, hunaak, barra, jawwa) or a preposition + place: fi / b- (in), janb (next to), 2ariib min (near), wara (behind), 2uddaam (in front of).")

        QSectionHeader("From Where — من وين (min wein)")
        QBodyText("**من وين — min wein** — From where / Where from")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __min wein__ inta? / __min wein__ inti? — __من وين__ إنت؟ — Where are you from? (m / f)")
        QBodyText("• __min wein__ jiitu? — __من وين__ جيتو؟ — Where did you (pl.) come from?")
        QBodyText("• __min wein__ hiyye? — __من وين__ هي؟ — Where is she from?")
        QSubHeader("Sample answers")
        QAnswer("ana min Yaafa — أنا من يافا — I'm from Jaffa.")
        QAnswer("hiyye min Lubnaan — هي من لبنان — She's from Lebanon.")
        QAnswer("jiina min es-soo2 — جينا من السوق — We came from the market.")

        QSectionHeader("To Where — على وين / وين رايح (3ala wein / wein raaye7)")
        QBodyText("**على وين — 3ala wein** — To where (direction)")
        QBodyText("**وين رايح — wein raaye7 / raay7a** — Where are you going? (m / f)")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __3ala wein__ raa7? — __على وين__ راح؟ — Where did he go (to)?")
        QBodyText("• __wein__ raaye7? — __وين__ رايح؟ — Where are you going?")
        QBodyText("• __3ala wein__ el-baas? — __على وين__ الباص؟ — Where does the bus go?")
        QSubHeader("Sample answers")
        QAnswer("3al-beit — عالبيت — Home.")
        QAnswer("raaye7 3ash-shughl — رايح عالشغل — I'm going to work.")
        QAnswer("el-baas 3ala el-ma7atta el-markaziyye — الباص على المحطة المركزية — The bus goes to the central station.")

        QSectionHeader("Which — أيّ (ayy)")
        QBodyText("**أيّ — ayy** — Which  (Lebanese/Syrian also **anu / ani — أنو / أني**, m / f)")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __ayy__ beit? — __أيّ__ بيت؟ — Which house?")
        QBodyText("• __ayy__ yoom? — __أيّ__ يوم؟ — Which day?")
        QBodyText("• __ayy__ wa7ad biddak? — __أيّ__ واحد بدّك؟ — Which one do you want?")
        Spacer(modifier = Modifier.height(4.dp))
        QBodyText("أيّ does not change for gender — it is used with both masculine and feminine nouns.")
        Spacer(modifier = Modifier.height(4.dp))
        QBodyText("**أيّا — ayya / 2ayya** — Which  (the same word as ayy with an -a added; very common in Lebanese and Syrian, before a noun)")
        QBodyText("• __ayya__ saa3a? (Leb __ayya__ se3a?) — __أيّا__ ساعة؟ — What time? / At what time?")
        QBodyText("• __ayya__ wa7ad? — __أيّا__ واحد؟ — Which one?")
        QBodyText("• __ayya__ maT3am ru7to? — __أيّا__ مطعم رحتوا؟ — Which restaurant did you (pl) go to?")
        QBodyText("ayy and ayya mean the same and are interchangeable: ayy noo3 = ayya noo3 (what kind). Palestinian leans to ayy, Lebanese to ayya or anu / ani.")
        QSubHeader("Sample answers")
        QAnswer("el-beit el-abyad — البيت الأبيض — The white house.")
        QAnswer("yoom el-khamiis — يوم الخميس — Thursday.")
        QAnswer("hada — هاد — This one (m).  /  hadi — هادي — This one (f).  /  el-kbiir — الكبير — The big one.")
        QSubHeader("What kind of …? — ayy noo3 / shu noo3")
        QBodyText("**نوع — noo3** — kind, type (pl أنواع anwaa3)")
        QBodyText("• __ayy noo3__ akl? — __أيّ نوع__ أكل؟ — What kind of food?  (Leb ayya noo3; correct and understood)")
        QBodyText("• __ayy noo3__ musii2a? — __أيّ نوع__ موسيقى؟ — What kind of music?")
        QBodyText("• __shu noo3__ el-akl elli bt7ibbo? — __شو نوع__ الأكل اللي بتحبّه؟ — What kind of food do you like?  (most natural in conversation)")
        QBodyText("• __shu noo3__ el-musii2a elli bt7ibbha? — __شو نوع__ الموسيقى اللي بتحبّها؟ — What kind of music do you like?  (musii2a is feminine → -ha)")
        QBodyText("• Short and casual: __shu__ bt7ibb akl? / __shu__ bt7ibb tisma3? — What food do you like? / What do you like to listen to?")
        QNote("Your \"aya nou3 akel / aya nou3 musi2a\" works. In a full sentence, people usually say shu noo3 … elli … (what kind of … that …).")
        QAnswer("b7ibb el-akl el-iTaali — بحبّ الأكل الإيطالي — I like Italian food.")
        QAnswer("b7ibb kull el-anwaa3, bass aktar ishi er-rok — بحبّ كل الأنواع، بس أكتر شي الروك — I like all kinds, but rock the most.")

        QSectionHeader("shi — \"any / by any chance\" in Questions")
        QBodyText("**شي — shi** (Pal also **إشي — ishi**) means \"something / some / any\". Put into a question it makes it softer and more open — like English \"any…?\", \"…by any chance?\" or \"ever?\". It doesn't change the word order; the question is still made by the rising tone.")
        Spacer(modifier = Modifier.height(4.dp))
        QBodyText("• **بدّك شي؟ — biddak shi? — Do you need anything?** (to m; f: biddik shi?) — the classic line at the end of a phone call or a visit")
        QBodyText("• **في شي؟ — fi shi? — Is something wrong? / Is anything up?**")
        QBodyText("• **عندك شي فراطة؟ — 3indak shi fraaTa? — Do you happen to have (any) change?**")
        QBodyText("• **في شي صيدلية هون؟ — fi shi Saydaliyye hon? — Is there a pharmacy (any pharmacy) around here?**")
        QBodyText("• **شي مرّة رحت عبيروت؟ — shi marra ruu7t 3a-beirut? — Have you ever been to Beirut?** (Leb: shi marra re7et…?)")
        QBodyText("• **بدّك شي تاني؟ / بعد شي؟ — biddak shi taani? / ba3d shi? — Anything else?**")
        QSubHeader("Sample answers")
        QAnswer("la2, sallamtak / tislam — لأ، سلامتك / تسلم — No, thanks (lit. \"your safety\" / \"be safe\").")
        QAnswer("la2, ma fi shi — لأ، ما في شي — No, nothing's wrong.")
        QAnswer("ah, marra wa7de — آه، مرّة وحدة — Yes, once.  /  la2, wala marra — لأ، ولا مرّة — No, never (not once).")
        QNote("What sources confirm is shi = \"any / some / ever\" (above). I couldn't find a source for shi as a separate emphasis word added to any question. If your teacher used it another way (e.g. at the end: \"…shi?\"), write down her exact sentence and we'll add it.")

        QSectionHeader("Have You Ever…? — عمرك (3umrak) / شي مرّة (shi marra)")
        QBodyText("• **عمرك شربت كولا؟ — 3umrak sharibt kola? — Have you ever drunk cola?** (to m)  ·  to f: **عمرك شربتي كولا؟ — 3umrik sharibti kola?**  ·  to a group: **3umurkon sharibtu kola?**")
        QBodyText("How it works: عمر 3umr = life / age (as in 3umri 3ishriin sane — I'm twenty). 3umr + a pronoun ending + a past verb = \"(in) your life, did you…?\" — just like Hebrew \"אי פעם\". Very common all over the Levant. Both parts change for the person you ask: 3umrak sharibt (m), 3umrik sharibti (f).")
        Spacer(modifier = Modifier.height(4.dp))
        QBodyText("• **شي مرّة شربت كولا؟ — shi marra sharibt kola? — Have you ever drunk cola?** (lit. \"some time, did you drink…\"; Leb: shi marra sharbet kola?) — shi marra itself never changes; only the verb does (to f: shi marra sharibti…?).")
        QNote("What about bil-marra (بالمرّة)? It IS Levantine, but it means \"never / not at all\" with a negative — ma sharibt kola bil-marra = I've never drunk cola, not at all — and \"totally\" without one (Wiktionary, South Levantine; see Learning → Negation). As \"ever?\" in a question it isn't the usual way — it would sound like \"…at all?\". Most likely ChatGPT mixed it up with shi marra. Use 3umrak or shi marra to ask, and keep bil-marra for the negative answer.")
        QSubHeader("Sample answers")
        QAnswer("ah, marra — آه، مرّة — Yes, once.  /  ah, kaza marra — آه، كذا مرّة — Yes, several times.")
        QAnswer("la2, 3umri ma sharibt kola — لأ، عمري ما شربت كولا — No, I've never drunk cola. (Pal also ma sharibtish)")
        QAnswer("la2, wala marra — لأ، ولا مرّة — No, not once.")
        QAnswer("la2, ma sharibt bil-marra — لأ، ما شربت بالمرّة — No, never, not at all. (this is where bil-marra fits)")

        QSectionHeader("Who — مين (miin)")
        QBodyText("**مين — miin** — Who")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __miin__ huwwe? — __مين__ هو؟ — Who is he?")
        QBodyText("• __miin__ 3amal hada? — __مين__ عمل هاد؟ — Who did this?")
        QBodyText("• __miin__ biddak tshuuf? — __مين__ بدّك تشوف؟ — Who do you want to see?")
        Spacer(modifier = Modifier.height(4.dp))
        QBodyText("Note: مين (miin, who) and من (min, from) are written differently and the vowel of miin is longer. Context makes the meaning clear.")
        QSubHeader("Sample answers")
        QAnswer("huwwe akhuuy — هو أخوي — He's my brother.")
        QAnswer("ana! — أنا! — Me!  /  ma 7ada — ما حدا — Nobody.")
        QAnswer("biddi ashuuf el-mudiir — بدّي أشوف المدير — I want to see the manager.")

        QSectionHeader("How — كيف (kiif)")
        QBodyText("**كيف — kiif** — How  (Jordanian/Syrian/Iraqi-influenced also **shloon — شلون**)")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __kiif__ 7aalak? — __كيف__ حالك؟ — How are you? (m)")
        QBodyText("• __kiif__ 7aalik? — __كيف__ حالك؟ — How are you? (f)")
        QBodyText("• __kiif__ ba3mal hada? — __كيف__ بعمل هاد؟ — How do I do this?")
        QBodyText("• __kiif__ wsiltu? — __كيف__ وصلتو؟ — How did you (pl.) get here?")
        QSubHeader("Sample answers")
        QAnswer("__kiif__ 7aalak? → mnii7, el-7amdilla — منيح، الحمدلله — Good, thank God.  (f: mnii7a)")
        QAnswer("__kiif__ ba3mal hada? → hek — هيك — Like this.")
        QAnswer("__kiif__ wsiltu? → wsilna bil-baas — وصلنا بالباص — We came by bus.")
        QNote("For 'how' use hek (like this), b- + means (bil-baas = by bus, bis-sayyara = by car), or an adverb (bisur3a = quickly, shwayy shwayy = slowly).")

        QSectionHeader("Why — ليش (leish)")
        QBodyText("**ليش — leish** — Why")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __leish__ ma jiit? — __ليش__ ما جيت؟ — Why didn't you come?")
        QBodyText("• __leish__ biddak truu7? — __ليش__ بدّك تروح؟ — Why do you want to go?")
        QBodyText("• __leish__? — __ليش__؟ — Why? (on its own)")
        QSubHeader("Sample answers")
        QAnswer("la2inno kunt mariid — لأنّه كنت مريض — Because I was sick.  (la2inno + sentence)")
        QAnswer("3ashaan esh-shughl — عشان الشغل — Because of work.  (3ashaan + noun)")
        QAnswer("biddi aruu7 3ashaan ashuuf ahli — بدّي أروح عشان أشوف أهلي — I want to go to see my family.  (3ashaan + verb = in order to)")
        QAnswer("hek! — هيك! — Just because!")
        QNote("Two ways to say because: la2inno (لأنّه) and 3ashaan / 3ashen (عشان; Syrian minshaan). Both can take a full sentence. 3ashaan can also take a noun (because of) or a verb (in order to); la2inno is the more neutral, explicit 'because'.")
        QAnswer("3ashaan banaati ma bi7ibbu el-maTaa3im — عشان بناتي ما بحبّوا المطاعم — Because my daughters don't like restaurants.  (Leb: 3ashen banaate ma bi7ebbo l-maTaa3im)")
        QAnswer("la2inno banaati ma bi7ibbu el-maTaa3im — لأنّه بناتي ما بحبّوا المطاعم — the same with la2inno — both are correct.")
        QNote("Your sentence \"3ashen banete ma be7ebo ilmata3em\" is correct: banaat = daughters/girls, banaati = my daughters; ma bi7ibbu = they don't like (they-form ends in -u / Leb -o); maTaa3im = restaurants (pl of maT3am).")
        QSubHeader("la2inno vs 3ashaan — Which One Takes the Person?")
        QBodyText("Yes, both mean because. la2inno (لأنّه) is really la2inn- + -o (\"because he / it\"), and in everyday speech that -o form is used as the general \"because\" for everybody. But la2inn- can also take the person ending, like MSA li2anni / li2annahu:")
        QBodyText("• la2inni ta3baan — لأنّي تعبان — because I'm tired")
        QBodyText("• la2innak (m) / la2innik (f) mish hoon — لأنّك مش هون — because you're not here")
        QBodyText("• la2inno ta3baan — لأنّه تعبان — because he's tired  (also the general \"because\")")
        QBodyText("• la2inha ta3baane — لأنّها تعبانة — because she's tired")
        QBodyText("• la2inna ta3baaniin — لأنّنا تعبانين — because we're tired")
        QBodyText("• la2innkon ta3baaniin — لأنّكم تعبانين — because you (pl) are tired")
        QBodyText("• la2innhon ta3baaniin — لأنّهم تعبانين — because they're tired")
        QBodyText("3ashaan (عشان; Leb 3ashen, Syr minshaan / mishaan) does NOT need a person ending to mean because: 3ashaan ana ta3baan / 3ashaan ta3baan. With an ending it means \"for (someone's) sake / for you\":")
        QBodyText("• 3amalt hek 3ashaanak — عملت هيك عشانك — I did it for you (m)  (to f: 3ashaanik)")
        QBodyText("• 3ashaani — عشاني — for me / for my sake  ·  3ashaano — عشانه — for him")
        QNote("Summary: la2inno = because (a reason), can take -i / -ak / -ik / -o / -ha / -na / -kon / -hon. 3ashaan = because, because of + noun, so that + verb (no b-: 3ashaan ashuuf), and with an ending \"for the sake of\". In the \"because\" meaning they are usually interchangeable.")

        QSectionHeader("How Much / How Many — قديش / كم (2addeish / kam)")
        QBodyText("**قديش — 2addeish** — How much / How many (Palestinian and Levantine colloquial)")
        QBodyText("**قدّيه — 2addeh** — Lebanese short form of 2addeish (__2addeh__ 7a22o? — how much is it? · __2addeh__ betriid? — how much do you want? (to a taxi driver))")
        QBodyText("**كم — kam** — How many (more formal, also used in colloquial, usually before a noun)")
        Spacer(modifier = Modifier.height(8.dp))
        QBodyText("Examples:")
        QBodyText("• __2addeish__ el-7saab? — __قديش__ الحساب؟ — How much is the bill?")
        QBodyText("• __2addeish__ es-saa3a? — __قديش__ الساعة؟ — What time is it?")
        QBodyText("• __kam__ walad 3indak? — __كم__ ولد عندك؟ — How many children do you have?")
        QBodyText("• __2addeish__ 3umrak? / 3umrik? — __قديش__ عمرك؟ — How old are you? (m / f)")
        QBodyText("• __2addeh__ 7a22a? / __shu__ si3ra? — __قدّيه__ حقّا؟ / __شو__ سعرا؟ — How much is it? / What's its price? (Lebanese, f item; = 2addeish 7a22ha? / shu si3rha?)")
        QSubHeader("Sample answers")
        QAnswer("khamsiin shekel — خمسين شيكل — Fifty shekels.")
        QAnswer("es-saa3a tlaate w-nuss — الساعة تلاتة ونص — It's half past three.")
        QAnswer("3indi tlat wlaad — عندي تلت ولاد — I have three children.")
        QAnswer("3umri 3ishriin sane — عمري عشرين سنة — I'm twenty years old.")
        QNote("Numbers 3–10 take a plural noun (tlat wlaad), 11 and up take a singular noun (3ishriin sane). For age always use 3umri (lit. 'my age') + number + sane.")

        QSectionHeader("Answering: Key Words and Phrases")
        QWord("question — سؤال — su2aal  (pl. as2ile — أسئلة)")
        QWord("answer — جواب — jawaab  (pl. ajwibe — أجوبة);  also: ردّ — radd (reply)")
        QExample("3indi su2aal — عندي سؤال — I have a question.")
        QExample("__shu__ el-jawaab? — __شو__ الجواب؟ — What's the answer?")

        QSubHeader("Yes, Correct, Sure")
        QWord("yes — آه — ah;  أيوه — aywa;  نعم — na3am (formal / polite)")
        QWord("correct — صحّ — sa77;  مزبوط — mazbuut (Lebanese/Syrian also very common)")
        QExample("sa77, hada el-jawaab — صحّ، هاد الجواب — Correct, that's the answer.")
        QWord("correct / true — صحيح — Sa7ii7 (m) / صحيحة — Sa7ii7a (f)")
        QExample("Sa7ii7, ma3ak 7a22 — صحيح، معك حق — True, you're right. (to m)")
        QExample("el-jawaab Sa7ii7 — الجواب صحيح — The answer is correct.")
        QNote("Sa77 (sa77 above, with the emphatic S) and Sa7ii7 share one root. Sa77 is short, everyday and never changes, and it also works as a question: Sa77? = right? Sa7ii7 is a full adjective, a little more formal, and changes for gender.")
        QWord("sure / of course — أكيد — akiid;  طبعاً — tab3an")
        QExample("ah, akiid! — آه، أكيد! — Yes, sure!")

        QSubHeader("Reacting: Excellent, Nice, Good")
        QWord("excellent! — ممتاز — mumtaaz (m) / ممتازة — mumtaaze (f)")
        QWord("nice! / lovely! — حلو — 7ilu (Leb 7elo) (m) / حلوة — 7ilwe (Leb 7elwe) (f)")
        QWord("good — منيح — mnii7 (m) / منيحة — mnii7a (f)")
        QExample("mumtaaz! jawaabak Sa7ii7 — ممتاز! جوابك صحيح — Excellent! Your answer is correct. (to m)")
        QExample("khallaSt? 7ilu! — خلّصت؟ حلو! — You finished? Nice! (to m)")
        QNote("These don't mean \"yes\"; they are how you react to an answer or to news. Alone, use the masculine form (mumtaaz! 7ilu!). About a feminine thing they change: fikra mumtaaze (an excellent idea), fikra 7ilwe (a nice idea). 7ilu literally means \"sweet\".")

        QSubHeader("No + Negating the Sentence")
        QWord("no — لا — la2  (Lebanese/Syrian also la)")
        QExample("la2, ana mish juu3aan — لا، أنا مش جوعان — No, I'm not hungry. (m)")
        QExample("la2, ana mish juu3aane — لا، أنا مش جوعانة — No, I'm not hungry. (f)")
        QExample("la2, ma bashrab 2ahwe — لا، ما بشرب قهوة — No, I don't drink coffee.")
        QExample("la2, ma ruu7t — لا، ما رحت — No, I didn't go.")
        QNote("After la2 repeat the sentence in the negative:\n• mish (Lebanese also mush) — before adjectives, nouns, places and 'ra7' future: mish ta3baan, mish hoon, mish ra7 aruu7.\n• ma — before verbs (present and past): ma bashrab, ma ruu7t. In Palestinian speech -sh is often added to the verb: ma bashrabish, ma ruu7tish.")

        QSubHeader("Maybe, Probably")
        QWord("maybe — يمكن — yimkin;  ممكن — mumkin")
        QExample("yimkin aaji bukra — يمكن آجي بكرا — Maybe I'll come tomorrow.")
        QWord("probably — عالأغلب — 3al-aghlab;  غالباً — ghaaliban")
        QExample("3al-aghlab ah — عالأغلب آه — Probably (yes).")
        QWord("probably not — عالأغلب لا — 3al-aghlab la2;  ما بظنّ — ma bzunn (I don't think so)")
        QExample("3al-aghlab la2, 3indi shughl — عالأغلب لا، عندي شغل — Probably not, I have work.")

        QSubHeader("Not Knowing, Not Understanding, Not Sure")
        QWord("I don't know — ما بعرف — ma ba3rif;  مش عارف / مش عارفة — mish 3aarif / mish 3aarfe (m / f)")
        QWord("I don't understand — مش فاهم / مش فاهمة — mish faahim / mish faahme (m / f);  ما فهمت — ma fhimt (I didn't understand)")
        QWord("I'm not sure — مش متأكّد / مش متأكّدة — mish mit2akkid / mish mit2akkde (m / f)")
        QExample("ma ba3rif, mish mit2akkid — ما بعرف، مش متأكّد — I don't know, I'm not sure.")
        QExample("3eid, min fadlak, ma fhimt — عيد، من فضلك، ما فهمت — Repeat, please, I didn't understand.")

        QSubHeader("Not Wanting to Answer")
        QWord("I'd rather not answer — بفضّل ما جاوب — bfaddel ma jaawib")
        QWord("I don't want to tell you — ما بدّي أقولّك — ma biddi 2ullak (to m)  /  ما بدّي أقولّك — ma biddi 2ullik (to f)")
        QWord("I don't want to answer this — ما بدّي جاوب على هالسؤال — ma biddi jaawib 3ala has-su2aal")
        QWord("I don't remember — ما بتذكّر — ma batzakkar (Leb ma bitzakkar; Pal also ma batzakkarish)  ·  مش متذكّر / مش متذكّرة — mish mitzakkir / mish mitzakkra (m / f)")
        QWord("I'm not answering this — مش رح جاوب على هاد — mish ra7 jaawib 3ala haada  ·  also: مش مجاوب / مش مجاوبة — mish mjaawib / mish mjaawbe (m / f)")
        QExample("ma batzakkar, w mish ra7 jaawib 3ala haada — ما بتذكّر، ومش رح جاوب على هاد — I don't remember, and I'm not answering this. (same for a man and a woman)")
        QNote("m / f: verbs with \"I\" — ma batzakkar, mish ra7 jaawib, ma biddi — are the SAME for a man and a woman (unlike Hebrew אני זוכר / זוכרת). Only participles change: mitzakkir / mitzakkra, mjaawib / mjaawbe, like mish 3aarif / 3aarfe above. mish mjaawib is commonly heard; not confirmed by a source.")
        QWord("You should ask someone else — أحسن تسأل حدا تاني — a7san tis2al 7ada taani (to m)  /  أحسن تسألي حدا تاني — a7san tis2ali 7ada taani (to f)")
        QExample("is2al 7ada taani — اسأل حدا تاني — Ask someone else. (direct, imperative)")
        QNote("a7san (lit. 'better') + present verb = 'you'd better / you should'. It's softer than the imperative is2al (ask!).")

        QSectionHeader("Quick Reference")
        QBodyText("**شو / إيش (shu / eish)** — What")
        QBodyText("**إيمتى (emta)** — When")
        QBodyText("**من إيمتى (min emta)** — Since when  ·  **لإيمتى (la-emta)** — Until when")
        QBodyText("**قديش صارلك (2addeish sar-lak)** — How long have you been…")
        QBodyText("**وين (wein)** — Where")
        QBodyText("**من وين (min wein)** — From where")
        QBodyText("**على وين (3ala wein)** — To where")
        QBodyText("**أيّ / أيّا (ayy / ayya)** — Which")
        QBodyText("**شي (shi)** — any / by any chance / ever (biddak shi? · shi marra…?)")
        QBodyText("**عمرك / شي مرّة (3umrak / shi marra)** — Have you ever…?  ·  **عمري ما (3umri ma)** — I've never")
        QBodyText("**مين (miin)** — Who")
        QBodyText("**كيف (kiif)** — How")
        QBodyText("**ليش (leish)** — Why")
        QBodyText("**قديش / قدّيه / كم (2addeish / 2addeh (Leb) / kam)** — How much / How many")
        Spacer(modifier = Modifier.height(4.dp))
        QBodyText("Answers: **ah / aywa** (yes) · **la2** (no) · **sa77 / Sa7ii7 / mazbuut** (correct) · **mumtaaz** (excellent!) · **7ilu** (nice!) · **akiid / tab3an** (sure) · **yimkin** (maybe) · **3al-aghlab** (probably) · **3al-aghlab la2** (probably not) · **ma ba3rif** (I don't know) · **mish faahim/faahme** (I don't understand) · **mish mit2akkid/mit2akkde** (I'm not sure) · **la2inno / 3ashaan** (because)")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun QSectionHeader(text: String) {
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
private fun QSubHeader(text: String) {
    Spacer(modifier = Modifier.height(10.dp))
    Text(
        text = fixArabizi(text),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary
    )
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun QBodyText(text: String) {
    Text(
        text = richText(boldExampleLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun QWord(text: String) {
    Text(
        text = richText(boldHeadwordLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun QAnswer(text: String) {
    Text(
        text = richText("    → " + boldExampleLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        fontStyle = FontStyle.Italic,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun QExample(text: String) {
    Text(
        text = richText("    e.g. " + boldExampleLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        fontStyle = FontStyle.Italic,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun QNote(text: String) {
    Spacer(modifier = Modifier.height(8.dp))
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Text(
            text = richText(text),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(12.dp)
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}
