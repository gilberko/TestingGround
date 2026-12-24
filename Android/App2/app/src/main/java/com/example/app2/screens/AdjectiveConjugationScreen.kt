package com.example.app2.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight

/** A degree word placed before the adjective. It never changes form there. */
private enum class Degree(val pt: String, val en: String) {
    MUITO("muito", "very"),
    POUCO("um pouco", "slightly"),
    BASTANTE("bastante", "fairly"),
    DEMASIADO("demasiado", "overly"),
    MESMO("mesmo", "really")
}

private data class AdjNoun(
    val sg: String,
    val pl: String,
    val en: String,
    val enPl: String,
    val degree: Degree
)

private class AdjectiveLesson(
    val en: String,
    val mSg: String,
    val fSg: String,
    val mPl: String,
    val fPl: String,
    val rule: String,
    val note: String = "",
    val masculine: List<AdjNoun>,
    val feminine: List<AdjNoun>
) {
    val key: String get() = mSg
}

private const val RULE_O = "Ends in -o: four different forms (-o, -a, -os, -as)."
private const val RULE_E = "Ends in -e: the same for masculine and feminine; only add -s in the plural."

private fun n(sg: String, pl: String, en: String, enPl: String, degree: Degree) =
    AdjNoun(sg, pl, en, enPl, degree)

/** Regular -o adjective. */
private fun adjO(
    en: String, pt: String, note: String = "",
    masculine: List<AdjNoun>, feminine: List<AdjNoun>
): AdjectiveLesson {
    val stem = pt.dropLast(1)
    return AdjectiveLesson(
        en, pt, stem + "a", stem + "os", stem + "as", RULE_O, note, masculine, feminine
    )
}

/** Regular -e adjective. */
private fun adjE(
    en: String, pt: String, note: String = "",
    masculine: List<AdjNoun>, feminine: List<AdjNoun>
) = AdjectiveLesson(en, pt, pt, pt + "s", pt + "s", RULE_E, note, masculine, feminine)

