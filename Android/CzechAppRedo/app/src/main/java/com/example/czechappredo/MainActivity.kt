package com.example.czechappredo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "splash") {
                composable("splash") { SplashScreen(navController) }
                composable("home") { HomeScreen(navController) }
                composable("learning") { LearningHubScreen(navController) }
                composable("letters_pronunciation") { LettersPronunciationScreen(navController) }
                composable("nouns_demonstratives") { NounsAndDemonstrativesScreen(navController) }
                composable("cases") { CasesScreen(navController) }
                composable("noun_conjugation_by_endings") { NounConjugationByEndingsScreen(navController) }
                composable("verbs_tenses") { VerbsAndTensesHubScreen(navController) }
                composable("present_tense") { PresentTenseVerbConjugationScreen(navController) }
                composable("dictionary") { DictionaryHubScreen(navController) }
                composable("basic_words") { BasicWordsScreen(navController) }
                composable("greetings") { GreetingsScreen(navController) }
                composable("small_talk") { SmallTalkScreen(navController) }
                composable("writing_speaking") { WritingSpeakingScreen(navController) }
                composable("jobs_professions") { JobsAndProfessionsScreen(navController) }
                composable("places") { PlacesScreen(navController) }
                composable("verbs_of_movement") { VerbsOfMovementScreen(navController) }
                composable("prepositions") { PrepositionsScreen(navController) }
                composable("questions") { QuestionsScreen(navController) }
                composable("useful_verbs") { UsefulVerbsScreen(navController) }
                composable("numbers") { NumbersScreen(navController) }
                composable("movement") { MovementScreen(navController) }
                composable("people_family") { PeopleAndFamilyScreen(navController) }
                composable("transportation") { TransportationScreen(navController) }
                composable("food") { FoodScreen(navController) }
                composable("animals") { AnimalsScreen(navController) }
                composable("adjectives") { AdjectivesScreen(navController) }
                composable("adjectives_list") { AdjectivesListScreen(navController) }
                composable("this_and_that") { ThisAndThatScreen(navController) }
                composable("possessive_pronouns") { PossessivePronounsScreen(navController) }
                composable("colors_materials") { ColorsAndMaterialsScreen(navController) }
                composable("countries") { CountriesScreen(navController) }
                composable("vacation") { VacationScreen(navController) }
                composable("daily_routines") { DailyRoutinesScreen(navController) }
                composable("days_of_week") { DaysOfWeekScreen(navController) }
                composable("quiz_eng_czech") { QuizScreen(navController, engToCzech = true) }
                composable("quiz_czech_eng") { QuizScreen(navController, engToCzech = false) }
                composable("dictionary_quiz") { DictionaryQuizScreen(navController) }
                composable("dictionary_quiz_words/{index}") { back -> DictionaryQuizWordsScreen(navController, back.arguments?.getString("index")?.toIntOrNull() ?: 0) }
                composable("quiz_verb_conjugation") { VerbConjugationQuizScreen(navController) }
                composable("quiz_case_conjugation") { CaseConjugationQuizScreen(navController) }
                composable("dialogues") { DialoguesHubScreen(navController) }
                composable("dialogue_restaurant") { RestaurantDialogueScreen(navController) }
                composable("dialogue_directions") { DirectionsDialogueScreen(navController) }
                composable("dialogue_doctor") { DoctorAppointmentDialogueScreen(navController) }
                composable("housing") { HousingScreen(navController) }
                composable("body_health") { BodyAndHealthScreen(navController) }
                composable("negation") { NegationScreen(navController) }
                composable("weather") { WeatherScreen(navController) }
                composable("shopping") { ShoppingScreen(navController) }
                composable("connecting_words") { ConnectingWordsScreen(navController) }
                composable("dialogue_intro") { IntroducingYourselfDialogueScreen(navController) }
                composable("dialogue_supermarket") { SupermarketDialogueScreen(navController) }
                composable("dialogue_train_station") { TrainStationDialogueScreen(navController) }
                composable("future_tense") { FutureTenseScreen(navController) }
                composable("past_tense") { PastTenseScreen(navController) }
                composable("adverbs") { AdverbsScreen(navController) }
                composable("adverb_list") { AdverbListScreen(navController) }
                composable("object_pronouns") { ObjectPronounsScreen(navController) }
                composable("reflexive_verbs") { ReflexiveVerbsScreen(navController) }
                composable("someone_somewhere") { IndefinitePronounsScreen(navController) }
                composable("many_and_few") { ManyAndFewScreen(navController) }
                composable("common_verbs") { CommonVerbsListScreen(navController) }
                composable("case_conjugation_examples") { CaseConjugationExamplesScreen(navController) }
                composable("imperative") { ImperativeScreen(navController) }
                composable("conditions") { ConditionsScreen(navController) }
                composable("dialogue_park") { AtTheParkDialogueScreen(navController) }
                composable("dialogue_school") { HowWasSchoolDialogueScreen(navController) }
                composable("connecting_sentences") { ConnectingSentencesScreen(navController) }
                composable("comparisons") { ComparisonsScreen(navController) }
                composable("tech") { TechScreen(navController) }
                composable("telling_time") { TellingTheTimeScreen(navController) }
                composable("time_expressions") { TimeRelatedExpressionsScreen(navController) }
                composable("sports") { SportsScreen(navController) }
                composable("school_university") { SchoolAndUniversityScreen(navController) }
                composable("dialogue_soccer") { WatchingSoccerDialogueScreen(navController) }
                composable("word_order") { WordOrderScreen(navController) }
                composable("quiz_pronoun_cases") { PronounCasesQuizScreen(navController) }
                composable("need_have_allowed") { NeedHaveAllowedScreen(navController) }
                composable("conjugation_examples") { ConjugationExamplesHubScreen(navController) }
                composable("noun_conjugation") { NounConjugationHubScreen(navController) }
                composable("noun_conjugation_masc_animate") { MasculineAnimateConjugationScreen(navController) }
                composable("noun_conjugation_masc_inanimate") { MasculineInanimateConjugationScreen(navController) }
                composable("noun_conjugation_feminine") { FeminineConjugationScreen(navController) }
                composable("noun_conjugation_neuter") { NeuterConjugationScreen(navController) }
                composable("adjective_conjugation_examples") { AdjectiveConjugationExamplesHubScreen(navController) }
                composable("adj_conj_strong") { AdjectiveConjugationStrongScreen(navController) }
                composable("adj_conj_smart") { AdjectiveConjugationSmartScreen(navController) }
                composable("adj_conj_wrong") { AdjectiveConjugationWrongScreen(navController) }
                composable("adj_conj_interesting") { AdjectiveConjugationInterestingScreen(navController) }
                composable("possessive_pronoun_conjugation_examples") { PossessivePronounConjugationExamplesScreen(navController) }
                composable("object_pronoun_conjugation_examples") { ObjectPronounConjugationExamplesScreen(navController) }
                composable("all_together") { AllTogetherHubScreen(navController) }
                composable("all_together_masc_inanimate") { AllTogetherGenderScreen(navController, ATGender.MASC_INANIMATE) }
                composable("all_together_masc_animate") { AllTogetherGenderScreen(navController, ATGender.MASC_ANIMATE) }
                composable("all_together_neuter") { AllTogetherGenderScreen(navController, ATGender.NEUTER) }
                composable("all_together_feminine") { AllTogetherGenderScreen(navController, ATGender.FEMININE) }
                composable("prefixes_perfective") { PrefixesAndPerfectiveScreen(navController) }
                composable("passive_voice") { PassiveVoiceScreen(navController) }
                composable("one_time_vs_habit") { OneTimeVsHabitScreen(navController) }
                composable("verb_word_families") { VerbWordFamiliesScreen(navController) }
                composable("participles") { ParticiplesScreen(navController) }
                composable("fourteen_patterns") { FourteenPatternsScreen(navController) }
                composable("traveling") { TravelingScreen(navController) }
                composable("super_powers_magic") { SuperPowersAndMagicScreen(navController) }
                composable("government_army") { GovernmentAndArmyScreen(navController) }
                composable("clothes") { ClothesScreen(navController) }
                composable("hobbies") { HobbiesScreen(navController) }
                composable("dialogue_family_trip") { FamilyTripDialogueScreen(navController) }
                composable("dialogue_swe_bugs") { SoftwareEngineeringBugsDialogueScreen(navController) }
                composable("dialogue_car_trouble") { CarTroubleDialogueScreen(navController) }
                composable("everyday") { EverydayScreen(navController) }
                composable("psychology") { PsychologyScreen(navController) }
                composable("dialogue_therapy") { GoingToTherapyDialogueScreen(navController) }
                composable("using_prepositions") { UsingPrepositionsHubScreen(navController) }
                composable("random_sentences") { RandomSentencesScreen(navController) }
                composable("using_prepositions/{id}") { back -> UsingPrepositionScreen(navController, back.arguments?.getString("id") ?: "pro_acc") }
            }
        }
    }
}

