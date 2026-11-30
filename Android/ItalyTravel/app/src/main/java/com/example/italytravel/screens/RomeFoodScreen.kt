package com.example.italytravel.screens

import androidx.compose.runtime.Composable

private const val WHAT = "What it is"
private const val WHERE = "Where to try"
private const val GF = "Gluten free"

@Composable
fun RomeFoodScreen(onBack: () -> Unit) {
    InfoScreen(title = "Rome - Local Food", onBack = onBack) {
        SectionHeader("Roman Food")
        BodyText(
            "Roman cooking is simple and strong: pasta with pecorino and guanciale (cured pork cheek), artichokes, fried starters, and pizza both round and by the slice. " +
                "Gluten-free versions are easy to find at dedicated places - see Rome -> Gluten Free. Restaurant names below are popular choices; book well-known trattorias ahead."
        )

        GroupHeader("Pizza and Snacks")
        PlaceEntry(
            "Pizza (pizza tonda romana)",
            WHAT to "Round Roman pizza: very thin and crispy ('scrocchiarella'), unlike the soft, puffy Neapolitan pizza. Pizzerias mostly open in the evening. Start with fried supplì (rice balls with mozzarella).",
            WHERE to "Da Remo (Testaccio), Emma (near Campo de' Fiori), Ai Marmi (Trastevere), Pizza in Trevi (Trevi).",
            GF to "Mama Eat (100% gluten free), Pizza in Trevi, Il Miraggio and La Sagrestia (gluten-free menus) - see Gluten Free."
        )
        PlaceEntry(
            "Pizza al taglio (pizza cut to size)",
            WHAT to "Pizza baked in big trays, cut with scissors to the size you want and sold by weight - Rome's favourite quick lunch. Classics: pizza bianca (oil and salt), pizza rossa (tomato), potato, mortadella.",
            WHERE to "See Rome -> Forno and Rome Pizza. Also Pizzarium by Gabriele Bonci (near the Vatican, Metro A Cipro) and the Alice Pizza chain.",
            GF to "New Food Gluten Free at Ponte Sisto (dedicated bakery with pizza slices) and Mama Eat."
        )
        PlaceEntry(
            "Calzone",
            WHAT to "A pizza folded in half like a half-moon and baked, so the filling stays inside - classically ricotta, mozzarella, tomato and salami or ham. It comes from Naples. " +
                "There is also a fried version (calzone fritto / pizza fritta), close to the panzerotto of Puglia. Careful: the filling is very hot when you cut it open.",
            WHERE to "Dar Poeta (Trastevere, Vicolo del Bologna 45) - known for its calzone, also a sweet ricotta and Nutella one to share; Neapolitan pizzerias such as Sorbillo, 50 Kalò and L'Antica Pizzeria da Michele usually have one on the menu (check). Mostly in the evening. Fried ones at friggitorie.",
            GF to "Not usually made gluten free - ask at the dedicated gluten-free pizzerias (e.g. Mama Eat), which can sometimes fold a gluten-free pizza; do not assume it is on the menu."
        )
        GroupHeader("Pastries and Breakfast")
        PlaceEntry(
            "Cornetto",
            WHAT to "The Italian breakfast pastry - softer and sweeter than a French croissant. Plain (vuoto) or filled with custard (crema), jam (marmellata) or Nutella. " +
                "Romans eat it standing at the bar counter with a cappuccino.",
            WHERE to "Roscioli Caffè Pasticceria (Piazza Benedetto Cairoli 16, near Campo de' Fiori - some of the best cornetti in Rome), Sant'Eustachio Il Caffè and Sciascia Caffè 1919 (see Coffee), Pasticceria Regoli (Via dello Statuto 60, Esquilino). Any bar has them in the morning.",
            GF to "New Food Gluten Free at Ponte Sisto and La Pasticciera (Via Varese 43, near Termini) - both dedicated gluten-free bakeries."
        )
        PlaceEntry(
            "Bombolone",
            WHAT to "An Italian doughnut: fried, rolled in sugar and filled with custard (crema), Nutella or jam - eaten for breakfast or as a snack. " +
                "Rome's own cream-filled bun is the maritozzo - see below.",
            WHERE to "Most pastry shops and bars, best in the morning when fresh.",
            GF to "La Pasticciera near Termini - a 100% gluten-free bakery run by a celiac owner, with filled bomboloni (go in the morning before they sell out). Also Celiachiamo gluten-free shops."
        )
        PlaceEntry(
            "Maritozzo",
            WHAT to "Rome's signature breakfast pastry: a soft, slightly sweet brioche-like bun, split open and stuffed with a big layer of whipped cream (panna), dusted with powdered sugar. " +
                "Eaten in the morning with a cappuccino. Sweet buns like it go back to ancient Rome; a popular story (a legend, not proven) says young men once hid an engagement ring inside one for their fiancée - the name is said to come from 'marito' (husband). " +
                "Today there are also savory maritozzi (filled with e.g. mortadella or cacio e pepe cream) and Lent versions with raisins and pine nuts.",
            WHERE to "Pasticceria Regoli (Via dello Statuto 60, Esquilino, since 1916 - the benchmark maritozzo, counter only, no tables), Il Maritozzo Rosso (creative and savory flavors), Il Maritozzaro (Trastevere), Roscioli Caffè (Piazza Benedetto Cairoli 16). Most Roman bars have them in the morning; they sell out by late morning.",
            GF to "Not usually gluten free. Ask at the dedicated gluten-free bakeries (La Pasticciera near Termini, New Food at Ponte Sisto) - they sometimes make one, but do not assume it is available."
        )
        PlaceEntry(
            "Sfogliatella",
            WHAT to "A Neapolitan shell-shaped pastry filled with ricotta, semolina and candied citrus. Two kinds: riccia (crisp, many thin crackly layers) and frolla (soft shortcrust).",
            WHERE to "Pasticceria Regoli (Esquilino) and Pasticceria Barberini (Testaccio) are the names most often recommended; Roscioli Caffè also has them. Often sold out by the afternoon. Toraldo at Plebiscito (Neapolitan coffee roaster, see Coffee) is a good place to ask - not confirmed that it sells them.",
            GF to "Rarely made gluten free - ask at dedicated gluten-free bakeries (New Food, La Pasticciera)."
        )
        PlaceEntry(
            "Cannoli",
            WHAT to "Sicilian fried pastry tubes filled with sweet sheep's-milk ricotta, often with chocolate chips, pistachio or candied orange. The best are filled to order so the shell stays crisp.",
            WHERE to "Sicilian pastry shops, e.g. La Cannoleria Siciliana.",
            GF to "La Pasticciera near Termini (dedicated, freshly filled), New Food (dedicated), Le Altre Farine del Mulino near the Vatican (100% gluten free, filled to order, pricier). " +
                "La Cannoleria Siciliana has some gluten-free cannoli but is not dedicated - not safe for celiacs."
        )

        GroupHeader("Desserts")
        PlaceEntry(
            "Tiramisù",
            WHAT to "Layers of savoiardi (ladyfinger biscuits) dipped in espresso, with a cream of mascarpone, egg and sugar, dusted with bitter cocoa. " +
                "The name means 'pick me up'. It comes from north-east Italy (Veneto / Friuli - Treviso claims it, but the origin is disputed) and is now on almost every menu in Rome. " +
                "It contains coffee and often a little liqueur - ask if it is for children.",
            WHERE to "Pompi, Rome's famous 'kingdom of tiramisù', sold in single boxes in several flavours (classic, strawberry, pistachio and more): " +
                "Via Albalonga 7 (San Giovanni, the historic shop), Via della Croce 82 (by the Spanish Steps), Via di Santa Maria in Via (near the Trevi Fountain), Via Cola di Rienzo (Prati) and Ponte Milvio. " +
                "Also on most trattoria dessert menus, and at MYO gelateria (Campo de' Fiori).",
            GF to "Pompi sells gluten-free (and lactose-free) tiramisù, about 5.50-6 euros; one reviewer was given the wrong variant, so tell the staff you are celiac and check the label. " +
                "MYO (reported all gluten free) and the dedicated bakeries (New Food, La Pasticciera) - see Gluten Free."
        )
        PlaceEntry(
            "Zabaglione (zabaione)",
            WHAT to "A light, foamy cream of egg yolks and sugar whipped over hot water (bain-marie) with a sweet wine, usually Marsala. " +
                "Eaten warm in a glass with biscuits, poured cold over fruit or berries, or as a gelato flavour (gelato allo zabaione). " +
                "Zabaglione al caffè also exists: espresso (or moka coffee) replaces the Marsala, so it is alcohol free - mostly a home-made variant, sometimes on restaurant dessert menus; ask for it.",
            WHERE to "Fiocco di Neve gelateria near the Pantheon (Via del Pantheon 51) is famous for its zabaione gelato, often topped with whipped cream (panna). " +
                "Warm zabaglione appears on some trattoria dessert menus, especially in winter.",
            GF to "The cream itself is naturally gluten free (eggs, sugar, wine) - but the biscuits served with it are not. Fiocco di Neve is 100% gluten free, cones included."
        )

        GroupHeader("Pasta")
        BodyText(
            "Rome's famous pastas are simple: a few ingredients - guanciale (cured pork cheek), pecorino romano, black pepper, egg, tomato. Typical shapes are tonnarelli, rigatoni, spaghetti and bucatini. " +
                "Popular trattorias: Felice a Testaccio, Da Enzo al 29 (Trastevere, no reservations - expect a queue), Armando al Pantheon, Roscioli (near Campo de' Fiori). " +
                "Gluten free: Mama Eat (100% gluten free), Pasta in Corso near the Pantheon, La Sagrestia (gluten-free pasta on request); Felice makes gluten-free cacio e pepe on request. Not at Da Enzo (sauces made with flour)."
        )
        PlaceEntry(
            "Carbonara",
            WHAT to "Pasta with egg yolk, crisp guanciale, pecorino romano and lots of black pepper - creamy from the eggs and cheese only. Never cream, garlic or ham.",
            WHERE to "Roscioli, Armando al Pantheon, Felice a Testaccio and most Roman trattorias.",
            GF to "Mama Eat ('A carbonara', about 13-15 euros), Pasta in Corso near the Pantheon, La Sagrestia (gluten-free pasta on request)."
        )
        PlaceEntry(
            "Amatriciana",
            WHAT to "Tomato sauce with guanciale and pecorino, a little chili and white wine. Named after the town of Amatrice; the Roman classic is bucatini all'amatriciana (thick hollow spaghetti).",
            WHERE to "Any traditional trattoria, e.g. Da Enzo al 29, Felice a Testaccio.",
            GF to "Mama Eat (100% gluten free), Pasta in Corso near the Pantheon, La Sagrestia (gluten-free pasta on request)."
        )
        PlaceEntry(
            "Gricia",
            WHAT to "The 'white amatriciana': guanciale, pecorino and black pepper, no tomato - often with rigatoni or tonnarelli. Said to be the ancestor of amatriciana and carbonara.",
            WHERE to "Roman trattorias - Roscioli and Felice a Testaccio are well known for it.",
            GF to "Mama Eat (100% gluten free), Pasta in Corso near the Pantheon, La Sagrestia (gluten-free pasta on request)."
        )
        PlaceEntry(
            "Cacio e pepe",
            WHAT to "Pasta (usually tonnarelli or spaghetti) with only two ingredients: pecorino romano cheese and black pepper, turned creamy with starchy pasta water. Simple, but hard to make well.",
            WHERE to "Felice a Testaccio (they toss it at your table), Da Enzo al 29, Roscioli.",
            GF to "Mama Eat ('Er cacio e pepe'), Felice a Testaccio (on request), Osteria Cacio e Pepe (gluten-free pasta on request)."
        )
        PlaceEntry(
            "Lasagna",
            WHAT to "Baked layers of fresh egg pasta with ragù (meat sauce), béchamel and parmigiano. Originally from Emilia-Romagna, but common in Rome - a classic Sunday dish.",
            WHERE to "Ready-made portions at Forno Ceralli near the Pantheon (see Forno and Rome Pizza); in restaurants it is more often a Sunday or special dish - look for 'lasagna al forno' on the menu of trattorias.",
            GF to "Mama Eat (lasagna listed on its menus, e.g. Borgo Pio near the Vatican)."
        )
        PlaceEntry(
            "Pasta al ragù and 'bolognese'",
            WHAT to "Ragù is a meat sauce slow-cooked for hours with tomato and wine. In Bologna the real dish is tagliatelle al ragù (ragù alla bolognese). " +
                "'Spaghetti bolognese' is a foreign invention - Romans rarely eat it, and seeing it on a menu often means a tourist restaurant. In Rome order fettuccine al ragù instead.",
            WHERE to "Trattorias - look for fettuccine or tagliatelle al ragù.",
            GF to "Mama Eat and other places with gluten-free pasta (see Gluten Free)."
        )

        PlaceEntry(
            "Rigatoni con la pajata",
            WHAT to "Rigatoni in tomato sauce with pajata - the intestines of a milk-fed calf, cooked so the milk inside thickens like cheese. A dish of Testaccio's old slaughterhouse 'quinto quarto' (offal) tradition - for adventurous eaters.",
            WHERE to "Checchino dal 1887 (Testaccio, Via di Monte Testaccio 30 - five generations of the same family; small, book ahead), Da Cesare al Casaletto (Monteverde - not every day), Armando al Pantheon (only in season).",
            GF to "Ask - only with gluten-free pasta at places that make it."
        )
        PlaceEntry(
            "Fettuccine Alfredo",
            WHAT to "Fresh fettuccine tossed with butter and parmigiano. Invented in Rome in 1914 by Alfredo Di Lelio, but famous mostly abroad - Romans rarely order it, and the cream-and-chicken version is an American invention.",
            WHERE to "Alfredo alla Scrofa (Via della Scrofa, near Piazza Navona), where it is still mixed at the table.",
            GF to "Ask for gluten-free pasta at Mama Eat or Pasta in Corso; the sauce itself is gluten free."
        )
        PlaceEntry(
            "Gnocchi",
            WHAT to "Soft little dumplings made of potato and flour, served with tomato sauce, ragù, butter and sage or cacio e pepe. " +
                "Romans say 'giovedì gnocchi' (Thursday is gnocchi day): traditional trattorias make them on Thursdays, as part of the old Roman weekly menu (Friday fish or pasta e ceci, Saturday tripe). " +
                "Different dish: gnocchi alla romana - baked discs of semolina with butter and parmesan, no potato.",
            WHERE to "On Thursdays: Armando al Pantheon (Salita dei Crescenzi 31 - book weeks ahead), Felice a Testaccio (Via Mastro Giorgio 29), Sora Lella (Isola Tiberina), Da Cesare al Casaletto (Monteverde) and Da Enzo al 29 (Trastevere, no reservations). Call or check the day's menu - not guaranteed every week.",
            GF to "Normal gnocchi contain wheat flour - not gluten free. Mama Eat (all gluten free) is the place to ask for them; gnocchi alla romana are made from semolina (wheat), also not gluten free."
        )
        PlaceEntry(
            "Pasta e ceci",
            WHAT to "A thick, home-style soup of small pasta and chickpeas with rosemary and garlic - traditionally eaten in Rome on Fridays.",
            WHERE to "Traditional trattorias, especially on Fridays (e.g. Armando al Pantheon); Da Corrado at the Testaccio Market (a market food stall, reported by a food blog). Ask whether it is made with meat stock if you need it vegetarian.",
            GF to "Chickpeas are gluten free - only with gluten-free pasta at places that make it."
        )

        GroupHeader("Other Roman Dishes")
        PlaceEntry(
            "Salsiccia (Italian sausage)",
            WHAT to "Fresh pork sausage - salsiccia is one sausage, salsicce is the plural. Coarsely ground, seasoned with salt and pepper (sometimes fennel seeds or chili), grilled or pan-cooked. " +
                "Roman classics: salsicce e broccoletti or salsicce con la cicoria (with sautéed greens), sausage in pasta sauces, and pizza salsiccia e patate (sausage and potato) at pizza al taglio shops. " +
                "Related: coppiette - thin strips of dried, spicy pork from the Castelli Romani, a snack with wine.",
            WHERE to "Antica Norcineria Viola (Campo de' Fiori 43 - an old pork butcher; sausages, salami and coppiette), the Testaccio Market (Mercato di Testaccio) butchers, trattorias (look for 'salsicce alla griglia' or 'salsicce e broccoletti'), and pizza al taglio shops for the salsiccia e patate pizza.",
            GF to "Plain fresh sausage is usually gluten free, but some contain fillers - in supermarkets look for 'senza glutine' on the pack; in restaurants ask. Pizza versions are not gluten free except at dedicated places."
        )
        PlaceEntry(
            "Polpette",
            WHAT to "Meatballs Roman-style, slow-cooked in tomato sauce (polpette al sugo) - a home-style trattoria main course, usually served without pasta. " +
                "Note: 'polpetti' (with an i) means baby octopus (polpetti in umido) - a different dish.",
            WHERE to "Da Cesare al Casaletto (Monteverde - famous fried polpette di bollito, made from boiled meat), Flavio al Velavevodetto (Testaccio - polpette al sugo), and many home-style trattorias.",
            GF to "Polpette usually contain breadcrumbs, so they are NOT gluten free unless the place makes a special version - ask at gluten-free places such as Mama Eat."
        )
        PlaceEntry(
            "Carciofi alla romana (Roman artichokes)",
            WHAT to "Whole artichokes braised slowly with garlic, wild mint (mentuccia), parsley and olive oil - soft and tender. In season about November to April. " +
                "Their Jewish cousin, carciofi alla giudia, is the whole artichoke deep-fried until crisp like a flower.",
            WHERE to "In season at Armando al Pantheon, Felice a Testaccio and most Roman trattorias; for carciofi alla giudia, the Jewish Ghetto (e.g. Nonna Betta, Ba'Ghetto, Giggetto).",
            GF to "Naturally gluten free (no flour). For the fried giudia version ask whether the fryer is shared."
        )
        PlaceEntry(
            "Insalata caprese (Caprese salad)",
            WHAT to "Slices of tomato and fresh mozzarella (best is mozzarella di bufala) with basil and olive oil - the colors of the Italian flag. From the island of Capri, eaten all over Italy as a light lunch or starter.",
            WHERE to "Obicà Mozzarella Bar (a mozzarella-bar chain with central branches, e.g. near the Pantheon and Campo de' Fiori) for top buffalo mozzarella; otherwise almost every trattoria and café.",
            GF to "Naturally gluten free (just keep the bread on the side)."
        )
        PlaceEntry(
            "Vitello tonnato",
            WHAT to "Not a Roman dish - it comes from Piedmont (Turin, north Italy), but it is on many Roman menus, especially in summer. " +
                "Cold, thinly sliced veal (vitello), slow-cooked and covered with a creamy sauce made of tuna (tonno), anchovies, capers and mayonnaise or egg yolk, served as a starter (antipasto), often with caper berries on top.",
            WHERE to "Wine bars (enoteche) and trattorias, mostly from late spring to September - look for it among the antipasti and check the current menu. Also sold by weight at good delis (gastronomie) and in supermarket deli counters.",
            GF to "The classic recipe is naturally gluten free (no flour or bread), but some cooks thicken the sauce or use ready-made mayonnaise - ask."
        )
        PlaceEntry(
            "Pecorino Romano",
            WHAT to "Hard, salty sheep's-milk cheese with protected origin (PDO) - the base of carbonara, amatriciana, gricia and cacio e pepe.",
            WHERE to "Grated on any Roman pasta. To take home: a vacuum-packed wedge from Salumeria Roscioli, Castroni (Prati), the Campo de' Fiori market or any supermarket.",
            GF to "Naturally gluten free."
        )

        GroupHeader("Roman-Jewish Food (Cucina Ebraica)")
        BodyText(
            "'Ebraico / ebraica' means Jewish. Rome's Jewish community has its own cooking tradition (cucina giudaico-romanesca), more than 2,000 years old - lots of frying, artichokes and salt cod. " +
                "The best place to try it is the Jewish Ghetto (see Attractions); many places are kosher and closed on Shabbat (Friday evening to Saturday)."
        )
        PlaceEntry(
            "Carciofi alla giudia",
            WHAT to "'Jewish-style artichokes': a whole artichoke flattened and deep-fried twice until it opens like a crisp golden flower. In season about November to April.",
            WHERE to "Jewish Ghetto restaurants such as Nonna Betta, Ba'Ghetto and Giggetto.",
            GF to "No flour - naturally gluten free, but ask whether the fryer is shared with battered food."
        )
        PlaceEntry(
            "Pizza ebraica",
            WHAT to "Not a pizza: a dense, chewy sweet bar full of almonds, pine nuts, raisins and candied fruit, a little burnt on top. The famous one is from Boccione, the old kosher bakery of the Ghetto.",
            WHERE to "Boccione, Via del Portico d'Ottavia 1 - best warm on Friday morning. About Sunday-Thursday 7:30/8:00-19:00/19:30, Friday until about 15:30; closed Saturday and Jewish holidays, often closed for much of August (sources differ).",
            GF to "Contains wheat flour - not gluten free."
        )
        PlaceEntry(
            "Crostata di ricotta e visciole",
            WHAT to "A tart filled with sweet ricotta and sour cherries (visciole) - a Roman-Jewish classic.",
            WHERE to "Boccione (see above) and Roman pastry shops.",
            GF to "Contains wheat flour - not gluten free."
        )
        PlaceEntry(
            "Fried starters: fiori di zucca, baccalà, aliciotti",
            WHAT to "Fiori di zucca: courgette (zucchini) flowers stuffed with mozzarella and anchovy, battered and fried. Filetti di baccalà: fried salt-cod fillets. Aliciotti con l'indivia: a baked dish of fresh anchovies and curly endive.",
            WHERE to "Jewish Ghetto restaurants (Nonna Betta, Ba'Ghetto, Giggetto) and Roman pizzerias, where fried starters come before the pizza.",
            GF to "The fried ones are battered with wheat flour - not gluten free (Mama Eat makes gluten-free fried starters)."
        )
    }
}
