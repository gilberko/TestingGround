package com.example.app2.screens

// Words: Portuguese | English | optional note.  Verbs: form(s) in the dialogue | infinitive | meaning | VocabTense.

internal val directionsVocab = ConversationVocab(
    nouns = vocabWords("""
        o estádio | stadium
        a maneira | way | plural: as maneiras
        a opção | option | plural: as opções
        o autocarro | bus
        o fundo | end, bottom | ao fundo da rua = at the end of the street
        a rua | street
        a paragem | (bus) stop | plural: as paragens
        o número | number
        a direção | direction
        o minuto | minute
        o pé | foot | a pé = on foot
        o metro | metro, underground
        a estação | station
        a linha | line
        a placa | sign | plural: as placas
        o táxi | taxi
        o motorista | driver | feminine: a motorista
        a gente | people | toda a gente = everyone
        o euro | euro
        o trânsito | traffic
        a bagagem | luggage
        a escolha | choice
        a sorte | luck | boa sorte = good luck
        o jogo | game, match
    """),
    verbs = vocabVerbs("""
        Desculpe | desculpar | excuse me | IMP
        pode / Posso | poder | can (you) / can (I) | PRES
        dizer | dizer | to tell | INF
        Diga | dizer | say, tell | IMP
        chego | chegar | I get to | PRES
        chegar | chegar | to get to, to arrive | INF
        há | haver | there is, there are | PRES
        explicar | explicar | to explain | INF
        é | ser | is | PRES
        Apanhe | apanhar | take, catch | IMP
        apanhar | apanhar | to catch, to take | INF
        Viaje | viajar | travel | IMP
        sair | sair | (when you) get off, leave | CFUT
        saia | sair | get off | IMP
        fica | ficar | is located | PRES
        Entendido | entender | understood | PART
        Vá | ir | go | IMP
        vou | ir | I'm going (by) | PRES
        siga | seguir | follow | IMP
        quer | querer | you want | PRES
        andar | andar | to walk | INF
        conhece | conhecer | knows | PRES
        deve | dever | should, must | PRES
        custar | custar | to cost | INF
        dependendo | depender | depending | GER
        tiver | ter | (if you) have | CFUT
        acho | achar | I think | PRES
        divirta-se | divertir-se | enjoy yourself | IMP
    """),
    adjectives = vocabWords("""
        vários / várias | several
        primeiro / primeira | first
        segundo / segunda | second
        terceiro / terceira | third
        outro / outra | other, another
        azul | blue | same form for masculine and feminine
        rápido / rápida | fast | a mais rápida = the fastest; mais rápido = faster
        cómodo / cómoda | comfortable, convenient
        barato / barata | cheap
        bom / boa | good
        obrigado / obrigada | thank you | a man says obrigado, a woman obrigada
    """),
    adverbs = vocabWords("""
        claro | of course
        sim | yes
        não | not, no
        lá | there
        ali | over there
        aqui | here
        daqui | from here | de + aqui
        mesmo | right, just | mesmo aqui = right here
        perto | near
        longe | far
        cerca de | about, approximately
        a pé | on foot
        em frente | straight ahead
        ao lado | next door, beside
        mais | more
        muito | very, much
        simplesmente | simply, just
        talvez | maybe
        especialmente | especially
    """),
    prepositions = vocabWords("""
        a | to, at | ao = a + o; à = a + a
        de | of, from, by (transport) | do = de + o; da = de + a
        em | in, on, at | no = em + o; na = em + a
        durante | during, for
        até | until, as far as
        em direção a | towards
        entre | between | entre… e… = between… and…
    """),
    conjunctions = vocabWords("""
        e | and
        como | how
        quando | when | followed by the Futuro do Conjuntivo for a future event: quando sair
        se | if | se tiver: Futuro do Conjuntivo
        que | that | acho que = I think that
        por isso | so, therefore
    """)
)

