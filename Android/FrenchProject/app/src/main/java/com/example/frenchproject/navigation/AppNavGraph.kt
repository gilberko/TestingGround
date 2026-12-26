package com.example.frenchproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.frenchproject.screens.DictionaryHubScreen
import com.example.frenchproject.screens.DictionaryQuizScreen
import com.example.frenchproject.screens.HomeScreen
import com.example.frenchproject.screens.LearningHubScreen
import com.example.frenchproject.screens.RandomSentencesScreen
import com.example.frenchproject.screens.SimpleDialoguesHubScreen
import com.example.frenchproject.screens.SplashScreen
import com.example.frenchproject.screens.VerbsTensesHubScreen
import com.example.frenchproject.screens.dialogues.AskingForDirectionsScreen
import com.example.frenchproject.screens.dialogues.AtTheAirportScreen
import com.example.frenchproject.screens.dialogues.AtTheGarageScreen
import com.example.frenchproject.screens.dialogues.AtTheRestaurantScreen
import com.example.frenchproject.screens.dialogues.CoffeeScreen
import com.example.frenchproject.screens.dialogues.HowWasSchoolScreen
import com.example.frenchproject.screens.dialogues.JobInterviewScreen
import com.example.frenchproject.screens.dialogues.PlanningAVacationScreen
import com.example.frenchproject.screens.dialogues.SimpleIntroductionScreen
import com.example.frenchproject.screens.dialogues.SoftwareEngineeringBugsScreen
import com.example.frenchproject.screens.dictionary.CountriesScreen
import com.example.frenchproject.screens.dictionary.HomeImprovementScreen
import com.example.frenchproject.screens.dictionary.NatureScreen
import com.example.frenchproject.screens.dictionary.SportsScreen
import com.example.frenchproject.screens.dictionary.TechScreen
import com.example.frenchproject.screens.dictionary.TrafficDirectionsGeographyScreen
import com.example.frenchproject.screens.learning.ALotOrALittleScreen
import com.example.frenchproject.screens.learning.ComparisonsScreen
import com.example.frenchproject.screens.learning.ConditionalsScreen
import com.example.frenchproject.screens.learning.EveryoneNooneScreen
import com.example.frenchproject.screens.learning.ObjectPronounsScreen
import com.example.frenchproject.screens.learning.PossessiveScreen
import com.example.frenchproject.screens.dictionary.AdjectivesScreen
import com.example.frenchproject.screens.dictionary.AnimalsScreen
import com.example.frenchproject.screens.dictionary.ColorsScreen
import com.example.frenchproject.screens.dictionary.CommonVerbsScreen
import com.example.frenchproject.screens.dictionary.FoodScreen
import com.example.frenchproject.screens.dictionary.GreetingsScreen
import com.example.frenchproject.screens.dictionary.JobsScreen
import com.example.frenchproject.screens.dictionary.NumbersScreen
import com.example.frenchproject.screens.dictionary.SchoolWorkScreen
import com.example.frenchproject.screens.dictionary.TimesScreen
import com.example.frenchproject.screens.learning.ArticlesScreen
import com.example.frenchproject.screens.learning.AskingQuestionsScreen
import com.example.frenchproject.screens.learning.DemonstrativesScreen
import com.example.frenchproject.screens.learning.NegationScreen
import com.example.frenchproject.screens.learning.PassiveScreen
import com.example.frenchproject.screens.learning.PrepositionsScreen
import com.example.frenchproject.screens.learning.EtreAvoirScreen
import com.example.frenchproject.screens.learning.ReflexiveVerbsScreen
import com.example.frenchproject.screens.learning.SubjectPronounsScreen
import com.example.frenchproject.screens.learning.TalkingAboutTimeScreen
import com.example.frenchproject.screens.learning.Tenses2Screen
import com.example.frenchproject.screens.learning.TensesScreen

