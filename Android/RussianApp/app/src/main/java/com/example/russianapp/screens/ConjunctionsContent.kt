package com.example.russianapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// ── Data ──────────────────────────────────────────────────────────────────────

internal data class ConjunctionSection(
    val title: String,
    val entries: List<PrepEntry>,
    val note: String? = null
)

private const val CONJ = "conjunction"
private const val LINK = "linking expression"

internal val conjunctionSections: List<ConjunctionSection> = listOf(
    ConjunctionSection(
        "Basic — и, а, но, или",
        listOf(
            PrepEntry("и", CONJ, "and (additive)", "Он работает и учится — He works and studies\nЯ купил хлеб и молоко — I bought bread and milk"),
            PrepEntry("а", CONJ, "while / whereas (contrast)", "Он врач, а она учитель — He's a doctor, while she's a teacher\nЯ работаю в офисе, а он — дома — I work in the office, while he works at home"),
            PrepEntry("но", CONJ, "but (contradiction / limitation)", "Я хотел пойти, но заболел — I wanted to go, but I got sick\nОн хочет, но не может — He wants to, but he can't"),
            PrepEntry("или", CONJ, "or", "Чай или кофе? — Tea or coffee?\nТы придёшь или нет? — Are you coming or not?"),
            PrepEntry("либо", CONJ, "or (more formal than или)", "Позвоните либо напишите нам — Call or write to us"),
            PrepEntry("да", CONJ, "and / but (folksy, in sayings)", "хлеб да соль — bread and salt\nМал, да удал — Small but bold"),
            PrepEntry("зато", CONJ, "but on the plus side / but then", "Квартира маленькая, зато уютная — The flat is small, but at least it's cosy")
        ),
        "а and но both translate as 'but' in English, but they work differently. " +
            "а contrasts two different subjects or facts without implying surprise: Он молодой, а его брат старый (He's young, while his brother is old — neutral contrast). " +
            "но introduces a contradiction or limitation: Он молодой, но опытный (He's young, but experienced — the second fact is unexpected). " +
            "In practice: use а when describing two different people/things side by side; use но when the second clause limits or contradicts the first. " +
            "зато adds something good that makes up for the drawback."
    ),
    ConjunctionSection(
        "Adding — in addition, moreover, also",
        listOf(
            PrepEntry("тоже", "adverb", "too / also (same as someone else)", "Я тоже устал — I'm tired too"),
            PrepEntry("также", "adverb", "also / in addition (one more thing)", "Она говорит по-русски, а также по-французски — She speaks Russian and also French"),
            PrepEntry("кроме того", LINK, "in addition / besides", "Кроме того, это слишком дорого — In addition, it's too expensive"),
            PrepEntry("к тому же", LINK, "besides / on top of that", "Уже поздно, и к тому же идёт дождь — It's late already, and besides, it's raining"),
            PrepEntry("более того", LINK, "moreover / what is more", "Он согласился. Более того, он предложил помощь — He agreed. Moreover, he offered help"),
            PrepEntry("причём", CONJ, "and what's more / and … at that", "Он опоздал, причём на целый час — He was late, and by a whole hour at that")
        ),
        "кроме того and более того are followed by a comma when they open a sentence."
    ),
    ConjunctionSection(
        "Contrast — however, even though, nevertheless",
        listOf(
            PrepEntry("однако", "conjunction / linking word", "however", "Мы спешили, однако опоздали — We hurried; however, we were late\nОн, однако, не согласился — He, however, did not agree"),
            PrepEntry("хотя", CONJ, "although / even though", "Хотя было холодно, он вышел — Although it was cold, he went out"),
            PrepEntry("несмотря на то что", CONJ, "even though / despite the fact that", "Он пришёл, несмотря на то что был болен — He came even though he was sick"),
            PrepEntry("тем не менее", LINK, "nevertheless", "Было трудно, но тем не менее мы справились — It was hard, but nevertheless we managed"),
            PrepEntry("всё-таки / всё же", "particle", "still / all the same / after all", "Я всё-таки пойду — I'll go all the same\nИ всё же он прав — And still, he is right"),
            PrepEntry("наоборот", "adverb / linking word", "on the contrary / the other way round", "Я не устал, наоборот, я полон сил — I'm not tired; on the contrary, I'm full of energy"),
            PrepEntry("в то время как", CONJ, "while / whereas", "Он отдыхал, в то время как мы работали — He was resting while we were working"),
            PrepEntry("тогда как", CONJ, "whereas (formal)", "Летом здесь жарко, тогда как зимой очень холодно — It is hot here in summer, whereas in winter it is very cold")
        ),
        "однако at the start of a clause works like но and normally has no comma after it. In the middle of a clause it is set off by commas on both sides. " +
            "хотя introduces a concessive clause: the result is surprising given the condition."
    ),
    ConjunctionSection(
        "Cause — because, since",
        listOf(
            PrepEntry("потому что", CONJ, "because", "Я остался дома, потому что был болен — I stayed home because I was sick"),
            PrepEntry("так как", CONJ, "since / as", "Так как было поздно, мы взяли такси — Since it was late, we took a taxi"),
            PrepEntry("поскольку", CONJ, "since / as (more formal)", "Поскольку вопросов нет, мы закончим — Since there are no questions, we will finish"),
            PrepEntry("ведь", "particle / conjunction", "after all / you know", "Возьми зонт, ведь идёт дождь — Take an umbrella; it's raining, after all"),
            PrepEntry("раз", CONJ, "since / seeing that (colloquial)", "Раз ты здесь, помоги мне — Since you're here, help me"),
            PrepEntry("из-за того что", CONJ, "because (of the fact that)", "Мы опоздали из-за того, что была пробка — We were late because there was a traffic jam"),
            PrepEntry("благодаря тому что", CONJ, "thanks to the fact that", "Мы успели благодаря тому, что ты помог — We made it thanks to the fact that you helped")
        ),
        "потому что normally does not open a sentence, except in a short answer to «Почему?». To put the reason first, use так как or поскольку."
    ),
    ConjunctionSection(
        "Result — therefore, because of that, so",
        listOf(
            PrepEntry("поэтому", "adverb", "therefore / that's why", "Я был болен, поэтому остался дома — I was sick, so I stayed home"),
            PrepEntry("и поэтому", "adverb", "and therefore / and so", "Шёл дождь, и поэтому мы остались дома — It was raining, and so we stayed home"),
            PrepEntry("из-за этого", "preposition + pronoun", "because of that", "Поезд опоздал, и из-за этого я пропустил встречу — The train was late, and because of that I missed the meeting"),
            PrepEntry("так что", CONJ, "so / so that (result)", "Магазин закрыт, так что ужина не будет — The shop is closed, so there will be no dinner"),
            PrepEntry("следовательно", "linking word", "therefore / consequently (formal)", "Он не ответил, следовательно, он не согласен — He did not answer; therefore, he does not agree"),
            PrepEntry("значит", "linking word", "so / that means", "Свет горит, значит, они дома — The light is on, so they are at home"),
            PrepEntry("итак", "linking word", "so / so then (summing up)", "Итак, начнём — So, let's begin")
        )
    ),
    ConjunctionSection(
        "Because of, due to, despite — prepositions",
        listOf(
            PrepEntry("из-за", "preposition + Genitive", "because of / due to (usually a bad cause)", "Из-за дождя мы остались дома — Because of the rain we stayed home"),
            PrepEntry("благодаря", "preposition + Dative", "thanks to (a good cause)", "Благодаря тебе я сдал экзамен — Thanks to you I passed the exam"),
            PrepEntry("в связи с", "preposition + Instrumental", "due to / in connection with (official)", "Рейс отменён в связи с погодой — The flight is cancelled due to the weather"),
            PrepEntry("вследствие", "preposition + Genitive", "as a result of / owing to (formal)", "вследствие аварии — as a result of the accident"),
            PrepEntry("несмотря на", "preposition + Accusative", "despite / notwithstanding", "Несмотря на дождь, мы пошли гулять — Despite the rain, we went for a walk")
        ),
        "These join a noun, not a clause. Before a clause with a verb, add то, что in the right case: из-за дождя (because of the rain), but из-за того, что шёл дождь (because it was raining)."
    ),
    ConjunctionSection(
        "Condition — if, otherwise",
        listOf(
            PrepEntry("если", CONJ, "if (real condition)", "Если будет дождь, я останусь дома — If it rains, I'll stay home"),
            PrepEntry("если бы", CONJ, "if (unreal condition)", "Если бы я знал, я бы пришёл — If I had known, I would have come"),
            PrepEntry("даже если", CONJ, "even if", "Я пойду, даже если будет холодно — I'll go even if it's cold"),
            PrepEntry("если не", "conjunction + не", "if not / unless", "Если ты не поторопишься, мы опоздаем — Unless you hurry, we'll be late"),
            PrepEntry("при условии что", CONJ, "provided that / on condition that", "Я помогу при условии, что ты тоже будешь работать — I'll help provided that you work too"),
            PrepEntry("в случае если", CONJ, "in case / in the event that", "Позвоните мне в случае, если что-то изменится — Call me in case anything changes"),
            PrepEntry("иначе", "adverb / conjunction", "otherwise", "Надо идти, иначе мы опоздаем — We must go, otherwise we'll be late"),
            PrepEntry("а то", CONJ, "or else (colloquial)", "Надень шапку, а то замёрзнешь — Put a hat on or else you'll freeze")
        ),
        "For the future, Russian uses the future tense after если, where English uses the present: Если он придёт… = If he comes… " +
            "After если бы the verb is always in the past-tense form."
    ),
    ConjunctionSection(
        "Purpose — in order to, so that",
        listOf(
            PrepEntry("чтобы", CONJ, "in order to / so that", "Я пришёл, чтобы помочь — I came in order to help\nЯ говорю медленно, чтобы ты понял — I speak slowly so that you understand"),
            PrepEntry("для того чтобы", CONJ, "in order to (more emphatic)", "Для того чтобы выучить язык, нужно время — In order to learn a language, you need time"),
            PrepEntry("вместо того чтобы", CONJ, "instead of (doing)", "Вместо того чтобы спать, он читал — Instead of sleeping, he was reading")
        ),
        "Same subject: чтобы + infinitive (чтобы помочь). Different subjects: чтобы + past-tense form (чтобы ты понял), even when the meaning is not past."
    ),
    ConjunctionSection(
        "Time — when, while, until, before, after",
        listOf(
            PrepEntry("когда", CONJ, "when", "Когда я приду домой, я позвоню — When I get home, I'll call"),
            PrepEntry("пока", CONJ, "while", "Пока я готовил, она читала — While I was cooking, she was reading"),
            PrepEntry("пока не", "conjunction + не", "until", "Подожди, пока я не вернусь — Wait until I come back"),
            PrepEntry("как только", CONJ, "as soon as", "Как только узнаю, напишу — As soon as I find out, I'll write"),
            PrepEntry("до того как", CONJ, "before", "Он ушёл до того, как я приехал — He left before I arrived"),
            PrepEntry("прежде чем", CONJ, "before (doing first)", "Подумай, прежде чем ответить — Think before you answer"),
            PrepEntry("перед тем как", CONJ, "just before", "Я читаю, перед тем как лечь спать — I read just before going to bed"),
            PrepEntry("после того как", CONJ, "after", "После того как мы поели, мы пошли гулять — After we ate, we went for a walk"),
            PrepEntry("с тех пор как", CONJ, "since (a time)", "С тех пор как он уехал, мы не говорили — Since he left, we haven't talked")
        ),
        "For the future, use the future tense after когда, как только and пока не: Когда я приду… = When I come… " +
            "до, перед and после take a noun; add того, как or тем, как before a clause: после обеда (after lunch), после того как мы поели (after we ate)."
    ),
    ConjunctionSection(
        "That, whether, than, as if",
        listOf(
            PrepEntry("что", CONJ, "that", "Я знаю, что он дома — I know that he is at home"),
            PrepEntry("ли", "particle", "whether / if (in indirect questions)", "Я не знаю, придёт ли он — I don't know whether he will come"),
            PrepEntry("как", CONJ, "as / like", "Он работает, как машина — He works like a machine\nКак я уже сказал, это важно — As I already said, this is important"),
            PrepEntry("чем", CONJ, "than", "Она старше, чем я — She is older than I am"),
            PrepEntry("как будто", CONJ, "as if / as though", "Он говорит, как будто всё знает — He talks as if he knows everything"),
            PrepEntry("словно", CONJ, "as if / like (literary)", "Она пела, словно птица — She sang like a bird")
        ),
        "English can drop 'that' (I know he is home). Russian что cannot normally be left out in careful speech or writing."
    ),
    ConjunctionSection(
        "Pairs — both … and, either … or",
        listOf(
            PrepEntry("и … и", CONJ, "both … and", "Он говорит и по-русски, и по-английски — He speaks both Russian and English"),
            PrepEntry("ни … ни", CONJ, "neither … nor", "У меня нет ни времени, ни денег — I have neither time nor money"),
            PrepEntry("или … или", CONJ, "either … or", "Или ты, или я — Either you or me"),
            PrepEntry("либо … либо", CONJ, "either … or (more formal)", "Мы поедем либо в мае, либо в июне — We'll go either in May or in June"),
            PrepEntry("то … то", CONJ, "now … now", "То дождь, то снег — Now rain, now snow"),
            PrepEntry("не только …, но и", CONJ, "not only … but also", "Он не только умный, но и добрый — He is not only clever but also kind"),
            PrepEntry("как …, так и", CONJ, "both … and (formal)", "Это полезно как детям, так и взрослым — This is useful both for children and for adults"),
            PrepEntry("чем …, тем", CONJ, "the more …, the more", "Чем больше я читаю, тем больше понимаю — The more I read, the more I understand"),
            PrepEntry("если …, то", CONJ, "if …, then", "Если хочешь, то пойдём — If you want, then let's go")
        ),
        "With ни … ни the verb is still negated: Он не ест ни мяса, ни рыбы (He eats neither meat nor fish)."
    ),
    ConjunctionSection(
        "Clarifying and ordering ideas",
        listOf(
            PrepEntry("то есть", CONJ, "that is / i.e.", "Он приедет послезавтра, то есть в среду — He'll arrive the day after tomorrow, that is, on Wednesday"),
            PrepEntry("например", "linking word", "for example", "Я люблю фрукты, например яблоки — I like fruit, for example apples"),
            PrepEntry("во-первых / во-вторых", "linking word", "firstly / secondly", "Во-первых, это далеко, а во-вторых, дорого — Firstly, it's far, and secondly, it's expensive"),
            PrepEntry("с одной стороны / с другой стороны", LINK, "on the one hand / on the other hand", "С одной стороны, это удобно, с другой стороны, это дорого — On the one hand it's convenient, on the other hand it's expensive"),
            PrepEntry("наконец", "adverb / linking word", "finally / lastly", "Наконец мы дома — We're home at last\nИ, наконец, последний вопрос — And, lastly, the final question")
        )
    )
)

