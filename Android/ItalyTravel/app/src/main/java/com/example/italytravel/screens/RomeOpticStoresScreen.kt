package com.example.italytravel.screens

import androidx.compose.runtime.Composable

private const val REGION = "Region in Rome"
private const val ADDRESS = "Address"
private const val CHAIN = "Chain or single store"
private const val ABOUT = "About"
private const val EYE_TEST = "Eye test"
private const val HOURS = "Hours"

/** Rome -> Optic Stores: how opticians work in Italy, plus chains and shops in the center and the two big malls. */
@Composable
fun RomeOpticStoresScreen(onBack: () -> Unit) {
    InfoScreen(title = "Rome - Optic Stores", onBack = onBack) {
        BodyText(
            "Opticians (ottica / ottico) are everywhere in Rome - from big chains in the shopping malls to old family shops near Via del Corso. " +
                "Lost or broken glasses on a trip are usually easy to replace, often within a day or two."
        )

        GroupHeader("How It Works")
        PlaceEntry(
            "Eye check service",
            "Is there an eye test?" to "Yes - most opticians, and all the big chains, have an optometrist (optometrista) who does an eyesight test (esame della vista) to measure your prescription for glasses or contact lenses. " +
                "At chains like Fielmann and GrandVision the test is advertised as free.",
            "What it is not" to "It is not a medical eye exam. For eye pain, red eyes, an infection, an injury or a child's eye problem you need an eye doctor (oculista / medico oculista) - privately (roughly 80-150 EUR) or the hospital emergency room for urgent cases (see Main -> Medical).",
            "Bring your prescription" to "If you have your prescription from home (a photo on your phone is fine), Italian opticians can make glasses from it, and measure the distance between your pupils (PD) on the spot."
        )
        PlaceEntry(
            "Do I need to book?",
            "Eye test" to "Booking is recommended - online on the chain's website, by phone or in the shop - so you don't wait. Fielmann says you can come with or without an appointment; if the optometrist is free you can often be tested right away.",
            "Just buying / repairs" to "No booking needed to choose frames, buy contact lenses or have small repairs done (screws, nose pads) - small repairs are often free or very cheap.",
            "Tip" to "Weekday mornings are quietest; mall stores are busy on weekends."
        )
        PlaceEntry(
            "How long until the glasses are ready?",
            "Simple glasses (reading or distance)" to "Single-vision lenses in a common strength are often kept in stock: big stores can cut and fit them the same day, sometimes within about an hour.",
            "Special lenses" to "Strong or astigmatic prescriptions, thin/high-index or tinted lenses, and progressives (multifocal) are ordered from a lab - usually about 3-7 working days.",
            "Tip" to "Tell the shop the date you leave Rome - they will tell you honestly whether it can be done in time."
        )
        PlaceEntry(
            "Ready-made reading glasses",
            ABOUT to "If you only need simple reading glasses (occhiali da lettura / premontati, for close-up), you can buy ready-made ones for about 10-30 EUR in pharmacies, supermarkets, Flying Tiger and some tobacco shops. Fine as a backup for a lost pair.",
            "Not for" to "Distance glasses, astigmatism, or different strengths in each eye - those need made-to-measure lenses."
        )
        PlaceEntry(
            "Opening hours",
            "City center" to "Usually about 9:30/10:00-19:30 Monday to Saturday. Some small shops close for lunch (about 13:00-15:30) and on Monday morning; many are closed on Sunday.",
            "Shopping malls" to "Porta di Roma and Euroma2: every day, about 10:00-21:00/22:00, including Sundays.",
            "Tip" to "Check Google Maps or the chain's store locator before going."
        )
        PlaceEntry(
            "Price range",
            "Cheapest" to "Chain frames with basic single-vision lenses from about 50-100 EUR (Fielmann is known for low prices and a basic range of frames at no extra cost with lenses).",
            "Typical" to "About 100-400 EUR with branded frames and better lenses (thin, anti-reflective, blue-light).",
            "Progressives" to "From about 200-300 EUR up to 600 EUR and more.",
            "Contact lenses" to "Daily and monthly lenses and solution are easy to buy in any optician; bring your lens brand and strength.",
            "Tip" to "Keep the receipt (scontrino / fattura) - some travel and health insurances refund replacement glasses."
        )
        PlaceEntry(
            "Useful Italian words",
            "Words" to "occhiali da vista (prescription glasses), esame della vista (eye test), da vicino / da lontano (for near / far), lenti progressive (progressive lenses), montatura (frame), lenti a contatto (contact lenses), " +
                "si sono rotti i miei occhiali (my glasses broke), quando sono pronti? (when will they be ready?)."
        )

        GroupHeader("Opticians")
        PlaceEntry(
            "Vision Optika",
            REGION to "Centro Storico - between Via del Corso and Piazza San Silvestro (near the Trevi Fountain / Spanish Steps area).",
            ADDRESS to "Via del Gambero 11.",
            CHAIN to "A single Roman independent optician (company registered in 1978) - not part of a national chain.",
            ABOUT to "A large, long-established central shop with frames, sunglasses and contact lenses; convenient if you are staying in the center. Ask in the shop about the eye test and how fast they can make lenses.",
            HOURS to "City-center shop hours - check before going."
        )
        PlaceEntry(
            "Salmoiraghi & Viganò",
            REGION to "Centro Storico (Via del Corso, near Piazza San Lorenzo in Lucina), plus Porta di Roma and Euroma2.",
            ADDRESS to "Via del Corso 407-409 (an older list also shows Piazza di San Lorenzo in Lucina 39 - check); Porta di Roma, Via Alberto Lionello 201; Euroma2 (listed in directories - check the store locator).",
            CHAIN to "Chain - Italy's biggest optical chain, founded in Milan in the 19th century, today part of EssilorLuxottica (the Ray-Ban/Luxottica group).",
            EYE_TEST to "Yes - free eyesight test by an optometrist; book on the website or in the shop.",
            ABOUT to "Mid-range to premium: many designer frames, Ray-Ban, Oakley, plus their own cheaper lines and kids' frames (Junior offers at Porta di Roma).",
            HOURS to "Via del Corso: city-center hours. Porta di Roma: about 10:00-22:00 every day (sources differ for weekends)."
        )
        PlaceEntry(
            "GrandVision (GrandVision by Avanzi)",
            REGION to "Malls and neighborhoods outside the historic center: Porta di Roma, Euroma2, La Romanina, Via di Boccea (Metro A Cornelia) and others.",
            ADDRESS to "Porta di Roma, Via Alberto Lionello 201; Euroma2, Viale dell'Oceano Pacifico 83.",
            CHAIN to "Chain - an international optical chain (from the Netherlands), part of EssilorLuxottica since 2021. In Italy the stores are called 'GrandVision by Avanzi' (and 'by Optissimo').",
            EYE_TEST to "Yes - free eye test, contact lens fitting and frame advice; book online on the GrandVision website.",
            ABOUT to "Good value, frequent offers (e.g. second pair deals). No store confirmed in the historic center - go to a mall.",
            HOURS to "Mall hours, every day."
        )
        PlaceEntry(
            "VisionOttica",
            REGION to "Roma Termini station, Porta di Roma, La Romanina, Centocelle and other neighborhoods.",
            ADDRESS to "Termini station (Piazza dei Cinquecento side); Porta di Roma, Via Alberto Lionello; La Romanina, Via Enrico Ferri 8.",
            CHAIN to "A national network - independent opticians working under one shared brand (franchise-style), so each shop is run by its own owner.",
            EYE_TEST to "Most shops offer an eyesight test - ask or book with the specific shop.",
            ABOUT to "The Termini shop is handy if you arrive or leave by train. No branch found in the Via del Corso / Pantheon area.",
            HOURS to "Varies by shop; Termini and malls are open every day."
        )
        PlaceEntry(
            "Fielmann",
            REGION to "Prati (near the Vatican), Porta di Roma, Euroma2, Trieste (Viale Libia), Marconi.",
            ADDRESS to "Via Cola di Rienzo 123 (Prati); Porta di Roma, Via Alberto Lionello 201; Euroma2, Viale dell'Oceano Pacifico 83; Viale Libia 13; Viale Marconi 130.",
            CHAIN to "Chain - a German family-owned company, Europe's big low-price optician, with 45+ stores in Italy.",
            EYE_TEST to "Yes - free eye test; the Porta di Roma store says you can come with or without an appointment.",
            ABOUT to "Known for low prices, a basic range of frames at no extra cost with lenses. Not on Via del Corso - the nearest central branch is Via Cola di Rienzo.",
            HOURS to "Euroma2 10:00-21:00 every day; city stores Monday-Saturday."
        )
        PlaceEntry(
            "Ottica Spiezia",
            REGION to "Centro Storico - Via del Babuino, between Piazza del Popolo and Piazza di Spagna (a short walk from Via del Corso).",
            ADDRESS to "Via del Babuino 199.",
            CHAIN to "Single store - an official Rome 'bottega storica' (historic shop), family-run.",
            ABOUT to "A historic optician with personal, careful service - reportedly even Pope Francis had his glasses made here. Higher prices; good for quality frames and repairs.",
            HOURS to "City-center hours, closed Sunday - check before going."
        )
        PlaceEntry(
            "Ottica Capaldo (Centri Capaldo)",
            REGION to "Centro Storico - Via della Scrofa (between the Pantheon and Piazza Navona) and Via del Corso.",
            ADDRESS to "Via della Scrofa (sources give no. 54/55 and no. 71/72 - check) and Via del Corso 501 (near Piazza del Popolo).",
            CHAIN to "A small Roman chain with a few shops.",
            ABOUT to "Long-established central optician near the Pantheon - convenient if you stay in the Pantheon / Navona area. Ask about eye tests and lens times.",
            HOURS to "City-center hours - check before going."
        )
        PlaceEntry(
            "Ottica Margutta",
            REGION to "Centro Storico - right by the Pantheon.",
            ADDRESS to "Via del Pantheon 60 (directory listing - check before going).",
            CHAIN to "Single store (as far as we could find).",
            ABOUT to "The closest optician to the Pantheon itself - handy for a quick repair or sunglasses."
        )

        GroupHeader("Opticians in the Shopping Malls")
        SectionHeader("Porta di Roma")
        StoreCheck("Salmoiraghi & Viganò", true, "mall store list")
        StoreCheck("GrandVision by Avanzi", true, "mall store list")
        StoreCheck("GrandVision by Optissimo", true, "mall store list")
        StoreCheck("Fielmann", true, "mall store list + Fielmann site")
        StoreCheck("Solaris", true, "sunglasses only")
        StoreCheck("VisionOttica", true, "VisionOttica store locator")
        SectionHeader("Euroma2")
        StoreCheck("Fielmann", true, "Euroma2 store list, 10:00-21:00")
        StoreCheck("GrandVision by Avanzi", true, "Euroma2 store list")
        StoreCheck("LAMA Optical", true, "Euroma2 store list")
        StoreCheck("Salmoiraghi & Viganò", null, "listed in directories, not confirmed on the mall's list")
        BodyText("See Rome -> Shopping Centers for how to get to both malls.")

        GroupHeader("Our Recommendation")
        BodyText(
            "Quick and cheap simple glasses: Fielmann or GrandVision in Porta di Roma or Euroma2 (free test, long opening hours, stock lenses often ready the same day). " +
                "Central and convenient: Salmoiraghi & Viganò on Via del Corso, Vision Optika (Via del Gambero) or Capaldo near the Pantheon. " +
                "Personal service in a historic shop: Ottica Spiezia on Via del Babuino."
        )
    }
}
