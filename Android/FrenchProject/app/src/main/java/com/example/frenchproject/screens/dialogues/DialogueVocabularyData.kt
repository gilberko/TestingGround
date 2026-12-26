package com.example.frenchproject.screens.dialogues

// Line format: see parseDialogueVocabulary. N noun, D adverb, A adjective, C conjunction, P preposition, V verb.

internal val directionsVocabulary = parseDialogueVocabulary("""
N|le monsieur (m)|sir, gentleman|monsieur
N|le stade (m)|stadium|stade
N|le métro (m)|metro, subway|métro
N|l'heure (f)|hour|heure
N|la route (f)|route, way|route
N|la rue (f)|street|rue
N|le feu rouge (m)|red light, traffic light|feu rouge
N|l'avenue (f)|avenue|avenue
N|le bout (m)|end|bout
N|la ligne (f)|line|ligne
N|la direction (f)|direction|direction
N|le nord (m)|north|nord
N|la station (f)|station|station
N|la minute (f)|minute|minutes
N|le ticket (m)|ticket|ticket
N|le guichet (m)|ticket counter|guichet
N|le carnet (m)|book of tickets|carnet
N|la carte (f)|card|carte
N|l'euro (m)|euro|euros
N|l'application (f)|app|application
N|le téléphone (m)|phone|téléphone
N|le prix (m)|price|prix
N|la fois (f)|time, occasion|mille fois: "a thousand times"
N|la chance (f)|luck|chance
N|le match (m)|match, game|match
D|bien sûr|of course|Bien sûr
D|à pied|on foot|à pied
D|loin|far|loin
D|presque|almost|presque
D|quand même|still, all the same|quand même
D|tout droit|straight ahead|tout droit
D|à gauche|to the left|à gauche
D|à droite|to the right|à droite
D|plus|more|plus rapide: faster
D|oui|yes|Oui
D|beaucoup|much, a lot|beaucoup
D|là|there|de là: from there
D|où|where|Où
D|est-ce que|makes a question|est-ce que
D|aussi|also|aussi
D|combien|how much|combien
D|bien|well|profitez bien: enjoy it fully
A|rouge|red|rouge
A|grand / grande|big, main|grande
A|rapide|fast|rapide
A|chaque|each, every|chaque
A|rechargeable|rechargeable|rechargeable
A|simple|single (ticket)|simple
A|même|same|même prix
A|pratique|convenient|pratique
A|super|great|Super
A|bon / bonne|good|Bonne
C|ou|or|ou
C|si|if|Si
C|et|and|et
C|comme|like, such as|comme
C|mais|but|mais
P|à|to, at, away|à deux minutes: two minutes away
P|au (à + le)|at the, to the|au
P|du (de + le)|of the (not translated here)|profitez bien du match: enjoy the match
P|voilà|here is, there is|voilà
P|dans|in, along|dans
P|jusqu'à|up to, as far as|jusqu'à
P|en|by|en métro: by metro
P|de|of, from|de
P|pour|for, in order to|pour
P|avec|with|avec
V|excuser|to excuse|Excusez: imperative
V|pouvoir|to be able to, can|Pourriez: conditional; pouvez, peux: present
V|aider|to help|aider: infinitive
V|chercher|to look for|cherche: present
V|aller|to go|aller: infinitive; allez: imperative
V|prendre|to take|prendre: infinitive; Prenez: imperative
V|être|to be|est: present
V|vouloir|to want|voulez: present
V|tourner|to turn|tournez: imperative
V|continuer|to continue|continuez: imperative
V|descendre|to get off, to go down|Descendez: imperative
V|acheter|to buy|acheter: infinitive
V|avoir|to have|Il y a: there is, there are (present)
V|utiliser|to use|utiliser: infinitive; utilisez: imperative
V|coûter|to cost|coûte: present
V|payer|to pay|payer: infinitive
V|profiter de|to enjoy, to make the most of|profitez: imperative
""")

