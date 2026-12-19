package com.example.czechappredo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class VocabGender(val demo: String, val pluralDemo: String, val label: String) {
    MASC_ANIM("ten", "ti", "masculine animate"),
    MASC_INAN("ten", "ty", "masculine inanimate"),
    FEM("ta", "ty", "feminine"),
    NEUT("to", "ta", "neuter")
}

/** sg = null → plural-only noun; pl = null → no (common) plural. */
data class VocabNoun(val sg: String?, val pl: String?, val gender: VocabGender, val english: String)
data class VocabWord(val czech: String, val english: String)
data class DialogueVocab(
    val nouns: List<VocabNoun>,
    val verbs: List<VocabWord>,
    val prepositions: List<VocabWord>,
    val conjunctions: List<VocabWord>
)

private val MA = VocabGender.MASC_ANIM
private val MI = VocabGender.MASC_INAN
private val F = VocabGender.FEM
private val N = VocabGender.NEUT

private fun n(sg: String?, pl: String?, g: VocabGender, en: String) = VocabNoun(sg, pl, g, en)
private fun w(cz: String, en: String) = VocabWord(cz, en)

// ── Shared prepositions / conjunctions ──────────────────────────────────────
private val A = w("a", "and")
private val ALE = w("ale", "but")
private val NEBO = w("nebo", "or")

// ── At the Restaurant ───────────────────────────────────────────────────────
val restaurantVocab = DialogueVocab(
    nouns = listOf(
        n("den", "dny", MI, "day / days (Dobrý den = hello)"),
        n("stůl", "stoly", MI, "table / tables"),
        n("polévka", "polévky", F, "soup / soups"),
        n("vývar", "vývary", MI, "broth / broths"),
        n("nudle", "nudle", F, "noodle / noodles"),
        n("jídlo", "jídla", N, "dish, meal / dishes, meals"),
        n("kachna", "kachny", F, "duck / ducks"),
        n("zelí", null, N, "cabbage"),
        n("knedlík", "knedlíky", MI, "dumpling / dumplings"),
        n("koruna", "koruny", F, "crown / crowns (Czech currency)"),
        n("losos", "lososi", MA, "salmon / salmon (pl.)"),
        n("salát", "saláty", MI, "salad / salads"),
        n("svíčková", "svíčkové", F, "beef sirloin; the dish svíčková (declines like an adjective)"),
        n("smetana", "smetany", F, "cream / creams"),
        n("omáčka", "omáčky", F, "sauce / sauces"),
        n("zelenina", null, F, "vegetables (collective)"),
        n("brusinka", "brusinky", F, "cranberry / cranberries"),
        n("cena", "ceny", F, "price / prices"),
        n("pití", null, N, "drink, drinking"),
        n("víno", "vína", N, "wine / wines")
    ),
    verbs = listOf(
        w("mít", "to have"),
        w("pojít (pojďte dál)", "to come (come in)"),
        w("děkovat", "to thank"),
        w("být", "to be"),
        w("dát si", "to have (when ordering food / drink)"),
        w("znít", "to sound"),
        w("vařit", "to cook (vařená = cooked)"),
        w("podávat", "to serve (podávaná = served)"),
        w("zahrnout", "to include (zahrnuta = included)"),
        w("přinést", "to bring")
    ),
    prepositions = listOf(
        w("pro (+ Akuzativ)", "for (stůl pro dva)"),
        w("s (+ Instrumentál)", "with"),
        w("za (+ Akuzativ)", "for (a price)"),
        w("na (+ Lokál)", "in / on (svíčková na smetaně = in cream sauce)"),
        w("v (+ Lokál)", "in (v ceně = in the price)"),
        w("z / ze (+ Genitiv)", "from, made of"),
        w("k (+ Dativ)", "to / for (k pití = to drink)")
    ),
    conjunctions = listOf(A, w("i", "also, as well (jídla i polévka)"))
)

// ── Asking for Directions ───────────────────────────────────────────────────
val directionsVocab = DialogueVocab(
    nouns = listOf(
        n("muž", "muži", MA, "man / men"),
        n("kolemjdoucí", "kolemjdoucí", MA, "passerby / passersby (declines like an adjective)"),
        n("stadion", "stadiony", MI, "stadium / stadiums"),
        n("možnost", "možnosti", F, "option / options"),
        n("metro", "metra", N, "metro / metros"),
        n("minuta", "minuty", F, "minute / minutes"),
        n("ulice", "ulice", F, "street / streets"),
        n("stanice", "stanice", F, "station / stations"),
        n("linka", "linky", F, "line / lines"),
        n("zastávka", "zastávky", F, "stop / stops"),
        n("eskalátor", "eskalátory", MI, "escalator / escalators"),
        n("schod", "schody", MI, "step / steps, stairs"),
        n("autobus", "autobusy", MI, "bus / buses"),
        n("číslo", "čísla", N, "number / numbers"),
        n("jízda", "jízdy", F, "ride / rides"),
        n("zápas", "zápasy", MI, "match / matches")
    ),
    verbs = listOf(
        w("prominout (promiňte)", "to excuse (excuse me)"),
        w("vědět", "to know (a fact)"),
        w("dostat se", "to get (somewhere)"),
        w("mít", "to have"),
        w("být", "to be"),
        w("jít", "to go (on foot)"),
        w("odbočit", "to turn"),
        w("uvidět", "to see (will see)"),
        w("jet", "to go (by vehicle), to ride"),
        w("vystoupit", "to get off"),
        w("sejít", "to go down"),
        w("jezdit", "to run, to go (regularly)"),
        w("muset (nemusíte)", "to have to (you don't have to)"),
        w("přestupovat", "to transfer, to change (trains / buses)"),
        w("trvat", "to last, to take (time)"),
        w("vysadit", "to drop off"),
        w("rozumět", "to understand")
    ),
    prepositions = listOf(
        w("na (+ Akuzativ)", "to, onto (na stadion, na zastávku)"),
        w("na (+ Lokál)", "at, on (na Vyšehradě, na zastávce)"),
        w("až na (+ Akuzativ)", "all the way to"),
        w("u (+ Genitiv)", "at, by (u stadionu)")
    ),
    conjunctions = listOf(A, ALE, w("jak", "how (nevíte, jak… = do you know how…)"))
)

