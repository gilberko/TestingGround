package com.example.app2.screens

import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable

internal val mindPsychologyCategories = listOf(
    DictCategory(
        "Mind & Thinking",
        listOf(
            DictWord("a mente", "mind"),
            DictWord("o pensamento", "thought"),
            DictWord("pensar", "to think"),
            DictWord("a perceção", "perception"),
            DictWord("cognitivo / cognitiva", "cognitive"),
            DictWord("a dissonância cognitiva", "cognitive dissonance", "holding beliefs that contradict each other, or acting against what you believe"),
            DictWord("a crença", "belief", "plural: as crenças = beliefs"),
            DictWord("racional", "rational"),
            DictWord("irracional", "irrational"),
            DictWord("concentrar-se (em)", "to focus (on)", "also focar-se em"),
            DictWord("a confusão", "confusion"),
            DictWord("confundir", "to confuse"),
            DictWord("confuso / confusa", "confused, confusing")
        )
    ),
    DictCategory(
        "Memory",
        listOf(
            DictWord("a memória", "memory", "plural: as memórias = memories"),
            DictWord("a recordação", "memory, recollection", "a particular thing you remember; plural: as recordações"),
            DictWord("lembrar-se (de)", "to remember", "lembro-me de ti = I remember you"),
            DictWord("esquecer-se (de)", "to forget", "esqueci-me do nome = I forgot the name")
        )
    ),
    DictCategory(
        "Feelings & Emotions",
        listOf(
            DictWord("o sentimento", "feeling"),
            DictWord("sentir-se", "to feel", "sinto-me bem = I feel well"),
            DictWord("a emoção", "emotion"),
            DictWord("feliz", "happy", "plural: felizes"),
            DictWord("a felicidade", "happiness"),
            DictWord("triste", "sad"),
            DictWord("a tristeza", "sadness"),
            DictWord("o entusiasmo", "excitement"),
            DictWord("estar entusiasmado / entusiasmada", "to be excited", "careful: excitado / excitada often means sexually aroused"),
            DictWord("a raiva", "anger, rage"),
            DictWord("zangado / zangada", "angry")
        )
    ),
    DictCategory(
        "Fear & Anxiety",
        listOf(
            DictWord("o medo", "fear", "ter medo de = to be afraid of"),
            DictWord("a ansiedade", "anxiety"),
            DictWord("ansioso / ansiosa", "anxious"),
            DictWord("o terror", "terror"),
            DictWord("o horror", "horror")
        )
    ),
    DictCategory(
        "Behaviour & Reactions",
        listOf(
            DictWord("o comportamento", "behaviour"),
            DictWord("comportar-se", "to behave"),
            DictWord("o hábito", "habit", "plural: os hábitos = habits"),
            DictWord("reagir (a)", "to react (to)"),
            DictWord("a reação", "reaction"),
            DictWord("agressivo / agressiva", "aggressive"),
            DictWord("negligenciar", "to neglect"),
            DictWord("funcionar", "to function, to work")
        )
    ),
    DictCategory(
        "Influence & Disagreement",
        listOf(
            DictWord("a persuasão", "persuasion"),
            DictWord("persuadir", "to persuade"),
            DictWord("convencer", "to convince", "the more common verb in everyday speech"),
            DictWord("discordar (de)", "to disagree (with)", "also não concordar com")
        )
    ),
    DictCategory(
        "Mental States & Conditions",
        listOf(
            DictWord("são / sã", "sane, healthy", "são de espírito = of sound mind; lúcido / lúcida = lucid, clear-headed"),
            DictWord("louco / louca", "crazy", "informal and can offend; not a medical term"),
            DictWord("maluco / maluca", "crazy, nuts", "lighter and often joking, but can still offend"),
            DictWord("sonolento / sonolenta", "sleepy", "in everyday speech: estar com sono / ter sono"),
            DictWord("catatónico / catatónica", "catatonic"),
            DictWord("a obsessão", "obsession"),
            DictWord("a perturbação", "disorder", "in Brazil: transtorno"),
            DictWord("a perturbação obsessivo-compulsiva (POC)", "obsessive-compulsive disorder (OCD)", "you will also see TOC, the abbreviation used in Brazil"),
            DictWord("a perturbação de hiperatividade e défice de atenção (PHDA)", "attention deficit hyperactivity disorder (ADHD)", "in Brazil: TDAH")
        )
    ),
    DictCategory(
        "Professionals & Patients",
        listOf(
            DictWord("o psicólogo / a psicóloga", "psychologist"),
            DictWord("o psiquiatra / a psiquiatra", "psychiatrist", "same word for a man and a woman; only the article changes"),
            DictWord("o terapeuta / a terapeuta", "therapist", "same word for a man and a woman; only the article changes"),
            DictWord("o paciente / a paciente", "patient"),
            DictWord("o doente / a doente", "patient", "very common in Portuguese hospitals; as an adjective, doente = ill")
        )
    ),
    DictCategory(
        "Therapy & Treatment",
        listOf(
            DictWord("a terapia", "therapy"),
            DictWord("a sessão de terapia", "therapy session", "plural: as sessões de terapia"),
            DictWord("o tratamento", "treatment"),
            DictWord("a receita médica", "prescription", "often just a receita, which also means recipe"),
            DictWord("o comprimido", "pill, tablet", "plural: os comprimidos = pills; a pílula usually means the contraceptive pill"),
            DictWord("a meditação", "meditation"),
            DictWord("a respiração", "breathing"),
            DictWord("respirar fundo", "to breathe deeply"),
            DictWord("os problemas", "issues, problems", "masculine although it ends in -a: o problema"),
            DictWord("os problemas por resolver", "unresolved issues", "also questões por resolver, assuntos mal resolvidos"),
            DictWord("resolver", "to resolve, to solve")
        )
    ),
    DictCategory(
        "Useful Expressions",
        listOf(
            DictWord("Tenho medo de falar em público.", "I'm afraid of speaking in public."),
            DictWord("Estou ansioso. / Estou ansiosa.", "I'm anxious. (said by a man / by a woman)"),
            DictWord("Hoje sinto-me triste.", "I feel sad today."),
            DictWord("Estou muito entusiasmada com a viagem!", "I'm very excited about the trip! (said by a woman)"),
            DictWord("Ando na terapia há seis meses.", "I've been in therapy for six months."),
            DictWord("Tenho uma consulta com a psicóloga amanhã.", "I have an appointment with the psychologist tomorrow."),
            DictWord("Preciso de falar com alguém.", "I need to talk to someone."),
            DictWord("Não me consigo concentrar.", "I can't focus."),
            DictWord("Respira fundo.", "Take a deep breath."),
            DictWord("Não me lembro de nada.", "I don't remember anything."),
            DictWord("Mudei de ideias.", "I changed my mind."),
            DictWord("Discordo de ti.", "I disagree with you."),
            DictWord("Ela convenceu-me a pedir ajuda.", "She convinced me to ask for help."),
            DictWord("Temos problemas por resolver.", "We have unresolved issues.")
        ),
        stacked = true
    )
)

@Composable
fun MindPsychologyScreen(onBack: () -> Unit) {
    DictScreenScaffold(title = "Mind & Psychology", onBack = onBack) {
        items(mindPsychologyCategories) { DictCategoryCard(it) }
    }
}
