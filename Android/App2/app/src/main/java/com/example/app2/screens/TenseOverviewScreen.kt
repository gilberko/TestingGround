package com.example.app2.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

/** In [pt], only the form the tab teaches is marked **bold**, even when other verbs are present. */
private class OverviewExample(val pt: String, val en: String, val why: String)

private class OverviewGroup(val title: String, val examples: List<OverviewExample>, val intro: String = "")

private class OverviewTopic(
    val tab: String,
    val title: String,
    val ptName: String,
    val whenToUse: List<String>,
    val groups: List<OverviewGroup>,
    val signals: String = "",
    val notes: List<String> = emptyList()
)

private val overviewTopics = listOf(
    OverviewTopic(
        tab = "Present",
        title = "Indicative Present",
        ptName = "Presente do Indicativo — I do",
        whenToUse = listOf(
            "Habits and routines",
            "Facts and general truths",
            "Plans in the near future, with a time word",
            "Something that started in the past and is still true, with há"
        ),
        signals = "todos os dias, sempre, normalmente, às vezes, há (for / since)",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("**Trabalho** num banco.", "I work in a bank.", "A general fact about my life, not only what I am doing at this moment."),
                OverviewExample("**Bebo** café todos os dias.", "I drink coffee every day.", "Todos os dias marks a habit."),
                OverviewExample("Amanhã **vou** ao médico.", "Tomorrow I'm going to the doctor.", "A fixed plan. Amanhã shows the future, so the verb can stay in the present."),
                OverviewExample("**Moro** aqui há cinco anos.", "I have lived here for five years.", "I still live here, so Portuguese uses the present where English says have lived."),
            )),
            OverviewGroup(
                "Right now: estar a + infinitive",
                listOf(
                    OverviewExample("Não posso falar, **estou a comer**.", "I can't talk, I'm eating.", "In progress at this moment: estou + a + the infinitive comer. Bebo café is a habit; estou a beber café is now.")
                ),
                intro = "European Portuguese uses estar a + infinitive for an action in progress."
            )
        )
    ),
    OverviewTopic(
        tab = "Perfeito",
        title = "Indicative Perfeito",
        ptName = "Pretérito Perfeito — I did",
        whenToUse = listOf(
            "A completed action in the past",
            "A series of completed events in a story",
            "Often where English says have done: já comeste?"
        ),
        signals = "ontem, anteontem, na semana passada, em 2010, já, há dois dias (two days ago)",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Ontem **falei** com a minha mãe.", "Yesterday I spoke to my mother.", "One finished action at a finished time (ontem)."),
                OverviewExample("**Chegámos** tarde e **perdemos** o comboio.", "We arrived late and missed the train.", "Two completed events, one after the other."),
                OverviewExample("Já **comeste**?", "Have you eaten yet?", "English uses have eaten, but Portuguese uses the simple perfeito for a completed action."),
                OverviewExample("Estava a ler quando o telefone **tocou**.", "I was reading when the phone rang.", "Tocou is the single event that interrupts. The background, estava a ler, is imperfeito."),
            ))
        ),
        notes = listOf(
            "In European Portuguese spelling, -ar verbs have an accent in the nós form: falámos (we spoke) but falamos (we speak).",
            "Do not use tenho comido for one completed action. Tenho + participle means repeatedly or continuously, lately."
        )
    ),
    OverviewTopic(
        tab = "Imperfeito",
        title = "Indicative Imperfeito",
        ptName = "Pretérito Imperfeito — I used to do / I was doing",
        whenToUse = listOf(
            "Past habits: used to",
            "Background and description in the past",
            "Age and clock time in the past",
            "Polite requests",
            "In everyday speech, in place of the conditional: gostava de ir (I would like to go)"
        ),
        signals = "antigamente, quando era criança, todos os verões, enquanto",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Quando era criança, **passava** os verões no Algarve.", "When I was a child, I used to spend the summers in the Algarve.", "Repeated in the past with no fixed end. Era is imperfeito too, for description."),
                OverviewExample("**Eram** dez horas e **chovia**.", "It was ten o'clock and it was raining.", "Sets the scene: clock time and weather."),
                OverviewExample("**Tinha** vinte anos quando fui para Lisboa.", "I was twenty when I went to Lisbon.", "Age in the past is a background state. Fui is the completed event, so it is perfeito."),
                OverviewExample("**Queria** um café, se faz favor.", "I'd like a coffee, please.", "Not really past: the imperfeito softens the request. Quero sounds more direct."),
            )),
            OverviewGroup(
                "Was doing: estava a + infinitive",
                listOf(
                    OverviewExample("**Estava a ler** quando o telefone tocou.", "I was reading when the phone rang.", "In progress when something else happened: estava + a + the infinitive ler.")
                )
            )
        )
    ),
    OverviewTopic(
        tab = "Mais-que-perfeito",
        title = "Mais-que-perfeito",
        ptName = "Pretérito Mais-que-perfeito — I had done",
        whenToUse = listOf(
            "An action already completed before another moment in the past",
            "Spoken and normal written form: tinha + participle",
            "Simple form (partira, falara): literature and a few fixed phrases"
        ),
        signals = "já, ainda não, nunca, antes",
        groups = listOf(
            OverviewGroup("Compound: tinha + participle", listOf(
                OverviewExample("Quando cheguei à estação, o comboio já **tinha partido**.", "When I got to the station, the train had already left.", "The train left first, then I arrived. The earlier action takes tinha partido."),
                OverviewExample("Eu já **tinha jantado** quando me ligaste.", "I had already had dinner when you called me.", "Dinner was finished before the call."),
                OverviewExample("Ela nunca **tinha visto** neve.", "She had never seen snow.", "Up to that moment in the past. Visto does not change, even though the subject is ela."),
            )),
            OverviewGroup("Simple form", listOf(
                OverviewExample("O rei **partira** antes do amanhecer.", "The king had left before dawn.", "Literary style. In conversation: o rei tinha partido."),
                OverviewExample("Quem me **dera** ter mais tempo!", "I wish I had more time!", "A fixed wish that everyone uses. Dera is the simple form of dar, but the meaning is not past."),
            ))
        )
    ),
    OverviewTopic(
        tab = "Future",
        title = "Indicative Future",
        ptName = "Futuro do Indicativo — I will do",
        whenToUse = listOf(
            "Future events, mainly in writing, news and formal speech",
            "Predictions and promises",
            "Wondering or guessing about the present"
        ),
        signals = "amanhã, um dia, no futuro, em breve",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("O presidente **visitará** o Porto na próxima semana.", "The president will visit Porto next week.", "News style. In conversation: vai visitar."),
                OverviewExample("Um dia **compreenderás**.", "One day you will understand.", "A prediction with a serious tone."),
                OverviewExample("**Será** que ele vem?", "I wonder if he's coming.", "Será que...? is how you wonder aloud. This use is common in everyday speech."),
                OverviewExample("Ele **terá** uns quarenta anos.", "He must be about forty.", "A guess about now, not about the future."),
            )),
            OverviewGroup(
                "In everyday speech: ir + infinitive",
                listOf(
                    OverviewExample("Amanhã **vou ligar** à Ana.", "Tomorrow I'm going to call Ana.", "Present of ir + the infinitive ligar, with no a in between: vou ligar, not vou a ligar.")
                ),
                intro = "People usually say vou + infinitive, or just the present with a time word."
            )
        ),
        notes = listOf("A pronoun goes inside the verb: dir-te-ei (I will tell you). In speech: vou dizer-te.")
    ),
    OverviewTopic(
        tab = "Conditional",
        title = "Conditional",
        ptName = "Condicional — I would do",
        whenToUse = listOf(
            "The result of an unreal condition",
            "Polite wishes and requests",
            "The future seen from the past: he said he would..."
        ),
        signals = "se + conjunctive past in the other half of the sentence",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Se eu tivesse dinheiro, **compraria** uma casa.", "If I had money, I would buy a house.", "Compraria is the result, so it is conditional. Tivesse, after se, is the conjunctive past."),
                OverviewExample("**Gostaria** de marcar uma mesa para dois.", "I would like to book a table for two.", "Polite and a little formal. Everyday version: gostava de marcar."),
                OverviewExample("Ele disse que **viria** mais tarde.", "He said he would come later.", "Future from the point of view of the past. In speech: disse que vinha."),
                OverviewExample("**Seria** possível mudar a data?", "Would it be possible to change the date?", "Softens the request."),
            ))
        ),
        notes = listOf(
            "In everyday European Portuguese the imperfeito often replaces the conditional: se eu tivesse dinheiro, comprava uma casa.",
            "Never put the conditional straight after se in an if-sentence: se eu tivesse, not se eu teria."
        )
    ),
    OverviewTopic(
        tab = "Conj. Present",
        title = "Conjunctive Present",
        ptName = "Presente do Conjuntivo — that I do",
        whenToUse = listOf(
            "After wishes, orders and feelings + que, when the subject changes",
            "After doubt or denial: não acho que, duvido que",
            "After talvez, when it comes before the verb",
            "After embora, para que, antes que, caso"
        ),
        signals = "quero que, espero que, é preciso que, talvez, embora, para que",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Quero que **venhas** comigo.", "I want you to come with me.", "I want, you come: two subjects joined by que. Quero is a plain indicative; only the second verb is conjunctive."),
                OverviewExample("Espero que **esteja** tudo bem.", "I hope everything is well.", "A hope, not a stated fact."),
                OverviewExample("Talvez **chova** amanhã.", "Maybe it will rain tomorrow.", "Talvez before the verb calls for the conjunctive. It can also refer to the future."),
                OverviewExample("Embora **seja** caro, vou comprá-lo.", "Although it's expensive, I'm going to buy it.", "Embora always takes the conjunctive, even when the fact is true."),
                OverviewExample("Não acho que ele **tenha** razão.", "I don't think he is right.", "Denied opinion = conjunctive. Compare acho que ele tem razão, which is indicative."),
            ))
        ),
        notes = listOf(
            "Same subject? Use the infinitive without que: quero ir (I want to go), not quero que eu vá.",
            "Conjuntivo is the name used in Portugal. Brazil says subjuntivo."
        )
    ),
    OverviewTopic(
        tab = "Conj. Past",
        title = "Conjunctive Past",
        ptName = "Imperfeito do Conjuntivo — if I did / that I did",
        whenToUse = listOf(
            "After se, for something unreal or unlikely",
            "After como se (as if)",
            "The same triggers as the conjunctive present, when the main verb is in the past or conditional"
        ),
        signals = "se, como se, queria que, gostava que, pediu que, oxalá",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Se eu **tivesse** dinheiro, comprava uma casa.", "If I had money, I would buy a house.", "I don't have the money, so the condition is unreal. The result can be comprava (spoken) or compraria (conditional)."),
                OverviewExample("Queria que **viesses** à festa.", "I'd like you to come to the party.", "Compare quero que venhas. Queria moves the second verb from present to past conjunctive."),
                OverviewExample("Ela fala como se **soubesse** tudo.", "She talks as if she knew everything.", "Como se is always followed by an unreal comparison."),
                OverviewExample("Ele pediu-me que **fechasse** a porta.", "He asked me to close the door.", "The request was in the past (pediu), so the conjunctive is past too."),
            )),
            OverviewGroup(
                "Too late to change: tivesse + participle",
                listOf(
                    OverviewExample("Se **tivesse sabido**, não tinha vindo.", "If I had known, I wouldn't have come.", "An unreal condition in the past. Tinha vindo is the spoken version of teria vindo.")
                )
            )
        )
    ),
    OverviewTopic(
        tab = "Conj. Future",
        title = "Conjunctive Future",
        ptName = "Futuro do Conjuntivo — if / when I do (in the future)",
        whenToUse = listOf(
            "After se, for a real possibility in the future",
            "After quando, assim que, enquanto, sempre que, about the future",
            "After quem, onde, como, o que with an open meaning: whoever, wherever, however"
        ),
        signals = "se, quando, assim que, logo que, enquanto, quem, onde, como",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Se **tiveres** tempo, liga-me.", "If you have time, call me.", "It may really happen. English uses the present; Portuguese uses the conjunctive future."),
                OverviewExample("Quando **chegares** a casa, manda-me uma mensagem.", "When you get home, send me a message.", "You haven't arrived yet. For a habit, use the indicative: quando chego a casa, janto."),
                OverviewExample("Assim que **souber**, digo-te.", "As soon as I know, I'll tell you.", "I don't know yet. Digo is a present used for the future."),
                OverviewExample("Quem **quiser** vir, pode vir.", "Whoever wants to come can come.", "Quem means any person at all, not someone known."),
            )),
            OverviewGroup("Three kinds of if", listOf(
                OverviewExample("Se **puder**, vou.", "If I can, I'll go.", "Possible: conjunctive future. Unreal: se pudesse, ia (if I could, I would go). Too late: se tivesse podido, tinha ido (if I had been able to, I would have gone)."),
            ))
        ),
        notes = listOf(
            "Take the eles form of the perfeito and drop -am: fizeram gives fizer, foram gives for, tiveram gives tiver.",
            "Careful: quando eu vir = when I see (ver); quando eu vier = when I come (vir)."
        )
    ),
    OverviewTopic(
        tab = "Personal Infinitive",
        title = "Personal Infinitive",
        ptName = "Infinitivo Pessoal — for me to do, for you to do",
        whenToUse = listOf(
            "After a preposition, to show who does the action",
            "After é melhor, é importante, é preciso and similar, without que",
            "Mostly when its subject is different from the main verb's"
        ),
        signals = "para, sem, antes de, depois de, até, ao, por, apesar de",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Trouxe um livro para **leres**.", "I brought a book for you to read.", "I brought, you read. The ending -es says tu, so the pronoun isn't needed."),
                OverviewExample("É melhor **irmos** embora.", "We'd better leave.", "The ending -mos says who: us. É melhor ir embora would leave it open."),
                OverviewExample("Antes de **saíres**, fecha a janela.", "Before you go out, close the window.", "Antes de is a preposition, so an infinitive follows. Antes que would need the conjunctive: antes que saias."),
                OverviewExample("Saí sem eles me **verem**.", "I left without them seeing me.", "I left, they didn't see: different subjects, with eles stated."),
            )),
            OverviewGroup(
                "Personal infinitive or conjunctive future?",
                listOf(
                    OverviewExample("Para **fazeres** o bolo, precisas de ovos.", "To make the cake, you need eggs.", "After the preposition para. After quando it changes: quando fizeres o bolo, usa ovos frescos."),
                    OverviewExample("Liga-me antes de **vires**.", "Call me before you come.", "After antes de. With quando: liga-me quando vieres."),
                ),
                intro = "Look at the word in front. Preposition (para, sem, antes de): personal infinitive. Conjunction (se, quando, assim que): conjunctive future. Regular verbs look identical in both; irregular verbs differ."
            )
        ),
        notes = listOf(
            "Endings: eu –, tu -es, ele –, nós -mos, vós -des, eles -em.",
            "Same subject and no ambiguity? The plain infinitive is enough: vou sair para comprar pão."
        )
    ),
    OverviewTopic(
        tab = "Imperative +",
        title = "Imperative Positive",
        ptName = "Imperativo Afirmativo — do!",
        whenToUse = listOf(
            "Orders, instructions, advice and invitations",
            "Tu (informal): looks like the ele form of the present: fala, come, abre",
            "Você (formal) and vocês: taken from the conjunctive present: fale, falem"
        ),
        signals = "por favor, se faz favor, and lá or então to soften",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("**Fala** mais devagar, por favor.", "Speak more slowly, please.", "To a friend (tu). To a stranger: fale mais devagar."),
                OverviewExample("**Sente**-se, por favor.", "Please sit down.", "Formal, one person. To a friend: senta-te."),
                OverviewExample("**Esperem** aqui, meninos.", "Wait here, children.", "Several people (vocês)."),
                OverviewExample("**Diz**-me a verdade.", "Tell me the truth.", "Irregular tu form of dizer. In a positive command the pronoun follows the verb with a hyphen."),
            ))
        ),
        notes = listOf(
            "Tu forms to memorise: sê (ser), diz (dizer), faz (fazer), traz (trazer), vai (ir), vem (vir), tem (ter), põe (pôr).",
            "For let's, people normally say vamos + infinitive: vamos comer! The one-word nós form (comamos!) is formal and rare in speech."
        )
    ),
    OverviewTopic(
        tab = "Imperative −",
        title = "Imperative Negative",
        ptName = "Imperativo Negativo — don't!",
        whenToUse = listOf(
            "Telling someone not to do something",
            "Não + conjunctive present, for every person, including tu"
        ),
        signals = "não, nunca, nem",
        groups = listOf(
            OverviewGroup("Examples", listOf(
                OverviewExample("Não **fales** tão alto.", "Don't talk so loudly.", "Tu changes completely: fala! but não fales!"),
                OverviewExample("Não te **esqueças** das chaves.", "Don't forget the keys.", "Não pulls the pronoun in front of the verb: não te esqueças, not não esqueças-te."),
                OverviewExample("Não se **preocupe**.", "Don't worry.", "Formal, one person. To a friend: não te preocupes."),
                OverviewExample("Não **corram** ao pé da piscina!", "Don't run near the pool!", "Several people (vocês)."),
            ))
        )
    ),
    OverviewTopic(
        tab = "Passive Participle",
        title = "Passive Participle",
        ptName = "Particípio Passado — done, closed, written (also called the past participle)",
        whenToUse = listOf(
            "On its own it is not a tense: the verb in front gives the time and meaning",
            "It is truly passive with ser; after ter it builds compound tenses",
            "Agrees with the noun (-o, -a, -os, -as) after every verb below except the auxiliaries ter and haver"
        ),
        groups = listOf(
            OverviewGroup("ser: the action", listOf(
                OverviewExample("A porta **foi fechada** pelo João.", "The door was closed by João.", "Someone did it. Pelo introduces who. Fechada agrees with a porta."),
                OverviewExample("As cartas **foram escritas** pela Ana.", "The letters were written by Ana.", "Feminine plural, to match as cartas. Escrito is irregular."),
            )),
            OverviewGroup("estar: the state", listOf(
                OverviewExample("A loja **está fechada**.", "The shop is closed.", "How it is now. We don't say who closed it."),
                OverviewExample("As janelas **estavam abertas**.", "The windows were open.", "A state in the past, so estar is in the imperfeito."),
            )),
            OverviewGroup("ficar: the change", listOf(
                OverviewExample("Ele **ficou ferido** no acidente.", "He was injured in the accident.", "He was fine, then he wasn't: the result of an event."),
                OverviewExample("Os pais **ficaram preocupados**.", "The parents got worried.", "A change of mood. Compare estavam preocupados, they were already worried."),
            )),
            OverviewGroup(
                "ter and haver: compound tenses",
                listOf(
                    OverviewExample("A Ana **tinha fechado** a porta.", "Ana had closed the door.", "Not passive: Ana did it. The participle stays in -o, even with Ana and porta."),
                    OverviewExample("**Tenho dormido** mal.", "I've been sleeping badly.", "Present of ter + participle: repeated, lately."),
                    OverviewExample("Ele **havia prometido** voltar.", "He had promised to come back.", "Same meaning as tinha prometido, but formal or literary."),
                ),
                intro = "The participle never changes here."
            ),
            OverviewGroup("Other verbs before it", listOf(
                OverviewExample("A Rita **anda cansada**.", "Rita has been tired lately.", "Andar: a state that has lasted for some time."),
                OverviewExample("A loja **continua fechada**.", "The shop is still closed.", "Continuar: the state has not changed."),
                OverviewExample("Ela **parece preocupada**.", "She seems worried.", "Parecer: how it looks."),
                OverviewExample("**Sinto-me perdido**.", "I feel lost.", "Sentir-se: a man is speaking. A woman says perdida."),
                OverviewExample("Deixei a porta **aberta**.", "I left the door open.", "Deixar + object + participle: it agrees with the object, a porta."),
                OverviewExample("Já tenho as malas **feitas**.", "I have my bags packed.", "Here ter means possess, not an auxiliary, so feitas agrees with as malas."),
            ))
        ),
        notes = listOf(
            "Two participles: some verbs traditionally use the regular one after ter and the short one after ser and estar: tinha entregado, but foi entregue; tinha aceitado, but foi aceite.",
            "Usage is shifting: tinha aceite is widespread, and pago, ganho and gasto are now normal after ter as well."
        )
    ),
    OverviewTopic(
        tab = "Gerund & estar a",
        title = "Gerund and estar a + infinitive",
        ptName = "Gerúndio — doing",
        whenToUse = listOf(
            "For an action in progress, standard European Portuguese uses estar a + infinitive, not the gerund",
            "The gerund is used for a gradual process, with ir",
            "Mostly in writing, for manner, cause or condition",
            "The gerund never changes for person, gender or number"
        ),
        groups = listOf(
            OverviewGroup(
                "In progress: estar a + infinitive",
                listOf(
                    OverviewExample("**Estou a trabalhar**.", "I'm working.", "Now. Only estar is conjugated; trabalhar stays in the infinitive."),
                    OverviewExample("Ontem às oito **estávamos a jantar**.", "Yesterday at eight we were having dinner.", "In progress in the past: imperfeito of estar + a + infinitive."),
                    OverviewExample("Amanhã a esta hora **vou estar a voar**.", "This time tomorrow I'll be flying.", "In progress in the future: vou estar + a + infinitive."),
                    OverviewExample("**Tenho estado a estudar** muito.", "I've been studying a lot.", "Continuing up to now."),
                ),
                intro = "Conjugate estar in the tense you need, then add a + infinitive."
            ),
            OverviewGroup("Other verbs with a + infinitive", listOf(
                OverviewExample("**Ando a aprender** português.", "I've been learning Portuguese.", "Andar a: over a period of time, not necessarily at this second."),
                OverviewExample("**Continua a chover**.", "It's still raining.", "Continuar a: hasn't stopped."),
                OverviewExample("Ela **saiu a correr**.", "She ran out.", "Manner in everyday speech. The gerund, saiu correndo, sounds Brazilian or literary."),
            )),
            OverviewGroup("Where Portugal uses the gerund", listOf(
                OverviewExample("O tempo vai **passando**.", "Time goes by.", "Ir + gerund: little by little."),
                OverviewExample("Vai **andando**, eu já vou.", "You start walking, I'll be right there.", "Ir + gerund: begin and keep going meanwhile."),
                OverviewExample("Não **sabendo** a resposta, fiquei calado.", "Not knowing the answer, I kept quiet.", "Cause, mostly in writing. In speech: como não sabia a resposta..."),
                OverviewExample("**Virando** à direita, encontra a farmácia.", "If you turn right, you'll find the pharmacy.", "Condition: the same as se virar à direita."),
            ))
        ),
        notes = listOf(
            "Estou trabalhando is the normal form in Brazil. In Portugal it is heard mainly in the south, in the Alentejo and the Algarve.",
            "Formation: -ar gives -ando, -er gives -endo, -ir gives -indo. Pôr gives pondo."
        )
    )
)

