package com.example.italytravel.screens

import androidx.compose.runtime.Composable

private const val WHAT = "What it is"
private const val REGION = "Region in Rome"
private const val GETTING_THERE = "Getting there"
private const val SIZE = "How large"
private const val PLAYGROUND = "Playground for kids"
private const val COST = "Costs money to enter?"
private const val HOURS = "Hours"

@Composable
fun RomeParksScreen(onBack: () -> Unit) {
    InfoScreen(title = "Rome - Parks and Playgrounds", onBack = onBack) {
        SectionHeader("Parks and Playgrounds in Rome")
        BodyText(
            "Rome's big parks are the old 'ville' - the estates of noble families, now public parks: huge, green and free to enter. " +
                "Playgrounds there are simple public ones; for rides and bouncy castles there are small paid kids' parks. " +
                "Bring water and snacks, and check Moovit or Google Maps for the current bus routes. Hours and prices below can change - check before going."
        )

        GroupHeader("Big Public Parks (free)")
        PlaceEntry(
            "Villa Borghese",
            WHAT to "Rome's most famous central park: lawns, shady avenues, a small lake with rowing boats and a little temple, fountains, and the Pincio terrace with a great view over Piazza del Popolo. " +
                "Inside are the Galleria Borghese art museum and the Bioparco zoo (see Attractions), plus museums, a cinema house (Casa del Cinema) and, in winter, Christmas World.",
            REGION to "Central Rome, just north of the historic center, between Piazza del Popolo, Via Veneto and Parioli.",
            GETTING_THERE to "Metro A Flaminio (walk up to the Pincio from Piazza del Popolo) or Metro A Spagna (walk up from the Spanish Steps / Via Veneto side). Tram 3 or 19 to the Bioparco side.",
            SIZE to "About 80 hectares (Turismo Roma says 85) - you can easily spend a whole day.",
            PLAYGROUND to "Yes. Public playgrounds near the Casa del Cinema and near Viale Goethe / Porta Pinciana (renewed, with spring rides and a big dragonfly). " +
                "The Casina di Raffaello near Piazza di Siena is a city-run play and activity center for children (age range listed as 3-10 or 3-14 depending on the source; closed Mondays). " +
                "Also: a little tourist train (about 3 euros, from the Galleria Borghese, the Pincio and the Casa del Cinema), rentals of kids' bikes, rickshaws (risciò), go-karts and rowing boats on the lake, and the zoo.",
            COST to "The park is free. Paid extras: Galleria Borghese, the Bioparco, the little train, bike/rickshaw/boat rentals, Christmas World.",
            HOURS to "Open every day, from dawn to sunset."
        )
        PlaceEntry(
            "Villa Doria Pamphilj",
            WHAT to "Rome's biggest public park - the 17th-century estate of the Pamphilj family: wide open meadows, pine forests, a lake with ducks and turtles, fountains and the Casino del Bel Respiro villa (outside only). " +
                "Loved by Roman families, runners and picnickers; feels like countryside inside the city. Also written 'Villa Pamphili'.",
            REGION to "Monteverde / Gianicolense, west of Trastevere and just south-west of the Vatican.",
            GETTING_THERE to "Tram 8 (from Piazza Venezia / Largo Argentina via Trastevere) to the end of the line, Casaletto, then about 500 m on foot to the Via Vitellia / Via Leone XIII side. " +
                "Bus 870 or 710 to the main entrance at Via di San Pancrazio (near the Gianicolo). Other gates: Via Aurelia Antica and Via Vitellia.",
            SIZE to "About 184 hectares - the largest public park in Rome. Too big to see in one visit; pick one side.",
            PLAYGROUND to "Yes - a children's play area in the north-west part of the park, and play areas and kiosks near the Via Vitellia / Via Leone XIII entrance. Plenty of room for bikes and scooters.",
            COST to "Free. (The Galleria Doria Pamphilj in the city center is a separate, paid museum - not in this park.)",
            HOURS to "Every day from about 7:00 until sunset - roughly 7:00-18:00 in winter and up to 7:00-21:00 in summer (sources differ)."
        )
        PlaceEntry(
            "Villa Ada Savoia",
            WHAT to "A wild, wooded park that was once the private estate of the Italian royal family (the Savoia) - tall trees, hills, a lake with ducks and turtles, a pony stable and kids' rides. " +
                "Quieter and more 'forest-like' than Villa Borghese; in summer it hosts the 'Villa Ada - Roma incontra il mondo' music festival by the lake.",
            REGION to "North Rome, between Via Salaria and the Parioli / Trieste neighborhoods.",
            GETTING_THERE to "Main entrances: Via Salaria 267 and 273, Via Panama (Parioli side), Via di Ponte Salario and Via di Monte Antenne. Several buses run along Via Salaria - check Moovit or Google Maps for the current lines.",
            SIZE to "About 160 hectares (one older source says 180) - the second-largest park in Rome.",
            PLAYGROUND to "Yes. The new playground (opened May 2022) is in Parco Yitzhak Rabin at the Via Panama entrance, open dawn to sunset. Inside the park there are also kids' rides and ponies, and toilets at the bar 'Lo Scoiattolo'.",
            COST to "Free (pony rides, rides and the bar are paid).",
            HOURS to "Every day, from early morning until sunset; the gate times change with the season (sources say from about 7:00)."
        )

        GroupHeader("Amusement and Play Parks for Kids (paid)")
        PlaceEntry(
            "Luneur Park",
            WHAT to "Italy's oldest amusement park (opened in 1953), rebuilt and reopened in 2016 as a park for young children (about 0-12): more than 20 gentle rides, games and attractions in a green garden, " +
                "under a big Ferris wheel. In summer it has a 'Splash Zone' water area; it also runs special Halloween and Christmas seasons.",
            REGION to "EUR, south Rome.",
            GETTING_THERE to "Via delle Tre Fontane 100 - the entrance is right under the big Ferris wheel. Metro B to EUR Magliana (about 500 m on foot) or EUR Palasport. By car: parking nearby.",
            SIZE to "Medium-sized - a half day to a full day with small children.",
            PLAYGROUND to "The whole park is made for kids: rides, play areas and, in summer, water games.",
            COST to "Yes - paid entry ticket that includes the rides. Buy online at luneurpark.it/biglietti (recommended). Resellers show tickets from about 26 euros, but prices change by season - check the official site.",
            HOURS to "Seasonal calendar, not open every day of the year. Summer 2026 season: 6 June - 31 August (Splash Zone about 10:00-18:00, rides from about 16:00 into the night). Check the daily calendar on luneurpark.it."
        )
        PlaceEntry(
            "Family Park",
            WHAT to "A small private family play park: outdoor kids' rides (a 'bruco-mela' caterpillar coaster, bumper cars), a big inflatable with three slides, a ball pit, " +
                "and two air-conditioned party rooms for children's birthday parties. A local Roman place, not a tourist attraction - good for a few hours with small kids.",
            REGION to "Bravetta, west Rome (Monteverde / Portuense side).",
            GETTING_THERE to "Via di Bravetta 159. Several bus lines stop on Via di Bravetta (nearest stop 'Dei Capasso') - check Moovit or Google Maps.",
            SIZE to "Small - a neighborhood play park.",
            PLAYGROUND to "Yes - rides, inflatables and slides (inflatables for ages 3 and up).",
            COST to "Yes. One listing says about 12 euros entry, and rides are paid separately - prices not confirmed; call 06 6615 0551 or check familypark.it / their Facebook page.",
            HOURS to "One guide says about 9:30-20:00 - not confirmed, check before going."
        )
        PlaceEntry(
            "Parco \"Tutti Insieme\" (Parco della Mistica)",
            WHAT to "'Tutti Insieme' means 'All Together': an inclusive park built so that children with and without disabilities - including children in wheelchairs - can play together; " +
                "described as the only fully accessible multi-activity park of its kind in Italy. It has a playground, a picnic area with barbecues, an 18-hole minigolf, a natural 'bio-lake' and table football.",
            REGION to "East Rome, between Via Prenestina and Via Casilina, next to the GRA ring road (Torre Spaccata / La Mistica area).",
            GETTING_THERE to "Via della Tenuta della Mistica. Easiest by car or taxi; by public transport check Moovit or Google Maps (it is far from the center).",
            SIZE to "A medium-sized park inside the larger Parco della Mistica green area.",
            PLAYGROUND to "Yes - an accessible playground designed for all children, plus minigolf and picnic areas.",
            COST to "Not confirmed - it is a public, association-run park and entry appears to be free, but some activities may be paid. Call 366 9574004 during opening hours.",
            HOURS to "Turismo Roma lists 15:00-20:00 - may change by season, call before going."
        )
    }
}