internal val restaurantVocab = ConversationVocab(
    nouns = vocabWords("""
        a tarde | afternoon | boa tarde = good afternoon
        a mesa | table
        o favor | favour | por favor = please
        a ementa | menu
        a água | water
        o gás | gas | água com gás = sparkling water
        o prato | dish, plate | o prato do dia = daily special; o prato principal = main course
        o dia | day
        o frango | chicken
        o legume | vegetable | plural: os legumes
        o peixe | fish
        a carne | meat | carne de vaca = beef
        a vaca | cow
        o peru | turkey
        a questão | question, issue
        a lactose | lactose
        a doença | illness, disease | doença celíaca = coeliac disease
        o glúten | gluten
        o produto | product | plural: os produtos
        o leite | milk
        a desculpa | apology, excuse | pedir desculpa = to apologise
        o inconveniente | inconvenience
        o azeite | olive oil
        a erva | herb | ervas aromáticas = herbs for cooking
        a manteiga | butter
        o molho | sauce
        a farinha | flour
        o recheio | stuffing, filling
        o pão | bread
        a escolha | choice
        o senhor | sir, gentleman | also a formal "you" to a man
        a sobremesa | dessert
        o apetite | appetite | bom apetite = enjoy your meal
    """),
    verbs = vocabVerbs("""
        sejam | ser | be (bem-vindos: welcome) | IMP
        sou / é / são | ser | I am / is / are | PRES
        tenho / têm / temos / tem | ter | I have / you have / we have / has | PRES
        sigam-me | seguir | follow me | IMP
        pode / posso | poder | can (you) / can (I) | PRES
        trazer | trazer | to bring | INF
        trago | trazer | I'll bring (literally: I bring) | PRES
        esperam | esperar | you wait | PRES
        fizer | fazer | se fizer favor: if you please | CFUT
        comer | comer | to eat | INF
        dizer | dizer | to tell | INF
        peço | pedir | I ask for (peço desculpa: I apologise) | PRES
        é preparado | preparar | is prepared | PASS
        queira | querer | (as long as you don't) want | CPRES
        contém | conter | contains | PRES
        fico com / ficamos | ficar | I'll have / we'll stay with | PRES
        explicar | explicar | explaining (obrigado por explicar) | INF
    """),
    adjectives = vocabWords("""
        bom / boa | good
        bem-vindo / bem-vinda | welcome | plural: bem-vindos
        obrigado / obrigada | thank you | a man says obrigado, a woman obrigada
        assado / assada | roast
        grelhado / grelhada | grilled
        recheado / recheada | stuffed
        intolerante | intolerant | intolerante a = intolerant to
        celíaco / celíaca | coeliac
        seguro / segura | safe | plural: seguros
        aromático / aromática | aromatic | plural: aromáticas
        adequado / adequada | suitable
        perfeito / perfeita | perfect
        ótimo / ótima | excellent, great
        principal | main | same form for masculine and feminine
        antecipado / antecipada | in advance
    """),
    adverbs = vocabWords("""
        logo ali | right over there
        claro | of course
        já | right away, already
        sim | yes
        não | not, no
        aqui | here
        hoje | today
        também | also, too
        apenas | only, just
        só | only, just
        infelizmente | unfortunately
        muito | very
        bem | well
        por enquanto | for now
    """),
    prepositions = vocabWords("""
        para | for | para mim = for me
        por | for, by | pelo = por + o
        com | with
        sem | without
        de | of, from | do = de + o
        a | to | à = a + a
    """),
    conjunctions = vocabWords("""
        e | and
        nem | nor, or (after a negative)
        ou | or
        enquanto | while
        se | if
        que | that, which
        desde que | as long as | followed by the conjuntivo: desde que não queira
    """)
)