internal val airportVocabulary = parseDialogueVocabulary("""
N|la porte (f)|gate|porte
N|le chemin (m)|way, path|chemin
N|le terminal (m)|terminal|terminal
N|l'escalator (m)|escalator|escalator
N|l'étage (m)|floor, storey|étage
N|le panneau (m)|sign|panneaux: plural
N|la minute (f)|minute|minutes
N|la zone (f)|area|zone
N|le café (m)|café|café
N|le couloir (m)|corridor|couloir
N|la boulangerie (f)|bakery|boulangerie
N|le restaurant (m)|restaurant|restaurant
N|le vol (m)|flight|vol
N|l'heure (f)|hour|heures
N|le temps (m)|time|temps
N|la continuation (f)|continuation|Bonne continuation: a parting wish, "all the best"
N|le voyage (m)|trip, journey|voyage
D|bien sûr|of course|Bien sûr
D|là-bas|over there|là-bas
D|puis|then|puis
D|loin|far|loin
D|environ|about, approximately|environ
D|à pied|on foot|à pied
D|pas (ne … pas)|not|pas
D|est-ce que|makes a question|Est-ce qu
D|oui|yes|Oui
D|juste|just|juste
D|un peu|a little|Un peu
D|plus|more|plus loin: further
D|aussi|also|aussi
D|largement|plenty, easily|Largement
D|beaucoup|a lot, very much|beaucoup
A|premier / première|first|premier
A|bon / bonne|good|bon; Bonne
C|et|and|et
P|dans|in|dans
P|jusqu'à|up to, as far as|jusqu'au: jusqu'à + le
P|à|to, at|à
P|avant|before|avant
V|excuser|to excuse|Excusez: imperative
V|chercher|to look for|cherche: present
V|pouvoir|to be able to, can|Pouvez, pouvez: present
V|indiquer|to show, to point out|indiquer: infinitive
V|être|to be|êtes, est: present
V|prendre|to take|Prenez: imperative
V|suivre|to follow|suivez: imperative
V|rater|to miss|rater: infinitive
V|avoir|to have|il y a: there is, there are (present); ai: present
V|manger|to eat|manger: infinitive
V|trouver|to find|trouverez: future
V|partir|to leave|part: present
""")

internal val garageVocabulary = parseDialogueVocabulary("""
N|la voiture (f)|car|voiture
N|l'hybride (f)|hybrid (car)|hybride
N|la révision (f)|check-up, service|révision
N|la climatisation (f)|air conditioning|climatisation
N|la clim (f)|AC (short for climatisation)|clim
N|le froid (m)|cold, cold air|froid
N|le côté (m)|side|côté
N|l'air (m)|air|air
N|la température (f)|temperature|température
N|l'électricien (m)|electrician|électricien
N|l'heure (f)|hour|heure
N|le gaz (m)|gas|gaz
N|le circuit (m)|circuit|circuit
N|le problème (m)|problem|problème
N|l'ampoule (f)|light bulb|ampoule
N|l'arrière (m)|back, rear|arrière
N|le souci (m)|worry, problem|souci
N|le nécessaire (m)|what is needed|nécessaire
N|la chose (f)|thing|chose
N|le pneu (m)|tire|pneu
N|l'usure (f)|wear|usure
N|l'adhérence (f)|grip|adhérence
N|le freinage (m)|braking|freinage
N|l'après-midi (m)|afternoon|après-midi
D|bien sûr|of course|Bien sûr
D|seulement|only|seulement
D|oui|yes|Oui
D|en fait|actually, in fact|en fait
D|ne … que|only|ne souffle du froid que: only blows cold air
D|d'accord|okay, agreed|D'accord
D|ne … plus|no longer|ne refroidit plus: no longer cools
D|correctement|properly|correctement
D|aussi|also|aussi
D|pas (ne … pas)|not|Pas
D|bien|quite, really|bien usé: quite worn
D|ensemble|together|ensemble
D|pourquoi|why|Pourquoi
D|juste|just, only|juste
D|plus|more|plus sûr: safer
D|surtout|especially|surtout
A|autre|other|autre
A|général / générale|general|générale
A|seul / seule|single, only|seul
A|ambiant / ambiante|ambient|à température ambiante: at room temperature
A|réfrigérant / réfrigérante|refrigerant, cooling|réfrigérant
A|grillé / grillée|burnt out|grillée
A|dernier / dernière|last|dernière
A|avant|front|pneu avant: front tire (avant does not change)
A|droit / droite|right|droit
A|usé / usée|worn|usé
A|abîmé / abîmée|damaged|abîmé
A|homogène|even, uniform|homogène
A|bon / bonne|good|bonne
A|sûr / sûre|safe|plus sûr
A|parfait / parfaite|perfect|Parfait
A|prêt / prête|ready|prêt
C|ou|or|ou
C|que|that|qu'une: que before a vowel
C|et|and|et
P|de|of, on, from|De; d'un: de before a vowel
P|des (de + les)|on the, of the|des deux côtés: on both sides
P|à|at|à
P|avec|with|avec
P|voilà|there we go, there is|Voilà
P|dans|in|dans
P|pour|for, in order to|pour
P|sans|without|sans
V|aimer|to like|aimerais: conditional, would like
V|faire|to do; to have something done|faire: infinitive; faites: imperative
V|réviser|to check, to service|réviser: infinitive
V|être|to be|est: present; sera: future
V|signaler|to report|signaler: infinitive
V|souffler|to blow|souffle: present
V|aller|to go|va: present, on va vérifier = we will check
V|vérifier|to check|vérifier: infinitive
V|laisser|to leave|Laissez: imperative
V|regarder|to look at|ai regardé: passé composé
V|manquer|to be missing|Il manque: present, there is not enough
V|refroidir|to cool|refroidit: present
V|pouvoir|to be able to, can|pouvez: present
V|recharger|to refill, to recharge|recharger: infinitive
V|remarquer|to notice|a aussi remarqué: passé composé
V|falloir|to be necessary|faudra: future
V|remplacer|to replace|remplacer: infinitive
V|recommander|to recommend|recommande: present
V|changer|to change|changer: infinitive
V|garder|to keep|garder: infinitive
""")

