package com.example.italytravel.screens

import androidx.compose.runtime.Composable

private const val WHAT = "What it is"
private const val WHEN = "When to use"
private const val TIP = "Tip"
private const val ASK = "Ask for"

/** Main -> Medical: emergencies, doctors, pharmacies and common over-the-counter medicines in Italy. */
@Composable
fun MedicalScreen(onBack: () -> Unit) {
    InfoScreen(title = "Medical", onBack = onBack) {
        BodyText(
            "General travel information, not medical advice. Always read the leaflet (foglietto illustrativo / bugiardino), " +
                "check the dose for your child's weight with the pharmacist, and call for help if you are worried."
        )

        GroupHeader("Emergency - What To Do")
        PlaceEntry(
            "Emergency numbers: 112 and 118",
            WHAT to "112 is the European emergency number - police, fire and ambulance; operators usually speak English. 118 is the direct number for an ambulance / medical emergency and also still works. Both are free, also from a mobile without credit.",
            WHEN to "Serious emergencies: difficulty breathing, chest pain, unconsciousness, seizures, serious injury, severe allergic reaction, a child who is very drowsy or hard to wake.",
            TIP to "Know your address or a nearby landmark. Save 112, 118 and 116117 in your phone before the trip."
        )
        PlaceEntry(
            "Pronto Soccorso (hospital emergency room)",
            WHAT to "The emergency department of a hospital - follow the red-and-white 'Pronto Soccorso' signs. Open 24 hours, and emergency care is given to everyone, residents or not.",
            "How it works" to "On arrival a nurse does triage and gives a priority code (colors or, in newer systems, numbers 1-5). Urgent cases go first; minor problems can wait many hours.",
            "Cost" to "Real emergencies are treated regardless. Minor (non-urgent) visits can carry a fee, and visitors from outside the EU may be billed - bring a passport and travel insurance details. " +
                "EU citizens: bring the EHIC card.",
            TIP to "For a minor problem, call 116117 or go to the guardia medica first - it is much faster than the emergency room."
        )
        PlaceEntry(
            "Children's emergency rooms in Rome",
            "Ospedale Pediatrico Bambino Gesù" to "Italy's best-known children's hospital, with a pediatric emergency room (Pronto Soccorso pediatrico) open 24h at the main site on the Gianicolo hill: Piazza di Sant'Onofrio 4, near the Vatican and Trastevere.",
            "Policlinico Umberto I" to "Big university hospital near the Sapienza University (Viale del Policlinico 155, Metro B Policlinico) with a pediatric emergency department.",
            TIP to "Any general Pronto Soccorso will also treat children - go to the nearest one in an emergency, or call 112."
        )

        GroupHeader("Need a Doctor (Not an Emergency)")
        PlaceEntry(
            "116117 - medical help line (non-urgent)",
            WHAT to "The free 24/7 number for non-urgent medical help in Lazio (Rome) and most other Italian regions. A health operator gives advice, tells you where the nearest out-of-hours doctor is, and has information for tourists.",
            WHEN to "Fever, ear ache, a rash, vomiting, a prescription you need renewed - anything that needs a doctor but not an ambulance, especially at night and on weekends.",
            TIP to "Call this first - it is the easiest way to find the right place for that day."
        )
        PlaceEntry(
            "Guardia medica (out-of-hours doctor)",
            WHAT to "The official out-of-hours GP service (continuità assistenziale): nights, weekends and holidays, when family doctors are closed. Reached through 116117.",
            "Guardia Medica Turistica" to "A doctor service especially for tourists, run by the local health authority (ASL). In Rome (ASL Roma 1) it has run at places such as Santo Spirito hospital (Lungotevere in Sassia 1, near the Vatican) and the Casa della Salute Nuovo Regina Margherita in Trastevere (Via Roma Libera 76), about 8:00-20:00. " +
                "Locations and hours change by season and year (the service was expanded for the 2025 Jubilee) - check by calling 116117. Tourist medical posts also open in summer in beach and lake towns.",
            "Cost" to "Non-residents may have to pay a fee for the visit - the amount varies by region and service; keep the receipt for your insurance."
        )
        PlaceEntry(
            "Private doctors and clinics",
            WHAT to "Private clinics (clinica / poliambulatorio / studio medico) and doctors who make hotel visits. Faster, but you pay in full.",
            TIP to "Call your travel insurance first - many insurers have an assistance number that books an English-speaking doctor and pays directly. Your hotel reception can also call a doctor."
        )

        GroupHeader("Dentist Emergencies")
        PlaceEntry(
            "Pronto Soccorso Odontoiatrico - Ospedale George Eastman",
            WHAT to "Rome's public dental hospital, with a dental emergency room (pronto soccorso odontoiatrico) for toothache, abscesses, broken teeth and dental injuries. Listed as open 24 hours, day and night - call or check before going, as hours can change.",
            "Address" to "Viale Regina Elena 287/b, next to the Policlinico Umberto I (Metro B Policlinico, or tram 3/19).",
            TIP to "Bring your passport and insurance details. Expect a wait - the most urgent cases go first."
        )
        PlaceEntry(
            "Other dental options",
            "Ospedale Israelitico (Isola Tiberina)" to "Dentist without booking for urgent cases, Monday-Friday 8:00-14:00 (2026 notice) - right in the center, on the island in the Tiber.",
            "Policlinico Tor Vergata" to "Dental emergency service Monday-Saturday 8:00-14:00 (not Sundays/holidays) - far from the center, south-east Rome.",
            "Private dentists" to "Many private dentists (dentista / studio dentistico) see urgent cases the same or next day; some offer weekend on-call service. Book through the MioDottore app/site, your hotel, or your travel insurance's assistance number. " +
                "An urgent visit typically costs roughly 80-150 EUR or more, plus any treatment - keep the receipt (fattura) for your insurance."
        )
        PlaceEntry(
            "What to do in a dental emergency",
            "Knocked-out tooth" to "Hold it by the crown (not the root), don't scrub it, keep it in milk (or in the child's/your cheek if old enough), and get to a dentist or the Eastman emergency room fast - ideally within 30-60 minutes. A knocked-out baby tooth is not put back, but a child should still be checked.",
            "Broken tooth or lost filling" to "Rinse with warm water, keep the pieces, cold compress for swelling. Pharmacies sell temporary filling kits (cemento provvisorio per otturazioni).",
            "Toothache" to "Paracetamol or ibuprofen from the pharmacy (see below) until you see a dentist; avoid very hot, cold or sweet food.",
            "Go to a hospital Pronto Soccorso or call 112" to "If the face or neck swells with fever, there is difficulty swallowing or breathing, heavy bleeding that won't stop, or a jaw/face injury after an accident.",
            "Italian words" to "mal di denti (toothache), dente rotto (broken tooth), ascesso (abscess), otturazione (filling), gengiva (gum), dentista (dentist)."
        )

        GroupHeader("Pharmacies (Farmacia)")
        PlaceEntry(
            "How Italian pharmacies work",
            WHAT to "Look for the green cross sign (often lit up and flashing). Italian pharmacists are trained to help with minor problems - describe the symptoms and they will suggest something. " +
                "Even simple medicines like paracetamol are kept behind the counter - you ask the pharmacist for them; you won't find them on the shelves of a normal supermarket.",
            "Opening hours" to "Usually about 8:30/9:00-13:00 and 16:00-19:30/20:00, Monday to Saturday; in city centers some are open all day. Closed on Sundays unless on duty.",
            "Parafarmacia" to "A parafarmacia (also inside some supermarkets and malls) has a pharmacist and sells over-the-counter medicines too, but no prescription drugs.",
            "Prescriptions" to "Antibiotics and many stronger medicines need an Italian prescription (ricetta). Bring enough of your regular medicines from home, in the original packs."
        )
        PlaceEntry(
            "Farmacia di turno (on-duty pharmacy at night and Sundays)",
            WHAT to "Pharmacies take turns staying open at night, on Sundays and on holidays. Every pharmacy posts the list of today's on-duty pharmacies (farmacie di turno) on its door or window.",
            "How to find one" to "Search 'farmacia di turno Roma' (or the town name), use an app such as 'Farmacie di Turno', or call 116117. Call before going - online lists are not always right.",
            "Night service" to "At night you may have to ring a bell and be served through a small window. A small extra fee for night service may be charged.",
            TIP to "Some pharmacies in central Rome are open 24 hours - for example near Termini station; check Google Maps for '24 ore'."
        )

        GroupHeader("Common Over-the-Counter Medicines")
        BodyText(
            "Italian brand names are different from home. Ask for the active ingredient (principio attivo) if you don't know the brand. " +
                "Children's doses go by weight - tell the pharmacist the child's age and weight in kilos."
        )
        PlaceEntry(
            "Fever and pain: paracetamol (Tachipirina)",
            WHAT to "Paracetamol (acetaminophen) - in Italy almost everybody calls it 'Tachipirina', the best-known brand; also Efferalgan and store brands. For fever and pain.",
            "For children" to "Tachipirina for babies and children: syrup (sciroppo), drops (gocce), dissolving sachets (orosolubile) and suppositories (supposte) dosed by weight. Paracetamol can be used from birth (babies under 3 months: see a doctor for any fever).",
            ASK to "'Tachipirina per bambini, sciroppo' / 'supposte da 125 / 250 mg'."
        )
        PlaceEntry(
            "Fever and pain: ibuprofen (Nurofen, Moment)",
            WHAT to "Ibuprofen - for fever, pain and inflammation. Adult brands: Moment, Nurofen, Brufen (stronger doses need a prescription).",
            "For children" to "Nurofen Febbre e Dolore for children: syrup by weight, usually from 3 months (and at least about 5-6 kg). Don't use when the child is dehydrated (vomiting / diarrhea) - ask the pharmacist.",
            TIP to "Italian pediatric guidelines recommend paracetamol or ibuprofen for children's fever and advise against alternating or combining them. Don't give aspirin (Aspirina) to children or teenagers."
        )
        PlaceEntry(
            "Sore throat",
            WHAT to "Lozenges (pastiglie) and sprays: Neo Borocillina (antiseptic lozenges), Benagol (lozenges, e.g. honey and lemon), Tantum Verde (benzydamine - spray, mouthwash or lozenges, numbs and reduces pain).",
            "For children" to "Lozenges only for children old enough to suck them safely (not for small children - choking risk); check the age on each pack. Tantum Verde has versions for children - ask.",
            ASK to "'Qualcosa per il mal di gola.'"
        )
        PlaceEntry(
            "Cough and blocked nose",
            WHAT to "Mucolytics for a chesty cough: Bisolvon (bromhexine) and Fluimucil (acetylcysteine) - syrups and sachets. For a dry cough the pharmacist may suggest a different syrup. " +
                "Blocked nose: saline sprays/washes (soluzione fisiologica) are safe for all ages.",
            "For children" to "Many cough medicines are not for children under 2-6 years - always ask. For babies, saline drops and a nasal aspirator are the usual advice.",
            ASK to "'Uno sciroppo per la tosse grassa / secca' (chesty / dry cough)."
        )
        PlaceEntry(
            "Stomach, diarrhea, allergies and small things",
            "Diarrhea" to "Oral rehydration salts (sali reidratanti) first, especially for children. Imodium (loperamide) for adults - not for small children.",
            "Allergies / insect bites" to "Antihistamine tablets and creams are available - many stronger ones need a prescription, so ask. After-bite sticks (e.g. After Bite) for mosquito bites; mosquito repellent (antizanzare) in summer.",
            "Sun and small injuries" to "Sunscreen (crema solare), plasters (cerotti), disinfectant (disinfettante), and a thermometer (termometro) are all sold in pharmacies; plasters and sunscreen also in supermarkets."
        )
        PlaceEntry(
            "Useful Italian words",
            "Fever / pain" to "febbre / dolore - 'Mio figlio / mia figlia ha la febbre' (my son / daughter has a fever).",
            "Throat / cough / ear / stomach" to "mal di gola / tosse / mal d'orecchio / mal di pancia.",
            "Child / baby / weight" to "bambino (boy), bambina (girl), neonato (baby) - 'pesa 20 chili' (weighs 20 kg).",
            "Forms" to "sciroppo (syrup), gocce (drops), supposte (suppositories), compresse (tablets), bustine (sachets), spray.",
            "Places" to "farmacia (pharmacy), ospedale (hospital), pronto soccorso (emergency room), medico (doctor), ricetta (prescription).",
            "Allergy" to "'Sono allergico / allergica a ...' (I am allergic to ...)."
        )
    }
}