internal val jobApplicationVocab = ConversationVocab(
    nouns = vocabWords("""
        o dia | day | bom dia = good morning
        o lugar | position, place
        o barista | barista | feminine: a barista
        a montra | shop window
        a gerente | manager | masculine: o gerente
        o favor | favour | por favor = please
        a experiência | experience
        o café | café; coffee | plural: os cafés
        o ano | year | plural: os anos
        a referência | reference | plural: as referências
        a dose | shot, dose
        a colher | spoon, spoonful
        o leite | milk
        a espuma | foam
        a palavra | word
        a parte | part | plural: as partes
        a chávena | cup
        o terço | third (one third)
        o componente | component
        o cacau | cocoa
        o pó | powder | cacau em pó = cocoa powder
        o cliente | customer | feminine: a cliente
        a condição | condition, term | plural: as condições
        o horário | schedule, working hours
        a segunda | Monday | short for segunda-feira
        a sexta | Friday | short for sexta-feira
        a manhã | morning
        a tarde | afternoon
        o trabalho | work, job
        o tempo | time | a tempo inteiro = full-time
        o ordenado | salary
        o euro | euro | plural: os euros
        o subsídio | allowance | subsídio de refeição = meal allowance
        a refeição | meal
        o seguro | insurance | seguro de saúde = health insurance
        a saúde | health
        o mês | month | plural: os meses
        o contrato | contract
        a semana | week
        o contacto | contact
        a candidatura | application
        a oportunidade | opportunity
    """),
    verbs = vocabVerbs("""
        chamo-me | chamar-se | my name is | PRES
        vim | vir | I came | PERF
        candidatar-me | candidatar-se | to apply | INF
        vi | ver | I saw | PERF
        vejo | ver | I see | PRES
        anunciado | anunciar | advertised | PART
        sou / é | ser | I am / is | PRES
        seria | ser | would be | COND
        é servido | servir | is served | PASS
        entre | entrar | come in | IMP
        pode | poder | you can, may | PRES
        poderia | poder | could | COND
        sentar-se | sentar-se | to sit down | INF
        tem / tenho / temos | ter | you have, has / I have / we have | PRES
        a trabalhar | trabalhar | working | INF
        trabalhei | trabalhar | I worked | PERF
        sei / sabe | saber | I know how to / you know | PRES
        preparar | preparar | to prepare | INF
        se prepara | preparar | is prepared (impersonal se) | PRES
        diga-me | dizer | tell me | IMP
        significa | significar | means | PRES
        polvilhar-se | polvilhar | to be dusted, sprinkled (impersonal se) | INF
        quiser | querer | (if the customer) wants | CFUT
        faz | fazer | you do | PRES
        vamos falar | falar | let's talk | LETS
        estaria | estar | would you be | COND
        estou | estar | I am | PRES
        parece-me | parecer | it seems to me | PRES
        começar | começar | to start | INF
        seja selecionado | selecionar | (if I) am selected | CPASS
        precisamos de | precisar | we need | PRES
        entraremos | entrar | we will get (in touch) | FUT
    """),
    adjectives = vocabWords("""
        bom / boa | good | plural: boas referências
        obrigado / obrigada | thank you | a man says obrigado, a woman obrigada
        comum | common | plural: comuns
        simples | single, simple | same form for singular and plural
        duplo / dupla | double
        pequeno / pequena | small
        vaporizado / vaporizada | steamed
        manchado / manchada | stained
        correto / correta | correct
        igual | equal | plural: iguais
        maior | bigger, larger | comparative of grande
        excelente | excellent
        inteiro / inteira | whole, full
        disponível | available
        base | base | does not change: o ordenado base
        mensal | monthly | plural: mensais
        razoável | reasonable
        próximo / próxima | next
    """),
    adverbs = vocabWords("""
        muito | very, much
        sim | yes
        mais | more, most; plus
        bem | well
        apenas | only, just
        por cima | on top
        um pouco | a little
        normalmente | normally
        agora | now
        também | also, too
        até breve | see you soon
    """),
    prepositions = vocabWords("""
        a | to, at | ao = a + o; às = a + as
        de | of, from | das = de + as
        em | in, on, at | no = em + o; na = em + a; num = em + um; numa = em + uma
        com | with
        por | per, by, for | pela = por + a
        após | after
        a partir de | from, starting | a partir da = a partir de + a
        como | as | como barista = as a barista
    """),
    conjunctions = vocabWords("""
        e | and
        ou | or
        que | that, which
        como | how
        se | if | followed by the Futuro do Conjuntivo: se o cliente quiser
        caso | if, in case | followed by the Presente do Conjuntivo: caso seja
        quando | when
    """)
)