internal val confusingConjunctionPairs: List<ConjunctionSection> = listOf(
    ConjunctionSection(
        "потому что vs поэтому",
        listOf(
            PrepEntry("потому что", CONJ, "because → gives the reason", "Я не пошёл, потому что устал — I didn't go because I was tired"),
            PrepEntry("поэтому", "adverb", "that's why → gives the result", "Я устал, поэтому не пошёл — I was tired, so I didn't go")
        ),
        "They are mirror images: the same two facts, in the opposite order."
    ),
    ConjunctionSection(
        "из-за vs благодаря",
        listOf(
            PrepEntry("из-за", "preposition + Genitive", "because of (unwanted result)", "Из-за тебя мы опоздали — Because of you we were late"),
            PrepEntry("благодаря", "preposition + Dative", "thanks to (welcome result)", "Благодаря тебе мы успели — Thanks to you we made it")
        ),
        "Choosing between them shows how you feel about the result."
    ),
    ConjunctionSection(
        "тоже vs также",
        listOf(
            PrepEntry("тоже", "adverb", "a different person, the same thing", "Он врач. Я тоже врач — He is a doctor. I'm a doctor too"),
            PrepEntry("также", "adverb", "the same person, one more thing", "Он врач. Он также пишет книги — He is a doctor. He also writes books")
        ),
        "Don't confuse them with то же (the same thing) and так же (in the same way), written as two words."
    ),
    ConjunctionSection(
        "что vs чтобы",
        listOf(
            PrepEntry("что", CONJ, "that → reports a fact", "Он сказал, что я пришёл — He said that I came"),
            PrepEntry("чтобы", CONJ, "that / to → a wish, request or aim", "Он сказал, чтобы я пришёл — He told me to come")
        ),
        "After хотеть with a different subject, always use чтобы + past-tense form: Я хочу, чтобы ты пришёл (I want you to come)."
    ),
    ConjunctionSection(
        "если vs ли",
        listOf(
            PrepEntry("если", CONJ, "if → a condition", "Если он придёт, я скажу — If he comes, I'll say so"),
            PrepEntry("ли", "particle", "if = whether → an indirect question", "Я спросил, придёт ли он — I asked if he would come")
        ),
        "Test: if you can say 'whether' in English, use ли. It goes right after the word being asked about, usually the verb."
    ),
    ConjunctionSection(
        "пока vs пока не",
        listOf(
            PrepEntry("пока", CONJ, "while → at the same time", "Пока ты спишь, я работаю — While you sleep, I work"),
            PrepEntry("пока не", "conjunction + не", "until → up to that moment", "Я буду ждать, пока ты не проснёшься — I'll wait until you wake up")
        ),
        "The не in пока не does not make the English meaning negative. The verb after it is usually perfective."
    )
)

