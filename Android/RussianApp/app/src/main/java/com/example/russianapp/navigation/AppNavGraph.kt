package com.example.russianapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.russianapp.screens.AboutAPersonScreen
import com.example.russianapp.screens.QuestionsScreen
import com.example.russianapp.screens.RandomSentencesScreen
import com.example.russianapp.screens.BasicWordsScreen
import com.example.russianapp.screens.ThisAndThatScreen
import com.example.russianapp.screens.AirportConversationScreen
import com.example.russianapp.screens.BeachConversationScreen
import com.example.russianapp.screens.CafeJobConversationScreen
import com.example.russianapp.screens.ConversationsScreen
import com.example.russianapp.screens.DirectionsConversationScreen
import com.example.russianapp.screens.RestaurantConversationScreen
import com.example.russianapp.screens.TechMeetingConversationScreen
import com.example.russianapp.screens.ClothesScreen
import com.example.russianapp.screens.CountriesScreen
import com.example.russianapp.screens.CookingScreen
import com.example.russianapp.screens.OfficeSchoolScreen
import com.example.russianapp.screens.VacationScreen
import com.example.russianapp.screens.ComparisonsScreen
import com.example.russianapp.screens.AdjectivesAndAdverbsScreen
import com.example.russianapp.screens.AdjectivesScreen
import com.example.russianapp.screens.ConditionalsScreen
import com.example.russianapp.screens.DateTimeScreen
import com.example.russianapp.screens.NegationScreen
import com.example.russianapp.screens.NiVsNeScreen
import com.example.russianapp.screens.NounDeclensionScreen
import com.example.russianapp.screens.PrepositionsScreen
import com.example.russianapp.screens.AdverbsScreen
import com.example.russianapp.screens.PeopleAnimalsScreen
import com.example.russianapp.screens.PlacesScreen
import com.example.russianapp.screens.WorkScreen
import com.example.russianapp.screens.AlphabetScreen
import com.example.russianapp.screens.ColorsScreen
import com.example.russianapp.screens.ConfigScreen
import com.example.russianapp.screens.DictionaryScreen
import com.example.russianapp.screens.TimeExpressionsScreen
import com.example.russianapp.screens.WeekdaysMonthsScreen
import com.example.russianapp.screens.FoodScreen
import com.example.russianapp.screens.GrammarCasesScreen
import com.example.russianapp.screens.HomeScreen
import com.example.russianapp.screens.MovementScreen
import com.example.russianapp.screens.NumbersScreen
import com.example.russianapp.screens.TutorialScreen
import com.example.russianapp.screens.VerbConjugationScreen
import com.example.russianapp.screens.AdjectiveQuizScreen
import com.example.russianapp.screens.BodyHealthScreen
import com.example.russianapp.screens.HouseScreen
import com.example.russianapp.screens.MindPsychologyScreen
import com.example.russianapp.screens.MiscScreen
import com.example.russianapp.screens.MyselfScreen
import com.example.russianapp.screens.QuantifiersScreen
import com.example.russianapp.screens.ParticipleScreen
import com.example.russianapp.screens.TypesOfAnyScreen
import com.example.russianapp.screens.VerbQuizScreen
import com.example.russianapp.screens.VerbsScreen
import com.example.russianapp.screens.VocabularyEngToRusScreen
import com.example.russianapp.screens.AndAboutIScreen
import com.example.russianapp.screens.VerbPrefixesScreen
import com.example.russianapp.screens.NounCasesQuizScreen
import com.example.russianapp.screens.VocabularyRusToEngScreen
import com.example.russianapp.viewmodel.ConfigViewModel