internal val restaurantVocabulary = parseDialogueVocabulary("""
N|la table (f)|table|table
N|messieurs-dames (pl)|ladies and gentlemen|messieurs-dames
N|le menu (m)|menu|menu
N|la question (f)|question|questions
N|le plat (m)|dish|plats
N|le gluten (m)|gluten|gluten
N|la maladie (f)|disease, illness|maladie
N|le poulet (m)|chicken|poulet
N|l'herbe (f)|herb|herbes
N|la salade (f)|salad|salade
N|le lactose (m)|lactose|lactose
N|le problème (m)|problem|problème
N|le bœuf (m)|beef|bœuf
N|le saumon (m)|salmon|saumon
N|le légume (m)|vegetable|légumes
N|le produit (m)|product|produits
N|la boisson (f)|drink|boisson
N|la carafe (f)|carafe, jug|carafe
N|l'eau (f)|water|eau
N|la bouteille (f)|bottle|bouteille
N|le vin (m)|wine|vin
N|le verre (m)|glass|verre
N|l'ami (m)|friend|amis
N|le choix (m)|choice|choix
N|le moment (m)|moment|moment
N|l'appétit (m)|appetite|Bon appétit: enjoy your meal
D|si|so|si longtemps
D|longtemps|a long time|longtemps
D|comment|how|Comment
D|très|very|très
D|bien|well|bien
D|oui|yes|Oui
D|bien sûr|of course|Bien sûr
D|naturellement|naturally|naturellement
D|autant que possible|as much as possible|autant que possible
D|pas (ne … pas)|not|pas
D|pourquoi|why|pourquoi pas: why not
A|super|great|Super
A|cœliaque|celiac|cœliaque
A|rôti / rôtie|roasted|rôti
A|niçois / niçoise|from Nice|niçoise
A|bourguignon / bourguignonne|from Burgundy|bourguignon
A|grillé / grillée|grilled|grillé
A|laitier / laitière|dairy|laitiers: plural
A|parfait / parfaite|perfect|Parfait
A|rouge|red|rouge
A|vieux / vieille|old|vieux
A|excellent / excellente|excellent|Excellent
A|bon / bonne|good|Bon
C|et|and|Et
C|comme|as, for|comme
P|pour|for|pour
P|voici|here is|Voici
P|sans|without|sans
P|aux (à + les)|with|aux
P|de|of|de; d'eau: de before a vowel
P|entre|between|entre
P|dans|in|dans
V|faire|to do, to make|Ça fait: present, it has been
V|aller|to go; to be (health)|vas, vais: present; Allons: imperative
V|réserver|to reserve, to book|ai réservé: passé composé
V|avoir|to have|avez, ai: present; Y a-t-il: are there (present)
V|recommander|to recommend|recommande: present
V|être|to be|sont: present
V|préférer|to prefer|préfère: present
V|éviter|to avoid|éviter: infinitive
V|contenir|to contain|contiennent: present
V|plaire|to please|s'il vous plaît: please (present)
V|revenir|to come back|reviens: present
""")

