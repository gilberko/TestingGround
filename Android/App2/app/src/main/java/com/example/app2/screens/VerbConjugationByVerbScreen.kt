package com.example.app2.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.example.app2.data.model.Subject
import com.example.app2.data.model.Tense
import com.example.app2.data.model.Verb
import com.example.app2.data.model.isIrregular
import com.example.app2.data.repository.VerbRepository
import com.example.app2.quiz.VerbForms
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** [infinitive] is what the user sees; a trailing "-se" marks a reflexive verb built from its base verb. */
private data class ExampleVerb(
    val infinitive: String,
    val en: String,
    val note: String = "",
    val participleAgrees: Boolean = true
) {
    val reflexive: Boolean get() = infinitive.endsWith("-se")
    val base: String get() = infinitive.removeSuffix("-se")
}

private const val G_TO_GU = "Regular, with a spelling change: g becomes gu before e (liguei, ligue) to keep the hard g sound."

private class VerbCategory(val title: String, val verbs: List<ExampleVerb>)

private val verbCategories = listOf(
    VerbCategory("Being & Becoming", listOf(
        ExampleVerb("ser", "to be (permanent)", "Ser and ir share the same forms in the perfeito, mais-que-perfeito and the past and future conjunctive: fui, fora, fosse, for.", participleAgrees = false),
        ExampleVerb("estar", "to be (temporary)", "In speech, estou, está and estava are usually shortened to 'tou, 'tá and 'tava.", participleAgrees = false),
        ExampleVerb("ficar", "to stay / become", "Stay: fico em casa. Become: ficou triste. Be located: o banco fica ali. Spelling change: c becomes qu before e (fiquei, fique).", participleAgrees = false),
        ExampleVerb("tornar-se", "to become", "For a lasting change: tornou-se médico. For moods and reactions use ficar: ficou zangado. Tornar a + infinitive = to do again.", participleAgrees = false),
        ExampleVerb("comportar-se", "to behave", "Portar-se is just as common: porta-te bem! Well behaved is bem comportado / comportada.")
    )),
    VerbCategory("Movement", listOf(
        ExampleVerb("ir", "to go", "Ir and ser share the same forms in the perfeito, mais-que-perfeito and the past and future conjunctive: fui, fora, fosse, for.", participleAgrees = false),
        ExampleVerb("vir", "to come", "Vimos = we come; viemos = we came. The gerund and the participle are both vindo."),
        ExampleVerb("sair", "to go out / leave", participleAgrees = false),
        ExampleVerb("andar", "to walk", "Andar a + infinitive = to have been doing something lately: ando a estudar português.", participleAgrees = false),
        ExampleVerb("correr", "to run"),
        ExampleVerb("parar", "to stop"),
        ExampleVerb("conduzir", "to drive", "Irregular only in ele conduz and tu conduz! (imperative), with no final -e. In Brazil: dirigir."),
        ExampleVerb("sentar-se", "to sit down", "To be sitting is estar sentado / sentada."),
        ExampleVerb("levantar-se", "to stand up / get up", "To be standing is estar de pé.")
    )),
    VerbCategory("Giving, Getting & Taking", listOf(
        ExampleVerb("dar", "to give"),
        ExampleVerb("receber", "to receive"),
        ExampleVerb("enviar", "to send", "Mandar is the common informal alternative: manda-me uma mensagem."),
        ExampleVerb("mandar", "to send / order", "The everyday word for send: manda-me uma mensagem. Also to give orders: quem manda aqui?"),
        ExampleVerb("trazer", "to bring"),
        ExampleVerb("levar", "to take (along)", "Levar = take something or someone away from here; trazer = bring here. Also for time: leva uma hora."),
        ExampleVerb("tomar", "to take / have", "Tomar banho, tomar um medicamento, tomar o pequeno-almoço, tomar uma decisão."),
        ExampleVerb("tirar", "to take off / out", "Tirar o casaco (take off your coat), tirar uma fotografia (take a photo)."),
        ExampleVerb("apanhar", "to pick up / catch", "Apanhar = pick up off the floor, or catch a bus. To go and fetch someone is ir buscar; to pick up the phone is atender."),
        ExampleVerb("atirar", "to throw", "To throw away is deitar fora: deita isso fora."),
        ExampleVerb("obter", "to get / obtain", "Obter is formal and follows ter. In everyday speech use arranjar (get hold of), conseguir (manage to get) or receber (receive)."),
        ExampleVerb("arranjar", "to get / fix", "Arranjar um emprego (get a job), arranjar o carro (fix the car), arranjar-se (get ready).")
    )),
    VerbCategory("Thinking & Learning", listOf(
        ExampleVerb("saber", "to know (facts, skills)", "Facts: sei a resposta. Skills: sei nadar. In the perfeito, soube usually means found out. For people and places use conhecer."),
        ExampleVerb("conhecer", "to know (people, places)", "Conheço a Ana; conheço Lisboa. In the perfeito, conheci usually means met. Spelling change: c becomes ç before o and a (conheço, conheça)."),
        ExampleVerb("pensar", "to think", "Pensar em = think about. For opinions, achar is more common."),
        ExampleVerb("achar", "to think / find", "Achar gives an opinion: acho que sim (I think so)."),
        ExampleVerb("ver", "to see", "Careful: the future conjunctive of ver is vir (quando eu vir = when I see)."),
        ExampleVerb("escolher", "to choose"),
        ExampleVerb("decidir", "to decide", "Decidir + infinitive, with no preposition: decidi ficar. Decidir-se por = settle on."),
        ExampleVerb("aprender", "to learn"),
        ExampleVerb("ensinar", "to teach")
    )),
    VerbCategory("Speaking", listOf(
        ExampleVerb("falar", "to speak"),
        ExampleVerb("perguntar", "to ask (a question)", "Perguntar = ask for information. To ask for something, use pedir."),
        ExampleVerb("pedir", "to ask for / order", "Pedir = request something. To ask a question, use perguntar."),
        ExampleVerb("responder", "to answer")
    )),
    VerbCategory("Daily Life", listOf(
        ExampleVerb("comer", "to eat"),
        ExampleVerb("beber", "to drink"),
        ExampleVerb("dormir", "to sleep", participleAgrees = false),
        ExampleVerb("abrir", "to open", "Regular except for the participle: aberto."),
        ExampleVerb("fechar", "to close"),
        ExampleVerb("ligar", "to turn on / call", G_TO_GU),
        ExampleVerb("desligar", "to turn off / hang up", G_TO_GU)
    )),
    VerbCategory("Doing & Arranging", listOf(
        ExampleVerb("fazer", "to do / make", "Also for elapsed time and weather: faz dois anos, faz frio. Farei and faria drop the -ze-."),
        ExampleVerb("trabalhar", "to work"),
        ExampleVerb("começar", "to start", "Regular, with a spelling change: ç becomes c before e (comecei, comece)."),
        ExampleVerb("acabar", "to finish", "Terminar is a synonym. Acabar de + infinitive = to have just done: acabei de comer."),
        ExampleVerb("organizar", "to organise / arrange", "Arrange an event or put things in order: organizar uma festa."),
        ExampleVerb("arrumar", "to tidy / put away", "Arrumar o quarto (tidy the bedroom)."),
        ExampleVerb("marcar", "to book / schedule", "Arrange an appointment: marcar uma consulta. Also to score: marcar um golo. Spelling change: c becomes qu before e (marquei, marque)."),
        ExampleVerb("combinar", "to arrange (with someone)", "Agree on a plan: combinámos às oito. Está combinado! = It's a deal!")
    )),
    VerbCategory("Winning & Playing", listOf(
        ExampleVerb("ganhar", "to win / earn", "The participle is ganho, used with both ter and ser."),
        ExampleVerb("vencer", "to defeat / win", "More formal than ganhar, and it can take the opponent as object: vencemos o Porto. Spelling change: c becomes ç before o and a (venço, vença)."),
        ExampleVerb("perder", "to lose", "Irregular only in perco and the forms built on it (perca, percas...)."),
        ExampleVerb("brincar", "to play / joke", "Regular, with a spelling change: c becomes qu before e (brinquei, brinque). For sports use jogar; for instruments use tocar.", participleAgrees = false)
    ))
)