// ── Doctor's Appointment ────────────────────────────────────────────────────
val doctorVocab = DialogueVocab(
    nouns = listOf(
        n("doktorka", "doktorky", F, "doctor (female) / doctors"),
        n("pacient", "pacienti", MA, "patient / patients"),
        n("horečka", "horečky", F, "fever / fevers"),
        n("zimnice", "zimnice", F, "chills"),
        n("hlava", "hlavy", F, "head / heads"),
        n("stupeň", "stupně", MI, "degree / degrees"),
        n("sval", "svaly", MI, "muscle / muscles"),
        n(null, "záda", N, "back (plural-only noun)"),
        n("rameno", "ramena", N, "shoulder / shoulders"),
        n("příznak", "příznaky", MI, "symptom / symptoms"),
        n("večer", "večery", MI, "evening / evenings"),
        n("chřipka", "chřipky", F, "flu"),
        n("lék", "léky", MI, "medicine / medicines"),
        n("prášek", "prášky", MI, "pill / pills"),
        n("snížení", "snížení", N, "lowering, reduction"),
        n("recept", "recepty", MI, "prescription / prescriptions"),
        n("lékárna", "lékárny", F, "pharmacy / pharmacies"),
        n("jídlo", "jídla", N, "meal / meals"),
        n("tekutina", "tekutiny", F, "fluid / fluids"),
        n("den", "dny", MI, "day / days"),
        n("týden", "týdny", MI, "week / weeks")
    ),
    verbs = listOf(
        w("posadit se", "to sit down"),
        w("trápit", "to trouble, to bother"),
        w("cítit se", "to feel"),
        w("mít", "to have"),
        w("bolet", "to hurt (bolí mě hlava = my head hurts)"),
        w("nechat", "to let"),
        w("vyšetřit", "to examine"),
        w("potřebovat", "to need"),
        w("odpočívat", "to rest"),
        w("brát", "to take"),
        w("doporučovat (doporučuji)", "to recommend"),
        w("koupit", "to buy"),
        w("pít", "to drink"),
        w("být", "to be"),
        w("uzdravit se", "to get well"),
        w("děkovat", "to thank")
    ),
    prepositions = listOf(
        w("od (+ Genitiv)", "since, from"),
        w("na (+ Akuzativ)", "for (prášky na snížení horečky)"),
        w("bez (+ Genitiv)", "without"),
        w("v (+ Lokál)", "in, at (v lékárně)"),
        w("po (+ Lokál)", "after (po jídle)"),
        w("do (+ Genitiv)", "within, by (do týdne)")
    ),
    conjunctions = listOf(A, ALE)
)

// ── Introducing Yourself ────────────────────────────────────────────────────
val introVocab = DialogueVocab(
    nouns = listOf(
        n("den", "dny", MI, "day / days"),
        n("programátor", "programátoři", MA, "programmer / programmers"),
        n("učitelka", "učitelky", F, "teacher (female) / teachers"),
        n("život", "životy", MI, "life / lives"),
        n("rok", "roky", MI, "year / years (after numbers 5+: let)"),
        n("koníček", "koníčky", MI, "hobby / hobbies"),
        n("kniha", "knihy", F, "book / books"),
        n("výlet", "výlety", MI, "trip / trips"),
        n("hudba", null, F, "music"),
        n("sport", "sporty", MI, "sport / sports"),
        n("tenis", null, MI, "tennis")
    ),
    verbs = listOf(
        w("jmenovat se", "to be called"),
        w("být", "to be"),
        w("narodit se", "to be born"),
        w("zabývat se (čím)", "to do, to be occupied with (what)"),
        w("pracovat", "to work"),
        w("mít", "to have"),
        w("číst", "to read"),
        w("chodit", "to go (regularly, on foot)"),
        w("mít rád / ráda", "to like"),
        w("hrát", "to play"),
        w("těšit (těší mě)", "to please (nice to meet you)")
    ),
    prepositions = listOf(
        w("z / ze (+ Genitiv)", "from (z Prahy, z Brna)"),
        w("v (+ Lokál)", "in (v Praze)"),
        w("na (+ Akuzativ)", "to, on (chodím na výlety)")
    ),
    conjunctions = listOf(A, w("jako", "as (pracuji jako programátor)"), w("i", "also, too (i mě těší)"))
)