internal val airportVocab = ConversationVocab(
    nouns = vocabWords("""
        a licença | permission, leave | com licença = excuse me
        o voo | flight
        o portão | gate | plural: os portões
        o tempo | time
        o problema | problem | masculine although it ends in -a
        a zona | area
        a chegada | arrival | plural: as chegadas
        o andar | floor, storey
        a escada | staircase | escada rolante = escalator
        o fundo | end, bottom
        o corredor | corridor
        a esquerda | left | à esquerda = on / to the left
        a direita | right | à direita = on the right
        a placa | sign | plural: as placas
        o meio | middle
        a perda | loss | não tem perda = you can't miss it
        o minuto | minute | plural: os minutos
        o sítio | place
        a coisa | thing | qualquer coisa = something, anything
        a sorte | luck | ter sorte = to be lucky
        a restauração | catering | zona de restauração = food court
        o caminho | way
        a opção | option | plural: as opções
        a sandes | sandwich | same form for singular and plural
        o snack | snack | plural: os snacks
        a pastelaria | pastry shop
        a loja | shop
        a conveniência | convenience
        a fruta | fruit
        o iogurte | yoghurt | plural: os iogurtes
        o café | café; coffee
        o prato | dish | plural: os pratos
        o sushi | sushi
        o preço | price | plural: os preços
        o aeroporto | airport
        a recomendação | recommendation
        o pastel de nata | custard tart | plural: os pastéis de nata
        a entrada | entrance
        a ajuda | help
        a viagem | trip | boa viagem = have a good trip
    """),
    verbs = vocabVerbs("""
        Desculpe | desculpar | excuse me, sorry | IMP
        incomodar | incomodar | to bother | INF
        estou / estamos / está | estar | I am / we are / is | PRES
        tenho de | ter de | I have to | PRES
        tem / tenho | ter | you have, has / I have | PRES
        tive | ter | I had | PERF
        tem sido | ser | you have been | PERFC
        apanhar | apanhar | to catch | INF
        consigo | conseguir | I can, I manage to | PRES
        encontrar | encontrar | to find | INF
        se preocupe | preocupar-se | (don't) worry | IMPN
        posso | poder | I can | PRES
        possa | poder | (where I) can | CPRES
        ajudá-lo | ajudar | to help you | INF
        chegar lá / Para chegar | chegar | to get there / in order to get to | INF
        Quando chegar | chegar | when you reach | CFUT
        precisa de | precisar | you need to | PRES
        precisa de subir | subir | to go up | INF
        Quando subir | subir | when you go up | CFUT
        vire | virar | turn | IMP
        virar | virar | (when you) turn | CFUT
        siga | seguir | follow | IMP
        indicam | indicar | indicate, show | PRES
        fica | ficar | is located | PRES
        há | haver | there is, there are | PRES
        comer | comer | to eat | INF
        vou comer | comer | I'm going to eat | IR
        beber | beber | to drink (after vou) | IR
        embarcar | embarcar | to board | INF
        almoçar | almoçar | to have lunch | INF
        vai ver | ver | you will see | IR
        serve | servir | serves | PRES
        quiser | querer | (if you) want | CFUT
        é / são | ser | is / are | PRES
        acho | achar | I think | PRES
        animar | animar | to perk up | INF
        se esqueça | esquecer-se | (don't) forget | IMPN
    """),
    adjectives = vocabWords("""
        perdido / perdida | lost
        primeiro / primeira | first | o primeiro andar = first floor
        rolante | rolling | escada rolante = escalator
        obrigado / obrigada | thank you | a man says obrigado, a woman obrigada
        vários / várias | several
        quente | hot | plural: quentes
        diferente | different
        alto / alta | high, tall | plural: altos
        normal | normal
        perfeito / perfeita | perfect
        bom / boa | good | plural: bons / boas
        excelente | excellent
        ótimo / ótima | great
        amável | kind
    """),
    adverbs = vocabWords("""
        um pouco | a bit
        não | not, no
        ainda | still
        lá | there
        lá fora | outside
        aqui | here
        ali | over there
        mesmo | right, just | mesmo no meio = right in the middle
        muito | very, much
        cerca de | about, approximately
        logo | immediately
        mais | more
    """),
    prepositions = vocabWords("""
        a | to, at | ao = a + o; à = a + a; às = a + as
        de | of, from | do = de + o; da = de + a; dessa = de + essa
        em | in, on, at | no = em + o; na = em + a; num = em + um; numa = em + uma
        com | with
        sem | without
        para | to, in order to, for
        por | by, through, for | pela = por + a
        antes de | before
    """),
    conjunctions = vocabWords("""
        e | and
        mas | but
        que | that, which
        quando | when | followed by the Futuro do Conjuntivo for a future event: quando chegar
        onde | where
        se | if
        do que | than | mais altos do que = higher than
    """)
)