private val exampleVerbs = verbCategories.flatMap { it.verbs }

/** "ele está a saber" and the like are not natural models, so these get a neutral example instead. */
private val noProgressiveExample = setOf("estar", "ir", "saber")

private data class TenseSection(val title: String, val note: String, val tense: Tense)

private val indicativeSections = listOf(
    TenseSection("Present Indicative", "Presente do Indicativo", Tense.INDICATIVO_PRESENTE),
    TenseSection("Imperfeito", "Pretérito Imperfeito — used to do / was doing", Tense.INDICATIVO_PRETERITO_IMPERFEITO),
    TenseSection("Perfeito", "Pretérito Perfeito — did, a completed action", Tense.INDICATIVO_PRETERITO_PERFEITO)
)

private val futureSections = listOf(
    TenseSection("Future Indicative", "Futuro do Indicativo — will do. In speech, ir + infinitive is more common.", Tense.INDICATIVO_FUTURO),
    TenseSection("Conditional", "Condicional — would do", Tense.INDICATIVO_CONDICIONAL)
)

private val conjunctiveSections = listOf(
    TenseSection("Conjunctive Present", "Presente do Conjuntivo — after que: quero que...", Tense.CONJUNTIVO_PRESENTE),
    TenseSection("Conjunctive Past", "Imperfeito do Conjuntivo — after se: if I did...", Tense.CONJUNTIVO_PRETERITO_IMPERFEITO),
    TenseSection("Conjunctive Future", "Futuro do Conjuntivo — after se / quando: when I do...", Tense.CONJUNTIVO_FUTURO)
)