// ── At the Supermarket ──────────────────────────────────────────────────────
val supermarketVocab = DialogueVocab(
    nouns = listOf(
        n("zákazník", "zákazníci", MA, "customer / customers"),
        n("pracovnice", "pracovnice", F, "worker (female) / workers"),
        n("zelenina", null, F, "vegetables (collective)"),
        n("polévka", "polévky", F, "soup / soups"),
        n("mrkev", "mrkve", F, "carrot / carrots"),
        n("celer", "celery", MI, "celery"),
        n("část", "části", F, "part / parts"),
        n("obchod", "obchody", MI, "shop / shops"),
        n("ulička", "uličky", F, "aisle / aisles"),
        n("koření", "koření", N, "spice / spices"),
        n("bylinka", "bylinky", F, "herb / herbs"),
        n(null, "těstoviny", F, "pasta (plural-only noun)"),
        n("potravina", "potraviny", F, "food item / groceries"),
        n("lepek", null, MI, "gluten"),
        n("produkt", "produkty", MI, "product / products"),
        n("výrobek", "výrobky", MI, "product / products (mléčné výrobky = dairy)"),
        n("sekce", "sekce", F, "section / sections"),
        n("konec", "konce", MI, "end / ends"),
        n("otázka", "otázky", F, "question / questions"),
        n("petržel", null, F, "parsley"),
        n("rajče", "rajčata", N, "tomato / tomatoes"),
        n("pomoc", null, F, "help"),
        n("den", "dny", MI, "day / days")
    ),
    verbs = listOf(
        w("hledat", "to look for"),
        w("najít", "to find"),
        w("být", "to be"),
        w("děkovat", "to thank"),
        w("prodávat", "to sell"),
        w("mít", "to have"),
        w("stát se (rádo se stalo)", "to happen (my pleasure)"),
        w("přát", "to wish")
    ),
    prepositions = listOf(
        w("na (+ Akuzativ)", "for (zelenina na polévku)"),
        w("v / ve (+ Lokál)", "in (ve třetí uličce)"),
        w("vedle (+ Genitiv)", "next to"),
        w("bez (+ Genitiv)", "without"),
        w("pro (+ Akuzativ)", "for"),
        w("na (+ Lokál)", "at (na konci)"),
        w("u (+ Genitiv)", "by, near (u zeleniny)"),
        w("za (+ Akuzativ)", "for (děkuji za pomoc)")
    ),
    conjunctions = listOf(A, NEBO)
)

// ── At the Train Station ────────────────────────────────────────────────────
val trainStationVocab = DialogueVocab(
    nouns = listOf(
        n("cestující", "cestující", MA, "traveler / travelers (declines like an adjective)"),
        n("zaměstnanec", "zaměstnanci", MA, "employee / employees"),
        n("vlak", "vlaky", MI, "train / trains"),
        n("minuta", "minuty", F, "minute / minutes"),
        n("hodina", "hodiny", F, "hour / hours"),
        n("jízdenka", "jízdenky", F, "ticket / tickets"),
        n("pokladna", "pokladny", F, "ticket office / ticket offices"),
        n("automat", "automaty", MI, "machine / machines"),
        n("vchod", "vchody", MI, "entrance / entrances"),
        n("doprava", null, F, "transport (MHD = městská hromadná doprava, public transport)"),
        n("jízda", "jízdy", F, "ride / rides"),
        n("koruna", "koruny", F, "crown / crowns"),
        n("kompostér", "kompostéry", MI, "ticket validator / validators"),
        n("přístroj", "přístroje", MI, "device / devices"),
        n("nastoupení", null, N, "boarding, getting on"),
        n("vozidlo", "vozidla", N, "vehicle / vehicles"),
        n("označení", null, N, "validation, marking"),
        n("tramvaj", "tramvaje", F, "tram / trams"),
        n("autobus", "autobusy", MI, "bus / buses"),
        n("metro", "metra", N, "metro / metros"),
        n("vstup", "vstupy", MI, "entrance / entrances"),
        n("nástupiště", "nástupiště", N, "platform / platforms"),
        n("informace", "informace", F, "information"),
        n("cesta", "cesty", F, "journey, way / journeys, ways")
    ),
    verbs = listOf(
        w("chtít (chtěl bych)", "to want (I would like)"),
        w("jet", "to go (by vehicle)"),
        w("odjíždět", "to depart"),
        w("mít", "to have"),
        w("muset", "to have to, must"),
        w("přestupovat", "to change (trains)"),
        w("moct / moci", "can, to be able"),
        w("koupit", "to buy"),
        w("zeptat se", "to ask"),
        w("fungovat", "to work, to function"),
        w("platit", "to pay; to be valid"),
        w("být", "to be"),
        w("stát", "to cost"),
        w("záležet (na)", "to depend (on)"),
        w("plánovat", "to plan"),
        w("cestovat", "to travel"),
        w("označit", "to validate, to mark"),
        w("zkompostovat", "to punch / validate (a ticket — colloquial)"),
        w("přehlédnout", "to overlook, to miss"),
        w("děkovat", "to thank"),
        w("přát", "to wish")
    ),
    prepositions = listOf(
        w("do (+ Genitiv)", "to (do Prahy); into (do vozidla)"),
        w("za (+ Akuzativ)", "in (time: za dvacet minut); for (platí se za jízdu)"),
        w("v (+ Lokál)", "in (v Pardubicích, v Praze)"),
        w("na (+ Lokál)", "at (na pokladně)"),
        w("na (+ Akuzativ)", "for (automaty na jízdenky); onto (vstup na nástupiště)"),
        w("u (+ Genitiv)", "at, by (u vchodu)"),
        w("před (+ Instrumentál)", "before"),
        w("po (+ Lokál)", "after"),
        w("bez (+ Genitiv)", "without")
    ),
    conjunctions = listOf(A, ALE, NEBO, w("i", "and also (v tramvajích, autobusech i v metru)"), w("kolik", "how much (záleží na tom, kolik…)"))
)