private val adjectiveLessons = listOf(
    adjE(
        "hot", "quente",
        masculine = listOf(
            n("café", "cafés", "coffee", "coffees", Degree.MUITO),
            n("dia", "dias", "day", "days", Degree.BASTANTE),
            n("forno", "fornos", "oven", "ovens", Degree.DEMASIADO)
        ),
        feminine = listOf(
            n("sopa", "sopas", "soup", "soups", Degree.MUITO),
            n("bebida", "bebidas", "drink", "drinks", Degree.POUCO),
            n("praia", "praias", "beach", "beaches", Degree.MESMO)
        )
    ),
    adjO(
        "cold", "frio",
        masculine = listOf(
            n("sumo", "sumos", "juice", "juices", Degree.MUITO),
            n("quarto", "quartos", "room", "rooms", Degree.POUCO),
            n("inverno", "invernos", "winter", "winters", Degree.BASTANTE)
        ),
        feminine = listOf(
            n("cerveja", "cervejas", "beer", "beers", Degree.MESMO),
            n("noite", "noites", "night", "nights", Degree.MUITO),
            n("casa", "casas", "house", "houses", Degree.DEMASIADO)
        )
    ),
    adjO(
        "fast", "rápido",
        masculine = listOf(
            n("carro", "carros", "car", "cars", Degree.MUITO),
            n("comboio", "comboios", "train", "trains", Degree.BASTANTE),
            n("computador", "computadores", "computer", "computers", Degree.MESMO)
        ),
        feminine = listOf(
            n("resposta", "respostas", "answer", "answers", Degree.MUITO),
            n("bicicleta", "bicicletas", "bicycle", "bicycles", Degree.BASTANTE),
            n("ligação", "ligações", "connection", "connections", Degree.MESMO)
        )
    ),
    adjO(
        "slow", "lento",
        masculine = listOf(
            n("autocarro", "autocarros", "bus", "buses", Degree.MUITO),
            n("elevador", "elevadores", "lift", "lifts", Degree.POUCO),
            n("empregado", "empregados", "waiter", "waiters", Degree.DEMASIADO)
        ),
        feminine = listOf(
            n("tartaruga", "tartarugas", "turtle", "turtles", Degree.MUITO),
            n("fila", "filas", "queue", "queues", Degree.MESMO),
            n("canção", "canções", "song", "songs", Degree.BASTANTE)
        )
    ),
    adjO(
        "tall / high", "alto",
        note = "Also means \"loud\" for sound: uma voz alta (a loud voice).",
        masculine = listOf(
            n("homem", "homens", "man", "men", Degree.MUITO),
            n("prédio", "prédios", "building", "buildings", Degree.BASTANTE),
            n("muro", "muros", "wall", "walls", Degree.DEMASIADO)
        ),
        feminine = listOf(
            n("mulher", "mulheres", "woman", "women", Degree.MUITO),
            n("árvore", "árvores", "tree", "trees", Degree.MESMO),
            n("montanha", "montanhas", "mountain", "mountains", Degree.BASTANTE)
        )
    ),
    adjO(
        "thin", "fino",
        note = "Use fino for things. For people and animals say magro: um rapaz magro, uma rapariga magra, uns rapazes magros, umas raparigas magras.",
        masculine = listOf(
            n("livro", "livros", "book", "books", Degree.BASTANTE),
            n("tecido", "tecidos", "fabric", "fabrics", Degree.MUITO),
            n("fio", "fios", "thread", "threads", Degree.MESMO)
        ),
        feminine = listOf(
            n("fatia", "fatias", "slice", "slices", Degree.MUITO),
            n("folha", "folhas", "sheet", "sheets", Degree.BASTANTE),
            n("parede", "paredes", "wall", "walls", Degree.DEMASIADO)
        )
    ),
    adjO(
        "thick", "grosso",
        note = "Use espesso for thick liquids: um molho espesso (a thick sauce). Said of a person, grosso can mean rude; for \"fat\" use gordo.",
        masculine = listOf(
            n("cobertor", "cobertores", "blanket", "blankets", Degree.MUITO),
            n("dicionário", "dicionários", "dictionary", "dictionaries", Degree.BASTANTE),
            n("tronco", "troncos", "trunk", "trunks", Degree.MESMO)
        ),
        feminine = listOf(
            n("corda", "cordas", "rope", "ropes", Degree.MUITO),
            n("fatia", "fatias", "slice", "slices", Degree.DEMASIADO),
            n("camisola", "camisolas", "sweater", "sweaters", Degree.BASTANTE)
        )
    ),
    adjO(
        "white", "branco",
        masculine = listOf(
            n("gato", "gatos", "cat", "cats", Degree.MUITO),
            n("carro", "carros", "car", "cars", Degree.MESMO),
            n("vestido", "vestidos", "dress", "dresses", Degree.BASTANTE)
        ),
        feminine = listOf(
            n("camisa", "camisas", "shirt", "shirts", Degree.MUITO),
            n("casa", "casas", "house", "houses", Degree.MESMO),
            n("flor", "flores", "flower", "flowers", Degree.BASTANTE)
        )
    ),
    adjO(
        "black", "preto",
        masculine = listOf(
            n("cão", "cães", "dog", "dogs", Degree.MUITO),
            n("sapato", "sapatos", "shoe", "shoes", Degree.MESMO),
            n("casaco", "casacos", "coat", "coats", Degree.BASTANTE)
        ),
        feminine = listOf(
            n("mala", "malas", "bag", "bags", Degree.MUITO),
            n("saia", "saias", "skirt", "skirts", Degree.MESMO),
            n("cadeira", "cadeiras", "chair", "chairs", Degree.BASTANTE)
        )
    ),
    adjO(
        "red", "vermelho",
        note = "Encarnado is also used for red in Portugal. Red wine is vinho tinto, never \"vermelho\".",
        masculine = listOf(
            n("tomate", "tomates", "tomato", "tomatoes", Degree.MUITO),
            n("carro", "carros", "car", "cars", Degree.MESMO),
            n("lenço", "lenços", "scarf", "scarves", Degree.BASTANTE)
        ),
        feminine = listOf(
            n("maçã", "maçãs", "apple", "apples", Degree.MUITO),
            n("rosa", "rosas", "rose", "roses", Degree.MESMO),
            n("porta", "portas", "door", "doors", Degree.DEMASIADO)
        )
    ),
    AdjectiveLesson(
        "blue", "azul", "azul", "azuis", "azuis",
        rule = "Ends in -l: the same for masculine and feminine; in the plural -ul becomes -uis.",
        masculine = listOf(
            n("olho", "olhos", "eye", "eyes", Degree.MUITO),
            n("chapéu", "chapéus", "hat", "hats", Degree.BASTANTE),
            n("barco", "barcos", "boat", "boats", Degree.MESMO)
        ),
        feminine = listOf(
            n("camisola", "camisolas", "sweater", "sweaters", Degree.MUITO),
            n("caneta", "canetas", "pen", "pens", Degree.BASTANTE),
            n("piscina", "piscinas", "pool", "pools", Degree.MESMO)
        )
    ),
    adjO(
        "yellow", "amarelo",
        masculine = listOf(
            n("limão", "limões", "lemon", "lemons", Degree.MUITO),
            n("elétrico", "elétricos", "tram", "trams", Degree.MESMO),
            n("girassol", "girassóis", "sunflower", "sunflowers", Degree.BASTANTE)
        ),
        feminine = listOf(
            n("banana", "bananas", "banana", "bananas", Degree.MUITO),
            n("folha", "folhas", "leaf", "leaves", Degree.POUCO),
            n("parede", "paredes", "wall", "walls", Degree.DEMASIADO)
        )
    ),
    AdjectiveLesson(
        "orange", "laranja", "laranja", "laranja", "laranja",
        rule = "Invariable: this colour comes from a noun (the fruit), so it never changes. Only the noun shows the plural.",
        note = "Cor de laranja means the same and is also invariable: uns casacos cor de laranja.",
        masculine = listOf(
            n("casaco", "casacos", "coat", "coats", Degree.MUITO),
            n("balão", "balões", "balloon", "balloons", Degree.BASTANTE),
            n("barco", "barcos", "boat", "boats", Degree.MESMO)
        ),
        feminine = listOf(
            n("abóbora", "abóboras", "pumpkin", "pumpkins", Degree.MUITO),
            n("toalha", "toalhas", "towel", "towels", Degree.BASTANTE),
            n("parede", "paredes", "wall", "walls", Degree.DEMASIADO)
        )
    ),
    adjE(
        "green", "verde",
        note = "Verde also means unripe: uma banana verde.",
        masculine = listOf(
            n("olho", "olhos", "eye", "eyes", Degree.MUITO),
            n("jardim", "jardins", "garden", "gardens", Degree.BASTANTE),
            n("sapo", "sapos", "toad", "toads", Degree.MESMO)
        ),
        feminine = listOf(
            n("alface", "alfaces", "lettuce", "lettuces", Degree.MUITO),
            n("planta", "plantas", "plant", "plants", Degree.MESMO),
            n("garrafa", "garrafas", "bottle", "bottles", Degree.BASTANTE)
        )
    ),
    adjO(
        "purple", "roxo",
        note = "Lápis is the same in singular and plural, so the article and adjective show the number.",
        masculine = listOf(
            n("vestido", "vestidos", "dress", "dresses", Degree.MUITO),
            n("figo", "figos", "fig", "figs", Degree.BASTANTE),
            n("lápis", "lápis", "pencil", "pencils", Degree.MESMO)
        ),
        feminine = listOf(
            n("beringela", "beringelas", "aubergine", "aubergines", Degree.MUITO),
            n("uva", "uvas", "grape", "grapes", Degree.BASTANTE),
            n("flor", "flores", "flower", "flowers", Degree.MESMO)
        )
    ),
    adjO(
        "silver", "prateado",
        note = "Prateado is the colour. Made of silver is de prata, which never changes: uns anéis de prata.",
        masculine = listOf(
            n("anel", "anéis", "ring", "rings", Degree.MUITO),
            n("relógio", "relógios", "watch", "watches", Degree.BASTANTE),
            n("carro", "carros", "car", "cars", Degree.MESMO)
        ),
        feminine = listOf(
            n("colher", "colheres", "spoon", "spoons", Degree.MUITO),
            n("moeda", "moedas", "coin", "coins", Degree.BASTANTE),
            n("mala", "malas", "bag", "bags", Degree.MESMO)
        )
    ),
    adjE(
        "smart", "inteligente",
        note = "Esperto / esperta is also common: clever, quick-witted, sometimes sly.",
        masculine = listOf(
            n("aluno", "alunos", "student", "students", Degree.MUITO),
            n("rapaz", "rapazes", "boy", "boys", Degree.BASTANTE),
            n("cão", "cães", "dog", "dogs", Degree.MESMO)
        ),
        feminine = listOf(
            n("menina", "meninas", "girl", "girls", Degree.MUITO),
            n("professora", "professoras", "teacher", "teachers", Degree.BASTANTE),
            n("decisão", "decisões", "decision", "decisions", Degree.MESMO)
        )
    ),
    adjO(
        "stupid", "estúpido",
        note = "Said to a person this is an insult; in Portugal it can also mean rude.",
        masculine = listOf(
            n("erro", "erros", "mistake", "mistakes", Degree.MUITO),
            n("filme", "filmes", "film", "films", Degree.BASTANTE),
            n("comentário", "comentários", "comment", "comments", Degree.MESMO)
        ),
        feminine = listOf(
            n("ideia", "ideias", "idea", "ideas", Degree.MUITO),
            n("pergunta", "perguntas", "question", "questions", Degree.POUCO),
            n("piada", "piadas", "joke", "jokes", Degree.DEMASIADO)
        )
    ),
    adjO(
        "lazy", "preguiçoso",
        note = "Pronunciation: the stressed o is closed in preguiçoso but open in preguiçosa, preguiçosos and preguiçosas.",
        masculine = listOf(
            n("gato", "gatos", "cat", "cats", Degree.MUITO),
            n("aluno", "alunos", "student", "students", Degree.POUCO),
            n("irmão", "irmãos", "brother", "brothers", Degree.DEMASIADO)
        ),
        feminine = listOf(
            n("gata", "gatas", "female cat", "female cats", Degree.MUITO),
            n("aluna", "alunas", "female student", "female students", Degree.POUCO),
            n("irmã", "irmãs", "sister", "sisters", Degree.BASTANTE)
        )
    ),
    adjE(
        "efficient", "eficiente",
        masculine = listOf(
            n("método", "métodos", "method", "methods", Degree.MUITO),
            n("motor", "motores", "engine", "engines", Degree.BASTANTE),
            n("trabalhador", "trabalhadores", "worker", "workers", Degree.MESMO)
        ),
        feminine = listOf(
            n("equipa", "equipas", "team", "teams", Degree.MUITO),
            n("empresa", "empresas", "company", "companies", Degree.BASTANTE),
            n("solução", "soluções", "solution", "solutions", Degree.MESMO)
        )
    ),
    adjO(
        "weird", "estranho",
        note = "Esquisito / esquisita also means weird (or fussy, picky). It does not mean \"exquisite\".",
        masculine = listOf(
            n("barulho", "barulhos", "noise", "noises", Degree.MUITO),
            n("sonho", "sonhos", "dream", "dreams", Degree.BASTANTE),
            n("vizinho", "vizinhos", "neighbour", "neighbours", Degree.POUCO)
        ),
        feminine = listOf(
            n("história", "histórias", "story", "stories", Degree.MUITO),
            n("pessoa", "pessoas", "person", "people", Degree.BASTANTE),
            n("sensação", "sensações", "feeling", "feelings", Degree.MESMO)
        )
    ),
    adjO(
        "funny", "engraçado",
        masculine = listOf(
            n("filme", "filmes", "film", "films", Degree.MUITO),
            n("palhaço", "palhaços", "clown", "clowns", Degree.BASTANTE),
            n("ator", "atores", "actor", "actors", Degree.MESMO)
        ),
        feminine = listOf(
            n("piada", "piadas", "joke", "jokes", Degree.MUITO),
            n("história", "histórias", "story", "stories", Degree.BASTANTE),
            n("criança", "crianças", "child", "children", Degree.MESMO)
        )
    ),
    AdjectiveLesson(
        "scary", "assustador", "assustadora", "assustadores", "assustadoras",
        rule = "Ends in -or: add -a for feminine, -es for masculine plural, -as for feminine plural.",
        note = "Scary is assustador; scared is assustado / assustada.",
        masculine = listOf(
            n("filme", "filmes", "film", "films", Degree.MUITO),
            n("palhaço", "palhaços", "clown", "clowns", Degree.POUCO),
            n("barulho", "barulhos", "noise", "noises", Degree.BASTANTE)
        ),
        feminine = listOf(
            n("máscara", "máscaras", "mask", "masks", Degree.MUITO),
            n("noite", "noites", "night", "nights", Degree.BASTANTE),
            n("casa", "casas", "house", "houses", Degree.MESMO)
        )
    ),
    adjO(
        "boring", "aborrecido",
        note = "Ser aborrecido = to be boring; estar aborrecido = to be bored or annoyed. Chato / chata is the colloquial word for boring.",
        masculine = listOf(
            n("discurso", "discursos", "speech", "speeches", Degree.MUITO),
            n("livro", "livros", "book", "books", Degree.POUCO),
            n("jogo", "jogos", "game", "games", Degree.MESMO)
        ),
        feminine = listOf(
            n("aula", "aulas", "class", "classes", Degree.MUITO),
            n("reunião", "reuniões", "meeting", "meetings", Degree.DEMASIADO),
            n("tarde", "tardes", "afternoon", "afternoons", Degree.BASTANTE)
        )
    ),
    adjE(
        "interesting", "interessante",
        masculine = listOf(
            n("livro", "livros", "book", "books", Degree.MUITO),
            n("artigo", "artigos", "article", "articles", Degree.BASTANTE),
            n("museu", "museus", "museum", "museums", Degree.MESMO)
        ),
        feminine = listOf(
            n("conversa", "conversas", "conversation", "conversations", Degree.MUITO),
            n("viagem", "viagens", "trip", "trips", Degree.BASTANTE),
            n("cidade", "cidades", "city", "cities", Degree.MESMO)
        )
    )
)