private fun boldMarked(text: String): AnnotatedString = buildAnnotatedString {
    text.split("**").forEachIndexed { index, part ->
        if (index % 2 == 1) withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(part) } else append(part)
    }
}

@Composable
fun TenseOverviewScreen(onBack: () -> Unit) {
    TabbedDictScaffold(
        title = "When To Use Each Tense",
        onBack = onBack,
        tabs = overviewTopics.mapIndexed { index, topic ->
            DictTab(topic.tab) {
                if (index == 0) IntroCard()
                TopicCards(topic)
            }
        }
    )
}

@Composable
private fun IntroCard() {
    DictCardShell("How To Use This Page") {
        LessonText("Tap a tab to jump to a tense. In each example, only the form being explained is in bold.")
        LessonText("The personal infinitive, imperative, participle and gerund are verb forms or moods rather than tenses, but they answer the same question: which form do I need here?")
    }
}

@Composable
private fun TopicCards(topic: OverviewTopic) {
    DictCardShell(topic.title, headerNote = topic.ptName) {
        Text("When to use it", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        topic.whenToUse.forEach { LessonText("• $it") }
        if (topic.signals.isNotEmpty()) LessonText("Look for: ${topic.signals}")
    }
    topic.groups.forEach { group ->
        DictCardShell(group.title) {
            if (group.intro.isNotEmpty()) LessonText(group.intro)
            group.examples.forEach { ExampleBlock(it) }
        }
    }
    if (topic.notes.isNotEmpty()) {
        DictCardShell("Good To Know") {
            topic.notes.forEach { LessonText(it) }
        }
    }
}

@Composable
private fun ExampleBlock(example: OverviewExample) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(boldMarked(example.pt), style = MaterialTheme.typography.bodyLarge)
        Text(
            example.en,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            example.why,
            style = MaterialTheme.typography.bodySmall,
            fontStyle = FontStyle.Italic,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}