// ── At the Park ─────────────────────────────────────────────────────────────
val parkVocab = DialogueVocab(
    nouns = listOf(
        n("táta", "tátové", MA, "dad / dads"),
        n("tatínek", "tatínkové", MA, "daddy / daddies"),
        n("hodina", "hodiny", F, "hour / hours"),
        n("hřiště", "hřiště", N, "playground / playgrounds"),
        n("chvíle", "chvíle", F, "while, moment / moments"),
        n("zoo", "zoo", N, "zoo / zoos (indeclinable)"),
        n("park", "parky", MI, "park / parks"),
        n("zmrzlina", "zmrzliny", F, "ice cream / ice creams"),
        n("večer", "večery", MI, "evening / evenings"),
        n("svět", "světy", MI, "world / worlds")
    ),
    verbs = listOf(
        w("pojít (pojď)", "to come (come on)"),
        w("jít", "to go (on foot)"),
        w("hrát si", "to play"),
        w("začínat", "to begin"),
        w("stmívat se", "to get dark"),
        w("být", "to be"),
        w("vidět", "to see"),
        w("vědět", "to know (a fact)"),
        w("slíbit / slibovat", "to promise"),
        w("koupit", "to buy"),
        w("povzdechnout si", "to sigh"),
        w("domluvit (domluveno)", "to agree (agreed!)")
    ),
    prepositions = listOf(
        w("na (+ Lokál)", "at, on (na hřišti, na světě)"),
        w("v (+ Lokál)", "in (v parku)"),
        w("o (+ Lokál)", "about (víš o tom?)"),
        w("po (+ Lokál)", "after (po zmrzlině)")
    ),
    conjunctions = listOf(A, ALE, w("než", "before (než půjdeme)"))
)

// ── Watching a Soccer Game ──────────────────────────────────────────────────
val soccerVocab = DialogueVocab(
    nouns = listOf(
        n("šlágr", "šlágry", MI, "big match, hit / hits"),
        n("fanoušek", "fanoušci", MA, "fan / fans"),
        n("šance", "šance", F, "chance / chances"),
        n("pivo", "piva", N, "beer / beers"),
        n("pozor", null, MI, "attention (dát pozor = to be careful)"),
        n("stůl", "stoly", MI, "table / tables"),
        n("gól", "góly", MI, "goal / goals"),
        n("míč", "míče", MI, "ball / balls"),
        n("obránce", "obránci", MA, "defender / defenders"),
        n("dribling", "driblingy", MI, "dribbling / dribbles"),
        n("vápno", "vápna", N, "penalty box (lit. lime)"),
        n("akce", "akce", F, "play, move / plays"),
        n("hráč", "hráči", MA, "player / players"),
        n("síť", "sítě", F, "net / nets"),
        n("rozhodčí", "rozhodčí", MA, "referee / referees (declines like an adjective)"),
        n("hra", "hry", F, "game, play / games"),
        n("video", "videa", N, "video / videos"),
        n("pravda", "pravdy", F, "truth / truths"),
        n("ofsajd", "ofsajdy", MI, "offside / offsides"),
        n("kontrola", "kontroly", F, "check, review / checks"),
        n("videozáznam", "videozáznamy", MI, "video recording / recordings"),
        n("centimetr", "centimetry", MI, "centimeter / centimeters"),
        n("fotbal", null, MI, "football, soccer")
    ),
    verbs = listOf(
        w("hrát", "to play"),
        w("nesmět", "must not"),
        w("zmeškat", "to miss"),
        w("být", "to be"),
        w("vyhrávat", "to win, to be winning"),
        w("mít", "to have"),
        w("uvidět", "to see (we'll see)"),
        w("chtít", "to want"),
        w("dát", "to give (dát pozor = pay attention; dát gól = score)"),
        w("prásknout", "to bang, to slam"),
        w("koukat", "to look"),
        w("obcházet / obejít", "to go around, to beat (a player)"),
        w("přihrávat / přihrát", "to pass"),
        w("střelit", "to shoot"),
        w("uklidit", "to tidy away (slang: put the ball in the net)"),
        w("muset", "to have to, must"),
        w("uznat", "to admit"),
        w("počkat", "to wait"),
        w("hvízdat", "to whistle"),
        w("zastavovat", "to stop"),
        w("kontrolovat", "to check"),
        w("trvat", "to last, to take (time)"),
        w("moct / moci", "can, to be able"),
        w("říkat", "to say")
    ),
    prepositions = listOf(
        w("proti (+ Dativ)", "against"),
        w("od (+ Genitiv)", "from, away from"),
        w("do (+ Genitiv)", "into (do vápna, do sítě)"),
        w("o (+ Akuzativ)", "by (an amount: o pár centimetrů)"),
        w("v (+ Lokál)", "in (v ofsajdu)"),
        w("po (+ Lokál)", "after (po kontrole)"),
        w("kvůli (+ Dativ)", "because of")
    ),
    conjunctions = listOf(A, ALE, w("takže", "so"), w("když", "when, if"))
)