private val reflexivePronouns = mapOf(
    Subject.EU to "me", Subject.TU to "te", Subject.ELE to "se",
    Subject.NOS to "nos", Subject.VOS to "vos", Subject.ELES to "se"
)

/** Imperfeito of ter, the auxiliary of the spoken mais-que-perfeito. */
private val terImperfeito = mapOf(
    Subject.EU to "tinha", Subject.TU to "tinhas", Subject.ELE to "tinha",
    Subject.NOS to "tínhamos", Subject.VOS to "tínheis", Subject.ELES to "tinham"
)

/** Pronoun after the verb: sento-me. The nós form drops its final -s: sentamo-nos. */
private fun enclitic(form: String, subject: Subject): String {
    val stem = if (subject == Subject.NOS) form.removeSuffix("s") else form
    return "$stem-${reflexivePronouns.getValue(subject)}"
}

private fun exampleForms(entry: ExampleVerb, verb: Verb, tense: Tense): Map<Subject, String> {
    val forms = formsForTense(verb.conjugations, tense).orEmpty()
    if (!entry.reflexive) return forms
    return forms.mapValues { (subject, form) ->
        val pronoun = reflexivePronouns.getValue(subject)
        when (tense) {
            // Pronoun inside the verb: sentar-me-ei
            Tense.INDICATIVO_FUTURO, Tense.INDICATIVO_CONDICIONAL ->
                "${verb.infinitive}-$pronoun-${form.removePrefix(verb.infinitive)}"
            // que, se, quando and most prepositions pull the pronoun in front
            Tense.CONJUNTIVO_PRESENTE, Tense.CONJUNTIVO_PRETERITO_IMPERFEITO, Tense.CONJUNTIVO_FUTURO,
            Tense.INFINITIVO_PESSOAL ->
                "$pronoun $form"
            // so does não
            Tense.IMPERATIVO_NEGATIVO -> "não $pronoun ${form.removePrefix("não ")}"
            else -> enclitic(form, subject)
        }
    }
}