internal val ButtonBlue = Color(0xFF1565C0)

@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate("home") {
            popUpTo("splash") { inclusive = true }
        }
    }
    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Image(
            painter = painterResource(R.drawable.title),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun HubBackground(content: @Composable () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.hub_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        content()
    }
}

@Composable
fun HomeScreen(navController: NavController) {
    HubBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            Text(
                text = "A Stranger In A Strange Land",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Czech Edition",
                fontSize = 16.sp,
                color = Color.DarkGray
            )
            Spacer(modifier = Modifier.height(48.dp))
            val homeItems = listOf(
                "Learning The Language" to "learning",
                "Simple Dictionary" to "dictionary",
                "Quiz — English to Czech" to "quiz_eng_czech",
                "Quiz — Czech to English" to "quiz_czech_eng",
                "Dictionary Quiz" to "dictionary_quiz",
                "Verb Conjugation Quiz" to "quiz_verb_conjugation",
                "Case Conjugation Quiz" to "quiz_case_conjugation",
                "Personal & Possessive Pronouns Cases Quiz" to "quiz_pronoun_cases",
                "Sample Dialogues" to "dialogues",
                "Conjugation Examples" to "conjugation_examples",
                "Random Sentences With Explanations" to "random_sentences"
            )
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                homeItems.chunked(2).forEach { pair ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                    ) {
                        pair.forEach { (label, route) ->
                            DictNavButton(label = label, modifier = Modifier.weight(1f).fillMaxHeight()) {
                                navController.navigate(route)
                            }
                        }
                        if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun NavButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(280.dp)
            .heightIn(min = 64.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue)
    ) {
        Text(text = label, fontSize = 18.sp, color = Color.White, textAlign = TextAlign.Center)
    }
}