// ── How Was School Today ────────────────────────────────────────────────────
val schoolVocab = DialogueVocab(
    nouns = listOf(
        n("máma", "mámy", F, "mom / moms"),
        n("táta", "tátové", MA, "dad / dads"),
        n("tatínek", "tatínkové", MA, "daddy / daddies"),
        n("škola", "školy", F, "school / schools"),
        n("matematika", null, F, "math"),
        n("čeština", null, F, "Czech (language)"),
        n("přírodověda", null, F, "natural science"),
        n("zvíře", "zvířata", N, "animal / animals"),
        n("les", "lesy", MI, "forest / forests"),
        n("jezevec", "jezevci", MA, "badger / badgers"),
        n("zima", "zimy", F, "winter / winters"),
        n("přestávka", "přestávky", F, "break / breaks"),
        n("kamarádka", "kamarádky", F, "friend (female) / friends"),
        n("honěná", null, F, "tag (the game; declines like an adjective)"),
        n("třída", "třídy", F, "class / classes"),
        n("hra", "hry", F, "game / games"),
        n("televize", "televize", F, "television / televisions"),
        n("díl", "díly", MI, "episode, part / episodes"),
        n("seriál", "seriály", MI, "TV series / series"),
        n("svačina", "svačiny", F, "snack / snacks"),
        n("jablko", "jablka", N, "apple / apples"),
        n("jogurt", "jogurty", MI, "yogurt / yogurts")
    ),
    verbs = listOf(
        w("být", "to be (jak ti bylo? = how was it for you?)"),
        w("mít", "to have"),
        w("dělat", "to do"),
        w("učit se", "to learn, to study"),
        w("vědět", "to know (a fact)"),
        w("spát", "to sleep"),
        w("hrát (si)", "to play"),
        w("moct / moci", "can, to be able"),
        w("chytit", "to catch"),
        w("chtít", "to want"),
        w("lehnout si", "to lie down"),
        w("odpočinout si", "to rest"),
        w("dívat se", "to watch, to look"),
        w("dát", "to give")
    ),
    prepositions = listOf(
        w("v / ve (+ Lokál)", "in (ve škole, v lese)"),
        w("o (+ Lokál)", "about (o zvířatech)"),
        w("s (+ Instrumentál)", "with"),
        w("na (+ Akuzativ)", "at, on (hrát na honěnou; dívat se na televizi)"),
        w("z / ze (+ Genitiv)", "of, out of (nejrychlejší ze třídy)")
    ),
    conjunctions = listOf(A, ALE, w("že", "that (věděl jsi, že…)"))
)

// ── Family Trip ─────────────────────────────────────────────────────────────
val familyTripVocab = DialogueVocab(
    nouns = listOf(
        n("táta", "tátové", MA, "dad / dads"),
        n("máma", "mámy", F, "mom / moms"),
        n("víkend", "víkendy", MI, "weekend / weekends"),
        n("výlet", "výlety", MI, "trip / trips"),
        n("vesnice", "vesnice", F, "village / villages"),
        n("kolo", "kola", N, "bike, wheel / bikes"),
        n("dům", "domy", MI, "house / houses"),
        n("náměstí", "náměstí", N, "square / squares"),
        n("jízda", "jízdy", F, "ride / rides"),
        n("les", "lesy", MI, "forest / forests"),
        n("klid", null, MI, "calm, peace"),
        n("stín", "stíny", MI, "shade, shadow / shadows"),
        n("piknik", "pikniky", MI, "picnic / picnics"),
        n("oběd", "obědy", MI, "lunch / lunches"),
        n("chléb (colloq. chleba)", "chleby", MI, "bread / loaves"),
        n("sýr", "sýry", MI, "cheese / cheeses"),
        n("ovoce", null, N, "fruit (collective)"),
        n("pití", null, N, "drink"),
        n("cesta", "cesty", F, "way, trip / ways"),
        n("pole", "pole", N, "field / fields"),
        n("květina", "květiny", F, "flower / flowers"),
        n("sobota", "soboty", F, "Saturday / Saturdays"),
        n("ráno", "rána", N, "morning / mornings"),
        n("snídaně", "snídaně", F, "breakfast / breakfasts")
    ),
    verbs = listOf(
        w("pojít (pojďte sem)", "to come (come here)"),
        w("chtít", "to want"),
        w("říct", "to say, to tell"),
        w("dít se (co se děje?)", "to happen (what's going on?)"),
        w("pojet (pojedeme)", "to go (by vehicle — we will go)"),
        w("udělat (si)", "to make, to do"),
        w("být", "to be"),
        w("dělat", "to do"),
        w("půjčit si", "to borrow, to rent"),
        w("projet se", "to ride around"),
        w("mít rád", "to like"),
        w("moct / moci", "can, to be able"),
        w("dát si", "to have (food / drink)"),
        w("vyrazit", "to set off"),
        w("odpočinout si", "to rest"),
        w("těšit se", "to look forward")
    ),
    prepositions = listOf(
        w("o (+ Lokál)", "about (o víkendu)"),
        w("do (+ Genitiv)", "to (do vesnice, do lesa)"),
        w("po (+ Lokál)", "around (po vesnici); after (po snídani)"),
        w("na (+ Lokál)", "on (jízda na kole)"),
        w("za (+ Instrumentál)", "beyond, behind (za vesnicí)"),
        w("v (+ Lokál)", "in (v lese)"),
        w("v (+ Akuzativ)", "on (days: v sobotu)"),
        w("k (+ Dativ)", "to (něco k pití = something to drink)"),
        w("přes (+ Akuzativ)", "across, through (přes pole)")
    ),
    conjunctions = listOf(A, ALE)
)