internal val coffeeVocabulary = parseDialogueVocabulary("""
N|le café (m)|coffee; café|café
N|la spécialité (f)|specialty|spécialité
N|la différence (f)|difference|différence
N|le grain (m)|bean (of coffee)|grains
N|l'origine (f)|origin|origine
N|la note (f)|note (of flavour)|notes
N|la noisette (f)|hazelnut|noisette
N|l'extraction (f)|extraction, brewing|extraction
N|l'espresso (m)|espresso|espresso
N|le mélange (m)|blend|mélange
N|le robusta (m)|robusta|robusta
N|l'arabica (m)|arabica|arabica
N|la torréfaction (f)|roast|torréfaction
N|le matcha (m)|matcha|matcha
N|le matcha latte (m)|matcha latte|matcha latte
N|le lait (m)|milk|lait
N|la vache (f)|cow|vache
N|l'avoine (f)|oat|avoine
N|l'amande (f)|almond|amande
N|le flat white (m)|flat white|flat white
N|le cortado (m)|cortado|cortado
N|la quantité (f)|quantity, amount|quantité
N|le cappuccino (m)|cappuccino|cappuccino
N|la mousse (f)|foam|mousse
N|le cas (m)|case|cas
N|la boisson (f)|drink|boissons
N|le gobelet (m)|(disposable) cup|gobelets
N|le souci (m)|worry, problem|souci
N|la minute (f)|minute|minutes
D|ne … jamais|never|jamais
D|ici|here|ici
D|avant|before|avant
D|oui|yes|Oui
D|exactement|exactly|exactement
D|aussi|also|aussi
D|plus|more|plus
D|souvent|often|souvent
D|très|very|très
D|bien sûr|of course|bien sûr
D|sur place|on the premises, "eating in"|sur place
D|quand même|still, all the same|quand même
D|pas (ne … pas)|not, no|pas de souci: no problem
A|spécialisé / spécialisée|specialized|spécialisé
A|classique|classic|classique
A|unique|single, unique|unique
A|fruité / fruitée|fruity|fruitées
A|floral / florale|floral|florales
A|lent / lente|slow|lente
A|foncé / foncée|dark|foncée
A|intense|intense|intense
A|fort / forte|strong|fort
A|intéressant / intéressante|interesting|intéressant
A|cérémoniel / cérémonielle|ceremonial|cérémoniel
A|japonais / japonaise|Japanese|japonais
A|double|double|double
A|soyeux / soyeuse|silky|soyeux
A|concentré / concentrée|concentrated|concentré
A|onctueux / onctueuse|creamy, smooth|onctueux
A|même|same|même quantité
A|chaud / chaude|hot, warm|chaud
A|super|great|Super
A|prêt / prête|ready|prêt
C|mais|but|mais
C|et|and|et
C|comme|like; as, for|comme
C|ou|or|ou
P|de|of|de; d'origine, d'arabica, d'avoine, d'amande: de before a vowel
P|avec|with|avec
P|en|by, as|en
P|au (à + le)|with|cafés au lait: coffees with milk
P|dans|in|dans
P|à|to|à emporter: to take away
V|venir|to come|suis jamais venu: passé composé
V|sembler|to seem|semblez: present
V|être|to be|être: infinitive; est, sont: present; sera: future
V|proposer|to offer|proposons: present
V|préparer|to prepare|prépare: present
V|faire|to make, to do|faites: present
V|utiliser|to use|utilisons: present
V|pouvoir|to be able to, can|pouvez: present; pourriez: conditional
V|prendre|to take, to have|prendre: infinitive
V|avoir|to have|avez, avons: present
V|aller|to go|vais, va: present, + infinitive = going to
V|manger|to eat|mangez: present
V|s'installer|to sit down, to settle|s'installer: infinitive
V|mettre|to put|mettre: infinitive
V|emporter|to take away|emporter: infinitive
""")

