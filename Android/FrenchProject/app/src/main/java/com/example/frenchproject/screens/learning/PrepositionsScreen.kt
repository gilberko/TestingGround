package com.example.frenchproject.screens.learning

import androidx.compose.runtime.Composable

private val prepositionConjunctionSections = listOf(
    PhraseSection(
        "Prepositions: Location / Place",
        listOf(
            PhraseEntry("dans", "in / inside",
                listOf("Le chat est dans la boîte." to "The cat is in the box.",
                    "Elle est dans sa chambre." to "She is in her room.")),
            PhraseEntry("sur", "on / on top of",
                listOf("Le livre est sur la table." to "The book is on the table.",
                    "Il y a une tasse sur le bureau." to "There is a cup on the desk.")),
            PhraseEntry("sous", "under / beneath",
                listOf("Le chat est sous la chaise." to "The cat is under the chair.",
                    "Les clés sont sous le manteau." to "The keys are under the coat.")),
            PhraseEntry("entre", "between",
                listOf("La banque est entre la poste et le café." to "The bank is between the post office and the café.")),
            PhraseEntry("devant", "in front of / ahead",
                listOf("Il attend devant la maison." to "He is waiting in front of the house.",
                    "La voiture est garée devant l'école." to "The car is parked in front of the school.")),
            PhraseEntry("derrière", "behind",
                listOf("Le jardin est derrière la maison." to "The garden is behind the house.",
                    "Il se cache derrière l'arbre." to "He is hiding behind the tree.")),
            PhraseEntry("près de", "near / close to",
                listOf("L'hôtel est près de la gare." to "The hotel is near the station.",
                    "Elle habite près de chez moi." to "She lives near my place.")),
            PhraseEntry("loin de", "far from",
                listOf("La plage est loin d'ici." to "The beach is far from here.",
                    "Il travaille loin de chez lui." to "He works far from home.")),
            PhraseEntry("au-dessus de", "above / over",
                listOf("L'avion vole au-dessus des nuages." to "The plane flies above the clouds.",
                    "La lampe est au-dessus de la table." to "The lamp is above the table.")),
            PhraseEntry("en dessous de", "below / underneath",
                listOf("La cave est en dessous de la maison." to "The cellar is below the house.",
                    "Le thermomètre est en dessous de zéro." to "The thermometer is below zero.")),
            PhraseEntry("en face de", "opposite / across from",
                listOf("La boulangerie est en face de la banque." to "The bakery is across from the bank.",
                    "Il habite en face de l'église." to "He lives opposite the church.")),
            PhraseEntry("chez", "at someone's home / place",
                listOf("Je suis chez moi." to "I am at home.",
                    "On se retrouve chez Marie." to "We'll meet at Marie's place.",
                    "Elle va chez le médecin." to "She's going to the doctor's.")),
            PhraseEntry("à côté de", "next to", listOf(
                    "La pharmacie est à côté de la poste." to "The pharmacy is next to the post office."
                )),
            PhraseEntry("au bord de", "by, on the edge of", listOf(
                    "Ils ont une maison au bord de la mer." to "They have a house by the sea."
                )),
            PhraseEntry("au milieu de", "in the middle of", listOf(
                    "Il y a une table au milieu de la pièce." to "There is a table in the middle of the room."
                )),
            PhraseEntry("autour de", "around", listOf(
                    "Il y a des arbres autour du lac." to "There are trees around the lake."
                ))
        )
    ),
    PhraseSection(
        "Prepositions: Direction / Movement",
        listOf(
            PhraseEntry("à", "to / at / in",
                listOf("Je vais à Paris." to "I'm going to Paris.",
                    "Il est à la maison." to "He is at home.",
                    "Elle habite à Lyon." to "She lives in Lyon.")),
            PhraseEntry("vers", "toward / around (time)",
                listOf("Elle marche vers la gare." to "She is walking toward the station.",
                    "On arrive vers dix heures." to "We're arriving around ten o'clock.")),
            PhraseEntry("jusqu'à", "until / up to / as far as",
                listOf("Je travaille jusqu'à dix-huit heures." to "I work until 6 p.m.",
                    "On a marché jusqu'au village." to "We walked as far as the village.")),
            PhraseEntry("à travers", "across / through",
                listOf("Il court à travers la forêt." to "He runs through the forest.",
                    "La lumière passe à travers la fenêtre." to "The light comes through the window.")),
            PhraseEntry("par", "through / by / via",
                listOf("Passe par la rue principale." to "Go through the main street.",
                    "La lettre est arrivée par la poste." to "The letter arrived by post.")),
            PhraseEntry("le long de", "along", listOf(
                    "On se promène le long de la rivière." to "We are walking along the river."
                ))
        )
    ),
    PhraseSection(
        "Prepositions: Time",
        listOf(
            PhraseEntry("avant", "before",
                listOf("Je mange avant le travail." to "I eat before work.",
                    "Finis ça avant midi." to "Finish this before noon.")),
            PhraseEntry("après", "after",
                listOf("On se retrouve après le dîner." to "We'll meet after dinner.",
                    "Elle part après lui." to "She's leaving after him.")),
            PhraseEntry("pendant", "during / for (a duration)",
                listOf("Il dort pendant le film." to "He sleeps during the film.",
                    "J'ai étudié pendant deux heures." to "I studied for two hours.")),
            PhraseEntry("depuis", "since / for (ongoing from past)",
                listOf("J'habite ici depuis cinq ans." to "I have been living here for five years.",
                    "Elle travaille depuis ce matin." to "She has been working since this morning.")),
            PhraseEntry("dès", "from, as early as", listOf(
                    "Le café ouvre dès six heures." to "The café opens from six o'clock."
                )),
            PhraseEntry("dans", "in (from now)", listOf(
                    "Je reviens dans dix minutes." to "I'll be back in ten minutes."
                )),
            PhraseEntry("en", "in (time taken)", listOf(
                    "J'ai lu ce livre en deux jours." to "I read this book in two days."
                ))
        )
    ),
    PhraseSection(
        "Prepositions: Relationship / Other",
        listOf(
            PhraseEntry("de", "of / from",
                listOf("Le livre de Marie." to "Marie's book. (lit. the book of Marie)",
                    "Je viens de Lyon." to "I come from Lyon.")),
            PhraseEntry("avec", "with",
                listOf("Je viens avec mes amis." to "I'm coming with my friends.",
                    "Il boit son café avec du lait." to "He drinks his coffee with milk.")),
            PhraseEntry("sans", "without",
                listOf("Un café sans sucre, s'il vous plaît." to "A coffee without sugar, please.",
                    "Elle est sortie sans manteau." to "She went out without a coat.")),
            PhraseEntry("pour", "for / in order to",
                listOf("C'est un cadeau pour toi." to "It's a gift for you.",
                    "Il travaille pour vivre." to "He works in order to live.")),
            PhraseEntry("en", "in / by (means of transport or material)",
                listOf("Elle est en France." to "She is in France.",
                    "On y va en train." to "We're going there by train.",
                    "Une robe en soie." to "A silk dress.")),
            PhraseEntry("contre", "against", listOf(
                    "Il est contre cette idée." to "He is against this idea.",
                    "Le vélo est contre le mur." to "The bike is against the wall."
                )),
            PhraseEntry("parmi", "among", listOf(
                    "Il y a un médecin parmi nous." to "There is a doctor among us."
                )),
            PhraseEntry("selon", "according to", listOf(
                    "Selon la météo, il va pleuvoir." to "According to the forecast, it is going to rain."
                )),
            PhraseEntry("malgré", "despite", listOf(
                    "Nous sommes sortis malgré la pluie." to "We went out despite the rain."
                )),
            PhraseEntry("sauf", "except", listOf(
                    "Le magasin est ouvert tous les jours sauf le dimanche." to "The shop is open every day except Sunday."
                )),
            PhraseEntry("grâce à", "thanks to", listOf(
                    "J'ai réussi grâce à toi." to "I succeeded thanks to you."
                )),
            PhraseEntry("à cause de", "because of (often negative)", listOf(
                    "Le train est en retard à cause de la neige." to "The train is late because of the snow."
                )),
            PhraseEntry("au lieu de", "instead of", listOf(
                    "Prends le bus au lieu de la voiture." to "Take the bus instead of the car."
                )),
            PhraseEntry("à propos de", "about, concerning", listOf(
                    "J'ai une question à propos du contrat." to "I have a question about the contract."
                ))
        )
    ),
    PhraseSection(
        "Conjunctions: And, Or, But",
        listOf(
            PhraseEntry("et", "and", listOf(
                    "Je prends un café et un croissant." to "I'll have a coffee and a croissant."
                )),
            PhraseEntry("ou", "or", listOf(
                    "Tu préfères le thé ou le café ?" to "Do you prefer tea or coffee?"
                ), note = "Do not confuse it with où (where), which has an accent."),
            PhraseEntry("mais", "but", listOf(
                    "Il est petit, mais très fort." to "He is small, but very strong."
                )),
            PhraseEntry("ni ... ni", "neither ... nor", listOf(
                    "Je ne bois ni thé ni café." to "I drink neither tea nor coffee."
                ), note = "The verb takes ne, and un / du / des disappear."),
            PhraseEntry("soit ... soit", "either ... or", listOf(
                    "On part soit lundi, soit mardi." to "We are leaving either on Monday or on Tuesday."
                )),
            PhraseEntry("et ... et", "both ... and", listOf(
                    "Elle parle et le français et l'arabe." to "She speaks both French and Arabic."
                )),
            PhraseEntry("non seulement ... mais aussi", "not only ... but also", listOf(
                    "Il est non seulement gentil, mais aussi drôle." to "He is not only kind, but also funny."
                )),
            PhraseEntry("ou bien", "or else, or", listOf(
                    "On mange ici, ou bien on sort ?" to "Shall we eat here, or go out?"
                )),
            PhraseEntry("sinon", "otherwise, or else", listOf(
                    "Dépêche-toi, sinon on va rater le train." to "Hurry up, or else we'll miss the train."
                ))
        )
    ),
    PhraseSection(
        "Conjunctions: Linking a Clause",
        listOf(
            PhraseEntry("que", "that", listOf(
                    "Je pense que tu as raison." to "I think that you are right.",
                    "Il dit qu'il est malade." to "He says he is ill."
                ), note = "Never dropped in French, unlike \"that\". It becomes qu' before a vowel."),
            PhraseEntry("si", "if, whether", listOf(
                    "Je ne sais pas s'il vient." to "I don't know if he is coming."
                ), note = "si + il / ils = s'il / s'ils; but si elle, si on do not contract.")
        )
    ),
    PhraseSection(
        "Conjunctions: Cause",
        listOf(
            PhraseEntry("parce que", "because", listOf(
                    "Je reste ici parce que je suis fatigué." to "I'm staying here because I'm tired.",
                    "Elle rit parce qu'elle est contente." to "She is laughing because she is happy."
                )),
            PhraseEntry("car", "because, for", listOf(
                    "Il est absent, car il est malade." to "He is absent, for he is ill."
                ), note = "More formal and mostly written. It does not begin a sentence that answers pourquoi."),
            PhraseEntry("puisque", "since, seeing that", listOf(
                    "Puisque tu es là, aide-moi." to "Since you're here, help me."
                ), note = "Used when the reason is already known."),
            PhraseEntry("comme", "as, since", listOf(
                    "Comme il pleut, on reste à la maison." to "As it's raining, we're staying at home."
                ), note = "With this meaning it comes at the start of the sentence."),
            PhraseEntry("étant donné que", "given that", listOf(
                    "Étant donné qu'il est tard, je rentre." to "Given that it's late, I'm going home."
                ))
        )
    ),
    PhraseSection(
        "Conjunctions: Result",
        listOf(
            PhraseEntry("donc", "so, therefore", listOf(
                    "Je suis malade, donc je reste au lit." to "I'm ill, so I'm staying in bed."
                )),
            PhraseEntry("alors", "so, then", listOf(
                    "Il faisait froid, alors j'ai mis un manteau." to "It was cold, so I put on a coat."
                )),
            PhraseEntry("c'est pourquoi", "that is why", listOf(
                    "Le métro est en grève, c'est pourquoi je suis en retard." to "The metro is on strike, that's why I'm late."
                )),
            PhraseEntry("si bien que", "so, with the result that", listOf(
                    "Il a plu toute la nuit, si bien que la route est inondée." to "It rained all night, so the road is flooded."
                )),
            PhraseEntry("de sorte que", "so that, with the result that", listOf(
                    "Il a parlé fort, de sorte que tout le monde a entendu." to "He spoke loudly, so everyone heard."
                ), note = "Indicative for an actual result; subjunctive for a goal.")
        )
    ),
    PhraseSection(
        "Conjunctions: Time",
        listOf(
            PhraseEntry("quand", "when", listOf(
                    "Appelle-moi quand tu arrives." to "Call me when you arrive.",
                    "Quand j'aurai le temps, je viendrai." to "When I have time, I'll come."
                ), note = "For the future, French uses the future after quand."),
            PhraseEntry("lorsque", "when (more formal)", listOf(
                    "Lorsqu'il est entré, tout le monde s'est tu." to "When he came in, everyone fell silent."
                )),
            PhraseEntry("pendant que", "while", listOf(
                    "Je cuisine pendant que tu mets la table." to "I'm cooking while you lay the table."
                )),
            PhraseEntry("dès que", "as soon as", listOf(
                    "Je t'appelle dès que j'arrive." to "I'll call you as soon as I arrive."
                )),
            PhraseEntry("aussitôt que", "as soon as", listOf(
                    "Il est parti aussitôt qu'il a fini." to "He left as soon as he finished."
                )),
            PhraseEntry("depuis que", "since", listOf(
                    "Je dors mieux depuis que j'habite ici." to "I've been sleeping better since I've lived here."
                )),
            PhraseEntry("tant que", "as long as", listOf(
                    "Tant qu'il pleut, on ne sort pas." to "As long as it's raining, we're not going out."
                )),
            PhraseEntry("chaque fois que", "every time", listOf(
                    "Chaque fois que je le vois, il sourit." to "Every time I see him, he smiles."
                )),
            PhraseEntry("après que", "after", listOf(
                    "Après qu'elle est partie, j'ai rangé la maison." to "After she left, I tidied the house."
                ), note = "Followed by the indicative in standard French, although many people use the subjunctive."),
            PhraseEntry("avant que", "before", listOf(
                    "Rentrons avant qu'il fasse nuit." to "Let's go home before it gets dark."
                ), note = "+ subjunctive."),
            PhraseEntry("jusqu'à ce que", "until", listOf(
                    "Attends ici jusqu'à ce que je revienne." to "Wait here until I come back."
                ), note = "+ subjunctive.")
        )
    ),
    PhraseSection(
        "Conjunctions: Condition",
        listOf(
            PhraseEntry("si", "if", listOf(
                    "Si tu veux, on peut sortir." to "If you like, we can go out.",
                    "Si j'avais de l'argent, je voyagerais." to "If I had money, I would travel."
                ), note = "Never the future or conditional directly after si meaning \"if\"."),
            PhraseEntry("même si", "even if", listOf(
                    "Même s'il pleut, j'irai courir." to "Even if it rains, I'll go running."
                )),
            PhraseEntry("au cas où", "in case", listOf(
                    "Prends un parapluie au cas où il pleuvrait." to "Take an umbrella in case it rains."
                ), note = "+ conditional."),
            PhraseEntry("à condition que", "on condition that, provided that", listOf(
                    "Tu peux sortir à condition que tu finisses tes devoirs." to "You can go out provided that you finish your homework."
                ), note = "+ subjunctive."),
            PhraseEntry("pourvu que", "provided that; let's hope that", listOf(
                    "Pourvu qu'il fasse beau demain !" to "Let's hope the weather is nice tomorrow!"
                ), note = "+ subjunctive."),
            PhraseEntry("à moins que", "unless", listOf(
                    "On ira à la plage, à moins qu'il ne pleuve." to "We'll go to the beach, unless it rains."
                ), note = "+ subjunctive. The ne is optional and is not negative.")
        )
    ),
    PhraseSection(
        "Conjunctions: Contrast",
        listOf(
            PhraseEntry("pourtant", "yet, however", listOf(
                    "Il est tard, pourtant je n'ai pas sommeil." to "It's late, yet I'm not sleepy."
                ), note = "Strictly an adverb, but used to link sentences."),
            PhraseEntry("cependant", "however", listOf(
                    "Le prix est élevé ; cependant, la qualité est bonne." to "The price is high; however, the quality is good."
                ), note = "Strictly an adverb, more formal than mais."),
            PhraseEntry("alors que", "whereas, while", listOf(
                    "Il aime la mer, alors que je préfère la montagne." to "He likes the sea, whereas I prefer the mountains."
                )),
            PhraseEntry("tandis que", "while, whereas", listOf(
                    "Elle travaille tandis que lui dort." to "She is working while he sleeps."
                )),
            PhraseEntry("bien que", "although", listOf(
                    "Bien qu'il soit tard, je ne suis pas fatigué." to "Although it's late, I'm not tired."
                ), note = "+ subjunctive."),
            PhraseEntry("quoique", "although", listOf(
                    "Quoiqu'elle soit jeune, elle a beaucoup d'expérience." to "Although she is young, she has a lot of experience."
                ), note = "+ subjunctive. More formal than bien que."),
            PhraseEntry("sans que", "without", listOf(
                    "Il est sorti sans que je le voie." to "He went out without my seeing him."
                ), note = "+ subjunctive.")
        )
    ),
    PhraseSection(
        "Conjunctions: Purpose and Manner",
        listOf(
            PhraseEntry("pour que", "so that", listOf(
                    "Parle plus fort pour que je t'entende." to "Speak louder so that I can hear you."
                ), note = "+ subjunctive. With the same subject, use pour + infinitive."),
            PhraseEntry("afin que", "so that (more formal)", listOf(
                    "Je vous écris afin que vous soyez informé." to "I am writing to you so that you are informed."
                ), note = "+ subjunctive."),
            PhraseEntry("de peur que", "for fear that", listOf(
                    "Je parle doucement de peur qu'il ne se réveille." to "I'm speaking softly for fear that he will wake up."
                ), note = "+ subjunctive. The ne is optional and is not negative."),
            PhraseEntry("comme", "as, like", listOf(
                    "Fais comme tu veux." to "Do as you like."
                )),
            PhraseEntry("comme si", "as if", listOf(
                    "Il fait comme s'il ne savait pas." to "He acts as if he didn't know."
                ), note = "Followed by the imparfait or plus-que-parfait.")
        )
    )
)

@Composable
fun PrepositionsScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Prepositions and Conjunctions",
        intro = "Prepositions link nouns, pronouns, and phrases to other parts of the sentence. Several French prepositions — especially à and de — contract with the definite articles le and les: à + le = au, à + les = aux, de + le = du, de + les = des.\n\nConjunctions join words or whole clauses. Those marked \"+ subjunctive\" need the subjunctive after them.",
        sections = prepositionConjunctionSections,
        onBack = onBack
    )
}