// ── Software Engineering Bugs ───────────────────────────────────────────────
val sweBugsVocab = DialogueVocab(
    nouns = listOf(
        n("chvíle", "chvíle", F, "moment / moments"),
        n("bug", "bugy", MI, "bug / bugs"),
        n("freeze", "freezy", MI, "freeze / freezes"),
        n("stroj", "stroje", MI, "machine / machines"),
        n("dump", "dumpy", MI, "(memory) dump / dumps"),
        n("virtuálka", "virtuálky", F, "virtual machine / VMs (colloquial)"),
        n("zásobník", "zásobníky", MI, "stack / stacks"),
        n("vlákno", "vlákna", N, "thread / threads"),
        n("deadlock", "deadlocky", MI, "deadlock / deadlocks"),
        n("zámek", "zámky", MI, "lock / locks"),
        n("výsledek", "výsledky", MI, "result / results"),
        n("analýza", "analýzy", F, "analysis / analyses"),
        n("problém", "problémy", MI, "problem / problems"),
        n("pomalost", null, F, "slowness"),
        n("flow", "flow", MI, "flow / flows (indeclinable loanword)"),
        n("volání", "volání", N, "call / calls"),
        n("API", "API", N, "API / APIs (indeclinable)"),
        n(null, "data", N, "data (plural-only noun)"),
        n("možnost", "možnosti", F, "option / options"),
        n("metoda", "metody", F, "method / methods"),
        n("cache", "cache", F, "cache / caches (indeclinable)"),
        n("implementace", "implementace", F, "implementation / implementations"),
        n("jednoduchost", null, F, "simplicity"),
        n("konzistence", null, F, "consistency"),
        n("doba", "doby", F, "period, time / periods"),
        n("platnost", null, F, "validity")
    ),
    verbs = listOf(
        w("mít", "to have"),
        w("potřebovat", "to need"),
        w("probrat", "to go over, to discuss"),
        w("zamrznout", "to freeze"),
        w("muset", "to have to, must"),
        w("restartovat", "to restart"),
        w("čekat (na)", "to wait (for)"),
        w("spadnout", "to crash, to fall"),
        w("dostat", "to get, to receive"),
        w("projít", "to go through"),
        w("myslet", "to think"),
        w("zapomenout", "to forget"),
        w("uvolnit", "to release"),
        w("dát se (dá se to poznat?)", "to be possible (can one tell?)"),
        w("poznat", "to recognize, to tell"),
        w("uvidět", "to see"),
        w("držet", "to hold"),
        w("pustit", "to let go"),
        w("dát vědět", "to let (someone) know"),
        w("vědět", "to know (a fact)"),
        w("trvat", "to last, to take (time)"),
        w("chtít", "to want"),
        w("obejít", "to bypass, to get around"),
        w("získat", "to obtain, to get"),
        w("zvažovat", "to consider"),
        w("použít", "to use"),
        w("přidat", "to add"),
        w("volat", "to call"),
        w("přijít (přijde mi)", "to come (it seems to me)"),
        w("dávat", "to give"),
        w("řešit / vyřešit", "to deal with / to solve"),
        w("jít (šel bych do…)", "to go (I'd go with…)"),
        w("diskutovat", "to discuss"),
        w("nastavit", "to set"),
        w("rozhodnout se", "to decide"),
        w("ozvat se", "to get in touch"),
        w("platit (platí!)", "to be valid (deal!)")
    ),
    prepositions = listOf(
        w("na (+ Akuzativ)", "for (čekám na dump; jednodušší na implementaci)"),
        w("z (+ Genitiv)", "from (z virtuálky, z dumpu)"),
        w("o (+ Lokál)", "about (o jednoduchosti, o tom)"),
        w("do (+ Genitiv)", "into; to go with (šel bych do cache)")
    ),
    conjunctions = listOf(
        A, NEBO,
        w("jakmile", "as soon as"),
        w("že", "that"),
        w("jestli", "whether, if"),
        w("až", "when (future: až budeš mít)"),
        w("buď … nebo", "either … or"),
        w("aby (abychom)", "so that"),
        w("takže", "so"),
        w("jak", "how")
    )
)

