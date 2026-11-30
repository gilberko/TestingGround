package com.example.italytravel.screens

import androidx.compose.runtime.Composable

private const val WHAT = "What it means"
private const val TIP = "Tip"
private const val FOOD = "Food"
private const val PRICES = "Prices"
private const val SEATING = "Seating"
private const val BOOK = "Reservation"

/** Main -> Coffee and Restaurants Rules: customs, charges, hours and place types in Italy. */
@Composable
fun RestaurantRulesScreen(onBack: () -> Unit) {
    InfoScreen(title = "Coffee and Restaurants Rules", onBack = onBack) {
        BodyText(
            "Unwritten rules and small charges that surprise visitors in Italian bars and restaurants - what they are, " +
                "whether they are really true, and how to avoid going hungry when restaurants close in the afternoon."
        )

        GroupHeader("Coffee at the Bar")
        PlaceEntry(
            "Standing at the counter (al banco) vs sitting (al tavolo)",
            WHAT to "Yes - Italians usually have their coffee and cornetto standing at the bar counter, finish in a few minutes and leave. " +
                "Sitting at a table means table service, and it costs more: often about double, and 3-4 times more in famous piazzas (e.g. at the Pantheon or Piazza Navona). " +
                "Rough Rome prices: espresso at the counter about 1.00-1.50 EUR, cappuccino about 1.50-2.00 EUR; seated it can be 3-6 EUR or more.",
            "How it works" to "In many Rome bars you first pay at the cash desk (cassa), get a receipt (scontrino), then hand it to the barista and order. " +
                "In smaller bars you just order and pay when you leave.",
            TIP to "Bars should show both prices (banco / tavolo) on a price list - look for it. Don't carry your counter coffee to a table: you may be charged the table price. " +
                "If you want to sit (with children it is often worth it), just sit and wait for the waiter."
        )
        PlaceEntry(
            "Cappuccino after 11:00",
            WHAT to "True as a custom, not a law: Italians drink milky coffees (cappuccino, caffè latte) at breakfast, and almost never after about 11:00 and never after lunch or dinner. " +
                "Every bar will still make you one - you just look like a tourist.",
            "Why" to "A traditional belief that a lot of hot milk is heavy and 'bad for digestion' on a full stomach - a cappuccino is seen as a small breakfast in itself, not a drink with or after food. " +
                "Science doesn't really support it; it is a cultural habit. After a meal Italians drink a short espresso, sometimes followed by a digestivo (a herbal liqueur such as amaro).",
            TIP to "In the afternoon, order a caffè macchiato instead - it is the accepted 'little milk' option."
        )
        PlaceEntry(
            "Coffees that are fine at any time (also after meals)",
            "Caffè (espresso)" to "Just say 'un caffè' - in Italy 'caffè' means an espresso.",
            "Caffè macchiato (espresso macchiato)" to "An espresso 'stained' with a spot of milk foam. Fine any time of day, including after lunch - the small amount of milk is not counted as a breakfast drink. " +
                "Ask for 'macchiato caldo' (hot foam) or 'macchiato freddo' (a drop of cold milk).",
            "Caffè corretto" to "Espresso 'corrected' with a shot of grappa, sambuca or brandy - an after-meal coffee for adults.",
            "Ristretto / lungo / doppio" to "Shorter and stronger / longer with more water / a double espresso.",
            "Caffè americano" to "Espresso with hot water added - closest to filter coffee.",
            "Decaffeinato (Hag)" to "Decaf espresso - many Italians still call it 'un Hag' after the old brand.",
            "Caffè d'orzo / ginseng" to "Barley 'coffee' (caffeine-free) and a sweet ginseng coffee - common in bars, also for those who avoid caffeine.",
            "Caffè shakerato / caffè freddo" to "Iced coffee, shaken with ice (shakerato) or chilled - a summer drink, fine any time.",
            "Tea (tè) and hot chocolate (cioccolata calda)" to "Fine any time; hot chocolate in Italy is thick, almost like a pudding."
        )
        PlaceEntry(
            "Breakfast coffees (usually only until about 11:00)",
            "Cappuccino" to "Espresso with steamed milk and a thick foam - the classic breakfast with a cornetto.",
            "Caffè latte" to "Espresso with a lot of hot milk, often in a glass. Careful: ordering just 'a latte' gets you a glass of plain milk!",
            "Latte macchiato" to "NOT the same as caffè macchiato: a tall glass of hot milk 'stained' with a shot of espresso - a breakfast drink.",
            "Marocchino" to "A small glass with espresso, milk foam and cocoa - found in some bars, more of a morning or snack drink."
        )

        GroupHeader("Restaurant Charges and Tipping")
        PlaceEntry(
            "Coperto (cover charge)",
            WHAT to "A fixed charge per person - usually about 1-3 EUR, sometimes more in touristy places - for sitting at the table: tablecloth, cutlery, glasses and often the bread. " +
                "It goes to the restaurant, not to the waiter, so it is NOT a tip. It is normal in most of Italy and must be written on the menu.",
            "In Rome (Lazio)" to "Lazio regional law 21/2006 (art. 16) bans charging 'coperto' - but restaurants may charge for bread (pane) and service (servizio) if these are written on the menu. " +
                "In practice many Roman menus still show 'coperto' or 'pane e coperto' or a bread charge.",
            TIP to "Read the bottom of the menu before ordering. You may refuse bread you didn't ask for, but in practice it's usually easier to accept the small charge. Children usually pay coperto too, small babies often not - ask."
        )
        PlaceEntry(
            "Servizio (service charge)",
            WHAT to "A service charge (often 10-15%) that some restaurants add, mostly in touristy areas and for large groups. It must be written on the menu. On the bill it appears as 'servizio' or 'servizio incluso'.",
            TIP to "If servizio is already on the bill, you don't need to leave a tip."
        )
        PlaceEntry(
            "Tipping",
            WHAT to "Tipping is not expected or obligatory in Italy - waiters are paid a salary, and Italians often leave nothing or just round up.",
            "If you want to" to "For good table service leave about 1-2 EUR per person or round up the bill (about 5-10% at most). At the bar counter, leaving the small coins is fine. " +
                "Taxi: round up. Leave the tip in cash on the table if you can - card machines usually have no tip option.",
            TIP to "Ask for the bill: 'Il conto, per favore.' The waiter will not bring it until you ask - in Italy rushing you out is considered rude."
        )

        GroupHeader("Opening Hours and the Afternoon Break")
        PlaceEntry(
            "Do restaurants close in the afternoon?",
            WHAT to "Yes. Most sit-down restaurants (ristorante, trattoria, osteria) serve lunch about 12:30-14:30 (kitchen often closes at 14:30-15:00), then close, and reopen for dinner about 19:00-19:30. " +
                "Italians eat dinner late - 20:00-21:00 is normal.",
            "Where it is strictest" to "In small towns and villages (e.g. on day trips to the lakes or the Castelli Romani): lunch may stop at about 14:00, and many shops close for the afternoon break (riposo) about 13:00-16:00 and on Sunday afternoons. " +
                "In big cities like Rome and Milan it is less strict and you can find food all day, but many trattorias still close between lunch and dinner.",
            "What stays open" to "Bars (sandwiches, tramezzini, pastries), pizza al taglio shops, forni (bakeries), tavole calde, gelaterie, fast food chains (McDonald's, Burger King), mall food courts and supermarkets. " +
                "Look for signs saying 'orario continuato' (open all day) or 'cucina non-stop'."
        )
        PlaceEntry(
            "How to make sure you eat on time",
            "In small towns" to "Sit down for lunch by about 13:00-13:30. If you arrive at 14:15 you may be told the kitchen is closed ('la cucina è chiusa').",
            "Check hours" to "Check Google Maps opening hours before going, and remember weekly closing days ('chiuso il lunedì' = closed on Mondays; many places close one day a week, often Sunday evening or Monday).",
            "August" to "In August, especially around 15 August (Ferragosto), many family-run places close for holidays ('chiuso per ferie').",
            "Day trips" to "Carry snacks and water for the children. A bar or a forno is the backup when all restaurants are closed.",
            TIP to "Restaurants that serve full dinner before 19:00 are usually aimed at tourists - fine for children, but not always the best food. For popular trattorias, book a table (call, WhatsApp or TheFork app)."
        )

        GroupHeader("Types of Places and Their Signs")
        BodyText("What the words on the signs mean - from the most formal and expensive to the cheapest and quickest.")
        PlaceEntry(
            "Ristorante",
            FOOD to "Full menu: antipasto (starter), primo (pasta, risotto, soup), secondo (meat or fish), contorno (side dish, ordered separately), dolce (dessert). You don't have to order every course.",
            PRICES to "The highest - roughly 30-60+ EUR per person; coperto/servizio likely.",
            SEATING to "Table service, more formal, tablecloths, wine list.",
            BOOK to "Recommended for dinner and weekends, essential for well-known places."
        )
        PlaceEntry(
            "Trattoria",
            FOOD to "Traditional local home cooking - in Rome: carbonara, amatriciana, cacio e pepe, saltimbocca, artichokes. Short menu, sometimes handwritten, dishes of the day.",
            PRICES to "Middle - roughly 20-40 EUR per person.",
            SEATING to "Table service, simple and family-run, often noisy and friendly. Good with children.",
            BOOK to "Popular ones fill up - book for dinner, especially Friday and Saturday."
        )
        PlaceEntry(
            "Osteria",
            FOOD to "Originally a simple tavern serving wine with a few dishes; today very similar to a trattoria - local dishes, short menu. Some modern 'osterie' are trendy and pricier.",
            PRICES to "Middle (some modern ones higher).",
            SEATING to "Table service, rustic, wooden tables.",
            BOOK to "Recommended in the evening."
        )
        PlaceEntry(
            "Taverna",
            FOOD to "A rustic tavern - similar to an osteria or trattoria, often with grilled meat and local dishes. Common in old town centers and tourist areas.",
            PRICES to "Middle.",
            SEATING to "Table service, rustic.",
            BOOK to "Usually not needed at lunch; a good idea for dinner."
        )
        PlaceEntry(
            "Enoteca",
            FOOD to "A wine shop and wine bar: wine by the glass or bottle with boards of cheese and cold cuts (taglieri), bruschetta, small plates; some serve a short hot menu.",
            PRICES to "Middle to high - depends on the wine.",
            SEATING to "Small tables or the counter; busiest in the evening and at aperitivo time (about 18:00-20:00).",
            BOOK to "Usually not needed, except for dinner at the bigger ones."
        )
        PlaceEntry(
            "Bar",
            FOOD to "In Italy a 'bar' is a café: espresso and cappuccino, cornetti in the morning, panini and tramezzini (soft sandwiches) at lunch, juices, beer, spritz and aperitivo snacks in the evening.",
            PRICES to "The cheapest place to eat something - if you stand at the counter (al banco). Sitting costs more.",
            SEATING to "Mostly standing at the counter; some tables inside or outside (table price).",
            BOOK to "Never. Open from early morning to evening - the best backup when restaurants are closed in the afternoon."
        )
        PlaceEntry(
            "Tavola calda",
            FOOD to "'Hot table' - ready-made hot dishes in a counter display: pasta, lasagna, meat, vegetables, sometimes pizza. You point and they serve.",
            PRICES to "Cheap - pay per dish.",
            SEATING to "Self-service or counter; simple tables or takeaway.",
            BOOK to "No. Usually open at lunch and often non-stop - good for a quick family lunch."
        )
        PlaceEntry(
            "Tavola fredda",
            FOOD to "'Cold table' - the same idea with cold food: salads, cold cuts, cheeses, sandwiches. Often combined: 'tavola calda e fredda'.",
            PRICES to "Cheap.",
            SEATING to "Counter or takeaway.",
            BOOK to "No."
        )
        PlaceEntry(
            "Rosticceria",
            FOOD to "Roast and fried food to take away: roast chicken (pollo allo spiedo), roast potatoes, supplì, arancini, pizza, sometimes pasta dishes.",
            PRICES to "Cheap - often sold by the piece or by weight.",
            SEATING to "Mostly takeaway, a few stools.",
            BOOK to "No."
        )
        PlaceEntry(
            "Friggitoria",
            FOOD to "Fried-food shop: supplì (Roman rice balls), fiori di zucca, baccalà (salt cod), olive ascolane, fried pizza and vegetables - often served in a paper cone (cuoppo).",
            PRICES to "Cheap street food - a few euros.",
            SEATING to "Takeaway; eat standing or walking.",
            BOOK to "No."
        )
        PlaceEntry(
            "Forno",
            FOOD to "A bakery: bread, pizza bianca and pizza rossa, pizza al taglio, biscotti, crostate. In Rome the forno is the classic place for a cheap snack.",
            PRICES to "Cheap - pizza and bread sold by weight (say how big a piece you want).",
            SEATING to "Takeaway; maybe a few stools. See Rome -> Food Related -> Forno and Rome Pizza.",
            BOOK to "No. Opens early; in small towns may close in the afternoon and on Sundays."
        )
        PlaceEntry(
            "Pizzeria",
            FOOD to "Round pizza baked in a (often wood-fired) oven, plus fried starters like supplì; also calzone. A 'pizzeria al taglio' sells pizza by the slice/weight instead.",
            PRICES to "Cheap to middle - about 8-15 EUR a pizza.",
            SEATING to "Table service (pizzeria) or counter and takeaway (al taglio).",
            BOOK to "Sit-down pizzerias are often open only in the evening and get very busy - book or come early (19:30)."
        )
        PlaceEntry(
            "Pasticceria",
            FOOD to "A pastry shop: cornetti, maritozzi, cakes, small pastries (pasticcini) sold by weight on a tray, cookies; many also serve coffee at a counter.",
            PRICES to "Low to middle.",
            SEATING to "Mostly takeaway or standing at the counter.",
            BOOK to "No - order whole cakes a day ahead."
        )
        PlaceEntry(
            "Gelateria",
            FOOD to "Ice cream (gelato), sorbetto, granita, sometimes crêpes and coffee.",
            PRICES to "Cheap - about 3-5 EUR for a cone or cup.",
            SEATING to "Mostly standing or walking. In many shops you pay first at the cassa, choose cone (cono) or cup (coppetta) and size, then tell the server the flavors; panna (whipped cream) on top is often free.",
            BOOK to "No. Tip: be wary of towering, neon-colored mountains of gelato; covered metal tubs (pozzetti) and natural colors (pistachio is greyish-green, banana is beige) are good signs."
        )
    }
}
