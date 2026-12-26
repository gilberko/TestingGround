package com.example.frenchproject.screens.learning

import androidx.compose.runtime.Composable

private val timeSections = listOf(
    PhraseSection(
        "Days of the Week",
        listOf(
            PhraseEntry("lundi", "Monday"),
            PhraseEntry("mardi", "Tuesday"),
            PhraseEntry("mercredi", "Wednesday"),
            PhraseEntry("jeudi", "Thursday"),
            PhraseEntry("vendredi", "Friday"),
            PhraseEntry("samedi", "Saturday"),
            PhraseEntry("dimanche", "Sunday"),
            PhraseEntry("lundi (no article)", "on Monday (one particular Monday)", listOf(
                    "Je pars lundi." to "I'm leaving on Monday.",
                    "On se voit samedi ?" to "Shall we meet on Saturday?"
                )),
            PhraseEntry("le lundi", "on Mondays, every Monday", listOf(
                    "Le lundi, je travaille à la maison." to "On Mondays I work from home.",
                    "Le musée est fermé le mardi." to "The museum is closed on Tuesdays."
                )),
            PhraseEntry("lundi prochain / lundi dernier", "next Monday / last Monday", listOf(
                    "Je l'ai vue lundi dernier." to "I saw her last Monday."
                )),
            PhraseEntry("le week-end", "the weekend, at weekends", listOf(
                    "Qu'est-ce que tu fais ce week-end ?" to "What are you doing this weekend?"
                )),
            PhraseEntry("Quel jour sommes-nous ? / On est quel jour ?", "What day is it?", listOf(
                    "On est mardi." to "It's Tuesday.",
                    "Nous sommes jeudi." to "It's Thursday."
                ))
        ),
        intro = "All masculine and written with a small letter. The week starts on Monday."
    ),
    PhraseSection(
        "Months",
        listOf(
            PhraseEntry("janvier", "January"),
            PhraseEntry("février", "February"),
            PhraseEntry("mars", "March"),
            PhraseEntry("avril", "April"),
            PhraseEntry("mai", "May"),
            PhraseEntry("juin", "June"),
            PhraseEntry("juillet", "July"),
            PhraseEntry("août", "August", listOf(
                    "Il fait très chaud en août." to "It is very hot in August."
                ), note = "Pronounced \"oo\" or \"oot\"."),
            PhraseEntry("septembre", "September"),
            PhraseEntry("octobre", "October"),
            PhraseEntry("novembre", "November"),
            PhraseEntry("décembre", "December"),
            PhraseEntry("en mars / au mois de mars", "in March / in the month of March", listOf(
                    "Je suis né en mars." to "I was born in March.",
                    "Ils se marient au mois de juin." to "They are getting married in June."
                )),
            PhraseEntry("début mai / fin mai", "at the beginning / end of May", listOf(
                    "On part début mai." to "We're leaving at the beginning of May."
                )),
            PhraseEntry("à la mi-juillet", "in mid-July", listOf(
                    "Les travaux finissent à la mi-juillet." to "The work finishes in mid-July."
                ))
        ),
        intro = "Also masculine and written with a small letter."
    ),
    PhraseSection(
        "Saying a Specific Date",
        listOf(
            PhraseEntry("le 14 juillet 2026", "14 July 2026 (le quatorze juillet deux mille vingt-six)", listOf(
                    "Je suis arrivé le 14 juillet 2026." to "I arrived on 14 July 2026."
                )),
            PhraseEntry("le premier mai", "the first of May", listOf(
                    "Le premier mai est un jour férié." to "The first of May is a public holiday."
                ), note = "Written le 1er mai."),
            PhraseEntry("le deux mai", "the second of May", listOf(
                    "Mon anniversaire est le deux mai." to "My birthday is on the second of May."
                ), note = "Not \"le deuxième mai\"."),
            PhraseEntry("le lundi 5 octobre", "Monday 5 October", listOf(
                    "La réunion est le lundi 5 octobre." to "The meeting is on Monday 5 October."
                )),
            PhraseEntry("Quelle est la date aujourd'hui ?", "What is today's date?", listOf(
                    "Nous sommes le 3 juin." to "It's the 3rd of June."
                )),
            PhraseEntry("On est le combien ?", "What's the date? (informal)", listOf(
                    "On est le 20." to "It's the 20th."
                )),
            PhraseEntry("en 1998", "in 1998 (en mille neuf cent quatre-vingt-dix-huit)", listOf(
                    "Elle est née en 1998." to "She was born in 1998."
                )),
            PhraseEntry("dans les années 80", "in the 80s (dans les années quatre-vingt)", listOf(
                    "Cette chanson date des années 80." to "This song is from the 80s."
                )),
            PhraseEntry("05/10/2026", "5 October 2026", note = "In figures the day comes first, then the month."),
            PhraseEntry("du 3 au 10 août", "from the 3rd to the 10th of August", listOf(
                    "Je suis en vacances du 3 au 10 août." to "I'm on holiday from 3 to 10 August."
                ))
        ),
        intro = "Pattern: le + number + month + year. Use ordinary numbers (deux, trois ...), except for the 1st: le premier. There is no word for \"on\" or \"of\"."
    ),
    PhraseSection(
        "Asking What Time It Is",
        listOf(
            PhraseEntry("Quelle heure est-il ?", "What time is it? (standard)"),
            PhraseEntry("Il est quelle heure ?", "What time is it? (everyday)"),
            PhraseEntry("Vous avez l'heure, s'il vous plaît ?", "Do you have the time, please? (to a stranger)"),
            PhraseEntry("À quelle heure ... ?", "At what time ...?", listOf(
                    "À quelle heure part le train ?" to "What time does the train leave?",
                    "Il part à neuf heures." to "It leaves at nine o'clock."
                ))
        )
    ),
    PhraseSection(
        "Telling the Time",
        listOf(
            PhraseEntry("Il est une heure.", "It's one o'clock.", note = "Heure is singular with une and feminine, so une, not un."),
            PhraseEntry("Il est deux heures.", "It's two o'clock."),
            PhraseEntry("Il est dix heures cinq.", "It's five past ten."),
            PhraseEntry("Il est dix heures dix.", "It's ten past ten."),
            PhraseEntry("Il est dix heures et quart.", "It's a quarter past ten."),
            PhraseEntry("Il est dix heures vingt.", "It's twenty past ten."),
            PhraseEntry("Il est dix heures et demie.", "It's half past ten."),
            PhraseEntry("Il est onze heures moins vingt-cinq.", "It's twenty-five to eleven.", note = "After the half hour, name the next hour and take minutes away: moins = minus."),
            PhraseEntry("Il est onze heures moins le quart.", "It's a quarter to eleven.", note = "Et quart, but moins le quart."),
            PhraseEntry("Il est onze heures moins dix.", "It's ten to eleven."),
            PhraseEntry("Il est onze heures moins cinq.", "It's five to eleven."),
            PhraseEntry("Il est midi. / Il est minuit.", "It's noon. / It's midnight."),
            PhraseEntry("Il est midi et demi.", "It's half past twelve (noon).", note = "Demi has no -e here, because midi and minuit are masculine. Heure is feminine: une heure et demie."),
            PhraseEntry("Il est trois heures pile.", "It's exactly three o'clock."),
            PhraseEntry("vers huit heures", "at around eight", listOf(
                    "J'arrive vers huit heures." to "I'll arrive at around eight."
                )),
            PhraseEntry("une demi-heure", "half an hour", listOf(
                    "J'attends depuis une demi-heure." to "I've been waiting for half an hour."
                )),
            PhraseEntry("un quart d'heure", "a quarter of an hour", listOf(
                    "Il arrive dans un quart d'heure." to "He's coming in a quarter of an hour."
                )),
            PhraseEntry("trois quarts d'heure", "three quarters of an hour", listOf(
                    "Le trajet dure trois quarts d'heure." to "The journey takes three quarters of an hour."
                ))
        ),
        intro = "Pattern: il est + number + heure(s) + minutes. The word heure(s) is not left out, unlike \"o'clock\". The minutes follow directly, without a word for \"past\"."
    ),
    PhraseSection(
        "\"Fourteen\" or \"Two in the Afternoon\"?",
        listOf(
            PhraseEntry("Il est quatorze heures.", "It's 2 p.m. (24-hour clock)", listOf(
                    "Votre rendez-vous est à quatorze heures." to "Your appointment is at 2 p.m."
                )),
            PhraseEntry("Il est deux heures de l'après-midi.", "It's two in the afternoon.", listOf(
                    "On se retrouve à deux heures ?" to "Shall we meet at two?"
                )),
            PhraseEntry("huit heures du matin", "eight in the morning", listOf(
                    "Il se lève à huit heures du matin." to "He gets up at eight in the morning."
                )),
            PhraseEntry("huit heures du soir", "eight in the evening", listOf(
                    "Le film commence à huit heures du soir." to "The film starts at eight in the evening."
                )),
            PhraseEntry("quatorze heures quinze", "2:15 p.m.", note = "With the 24-hour clock say plain numbers: quinze, trente, quarante-cinq. Et quart, et demie and moins le quart belong to the 12-hour clock."),
            PhraseEntry("quatorze heures trente", "2:30 p.m. (written 14 h 30)", note = "Not \"quatorze heures et demie\". In conversation: deux heures et demie."),
            PhraseEntry("quatorze heures quarante-cinq", "2:45 p.m.", note = "In conversation: trois heures moins le quart."),
            PhraseEntry("treize heures", "1 p.m. (une heure)"),
            PhraseEntry("quinze heures", "3 p.m. (trois heures)"),
            PhraseEntry("seize heures", "4 p.m. (quatre heures)"),
            PhraseEntry("dix-sept heures", "5 p.m. (cinq heures)"),
            PhraseEntry("dix-huit heures", "6 p.m. (six heures)"),
            PhraseEntry("dix-neuf heures", "7 p.m. (sept heures)"),
            PhraseEntry("vingt heures", "8 p.m. (huit heures)"),
            PhraseEntry("vingt et une heures", "9 p.m. (neuf heures)", note = "Une, because heure is feminine."),
            PhraseEntry("vingt-deux heures", "10 p.m. (dix heures)"),
            PhraseEntry("vingt-trois heures", "11 p.m. (onze heures)"),
            PhraseEntry("zéro heure", "midnight, 00:00 (minuit)", listOf(
                    "Le train part à zéro heure dix." to "The train leaves at 00:10."
                ))
        ),
        intro = "French people say both. The 24-hour clock (quatorze heures) is standard for timetables, appointments, opening hours, work and the news, and many people also use it when talking. In relaxed conversation, deux heures is very common; add de l'après-midi only if it is not clear."
    ),
    PhraseSection(
        "Parts of the Day",
        listOf(
            PhraseEntry("l'aube (f.)", "dawn", listOf(
                    "Il s'est levé à l'aube." to "He got up at dawn."
                )),
            PhraseEntry("le lever du soleil", "sunrise", listOf(
                    "Le lever du soleil est à six heures." to "Sunrise is at six."
                )),
            PhraseEntry("le matin", "the morning", listOf(
                    "Je cours le matin." to "I run in the morning."
                ), note = "No word for \"in\": le matin, le soir, la nuit."),
            PhraseEntry("midi (m.)", "noon, midday", listOf(
                    "On déjeune à midi." to "We have lunch at noon."
                ), note = "French has one word for both noon and midday."),
            PhraseEntry("l'après-midi (m. or f.)", "the afternoon", listOf(
                    "Elle dort l'après-midi." to "She sleeps in the afternoon."
                ), note = "Both genders are correct."),
            PhraseEntry("le coucher du soleil", "sunset", listOf(
                    "On regarde le coucher du soleil." to "We're watching the sunset."
                )),
            PhraseEntry("le soir", "the evening", listOf(
                    "Le soir, je lis." to "In the evening I read."
                )),
            PhraseEntry("la nuit", "the night", listOf(
                    "Il travaille la nuit." to "He works at night."
                )),
            PhraseEntry("minuit (m.)", "midnight", listOf(
                    "Elle est rentrée à minuit." to "She got home at midnight."
                )),
            PhraseEntry("ce matin / cet après-midi / ce soir", "this morning / this afternoon / this evening, tonight", listOf(
                    "Qu'est-ce que tu fais ce soir ?" to "What are you doing tonight?"
                )),
            PhraseEntry("cette nuit", "last night or tonight", listOf(
                    "J'ai mal dormi cette nuit." to "I slept badly last night."
                ), note = "The tense tells you which night is meant."),
            PhraseEntry("hier soir / demain matin", "last night, yesterday evening / tomorrow morning", listOf(
                    "On se voit demain matin." to "See you tomorrow morning."
                )),
            PhraseEntry("la matinée / la soirée / la journée", "the (whole) morning / evening / day", listOf(
                    "J'ai travaillé toute la journée." to "I worked all day.",
                    "Bonne soirée !" to "Have a good evening!"
                ), note = "The -ée forms stress how long it lasts or what you do in it.")
        )
    ),
    PhraseSection(
        "Units of Time",
        listOf(
            PhraseEntry("une seconde", "a second", listOf(
                    "Attends une seconde !" to "Wait a second!"
                ), note = "The c is pronounced like a g."),
            PhraseEntry("une minute", "a minute", listOf(
                    "Le bus arrive dans deux minutes." to "The bus is coming in two minutes."
                )),
            PhraseEntry("une heure", "an hour", listOf(
                    "Le film dure deux heures." to "The film lasts two hours."
                )),
            PhraseEntry("un jour", "a day", listOf(
                    "Il y a sept jours dans une semaine." to "There are seven days in a week."
                )),
            PhraseEntry("une semaine", "a week", listOf(
                    "Je reste une semaine." to "I'm staying for a week."
                )),
            PhraseEntry("huit jours / quinze jours", "a week / two weeks (literally 8 / 15 days)", listOf(
                    "Je pars quinze jours en Italie." to "I'm going to Italy for two weeks."
                )),
            PhraseEntry("un mois", "a month", listOf(
                    "Elle a trois mois." to "She is three months old."
                ), note = "Already ends in -s: un mois, deux mois."),
            PhraseEntry("un an", "a year (counting)", listOf(
                    "J'ai vingt ans." to "I'm twenty years old.",
                    "Il habite ici depuis deux ans." to "He has lived here for two years."
                )),
            PhraseEntry("une année", "a year (the period)", listOf(
                    "Bonne année !" to "Happy New Year!",
                    "cette année" to "this year"
                ), note = "After a number, usually an; with cette, toute, première and so on, année."),
            PhraseEntry("une décennie", "a decade", listOf(
                    "Tout a changé en une décennie." to "Everything changed in a decade."
                ), note = "Une décade traditionally means ten days."),
            PhraseEntry("une dizaine d'années", "about ten years", listOf(
                    "Je l'ai connu il y a une dizaine d'années." to "I met him about ten years ago."
                )),
            PhraseEntry("un siècle", "a century", listOf(
                    "Nous vivons au XXIe siècle." to "We live in the 21st century."
                ))
        )
    ),
    PhraseSection(
        "Seasons",
        listOf(
            PhraseEntry("le printemps — au printemps", "spring — in spring", listOf(
                    "Les arbres fleurissent au printemps." to "The trees blossom in spring."
                )),
            PhraseEntry("l'été — en été", "summer — in summer", listOf(
                    "On va à la mer en été." to "We go to the seaside in summer."
                )),
            PhraseEntry("l'automne — en automne", "autumn, fall — in autumn", listOf(
                    "Les feuilles tombent en automne." to "The leaves fall in autumn."
                )),
            PhraseEntry("l'hiver — en hiver", "winter — in winter", listOf(
                    "Il neige en hiver." to "It snows in winter."
                )),
            PhraseEntry("la saison", "the season", listOf(
                    "Quelle est ta saison préférée ?" to "What is your favourite season?"
                ))
        ),
        intro = "All masculine. En with three of them, but au with printemps."
    ),
    PhraseSection(
        "Now, Today, Yesterday, Tomorrow",
        listOf(
            PhraseEntry("maintenant", "now", listOf(
                    "Je dois partir maintenant." to "I have to leave now."
                )),
            PhraseEntry("en ce moment", "at the moment", listOf(
                    "Elle est très occupée en ce moment." to "She is very busy at the moment."
                )),
            PhraseEntry("tout de suite", "right away", listOf(
                    "J'arrive tout de suite." to "I'm coming right away."
                )),
            PhraseEntry("aujourd'hui", "today", listOf(
                    "Aujourd'hui, il fait beau." to "The weather is nice today."
                )),
            PhraseEntry("hier", "yesterday", listOf(
                    "Hier, j'ai vu Paul." to "Yesterday I saw Paul."
                )),
            PhraseEntry("avant-hier", "the day before yesterday", listOf(
                    "Ils sont arrivés avant-hier." to "They arrived the day before yesterday."
                )),
            PhraseEntry("demain", "tomorrow", listOf(
                    "À demain !" to "See you tomorrow!"
                )),
            PhraseEntry("après-demain", "the day after tomorrow", listOf(
                    "On part après-demain." to "We're leaving the day after tomorrow."
                )),
            PhraseEntry("la veille / le lendemain", "the day before / the next day", listOf(
                    "Le lendemain, il est revenu." to "The next day, he came back."
                ), note = "Used when telling a story about the past or future.")
        )
    ),
    PhraseSection(
        "In 5 Minutes, 5 Minutes Ago",
        listOf(
            PhraseEntry("dans cinq minutes", "in five minutes (from now)", listOf(
                    "Je pars dans cinq minutes." to "I'm leaving in five minutes."
                )),
            PhraseEntry("en cinq minutes", "in five minutes (time taken)", listOf(
                    "J'ai fini en cinq minutes." to "I finished in five minutes."
                ), note = "Dans = when it starts, en = how long it takes."),
            PhraseEntry("il y a cinq minutes", "five minutes ago", listOf(
                    "Il est parti il y a cinq minutes." to "He left five minutes ago."
                ), note = "Il y a goes before the time, unlike \"ago\"."),
            PhraseEntry("il y a une semaine", "a week ago", listOf(
                    "Je l'ai vu il y a une semaine." to "I saw him a week ago."
                )),
            PhraseEntry("il y a longtemps", "a long time ago", listOf(
                    "C'était il y a longtemps." to "It was a long time ago."
                )),
            PhraseEntry("depuis deux heures", "for two hours (still going on)", listOf(
                    "J'attends depuis deux heures." to "I've been waiting for two hours."
                ), note = "French uses the present here."),
            PhraseEntry("pendant deux heures", "for two hours (finished or limited)", listOf(
                    "J'ai attendu pendant deux heures." to "I waited for two hours."
                )),
            PhraseEntry("la semaine prochaine / la semaine dernière", "next week / last week", listOf(
                    "On se voit la semaine prochaine." to "See you next week."
                )),
            PhraseEntry("le mois prochain / l'année dernière", "next month / last year", listOf(
                    "Il a déménagé l'année dernière." to "He moved last year."
                )),
            PhraseEntry("tout à l'heure", "in a little while, or a little while ago", listOf(
                    "À tout à l'heure !" to "See you later!",
                    "Je l'ai vue tout à l'heure." to "I saw her a little while ago."
                ), note = "The tense tells you which one."),
            PhraseEntry("bientôt / plus tard", "soon / later", listOf(
                    "À bientôt !" to "See you soon!",
                    "Je t'appelle plus tard." to "I'll call you later."
                )),
            PhraseEntry("tôt / tard", "early / late (in the day)", listOf(
                    "Je me lève tôt." to "I get up early."
                )),
            PhraseEntry("en avance / à l'heure / en retard", "early / on time / late (for something)", listOf(
                    "Le train est en retard." to "The train is late.",
                    "Elle est toujours à l'heure." to "She is always on time."
                )),
            PhraseEntry("toujours / souvent / parfois / jamais", "always / often / sometimes / never", listOf(
                    "Il n'est jamais en retard." to "He is never late."
                )),
            PhraseEntry("tous les jours / une fois par semaine", "every day / once a week", listOf(
                    "Je nage une fois par semaine." to "I swim once a week."
                ))
        )
    ),
    PhraseSection(
        "More Everyday Examples",
        listOf(
            PhraseEntry("Tu es libre samedi soir ?", "Are you free on Saturday evening?"),
            PhraseEntry("On se retrouve à quelle heure ?", "What time are we meeting?"),
            PhraseEntry("Disons sept heures et demie.", "Let's say half past seven."),
            PhraseEntry("Le magasin ouvre de neuf heures à dix-neuf heures.", "The shop is open from nine a.m. to seven p.m."),
            PhraseEntry("Le dernier métro est à minuit et demi.", "The last metro is at half past midnight."),
            PhraseEntry("Je voudrais un rendez-vous mardi matin.", "I'd like an appointment on Tuesday morning."),
            PhraseEntry("Désolé, je suis en retard de dix minutes.", "Sorry, I'm ten minutes late."),
            PhraseEntry("Ma montre avance de cinq minutes.", "My watch is five minutes fast."),
            PhraseEntry("Mon réveil sonne à six heures et quart.", "My alarm goes off at a quarter past six."),
            PhraseEntry("Ça prend combien de temps ?", "How long does it take?"),
            PhraseEntry("Ça prend environ vingt minutes à pied.", "It takes about twenty minutes on foot."),
            PhraseEntry("Tu as une minute ?", "Do you have a minute?"),
            PhraseEntry("Je n'ai pas le temps.", "I don't have time."),
            PhraseEntry("Il est temps de partir.", "It's time to leave."),
            PhraseEntry("Il est déjà tard.", "It's already late."),
            PhraseEntry("Je reviens dans une heure.", "I'll be back in an hour."),
            PhraseEntry("Je suis arrivé il y a trois jours.", "I arrived three days ago."),
            PhraseEntry("Nous habitons ici depuis 2020.", "We have lived here since 2020."),
            PhraseEntry("Elle travaille du lundi au vendredi.", "She works from Monday to Friday."),
            PhraseEntry("Il faut répondre avant vendredi.", "You have to reply before Friday."),
            PhraseEntry("La réunion est reportée à jeudi prochain.", "The meeting is postponed to next Thursday."),
            PhraseEntry("Je l'attends d'une minute à l'autre.", "I'm expecting him any minute now."),
            PhraseEntry("Ils viennent un week-end sur deux.", "They come every other weekend."),
            PhraseEntry("Je fais les courses deux fois par mois.", "I do the shopping twice a month."),
            PhraseEntry("Quelle est ta date de naissance ?", "What is your date of birth?"),
            PhraseEntry("Je suis née le 21 avril 1990.", "I was born on 21 April 1990. (said by a woman)"),
            PhraseEntry("Les cours commencent début septembre.", "Classes start at the beginning of September."),
            PhraseEntry("Nous partons au ski en février.", "We're going skiing in February."),
            PhraseEntry("L'été dernier, nous sommes allés en Corse.", "Last summer we went to Corsica."),
            PhraseEntry("Il a plu toute la nuit.", "It rained all night."),
            PhraseEntry("Mieux vaut tard que jamais.", "Better late than never."),
            PhraseEntry("Le temps passe vite !", "Time flies!")
        )
    )
)

@Composable
fun TalkingAboutTimeScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Talking about Time",
        intro = "Days, months, dates, the clock, seasons, and how to say when something happens.",
        sections = timeSections,
        onBack = onBack
    )
}