// ── Car Trouble ─────────────────────────────────────────────────────────────
val carTroubleVocab = DialogueVocab(
    nouns = listOf(
        n("zákazník", "zákazníci", MA, "customer / customers"),
        n("mechanik", "mechanici", MA, "mechanic / mechanics"),
        n("prohlídka", "prohlídky", F, "inspection / inspections"),
        n("výměna", "výměny", F, "change, replacement / changes"),
        n("olej", "oleje", MI, "oil / oils"),
        n("klimatizace", "klimatizace", F, "air conditioning / AC units"),
        n("vzduch", null, MI, "air"),
        n("strana", "strany", F, "side / sides"),
        n("elektrikář", "elektrikáři", MA, "electrician / electricians"),
        n("auto", "auta", N, "car / cars"),
        n("hodina", "hodiny", F, "hour / hours"),
        n("problém", "problémy", MI, "problem / problems"),
        n("výsledek", "výsledky", MI, "result / results"),
        n("plán", "plány", MI, "plan / plans"),
        n("plyn", "plyny", MI, "gas / gases"),
        n("smysl", "smysly", MI, "sense / senses"),
        n("věc", "věci", F, "thing / things"),
        n("kontrola", "kontroly", F, "check, inspection / checks"),
        n("pneumatika", "pneumatiky", F, "tire / tires"),
        n("poškození", "poškození", N, "damage"),
        n("bok", "boky", MI, "side, flank / sides"),
        n("rychlost", "rychlosti", F, "speed / speeds"),
        n("opotřebení", null, N, "wear"),
        n("stabilita", null, F, "stability"),
        n("dálnice", "dálnice", F, "highway / highways")
    ),
    verbs = listOf(
        w("potřebovat", "to need"),
        w("být", "to be"),
        w("všímat si / všimnout si", "to notice"),
        w("foukat", "to blow"),
        w("podívat se (na)", "to look (at)"),
        w("nechat", "to leave"),
        w("zavolat", "to call"),
        w("vědět", "to know (a fact)"),
        w("mít", "to have"),
        w("vyměnit", "to change, to replace"),
        w("chybět", "to be missing"),
        w("muset", "to have to, must"),
        w("doplnit", "to top up, to refill"),
        w("dávat smysl", "to make sense"),
        w("trvat", "to last, to take (time)"),
        w("stát se", "to happen"),
        w("prasknout", "to burst"),
        w("doporučovat / doporučit", "to recommend"),
        w("stačit", "to be enough"),
        w("rozumět", "to understand"),
        w("zařídit", "to arrange, to take care of"),
        w("najít", "to find")
    ),
    prepositions = listOf(
        w("na (+ Lokál)", "on (na jedné straně, na boku, na dálnici)"),
        w("na (+ Akuzativ)", "at (podíváme se na to); for (na pár hodin)"),
        w("s (+ Instrumentál)", "with (společně s elektrikářem)"),
        w("podle (+ Genitiv)", "according to"),
        w("při (+ Lokál)", "during, at (při kontrole, při rychlosti)"),
        w("kvůli (+ Dativ)", "because of"),
        w("do (+ Genitiv)", "into (plyn do klimatizace); within (do dvou hodin)"),
        w("za (+ Akuzativ)", "for (děkuji za kontrolu)")
    ),
    conjunctions = listOf(
        A, w("i", "and also (olej, klimatizace i pneumatiky)"),
        w("až", "when (future: až budete vědět)"),
        w("než", "than (radši teď než na dálnici)")
    )
)

// ── UI ──────────────────────────────────────────────────────────────────────