internal val schoolVocabulary = parseDialogueVocabulary("""
N|l'école (f)|school|école
N|le papa (m)|dad|papa
N|les maths (f pl)|maths|maths
N|l'addition (f)|addition|additions
N|la maîtresse (f)|(primary school) teacher|maîtresse
N|la matière (f)|school subject|matières
N|le français (m)|French|français
N|le dessin (m)|drawing|dessin
N|la gym (f)|PE, gym|gym
N|la récréation (f)|break, recess|récréation
N|la marelle (f)|hopscotch|marelle
N|le goûter (m)|(afternoon) snack|goûters
N|la cantine (f)|school cafeteria|cantine
N|le poulet (m)|chicken|poulet
N|la frite (f)|chip, French fry|frites
N|la chance (f)|luck|La chance: lucky you!
N|la chose (f)|thing|autre chose: something else
N|la sortie (f)|outing, trip|sortie scolaire: school trip
N|la semaine (f)|week|semaine
N|le musée (m)|museum|musée
N|la science (f)|science|sciences
N|le dinosaure (m)|dinosaur|dinosaures
N|l'expérience (f)|experiment|expériences
N|le besoin (m)|need|as besoin d'une: avoir besoin de = to need
N|l'autorisation (f)|permission (slip)|autorisation
N|le papier (m)|paper|papier
N|le cartable (m)|school bag|cartable
N|le soir (m)|evening|ce soir: tonight
D|alors|so, then|Alors
D|comment|how|comment
D|aujourd'hui|today|aujourd'hui
D|d'abord|first|D'abord
D|bien|well|bien; trop bien: really great (informal)
D|oui|yes|Oui
D|très|very|très
D|trop|too; so (informal)|trop
D|après|afterwards, then|après
D|vraiment|really|Vraiment
D|où|where|où
D|est-ce que|makes a question|Est-ce que
D|bien sûr|of course|Bien sûr
A|super|great|Super
A|bon / bonne|good|bonne; bon
A|fier / fière|proud|fier
A|autre|other|autres
A|scolaire|school|scolaire
A|prochain / prochaine|next|prochaine
A|scientifique|scientific|scientifiques
A|signé / signée|signed|signée
A|content / contente|happy, pleased|contente
C|et|and|Et
C|que|that|que; qu'on: que before a vowel
C|comme|as|comme
P|en|in, at|en maths: at maths
P|de|of|de
P|pendant|during|pendant
P|à|at, to|à
P|avec|with|avec
P|au (à + le)|to the|Au
P|des (de + les)|of the|des sciences
P|dans|in|dans
V|se passer|to go, to happen|s'est passée: passé composé
V|avoir|to have|a eu, avez eu: passé composé; as, ai: present; avoir: infinitive
V|être|to be|était: imperfect; suis, es, est: present
V|comprendre|to understand|as bien compris: passé composé
V|dire|to say|dit: present; a dit: passé composé
V|adorer|to love|adore: present
V|faire|to do|as fait: passé composé
V|jouer|to play|ai joué: passé composé
V|manger|to eat|a mangé: passé composé; mange: present
V|raconter|to tell|raconter: infinitive
V|aller|to go|va: present, + infinitive = going to; allez: present; aller: infinitive
V|voir|to see|voir: infinitive
V|pouvoir|to be able to, can|peux: present
V|signer|to sign|signer: infinitive
V|plaire|to please|s'il te plaît: please (present)
""")

