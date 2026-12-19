package com.example.czechappredo

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class DialogueLine(val speaker: String, val text: String)

// One color per speaker, assigned by order of first appearance (Czech and English map the same way).
private val SpeakerColors = listOf(
    Color(0xFFC62828), // red
    Color(0xFF2E7D32), // green
    Color(0xFF6A1B9A), // purple
    Color(0xFFE65100)  // orange
)

@Composable
private fun DialogueSection(header: String, lines: List<DialogueLine>) {
    Text(
        text = header,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = ButtonBlue,
        modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
    )
    val speakers = lines.map { it.speaker }.distinct()
    lines.forEach { line ->
        val speakerColor = SpeakerColors[speakers.indexOf(line.speaker) % SpeakerColors.size]
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = 15.sp, color = speakerColor)) {
                    append("${line.speaker}: ")
                }
                withStyle(SpanStyle(fontSize = 15.sp, color = speakerColor)) {
                    append(line.text)
                }
            },
            modifier = Modifier.padding(vertical = 4.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialoguesHubScreen(navController: NavController) {
    HubBackground {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sample Dialogues", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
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
            "At the Restaurant" to "dialogue_restaurant",
            "Asking for Directions" to "dialogue_directions",
            "Doctor's Appointment" to "dialogue_doctor",
            "Introducing Yourself" to "dialogue_intro",
            "At the Supermarket" to "dialogue_supermarket",
            "At the Train Station" to "dialogue_train_station",
            "At the Park" to "dialogue_park",
            "How Was School Today" to "dialogue_school",
            "Watching a Soccer Game" to "dialogue_soccer",
            "Family Trip" to "dialogue_family_trip",
            "Software Engineering Bugs" to "dialogue_swe_bugs",
            "Car Trouble" to "dialogue_car_trouble",
            "Going To Therapy" to "dialogue_therapy"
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
fun RestaurantDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Přítel 1", "Dobrý den. Máte stůl pro dva?"),
        DialogueLine("Číšník", "Dobrý den. Ano, pojďte dál, prosím. Tady je váš stůl."),
        DialogueLine("Přítel 2", "Děkujeme. Jaké máte dnes polévky?"),
        DialogueLine("Číšník", "Dnes máme hovězí vývar s nudlemi a krémovou bramborovou polévku."),
        DialogueLine("Přítel 1", "Výborně. A jaká jsou dnešní hlavní jídla?"),
        DialogueLine("Číšník", "Máme pečenou kachnu s červeným zelím a knedlíky za čtyři sta padesát korun, grilovaného lososa s bramborovým salátem za tři sta osmdesát korun a svíčkovou na smetaně s knedlíky za tři sta dvacet korun."),
        DialogueLine("Přítel 2", "Co je to svíčková?"),
        DialogueLine("Číšník", "Svíčková na smetaně je tradiční české jídlo. Je to hovězí svíčková vařená v omáčce ze zeleniny a smetany, podávaná s houskovými knedlíky a brusinkami."),
        DialogueLine("Přítel 1", "To zní skvěle. Dám si svíčkovou."),
        DialogueLine("Přítel 2", "A já si dám pečenou kachnu. Je v ceně jídla i polévka?"),
        DialogueLine("Číšník", "Ano, polévka je zahrnuta v ceně. Co si dáte k pití?"),
        DialogueLine("Přítel 1", "Dvě červená vína, prosím."),
        DialogueLine("Číšník", "Samozřejmě. Hned to přinesu.")
    )
    val englishLines = listOf(
        DialogueLine("Friend 1", "Good afternoon. Do you have a table for two?"),
        DialogueLine("Waiter", "Good afternoon. Yes, please come in. Here is your table."),
        DialogueLine("Friend 2", "Thank you. What soups do you have today?"),
        DialogueLine("Waiter", "Today we have beef broth with noodles and cream of potato soup."),
        DialogueLine("Friend 1", "Excellent. And what are today's main dishes?"),
        DialogueLine("Waiter", "We have roast duck with red cabbage and dumplings for four hundred and fifty crowns, grilled salmon with potato salad for three hundred and eighty crowns, and svíčková na smetaně with dumplings for three hundred and twenty crowns."),
        DialogueLine("Friend 2", "What is svíčková?"),
        DialogueLine("Waiter", "Svíčková na smetaně is a traditional Czech dish. It is beef sirloin cooked in a sauce made from root vegetables and cream, served with bread dumplings and cranberries."),
        DialogueLine("Friend 1", "That sounds wonderful. I'll have the svíčková."),
        DialogueLine("Friend 2", "And I'll have the roast duck. Is soup included in the price?"),
        DialogueLine("Waiter", "Yes, soup is included in the price. What would you like to drink?"),
        DialogueLine("Friend 1", "Two red wines, please."),
        DialogueLine("Waiter", "Of course. I'll bring it right away.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("At the Restaurant", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(restaurantVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DirectionsDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Muž", "Promiňte, nevíte, jak se dostanu na stadion Eden?"),
        DialogueLine("Kolemjdoucí", "Dobrý den. Ano, vím. Máte dvě možnosti."),
        DialogueLine("Kolemjdoucí", "První možnost je metrem. Jděte rovně asi dvě minuty, pak odbočte doleva na Budějovickou ulici. Uvidíte stanici metra Budějovická — to je linka C, červená linka. Jeďte čtyři zastávky až na Vyšehrad. Na Vyšehradě vystupte, jeďte eskalátory nahoru a pak sejděte schody dolů. Stadion je napravo, asi pět minut pěšky."),
        DialogueLine("Muž", "Rozumím. A druhá možnost?"),
        DialogueLine("Kolemjdoucí", "Druhá možnost je autobusem. Odbočte doleva a jděte asi tři minuty na autobusovou zastávku. Tam jezdí přímý autobus číslo sto osmnáct — nemusíte přestupovat. Vystupte na zastávce Eden – stadion. Jízda trvá asi deset minut."),
        DialogueLine("Muž", "Co je rychlejší?"),
        DialogueLine("Kolemjdoucí", "Metro je rychlejší, ale autobus vás vysadí přímo u stadionu."),
        DialogueLine("Muž", "Díky moc. To je velmi užitečné."),
        DialogueLine("Kolemjdoucí", "Není zač. Příjemný zápas!")
    )
    val englishLines = listOf(
        DialogueLine("Man", "Excuse me, would you happen to know how to get to Eden Stadium?"),
        DialogueLine("Passerby", "Hello. Yes, I know. You have two options."),
        DialogueLine("Passerby", "The first option is by metro. Go straight for about two minutes, then turn left onto Budějovická Street. You will see the metro station Budějovická — that is line C, the red line. Ride four stops to Vyšehrad. At Vyšehrad, get off, take the escalators up, then go down the stairs. The stadium is on the right, about a five-minute walk."),
        DialogueLine("Man", "I understand. And the second option?"),
        DialogueLine("Passerby", "The second option is by bus. Turn left and walk about three minutes to the bus stop. A direct bus, number one hundred and eighteen, runs from there — you do not need to transfer. Get off at the stop called Eden – stadion. The ride takes about ten minutes."),
        DialogueLine("Man", "Which is faster?"),
        DialogueLine("Passerby", "The metro is faster, but the bus drops you off directly at the stadium."),
        DialogueLine("Man", "Thank you very much. That is very helpful."),
        DialogueLine("Passerby", "You're welcome. Enjoy the match!")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Asking for Directions", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(directionsVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorAppointmentDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Doktorka", "Dobrý den. Posaďte se prosím. Co vás trápí?"),
        DialogueLine("Pacient", "Dobrý den. Necítím se dobře. Mám horečku a zimnici, a bolí mě hlava."),
        DialogueLine("Doktorka", "Jak vysokou horečku máte?"),
        DialogueLine("Pacient", "Mám 39,5 stupňů. Také mě bolí svaly — záda a ramena."),
        DialogueLine("Doktorka", "Jak dlouho máte tyto příznaky?"),
        DialogueLine("Pacient", "Od včera večera."),
        DialogueLine("Doktorka", "Dobře. Nechte mě vás vyšetřit."),
        DialogueLine("Doktorka", "Pravděpodobně máte chřipku. Nic vážného, ale potřebujete odpočívat."),
        DialogueLine("Pacient", "Mám brát nějaké léky?"),
        DialogueLine("Doktorka", "Ano. Doporučuji prášky na snížení horečky. Jsou bez receptu — koupíte je v lékárně."),
        DialogueLine("Pacient", "Kolikrát denně je mám brát?"),
        DialogueLine("Doktorka", "Třikrát denně, po jídle. A pijte hodně tekutin."),
        DialogueLine("Pacient", "Jak dlouho budu nemocný?"),
        DialogueLine("Doktorka", "Odpočívejte několik dní. Mělo by vám být lépe do týdne."),
        DialogueLine("Pacient", "Děkuji vám, doktorko."),
        DialogueLine("Doktorka", "Brzy se uzdravte. Na shledanou.")
    )
    val englishLines = listOf(
        DialogueLine("Doctor", "Good day. Please sit down. What is troubling you?"),
        DialogueLine("Patient", "Good day. I don't feel well. I have a fever and chills, and my head hurts."),
        DialogueLine("Doctor", "How high is your fever?"),
        DialogueLine("Patient", "I have 39.5 degrees. My muscles also ache — my back and shoulders."),
        DialogueLine("Doctor", "How long have you had these symptoms?"),
        DialogueLine("Patient", "Since yesterday evening."),
        DialogueLine("Doctor", "Alright. Let me examine you."),
        DialogueLine("Doctor", "You probably have the flu. Nothing serious, but you need to rest."),
        DialogueLine("Patient", "Should I take any medicine?"),
        DialogueLine("Doctor", "Yes. I recommend fever-reducing tablets. They are without prescription — you can buy them at the pharmacy."),
        DialogueLine("Patient", "How many times a day should I take them?"),
        DialogueLine("Doctor", "Three times a day, after meals. And drink plenty of fluids."),
        DialogueLine("Patient", "How long will I be sick?"),
        DialogueLine("Doctor", "Rest for a few days. You should feel better within a week."),
        DialogueLine("Patient", "Thank you, doctor."),
        DialogueLine("Doctor", "Get well soon. Goodbye.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Doctor's Appointment", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(doctorVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntroducingYourselfDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Tomáš", "Dobrý den. Jmenuji se Tomáš. Jak se jmenujete?"),
        DialogueLine("Jana", "Dobrý den, Tomáši. Já jsem Jana. Odkud jste?"),
        DialogueLine("Tomáš", "Jsem z Prahy. Narodil jsem se tady. A vy, odkud jste?"),
        DialogueLine("Jana", "Jsem z Brna. Čím se zabýváte?"),
        DialogueLine("Tomáš", "Pracuji jako programátor. A co vy?"),
        DialogueLine("Jana", "Já pracuji jako učitelka. Jak dlouho jste v Praze?"),
        DialogueLine("Tomáš", "Celý život. Je mi třicet dva let. A vám?"),
        DialogueLine("Jana", "Mně je dvacet devět let. Máte nějaké koníčky?"),
        DialogueLine("Tomáš", "Rád čtu knihy a chodím na výlety. A vy?"),
        DialogueLine("Jana", "Mám ráda hudbu a sport. Hraju tenis."),
        DialogueLine("Tomáš", "To je skvělé. Těší mě."),
        DialogueLine("Jana", "I mě těší. Na shledanou, Tomáši.")
    )
    val englishLines = listOf(
        DialogueLine("Tomáš", "Good day. My name is Tomáš. What is your name?"),
        DialogueLine("Jana", "Good day, Tomáš. I am Jana. Where are you from?"),
        DialogueLine("Tomáš", "I am from Prague. I was born here. And you, where are you from?"),
        DialogueLine("Jana", "I am from Brno. What do you do for work?"),
        DialogueLine("Tomáš", "I work as a programmer. And you?"),
        DialogueLine("Jana", "I work as a teacher. How long have you been in Prague?"),
        DialogueLine("Tomáš", "My whole life. I am thirty-two years old. And you?"),
        DialogueLine("Jana", "I am twenty-nine years old. Do you have any hobbies?"),
        DialogueLine("Tomáš", "I enjoy reading books and going on trips. And you?"),
        DialogueLine("Jana", "I like music and sport. I play tennis."),
        DialogueLine("Tomáš", "That is great. Nice to meet you."),
        DialogueLine("Jana", "Nice to meet you too. Goodbye, Tomáš.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Introducing Yourself", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(introVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupermarketDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Zákazník", "Dobrý den. Hledám zeleninu na polévku. Kde najdu mrkev a celer?"),
        DialogueLine("Pracovnice", "Dobrý den. Zelenina je v zadní části obchodu, ve třetí uličce."),
        DialogueLine("Zákazník", "Děkuji. A kde jsou koření a bylinky?"),
        DialogueLine("Pracovnice", "Koření najdete v páté uličce, vedle těstovin."),
        DialogueLine("Zákazník", "Skvělé. Prodáváte taky potraviny bez lepku? Hledám bezlepkové těstoviny."),
        DialogueLine("Pracovnice", "Ano. Bezlepkové produkty jsou ve druhé uličce, vedle mléčných výrobků."),
        DialogueLine("Zákazník", "A máte sekci pro dietní nebo keto produkty?"),
        DialogueLine("Pracovnice", "Ano, keto a dietní produkty jsou na konci druhé uličky, napravo."),
        DialogueLine("Zákazník", "Výborně. Ještě jedna otázka — kde jsou čerstvé bylinky, třeba petržel?"),
        DialogueLine("Pracovnice", "Čerstvé bylinky jsou u zeleniny, vedle rajčat."),
        DialogueLine("Zákazník", "Moc děkuji za pomoc."),
        DialogueLine("Pracovnice", "Rádo se stalo. Přeji hezký den.")
    )
    val englishLines = listOf(
        DialogueLine("Customer", "Good day. I am looking for vegetables for soup. Where can I find carrot and celery?"),
        DialogueLine("Shop Worker", "Good day. The vegetables are at the back of the store, in the third aisle."),
        DialogueLine("Customer", "Thank you. And where are the spices and herbs?"),
        DialogueLine("Shop Worker", "You will find spices in the fifth aisle, next to the pasta."),
        DialogueLine("Customer", "Great. Do you also sell gluten-free food? I am looking for gluten-free pasta."),
        DialogueLine("Shop Worker", "Yes. Gluten-free products are in the second aisle, next to the dairy products."),
        DialogueLine("Customer", "And do you have a section for dietary or keto products?"),
        DialogueLine("Shop Worker", "Yes, keto and dietary products are at the end of the second aisle, on the right."),
        DialogueLine("Customer", "Excellent. One more question — where are the fresh herbs, for example parsley?"),
        DialogueLine("Shop Worker", "Fresh herbs are by the vegetables, next to the tomatoes."),
        DialogueLine("Customer", "Thank you very much for your help."),
        DialogueLine("Shop Worker", "You're welcome. Have a nice day.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("At the Supermarket", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(supermarketVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainStationDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Cestující", "Dobrý den. Chtěl bych jet do Prahy. Kdy odjíždí nejbližší vlak?"),
        DialogueLine("Zaměstnanec", "Dobrý den. Máte dvě možnosti. Za dvacet minut odjíždí vlak, ale musíte přestupovat v Pardubicích. Přímý vlak jede až za hodinu."),
        DialogueLine("Cestující", "Rozumím. A kde si mohu koupit jízdenku?"),
        DialogueLine("Zaměstnanec", "Jízdenku si můžete koupit na pokladně — je hned tady napravo — nebo v automatech na jízdenky, které jsou u vchodu."),
        DialogueLine("Cestující", "Děkuji. Ještě se chci zeptat — jak funguje MHD v Praze? Platí se za každou jízdu, nebo je lepší koupit denní nebo týdenní jízdenku?"),
        DialogueLine("Zaměstnanec", "Obojí je možné. Jednorázová jízdenka stojí čtyřicet korun a platí devadesát minut. Denní jízdenka stojí sto deset korun a týdenní třista deset korun. Záleží na tom, kolik plánujete cestovat."),
        DialogueLine("Cestující", "Jasně. A musím jízdenku nějak označit nebo zkompostovat?"),
        DialogueLine("Zaměstnanec", "Ano, určitě. V Praze jsou žluté kompostéry — označovací přístroje. Musíte jízdenku označit před nastoupením nebo ihned po nastoupení do vozidla. Bez označení je jízdenka neplatná."),
        DialogueLine("Cestující", "A jsou kompostéry přímo ve vozidlech?"),
        DialogueLine("Zaměstnanec", "Ano, jsou uvnitř — v tramvajích, autobusech i v metru u vstupu na nástupiště. Nemůžete je přehlédnout, jsou žluté."),
        DialogueLine("Cestující", "Výborně. Moc vám děkuji za informace."),
        DialogueLine("Zaměstnanec", "Prosím. Přeji vám příjemnou cestu do Prahy!")
    )
    val englishLines = listOf(
        DialogueLine("Traveler", "Good day. I would like to go to Prague. When does the next train depart?"),
        DialogueLine("Employee", "Good day. You have two options. A train leaves in twenty minutes, but you have to transfer in Pardubice. A direct train goes in one hour."),
        DialogueLine("Traveler", "I understand. And where can I buy a ticket?"),
        DialogueLine("Employee", "You can buy a ticket at the ticket booth — it is right here on the right — or at the ticket vending machines, which are by the entrance."),
        DialogueLine("Traveler", "Thank you. I also want to ask — how does public transportation work in Prague? Do you pay per ride, or is it better to buy a daily or weekly pass?"),
        DialogueLine("Employee", "Both are possible. A single ticket costs forty crowns and is valid for ninety minutes. A daily pass costs one hundred and ten crowns and a weekly pass three hundred and ten crowns. It depends on how much you plan to travel."),
        DialogueLine("Traveler", "I see. And do I need to validate or stamp the ticket somehow?"),
        DialogueLine("Employee", "Yes, definitely. In Prague there are yellow validators — called kompostéry. You must validate the ticket before boarding or immediately after boarding the vehicle. Without validation the ticket is invalid."),
        DialogueLine("Traveler", "And are the validators right inside the vehicles?"),
        DialogueLine("Employee", "Yes, they are inside — on trams, buses, and in the metro at the entrance to the platform. You cannot miss them; they are yellow."),
        DialogueLine("Traveler", "Excellent. Thank you very much for the information."),
        DialogueLine("Employee", "You are welcome. I wish you a pleasant journey to Prague!")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("At the Train Station", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(trainStationVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AtTheParkDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Táta", "Eliško, pojď, jdeme domů. Už jsi si dvě hodiny hrála na hřišti."),
        DialogueLine("Eliška", "Ale tatínku, ještě chvíli! Prosím tě."),
        DialogueLine("Táta", "Dvě hodiny, Eliško. Začíná se stmívat a je pozdě."),
        DialogueLine("Eliška", "Ale já jsem ještě neviděla tu malou zoo! Je tady v parku zoo, víš o tom?"),
        DialogueLine("Táta", "Vím o tom. Ale dnes je pozdě. Půjdeme příště."),
        DialogueLine("Eliška", "Příště? Opravdu slíbíš? A koupíš mi zmrzlinu, než půjdeme?"),
        DialogueLine("Táta", "Zmrzlinu? Ale je skoro večer, Eliško..."),
        DialogueLine("Eliška", "Prosíím! Zmrzlinu a pak hned jdeme, slibuji."),
        DialogueLine("Táta", "(povzdechne si) Dobře, dobře. Koupím ti zmrzlinu. A zoo — příště, to ti slibuju."),
        DialogueLine("Eliška", "Hurá! Ty jsi nejlepší tatínek na světě!"),
        DialogueLine("Táta", "Ale po zmrzlině opravdu jdeme. Domluveno?"),
        DialogueLine("Eliška", "Domluveno!")
    )
    val englishLines = listOf(
        DialogueLine("Dad", "Eliška, come on, we're going home. You've already played at the playground for two hours."),
        DialogueLine("Eliška", "But daddy, just a little more! Please."),
        DialogueLine("Dad", "Two hours, Eliška. It's getting dark and it's late."),
        DialogueLine("Eliška", "But I haven't seen the small zoo yet! There's a zoo here in the park, did you know?"),
        DialogueLine("Dad", "I know about it. But today it's too late. We'll go next time."),
        DialogueLine("Eliška", "Next time? Do you really promise? And will you buy me ice cream before we go?"),
        DialogueLine("Dad", "Ice cream? But it's almost evening, Eliška..."),
        DialogueLine("Eliška", "Pleease! Ice cream and then we go right away, I promise."),
        DialogueLine("Dad", "(sighs) Alright, alright. I'll buy you ice cream. And the zoo — next time, I promise."),
        DialogueLine("Eliška", "Hooray! You are the best daddy in the world!"),
        DialogueLine("Dad", "But after the ice cream we really are going. Deal?"),
        DialogueLine("Eliška", "Deal!")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("At the Park", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(parkVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WatchingSoccerDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Tomáš", "Tak co, připraven? Dnes hraje Sparta doma proti Slavii — tenhle šlágr nesmíme zmeškat."),
        DialogueLine("Martin", "Jasně! Jsem fanoušek Slavie, takže dnes vyhráváme my. Sparta nemá šanci."),
        DialogueLine("Tomáš", "Haha, to uvidíme. Sparta je letos silná. Chceš pivo?"),
        DialogueLine("Martin", "Určitě. Ale dej pozor — nechci prásknout od stolu, když dáme gól."),
        DialogueLine("Tomáš", "Koukej! Novák má míč! Obchází prvního obránce... a druhého! Vynikající dribling!"),
        DialogueLine("Martin", "Přihrává do vápna — Jakub tam je — STŘELÍ — GÓL! GÓÓÓL!"),
        DialogueLine("Tomáš", "Jéé! Gól Sparty! Jaká krásná akce — Novák obešel dva hráče a přihrál Jakubovi, který to uklidil do sítě!"),
        DialogueLine("Martin", "No... krásný gól, to musím uznat. Ale počkej — rozhodčí hvízdá. Proč hvízdá?"),
        DialogueLine("Tomáš", "Co? Bylo to přece čisté! Proč zastavuje hru?"),
        DialogueLine("Martin", "Kontrolují VAR... video... tohle může trvat chvíli."),
        DialogueLine("Tomáš", "No tak... co říká VAR? Ofsajd? To nemůže být pravda."),
        DialogueLine("Martin", "Po kontrole videozáznamu — ofsajd! Gól není platný."),
        DialogueLine("Tomáš", "Cože?! Vážně?! O kolik byl v ofsajdu?"),
        DialogueLine("Martin", "Bohužel o pár centimetrů. Taková krásná akce a kvůli centimetrům nic. Tak to je fotbal.")
    )
    val englishLines = listOf(
        DialogueLine("Tomáš", "So, ready? Today Sparta plays at home against Slavia — we can't miss this derby."),
        DialogueLine("Martin", "Of course! I'm a Slavia fan, so we're winning today. Sparta doesn't have a chance."),
        DialogueLine("Tomáš", "Haha, we'll see. Sparta is strong this year. Do you want a beer?"),
        DialogueLine("Martin", "Definitely. But pay attention — I don't want to spill from the table when we score."),
        DialogueLine("Tomáš", "Look! Novák has the ball! He's getting past the first defender... and the second! Excellent dribbling!"),
        DialogueLine("Martin", "He passes into the box — Jakub is there — HE SHOOTS — GOAL! GOAAAL!"),
        DialogueLine("Tomáš", "Yes! Sparta's goal! What a beautiful move — Novák got past two players and passed to Jakub, who put it in the net!"),
        DialogueLine("Martin", "Well... a beautiful goal, I have to admit. But wait — the referee is whistling. Why is he whistling?"),
        DialogueLine("Tomáš", "What? It was clean! Why is he stopping play?"),
        DialogueLine("Martin", "They're checking VAR... video... this could take a moment."),
        DialogueLine("Tomáš", "Come on... what does VAR say? Offside? That can't be true."),
        DialogueLine("Martin", "After checking the video recording — offside! The goal is not valid."),
        DialogueLine("Tomáš", "What?! Really?! By how much was he offside?"),
        DialogueLine("Martin", "Unfortunately by a few centimetres. Such a beautiful move and nothing because of centimetres. That's football.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Watching a Soccer Game", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(soccerVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HowWasSchoolDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Máma", "Ahoj Terezo! Jak ti bylo dnes ve škole?"),
        DialogueLine("Tereza", "Ahoj, mami! Bylo to dobré. Měli jsme matematiku, češtinu a přírodovědu."),
        DialogueLine("Táta", "A co jste dělali v přírodovědě?"),
        DialogueLine("Tereza", "Učili jsme se o zvířatech v lese. Věděl jsi, tatínku, že jezevci spí celou zimu? To jsem nevěděla!"),
        DialogueLine("Máma", "Zajímavé! A co přestávky? Hrála sis s kamarádkami?"),
        DialogueLine("Tereza", "Jo! Hrály jsme na honěnou s Adélou a Luckou. Lucka je nejrychlejší ze třídy, nikdo ji nemůže chytit."),
        DialogueLine("Táta", "A ty?"),
        DialogueLine("Tereza", "Já jsem chytila Adélu. Ale jsem teď hodně unavená — ty hry jsou vyčerpávající!"),
        DialogueLine("Máma", "Chceš si lehnout a odpočinout?"),
        DialogueLine("Tereza", "Ne, nechci spát. Můžu se dívat na televizi? Dnes je nový díl mého seriálu."),
        DialogueLine("Máma", "Nejdřív svačina a pak televize. Dám ti jablko a jogurt."),
        DialogueLine("Tereza", "Fajn! Mami, ty jsi nejlepší.")
    )
    val englishLines = listOf(
        DialogueLine("Mom", "Hi Tereza! How was school today?"),
        DialogueLine("Tereza", "Hi, Mom! It was good. We had math, Czech, and science."),
        DialogueLine("Dad", "And what did you do in science?"),
        DialogueLine("Tereza", "We learned about forest animals. Did you know, Dad, that badgers sleep all winter? I didn't know that!"),
        DialogueLine("Mom", "Interesting! And what about recess? Did you play with your friends?"),
        DialogueLine("Tereza", "Yes! We played tag with Adéla and Lucka. Lucka is the fastest in the class — nobody can catch her."),
        DialogueLine("Dad", "And you?"),
        DialogueLine("Tereza", "I caught Adéla. But I'm very tired now — those games are exhausting!"),
        DialogueLine("Mom", "Do you want to lie down and rest?"),
        DialogueLine("Tereza", "No, I don't want to sleep. Can I watch TV? There's a new episode of my show today."),
        DialogueLine("Mom", "Snack first and then TV. I'll give you an apple and yogurt."),
        DialogueLine("Tereza", "Okay! Mom, you're the best.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("How Was School Today", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(schoolVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyTripDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Táta", "Petře, Eliško, pojďte sem. Chceme vám něco říct o víkendu."),
        DialogueLine("Petr", "Co se děje? Pojedeme někam?"),
        DialogueLine("Máma", "Ano! Uděláme rodinný výlet do blízké vesnice. Je tam moc hezky."),
        DialogueLine("Eliška", "Jé, opravdu? A co tam budeme dělat?"),
        DialogueLine("Táta", "Půjčíme si tam kola a projedeme se po vesnici. Je prý moc malebná — staré domy, náměstí, všechno."),
        DialogueLine("Petr", "Skvělé, mám rád jízdu na kole! A co potom?"),
        DialogueLine("Máma", "Potom pojedeme dál, do lesa kousek za vesnicí. Bude tam klid a stín."),
        DialogueLine("Eliška", "V lese si můžeme udělat piknik?"),
        DialogueLine("Táta", "Přesně tak. Dáme si tam malý oběd — chleba, sýr, ovoce a něco k pití."),
        DialogueLine("Petr", "A pak pojedeme zase zpátky?"),
        DialogueLine("Máma", "Ano, ale jinou cestou — přes pole plné květin. Bude to nádherná cesta zpátky."),
        DialogueLine("Eliška", "To zní úžasně! Kdy vyrazíme?"),
        DialogueLine("Táta", "V sobotu ráno, hned po snídani. Tak si dobře odpočiňte."),
        DialogueLine("Petr", "Už se moc těším!")
    )
    val englishLines = listOf(
        DialogueLine("Dad", "Petr, Eliška, come here. We want to tell you something about the weekend."),
        DialogueLine("Petr", "What's going on? Are we going somewhere?"),
        DialogueLine("Mom", "Yes! We're going to take a family trip to a nearby village. It's very nice there."),
        DialogueLine("Eliška", "Oh, really? And what will we do there?"),
        DialogueLine("Dad", "We'll rent bikes there and ride around the village. It's supposedly very picturesque — old houses, a square, everything."),
        DialogueLine("Petr", "Great, I love riding a bike! And what then?"),
        DialogueLine("Mom", "Then we'll continue on into a forest just past the village. It'll be quiet and shady there."),
        DialogueLine("Eliška", "Can we have a picnic in the forest?"),
        DialogueLine("Dad", "Exactly. We'll have a small lunch there — bread, cheese, fruit, and something to drink."),
        DialogueLine("Petr", "And then we'll ride back again?"),
        DialogueLine("Mom", "Yes, but a different way — through a field full of flowers. It'll be a beautiful way back."),
        DialogueLine("Eliška", "That sounds amazing! When are we leaving?"),
        DialogueLine("Dad", "Saturday morning, right after breakfast. So get a good rest."),
        DialogueLine("Petr", "I'm already really excited!")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Family Trip", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(familyTripVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SoftwareEngineeringBugsDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Petr", "Ahoj Tomáši, máš chvíli? Potřebujeme probrat ty dva bugy, co máme otevřené."),
        DialogueLine("Tomáš", "Jasně. Co ten první, ten freeze celého stroje?"),
        DialogueLine("Petr", "Přesně ten. Stroj úplně zamrzne a musíme ho tvrdě restartovat."),
        DialogueLine("Tomáš", "Čekám na memory dump z virtuálky, kde to naposledy spadlo. Jakmile ho dostanu, projdu zásobníky vláken."),
        DialogueLine("Petr", "Myslíš, že je to deadlock?"),
        DialogueLine("Tomáš", "Možná. Nebo nějaké vlákno zapomnělo uvolnit zámek a ostatní na něj čekají donekonečna."),
        DialogueLine("Petr", "Dá se to poznat z toho dumpu?"),
        DialogueLine("Tomáš", "Ano. Uvidím, jestli vlákno drží zámek a nikdy ho nepustí, nebo jestli na sebe dvě vlákna čekají navzájem."),
        DialogueLine("Petr", "Dobře, dej mi vědět, až budeš mít výsledek analýzy."),
        DialogueLine("Tomáš", "Určitě. A co ten druhý problém, ta pomalost?"),
        DialogueLine("Petr", "Víme přesně, který flow je pomalý. Problém je jedno volání API — trvá strašně dlouho."),
        DialogueLine("Tomáš", "Chcete to volání úplně obejít, nebo jen data získat jinak?"),
        DialogueLine("Petr", "Zvažujeme dvě možnosti. Buď použijeme jinou metodu, kterou už máme, a data získáme lokálně."),
        DialogueLine("Petr", "Nebo přidáme cache, abychom to API nevolali tak často."),
        DialogueLine("Tomáš", "Cache mi přijde jednodušší na implementaci."),
        DialogueLine("Petr", "Není to o jednoduchosti — ta druhá metoda nedává úplně stejná data, takže bychom museli řešit konzistenci."),
        DialogueLine("Tomáš", "Tak bych šel do cache. Jen musíte vyřešit, jak dlouho ji držet platnou."),
        DialogueLine("Petr", "Přesně o tom teď diskutujeme — jak nastavit dobu platnosti, aby data nebyla zastaralá."),
        DialogueLine("Tomáš", "Dobře. Dejte mi vědět, jak jste se rozhodli, a já se ozvu, jakmile budu mít ten dump."),
        DialogueLine("Petr", "Platí, díky!")
    )
    val englishLines = listOf(
        DialogueLine("Petr", "Hey Tomáš, have you got a minute? We need to go over the two open bugs."),
        DialogueLine("Tomáš", "Sure. Which one first, the whole machine freezing?"),
        DialogueLine("Petr", "That one. The machine hangs completely and we have to hard-reboot it."),
        DialogueLine("Tomáš", "I'm waiting on a memory dump from the VM where it last happened. Once I get it, I'll go through the thread stacks."),
        DialogueLine("Petr", "Do you think it's a deadlock?"),
        DialogueLine("Tomáš", "Maybe. Or some thread forgot to release a lock and everything else is waiting on it forever."),
        DialogueLine("Petr", "Can you tell from the dump?"),
        DialogueLine("Tomáš", "Yes. I'll see whether a thread is holding a lock and never releasing it, or whether two threads are waiting on each other."),
        DialogueLine("Petr", "Okay, let me know once you have the analysis results."),
        DialogueLine("Tomáš", "Will do. And what about the other issue, the slowness?"),
        DialogueLine("Petr", "We know exactly which flow is slow. The problem is one API call — it takes way too long."),
        DialogueLine("Tomáš", "Do you want to avoid that call entirely, or just get the data a different way?"),
        DialogueLine("Petr", "We're weighing two options. Either we use another method we already have and fetch the data locally."),
        DialogueLine("Petr", "Or we add a cache so we call the API less often."),
        DialogueLine("Tomáš", "A cache sounds simpler to implement."),
        DialogueLine("Petr", "It's not about simplicity — the other method doesn't return exactly the same data, so we'd have to deal with consistency."),
        DialogueLine("Tomáš", "Then I'd go with the cache. You just need to figure out how long to keep it valid."),
        DialogueLine("Petr", "That's exactly what we're discussing now — how to set the expiration so the data doesn't go stale."),
        DialogueLine("Tomáš", "Okay. Let me know what you decide, and I'll get back to you once I have the dump."),
        DialogueLine("Petr", "Deal, thanks!")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Software Engineering Bugs", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(sweBugsVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarTroubleDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Zákazník", "Dobrý den, potřeboval bych běžnou prohlídku a výměnu oleje, prosím."),
        DialogueLine("Mechanik", "Dobrý den, samozřejmě. Je ještě něco, čeho si všímáte?"),
        DialogueLine("Zákazník", "Vlastně ano — klimatizace fouká studený vzduch jen na jedné straně, na druhé je skoro teplo."),
        DialogueLine("Mechanik", "Dobře, na to se podíváme společně s naším elektrikářem. Necháte tu auto na pár hodin?"),
        DialogueLine("Zákazník", "Jasně, žádný problém. Zavolejte mi, až budete vědět víc."),
        DialogueLine("Mechanik", "Dobrý den, máme výsledky. Olej jsme vyměnili podle plánu, to je hotové."),
        DialogueLine("Zákazník", "Výborně. A co klimatizace?"),
        DialogueLine("Mechanik", "Chybí jí chladicí plyn — proto fouká studeně jen na jedné straně. Musíme ho doplnit."),
        DialogueLine("Zákazník", "Aha, to dává smysl. Kolik to bude trvat?"),
        DialogueLine("Mechanik", "Asi hodinu. Ale je tu ještě jedna věc, kterou jsme si všimli při kontrole."),
        DialogueLine("Zákazník", "Co se stalo?"),
        DialogueLine("Mechanik", "Přední pravá pneumatika je vadná — je hodně opotřebená a má i menší poškození na boku."),
        DialogueLine("Zákazník", "To jsem vůbec nevěděl. Je to nebezpečné?"),
        DialogueLine("Mechanik", "Mohla by prasknout, hlavně při vyšší rychlosti. Doporučujeme ji vyměnit."),
        DialogueLine("Zákazník", "Dobře, tak ji vyměňte. Stačí jen tu jednu?"),
        DialogueLine("Mechanik", "My bychom doporučili vyměnit obě přední pneumatiky najednou, kvůli rovnoměrnému opotřebení a lepší stabilitě."),
        DialogueLine("Zákazník", "Rozumím, dává to smysl. Tak prosím vyměňte obě přední."),
        DialogueLine("Mechanik", "Výborně, hned to zařídíme. Doplníme plyn do klimatizace a vyměníme obě přední pneumatiky."),
        DialogueLine("Zákazník", "Kdy bude auto hotové?"),
        DialogueLine("Mechanik", "Do dvou hodin by mělo být všechno hotové — olej, klimatizace i pneumatiky."),
        DialogueLine("Zákazník", "Skvělé, moc děkuji za kontrolu."),
        DialogueLine("Mechanik", "Není zač, radši to najít teď než na dálnici.")
    )
    val englishLines = listOf(
        DialogueLine("Customer", "Hello, I'd need a routine check and an oil change, please."),
        DialogueLine("Mechanic", "Hello, of course. Is there anything else you've noticed?"),
        DialogueLine("Customer", "Actually yes — the AC only blows cold air on one side, the other side is almost warm."),
        DialogueLine("Mechanic", "Okay, we'll take a look at that together with our electrician. Can you leave the car for a few hours?"),
        DialogueLine("Customer", "Sure, no problem. Call me once you know more."),
        DialogueLine("Mechanic", "Hello, we have the results. We changed the oil as planned, that's done."),
        DialogueLine("Customer", "Great. And the AC?"),
        DialogueLine("Mechanic", "It's low on refrigerant gas — that's why it only blows cold on one side. We need to refill it."),
        DialogueLine("Customer", "Ah, that makes sense. How long will that take?"),
        DialogueLine("Mechanic", "About an hour. But there's one more thing we noticed during the inspection."),
        DialogueLine("Customer", "What happened?"),
        DialogueLine("Mechanic", "The front right tire is faulty — it's quite worn and has some damage on the sidewall too."),
        DialogueLine("Customer", "I had no idea. Is it dangerous?"),
        DialogueLine("Mechanic", "It could burst, especially at higher speed. We recommend replacing it."),
        DialogueLine("Customer", "Okay, go ahead and replace it. Is just the one enough?"),
        DialogueLine("Mechanic", "We'd actually recommend replacing both front tires at once, for even wear and better stability."),
        DialogueLine("Customer", "I understand, that makes sense. Please replace both front ones then."),
        DialogueLine("Mechanic", "Great, we'll take care of it right away. We'll refill the AC gas and replace both front tires."),
        DialogueLine("Customer", "When will the car be ready?"),
        DialogueLine("Mechanic", "Everything should be done within two hours — the oil, the AC, and the tires."),
        DialogueLine("Customer", "Excellent, thank you so much for checking everything."),
        DialogueLine("Mechanic", "You're welcome, better to find it now than on the highway.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Car Trouble", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(carTroubleVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoingToTherapyDialogueScreen(navController: NavController) {
    val czechLines = listOf(
        DialogueLine("Psycholog", "Dobrý den, jmenuji se Jan Svoboda, jsem psycholog. Posaďte se, prosím."),
        DialogueLine("Pacient", "Dobrý den, já jsem Tomáš Novák. Jsem u psychologa poprvé, tak jsem trochu nervózní."),
        DialogueLine("Psycholog", "To je úplně normální. Nemusíte nikam spěchat. Co vás ke mně přivádí?"),
        DialogueLine("Pacient", "Mám určité zvyky… spíš obsese. Mám neustálou potřebu kontrolovat, jestli jsou dveře zamčené."),
        DialogueLine("Psycholog", "Jak to vypadá, když odcházíte z domu?"),
        DialogueLine("Pacient", "Zamknu, odejdu a pak se musím vrátit a zkontrolovat to znovu. Někdy třikrát nebo čtyřikrát."),
        DialogueLine("Psycholog", "Rozumím. Je ještě něco, co se opakuje?"),
        DialogueLine("Pacient", "Ano. Někdy mám pocit, že nemám čisté ruce. Cítím nutkání si je umýt, a pak znovu a znovu."),
        DialogueLine("Psycholog", "Děkuji, že mi to říkáte. Odkdy to trvá?"),
        DialogueLine("Pacient", "Asi dva roky. Ale poslední dobou je to horší."),
        DialogueLine("Psycholog", "Jak to ovlivňuje váš život? Můžete normálně fungovat — chodit do práce, spát?"),
        DialogueLine("Pacient", "Do práce chodím, ale často přijdu pozdě, protože se vracím ke dveřím. Ruce mám suché a bolí mě. A kvůli tomu mám probdělé noci."),
        DialogueLine("Psycholog", "Takže fungovat můžete, ale stojí vás to hodně energie."),
        DialogueLine("Pacient", "Přesně tak. Je to vyčerpávající. Jsem blázen?"),
        DialogueLine("Psycholog", "Ne, nejste blázen. To, co popisujete, je častější, než si myslíte, a dá se s tím pracovat."),
        DialogueLine("Pacient", "To rád slyším. Co se teď bude dít?"),
        DialogueLine("Psycholog", "Budeme se scházet jednou týdně a mluvit spolu. Postupně se ponoříme do toho, co se za tím skrývá."),
        DialogueLine("Pacient", "O čem budeme mluvit?"),
        DialogueLine("Psycholog", "Někdy o vzpomínkách, třeba z dětství, někdy o pocitech a emocích. Chce to čas a nikdo vás tu nebude soudit."),
        DialogueLine("Pacient", "Dobře. A můžu dělat něco už teď, když to nutkání přijde?"),
        DialogueLine("Psycholog", "Ano. Naučím vás jednoduché dechové cvičení, které pomáhá snížit úzkost. Nadechněte se nosem a počítejte do čtyř."),
        DialogueLine("Pacient", "Jedna, dva, tři, čtyři…"),
        DialogueLine("Psycholog", "Teď zadržte dech na dvě vteřiny a pomalu vydechujte ústy, šest vteřin. Zopakujeme to pětkrát."),
        DialogueLine("Pacient", "Hm, už se cítím trochu klidnější."),
        DialogueLine("Psycholog", "Výborně. Zkoušejte to každý den, a hlavně ve chvíli, kdy ucítíte nutkání. Uvidíme se příští týden."),
        DialogueLine("Pacient", "Moc děkuji. Na shledanou.")
    )
    val englishLines = listOf(
        DialogueLine("Psychologist", "Hello, my name is Jan Svoboda, I'm a psychologist. Please, have a seat."),
        DialogueLine("Patient", "Hello, I'm Tomáš Novák. It's my first time seeing a psychologist, so I'm a little nervous."),
        DialogueLine("Psychologist", "That's completely normal. There's no need to rush. What brings you to me?"),
        DialogueLine("Patient", "I have certain habits… obsessions, really. I have a constant need to check whether the door is locked."),
        DialogueLine("Psychologist", "What does it look like when you leave the house?"),
        DialogueLine("Patient", "I lock it, I leave, and then I have to go back and check it again. Sometimes three or four times."),
        DialogueLine("Psychologist", "I understand. Is there anything else that repeats?"),
        DialogueLine("Patient", "Yes. Sometimes I feel that my hands aren't clean. I feel an urge to wash them, and then again and again."),
        DialogueLine("Psychologist", "Thank you for telling me. How long has this been going on?"),
        DialogueLine("Patient", "About two years. But lately it's been getting worse."),
        DialogueLine("Psychologist", "How does it affect your life? Can you function normally — go to work, sleep?"),
        DialogueLine("Patient", "I go to work, but I'm often late because I go back to the door. My hands are dry and they hurt. And because of it I have sleepless nights."),
        DialogueLine("Psychologist", "So you can function, but it costs you a lot of energy."),
        DialogueLine("Patient", "Exactly. It's exhausting. Am I crazy?"),
        DialogueLine("Psychologist", "No, you're not crazy. What you're describing is more common than you think, and it's something we can work with."),
        DialogueLine("Patient", "I'm glad to hear that. What happens now?"),
        DialogueLine("Psychologist", "We'll meet once a week and talk. Step by step we'll delve into what's behind it."),
        DialogueLine("Patient", "What will we talk about?"),
        DialogueLine("Psychologist", "Sometimes about memories, for example from childhood, sometimes about feelings and emotions. It takes time, and nobody will judge you here."),
        DialogueLine("Patient", "Okay. And is there something I can do right now, when the urge comes?"),
        DialogueLine("Psychologist", "Yes. I'll teach you a simple breathing exercise that helps reduce anxiety. Breathe in through your nose and count to four."),
        DialogueLine("Patient", "One, two, three, four…"),
        DialogueLine("Psychologist", "Now hold your breath for two seconds and slowly breathe out through your mouth, for six seconds. We'll repeat it five times."),
        DialogueLine("Patient", "Hm, I already feel a bit calmer."),
        DialogueLine("Psychologist", "Excellent. Try it every day, and especially at the moment you feel the urge. See you next week."),
        DialogueLine("Patient", "Thank you very much. Goodbye.")
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Going To Therapy", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            DialogueSection(header = "Czech", lines = czechLines)
            DialogueSection(header = "English", lines = englishLines)
            DialogueVocabSection(goingToTherapyVocab)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