@Composable
fun DictNavButton(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue)
    ) {
        Text(text = label, fontSize = 16.sp, color = Color.White, textAlign = TextAlign.Center)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningHubScreen(navController: NavController) {
    HubBackground {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Learning The Language", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        val learningItems = listOf(
            "Letters & Pronunciation" to "letters_pronunciation",
            "About Nouns And Basic Demonstratives" to "nouns_demonstratives",
            "Cases" to "cases",
            "Noun Conjugation By Endings" to "noun_conjugation_by_endings",
            "14 Patterns Of Conjugation" to "fourteen_patterns",
            "Verbs and Tenses" to "verbs_tenses",
            "Verbs and Related Nouns, Adjectives, Adverbs" to "verb_word_families",
            "Participles" to "participles",
            "Prepositions" to "prepositions",
            "Questions and Answers" to "questions",
            "Adjectives" to "adjectives",
            "This and That" to "this_and_that",
            "Possessive Pronouns" to "possessive_pronouns",
            "Adverbs" to "adverbs",
            "Object Pronouns" to "object_pronouns",
            "Reflexive Verbs + SE + SI + ..." to "reflexive_verbs",
            "Someone, Somewhere, Everyone, Everywhere..." to "someone_somewhere",
            "Many and Few" to "many_and_few",
            "Conjunctions - Connecting Sentences" to "connecting_sentences",
            "Comparisons" to "comparisons",
            "Word Order In A Sentence" to "word_order"
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            learningItems.chunked(2).forEach { pair ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    pair.forEach { (label, route) ->
                        DictNavButton(label = label, modifier = Modifier.weight(1f)) {
                            navController.navigate(route)
                        }
                    }
                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerbsAndTensesHubScreen(navController: NavController) {
    HubBackground {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Verbs and Tenses", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        val verbItems = listOf(
            "Present Tense Verb Conjugation" to "present_tense",
            "Past Tense" to "past_tense",
            "Future Tense" to "future_tense",
            "Conditions, Would, Could" to "conditions",
            "Imperative" to "imperative",
            "Negation" to "negation",
            "Prefixes and Perfective Verbs" to "prefixes_perfective",
            "One Time vs Habit" to "one_time_vs_habit",
            "Verbs Of Movement" to "verbs_of_movement",
            "Passive Voice" to "passive_voice"
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            verbItems.chunked(2).forEach { pair ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    pair.forEach { (label, route) ->
                        DictNavButton(label = label, modifier = Modifier.weight(1f)) {
                            navController.navigate(route)
                        }
                    }
                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictionaryHubScreen(navController: NavController) {
    HubBackground {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Simple Dictionary", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        val items = listOf(
            "Greetings" to "greetings",
            "Small Talk" to "small_talk",
            "Writing And Speaking" to "writing_speaking",
            "Basic Words and Expressions" to "basic_words",
            "Jobs & Professions" to "jobs_professions",
            "Places" to "places",
            "Useful Conjugated Verbs" to "useful_verbs",
            "Numbers" to "numbers",
            "Movement & Directions" to "movement",
            "People & Family" to "people_family",
            "Transportation" to "transportation",
            "Food" to "food",
            "Animals" to "animals",
            "Adjectives" to "adjectives_list",
            "Colors & Materials" to "colors_materials",
            "Countries & Languages" to "countries",
            "Vacation" to "vacation",
            "Daily Routines" to "daily_routines",
            "Days and Months" to "days_of_week",
            "Housing" to "housing",
            "Body and Health" to "body_health",
            "Weather" to "weather",
            "Shopping" to "shopping",
            "Connecting Words" to "connecting_words",
            "Adverbs" to "adverb_list",
            "Common Verbs List" to "common_verbs",
            "Examples of Conjugation of Cases" to "case_conjugation_examples",
            "Tech" to "tech",
            "Time And Date" to "telling_time",
            "Time Related Expressions" to "time_expressions",
            "Sports" to "sports",
            "School and University" to "school_university",
            "Need To, Have To, Allowed" to "need_have_allowed",
            "Traveling" to "traveling",
            "Super Powers and Magic" to "super_powers_magic",
            "Government and Army" to "government_army",
            "Clothes" to "clothes",
            "Hobbies" to "hobbies",
            "Psychology" to "psychology",
            "Everyday" to "everyday"
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items.chunked(2).forEach { pair ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    pair.forEach { (label, route) ->
                        DictNavButton(label = label, modifier = Modifier.weight(1f)) {
                            navController.navigate(route)
                        }
                    }
                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComingSoonScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Come Back Soon.", fontSize = 22.sp, color = Color.Black)
        }
    }
}