internal val schoolVocab = ConversationVocab(
    nouns = vocabWords("""
        o dia | day | bom dia = good morning
        a turma | class (group of pupils)
        o passatempo | hobby
        a frente | front | vir à frente = to come to the front
        a observação | observation | observação de pássaros = bird watching
        o pássaro | bird | plural: os pássaros
        os binóculos | binoculars | usually plural
        o guia | guide (book) | guia de campo = field guide
        o campo | field, countryside
        o livro | book
        a fotografia | photograph | plural: as fotografias
        a descrição | description | plural: as descrições
        o nome | name
        o guarda-rios | kingfisher | same form for singular and plural
        o inglês | English (language)
        a pena | feather | plural: as penas
        o rio | river | plural: os rios
        o lago | lake | plural: os lagos
        a manhã | morning | de manhã = in the morning
        a aula | lesson, class | plural: as aulas
        o fim de semana | weekend
        o amanhecer | dawn
        a vez | time, occasion | às vezes = sometimes
        o pai | father
        o mês | month
        a cegonha | stork | plural: as cegonhas
        o ninho | nest | plural: os ninhos
        a chaminé | chimney | plural: as chaminés
        o poste | pole | plural: os postes
        a vontade | will, desire | ficar com vontade de = to feel like
        a gente | people | toda a gente = everyone
        a natureza | nature
    """),
    verbs = vocabVerbs("""
        é / são | ser | is / are | PRES
        foi | ser | it was | PERF
        vai partilhar | partilhar | is going to share | IR
        partilhares | partilhar | (for) you sharing | INFP
        podes | poder | can you | PRES
        vir | vir | to come | INF
        vem | vir | comes | PRES
        trago | trazer | I bring, I have brought | PRES
        serve | servir | it is used (to) | PRES
        identificar | identificar | to identify | INF
        observamos | observar | we observe | PRES
        observá-lo / observar | observar | to watch it / to watch | INF
        vejo | ver | I see | PRES
        os ver | ver | to see them | INF
        viste / vi | ver | you saw, have you seen / I saw | PERF
        consulto | consultar | I check, consult | PRES
        saber | saber | to find out, to know | INF
        quem sabe | saber | who knows | PRES
        aprender | aprender | to learn | INF
        aprendemos | aprender | we learned | PERF
        aprende-se | aprender | one learns, you learn (impersonal se) | PRES
        chama-se | chamar-se | it is called | PRES
        tem | ter | it has | PRES
        vive | viver | it lives | PRES
        costumo / costumas | costumar | I usually / you usually | PRES
        ir | ir | to go | INF
        vou | ir | I go | PRES
        cantam | cantar | they sing | PRES
        fazem | fazer | they make | PRES
        fiquem | ficar | (maybe some) will be left (with the wish to) | CPRES
        experimentar | experimentar | to try | INF
        recomendo | recomendar | I recommend | PRES
    """),
    adjectives = vocabWords("""
        bom | good | feminine: boa
        favorito / favorita | favourite
        interessante | interesting
        diferente | different | plural: diferentes
        desconhecido / desconhecida | unknown
        bonito / bonita | beautiful
        azul | blue | plural: azuis
        laranja | orange | does not change: penas laranja
        brilhante | bright, brilliant | plural: brilhantes
        lindo / linda | lovely, beautiful
        ativo / ativa | active | plural: ativos
        fácil | easy
        raro / rara | rare | plural: raros
        passado / passada | last, past | no mês passado = last month
        branco / branca | white
        grande | big, large | plural: grandes
        enorme | enormous | plural: enormes
        incrível | incredible
        obrigado / obrigada | thank you | the teacher is a woman, so she says obrigada
        relaxante | relaxing
    """),
    adverbs = vocabWords("""
        hoje | today
        aqui | here
        aqui perto | near here
        mais | more
        muito | very, a lot
        normalmente | normally, usually
        cedo | early
        às vezes | sometimes
        já | already, ever (in questions)
        alguma vez | ever
        sim | yes
        bem | well
        talvez | maybe | followed by the conjuntivo: talvez fiquem
    """),
    prepositions = vocabWords("""
        a | to, at | à = a + a; ao = a + o
        de | of, from | do = de + o; das = de + as
        em | in, on, at | no = em + o; num = em + um
        com | with | comigo = with me; connosco = with us
        para | in order to, for
        por | for
        sobre | about | sobre ele = about it
        perto de | near
        antes de | before | antes das = antes de + as
        em cima de | on top of
    """),
    conjunctions = vocabWords("""
        e | and
        que | that, which
        quando | when
    """)
)

