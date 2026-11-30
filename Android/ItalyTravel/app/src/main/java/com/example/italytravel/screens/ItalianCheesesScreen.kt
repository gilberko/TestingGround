package com.example.italytravel.screens

import androidx.compose.runtime.Composable

private const val MILK = "Milk"
private const val REGION = "Region"
private const val TEXTURE = "Texture"
private const val TASTE = "Taste"
private const val BEST = "Best for"
private const val HEATED = "When heated"
private const val DISHES = "Known dishes"

/** Main -> Italian Cheeses: milk, region, texture, taste, uses, melting and dishes for each cheese. */
@Composable
fun ItalianCheesesScreen(onBack: () -> Unit) {
    InfoScreen(title = "Italian Cheeses", onBack = onBack) {
        BodyText(
            "Italy has hundreds of cheeses. Many carry a DOP label (Denominazione di Origine Protetta - Protected Designation of Origin): " +
                "they can only be made in their home area, from set milk and by fixed rules. Below: what each cheese is, what milk it comes from, " +
                "how it tastes, what it is best for and whether it stretches when heated."
        )
        SectionHeader("Useful words")
        LabeledText("Latte vaccino / di pecora / di bufala / di capra", "cow's / sheep's / buffalo / goat's milk")
        LabeledText("Fresco / stagionato", "fresh (young) / aged")
        LabeledText("Pasta filata", "'stretched curd' - the cheeses that make long strings when hot (mozzarella, scamorza, provolone)")
        LabeledText("Da grattugiare", "for grating")
        LabeledText("Latte crudo", "raw (unpasteurized) milk - ask about it if you are pregnant")
        SectionHeader("Which cheeses stretch when heated?")
        BodyText(
            "Stretchy (long strings): mozzarella, scamorza/provola, provolone, and somewhat Asiago fresco and Taleggio. " +
                "Melt smoothly but without strings: Valtellina Casera, Fontina-style alpine cheeses, stracchino/crescenza, gorgonzola, young Monte Veronese, caciotta. " +
                "Grating cheeses (Parmigiano, Grana, Pecorino Romano) melt into sauces when grated, but a solid piece only softens. " +
                "Ricotta and mascarpone don't stretch - they turn creamy."
        )

        GroupHeader("Hard Grating Cheeses")
        PlaceEntry(
            "Parmigiano Reggiano DOP",
            MILK to "Raw cow's milk (partly skimmed evening milk + whole morning milk), no additives except salt and rennet.",
            REGION to "Emilia-Romagna and Lombardy: provinces of Parma, Reggio Emilia, Modena, Bologna (west of the Reno river) and Mantua (south of the Po).",
            TEXTURE to "Hard and granular; aged at least 12 months, usually 24-36 months or more.",
            TASTE to "Nutty, savory and slightly sweet, with crunchy little crystals; stronger with age. Long-aged Parmigiano is naturally lactose free.",
            BEST to "Grating on pasta and risotto; chunks with a drop of balsamic vinegar of Modena, pears or wine.",
            HEATED to "Grated, it melts into sauces and gives a golden crust; no strings.",
            DISHES to "Tortellini in brodo, risotto, parmigiana di melanzane, fettuccine Alfredo, pasta al pomodoro with Parmigiano."
        )
        PlaceEntry(
            "Grana Padano DOP",
            MILK to "Raw cow's milk, partly skimmed.",
            REGION to "A very large area of the Po Valley: Lombardy, Piedmont, Veneto, Emilia-Romagna and Trentino.",
            TEXTURE to "Hard and grainy; aged 9 to 20+ months (labels: 9-16 months, 'oltre 16 mesi', 'Riserva' over 20 months).",
            TASTE to "Milder, softer and less complex than Parmigiano; cheaper. Silage feed is allowed (not for Parmigiano).",
            BEST to "Everyday grating cheese, snacks, cooking.",
            HEATED to "Melts into sauces when grated; no strings.",
            DISHES to "Risotto alla milanese, pasta, gratins - often used where Parmigiano is in recipes."
        )
        PlaceEntry(
            "Trentingrana",
            MILK to "Raw cow's milk, partly skimmed, from Trentino farms - silage is not allowed.",
            REGION to "Trentino (the mountain province around Trento). Officially it is Grana Padano DOP with the extra mark 'Trentino'.",
            TEXTURE to "Hard and grainy; aged long (around 20 months or more).",
            TASTE to "Sweeter and more delicate than regular Grana Padano, with a mountain-hay aroma. Slow Food also protects a mountain-pasture version.",
            BEST to "Grating and eating in chunks.",
            HEATED to "Like Grana: melts when grated, no strings.",
            DISHES to "Trentino canederli (bread dumplings), risotto, pasta."
        )
        PlaceEntry(
            "Pecorino Romano DOP",
            MILK to "Sheep's milk.",
            REGION to "Lazio (Rome's region), Sardinia (where most of it is made today) and the province of Grosseto in Tuscany.",
            TEXTURE to "Hard, aged at least 5 months (8+ for grating).",
            TASTE to "Very salty, sharp and tangy - much stronger than Parmigiano.",
            BEST to "Grating on Roman pasta; a small piece with fava beans in spring (a Roman May Day tradition).",
            HEATED to "Grated and mixed with hot pasta water it becomes a smooth cream; no strings. Too hot and it clumps.",
            DISHES to "Cacio e pepe, carbonara, amatriciana, gricia - the four Roman pastas."
        )
        PlaceEntry(
            "Pecorino Toscano DOP",
            MILK to "Sheep's milk.",
            REGION to "Tuscany (and a few nearby areas of Lazio and Umbria).",
            TEXTURE to "Fresco: soft-to-semi-firm, aged from about 20 days. Stagionato: firmer, aged at least 4 months.",
            TASTE to "Milder, sweeter and less salty than Pecorino Romano; nutty when aged.",
            BEST to "Eating as a table cheese - with pears ('al contadino non far sapere quanto è buono il formaggio con le pere'), honey, fava beans or wine.",
            HEATED to "Softens and melts a little; doesn't really stretch.",
            DISHES to "Cheese boards, pici cacio e pepe in Tuscany, grated aged pecorino on soups."
        )
        PlaceEntry(
            "Asiago DOP",
            MILK to "Cow's milk (whole for Asiago fresco, partly skimmed for aged).",
            REGION to "The Asiago plateau and nearby areas of Veneto and Trentino.",
            TEXTURE to "Asiago fresco (pressato): soft, springy, with small holes, aged 20-40 days. Asiago d'allevo (stagionato): semi-hard to hard, aged months to 1-2 years.",
            TASTE to "Fresco: mild, milky, slightly sour. D'allevo: sharper and nutty.",
            BEST to "Fresco for sandwiches and melting; d'allevo for grating and cheese boards.",
            HEATED to "Asiago fresco melts well and stretches a bit; the aged one only softens.",
            DISHES to "Toasted sandwiches, polenta with melted cheese, pasta and potato gratins."
        )
        PlaceEntry(
            "Asiago Fresco (Asiago Pressato)",
            MILK to "Whole cow's milk.",
            REGION to "The Asiago plateau and nearby areas of Veneto and Trentino (Asiago DOP).",
            TEXTURE to "Young (aged about 20-40 days), soft and springy, with many small irregular holes; thin elastic rind.",
            TASTE to "Mild, sweet and milky with a light sour note - one of the gentlest Italian cheeses, liked by children.",
            BEST to "Sandwiches and toast, salads, snacks; melting.",
            HEATED to "Melts well and stretches a little.",
            DISHES to "Toast (grilled ham-and-cheese sandwiches), polenta with melted Asiago, frico-style crisps, potato gratins."
        )

        GroupHeader("Stretched-Curd Cheeses (Pasta Filata)")
        BodyText(
            "Mozzarella vs Mozzarella di Bufala vs Burrata: all three are fresh, white and eaten within days. " +
                "Fior di latte mozzarella (cow's milk) is the cheap, firmer everyday one - best for pizza. " +
                "Mozzarella di bufala (water-buffalo milk) is richer, softer, tangier and juicier - best eaten raw. " +
                "Burrata is a mozzarella pouch filled with creamy 'stracciatella' - the richest, eaten raw."
        )
        PlaceEntry(
            "Mozzarella (fior di latte)",
            MILK to "Cow's milk.",
            REGION to "Made all over Italy; the tradition comes from Campania and the south.",
            TEXTURE to "Fresh and soft, elastic, kept in its liquid; no rind.",
            TASTE to "Mild, milky, slightly sour.",
            BEST to "Pizza (it releases less water than bufala), baking, salads.",
            HEATED to "Very stretchy - the classic 'pizza strings'.",
            DISHES to "Pizza margherita, mozzarella in carrozza (fried sandwich), supplì (Roman fried rice balls with a mozzarella heart), insalata caprese."
        )
        PlaceEntry(
            "Mozzarella di Bufala Campana DOP",
            MILK to "Water-buffalo milk.",
            REGION to "Campania (Caserta, Salerno), southern Lazio (Latina, Frosinone) and small parts of Apulia and Molise.",
            TEXTURE to "Very soft and juicy - milk runs out when cut; thin shiny skin.",
            TASTE to "Rich, creamy and slightly tangy; noticeably more flavor than cow's-milk mozzarella. More expensive.",
            BEST to "Eating raw at room temperature, with tomatoes, basil and olive oil.",
            HEATED to "Stretches but releases a lot of water - pizzerias add it at the end or after baking.",
            DISHES to "Insalata caprese, pizza with 'bufala', antipasto plates."
        )
        PlaceEntry(
            "Burrata",
            MILK to "Cow's milk and cream (some versions with buffalo milk).",
            REGION to "Apulia (Puglia) - from the Andria area, early 20th century.",
            TEXTURE to "A thin mozzarella pouch filled with stracciatella - shreds of mozzarella soaked in cream. Very soft; best within 1-2 days.",
            TASTE to "Buttery, creamy and sweet-milky.",
            BEST to "Eating raw: with tomatoes, prosciutto, on salad, or placed on a pizza after it comes out of the oven.",
            HEATED to "Don't cook it - it just collapses into cream.",
            DISHES to "Burrata with tomatoes and basil, pizza with burrata, burrata and prosciutto."
        )
        PlaceEntry(
            "Provatura",
            MILK to "Water-buffalo milk.",
            REGION to "Lazio - the old cheese of Rome and its countryside.",
            TEXTURE to "Fresh, soft stretched curd, like mozzarella or provola.",
            TASTE to "Mild and milky.",
            BEST to "Historic Roman cooking - in old Roman recipe books (Ada Boni's 'La Cucina Romana') provatura plays the role mozzarella plays today.",
            HEATED to "Melts and stretches like mozzarella.",
            DISHES to "Crostini di provatura e alici (with anchovies), supplì, spiedini alla romana. Rare today - ask at Roman cheese shops; restaurants usually use mozzarella instead."
        )
        PlaceEntry(
            "Provolone",
            MILK to "Cow's milk.",
            REGION to "Born in southern Italy (Campania, Basilicata); today mostly made in the Po Valley. The south still has special versions like Provolone del Monaco (Campania).",
            TEXTURE to "Semi-hard stretched curd, shaped like a pear, a salami or huge cylinders hung with ropes.",
            TASTE to "Dolce (sweet): mild and buttery, aged weeks to about 3 months, made with calf rennet. Piccante (sharp): strong and spicy, aged longer, made with kid or lamb rennet.",
            BEST to "Sandwiches, cheese boards (piccante), grilling and baking.",
            HEATED to "Melts and strings well.",
            DISHES to "Provolone alla piastra (grilled), baked pasta, panini, provola/provolone in Neapolitan cooking."
        )
        PlaceEntry(
            "Provolone Dolce",
            MILK to "Cow's milk.",
            REGION to "Mostly the Po Valley (as Provolone Valpadana DOP) and southern Italy.",
            TEXTURE to "Semi-hard stretched curd, smooth and slightly elastic; aged from about 10 days to 2-3 months; waxed rind.",
            TASTE to "Mild, buttery and delicate - made with calf rennet (the sharp 'piccante' uses kid or lamb rennet and ages longer).",
            BEST to "Sandwiches, cheese plates for children, cooking.",
            HEATED to "Melts and strings very well.",
            DISHES to "Panini with salami or ham, provolone alla piastra (grilled), baked pasta, stuffed peppers."
        )
        PlaceEntry(
            "Provolone Valpadana DOP",
            MILK to "Whole cow's milk (raw, thermized or pasteurized).",
            REGION to "The Po Valley (Pianura Padana): Lombardy, Veneto, Emilia-Romagna and the province of Trento.",
            TEXTURE to "Semi-hard stretched curd, from small to giant sizes.",
            TASTE to "Dolce: delicate, aged at least 10 days and up to 2-3 months. Piccante: strong and spicy; large ones are aged from 90 days up to 8 months or more.",
            BEST to "The DOP version of provolone - same uses: sandwiches, boards, grilling.",
            HEATED to "Melts and strings.",
            DISHES to "Grilled provolone, panini, baked dishes."
        )
        PlaceEntry(
            "Scamorza",
            MILK to "Cow's milk (also buffalo versions).",
            REGION to "Southern Italy - Abruzzo, Molise, Campania, Apulia.",
            TEXTURE to "Pear-shaped stretched curd with a 'neck', drier and firmer than mozzarella. Bianca (white) or affumicata (smoked, brown skin).",
            TASTE to "Mild and milky; the smoked one is smoky and savory.",
            BEST to "Cooking - grilled, baked or in a pan. Great for children who like melted cheese.",
            HEATED to "Very stretchy and melts without much water - better than mozzarella for baking.",
            DISHES to "Scamorza alla piastra (grilled slices), baked pasta, pizza, panini; scamorza affumicata with speck."
        )

        GroupHeader("Fresh and Creamy Cheeses")
        PlaceEntry(
            "Ricotta",
            MILK to "Made from whey (the liquid left after making cheese) of cow's, sheep's, buffalo or goat's milk, heated again - 'ri-cotta' means 're-cooked'.",
            REGION to "All over Italy.",
            TEXTURE to "Fresh, soft, moist and grainy-creamy; no rind. (There are also salted, baked and smoked aged versions.)",
            TASTE to "Mild and slightly sweet; sheep's-milk ricotta is richer.",
            BEST to "Sweet and savory fillings, spreading on bread with honey.",
            HEATED to "Doesn't melt or stretch - it stays creamy and soft.",
            DISHES to "Cannoli, cassata, Neapolitan pastiera, ravioli and lasagna fillings, crostata di ricotta, pasta with ricotta."
        )
        PlaceEntry(
            "Ricotta Romana DOP",
            MILK to "Whey of whole sheep's milk from Lazio sheep (Sarda, Comisana, Sopravissana breeds); up to 15% sheep's milk may be added.",
            REGION to "Lazio - the Roman ricotta.",
            TEXTURE to "Soft, creamy and fine-grained.",
            TASTE to "Sweet with a fresh sheep's-milk flavor - richer than cow's-milk ricotta.",
            BEST to "Roman pastries and simple dishes; fresh from the cheese shop it's eaten with a spoon.",
            HEATED to "Stays creamy - no strings.",
            DISHES to "Crostata di ricotta e visciole (Roman-Jewish tart, see Local Food), cornetti and fried pastries filled with ricotta, pasta with ricotta and pecorino, carciofi with ricotta."
        )
        PlaceEntry(
            "Ricotta Salata",
            MILK to "Sheep's-milk ricotta (whey), pressed, salted and dried.",
            REGION to "Southern Italy and the islands - Sicily, Sardinia, Apulia, Calabria.",
            TEXTURE to "Firm, dry and crumbly; aged about 1-3 months. Very different from fresh ricotta.",
            TASTE to "Salty, milky and mildly tangy.",
            BEST to "Grating or crumbling over pasta and salads.",
            HEATED to "Doesn't melt - it keeps its shape and just softens.",
            DISHES to "Pasta alla Norma (Sicilian pasta with fried eggplant, tomato and grated ricotta salata), salads with tomatoes and olives."
        )
        PlaceEntry(
            "Primo Sale",
            MILK to "Usually sheep's milk (especially in Sicily and Sardinia); also cow's or mixed milk elsewhere.",
            REGION to "Southern Italy and the islands, especially Sicily; made all over Italy.",
            TEXTURE to "A very young cheese - 'primo sale' means 'first salting': sold just days old, soft, moist and springy, no rind.",
            TASTE to "Fresh, delicate and milky, lightly salty. Often flavored with black peppercorns, chili, walnuts, basil or pistachio.",
            BEST to "Antipasto, salads, sandwiches; a gentle cheese for children.",
            HEATED to "Softens and can be grilled or fried in slices; doesn't stretch.",
            DISHES to "Antipasto plates, grilled primo sale, salads with tomatoes; if left to age it becomes a pecorino (e.g. Sicilian Pecorino)."
        )
        PlaceEntry(
            "Pecorino Fresco",
            MILK to "Sheep's milk.",
            REGION to "All over central and southern Italy - e.g. Pecorino Toscano fresco (Tuscany), and young pecorino from Lazio, Sardinia and Sicily.",
            TEXTURE to "Young pecorino (from about 3 weeks to 2 months): soft-to-semi-firm, smooth, with a thin rind.",
            TASTE to "Mild, sweet and milky with a light sheep's-milk aroma - far gentler and less salty than aged Pecorino Romano.",
            BEST to "Eating as a table cheese - with fresh fava beans, pears, honey or bread.",
            HEATED to "Softens and melts gently, a little stringy; not used much for cooking.",
            DISHES to "Fave e pecorino (raw fava beans with pecorino - the Roman picnic on 1 May), pecorino with pears and honey."
        )
        PlaceEntry(
            "Mascarpone",
            MILK to "Cow's cream, thickened with an acid (usually citric acid) - technically a 'cream cheese' more than a cheese.",
            REGION to "Lombardy (around Lodi and Milan).",
            TEXTURE to "Very thick, smooth and spreadable, like stiff whipped cream.",
            TASTE to "Rich, buttery and slightly sweet.",
            BEST to "Desserts; enriching risotto and sauces.",
            HEATED to "Melts into a rich cream.",
            DISHES to "Tiramisù (the essential ingredient), cheesecakes, mascarpone cream with panettone at Christmas, risotto finished with mascarpone."
        )
        PlaceEntry(
            "Crescenza",
            MILK to "Cow's milk.",
            REGION to "Lombardy (also Piedmont and Veneto).",
            TEXTURE to "Very soft, rindless, almost spreadable - a type of stracchino.",
            TASTE to "Fresh, milky and slightly tangy.",
            BEST to "Spreading on bread and focaccia, quick sandwiches.",
            HEATED to "Melts into a creamy layer (not stringy).",
            DISHES to "Focaccia di Recco (Liguria - thin focaccia filled with soft cheese), piadina, crescenza with rucola."
        )
        PlaceEntry(
            "Stracchino",
            MILK to "Cow's milk.",
            REGION to "Lombardy, Piedmont and Veneto.",
            TEXTURE to "Soft, creamy and fresh, eaten within days.",
            TASTE to "Mild, milky, slightly sour.",
            BEST to "Spreading, sandwiches, piadina; a favorite with children.",
            HEATED to "Melts into a creamy layer.",
            DISHES to "Piadina with stracchino and rucola (Romagna), focaccia with stracchino. The name comes from 'stracche' (tired) - the cows tired after walking down from the alpine pastures. Crescenza and stracchino are practically the same family."
        )

        GroupHeader("Soft, Washed-Rind and Blue Cheeses (Lombardy)")
        PlaceEntry(
            "Bel Paese",
            MILK to "Cow's milk.",
            REGION to "Lombardy - created in 1906 by Egidio Galbani (Melzo, near Milan); it is a brand name, made by Galbani.",
            TEXTURE to "Soft, smooth and creamy-elastic; aged only a few weeks.",
            TASTE to "Very mild, buttery and milky - a popular family cheese.",
            BEST to "Sandwiches, children's snacks, melting.",
            HEATED to "Melts very well, slightly stringy - sometimes used instead of mozzarella.",
            DISHES to "Toast and panini, pizza, gratins. The name ('the beautiful country') comes from a 19th-century book by Antonio Stoppani shown on the old labels."
        )
        PlaceEntry(
            "Gorgonzola DOP",
            MILK to "Cow's milk.",
            REGION to "Lombardy and Piedmont (named after the town of Gorgonzola near Milan; today Novara is the main area).",
            TEXTURE to "Blue-veined. Dolce: soft and creamy, almost spoonable. Piccante: firmer and crumblier, aged longer.",
            TASTE to "Dolce: creamy, mild with a blue tang. Piccante: strong and spicy.",
            BEST to "Sauces, with polenta, with pears, walnuts and honey.",
            HEATED to "Melts into a creamy sauce; no strings.",
            DISHES to "Gnocchi al gorgonzola, pasta/risotto al gorgonzola, gorgonzola and pear pizza, polenta with gorgonzola."
        )
        PlaceEntry(
            "Taleggio DOP",
            MILK to "Cow's milk.",
            REGION to "Lombardy (Val Taleggio, near Bergamo), also parts of Piedmont and Veneto.",
            TEXTURE to "Soft, square, with a thin washed orange-pink rind; aged about 35+ days.",
            TASTE to "Smells strong, but tastes mild, buttery and slightly tangy.",
            BEST to "Melting dishes, cheese boards.",
            HEATED to "Melts beautifully and gets a little stringy.",
            DISHES to "Risotto with taleggio, polenta taragna, focaccia and pizza with taleggio."
        )
        PlaceEntry(
            "Quartirolo Lombardo DOP",
            MILK to "Cow's milk.",
            REGION to "Lombardy.",
            TEXTURE to "Square. Young (fresco): soft, crumbly and white. Matured ('maturo', 30+ days): softer and creamier under a thin rind.",
            TASTE to "Fresh, sweet-milky and slightly acidic; more aromatic when matured.",
            BEST to "Table cheese, salads, sandwiches.",
            HEATED to "Melts softly (not very stringy).",
            DISHES to "Eaten on its own with bread or polenta; also in risotto and savory pies."
        )
        PlaceEntry(
            "Salva Cremasco DOP",
            MILK to "Whole cow's milk.",
            REGION to "Lombardy - the area of Crema (province of Cremona) and nearby plains.",
            TEXTURE to "Square, with a washed rind; firm and crumbly-compact. Aged at least 75 days, usually 3-5 months, sometimes much longer.",
            TASTE to "Tangy, salty and aromatic, stronger with age.",
            BEST to "Table cheese - traditionally eaten with fresh raw vegetables (pinzimonio) or with mostarda di Cremona (fruit in mustard syrup).",
            HEATED to "Melts but isn't used much for cooking.",
            DISHES to "The name means 'saved' - it was made to save the extra spring milk. Eaten with polenta or vegetables."
        )

        GroupHeader("Lazio Sheep and Goat Cheeses")
        PlaceEntry(
            "Caciotta Romana",
            MILK to "Sheep's milk (Caciotta Genuina Romana); other caciottas are made from cow's or mixed milk.",
            REGION to "All of Lazio; made from about October to June.",
            TEXTURE to "Small wheels, soft-to-semi-hard. Fresh (from a few weeks) or aged.",
            TASTE to "Fresh: mild, sweet and milky. Aged: fuller and more 'sheepy'. Also flavored (with truffle, chili or herbs).",
            BEST to "Table cheese, sandwiches, antipasto plates; easy for children.",
            HEATED to "Softens and melts gently; not very stringy.",
            DISHES to "Antipasto with salumi and fava beans, panini, grilled slices."
        )
        PlaceEntry(
            "Marzolino / Marzolina",
            MILK to "Mostly goat's milk in Lazio (Marzolina - also from sheep's, cow's or mixed milk). In Tuscany 'marzolino' is a spring sheep's-milk cheese (a young pecorino).",
            REGION to "Lazio - Ciociaria and the Monti Aurunci / Ausoni area (south-east of Rome); a Slow Food Presidium. The Tuscan marzolino comes from the Chianti area.",
            TEXTURE to "Small cylinders. Fresh (soft) or aged and hard, sometimes kept in olive oil in glass jars.",
            TASTE to "Fresh: delicate. Aged: sharp and intense.",
            BEST to "Table cheese, grating (aged), with wine. The name comes from March (marzo), when goats start giving milk in spring.",
            HEATED to "Not a melting cheese.",
            DISHES to "Eaten with local bread and wine; grated aged marzolina on pasta. Hard to find - look in Lazio farmers' markets and cheese shops."
        )

        GroupHeader("Alpine Cheeses (Valle d'Aosta, Lombardy and Veneto)")
        PlaceEntry(
            "Fontina DOP",
            MILK to "Whole raw cow's milk from a single milking (mostly Valdostana cows).",
            REGION to "Valle d'Aosta - the small alpine region in north-west Italy, by Mont Blanc.",
            TEXTURE to "Semi-soft, smooth and elastic with a few small holes; thin brown rind; aged at least about 3 months.",
            TASTE to "Sweet, buttery and nutty, more intense when aged.",
            BEST to "Melting - one of Italy's best melting cheeses; also a table cheese.",
            HEATED to "Melts smoothly into a creamy, slightly stringy cheese sauce.",
            DISHES to "Fonduta valdostana (Italian cheese fondue with egg yolk), polenta concia (polenta with melted fontina and butter), crespelle alla valdostana, risotto."
        )
        PlaceEntry(
            "Valtellina Casera DOP",
            MILK to "Cow's milk, partly skimmed.",
            REGION to "Valtellina - the province of Sondrio in the Lombard Alps.",
            TEXTURE to "Semi-hard with small holes; aged at least 70 days, can age over a year.",
            TASTE to "Mild, sweet and nutty; stronger when aged.",
            BEST to "Cooking and melting; table cheese.",
            HEATED to "Melts very well (smooth, slightly stringy).",
            DISHES to "Pizzoccheri (buckwheat pasta with cabbage, potatoes, butter and cheese) and sciatt (fried buckwheat fritters with a cheese heart)."
        )
        PlaceEntry(
            "Bitto DOP",
            MILK to "Cow's milk with up to 10% goat's milk, made only in summer from cows grazing on the high alpine pastures.",
            REGION to "Valtellina (Sondrio) and the upper Lake Como / Valli del Bitto area.",
            TEXTURE to "Semi-hard to hard; aged from 70 days to many years.",
            TASTE to "Young: sweet and delicate. Old: deep, intense and complex. 'Bitto Storico' (Slow Food, older rules) can age 10 years or more.",
            BEST to "Table cheese, grating when old, melting when young.",
            HEATED to "Young Bitto melts well.",
            DISHES to "Pizzoccheri, polenta taragna (buckwheat polenta with melted cheese and butter)."
        )
        PlaceEntry(
            "Bagòss",
            MILK to "Raw cow's milk from Brown Alpine cows fed on local hay and pasture.",
            REGION to "Bagolino, in the mountains of the province of Brescia (Lombardy), near Lake Idro.",
            TEXTURE to "Hard, big wheels; aged 1 to 3 years or more. A Slow Food Presidium.",
            TASTE to "Strong, aromatic and slightly spicy - saffron is added to the curd, so the inside is yellow.",
            BEST to "Table cheese, grating, grilling.",
            HEATED to "Softens and gets crisp on the grill; not a stringy cheese.",
            DISHES to "Bagòss alla piastra (grilled), with polenta, grated on local pasta."
        )
        PlaceEntry(
            "Formaggella di Tremosine",
            MILK to "Whole cow's milk (a raw-milk version, 'Lattecrudo di Tremosine', is aged at least 60 days).",
            REGION to "Tremosine - the high plateau above the western shore of Lake Garda (province of Brescia).",
            TEXTURE to "Small round wheel (16-18 cm), soft semi-cooked paste, elastic and compact, deep yellow; aged about 40 days or more.",
            TASTE to "Decisive but not aggressive, with a mountain-pasture aroma.",
            BEST to "Table cheese; a nice local souvenir from a Lake Garda trip.",
            HEATED to "Melts well.",
            DISHES to "Eaten with polenta, bread and local wine; melted on polenta."
        )
        PlaceEntry(
            "Monte Veronese DOP",
            MILK to "Cow's milk.",
            REGION to "The Lessinia mountains north of Verona (Veneto).",
            TEXTURE to "Latte intero: whole milk, young (about 25 days), soft and elastic. D'allevo: partly skimmed milk, aged from 3 months to over a year - harder.",
            TASTE to "Latte intero: mild, sweet and milky. D'allevo: stronger, savory and slightly spicy.",
            BEST to "Young: table cheese and melting. Aged: grating and cheese boards.",
            HEATED to "The young one melts well.",
            DISHES to "With polenta, in risotto, gnocchi; on cheese boards with Valpolicella wine."
        )
    }
}