internal val jobVocabulary = parseDialogueVocabulary("""
N|le monsieur (m)|Mr., gentleman|Monsieur
N|la madame (f)|Mrs., madam|Madame
N|le / la responsable (m/f)|manager, person in charge|responsable
N|les ressources humaines (f pl)|human resources|ressources humaines
N|l'expérience (f)|experience|expérience
N|le développement (m)|development|développement
N|l'an (m)|year|ans
N|le système (m)|system|systèmes
N|le niveau (m)|level|niveau
N|le driver (m)|driver (software)|drivers
N|le module (m)|module|modules
N|le kernel (m)|kernel|kernel
N|l'application (f)|application|applications
N|le réseau (m)|network|réseau
N|le projet (m)|project|projet
N|le VPN (m)|VPN|VPN
N|l'interface (f)|interface|interface
N|le tunnel (m)|tunnel|tunnel
N|le chiffrement (m)|encryption|chiffrement
N|le trafic (m)|traffic|trafic
N|le paquet (m)|packet|paquets
N|la question (f)|question|questions
N|l'équipe (f)|team|équipe
N|le développeur (m)|developer|développeurs
N|la méthode (f)|method|méthode
N|le sprint (m)|sprint|sprints
N|la semaine (f)|week|semaines
N|la plateforme (f)|platform|plateforme
N|la communication (f)|communication|communication
N|l'entreprise (f)|company, business|entreprises
N|le défi (m)|challenge|défis
N|l'air (m)|look, appearance|a l'air: avoir l'air = to seem
N|l'information (f)|information|informations
N|le jour (m)|day|jours
D|bien sûr|of course|Bien sûr
D|principalement|mainly|principalement
D|récemment|recently|récemment
D|oui|yes|Oui
D|très|very|Très
D|combien|how many|Combien
D|en ce moment|at the moment, right now|en ce moment
D|beaucoup|many, a lot|beaucoup
D|vraiment|really|vraiment
A|embarqué / embarquée|embedded|embarqués
A|bas / basse|low|bas
A|intéressant / intéressante|interesting|Intéressant
A|impressionnant / impressionnante|impressive|impressionnant
A|spécialisé / spécialisée|specialized|spécialisés
A|agile|agile|agile
A|principal / principale|main|principaux: masculine plural
A|sécurisé / sécurisée|secure|sécurisée
A|technique|technical|techniques
A|passionnant / passionnante|exciting, fascinating|passionnant
A|prochain / prochaine|next, coming|prochains
C|et|and|et
P|des (de + les)|of the|des ressources
P|de|of, about, for|de; d'expérience: de before a vowel
P|en|in|en
P|dans|in|dans
P|sous|under, on|sous Linux: on Linux
P|sur|on|sur
P|pour|for, in order to|pour
P|avec|with|avec
P|à|to|à
V|s'asseoir|to sit down|Asseyez-vous: imperative
V|prier|to beg, to pray|je vous en prie: please (present)
V|être|to be|suis, sont: present
V|recevoir|to receive, to see (a visitor)|recevoir: infinitive
V|pouvoir|to be able to, can|Pouvez: present
V|parler|to talk, to speak|parler: infinitive
V|avoir|to have|ai, avez, avons, a: present
V|décrire|to describe|décrire: infinitive
V|travailler|to work|avez travaillé: passé composé; travaillent, travaillons, travaille: present
V|développer|to develop|ai développé: passé composé; développons: present
V|utiliser|to use|ai utilisé: passé composé
V|créer|to create|créer: infinitive
V|implémenter|to implement|ai implémenté: passé composé
V|encapsuler|to encapsulate|était encapsulé: imperfect passive
V|contacter|to contact|contacterons: future
""")