private val degreeWords = listOf(
    DictWord("muito", "very", "uma casa muito alta"),
    DictWord("um pouco", "a bit, slightly", "uma sopa um pouco fria"),
    DictWord("bastante", "quite, fairly", "uns livros bastante interessantes"),
    DictWord("demasiado", "too, overly", "umas fatias demasiado grossas"),
    DictWord("mesmo", "really (informal)", "umas praias mesmo quentes")
)

private val muitoBeforeNoun = listOf(
    DictWord("muito café", "a lot of coffee"),
    DictWord("muita água", "a lot of water"),
    DictWord("muitos livros", "many books"),
    DictWord("muitas casas", "many houses")
)

@Composable
fun AdjectiveConjugationScreen(onBack: () -> Unit, onAdjective: (String) -> Unit) {
    DictScreenScaffold(title = "Adjective Conjugation", onBack = onBack) {
        item {
            DictCardShell("How Adjectives Change") {
                LessonText("The adjective normally comes after the noun and copies its gender and number: o gato preto, a gata preta, os gatos pretos, as gatas pretas.")
                LessonText("For a mixed group, use the masculine plural: o gato e a gata são pretos.")
            }
        }
        item {
            DictCategoryCard(
                "Before an Adjective: Never Changes",
                degreeWords,
                headerNote = "Only the noun and the adjective change; the quantifier stays the same."
            )
        }
        item {
            DictCategoryCard(
                "Before a Noun: Muito Changes",
                muitoBeforeNoun,
                headerNote = "Compare: muitas casas (many houses) and casas muito altas (very tall houses)."
            )
        }
        item {
            BlackButtonGrid(
                adjectiveLessons.map { lesson ->
                    "${lesson.mSg}\n${lesson.en}" to { onAdjective(lesson.key) }
                }
            )
        }
    }
}