sealed class Screen(val route: String) {
    object Home                   : Screen("home")
    object Tutorial               : Screen("tutorial")
    object Dictionary             : Screen("dictionary")
    object Config                 : Screen("config")
    object Alphabet               : Screen("alphabet")
    object GrammarCases           : Screen("grammar_cases")
    object VerbConjugation        : Screen("verb_conjugation")
    object AdjectivesAndAdverbs   : Screen("adjectives_and_adverbs")
    object NounDeclension         : Screen("noun_declension")
    object DateTime               : Screen("date_time")
    object Prepositions           : Screen("prepositions")
    object Negation               : Screen("negation")
    object Conditionals           : Screen("conditionals")
    object Participles            : Screen("participles")
    object TypesOfAny             : Screen("types_of_any")
    object DictVerbs              : Screen("dict_verbs")
    object DictColors             : Screen("dict_colors")
    object DictNumbers            : Screen("dict_numbers")
    object DictMovement           : Screen("dict_movement")
    object DictAdjectives         : Screen("dict_adjectives")
    object DictAdverbs            : Screen("dict_adverbs")
    object DictFood               : Screen("dict_food")
    object DictPlaces             : Screen("dict_places")
    object DictPeopleAnimals      : Screen("dict_people_animals")
    object DictWork               : Screen("dict_work")
    object DictHouse              : Screen("dict_house")
    object DictQuantifiers        : Screen("dict_quantifiers")
    object DictClothes            : Screen("dict_clothes")
    object DictVacation           : Screen("dict_vacation")
    object DictCooking            : Screen("dict_cooking")
    object DictOfficeSchool       : Screen("dict_office_school")
    object DictCountries          : Screen("dict_countries")
    object DictBasicWords         : Screen("dict_basic_words")
    object DictWeekdaysMonths     : Screen("dict_weekdays_months")
    object DictTimeExpressions    : Screen("dict_time_expressions")
    object DictMindPsychology     : Screen("dict_mind_psychology")
    object DictBodyHealth         : Screen("dict_body_health")
    object ThisAndThat            : Screen("this_and_that")
    object Questions              : Screen("questions")
    object NiVsNe                 : Screen("ni_vs_ne")
    object Myself                 : Screen("myself")
    object AboutAPerson           : Screen("about_a_person")
    object Comparisons            : Screen("comparisons")
    object Misc                   : Screen("misc")
    object QuizNounCases           : Screen("quiz_noun_cases")
    object QuizAdjective          : Screen("quiz_adjective")
    object QuizVerb               : Screen("quiz_verb")
    object QuizVocabEngToRus      : Screen("quiz_vocab_eng_to_rus")
    object QuizVocabRusToEng      : Screen("quiz_vocab_rus_to_eng")
    object Conversations              : Screen("conversations")
    object ConversationDirections     : Screen("conversation_directions")
    object ConversationRestaurant     : Screen("conversation_restaurant")
    object ConversationBeach          : Screen("conversation_beach")
    object ConversationTechMeeting    : Screen("conversation_tech_meeting")
    object ConversationCafeJob        : Screen("conversation_cafe_job")
    object ConversationAirport        : Screen("conversation_airport")
    object VerbPrefixes               : Screen("verb_prefixes")
    object AndAboutI                  : Screen("and_about_i")
    object RandomSentences            : Screen("random_sentences")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    val configViewModel: ConfigViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onOpenTutorial      = { navController.navigate(Screen.Tutorial.route) },
                onOpenDictionary    = { navController.navigate(Screen.Dictionary.route) },
                onOpenConfig        = { navController.navigate(Screen.Config.route) },
                onOpenNounCasesQuiz = { navController.navigate(Screen.QuizNounCases.route) },
                onOpenAdjectiveQuiz = { navController.navigate(Screen.QuizAdjective.route) },
                onOpenVerbQuiz          = { navController.navigate(Screen.QuizVerb.route) },
                onOpenVocabEngToRus     = { navController.navigate(Screen.QuizVocabEngToRus.route) },
                onOpenVocabRusToEng     = { navController.navigate(Screen.QuizVocabRusToEng.route) },
                onOpenConversations     = { navController.navigate(Screen.Conversations.route) },
                onOpenRandomSentences   = { navController.navigate(Screen.RandomSentences.route) }
            )
        }
        composable(Screen.RandomSentences.route) {
            RandomSentencesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Tutorial.route) {
            TutorialScreen(
                onBack                  = { navController.popBackStack() },
                onAlphabet              = { navController.navigate(Screen.Alphabet.route) },
                onGrammarCases          = { navController.navigate(Screen.GrammarCases.route) },
                onVerbConjugation       = { navController.navigate(Screen.VerbConjugation.route) },
                onAdjectivesAndAdverbs  = { navController.navigate(Screen.AdjectivesAndAdverbs.route) },
                onNounDeclension        = { navController.navigate(Screen.NounDeclension.route) },
                onDateTime              = { navController.navigate(Screen.DateTime.route) },
                onPrepositions          = { navController.navigate(Screen.Prepositions.route) },
                onNegation              = { navController.navigate(Screen.Negation.route) },
                onConditionals          = { navController.navigate(Screen.Conditionals.route) },
                onParticiples           = { navController.navigate(Screen.Participles.route) },
                onTypesOfAny            = { navController.navigate(Screen.TypesOfAny.route) },
                onMyself                = { navController.navigate(Screen.Myself.route) },
                onAboutAPerson          = { navController.navigate(Screen.AboutAPerson.route) },
                onComparisons           = { navController.navigate(Screen.Comparisons.route) },
                onMisc                  = { navController.navigate(Screen.Misc.route) },
                onThisAndThat           = { navController.navigate(Screen.ThisAndThat.route) },
                onQuestions             = { navController.navigate(Screen.Questions.route) },
                onNiVsNe                = { navController.navigate(Screen.NiVsNe.route) },
                onVerbPrefixes          = { navController.navigate(Screen.VerbPrefixes.route) },
                onAndAboutI             = { navController.navigate(Screen.AndAboutI.route) }
            )
        }
        composable(Screen.Dictionary.route) {
            DictionaryScreen(
                onBack          = { navController.popBackStack() },
                onVerbs         = { navController.navigate(Screen.DictVerbs.route) },
                onColors        = { navController.navigate(Screen.DictColors.route) },
                onNumbers       = { navController.navigate(Screen.DictNumbers.route) },
                onMovement      = { navController.navigate(Screen.DictMovement.route) },
                onAdjectives    = { navController.navigate(Screen.DictAdjectives.route) },
                onAdverbs       = { navController.navigate(Screen.DictAdverbs.route) },
                onFood          = { navController.navigate(Screen.DictFood.route) },
                onPlaces        = { navController.navigate(Screen.DictPlaces.route) },
                onPeopleAnimals = { navController.navigate(Screen.DictPeopleAnimals.route) },
                onWork          = { navController.navigate(Screen.DictWork.route) },
                onHouse         = { navController.navigate(Screen.DictHouse.route) },
                onQuantifiers   = { navController.navigate(Screen.DictQuantifiers.route) },
                onClothes       = { navController.navigate(Screen.DictClothes.route) },
                onVacation      = { navController.navigate(Screen.DictVacation.route) },
                onCooking       = { navController.navigate(Screen.DictCooking.route) },
                onOfficeSchool  = { navController.navigate(Screen.DictOfficeSchool.route) },
                onCountries     = { navController.navigate(Screen.DictCountries.route) },
                onBasicWords    = { navController.navigate(Screen.DictBasicWords.route) },
                onWeekdaysMonths  = { navController.navigate(Screen.DictWeekdaysMonths.route) },
                onTimeExpressions = { navController.navigate(Screen.DictTimeExpressions.route) },
                onMindPsychology  = { navController.navigate(Screen.DictMindPsychology.route) },
                onBodyHealth      = { navController.navigate(Screen.DictBodyHealth.route) }
            )
        }
        composable(Screen.Config.route) {
            ConfigScreen(
                configViewModel = configViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Alphabet.route) {
            AlphabetScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.GrammarCases.route) {
            GrammarCasesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.VerbConjugation.route) {
            VerbConjugationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdjectivesAndAdverbs.route) {
            AdjectivesAndAdverbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.NounDeclension.route) {
            NounDeclensionScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DateTime.route) {
            DateTimeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Prepositions.route) {
            PrepositionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Negation.route) {
            NegationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Conditionals.route) {
            ConditionalsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Participles.route) {
            ParticipleScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TypesOfAny.route) {
            TypesOfAnyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictVerbs.route) {
            VerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictColors.route) {
            ColorsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictNumbers.route) {
            NumbersScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictMovement.route) {
            MovementScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictAdjectives.route) {
            AdjectivesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictAdverbs.route) {
            AdverbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictFood.route) {
            FoodScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictPlaces.route) {
            PlacesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictPeopleAnimals.route) {
            PeopleAnimalsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictWork.route) {
            WorkScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictHouse.route) {
            HouseScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictQuantifiers.route) {
            QuantifiersScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictClothes.route) {
            ClothesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictVacation.route) {
            VacationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictCooking.route) {
            CookingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictOfficeSchool.route) {
            OfficeSchoolScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictCountries.route) {
            CountriesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictBasicWords.route) {
            BasicWordsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictWeekdaysMonths.route) {
            WeekdaysMonthsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictTimeExpressions.route) {
            TimeExpressionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictBodyHealth.route) {
            BodyHealthScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictMindPsychology.route) {
            MindPsychologyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ThisAndThat.route) {
            ThisAndThatScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Myself.route) {
            MyselfScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AboutAPerson.route) {
            AboutAPersonScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Comparisons.route) {
            ComparisonsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Misc.route) {
            MiscScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Questions.route) {
            QuestionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.NiVsNe.route) {
            NiVsNeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.QuizNounCases.route) {
            NounCasesQuizScreen(
                configViewModel = configViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.QuizAdjective.route) {
            AdjectiveQuizScreen(
                configViewModel = configViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.QuizVerb.route) {
            VerbQuizScreen(
                configViewModel = configViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.QuizVocabEngToRus.route) {
            VocabularyEngToRusScreen(
                configViewModel = configViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.QuizVocabRusToEng.route) {
            VocabularyRusToEngScreen(
                configViewModel = configViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Conversations.route) {
            ConversationsScreen(
                onBack = { navController.popBackStack() },
                onDirections = { navController.navigate(Screen.ConversationDirections.route) },
                onRestaurant = { navController.navigate(Screen.ConversationRestaurant.route) },
                onBeach = { navController.navigate(Screen.ConversationBeach.route) },
                onTechMeeting = { navController.navigate(Screen.ConversationTechMeeting.route) },
                onCafeJob = { navController.navigate(Screen.ConversationCafeJob.route) },
                onAirport = { navController.navigate(Screen.ConversationAirport.route) }
            )
        }
        composable(Screen.ConversationDirections.route) {
            DirectionsConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationRestaurant.route) {
            RestaurantConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationBeach.route) {
            BeachConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationTechMeeting.route) {
            TechMeetingConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationCafeJob.route) {
            CafeJobConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationAirport.route) {
            AirportConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.VerbPrefixes.route) {
            VerbPrefixesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AndAboutI.route) {
            AndAboutIScreen(onBack = { navController.popBackStack() })
        }
    }
}