internal val workMeetingVocab = ConversationVocab(
    nouns = vocabWords("""
        o dia | day | bom dia = good morning
        o projeto | project
        o documento | document
        o requisito | requirement | plural: os requisitos
        a direção | management
        a equipa | team
        a lógica | logic
        o negócio | business
        o sentido | sense | fazer sentido = to make sense
        a interface | interface
        a integração | integration
        a versão | version
        a aplicação | app, application
        a separação | separation
        a responsabilidade | responsibility | plural: as responsabilidades
        o contrato | contract
        a estrutura | structure
        a razão | reason | ter razão = to be right
        o final | end
        a semana | week | plural: as semanas
        o esboço | draft, sketch
        a revisão | review
        a implementação | implementation
        o plano | plan
        a documentação | documentation
        a gente | people | toda a gente = everyone
        o cliente | client | plural: os clientes
        o prazo | deadline | plural: os prazos
        o atraso | delay | plural: os atrasos
        a preocupação | concern, worry
        a margem | margin, buffer
        o planeamento | planning
        o objetivo | goal
        a ideia | idea
        o imprevisto | unexpected event | plural: os imprevistos
        a reunião | meeting
        o acompanhamento | follow-up
        a coisa | thing | plural: as coisas
    """),
    verbs = vocabVerbs("""
        vires | vir | (for) you coming | INFP
        que vem | vir | next (literally: that comes) | PRES
        temos / tens | ter | we have / you have | PRES
        ter | ter | to have | INF
        tivermos | ter | (if we) have | CFUT
        discutir | discutir | to discuss | INF
        concordo | concordar | I agree | PRES
        li | ler | I read | PERF
        é | ser | is | PRES
        acho / achas | achar | I think / you think | PRES
        propus | propor | I proposed | PERF
        proponho | propor | I propose | PRES
        fique | ficar | (that my team) be, become | CPRES
        ficamos | ficar | we end up (with) | PRES
        vamos desenvolver | desenvolver | we're going to develop | IR
        faz | fazer | makes | PRES
        trata | tratar | handles, takes care (of) | PRES
        vamos usar | usar | we're going to use | IR
        usamos | usar | shall we use | PRES
        precisamos de | precisar | we need to | PRES
        acordar | acordar | to agree on | INF
        souber | saber | (if my team doesn't) know | CFUT
        conseguimos | conseguir | we can, we manage to | PRES
        avançar | avançar | to move forward | INF
        definamos | definir | (that we) define | CPRES
        documentemos | documentar | (that we) document | CPRES
        posso / pode | poder | I can / can | PRES
        começar | começar | to start | INF
        construir | construir | to build | INF
        esperar | esperar | waiting (sem esperar: without waiting) | INF
        conhece | conhecer | knows | PRES
        gerar | gerar | to generate | INF
        quer | querer | wants | PRES
        estar | estar | to be | INF
        estão / estou | estar | are / I am | PRES
        houver | haver | (if) there are | CFUT
        vai sofrer | sofrer | is going to suffer | IR
        percebo | perceber | I understand | PRES
        sugiro | sugerir | I suggest | PRES
        acrescentemos | acrescentar | (that we) add | CPRES
        dizemos | dizer | we tell | PRES
        reportamos | reportar | we report | PRES
        comprometer | comprometer | compromising (sem comprometer) | INF
        vamos marcar | marcar | let's schedule | LETS
        verificar | verificar | to check | INF
        combinado | combinar | agreed | PART
    """),
    adjectives = vocabWords("""
        bom / boa | good
        obrigado / obrigada | thank you | a man says obrigado, a woman obrigada
        novo / nova | new
        ambicioso / ambiciosa | ambitious
        viável | feasible
        responsável | responsible
        gráfico / gráfica | graphical
        móvel | mobile
        ótimo / ótima | great
        claro / clara | clear
        possível | possible
        principal | main | plural: principais
        pronto / pronta | ready
        perfeito / perfeita | perfect
        próximo / próxima | next
        real | real
        ideal | ideal
        fácil | easy
        realista | realistic | same form for masculine and feminine
        apertado / apertada | tight
        estável | stable
        primeiro / primeira | first | plural: primeiras
        interno / interna | internal
        oficial | official
        exato / exata | exact; exactly!
        otimista | optimistic | same form for masculine and feminine
    """),
    adverbs = vocabWords("""
        bastante | quite a bit, plenty
        ontem | yesterday
        então | then, so
        assim | this way, like that
        depressa | quickly | o mais depressa possível = as soon as possible
        não | not, no
        amanhã | tomorrow
        automaticamente | automatically
        agora | now
        só | only
        também | also, too
        sim | yes
    """),
    prepositions = vocabWords("""
        a | to | à = a + a
        de | of, from | do = de + o; da = de + a; dos = de + os; desta = de + esta
        em | in, on, at | no = em + o; na = em + a; nas = em + as
        por | for, by | pela = por + a
        para | for, in order to | até para a semana = see you next week
        com | with
        sem | without
        sobre | about
        até | until, by | até ao final = by the end
        em relação a | about, regarding
    """),
    conjunctions = vocabWords("""
        e | and
        mas | but
        que | that | after propor and sugerir it takes the conjuntivo
        se | if | followed by the Futuro do Conjuntivo: se houver
        como | how
    """)
)

