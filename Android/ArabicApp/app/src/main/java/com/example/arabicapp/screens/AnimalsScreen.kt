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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// head: "English — عربي — arabizi" (see boldHeadwordLine); forms: gender, "2:" = two, "pl:" = plural;
// note: an optional extra line, not bolded.
private class Animal(val head: String, val forms: String, val note: String? = null)

private const val ALL_ANIMALS = "All"

private val ANIMAL_CATEGORIES: List<Pair<String, List<Animal>>> = listOf(
    "Pets and Farm" to listOf(
        Animal("dog — كلب — kalb (m);  كلبة — kalbe (f)", "2: كلبين kalbein · pl: كلاب klaab", "Hebrew parallel: כלב. Also an insult when said about a person."),
        Animal("cat — بسّة — bisse (f);  tomcat — بسّ — biss (m);  also قطّة — 2aTTa / quTTa (f)", "bisse: 2: بسّتين bistein · pl: بساس bsaas  ·  2aTTa: 2: قطّتين 2aTTtein · pl: قطط 2uTaT", "bisse is the Palestinian home word; 2aTTa is common in cities and in Lebanon. Careful: bass (but, only) is a different word from biss (tomcat), though both are written بس."),
        Animal("rabbit — أرنب — arnab (m)", "2: أرنبين arnabein · pl: أرانب araaneb", "Used for both sexes. Hebrew parallel: ארנב."),
        Animal("cow — بقرة — ba2ara (f);  bull / ox — تور — toor (m)", "ba2ara: 2: بقرتين ba2artein · pl: بقرات ba2araat · cows in general: بقر ba2ar", "Hebrew parallels: בקר, שור (ثور in formal Arabic)."),
        Animal("horse — حصان — 7Saan (m);  mare — فرس — faras (f)", "7Saan: 2: حصانين 7Saanein · pl: أحصنة a7Sine · faras: pl: أفراس afraas", "Horses in general: خيل kheil."),
        Animal("donkey — حمار — 7maar (m);  حمارة — 7maara (f)", "2: حمارين 7maarein · pl: حمير 7amiir", "Hebrew parallel: חמור. Also means \"idiot\" about a person."),
        Animal("pig — خنزير — khanziir (m);  خنزيرة — khanziire (f)", "2: خنزيرين khanziirein · pl: خنازير khanaaziir", "Hebrew parallel: חזיר."),
        Animal("buffalo — جاموس — jaamuus (m);  جاموسة — jaamuuse (f)", "2: جاموسين jaamuusein · pl: جواميس jawaamiis", "This is the water buffalo. American bison: biisoon."),
        Animal("chicken, hen — جاجة — jaaje (f);  rooster — ديك — diik (m)", "jaaje: 2: جاجتين jaajtein · pl: جاجات jaajaat · chickens in general: جاج jaaj · diik: pl: ديوك dyuuk"),
        Animal("sheep — خروف — kharuuf (m);  ewe — غنمة — ghaname (f)", "kharuuf: 2: خروفين kharuufein · pl: خرفان khirfaan · sheep in general: غنم ghanam", "kharuuf is also a lamb, and lamb meat."),
        Animal("goat — عنزة — 3anze (f)", "2: عنزتين 3anztein · pl: عنزات 3anzaat · goats in general: عنز 3anz", "Hebrew parallel: עז."),
        Animal("camel — جمل — jamal (m);  ناقة — naa2a / naaqa (f)", "2: جملين jamalein · pl: جمال jmaal", "Hebrew parallel: גמל."),
        Animal("yak — ياك — yaak (m)", "used for both sexes", "A loanword; the formal zoological name is 2uTaas. Most people know it only from TV."),
        Animal("llama — لاما — laama (f)", "used for both sexes", "A loanword."),
    ),
    "Wild Animals" to listOf(
        Animal("lion — أسد — asad (m);  lioness — لبوة — labwe (f)", "asad: 2: أسدين asadein · pl: أسود usuud", "Hebrew parallel for lioness: לביאה."),
        Animal("tiger — نمر — nimir (m);  نمرة — nimra (f)", "2: نمرين nimrein · pl: نمورة nmuura / نمور nmuur", "nimir covers BOTH tiger and leopard. Hebrew parallel: נמר, which is a leopard."),
        Animal("leopard — نمر — nimir (m);  exact: نمر مرقّط — nimir mra22aT (spotted)", "2: نمرين nimrein · pl: نمورة nmuura / نمور nmuur", "To say clearly \"tiger\", people add mkhaTTaT (striped). فهد fahd is the cheetah, but many people also use it for a leopard or a panther."),
        Animal("hyena — ضبع — Dabi3 (m)", "2: ضبعين Dab3ein · pl: ضباع Dbaa3", "Hebrew parallel: צבוע."),
        Animal("giraffe — زرافة — zaraafe (f)", "2: زرافتين zaraaftein · pl: زرافات zaraafaat", "Feminine word, used for both sexes."),
        Animal("elephant — فيل — fiil (m)", "2: فيلين fiilein · pl: فيلة fiyale", "Hebrew parallel: פיל."),
        Animal("hippo — فرس النهر — faras en-nahr", "pl: أفراس النهر afraas en-nahr", "Literally \"mare of the river\". The Hebrew סוס יאור is the same idea."),
        Animal("monkey — قرد — 2ird (m);  قردة — 2irde (f)", "2: قردين 2irdein · pl: قرود 2ruud", "In Lebanon you also hear سعدان sa3daan (check with your teacher)."),
        Animal("gorilla — غوريلا — ghoriilla (f)", "pl: غوريلات ghoriillaat", "Used for both sexes."),
        Animal("bear — دبّ — dubb / dibb (m);  دبّة — dubbe (f)", "2: دبّين dubbein · pl: دببة dibabe", "Hebrew parallel: דוב."),
        Animal("wolf — ديب — diib (m);  ديبة — diibe (f)", "2: ديبين diibein · pl: ديابة dyaabe", "Formal ذئب zi2b. Hebrew parallel: זאב."),
        Animal("fox — تعلب — ta3lab (m)", "2: تعلبين ta3labein · pl: تعالب ta3aalib", "Formal spelling ثعلب. Rural Palestinian also 7uSeini."),
        Animal("deer, gazelle — غزال — ghazaal (m);  غزالة — ghazaale (f)", "2: غزالين ghazaalein · pl: غزلان ghizlaan"),
        Animal("reindeer — رنّة — ranne (f)", "used for both sexes", "Also ayyil er-ranne."),
        Animal("squirrel — سنجاب — sinjaab (m)", "2: سنجابين sinjaabein · pl: سناجب sanaajib"),
        Animal("mouse — فار — faar (m);  فارة — faara (f)", "2: فارين faarein · pl: فيران fiiraan", "A computer mouse is also faara, or maws."),
        Animal("hedgehog — قنفد — 2unfud (m)", "2: قنفدين 2unfudein · pl: قنافد 2anaafid", "Formal قنفذ qunfuz. Hebrew parallel: קיפוד."),
        Animal("raccoon — راكون — raakuun (m)", "used for both sexes", "A loanword."),
        Animal("sloth — كسلان — kaslaan (m)", "used for both sexes", "Hebrew: עצלן. The same idea in both languages: kaslaan / kaslaane is the everyday word for \"lazy\"."),
        Animal("beaver — قندس — qundus (m)", "pl: قنادس qanaadis", "Hebrew: בונה. A formal word, rarely needed."),
        Animal("platypus — خلد الماء — khuld el-maay (m)", "used for both sexes", "Hebrew: ברווזן. Literally \"water mole\". A formal word. The duckling (ברווזון) is under Birds."),
    ),
    "Birds" to listOf(
        Animal("bird — عصفور — 3aSfuur (m);  عصفورة — 3aSfuura (f);  larger bird — طير — Teir (m)", "3aSfuur: 2: عصفورين 3aSfuurein · pl: عصافير 3aSaafiir · Teir: pl: طيور Tyuur", "3aSfuur is a small bird. Teir is birds in general."),
        Animal("sparrow — دوري — duuri (m);  also عصفور دوري — 3aSfuur duuri", "pl: عصافير دوري 3aSaafiir duuri", "In everyday speech simply 3aSfuur. Hebrew parallel: דרור."),
        Animal("dove, pigeon — حمامة — 7amaame (f)", "2: حمامتين 7amaamtein · pl: حمامات 7amaamaat · doves in general: حمام 7amaam", "Don't double the m: حمّام 7ammaam is a bathroom. 7amaame is also slang for the male organ."),
        Animal("eagle — نسر — nisir (m)", "2: نسرين nisrein · pl: نسورة nsuura / نسور nsuur", "nisir is used for both eagle and vulture. The exact formal word for eagle is عقاب 3uqaab. Hebrew parallel: נשר."),
        Animal("falcon — صقر — Sa2ir (m)", "2: صقرين Sa2rein · pl: صقور Su2uur", "Formal Saqr. Also a man's name."),
        Animal("hawk — باز — baaz (m)", "used for both sexes", "In everyday speech many people call a hawk Sa2ir too. Hebrew parallel: בז (which is a falcon)."),
        Animal("seagull — نورس — nawras (m)", "2: نورسين nawrasein · pl: نوارس nawaaris"),
        Animal("parrot — ببّغا — babbagha (m)", "pl: ببّغاوات babbaghawaat", "Hebrew: תוכי. Used for both sexes."),
        Animal("hoopoe — هدهد — hudhud (m)", "2: هدهدين hudhudein · pl: هداهد hadaahid", "Hebrew: דוכיפת. The name imitates the bird's call. It carries Solomon's messages in the Quran."),
        Animal("duck — بطّة — baTTa (f)", "2: بطّتين baTTtein · pl: بطّات baTTaat · ducks in general: بطّ baTT", "Hebrew: ברווז. baTTa is also the calf of the leg."),
        Animal("duckling — فرخ بطّ — farkh baTT (m)", "pl: فراخ بطّ fraakh baTT", "Hebrew: ברווזון. farkh is any baby bird. Check with your teacher."),
        Animal("goose — وزّة — wazze (f)", "2: وزّتين wazztein · pl: وزّات wazzaat · geese in general: وزّ wazz", "Hebrew: אווז, the same root (formal إوزّة iwazze)."),
        Animal("swan — بجعة — baj3a (f)", "2: بجعتين baj3tein · pl: بجعات baj3aat", "Hebrew: ברבור. baj3a is strictly a pelican, but it is the usual word for a swan too (Swan Lake = bu7eeret el-baj3). Formal: تمّ tamm."),
        Animal("penguin — بطريق — baTrii2 (m)", "2: بطريقين baTrii2ein · pl: بطاريق baTaarii2", "Used for both sexes."),
    ),
    "Sea" to listOf(
        Animal("fish — سمكة — samake (f)", "2: سمكتين samaktein · pl: سمكات samakaat · fish in general, or as food: سمك samak"),
        Animal("shark — قرش — 2irsh (m)", "2: قرشين 2irshein · pl: قروش 2ruush", "Also said qirsh. The same word is also a small coin (piastre)."),
        Animal("whale — حوت — 7uut (m)", "2: حوتين 7uutein · pl: حيتان 7itaan", "Also the zodiac sign Pisces."),
        Animal("dolphin — دلفين — dolfiin (m)", "2: دلفينين dolfiinein · pl: دلافين dalaafiin", "Used for both sexes."),
        Animal("jellyfish — قنديل البحر — 2andiil el-ba7r (m)", "pl: قناديل البحر 2anaadiil el-ba7r", "Literally \"lantern of the sea\"; often just 2andiil."),
        Animal("crab — سلطعون — salTa3uun (m);  also سرطان — saraTaan", "salTa3uun: 2: سلطعونين salTa3uunein · saraTaan: pl: سرطانات saraTaanaat", "saraTaan also means cancer. Hebrew parallel: סרטן, with the same two meanings."),
        Animal("octopus — أخطبوط — akhTabuuT (m)", "2: أخطبوطين akhTabuuTein · pl: أخطبوطات akhTabuuTaat"),
        Animal("eel — حنكليس — 7anklees (m)", "used for both sexes", "Formal: anqaliis. Check the everyday sound with your teacher."),
        Animal("seal — فقمة — fu2me (f)", "pl: فقمات fu2maat", "Hebrew: כלב ים. Formal fuqma. Don't translate the Hebrew word for word: kalb el-ba7r is not the usual name."),
        Animal("sea lion — أسد البحر — asad el-ba7r (m)", "pl: أسود البحر usuud el-ba7r", "Literally \"lion of the sea\"."),
        Animal("starfish — نجمة البحر — nijmet el-ba7r (f)", "pl: نجوم البحر njuum el-ba7r", "Hebrew: כוכב ים, word for word the same: star of the sea. Formal: najm el-ba7r."),
    ),
    "Reptiles and Frogs" to listOf(
        Animal("snake — حيّة — 7ayye (f)", "2: حيّتين 7ayytein · pl: حيّات 7ayyaat / حيايا 7ayaaya", "Feminine word, used for both sexes. Formal: af3a (compare Hebrew אפעה)."),
        Animal("turtle, tortoise — سلحفة — sul7afe / sil7fe (f)", "pl: سلاحف salaa7if", "Formal: sul7afaa. In Lebanon you also hear zil7fe (check with your teacher)."),
        Animal("crocodile — تمساح — timsaa7 (m)", "2: تمساحين timsaa7ein · pl: تماسيح tamaasii7", "Hebrew parallel: תמסח."),
        Animal("frog — ضفدع — Difda3 (m);  ضفدعة — Difda3a (f)", "2: ضفدعين Difda3ein · pl: ضفادع Dafaadi3", "Hebrew parallel: צפרדע. An amphibian, not a reptile."),
    ),
    "Insects and Crawlers" to listOf(
        Animal("ant — نملة — namle (f)", "2: نملتين namltein · pl: نملات namlaat · ants in general: نمل naml", "Hebrew parallel: נמלה."),
        Animal("worm — دودة — duude (f)", "2: دودتين duudtein · pl: دودات duudaat · worms in general: دود duud"),
        Animal("spider — عنكبوت — 3ankabuut (m)", "2: عنكبوتين 3ankabuutein · pl: عناكب 3anaakib", "Hebrew parallel: עכביש."),
        Animal("scorpion — عقرب — 3a2rab (m)", "2: عقربين 3a2rabein · pl: عقارب 3a2aarib", "Hebrew parallel: עקרב. Also the zodiac sign Scorpio."),
        Animal("beetle — خنفسة — khunfuse (f)", "2: خنفستين khunfustein · pl: خنافس khanaafis"),
        Animal("bee — نحلة — na7le (f)", "2: نحلتين na7ltein · pl: نحلات na7laat · bees in general: نحل na7l"),
        Animal("butterfly — فراشة — faraashe (f)", "2: فراشتين faraashtein · pl: فراشات faraashaat"),
    ),
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnimalsScreen() {
    var selected by rememberSaveable { mutableStateOf(ALL_ANIMALS) }
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ExNote(
            "Animal is **حيوان — 7aywaan** (m), plural **حيوانات — 7aywaanaat**. Tap a category to see only its animals. " +
                "**(m)** and **(f)** are given when there is a separate word for each; otherwise the one word serves both, and its grammatical gender is shown.\n" +
                "Palestinian first. Many small or flocking animals have a word for the kind (naml = ants) and an -e / -a word for a single one (namle = one ant)."
        )
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            (listOf(ALL_ANIMALS) + ANIMAL_CATEGORIES.map { it.first }).forEach { name ->
                FilterChip(selected = selected == name, onClick = { selected = name }, label = { Text(name) })
            }
        }
        ANIMAL_CATEGORIES.filter { selected == ALL_ANIMALS || it.first == selected }.forEach { (name, animals) ->
            ExSection(name)
            animals.forEach { AnimalEntry(it) }
        }
        ExNote(
            "**About the rare ones:** for yak, sloth, beaver, platypus, eel and sea lion, the word shown is the formal or international name; most people rarely say them. " +
                "Everyday sounds of rare words, and some of their plurals, were not confirmed by a Levantine source, so check them with your teacher."
        )
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun AnimalEntry(animal: Animal) {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 2.dp)) {
        Text(
            text = richText(boldHeadwordLine(animal.head)),
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = richText(boldInfoLine("    ${animal.forms}")),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(vertical = 1.dp)
        )
        if (animal.note != null) {
            Text(
                text = fixArabizi("    ${animal.note}"),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 1.dp)
            )
        }
    }
}
