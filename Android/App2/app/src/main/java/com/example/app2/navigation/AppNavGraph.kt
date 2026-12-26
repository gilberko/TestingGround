package com.example.app2.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.app2.quiz.ConfigViewModel
import com.example.app2.screens.ConfigScreen
import com.example.app2.screens.HomeScreen
import com.example.app2.screens.PrepQuizScreen
import com.example.app2.screens.PrepResultsScreen
import com.example.app2.screens.QuizScreen
import com.example.app2.screens.RandomSentencesScreen
import com.example.app2.screens.ResultsScreen
import com.example.app2.screens.ConjugationAdvancedScreen
import com.example.app2.screens.ConjugationBasicScreen
import com.example.app2.screens.CommonVerbsScreen
import com.example.app2.screens.NumbersScreen
import com.example.app2.screens.PrepositionsScreen
import com.example.app2.screens.PronunciationScreen
import com.example.app2.screens.TimeExpressionsScreen
import com.example.app2.screens.RulesOfContractionsScreen
import com.example.app2.screens.TutorialScreen
import com.example.app2.screens.DictionaryScreen
import com.example.app2.screens.ColorsScreen
import com.example.app2.screens.NumbersAndColorsScreen
import com.example.app2.screens.AdjectivesScreen
import com.example.app2.screens.AdverbsScreen
import com.example.app2.screens.CommonWordsScreen
import com.example.app2.screens.MovementScreen
import com.example.app2.screens.ReflexiveVerbsScreen
import com.example.app2.screens.MorePrepositionsScreen
import com.example.app2.screens.CliticPronounsScreen
import com.example.app2.screens.IrregularVerbsScreen
import com.example.app2.screens.TenseOverviewScreen
import com.example.app2.screens.TensesScreen
import com.example.app2.screens.ComparisonsScreen
import com.example.app2.screens.QuestionsScreen
import com.example.app2.screens.UsefulVerbsScreen
import com.example.app2.screens.VocabQuizScreen
import com.example.app2.screens.VocabResultsScreen
import com.example.app2.screens.SomeNoneAllScreen
import com.example.app2.screens.ConfusingVerbsScreen
import com.example.app2.screens.TechWordsScreen
import com.example.app2.screens.GreetingsScreen
import com.example.app2.screens.MathScreen
import com.example.app2.screens.ConnectorsScreen
import com.example.app2.screens.VacationScreen
import com.example.app2.screens.WorkplacesScreen
import com.example.app2.screens.WeatherScreen
import com.example.app2.screens.ClothesScreen
import com.example.app2.screens.DemonstrativesScreen
import com.example.app2.screens.ClarificationsScreen
import com.example.app2.screens.EPvsBPScreen
import com.example.app2.screens.PortuguesePhrasesScreen
import com.example.app2.screens.CookingScreen
import com.example.app2.screens.NegationScreen
import com.example.app2.screens.ParaPorAScreen
import com.example.app2.screens.PossessivesScreen
import com.example.app2.screens.DictUsefulVerbsScreen
import com.example.app2.screens.AuthorsThoughtsScreen
import com.example.app2.screens.HomeImprovementScreen
import com.example.app2.screens.VerbsAndTensesScreen
import com.example.app2.screens.MindPsychologyScreen
import com.example.app2.screens.SportsScreen
import com.example.app2.screens.CountriesScreen
import com.example.app2.screens.MemorizeVocabScreen
import com.example.app2.screens.ConversationsScreen
import com.example.app2.screens.DirectionsConversationScreen
import com.example.app2.screens.RestaurantConversationScreen
import com.example.app2.screens.JobApplicationConversationScreen
import com.example.app2.screens.AirportConversationScreen
import com.example.app2.screens.SchoolConversationScreen
import com.example.app2.screens.WorkMeetingConversationScreen
import com.example.app2.screens.CasualExpressionsScreen
import com.example.app2.screens.CasualMeetingConversationScreen
import com.example.app2.screens.RealEstateConversationScreen
import com.example.app2.screens.LotteryConversationScreen
import com.example.app2.screens.AdjectivesAdverbsScreen
import com.example.app2.screens.MoreTensesScreen
import com.example.app2.screens.BodyAndHealthScreen
import com.example.app2.screens.AdjectiveConjugationScreen
import com.example.app2.screens.AdjectiveDetailScreen
import com.example.app2.screens.ConjugationExamplesScreen
import com.example.app2.screens.ConjugationTablesScreen
import com.example.app2.screens.VerbConjugationByVerbScreen
import com.example.app2.screens.VerbConjugationDetailScreen
import com.example.app2.screens.VerbConjugationTableScreen
import com.example.app2.screens.RegularSampleVerbs
import com.example.app2.screens.IrregularSampleVerbs
import com.example.app2.data.model.QuizDirection
import com.example.app2.data.model.Tense

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Config : Screen("config")
    object Quiz : Screen("quiz")
    object Results : Screen("results")
    object PrepQuiz : Screen("prep_quiz")
    object PrepResults : Screen("prep_results")
    object Tutorial : Screen("tutorial")
    object ConjugationBasic : Screen("tutorial_conj_basic")
    object ConjugationAdvanced : Screen("tutorial_conj_advanced")
    object TutorialPrepositions : Screen("tutorial_prepositions")
    object TutorialPronunciation : Screen("tutorial_pronunciation")
    object TutorialCommonVerbs : Screen("tutorial_common_verbs")
    object TutorialTimeExpressions : Screen("tutorial_time_expressions")
    object TutorialNumbers : Screen("tutorial_numbers")
    object Dictionary : Screen("dictionary")
    object DictColors : Screen("dict_colors")
    object DictNumbersAndColors : Screen("dict_numbers_and_colors")
    object DictAdjectives : Screen("dict_adjectives")
    object DictAdverbs : Screen("dict_adverbs")
    object DictCommonWords : Screen("dict_common_words")
    object DictMovement : Screen("dict_movement")
    object TutorialReflexiveVerbs : Screen("tutorial_reflexive_verbs")
    object TutorialMorePrepositions : Screen("tutorial_more_prepositions")
    object TutorialCliticPronouns : Screen("tutorial_clitic_pronouns")
    object TutorialIrregularVerbs : Screen("tutorial_irregular_verbs")
    object TutorialUsefulVerbs : Screen("tutorial_useful_verbs")
    object TutorialTenses : Screen("tutorial_tenses")
    object TutorialComparisons : Screen("tutorial_comparisons")
    object TutorialQuestions : Screen("tutorial_questions")
    object DictSomeNoneAll : Screen("dict_some_none_all")
    object DictConfusingVerbs : Screen("dict_confusing_verbs")
    object DictTechWords : Screen("dict_tech_words")
    object DictGreetings : Screen("dict_greetings")
    object DictMath : Screen("dict_math")
    object DictConnectors : Screen("dict_connectors")
    object DictVacation : Screen("dict_vacation")
    object DictWorkplaces : Screen("dict_workplaces")
    object DictWeather : Screen("dict_weather")
    object DictClothes : Screen("dict_clothes")
    object TutorialDemonstratives : Screen("tutorial_demonstratives")
    object TutorialClarifications : Screen("tutorial_clarifications")
    object EPvsBP : Screen("ep_vs_bp")
    object DictPortuguesePhrases : Screen("dict_portuguese_phrases")
    object DictCooking : Screen("dict_cooking")
    object TutorialNegation : Screen("tutorial_negation")
    object TutorialAuthorsThoughts : Screen("tutorial_authors_thoughts")
    object DictHomeImprovement : Screen("dict_home_improvement")
    object DictSports : Screen("dict_sports")
    object DictCountries : Screen("dict_countries")
    object DictBodyAndHealth : Screen("dict_body_and_health")
    object VocabQuizEnToPt : Screen("vocab_quiz_en_to_pt")
    object VocabQuizPtToEn : Screen("vocab_quiz_pt_to_en")
    object VocabResultsEnToPt : Screen("vocab_results_en_to_pt")
    object VocabResultsPtToEn : Screen("vocab_results_pt_to_en")
    object MemorizeVocabEnToPt : Screen("memorize_vocab_en_to_pt")
    object MemorizeVocabPtToEn : Screen("memorize_vocab_pt_to_en")
    object Conversations : Screen("conversations")
    object ConversationDirections : Screen("conversation_directions")
    object ConversationRestaurant : Screen("conversation_restaurant")
    object ConversationJobApplication : Screen("conversation_job_application")
    object ConversationAirport : Screen("conversation_airport")
    object ConversationSchool : Screen("conversation_school")
    object ConversationWorkMeeting : Screen("conversation_work_meeting")
    object DictCasualExpressions : Screen("dict_casual_expressions")
    object ConversationCasualMeeting : Screen("conversation_casual_meeting")
    object ConversationRealEstate : Screen("conversation_real_estate")
    object ConversationLottery : Screen("conversation_lottery")
    object TutorialAdjectivesAdverbs : Screen("tutorial_adjectives_adverbs")
    object TutorialMoreTenses : Screen("tutorial_more_tenses")
    object TutorialVerbsAndTenses : Screen("tutorial_verbs_and_tenses")
    object TutorialTenseOverview : Screen("tutorial_tense_overview")
    object TutorialParaPorA : Screen("tutorial_para_por_a")
    object TutorialPossessives : Screen("tutorial_possessives")
    object TutorialRulesOfContractions : Screen("tutorial_rules_of_contractions")
    object DictUsefulVerbs : Screen("dict_useful_verbs")
    object DictMindPsychology : Screen("dict_mind_psychology")
    object ConjugationTables : Screen("conjugation_tables")
    object ConjTablePresentIndicative : Screen("conj_table_present_indicative")
    object ConjTablePastIndicative : Screen("conj_table_past_indicative")
    object ConjTableFutureIndicative : Screen("conj_table_future_indicative")
    object ConjTableConjunctive : Screen("conj_table_conjunctive")
    object ConjTableConditional : Screen("conj_table_conditional")
    object ConjTableImperative : Screen("conj_table_imperative")
    object ConjTableNegativeImperative : Screen("conj_table_negative_imperative")
    object ConjugationExamples : Screen("conjugation_examples")
    object RandomSentences : Screen("random_sentences")
    object AdjectiveConjugation : Screen("adjective_conjugation")
    object AdjectiveDetail : Screen("adjective_conjugation/{key}") {
        fun of(key: String) = "adjective_conjugation/${Uri.encode(key)}"
    }
    object VerbConjugationByVerb : Screen("verb_conjugation")
    object VerbConjugationDetail : Screen("verb_conjugation/{key}") {
        fun of(key: String) = "verb_conjugation/${Uri.encode(key)}"
    }
    object ConjTableMaisQuePerfeito : Screen("conj_table_mais_que_perfeito")
    object ConjTablePersonalInfinitive : Screen("conj_table_personal_infinitive")
    object ConjTableIrregularVerbs : Screen("conj_table_irregular_verbs")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    // Created outside NavHost so it is scoped to the Activity, shared across all screens
    val configViewModel: ConfigViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onStartQuiz = { navController.navigate(Screen.Quiz.route) },
                onOpenConfig = { navController.navigate(Screen.Config.route) },
                onStartPrepQuiz = { navController.navigate(Screen.PrepQuiz.route) },
                onOpenTutorial = { navController.navigate(Screen.Tutorial.route) },
                onOpenDictionary = { navController.navigate(Screen.Dictionary.route) },
                onStartVocabQuizEnToPt = { navController.navigate(Screen.VocabQuizEnToPt.route) },
                onStartVocabQuizPtToEn = { navController.navigate(Screen.VocabQuizPtToEn.route) },
                onStartMemorizeEnToPt = { navController.navigate(Screen.MemorizeVocabEnToPt.route) },
                onStartMemorizePtToEn = { navController.navigate(Screen.MemorizeVocabPtToEn.route) },
                onOpenEPvsBP = { navController.navigate(Screen.EPvsBP.route) },
                onOpenConversations = { navController.navigate(Screen.Conversations.route) },
                onOpenConjugationTables = { navController.navigate(Screen.ConjugationTables.route) },
                onOpenConjugationExamples = { navController.navigate(Screen.ConjugationExamples.route) },
                onOpenRandomSentences = { navController.navigate(Screen.RandomSentences.route) }
            )
        }
        composable(Screen.RandomSentences.route) {
            RandomSentencesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Config.route) {
            ConfigScreen(
                configViewModel = configViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Quiz.route) {
            val quizMode by configViewModel.quizMode.collectAsState()
            QuizScreen(
                configViewModel = configViewModel,
                onQuizComplete = { navController.navigate(Screen.Results.route) },
                quizMode = quizMode,
                onOpenTutorial = { navController.navigate(Screen.Tutorial.route) }
            )
        }
        composable(Screen.Results.route) {
            ResultsScreen(
                navController = navController,
                onPlayAgain = {
                    navController.popBackStack(Screen.Quiz.route, inclusive = true)
                    navController.navigate(Screen.Quiz.route)
                },
                onHome = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
        composable(Screen.PrepQuiz.route) {
            PrepQuizScreen(
                onQuizComplete = { navController.navigate(Screen.PrepResults.route) },
                onOpenTutorial = { navController.navigate(Screen.Tutorial.route) }
            )
        }
        composable(Screen.Tutorial.route) {
            TutorialScreen(
                onBack = { navController.popBackStack() },
                onVerbsAndTenses = { navController.navigate(Screen.TutorialVerbsAndTenses.route) },
                onPrepositions = { navController.navigate(Screen.TutorialPrepositions.route) },
                onPronunciation = { navController.navigate(Screen.TutorialPronunciation.route) },
                onMorePrepositions = { navController.navigate(Screen.TutorialMorePrepositions.route) },
                onParaPorA = { navController.navigate(Screen.TutorialParaPorA.route) },
                onCliticPronouns = { navController.navigate(Screen.TutorialCliticPronouns.route) },
                onComparisons = { navController.navigate(Screen.TutorialComparisons.route) },
                onQuestions = { navController.navigate(Screen.TutorialQuestions.route) },
                onDemonstratives = { navController.navigate(Screen.TutorialDemonstratives.route) },
                onNegation = { navController.navigate(Screen.TutorialNegation.route) },
                onSomeNoneAll = { navController.navigate(Screen.DictSomeNoneAll.route) },
                onConnectors = { navController.navigate(Screen.DictConnectors.route) },
                onAdjectivesAdverbs = { navController.navigate(Screen.TutorialAdjectivesAdverbs.route) },
                onPossessives = { navController.navigate(Screen.TutorialPossessives.route) },
                onRulesOfContractions = { navController.navigate(Screen.TutorialRulesOfContractions.route) }
            )
        }
        composable(Screen.TutorialVerbsAndTenses.route) {
            VerbsAndTensesScreen(
                onBack = { navController.popBackStack() },
                onTenseOverview = { navController.navigate(Screen.TutorialTenseOverview.route) },
                onConjugationBasic = { navController.navigate(Screen.ConjugationBasic.route) },
                onConjugationAdvanced = { navController.navigate(Screen.ConjugationAdvanced.route) },
                onReflexiveVerbs = { navController.navigate(Screen.TutorialReflexiveVerbs.route) },
                onIrregularVerbs = { navController.navigate(Screen.TutorialIrregularVerbs.route) },
                onUsefulVerbs = { navController.navigate(Screen.TutorialUsefulVerbs.route) },
                onTenses = { navController.navigate(Screen.TutorialTenses.route) },
                onMoreTenses = { navController.navigate(Screen.TutorialMoreTenses.route) },
                onClarifications = { navController.navigate(Screen.TutorialClarifications.route) },
                onAuthorsThoughts = { navController.navigate(Screen.TutorialAuthorsThoughts.route) }
            )
        }
        composable(Screen.TutorialTenseOverview.route) {
            TenseOverviewScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialAdjectivesAdverbs.route) {
            AdjectivesAdverbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialMoreTenses.route) {
            MoreTensesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialParaPorA.route) {
            ParaPorAScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialRulesOfContractions.route) {
            RulesOfContractionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialPossessives.route) {
            PossessivesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictMindPsychology.route) {
            MindPsychologyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictUsefulVerbs.route) {
            DictUsefulVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialNegation.route) {
            NegationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialAuthorsThoughts.route) {
            AuthorsThoughtsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Dictionary.route) {
            DictionaryScreen(
                onBack = { navController.popBackStack() },
                onCommonVerbs = { navController.navigate(Screen.TutorialCommonVerbs.route) },
                onTimeExpressions = { navController.navigate(Screen.TutorialTimeExpressions.route) },
                onNumbersAndColors = { navController.navigate(Screen.DictNumbersAndColors.route) },
                onAdjectives = { navController.navigate(Screen.DictAdjectives.route) },
                onAdverbs = { navController.navigate(Screen.DictAdverbs.route) },
                onCommonWords = { navController.navigate(Screen.DictCommonWords.route) },
                onMovement = { navController.navigate(Screen.DictMovement.route) },
                onConfusingVerbs = { navController.navigate(Screen.DictConfusingVerbs.route) },
                onTechWords = { navController.navigate(Screen.DictTechWords.route) },
                onGreetings = { navController.navigate(Screen.DictGreetings.route) },
                onMath = { navController.navigate(Screen.DictMath.route) },
                onVacation = { navController.navigate(Screen.DictVacation.route) },
                onWorkplaces = { navController.navigate(Screen.DictWorkplaces.route) },
                onWeather = { navController.navigate(Screen.DictWeather.route) },
                onClothes = { navController.navigate(Screen.DictClothes.route) },
                onPortuguesePhrases = { navController.navigate(Screen.DictPortuguesePhrases.route) },
                onCooking = { navController.navigate(Screen.DictCooking.route) },
                onHomeImprovement = { navController.navigate(Screen.DictHomeImprovement.route) },
                onSports = { navController.navigate(Screen.DictSports.route) },
                onCountries = { navController.navigate(Screen.DictCountries.route) },
                onCasualExpressions = { navController.navigate(Screen.DictCasualExpressions.route) },
                onBodyAndHealth = { navController.navigate(Screen.DictBodyAndHealth.route) },
                onUsefulVerbs = { navController.navigate(Screen.DictUsefulVerbs.route) },
                onMindPsychology = { navController.navigate(Screen.DictMindPsychology.route) }
            )
        }
        composable(Screen.DictColors.route) {
            ColorsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictNumbersAndColors.route) {
            NumbersAndColorsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictAdjectives.route) {
            AdjectivesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictAdverbs.route) {
            AdverbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictCommonWords.route) {
            CommonWordsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictMovement.route) {
            MovementScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictSomeNoneAll.route) {
            SomeNoneAllScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictConfusingVerbs.route) {
            ConfusingVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictTechWords.route) {
            TechWordsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictGreetings.route) {
            GreetingsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictMath.route) {
            MathScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictConnectors.route) {
            ConnectorsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictVacation.route) {
            VacationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictWorkplaces.route) {
            WorkplacesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictWeather.route) {
            WeatherScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictClothes.route) {
            ClothesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictPortuguesePhrases.route) {
            PortuguesePhrasesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictCooking.route) {
            CookingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictHomeImprovement.route) {
            HomeImprovementScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictSports.route) {
            SportsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictCountries.route) {
            CountriesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictBodyAndHealth.route) {
            BodyAndHealthScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EPvsBP.route) {
            EPvsBPScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConjugationBasic.route) {
            ConjugationBasicScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConjugationAdvanced.route) {
            ConjugationAdvancedScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialPrepositions.route) {
            PrepositionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialPronunciation.route) {
            PronunciationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialCommonVerbs.route) {
            CommonVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialTimeExpressions.route) {
            TimeExpressionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialNumbers.route) {
            NumbersScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialReflexiveVerbs.route) {
            ReflexiveVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialMorePrepositions.route) {
            MorePrepositionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialCliticPronouns.route) {
            CliticPronounsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialIrregularVerbs.route) {
            IrregularVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialUsefulVerbs.route) {
            UsefulVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialTenses.route) {
            TensesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialComparisons.route) {
            ComparisonsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialQuestions.route) {
            QuestionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialDemonstratives.route) {
            DemonstrativesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorialClarifications.route) {
            ClarificationsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.VocabQuizEnToPt.route) {
            VocabQuizScreen(
                direction = QuizDirection.EN_TO_PT,
                configViewModel = configViewModel,
                onQuizComplete = { navController.navigate(Screen.VocabResultsEnToPt.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.VocabQuizPtToEn.route) {
            VocabQuizScreen(
                direction = QuizDirection.PT_TO_EN,
                configViewModel = configViewModel,
                onQuizComplete = { navController.navigate(Screen.VocabResultsPtToEn.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.VocabResultsEnToPt.route) {
            VocabResultsScreen(
                navController = navController,
                quizRoute = Screen.VocabQuizEnToPt.route,
                onPlayAgain = {
                    navController.popBackStack(Screen.VocabQuizEnToPt.route, inclusive = true)
                    navController.navigate(Screen.VocabQuizEnToPt.route)
                },
                onHome = { navController.popBackStack(Screen.Home.route, inclusive = false) }
            )
        }
        composable(Screen.VocabResultsPtToEn.route) {
            VocabResultsScreen(
                navController = navController,
                quizRoute = Screen.VocabQuizPtToEn.route,
                onPlayAgain = {
                    navController.popBackStack(Screen.VocabQuizPtToEn.route, inclusive = true)
                    navController.navigate(Screen.VocabQuizPtToEn.route)
                },
                onHome = { navController.popBackStack(Screen.Home.route, inclusive = false) }
            )
        }
        composable(Screen.PrepResults.route) {
            PrepResultsScreen(
                navController = navController,
                onPlayAgain = {
                    navController.popBackStack(Screen.PrepQuiz.route, inclusive = true)
                    navController.navigate(Screen.PrepQuiz.route)
                },
                onHome = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
        composable(Screen.MemorizeVocabEnToPt.route) {
            MemorizeVocabScreen(
                direction = QuizDirection.EN_TO_PT,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.MemorizeVocabPtToEn.route) {
            MemorizeVocabScreen(
                direction = QuizDirection.PT_TO_EN,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Conversations.route) {
            ConversationsScreen(
                onBack = { navController.popBackStack() },
                onDirections = { navController.navigate(Screen.ConversationDirections.route) },
                onRestaurant = { navController.navigate(Screen.ConversationRestaurant.route) },
                onJobApplication = { navController.navigate(Screen.ConversationJobApplication.route) },
                onAirport = { navController.navigate(Screen.ConversationAirport.route) },
                onSchool = { navController.navigate(Screen.ConversationSchool.route) },
                onWorkMeeting = { navController.navigate(Screen.ConversationWorkMeeting.route) },
                onCasualMeeting = { navController.navigate(Screen.ConversationCasualMeeting.route) },
                onRealEstate = { navController.navigate(Screen.ConversationRealEstate.route) },
                onLottery = { navController.navigate(Screen.ConversationLottery.route) }
            )
        }
        composable(Screen.ConversationDirections.route) {
            DirectionsConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationRestaurant.route) {
            RestaurantConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationJobApplication.route) {
            JobApplicationConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationAirport.route) {
            AirportConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationSchool.route) {
            SchoolConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationWorkMeeting.route) {
            WorkMeetingConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictCasualExpressions.route) {
            CasualExpressionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationCasualMeeting.route) {
            CasualMeetingConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationRealEstate.route) {
            RealEstateConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConversationLottery.route) {
            LotteryConversationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ConjugationTables.route) {
            ConjugationTablesScreen(
                onBack = { navController.popBackStack() },
                onPresentIndicative = { navController.navigate(Screen.ConjTablePresentIndicative.route) },
                onPastIndicative = { navController.navigate(Screen.ConjTablePastIndicative.route) },
                onFutureIndicative = { navController.navigate(Screen.ConjTableFutureIndicative.route) },
                onConjunctive = { navController.navigate(Screen.ConjTableConjunctive.route) },
                onConditional = { navController.navigate(Screen.ConjTableConditional.route) },
                onImperative = { navController.navigate(Screen.ConjTableImperative.route) },
                onNegativeImperative = { navController.navigate(Screen.ConjTableNegativeImperative.route) },
                onMaisQuePerfeito = { navController.navigate(Screen.ConjTableMaisQuePerfeito.route) },
                onPersonalInfinitive = { navController.navigate(Screen.ConjTablePersonalInfinitive.route) },
                onIrregularVerbs = { navController.navigate(Screen.ConjTableIrregularVerbs.route) }
            )
        }
        composable(Screen.ConjTablePresentIndicative.route) {
            VerbConjugationTableScreen(
                title = "Present Indicative",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(Tense.INDICATIVO_PRESENTE),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTablePastIndicative.route) {
            VerbConjugationTableScreen(
                title = "Past Indicative",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(
                    Tense.INDICATIVO_PRETERITO_PERFEITO,
                    Tense.INDICATIVO_PRETERITO_IMPERFEITO
                ),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTableFutureIndicative.route) {
            VerbConjugationTableScreen(
                title = "Future Indicative",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(Tense.INDICATIVO_FUTURO),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTableConjunctive.route) {
            VerbConjugationTableScreen(
                title = "Conjunctive",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(
                    Tense.CONJUNTIVO_PRETERITO_IMPERFEITO,
                    Tense.CONJUNTIVO_PRESENTE,
                    Tense.CONJUNTIVO_FUTURO
                ),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTableConditional.route) {
            VerbConjugationTableScreen(
                title = "Conditional",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(Tense.INDICATIVO_CONDICIONAL),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTableImperative.route) {
            VerbConjugationTableScreen(
                title = "Imperative",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(Tense.IMPERATIVO_AFIRMATIVO, Tense.IMPERATIVO_NEGATIVO),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTableNegativeImperative.route) {
            VerbConjugationTableScreen(
                title = "Negative Imperative",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(Tense.IMPERATIVO_NEGATIVO),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjugationExamples.route) {
            ConjugationExamplesScreen(
                onBack = { navController.popBackStack() },
                onAdjectives = { navController.navigate(Screen.AdjectiveConjugation.route) },
                onVerbs = { navController.navigate(Screen.VerbConjugationByVerb.route) }
            )
        }
        composable(Screen.AdjectiveConjugation.route) {
            AdjectiveConjugationScreen(
                onBack = { navController.popBackStack() },
                onAdjective = { navController.navigate(Screen.AdjectiveDetail.of(it)) }
            )
        }
        composable(Screen.AdjectiveDetail.route) { entry ->
            AdjectiveDetailScreen(
                adjectiveKey = entry.arguments?.getString("key").orEmpty(),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.VerbConjugationByVerb.route) {
            VerbConjugationByVerbScreen(
                onBack = { navController.popBackStack() },
                onVerb = { navController.navigate(Screen.VerbConjugationDetail.of(it)) }
            )
        }
        composable(Screen.VerbConjugationDetail.route) { entry ->
            VerbConjugationDetailScreen(
                infinitive = entry.arguments?.getString("key").orEmpty(),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTableMaisQuePerfeito.route) {
            VerbConjugationTableScreen(
                title = "Mais Que Perfeito",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(Tense.INDICATIVO_PRETERITO_MAIS_QUE_PERFEITO),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTablePersonalInfinitive.route) {
            VerbConjugationTableScreen(
                title = "Personal Infinitive",
                verbInfinitives = RegularSampleVerbs,
                tenses = listOf(Tense.INFINITIVO_PESSOAL),
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ConjTableIrregularVerbs.route) {
            VerbConjugationTableScreen(
                title = "Irregular Verbs",
                verbInfinitives = IrregularSampleVerbs,
                tenses = listOf(
                    Tense.INDICATIVO_PRESENTE,
                    Tense.INDICATIVO_PRETERITO_PERFEITO,
                    Tense.INDICATIVO_PRETERITO_IMPERFEITO,
                    Tense.INDICATIVO_PRETERITO_MAIS_QUE_PERFEITO,
                    Tense.INDICATIVO_FUTURO,
                    Tense.CONJUNTIVO_PRETERITO_IMPERFEITO,
                    Tense.CONJUNTIVO_PRESENTE,
                    Tense.CONJUNTIVO_FUTURO,
                    Tense.INDICATIVO_CONDICIONAL,
                    Tense.IMPERATIVO_AFIRMATIVO,
                    Tense.IMPERATIVO_NEGATIVO,
                    Tense.INFINITIVO_PESSOAL
                ),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
