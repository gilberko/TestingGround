package com.example.italytravel.screens

import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable

@Composable
fun RomeShoppingCentersScreen(onBack: () -> Unit) {
    InfoScreen(title = "Rome - Shopping Centers", onBack = onBack) {
        SectionHeader("Shopping Centers in Rome")
        BodyText(
            "Rome's big malls (centri commerciali) are in the suburbs, outside the historic center, and each has well over 150 shops. " +
                "They are open 7 days a week, including Sundays and most public holidays, usually closing only on December 25, December 26 and January 1. " +
                "On some holidays (Easter, May 1) hours may be reduced - check the mall's website."
        )
        BodyText("Note: Media Markt is called MediaWorld in Italy (same company, MediaMarktSaturn).")

        GroupHeader("Porta di Roma")
        placePhotos["Porta di Roma"]?.let { PlacePhoto(it, "Porta di Roma") }
        LabeledText("Region in Rome", "Bufalotta, north-east Rome, next to the GRA ring road.")
        LabeledText("Address", "Via Alberto Lionello 201.")
        LabeledText(
            "Getting there",
            "Metro B1 to Jonio, then bus 38 or 80 to Valle Melaina / Ventotene (some guides say buses 338 / 344 - check Moovit or Google Maps). " +
                "Bus 38 also runs directly from Termini and bus 80 from Piazza Venezia. By car: GRA exit Bufalotta, free parking."
        )
        LabeledText(
            "How big",
            "Very big: about 161 shops in the gallery, plus a retail park next door with IKEA and Leroy Merlin, a Conad supermarket and a UCI IMAX cinema."
        )
        LabeledText("Food court", "Yes - about 27 restaurants, cafés and fast food places.")
        LabeledText(
            "Hours",
            "Every day: shops 10:00-22:00, restaurants 10:00-23:00, Conad supermarket 9:00-22:00. Closed December 25, December 26 and January 1 (official site)."
        )
        LabeledText("Weekends and holidays", "Open Saturday and Sunday, and on most public holidays.")
        LabeledText("New or old", "Modern - opened in 2007; MediaWorld rebuilt its store as a 'Tech Village' in 2022.")
        SectionHeader("Stores at Porta di Roma")
        StoreCheck("OVS", true, "listed as 'OVS Kids' - may be the kids' store only")
        StoreCheck("Legami", true, "official Legami store list, 10:00-22:00")
        StoreCheck("Deichmann", false, "not in Deichmann's Rome store list")
        StoreCheck("Normal", true, "opened March 2025, one of Normal's first stores in Italy")
        StoreCheck("Zara", true)
        StoreCheck("Media Markt (MediaWorld)", true, "the MediaWorld Tech Village")
        HorizontalDivider()

        GroupHeader("Euroma2")
        placePhotos["Euroma2"]?.let { PlacePhoto(it, "Euroma2") }
        LabeledText("Region in Rome", "EUR, south Rome.")
        LabeledText("Address", "Via Cristoforo Colombo, corner of Viale dell'Oceano Pacifico 83.")
        LabeledText(
            "Getting there",
            "Metro B to EUR Palasport, then a 15-25 min walk or a short taxi ride (about 10-12 euros); or Metro B to EUR Magliana and bus 762 (about 8 min); or bus 779 from EUR Palasport. " +
                "By car: free parking for the first 3 hours."
        )
        LabeledText(
            "How big",
            "Very big: about 160 shops on several floors, including an Apple Store, a LEGO Store, a large Unieuro electronics store and a hypermarket."
        )
        LabeledText("Food court", "Yes.")
        LabeledText("Hours", "Every day: shops 10:00-21:00, food court 10:00-22:00, hypermarket 9:00-21:00.")
        LabeledText("Weekends and holidays", "Open Saturday and Sunday, and on most public holidays - check its site for Christmas / New Year.")
        LabeledText("New or old", "Modern - opened at the end of 2007 (one guide says 2008); markets itself as 'the concept mall'.")
        SectionHeader("Stores at Euroma2")
        StoreCheck("OVS", false, "not in the store lists")
        StoreCheck("Legami", true, "official Legami store list, 10:00-21:00")
        StoreCheck("Deichmann", true, "listed in a store directory (older source) - check")
        StoreCheck("Normal", false, "Normal's Rome stores are at Romaest and Porta di Roma")
        StoreCheck("Zara", true, "official Zara store list, 10:00-21:00")
        StoreCheck("Media Markt (MediaWorld)", false, "the big electronics store here is Unieuro")
        HorizontalDivider()

        GroupHeader("Romaest")
        placePhotos["Romaest"]?.let { PlacePhoto(it, "Romaest") }
        LabeledText("Region in Rome", "Lunghezza / Ponte di Nona, far east Rome, just outside the GRA ring road near the A24 motorway.")
        LabeledText("Address", "Via Collatina 858.")
        LabeledText(
            "Getting there",
            "No metro. Train FL2 (from Roma Tiburtina towards Tivoli) to Ponte di Nona, the nearest station (check the walking route on a map); or buses 055, 314 or 075 (check Moovit or Google Maps). " +
                "By car (the easiest way): A24 or A1 motorway, exit Ponte di Nona; large free parking."
        )
        LabeledText(
            "How big",
            "One of the biggest malls in Rome: about 210-250 shops, bars and restaurants (the number varies by source) plus a hypermarket and a large multiplex cinema."
        )
        LabeledText("Food court", "Yes - many bars and restaurants.")
        LabeledText(
            "Hours",
            "Every day, about 10:00-21:00 for shops, hypermarket about 8:00-22:00 (official FAQ); another page of the official site says 10:00-22:00 - check romaest.klepierre.it before going."
        )
        LabeledText("Weekends and holidays", "Open Saturday and Sunday, and on most public holidays.")
        LabeledText("New or old", "Modern (opened around 2007); run by Klépierre, the same company as Porta di Roma.")
        SectionHeader("Stores at Romaest")
        StoreCheck("OVS", true, "official store directory (also OVS Kids)")
        StoreCheck("Legami", true, "official store directory")
        StoreCheck("Deichmann", null, "not found in the store directory - check")
        StoreCheck("Normal", true, "official store directory")
        StoreCheck("Zara", true, "official store directory")
        StoreCheck("Media Markt (MediaWorld)", true, "official store directory")
        HorizontalDivider()

        GroupHeader("Maximo Shopping Center")
        placePhotos["Maximo Shopping Center"]?.let { PlacePhoto(it, "Maximo Shopping Center") }
        LabeledText("Region in Rome", "Laurentino, south Rome, near the GRA ring road (Via Laurentina).")
        LabeledText("Address", "Via Laurentina 865.")
        LabeledText(
            "Getting there",
            "Metro B to Laurentina (end of the line), then bus 72 or 74 for about 6 stops to Laurentina/Silone, then about 5 minutes on foot. By car: GRA exit Laurentina, large parking."
        )
        LabeledText(
            "How big",
            "Big and modern: about 160-180 shops (sources differ) and 30-40 bars and restaurants, plus a multiplex cinema and a gym. " +
                "Its biggest store is Rome's first Primark (about 6,700 m2). Also H&M, Decathlon, Euronics (electronics), La Feltrinelli, R-Store (Apple reseller), JD Sports, Foot Locker, Mango, Pandora, Maisons du Monde."
        )
        LabeledText("Food court", "Yes - a large food area with Italian and international restaurants.")
        LabeledText("Hours", "Open every day; current hours are on maximoshopping.it (no reliable current hours found - check before going).")
        LabeledText("Weekends and holidays", "Open Saturday and Sunday; check the site for Christmas / New Year.")
        LabeledText("New or old", "The newest of the big Rome malls - opened in November 2020.")
        SectionHeader("Stores at Maximo")
        StoreCheck("Primark", true, "Rome's first Primark, the mall's anchor store")
        StoreCheck("OVS", true, "in the store lists")
        StoreCheck("Legami", true, "listed on the official Maximo site")
        StoreCheck("Deichmann", null, "not found in the store lists - check")
        StoreCheck("Normal", null, "not found in the store lists - check")
        StoreCheck("Zara", null, "not confirmed - check")
        StoreCheck("Media Markt (MediaWorld)", null, "not found; the electronics store here is Euronics")
        HorizontalDivider()

        BodyText(
            "Shops open and close - before a special trip, check the mall's own store directory (euroma2.it/negozi, porta-di-roma.klepierre.it, romaest.klepierre.it/negozi, maximoshopping.it)."
        )
    }
}