internal val vacationVocabulary = parseDialogueVocabulary("""
N|le voyage (m)|trip, journey|voyage
N|le temps (m)|time|combien de temps: how long
N|l'itinéraire (m)|itinerary|itinéraire
N|le jour (m)|day|jours
N|l'attraction (f)|attraction|attraction
N|l'idée (f)|idea|idée
N|l'enfant (m/f)|child|enfants
N|l'excursion (f)|excursion, trip|excursion
N|la journée (f)|day (its whole length)|journée
N|la région (f)|region, area|région
N|le cerf (m)|deer|cerfs
N|le parc (m)|park|parc
N|le mont (m)|mount|mont
N|la chose (f)|thing|choses
N|le billet (m)|ticket|billets
N|l'avion (m)|plane|avion
N|le prix (m)|price|prix
N|la semaine (f)|week|semaine
N|l'hôtel (m)|hotel|hôtels
N|la ville (f)|city, town|ville
N|le train (m)|train|train
N|la voiture (f)|car|voiture
N|l'endroit (m)|place|endroits
N|les transports en commun (m pl)|public transport|transports en commun
N|le reste (m)|rest|reste
D|combien|how much, how many|combien
D|au total|in total|au total
D|ensuite|then, next|Ensuite
D|aussi|also|aussi
D|oui|yes|Oui
D|absolument|absolutely, really|absolument
D|d'accord|okay, agreed|D'accord
D|tellement|so much, so many|tellement
D|là-bas|over there|là-bas
D|bientôt|soon|bientôt
D|vite|fast, quickly|vite
D|non|no|non: right?
D|puis|then|puis
D|à l'avance|in advance|à l'avance
D|par contre|on the other hand|Par contre
D|moins|less|moins
D|exactement|exactly|Exactement
D|juste|just, only|juste
A|principal / principale|main|principale
A|bon / bonne|good|Bonne
A|parfait / parfaite|perfect|Parfait
A|chaque|each, every|chaque
A|pratique|convenient|pratiques
C|et|and|Et
C|comme|as|comme
C|pendant que|while|pendant qu'on: que before a vowel
C|que|that|qu'on: que before a vowel
P|au (à + le)|to, to the|au
P|à|to, in|à
P|par|with, in|commence par: start with; termine par: finish in
P|avec|with|avec
P|après|after|après
P|de|of, from|de; d'avion, d'Osaka: de before a vowel
P|du (de + le)|of the|du voyage
P|dans|in|dans
P|pour|for, in order to|pour
P|jusqu'à|as far as, to|jusqu'à
P|en|by|en transports
V|devoir|to have to, should|devrait: conditional
V|commencer|to start|commencer: infinitive; commence: present
V|planifier|to plan|planifier: infinitive
V|partir|to leave, to go away|part: present
V|penser|to think|ai pensé: passé composé; pense: present
V|aller|to go|vont: present, + infinitive = going to; aller: infinitive
V|adorer|to love|adorer: infinitive
V|pouvoir|to be able to, can|pourrait: conditional
V|faire|to do, to make|faire: infinitive
V|être|to be|est, sont: present
V|voir|to see|voir: infinitive
V|vouloir|to want|voulais: imperfect
V|passer|to spend (time)|passer: infinitive
V|ajouter|to add|ajoute: present
V|terminer|to finish|termine: present
V|finir|to finish, to end|finir: infinitive
V|avoir|to have|il y a: there is, there are (present)
V|falloir|to be necessary|faut: present; faudra: future
V|acheter|to buy|achète: subjunctive after il faut que
V|augmenter|to go up, to increase|augmentent: present
V|s'occuper de|to take care of|m'en occupe: present
V|réserver|to book, to reserve|réserver: infinitive; réservera: future
V|louer|to rent|louer: infinitive
V|garder|to keep|garde: present
""")

internal val introVocabulary = parseDialogueVocabulary("""
N|l'anglais (m)|English (language)|anglais
N|le français (m)|French (language)|français
N|le / la touriste (m/f)|tourist|touriste
N|la professeure (f)|teacher (woman)|professeure
N|le lycée (m)|high school|lycée
N|la banque (f)|bank|banque
N|le bureau (m)|office|bureau
N|la rue (f)|street|rue
N|la coïncidence (f)|coincidence|coïncidence
N|le quartier (m)|neighbourhood|quartier
N|la journée (f)|day|journée
D|où|where|D'où: from where
D|ici|here|ici
D|oui|yes|Oui
D|est-ce que|makes a question|Est-ce que
D|un peu|a little|Un peu
D|très|very|très
D|bien|well|bien
D|d'ailleurs|by the way|d'ailleurs
D|non|no|Non
D|juste|just|juste
D|là|there|là
D|aussi|too, also|aussi
A|enchanté / enchantée|delighted, "nice to meet you"|Enchanté; Enchantée
A|parisien / parisienne|Parisian|parisien
A|beau / belle|beautiful|beau
A|bon / bonne|good|Bonne
C|et|and|Et
C|mais|but|mais
P|de|from, of|de; d'ici: de before a vowel
P|à|in, to|à
P|dans|in|dans
V|s'appeler|to be called|m'appelle: present
V|être|to be|est, suis, êtes: present
V|venir|to come|venez: present
V|parler|to speak|parlez: present
V|préférer|to prefer|préfère: present
V|essayer|to try|essaie: present
V|travailler|to work|travaille: present
V|faire|to do|faites: present
V|adorer|to love|adore: present
V|devoir|to have to, must|dois: present
V|aller|to go|aller: infinitive
""")