// ── Content ───────────────────────────────────────────────────────────────────

internal fun LazyListScope.conjunctionsContent() {
    item {
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Are they all conjunctions?",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "No, but they all link ideas, so they are worth learning together. The Type column says what each one is:\n" +
                        "• Conjunction — joins words or clauses: если (if), хотя (even though).\n" +
                        "• Linking word or expression — connects ideas: кроме того (in addition), более того (moreover), тем не менее (nevertheless).\n" +
                        "• Adverb — поэтому (therefore).\n" +
                        "• Preposition — goes before a noun and needs a case: из-за (because of), несмотря на (despite).\n\n" +
                        "Comma rule: put a comma before a clause that starts with что, чтобы, если, когда, потому что, хотя, and before а and но. " +
                        "A single и or или between two words has no comma.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }
    }
    conjunctionSections.forEach { section ->
        item { PrepSectionHeader(section.title) }
        item { ConjunctionCard(section) }
    }
    item { PrepSectionHeader("Confusing Pairs — When to Use Which") }
    confusingConjunctionPairs.forEach { section ->
        item {
            Column {
                Text(
                    section.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
                ConjunctionCard(section)
            }
        }
    }
}

@Composable
private fun ConjunctionCard(section: ConjunctionSection) {
    PrepTableCard(
        entries = section.entries,
        note = section.note,
        wordHeader = "Word",
        typeHeader = "Type",
        wordWeight = 1.4f
    )
}