@Composable
fun AdjectiveDetailScreen(adjectiveKey: String, onBack: () -> Unit) {
    val lesson = adjectiveLessons.first { it.key == adjectiveKey }
    DictScreenScaffold(title = "${lesson.mSg} — ${lesson.en}", onBack = onBack) {
        item {
            DictCardShell("Forms", headerNote = lesson.rule) {
                FormsRow("", "Singular", "Plural", header = true)
                FormsRow("Masculine", lesson.mSg, lesson.mPl)
                FormsRow("Feminine", lesson.fSg, lesson.fPl)
                if (lesson.note.isNotEmpty()) LessonText(lesson.note)
            }
        }
        items(lesson.masculine) { NounCard(lesson, it, feminine = false) }
        items(lesson.feminine) { NounCard(lesson, it, feminine = true) }
    }
}

@Composable
private fun NounCard(lesson: AdjectiveLesson, noun: AdjNoun, feminine: Boolean) {
    val adjSg = if (feminine) lesson.fSg else lesson.mSg
    val adjPl = if (feminine) lesson.fPl else lesson.mPl
    val the = if (feminine) "a" to "as" else "o" to "os"
    val some = if (feminine) "uma" to "umas" else "um" to "uns"
    val adjEn = lesson.en.substringBefore(" /")
    val degree = noun.degree

    DictCardShell("${noun.sg} (${if (feminine) "f" else "m"}) — ${noun.en}") {
        DictWordRow(DictWord("${the.first} ${noun.sg} $adjSg", "the $adjEn ${noun.en}"))
        DictWordRow(DictWord("${the.second} ${noun.pl} $adjPl", "the $adjEn ${noun.enPl}"))
        DictWordRow(
            DictWord(
                "${some.first} ${noun.sg} ${degree.pt} $adjSg",
                "${if (degree == Degree.DEMASIADO) "an" else "a"} ${degree.en} $adjEn ${noun.en}"
            )
        )
        DictWordRow(
            DictWord(
                "${some.second} ${noun.pl} ${degree.pt} $adjPl",
                "some ${degree.en} $adjEn ${noun.enPl}"
            )
        )
    }
}

@Composable
private fun FormsRow(label: String, singular: String, plural: String, header: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(1f)
        )
        listOf(singular, plural).forEach { cell ->
            Text(
                cell,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (header) FontWeight.SemiBold else null,
                fontStyle = if (header) null else FontStyle.Italic,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
internal fun LessonText(text: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text, style = MaterialTheme.typography.bodyMedium)
    }
}