internal val casualMeetingVocab = ConversationVocab(
    nouns = vocabWords("""
        a surpresa | surprise
        o tempo | time | quanto tempo! = it's been so long!
        a universidade | university
        o filho | son, child | plural: os filhos = children
        a filha | daughter | plural: as filhas
        o ano | year | plural: os anos
        a maravilha | wonder | que maravilha! = how wonderful!
        a empresa | company
        a tecnologia | technology
        a entrevista | interview
        o emprego | job
        a tarde | afternoon | hoje à tarde = this afternoon
        a sorte | luck | boa sorte = good luck
        a família | family | plural: as famílias
        a mulher | wife, woman
        a ideia | idea
        o apartamento | apartment | plural: os apartamentos
        a agente imobiliária | estate agent | masculine: o agente imobiliário
        a zona | area
        a escola | school | plural: as escolas
        o mar | sea
        a viagem | journey, commute
        o escritório | office
        o dia | day | todos os dias = every day
        a reunião | meeting
        a certeza | certainty | com certeza = certainly
        o número | number
        a mensagem | message
    """),
    verbs = vocabVerbs("""
        acredito | acreditar | I (can't) believe | PRES
        vejo | ver | I see | PRES
        estamos a ver / estás a ver | ver | we are looking at / you are looking at | CONT
        ver-te | ver | to see you | INF
        estás / estou | estar | you are / I am | PRES
        continuas | continuar | you are still, you continue | PRES
        estás a fazer | fazer | you are doing | CONT
        andas a fazer | fazer | you have been doing | ANDAR
        casaste-te | casar-se | did you get married | PERF
        casei | casar | I got married | PERF
        há | haver | ago (há seis anos: six years ago) | PRES
        tens / tenho / temos | ter | you have / I have / we have | PRES
        tenho de / temos de | ter de | I have to / we have to | PRES
        trabalhas / trabalho | trabalhar | you work / I work | PRES
        tenho trabalhado | trabalhar | I have been working | PERFC
        estou a pensar | pensar | I am thinking (of) | CONT
        pensa | pensar | thinks | PRES
        mudar-me | mudar-se | to move (house) | INF
        apoia | apoiar | supports | PRES
        achas | achar | you think | PRES
        é | ser | is | PRES
        ser | ser | to be | INF
        foi | ser | it was | PERF
        pode | poder | can, may | PRES
        fores | ir | (if you) go | CFUT
        ir | ir | to go | INF
        vamos ponderar | ponderar | we're going to think over | IR
        olha | olhar | look | IMPTU
        me tenho de despachar | despachar-se | to hurry, to get going | INF
        dás-me | dar | will you give me | PRES
        te instalares | instalar-se | (when you) settle in | CFUT
        sair | sair | to go out | INF
        jantar | jantar | to have dinner | INF
        manda-me | mandar | send me | IMPTU
        souberes | saber | (when you) find out, hear | CFUT
    """),
    adjectives = vocabWords("""
        obrigado / obrigada | thank you | a man says obrigado, a woman obrigada
        bom / boa | good | plural: boas escolas
        longo / longa | long
        outro / outra | other, another
        atrasado / atrasada | late
        ótimo / ótima | great
    """),
    adverbs = vocabWords("""
        não | not, no
        sim | yes
        bem | well
        como | how
        cá | here | cá estou = here I am
        aqui | here
        por aqui | around here
        agora | now
        hoje | today
        já | already
        a sério | really, seriously
        também | also, too
        muito | very
        pois | right, indeed | very common in Portugal to agree
        melhor | better
        com certeza | certainly, absolutely
        até logo | see you later
    """),
    prepositions = vocabWords("""
        desde | since
        em | in, at, on | no = em + o; numa = em + uma
        de | of, from, about | da = de + a; do = de + o
        para | to, for, in order to
        por | around, by
        com | with
        a | to, at | ao = a + o; à = a + a
        perto de | near | perto do = perto de + o
    """),
    conjunctions = vocabWords("""
        e | and
        mas | but
        se | if | followed by the Futuro do Conjuntivo: se fores
        quando | when | followed by the Futuro do Conjuntivo for a future event: quando souberes
    """)
)