sealed class Screen(val route: String) {
    object Splash            : Screen("splash")
    object Home              : Screen("home")
    object LearningHub       : Screen("learning_hub")
    object DictionaryHub     : Screen("dictionary_hub")
    object SubjectPronouns   : Screen("subject_pronouns")
    object Articles          : Screen("articles")
    object EtreAvoir         : Screen("etre_avoir")
    object Tenses            : Screen("tenses")
    object ReflexiveVerbs    : Screen("reflexive_verbs")
    object AskingQuestions   : Screen("asking_questions")
    object Demonstratives    : Screen("demonstratives")
    object Negation          : Screen("negation")
    object Colors            : Screen("colors")
    object Animals           : Screen("animals")
    object CommonVerbs       : Screen("common_verbs")
    object Adjectives        : Screen("adjectives")
    object SchoolWork        : Screen("school_work")
    object Greetings         : Screen("greetings")
    object Food              : Screen("food")
    object Numbers           : Screen("numbers")
    object Times             : Screen("times")
    object Jobs              : Screen("jobs")
    object Prepositions      : Screen("prepositions")
    object Passive           : Screen("passive")
    object Conditionals      : Screen("conditionals")
    object HomeImprovement   : Screen("home_improvement")
    object Sports            : Screen("sports")
    object ObjectPronouns    : Screen("object_pronouns")
    object Possessive        : Screen("possessive")
    object Comparisons       : Screen("comparisons")
    object Nature            : Screen("nature")
    object Tech              : Screen("tech")
    object EveryoneNoone     : Screen("everyone_noone")
    object ALotOrALittle     : Screen("a_lot_or_a_little")
    object Countries         : Screen("countries")
    object Tenses2           : Screen("tenses_2")
    object TrafficDirectionsGeography : Screen("traffic_directions_geography")
    object SimpleDialogues   : Screen("simple_dialogues")
    object Directions        : Screen("directions_dialogue")
    object SimpleIntro       : Screen("simple_intro_dialogue")
    object AtRestaurant      : Screen("at_restaurant_dialogue")
    object AtAirport         : Screen("at_airport_dialogue")
    object JobInterview      : Screen("job_interview_dialogue")
    object Coffee            : Screen("coffee_dialogue")
    object HowWasSchool      : Screen("how_was_school_dialogue")
    object AtTheGarage       : Screen("at_the_garage_dialogue")
    object SoftwareBugs      : Screen("software_bugs_dialogue")
    object PlanningVacation  : Screen("planning_vacation_dialogue")
    object DictionaryQuiz    : Screen("dictionary_quiz")
    object VerbsTenses       : Screen("verbs_tenses")
    object TalkingAboutTime  : Screen("talking_about_time")
    object RandomSentences   : Screen("random_sentences")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onLearning   = { navController.navigate(Screen.LearningHub.route) },
                onDictionary = { navController.navigate(Screen.DictionaryHub.route) },
                onDialogues  = { navController.navigate(Screen.SimpleDialogues.route) },
                onDictionaryQuiz = { navController.navigate(Screen.DictionaryQuiz.route) },
                onRandomSentences = { navController.navigate(Screen.RandomSentences.route) }
            )
        }
        composable(Screen.LearningHub.route) {
            LearningHubScreen(
                onBack             = { navController.popBackStack() },
                onSubjectPronouns  = { navController.navigate(Screen.SubjectPronouns.route) },
                onArticles         = { navController.navigate(Screen.Articles.route) },
                onVerbsTenses      = { navController.navigate(Screen.VerbsTenses.route) },
                onTalkingAboutTime = { navController.navigate(Screen.TalkingAboutTime.route) },
                onAskingQuestions  = { navController.navigate(Screen.AskingQuestions.route) },
                onDemonstratives   = { navController.navigate(Screen.Demonstratives.route) },
                onNegation         = { navController.navigate(Screen.Negation.route) },
                onPrepositions     = { navController.navigate(Screen.Prepositions.route) },
                onObjectPronouns   = { navController.navigate(Screen.ObjectPronouns.route) },
                onPossessive       = { navController.navigate(Screen.Possessive.route) },
                onComparisons      = { navController.navigate(Screen.Comparisons.route) },
                onEveryoneNoone    = { navController.navigate(Screen.EveryoneNoone.route) },
                onALotOrALittle    = { navController.navigate(Screen.ALotOrALittle.route) }
            )
        }
        composable(Screen.VerbsTenses.route) {
            VerbsTensesHubScreen(
                onBack           = { navController.popBackStack() },
                onEtreAvoir      = { navController.navigate(Screen.EtreAvoir.route) },
                onTenses         = { navController.navigate(Screen.Tenses.route) },
                onTenses2        = { navController.navigate(Screen.Tenses2.route) },
                onReflexiveVerbs = { navController.navigate(Screen.ReflexiveVerbs.route) },
                onPassive        = { navController.navigate(Screen.Passive.route) },
                onConditionals   = { navController.navigate(Screen.Conditionals.route) }
            )
        }
        composable(Screen.TalkingAboutTime.route) {
            TalkingAboutTimeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.RandomSentences.route) {
            RandomSentencesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictionaryHub.route) {
            DictionaryHubScreen(
                onBack         = { navController.popBackStack() },
                onColors       = { navController.navigate(Screen.Colors.route) },
                onAnimals      = { navController.navigate(Screen.Animals.route) },
                onCommonVerbs  = { navController.navigate(Screen.CommonVerbs.route) },
                onAdjectives   = { navController.navigate(Screen.Adjectives.route) },
                onSchoolWork   = { navController.navigate(Screen.SchoolWork.route) },
                onGreetings    = { navController.navigate(Screen.Greetings.route) },
                onFood         = { navController.navigate(Screen.Food.route) },
                onNumbers      = { navController.navigate(Screen.Numbers.route) },
                onTimes            = { navController.navigate(Screen.Times.route) },
                onJobs             = { navController.navigate(Screen.Jobs.route) },
                onHomeImprovement  = { navController.navigate(Screen.HomeImprovement.route) },
                onSports           = { navController.navigate(Screen.Sports.route) },
                onNature           = { navController.navigate(Screen.Nature.route) },
                onTech             = { navController.navigate(Screen.Tech.route) },
                onCountries        = { navController.navigate(Screen.Countries.route) },
                onTrafficDirectionsGeography = { navController.navigate(Screen.TrafficDirectionsGeography.route) }
            )
        }
        composable(Screen.SubjectPronouns.route) {
            SubjectPronounsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Articles.route) {
            ArticlesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EtreAvoir.route) {
            EtreAvoirScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Tenses.route) {
            TensesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ReflexiveVerbs.route) {
            ReflexiveVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AskingQuestions.route) {
            AskingQuestionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Demonstratives.route) {
            DemonstrativesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Negation.route) {
            NegationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Colors.route) {
            ColorsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Animals.route) {
            AnimalsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.CommonVerbs.route) {
            CommonVerbsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Adjectives.route) {
            AdjectivesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.SchoolWork.route) {
            SchoolWorkScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Greetings.route) {
            GreetingsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Food.route) {
            FoodScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Numbers.route) {
            NumbersScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Times.route) {
            TimesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Jobs.route) {
            JobsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Prepositions.route) {
            PrepositionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Passive.route) {
            PassiveScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Conditionals.route) {
            ConditionalsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.HomeImprovement.route) {
            HomeImprovementScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Sports.route) {
            SportsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ObjectPronouns.route) {
            ObjectPronounsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Possessive.route) {
            PossessiveScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Comparisons.route) {
            ComparisonsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Nature.route) {
            NatureScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Tech.route) {
            TechScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EveryoneNoone.route) {
            EveryoneNooneScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ALotOrALittle.route) {
            ALotOrALittleScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Countries.route) {
            CountriesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Tenses2.route) {
            Tenses2Screen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TrafficDirectionsGeography.route) {
            TrafficDirectionsGeographyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.SimpleDialogues.route) {
            SimpleDialoguesHubScreen(
                onBack         = { navController.popBackStack() },
                onDirections   = { navController.navigate(Screen.Directions.route) },
                onIntroduction = { navController.navigate(Screen.SimpleIntro.route) },
                onRestaurant   = { navController.navigate(Screen.AtRestaurant.route) },
                onAirport      = { navController.navigate(Screen.AtAirport.route) },
                onJobInterview = { navController.navigate(Screen.JobInterview.route) },
                onCoffee       = { navController.navigate(Screen.Coffee.route) },
                onSchool       = { navController.navigate(Screen.HowWasSchool.route) },
                onGarage       = { navController.navigate(Screen.AtTheGarage.route) },
                onBugs         = { navController.navigate(Screen.SoftwareBugs.route) },
                onVacation     = { navController.navigate(Screen.PlanningVacation.route) }
            )
        }
        composable(Screen.Directions.route) {
            AskingForDirectionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.SimpleIntro.route) {
            SimpleIntroductionScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AtRestaurant.route) {
            AtTheRestaurantScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AtAirport.route) {
            AtTheAirportScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.JobInterview.route) {
            JobInterviewScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Coffee.route) {
            CoffeeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.HowWasSchool.route) {
            HowWasSchoolScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AtTheGarage.route) {
            AtTheGarageScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.SoftwareBugs.route) {
            SoftwareEngineeringBugsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.PlanningVacation.route) {
            PlanningAVacationScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DictionaryQuiz.route) {
            DictionaryQuizScreen(
                onBack = { navController.popBackStack() },
                onHome = { navController.popBackStack(Screen.Home.route, inclusive = false) }
            )
        }
    }
}