// ── Going To Therapy ────────────────────────────────────────────────────────
val goingToTherapyVocab = DialogueVocab(
    nouns = listOf(
        n("psycholog", "psychologové", MA, "psychologist / psychologists"),
        n("pacient", "pacienti", MA, "patient / patients"),
        n("zvyk", "zvyky", MI, "habit / habits"),
        n("obsese", "obsese", F, "obsession / obsessions"),
        n("potřeba", "potřeby", F, "need / needs"),
        n("dveře", null, F, "door (plural only: ty dveře)"),
        n("dům", "domy", MI, "house / houses (z domu = from home)"),
        n("pocit", "pocity", MI, "feeling / feelings"),
        n("ruka", "ruce", F, "hand / hands (irregular plural)"),
        n("nutkání", "nutkání", N, "urge / urges"),
        n("rok", "roky", MI, "year / years (dva roky)"),
        n("život", "životy", MI, "life / lives"),
        n("práce", "práce", F, "work, job / jobs"),
        n("noc", "noci", F, "night / nights (probdělé noci = sleepless nights)"),
        n("energie", null, F, "energy"),
        n("blázen", "blázni", MA, "crazy person, madman"),
        n("týden", "týdny", MI, "week / weeks"),
        n("vzpomínka", "vzpomínky", F, "memory / memories"),
        n("dětství", null, N, "childhood"),
        n("emoce", "emoce", F, "emotion / emotions"),
        n("čas", "časy", MI, "time / times"),
        n("cvičení", "cvičení", N, "exercise / exercises (dechové cvičení = breathing exercise)"),
        n("úzkost", "úzkosti", F, "anxiety / anxieties"),
        n("nos", "nosy", MI, "nose / noses"),
        n("dech", null, MI, "breath"),
        n("vteřina", "vteřiny", F, "second / seconds"),
        n("ústa", null, N, "mouth (plural only: ta ústa)"),
        n("chvíle", "chvíle", F, "moment / moments")
    ),
    verbs = listOf(
        w("jmenovat se", "to be called"),
        w("posadit se", "to sit down (Posaďte se.)"),
        w("spěchat", "to hurry, to rush"),
        w("přivádět / přivést", "to bring (someone somewhere)"),
        w("kontrolovat / zkontrolovat", "to check"),
        w("zamykat / zamknout", "to lock (zamčený = locked)"),
        w("odcházet / odejít", "to leave"),
        w("vracet se / vrátit se", "to go back, to return"),
        w("opakovat (se)", "to repeat"),
        w("cítit (se)", "to feel"),
        w("mýt / umýt (si)", "to wash (si = one's own hands)"),
        w("trvat", "to last, to go on"),
        w("ovlivňovat / ovlivnit", "to affect"),
        w("fungovat", "to function"),
        w("bolet", "to hurt (Bolí mě ruce.)"),
        w("stát (koho co)", "to cost (stojí vás to energii)"),
        w("popisovat / popsat", "to describe"),
        w("pracovat (s + Instrumentál)", "to work (with)"),
        w("scházet se / sejít se", "to meet (regularly / once)"),
        w("ponořit se (do + Genitiv)", "to delve into, to dive into"),
        w("skrývat se", "to hide, to be behind"),
        w("soudit", "to judge"),
        w("učit / naučit", "to teach"),
        w("nadechnout se / vydechovat", "to breathe in / to breathe out"),
        w("zadržet", "to hold (zadržte dech = hold your breath)"),
        w("počítat", "to count"),
        w("zkoušet / zkusit", "to try"),
        w("ucítit", "to (start to) feel, to sense")
    ),
    prepositions = listOf(
        w("u (+ Genitiv)", "at (someone's place): u psychologa"),
        w("k / ke (+ Dativ)", "to, toward: ke mně, ke dveřím"),
        w("z (+ Genitiv)", "out of, from: z domu, z dětství"),
        w("do (+ Genitiv)", "to, into: do práce, do toho; up to: do čtyř"),
        w("kvůli (+ Dativ)", "because of: kvůli tomu"),
        w("o (+ Lokál)", "about: o vzpomínkách, o pocitech"),
        w("za (+ Instrumentál)", "behind: co se za tím skrývá"),
        w("na (+ Akuzativ)", "for (a time): na dvě vteřiny"),
        w("ve / v (+ Lokál)", "at, in: ve chvíli")
    ),
    conjunctions = listOf(
        A, ALE, NEBO,
        w("tak", "so (tak jsem nervózní)"),
        w("jestli", "whether, if (jestli jsou dveře zamčené)"),
        w("když", "when (když odcházíte)"),
        w("že", "that (mám pocit, že…)"),
        w("protože", "because"),
        w("než", "than (častější, než si myslíte)"),
        w("kdy", "when (relative: ve chvíli, kdy…)")
    )
)

@Composable
fun DialogueVocabSection(vocab: DialogueVocab) {
    Text(
        text = "Words Used In This Dialogue",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = ButtonBlue,
        modifier = Modifier.padding(top = 24.dp, bottom = 4.dp)
    )
    Text(
        text = "Nouns are in the Nominativ: singular / plural · ten / ta / to · gender.",
        fontSize = 13.sp,
        fontStyle = FontStyle.Italic,
        color = Color.Gray
    )
    if (vocab.nouns.isNotEmpty()) {
        VocabSubHeader("Nouns")
        vocab.nouns.forEach { VocabNounRow(it) }
    }
    if (vocab.verbs.isNotEmpty()) {
        VocabSubHeader("Verbs")
        vocab.verbs.forEach { VocabWordRow(it) }
    }
    if (vocab.prepositions.isNotEmpty()) {
        VocabSubHeader("Prepositions")
        vocab.prepositions.forEach { VocabWordRow(it) }
    }
    if (vocab.conjunctions.isNotEmpty()) {
        VocabSubHeader("Conjunctions")
        vocab.conjunctions.forEach { VocabWordRow(it) }
    }
}

@Composable
private fun VocabSubHeader(text: String) {
    Column(modifier = Modifier.padding(top = 14.dp, bottom = 2.dp)) {
        Text(text = text, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        HorizontalDivider(modifier = Modifier.padding(top = 2.dp))
    }
}

@Composable
private fun VocabNounRow(noun: VocabNoun) {
    val forms = when {
        noun.sg == null -> "${noun.pl} (plural only)"
        noun.pl == null -> "${noun.sg} / —"
        else -> "${noun.sg} / ${noun.pl}"
    }
    val demo = if (noun.sg == null) "${noun.gender.pluralDemo} (pl.)" else noun.gender.demo
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)) {
                append(forms)
            }
            withStyle(SpanStyle(fontSize = 14.sp, color = ButtonBlue, fontWeight = FontWeight.SemiBold)) {
                append("  ·  $demo")
            }
            withStyle(SpanStyle(fontSize = 14.sp, fontStyle = FontStyle.Italic, color = Color.Gray)) {
                append("  ·  ${noun.gender.label}")
            }
            withStyle(SpanStyle(fontSize = 15.sp, color = Color.DarkGray)) {
                append("  —  ${noun.english}")
            }
        },
        modifier = Modifier.padding(vertical = 3.dp)
    )
}

@Composable
private fun VocabWordRow(word: VocabWord) {
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)) {
                append(word.czech)
            }
            withStyle(SpanStyle(fontSize = 15.sp, color = Color.DarkGray)) {
                append("  —  ${word.english}")
            }
        },
        modifier = Modifier.padding(vertical = 3.dp)
    )
}