private fun compoundPluperfect(entry: ExampleVerb, participle: String): Map<Subject, String> =
    terImperfeito.mapValues { (subject, aux) ->
        "${if (entry.reflexive) enclitic(aux, subject) else aux} $participle"
    }

@Composable
private fun rememberVerbs(): List<Verb>? {
    val context = LocalContext.current
    val verbs by produceState<List<Verb>?>(initialValue = null) {
        value = withContext(Dispatchers.IO) { VerbRepository(context).verbs }
    }
    return verbs
}

@Composable
fun VerbConjugationByVerbScreen(onBack: () -> Unit, onVerb: (String) -> Unit) {
    val verbs = rememberVerbs()
    val title = "Verb Conjugation by Verb"
    // The tabbed page is only composed once loaded, so its scroll position survives coming back from a verb
    if (verbs == null) {
        DictScreenScaffold(title = title, onBack = onBack) { item { CircularProgressIndicator() } }
        return
    }
    TabbedDictScaffold(
        title = title,
        onBack = onBack,
        tabs = verbCategories.map { category ->
            DictTab(category.title) {
                Text(category.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                BlackButtonGrid(
                    category.verbs.map { entry ->
                        val irregular = verbs.first { it.infinitive == entry.base }.isIrregular
                        val type = if (irregular) "irregular" else "regular"
                        "${entry.infinitive}\n${entry.en}\n($type)" to { onVerb(entry.infinitive) }
                    }
                )
            }
        }
    )
}

@Composable
fun VerbConjugationDetailScreen(infinitive: String, onBack: () -> Unit) {
    val entry = exampleVerbs.first { it.infinitive == infinitive }
    val verb = rememberVerbs()?.first { it.infinitive == entry.base }

    DictScreenScaffold(title = "${entry.infinitive} — ${entry.en}", onBack = onBack) {
        if (verb == null) {
            item { CircularProgressIndicator() }
            return@DictScreenScaffold
        }
        val participle = VerbForms.pastParticiple(verb)

        item {
            DictCardShell(if (verb.isIrregular) "Irregular Verb" else "Regular Verb") {
                if (entry.note.isNotEmpty()) LessonText(entry.note)
                if (entry.reflexive) {
                    LessonText("Reflexive: the pronoun (me, te, se, nos, vos, se) follows the verb with a hyphen. It moves in front after não, que, se, quando and most prepositions, and goes inside the verb in the future and conditional.")
                }
                LessonText("Você and vocês take the ele / eles forms. Vós is rarely used today outside the north of Portugal and religious or formal texts; use vocês.")
            }
        }
        indicativeSections.forEach { section -> item { TenseCard(section, entry, verb) } }
        item {
            DictCardShell(
                "Mais-que-perfeito",
                headerNote = "Had done. People say the compound form; the simple form is literary."
            ) {
                PairRows(
                    "Compound (spoken)", compoundPluperfect(entry, participle),
                    "Simple (literary)", exampleForms(entry, verb, Tense.INDICATIVO_PRETERITO_MAIS_QUE_PERFEITO)
                )
            }
        }
        futureSections.forEach { section -> item { TenseCard(section, entry, verb) } }
        conjunctiveSections.forEach { section -> item { TenseCard(section, entry, verb) } }
        item { PersonalInfinitiveCard(entry, verb) }
        item {
            DictCardShell("Imperative", headerNote = "Imperativo — commands. There is no eu form.") {
                PairRows(
                    "Positive", exampleForms(entry, verb, Tense.IMPERATIVO_AFIRMATIVO),
                    "Negative", exampleForms(entry, verb, Tense.IMPERATIVO_NEGATIVO)
                )
            }
        }
        item { ParticipleCard(entry, participle) }
        item { GerundCard(entry, VerbForms.gerund(verb)) }
    }
}

@Composable
private fun TenseCard(section: TenseSection, entry: ExampleVerb, verb: Verb) {
    DictCardShell(section.title, headerNote = section.note) {
        exampleForms(entry, verb, section.tense).forEach { (subject, form) ->
            FormRow(subject.displayLabel, form)
        }
    }
}

@Composable
private fun PersonalInfinitiveCard(entry: ExampleVerb, verb: Verb) {
    val forms = exampleForms(entry, verb, Tense.INFINITIVO_PESSOAL)
    val sameAsFuture = forms == exampleForms(entry, verb, Tense.CONJUNTIVO_FUTURO)
    DictCardShell(
        "Personal Infinitive",
        headerNote = "Infinitivo Pessoal — after para, sem, antes de, depois de, até, ao: for me to do, for you to do..."
    ) {
        forms.forEach { (subject, form) -> FormRow(subject.displayLabel, form) }
        LessonText(
            if (sameAsFuture) "For this verb the forms look the same as the conjunctive future. The word before tells you which it is: para, sem, antes de = personal infinitive; se, quando = conjunctive future."
            else "Not the same as the conjunctive future of this verb: compare para tu ${forms[Subject.TU]} with quando tu ${exampleForms(entry, verb, Tense.CONJUNTIVO_FUTURO)[Subject.TU]}."
        )
        if (entry.reflexive) {
            LessonText("The pronoun goes in front after most prepositions (para nos ${verb.conjugations.infinitivoPessoal?.nos}), but follows the verb after ao: ao ${enclitic(verb.conjugations.infinitivoPessoal?.nos.orEmpty(), Subject.NOS)}.")
        }
    }
}

@Composable
private fun PairRows(
    firstTitle: String, first: Map<Subject, String>,
    secondTitle: String, second: Map<Subject, String>
) {
    FormRow("", firstTitle, secondTitle, header = true)
    first.forEach { (subject, form) ->
        FormRow(subject.displayLabel, form, second[subject].orEmpty())
    }
}

@Composable
private fun FormRow(label: String, first: String, second: String? = null, header: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(1f)
        )
        listOfNotNull(first, second).forEach { cell ->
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
private fun ParticipleCard(entry: ExampleVerb, participle: String) {
    DictCardShell("Passive Participle", headerNote = "Particípio Passado — $participle") {
        if (entry.participleAgrees) {
            val stem = participle.dropLast(1)
            LessonText("Changes for gender and number: YES, after ser or estar, or when used as an adjective.")
            FormRow("", "Singular", "Plural", header = true)
            FormRow("Masculine", participle, stem + "os")
            FormRow("Feminine", stem + "a", stem + "as")
            LessonText("After ter it never changes: ela tinha-se / eles tinham-se $participle.".takeIf { entry.reflexive }
                ?: "After ter it never changes: ele tinha $participle, elas tinham $participle.")
        } else {
            LessonText("Changes for gender and number: NO. This verb's participle is normally used only after ter, where it stays the same: ele tinha $participle, elas tinham $participle.")
        }
    }
}

@Composable
private fun GerundCard(entry: ExampleVerb, gerund: String) {
    val shown = if (entry.reflexive) "$gerund-se" else gerund
    DictCardShell("Gerund", headerNote = "Gerúndio — $shown") {
        LessonText("Changes for gender and number: NO. It is always $gerund, for every person.")
        if (entry.reflexive) {
            LessonText("Only the pronoun changes: $gerund-me, $gerund-te, $gerund-se, $gerund-nos, $gerund-vos.")
        }
        if (entry.base !in noProgressiveExample) {
            LessonText("For an action in progress, European Portuguese normally uses estar a + infinitive: ele está a ${entry.infinitive}. The gerund (está $shown) is Brazilian and also heard in the south of Portugal.")
        } else {
            LessonText("For an action in progress, European Portuguese normally uses estar a + infinitive: ele está a falar, rather than the Brazilian está falando.")
        }
    }
}