internal val bugsVocabulary = parseDialogueVocabulary("""
N|la minute (f)|minute|minute
N|le bug (m)|bug|bug
N|le client (m)|customer, client|client
N|la machine (f)|machine|machine
N|le ticket (m)|ticket|ticket
N|la VM (f)|VM, virtual machine|VM
N|le dump (m)|dump|dump
N|la mémoire (f)|memory|mémoire
N|la théorie (f)|theory|théorie
N|l'interblocage (m)|deadlock|interblocage
N|le thread (m)|thread|thread
N|le mutex (m)|mutex|mutex
N|le côté (m)|side|De mon côté: on my side
N|la lenteur (f)|slowness|lenteur
N|la cause (f)|cause|cause
N|l'API (f)|API|API
N|l'option (f)|option|options
N|les données (f pl)|data|données
N|le mécanisme (m)|mechanism|mécanisme
N|le cache (m)|cache|cache
N|l'attention (f)|attention|fais attention: faire attention = to be careful
N|la stratégie (f)|strategy|stratégie
N|l'entrée (f)|entry|entrées
N|l'idée (f)|idea|idée
N|la performance (f)|performance|performances
D|complètement|completely|complètement
D|oui|yes|Oui
D|pas encore|not yet|Pas encore
D|pour l'instant|for now, so far|pour l'instant
D|ne … jamais|never|ne le libère jamais: never releases it
D|d'accord|okay, agreed|D'accord
D|beaucoup|much, far|beaucoup trop: far too
D|trop|too|trop
D|souvent|often|souvent
D|en plus|on top of that|en plus
D|un peu|a little, a bit|un peu
D|autrement|differently|autrement
D|indéfiniment|indefinitely|indéfiniment
D|exactement|exactly|exactement
D|moins|less|les moins: the least
D|récemment|recently|récemment
D|comme ça|that way, like that|Comme ça
A|bloqué / bloquée|hung, stuck|bloquée
A|autre|other|autre
A|plusieurs|several|plusieurs
A|applicatif / applicative|application (level)|applicatif
A|lent / lente|slow|lente
A|utilisé / utilisée|used|utilisées
A|bon / bonne|good|Bonne
A|borné / bornée|bounded|borné
C|pendant que|while|pendant que
C|soit … soit|either … or|soit
C|et|and|et
C|dès que|as soon as|Dès que
C|ou|or|ou
C|mais|but|Mais
P|du (de + le)|about the|du bug
P|à|to|à
P|de|of, from|de
P|sur|on|sur
P|pour|for, in order to|pour
P|entre|between|entre
P|par|by; through|par
P|côté|on the … side|côté applicatif: on the application side
P|en|in|en elle-même: in itself
P|sans|without|sans
V|avoir|to have|as, ai: present
V|vouloir|to want|voudrais: conditional, would like
V|parler|to talk|parler: infinitive
V|se bloquer|to hang, to freeze|se bloque: present
V|voir|to see|ai vu: passé composé
V|réussir à|to manage to, to succeed in|as réussi: passé composé
V|reproduire|to reproduce|reproduire: infinitive
V|essayer de|to try to|essaie: present
V|pouvoir|to be able to, can|pouvoir: infinitive; peut: present
V|récupérer|to get, to retrieve|récupérer: infinitive
V|être|to be|est: present
V|soupçonner|to suspect|soupçonne: present
V|prendre|to take|prend: present
V|libérer|to release|libère: present
V|prévenir|to let know, to warn|préviens: imperative
V|signaler|to report|signaler: infinitive; signalée: past participle
V|trouver|to find|as trouvé: passé composé
V|appeler|to call|est appelée: present passive; Appeler: infinitive
V|penser|to think, to plan|penses, pense: present
V|faire|to do|faire: infinitive; fais: imperative
V|éviter|to avoid|éviter: infinitive
V|passer par|to go through|passer par: infinitive
V|mettre en place|to set up|mettre en place: infinitive
V|marcher|to work, to function|marcher: infinitive
V|grossir|to grow, to get bigger|grossisse: subjunctive after à ce que
V|utiliser|to use|utiliser: infinitive
V|évincer|to evict|évincer: infinitive
V|rester|to stay, to remain|reste: present
V|garder|to keep|gardes: present
""")