internal val realEstateVocab = ConversationVocab(
    nouns = vocabWords("""
        o prazer | pleasure
        a mulher | wife, woman
        o favor | favour | por favor = please
        o apartamento | apartment
        o metro quadrado | square metre | plural: metros quadrados
        o metro | metre; also metro, underground
        o andar | floor, storey | o andar de cima = the floor above
        a vista | view
        a cidade | city
        a luz | light
        a exposição solar | sun exposure
        o dia | day | todo o dia = all day
        o quarto | bedroom | plural: os quartos
        a casa de banho | bathroom | plural: as casas de banho
        a sala | living room
        o acesso | access
        a varanda | balcony
        o filho | son, child | plural: os filhos = children
        o miúdo | kid | plural: os miúdos
        a zona | area
        o supermercado | supermarket | plural: os supermercados
        o café | café | plural: os cafés
        a farmácia | pharmacy | plural: as farmácias
        o minuto | minute | plural: os minutos
        o pé | foot | a pé = on foot
        o termo | term | em termos de = in terms of
        a escola | school | escola primária = primary school
        a idade | age | em idade escolar = of school age
        o colégio | (usually private) school
        o quilómetro | kilometre
        o jardim de infância | nursery school
        o carro | car | plural: os carros
        o transporte | transport | os transportes públicos = public transport
        o trânsito | traffic
        a paragem | stop | paragem de autocarro = bus stop
        o autocarro | bus
        a porta | door
        a estação | station
        a ligação | connection | plural: as ligações
        o centro | centre
        o lugar | place, space | lugares de estacionamento = parking spaces
        o estacionamento | parking
        a garagem | garage
        o elevador | lift
        o piso | floor
        a vantagem | advantage
        o preço | price
        a dúvida | doubt
        a pena | worth (in this phrase) | valer a pena = to be worth it
    """),
    verbs = vocabVerbs("""
        sou / é | ser | I am / is | PRES
        ser | ser | to be | INF
        conhecê-los | conhecer | to meet you (plural) | INF
        entrem | entrar | come in | IMP
        tem / temos | ter | has / we have | PRES
        fica | ficar | is located | PRES
        achas | achar | do you think | PRES
        chega / chegam | chegar | is enough / are enough | PRES
        podem / posso / pode | poder | can (they) / can (I) / can (you) | PRES
        partilhar | partilhar | to share | INF
        dito | dizer | said (dito isto: that said) | PART
        dizer | dizer | to tell | INF
        mostrar-lho | mostrar | to show it to you | INF
        quiserem | querer | (if you) want | CFUT
        vamos ver | ver | let's look at | LETS
        ver o de quatro quartos | ver | to see | INF
        decidimos | decidir | we'll decide (literally: we decide) | PRES
        há | haver | there is, there are | PRES
        avaliado | avaliar | rated, assessed | PART
        preferíamos | preferir | we would prefer | IMPF
        usar | usar | to use | INF
        compreendo | compreender | I understand | PRES
        precisarmos | precisar | (if we) need | CFUT
        inclui | incluir | includes | PRES
        está | estar | is | PRES
        parece | parecer | seems | PRES
        continua | continuar | continues, is still | PRES
        valha | valer | (maybe it) is worth | CPRES
        venham | vir | come | IMP
    """),
    adjectives = vocabWords("""
        bem-vindo / bem-vinda | welcome | plural: bem-vindos
        quinto / quinta | fifth
        lindo / linda | lovely, beautiful
        bonito / bonita | beautiful
        incrível | incredible
        amplo / ampla | spacious
        justo / justa | tight; fair
        principal | main | quarto principal = master bedroom
        tranquilo / tranquila | quiet, calm
        seguro / segura | safe
        poucos / poucas | few
        escolar | school (adjective)
        primário / primária | primary
        conveniente | convenient
        público / pública | public | plural: públicos
        difícil | difficult
        próximo / próxima | near; next | a mais próxima = the nearest
        direto / direta | direct | plural: diretas
        subterrâneo / subterrânea | underground
        incluído / incluída | included
        pedido / pedida | asked | o preço pedido = the asking price
        bom / boa | good
    """),
    adverbs = vocabWords("""
        sim | yes
        um bocado | a bit
        também | also, too
        primeiro | first
        depois | then, afterwards
        muito | very
        bem | well
        daqui | from here | de + aqui
        a pé | on foot
        perfeitamente | perfectly, completely
        mesmo | right, just | mesmo à porta = right at the door
        mais | more, most
        diretamente | directly
        talvez | maybe | followed by the conjuntivo: talvez valha
        claro | of course
        de cima | above, upstairs
    """),
    prepositions = vocabWords("""
        de | of, from | da = de + a; do = de + o; dos = de + os; deste = de + este
        em | in, on, at | no = em + o; numa = em + uma
        a | to, at | ao = a + o; à = a + a
        por | by, for
        com | with | comigo = with me
        sobre | over; about
        acima de | above | acima deste = above this one
        a menos de | less than (a distance) away
    """),
    conjunctions = vocabWords("""
        e | and
        mas | but
        que | that | achas que = do you think that
        se | if; whether | followed by the Futuro do Conjuntivo for a possible event: se quiserem
    """)
)

internal val lotteryVocab = ConversationVocab(
    nouns = vocabWords("""
        o número | number | plural: os números
        o sorteio | draw
        a semana | week
        a vez | time, occasion | desta vez = this time; da próxima vez = next time
        o milionário | millionaire | feminine: a milionária
        o azar | bad luck
        a lotaria | lottery
        a casa | house
        o carro | car
        o mundo | world
        o amigo | friend | plural: os amigos
        a ideia | idea
    """),
    verbs = vocabVerbs("""
        são / é | ser | are / is | PRES
        tinha sido | ser | I would have been | MQP
        costumava | costumar | I used to | IMPF
        preencher | preencher | to fill in | INF
        tivesse preenchido | preencher | (if I) had filled in | CMQP
        ganhes | ganhar | (I hope you) win | CPRES
        ganhar | ganhar | (if I ever) win | CFUT
        ganhasses | ganhar | (I wish you) would win | CIMPF
        vou comprar | comprar | I'm going to buy | IR
        vou viajar | viajar | I'm going to travel | IR
        vou partilhá-la | partilhar | I'm going to share it | IR
        quem me dera | dar | I wish, if only | MQPS
    """),
    adjectives = vocabWords("""
        próximo / próxima | next
        obrigado / obrigada | thank you | a man says obrigado, a woman obrigada
        grande | big
        novo / nova | new
        bom / boa | good
    """),
    adverbs = vocabWords("""
        exatamente | exactly
        alguma vez | ever
        também | also, too
        sim | yes
        oxalá | hopefully, I hope that | grammatically an interjection; followed by the conjuntivo: oxalá ganhes
    """),
    prepositions = vocabWords("""
        de | of, from | do = de + o; da = de + a; desta = de + esta
        por | through, around | pelo = por + o
        com | with
    """),
    conjunctions = vocabWords("""
        e | and
        se | if | se ganhar = a real possibility; se tivesse preenchido = it did not happen
        que | that, which
    """)
)
