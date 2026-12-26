package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val countriesSections = listOf(
    PhraseSection(
        "Articles & Prepositions",
        emptyList(),
        intro = "In French, country names have grammatical gender — masculine or feminine — and most take a definite article: " +
            "la (f.), le (m.), l' (before a vowel), les (plural).\n\n" +
            "The article determines which preposition to use:\n\n" +
            "• Feminine (la / l'): en + country,  de / d' + country\n" +
            "  → en France / de France,  en Espagne / d'Espagne\n\n" +
            "• Masculine, consonant (le): au + country,  du + country\n" +
            "  → au Japon / du Japon,  au Maroc / du Maroc\n\n" +
            "• Masculine, vowel (l'): en + country,  d' + country\n" +
            "  → en Iran / d'Iran,  en Irak / d'Irak\n\n" +
            "• Plural (les): aux + country,  des + country\n" +
            "  → aux États-Unis / des États-Unis\n\n" +
            "• No article (islands & a few others): à or en + country,  de / d' + country\n" +
            "  → à Cuba / de Cuba,  à Chypre / de Chypre,  en Israël / d'Israël"
    ),
    PhraseSection(
        "Countries — Europe",
        listOf(
            PhraseEntry("le Portugal", "Portugal", note = "to / in: au Portugal"),
            PhraseEntry("l'Espagne", "Spain", note = "to / in: en Espagne"),
            PhraseEntry("la France", "France", note = "to / in: en France"),
            PhraseEntry("l'Italie", "Italy", note = "to / in: en Italie"),
            PhraseEntry("l'Allemagne", "Germany", note = "to / in: en Allemagne"),
            PhraseEntry("l'Autriche", "Austria", note = "to / in: en Autriche"),
            PhraseEntry("la Suisse", "Switzerland", note = "to / in: en Suisse"),
            PhraseEntry("les Pays-Bas", "Netherlands", note = "to / in: aux Pays-Bas"),
            PhraseEntry("l'Andorre", "Andorra", note = "to / in: en Andorre"),
            PhraseEntry("la Finlande", "Finland", note = "to / in: en Finlande"),
            PhraseEntry("la Suède", "Sweden", note = "to / in: en Suède"),
            PhraseEntry("le Danemark", "Denmark", note = "to / in: au Danemark"),
            PhraseEntry("la Norvège", "Norway", note = "to / in: en Norvège"),
            PhraseEntry("l'Islande", "Iceland", note = "to / in: en Islande"),
            PhraseEntry("la Grande-Bretagne", "Britain", note = "to / in: en Grande-Bretagne"),
            PhraseEntry("l'Angleterre", "England", note = "to / in: en Angleterre"),
            PhraseEntry("l'Écosse", "Scotland", note = "to / in: en Écosse"),
            PhraseEntry("le Pays de Galles", "Wales", note = "to / in: au Pays de Galles"),
            PhraseEntry("la République tchèque", "Czech Republic", note = "to / in: en République tchèque"),
            PhraseEntry("la Hongrie", "Hungary", note = "to / in: en Hongrie"),
            PhraseEntry("la Pologne", "Poland", note = "to / in: en Pologne"),
            PhraseEntry("la Roumanie", "Romania", note = "to / in: en Roumanie"),
            PhraseEntry("la Lituanie", "Lithuania", note = "to / in: en Lituanie"),
            PhraseEntry("l'Ukraine", "Ukraine", note = "to / in: en Ukraine"),
            PhraseEntry("la Russie", "Russia", note = "to / in: en Russie"),
            PhraseEntry("l'Arménie", "Armenia", note = "to / in: en Arménie"),
            PhraseEntry("la Grèce", "Greece", note = "to / in: en Grèce"),
            PhraseEntry("Chypre", "Cyprus", note = "to / in: à Chypre")
        )
    ),
    PhraseSection(
        "Countries — Middle East & Africa",
        listOf(
            PhraseEntry("la Turquie", "Turkey", note = "to / in: en Turquie"),
            PhraseEntry("Israël", "Israel", note = "to / in: en Israël"),
            PhraseEntry("l'Égypte", "Egypt", note = "to / in: en Égypte"),
            PhraseEntry("la Jordanie", "Jordan", note = "to / in: en Jordanie"),
            PhraseEntry("le Maroc", "Morocco", note = "to / in: au Maroc"),
            PhraseEntry("le Liban", "Lebanon", note = "to / in: au Liban"),
            PhraseEntry("la Syrie", "Syria", note = "to / in: en Syrie"),
            PhraseEntry("l'Iran", "Iran", note = "to / in: en Iran"),
            PhraseEntry("l'Irak", "Iraq", note = "to / in: en Irak")
        )
    ),
    PhraseSection(
        "Countries — Asia",
        listOf(
            PhraseEntry("la Chine", "China", note = "to / in: en Chine"),
            PhraseEntry("le Japon", "Japan", note = "to / in: au Japon"),
            PhraseEntry("la Corée du Sud", "South Korea", note = "to / in: en Corée du Sud"),
            PhraseEntry("le Viêt Nam", "Vietnam", note = "to / in: au Viêt Nam"),
            PhraseEntry("la Thaïlande", "Thailand", note = "to / in: en Thaïlande"),
            PhraseEntry("l'Inde", "India", note = "to / in: en Inde"),
            PhraseEntry("le Pakistan", "Pakistan", note = "to / in: au Pakistan")
        )
    ),
    PhraseSection(
        "Countries — Americas",
        listOf(
            PhraseEntry("les États-Unis", "United States", note = "to / in: aux États-Unis"),
            PhraseEntry("le Canada", "Canada", note = "to / in: au Canada"),
            PhraseEntry("le Mexique", "Mexico", note = "to / in: au Mexique"),
            PhraseEntry("Cuba", "Cuba", note = "to / in: à Cuba"),
            PhraseEntry("le Brésil", "Brazil", note = "to / in: au Brésil"),
            PhraseEntry("l'Argentine", "Argentina", note = "to / in: en Argentine"),
            PhraseEntry("le Pérou", "Peru", note = "to / in: au Pérou"),
            PhraseEntry("la Bolivie", "Bolivia", note = "to / in: en Bolivie"),
            PhraseEntry("le Chili", "Chile", note = "to / in: au Chili"),
            PhraseEntry("l'Uruguay", "Uruguay", note = "to / in: en Uruguay"),
            PhraseEntry("le Paraguay", "Paraguay", note = "to / in: au Paraguay")
        )
    ),
    PhraseSection(
        "Countries — Oceania",
        listOf(
            PhraseEntry("l'Australie", "Australia", note = "to / in: en Australie")
        ),
        outro = "From → use de / d' for feminine and vowel-start countries (de France, d'Espagne, d'Iran), " +
            "du for masculine consonant-start (du Japon, du Maroc), des for plural (des États-Unis), " +
            "de / d' for no-article (de Cuba, de Chypre, d'Israël)."
    ),
    PhraseSection(
        "Nationalities",
        listOf(
            PhraseEntry("portugais / portugaise", "Portuguese", note = "Portugal"),
            PhraseEntry("espagnol / espagnole", "Spanish", note = "Spain"),
            PhraseEntry("français / française", "French", note = "France"),
            PhraseEntry("italien / italienne", "Italian", note = "Italy"),
            PhraseEntry("allemand / allemande", "German", note = "Germany"),
            PhraseEntry("autrichien / autrichienne", "Austrian", note = "Austria"),
            PhraseEntry("suisse", "Swiss", note = "Switzerland (invariable)"),
            PhraseEntry("néerlandais / néerlandaise", "Dutch", note = "Netherlands"),
            PhraseEntry("andorran / andorrane", "Andorran", note = "Andorra"),
            PhraseEntry("finlandais / finlandaise", "Finnish", note = "Finland"),
            PhraseEntry("suédois / suédoise", "Swedish", note = "Sweden"),
            PhraseEntry("danois / danoise", "Danish", note = "Denmark"),
            PhraseEntry("norvégien / norvégienne", "Norwegian", note = "Norway"),
            PhraseEntry("islandais / islandaise", "Icelandic", note = "Iceland"),
            PhraseEntry("britannique", "British", note = "Britain (invariable)"),
            PhraseEntry("anglais / anglaise", "English", note = "England"),
            PhraseEntry("écossais / écossaise", "Scottish", note = "Scotland"),
            PhraseEntry("gallois / galloise", "Welsh", note = "Wales"),
            PhraseEntry("tchèque", "Czech", note = "Czech Republic (invariable)"),
            PhraseEntry("hongrois / hongroise", "Hungarian", note = "Hungary"),
            PhraseEntry("polonais / polonaise", "Polish", note = "Poland"),
            PhraseEntry("roumain / roumaine", "Romanian", note = "Romania"),
            PhraseEntry("lituanien / lituanienne", "Lithuanian", note = "Lithuania"),
            PhraseEntry("ukrainien / ukrainienne", "Ukrainian", note = "Ukraine"),
            PhraseEntry("russe", "Russian", note = "Russia (invariable)"),
            PhraseEntry("arménien / arménienne", "Armenian", note = "Armenia"),
            PhraseEntry("grec / grecque", "Greek", note = "Greece (irregular)"),
            PhraseEntry("chypriote", "Cypriot", note = "Cyprus (invariable)"),
            PhraseEntry("turc / turque", "Turkish", note = "Turkey (irregular)"),
            PhraseEntry("israélien / israélienne", "Israeli", note = "Israel"),
            PhraseEntry("égyptien / égyptienne", "Egyptian", note = "Egypt"),
            PhraseEntry("jordanien / jordanienne", "Jordanian", note = "Jordan"),
            PhraseEntry("marocain / marocaine", "Moroccan", note = "Morocco"),
            PhraseEntry("libanais / libanaise", "Lebanese", note = "Lebanon"),
            PhraseEntry("syrien / syrienne", "Syrian", note = "Syria"),
            PhraseEntry("iranien / iranienne", "Iranian", note = "Iran"),
            PhraseEntry("irakien / irakienne", "Iraqi", note = "Iraq"),
            PhraseEntry("chinois / chinoise", "Chinese", note = "China"),
            PhraseEntry("japonais / japonaise", "Japanese", note = "Japan"),
            PhraseEntry("sud-coréen / sud-coréenne", "South Korean", note = "South Korea"),
            PhraseEntry("vietnamien / vietnamienne", "Vietnamese", note = "Vietnam"),
            PhraseEntry("thaïlandais / thaïlandaise", "Thai", note = "Thailand"),
            PhraseEntry("indien / indienne", "Indian", note = "India"),
            PhraseEntry("pakistanais / pakistanaise", "Pakistani", note = "Pakistan"),
            PhraseEntry("américain / américaine", "American", note = "United States"),
            PhraseEntry("canadien / canadienne", "Canadian", note = "Canada"),
            PhraseEntry("mexicain / mexicaine", "Mexican", note = "Mexico"),
            PhraseEntry("cubain / cubaine", "Cuban", note = "Cuba"),
            PhraseEntry("brésilien / brésilienne", "Brazilian", note = "Brazil"),
            PhraseEntry("argentin / argentine", "Argentinian", note = "Argentina"),
            PhraseEntry("péruvien / péruvienne", "Peruvian", note = "Peru"),
            PhraseEntry("bolivien / bolivienne", "Bolivian", note = "Bolivia"),
            PhraseEntry("chilien / chilienne", "Chilean", note = "Chile"),
            PhraseEntry("uruguayen / uruguayenne", "Uruguayan", note = "Uruguay"),
            PhraseEntry("paraguayen / paraguayenne", "Paraguayan", note = "Paraguay"),
            PhraseEntry("australien / australienne", "Australian", note = "Australia")
        ),
        intro = "Nationalities in French are adjectives — they agree in gender and number with the noun they describe " +
            "and are never capitalized (unlike English).\n\n" +
            "Most form the feminine by adding -e: français → française, allemand → allemande.\n" +
            "Some are invariable (same form for M and F): russe, suisse, tchèque, britannique, chypriote.\n" +
            "A few are irregular: grec → grecque,  turc → turque.\n" +
            "Plurals: add -s, unless the word already ends in -s (e.g. français stays français).\n\n" +
            "As a noun for a person, capitalize: un Français, une Française."
    ),
    PhraseSection(
        "Languages",
        listOf(
            PhraseEntry("l'anglais", "English", note = "England, US, Canada, Australia…"),
            PhraseEntry("l'espagnol", "Spanish", note = "Spain, Mexico, Cuba, Argentina, Peru, Bolivia, Chile, Uruguay, Paraguay…"),
            PhraseEntry("le portugais", "Portuguese", note = "Portugal, Brazil"),
            PhraseEntry("le français", "French", note = "France, Canada (partly), Switzerland (partly), Andorra…"),
            PhraseEntry("l'allemand", "German", note = "Germany, Austria, Switzerland (partly)…"),
            PhraseEntry("le russe", "Russian", note = "Russia, Ukraine (partly)…"),
            PhraseEntry("l'arabe", "Arabic", note = "Egypt, Jordan, Morocco, Lebanon, Syria, Iraq…"),
            PhraseEntry("le chinois", "Chinese", note = "China — mandarin: le mandarin"),
            PhraseEntry("le japonais", "Japanese", note = "Japan"),
            PhraseEntry("le coréen", "Korean", note = "South Korea"),
            PhraseEntry("le vietnamien", "Vietnamese", note = "Vietnam"),
            PhraseEntry("le thaï", "Thai", note = "Thailand"),
            PhraseEntry("l'hébreu ★", "Hebrew", note = "Israel — see note below"),
            PhraseEntry("le grec", "Greek", note = "Greece, Cyprus (partly)"),
            PhraseEntry("le finnois ★", "Finnish", note = "Finland — not 'le finlandais'"),
            PhraseEntry("le suédois", "Swedish", note = "Sweden"),
            PhraseEntry("le danois", "Danish", note = "Denmark"),
            PhraseEntry("le norvégien", "Norwegian", note = "Norway"),
            PhraseEntry("l'islandais", "Icelandic", note = "Iceland"),
            PhraseEntry("le polonais", "Polish", note = "Poland"),
            PhraseEntry("le hongrois", "Hungarian", note = "Hungary"),
            PhraseEntry("le tchèque", "Czech", note = "Czech Republic"),
            PhraseEntry("le roumain", "Romanian", note = "Romania"),
            PhraseEntry("le lituanien", "Lithuanian", note = "Lithuania"),
            PhraseEntry("l'ukrainien", "Ukrainian", note = "Ukraine"),
            PhraseEntry("l'arménien", "Armenian", note = "Armenia"),
            PhraseEntry("le turc", "Turkish", note = "Turkey"),
            PhraseEntry("le persan", "Persian / Farsi", note = "Iran"),
            PhraseEntry("le hindi", "Hindi", note = "India (one of many)"),
            PhraseEntry("l'ourdou", "Urdu", note = "Pakistan"),
            PhraseEntry("le néerlandais", "Dutch", note = "Netherlands"),
            PhraseEntry("le catalan", "Catalan", note = "Andorra — main official language")
        ),
        intro = "Language names in French are the same word as the masculine singular nationality adjective " +
            "(e.g. français, anglais, arabe) and are never capitalized.\n\n" +
            "A language name can be used in three ways:\n" +
            "1. As a noun (with article): le français est une belle langue.\n" +
            "2. After parler (no article): je parle français.\n" +
            "3. After en (no article, means 'in [language]'): un livre en français.\n\n" +
            "As an adjective it agrees with the noun: un film français / une chanson française. " +
            "This can mean 'from that country' or 'in that language' — context usually clarifies. " +
            "To be explicit about the language, prefer en: un roman en espagnol.\n\n" +
            "★ Hebrew exception: the noun is l'hébreu (masculine). The adjective is irregular — " +
            "masculine: hébreu, feminine: hébraïque (not hébreue). " +
            "Examples: un texte hébreu / la littérature hébraïque / un livre en hébreu.\n\n" +
            "★ Finnish: the language is le finnois — not le finlandais. " +
            "Finlandais is the nationality adjective; le finnois is the language name."
    ),
    PhraseSection(
        "Key Vocabulary",
        listOf(
            PhraseEntry("la langue", "language (a specific language, e.g. la langue française)"),
            PhraseEntry("le langage", "language (as a concept or style of speech)"),
            PhraseEntry("parler une langue", "to speak a language"),
            PhraseEntry("un étranger / une étrangère", "a foreigner"),
            PhraseEntry("étranger / étrangère", "foreign (adjective)"),
            PhraseEntry("un natif / une native", "a native (person from a place)"),
            PhraseEntry("natif / native", "native (adjective)"),
            PhraseEntry("autochtone", "indigenous / native (invariable, used for both genders)"),
            PhraseEntry("un locuteur natif / une locutrice native", "a native speaker"),
            PhraseEntry("la nation", "nation"),
            PhraseEntry("le pays", "country"),
            PhraseEntry("l'immigration (f.)", "immigration"),
            PhraseEntry("un immigré / une immigrée", "an immigrant (settled)"),
            PhraseEntry("un immigrant / une immigrante", "an immigrant (in process of immigrating)"),
            PhraseEntry("un expatrié / une expatriée", "an expat (informal: un expat / une expat)")
        )
    )
)

@Composable
fun CountriesScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Countries, Nationalities & Languages",
        intro = "",
        sections = countriesSections,
        onBack = onBack
    )
}
