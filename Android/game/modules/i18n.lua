-- Translations (English / Hebrew / Italian / Spanish) and a small right-to-left helper for Hebrew.
-- Pure Lua (no Defold API) so tests/check_levels.lua can check it offline.
-- Keys are the English texts themselves: I.t("NEW GAME") -> "NUOVA PARTITA". A missing key falls back to English.
local M = {}

M.LANGS = { "en", "he", "it", "es" }
M.lang = "en"

function M.set(lang)
	for _, l in ipairs(M.LANGS) do
		if l == lang then M.lang = lang; return true end
	end
	return false
end

function M.rtl() return M.lang == "he" end
function M.font() return M.lang == "he" and "hebrew" or "main" end

-- ------------------------------------------------------------------ strings
-- { english key, hebrew, italian, spanish }
local T = {
	-- main menu
	{ "NETTA", "נטע", "NETTA", "NETTA" },
	{ "THE SUPER AGENT", "סוכנת העל", "LA SUPER AGENTE", "LA SUPERAGENTE" },
	{ "Top secret. Reach the exit. Dodge the bullets.", "סודי ביותר. להגיע ליציאה. להתחמק מהכדורים.",
		"Top secret. Raggiungi l'uscita. Schiva i proiettili.", "Alto secreto. Llega a la salida. Esquiva las balas." },
	{ "NEW GAME", "משחק חדש", "NUOVA PARTITA", "NUEVA PARTIDA" },
	{ "CONTINUE  (LEVEL %d/%d)", "המשך  (שלב %d/%d)", "CONTINUA  (LIVELLO %d/%d)", "CONTINUAR  (NIVEL %d/%d)" },
	{ "CHANGE AGENT LOOK", "שינוי מראה הדמות", "CAMBIA ASPETTO", "CAMBIAR ASPECTO" },
	{ "DESIGN YOUR AGENT", "עיצוב הדמות", "CREA IL TUO AGENTE", "DISEÑA TU AGENTE" },
	{ "Keys: arrows/WASD move & climb, DOWN hides at desks, SPACE jumps, E shield, F kick, G fire, Q cloak, ESC pauses",
		"מקשים: חיצים/WASD תנועה וטיפוס, למטה מסתתרים בשולחן, רווח קפיצה, E מגן, F בעיטה, G ירי, Q גלימה, ESC הפסקה",
		"Tasti: frecce/WASD muovi e sali, GIÙ ti nascondi alle scrivanie, SPAZIO salta, E scudo, F calcio, G spara, Q mantello, ESC pausa",
		"Teclas: flechas/WASD mover y trepar, ABAJO esconderse, ESPACIO saltar, E escudo, F patada, G disparar, Q capa, ESC pausa" },

	-- pause / result panels
	{ "PAUSED", "הפסקה", "PAUSA", "PAUSA" },
	{ "RESUME", "המשך", "RIPRENDI", "REANUDAR" },
	{ "CHANGE LOOK", "שינוי מראה", "CAMBIA ASPETTO", "CAMBIAR ASPECTO" },
	{ "RESTART LEVEL", "התחלת השלב מחדש", "RICOMINCIA LIVELLO", "REINICIAR NIVEL" },
	{ "MAIN MENU", "תפריט ראשי", "MENU PRINCIPALE", "MENÚ PRINCIPAL" },
	{ "LEVEL COMPLETE!", "השלב הושלם!", "LIVELLO COMPLETATO!", "¡NIVEL COMPLETADO!" },
	{ "Next: %s", "הבא: %s", "Prossimo: %s", "Siguiente: %s" },
	{ "NEXT LEVEL", "לשלב הבא", "LIVELLO SUCCESSIVO", "SIGUIENTE NIVEL" },
	{ "BOSS DEFEATED!", "הבוס הובס!", "BOSS SCONFITTO!", "¡JEFE DERROTADO!" },
	{ "MISSION FAILED", "המשימה נכשלה", "MISSIONE FALLITA", "MISIÓN FALLIDA" },
	{ "TRY AGAIN", "נסו שוב", "RIPROVA", "REINTENTAR" },
	{ "DISQUALIFIED!", "פסילה!", "SQUALIFICA!", "¡DESCALIFICACIÓN!" },
	{ "You hurt an innocent person. Agents protect people!", "פגעת באדם חף מפשע. סוכנים מגינים על אנשים!",
		"Hai colpito un innocente. Gli agenti proteggono le persone!", "Has herido a un inocente. ¡Los agentes protegen a la gente!" },
	{ "TIME'S UP!", "נגמר הזמן!", "TEMPO SCADUTO!", "¡SE ACABÓ EL TIEMPO!" },
	{ "You had 100 seconds to finish %s.", "היו לך 100 שניות לסיים את %s.", "Avevi 100 secondi per finire %s.",
		"Tenías 100 segundos para terminar %s." },
	{ "the level", "השלב", "il livello", "el nivel" },
	{ "MISSION ACCOMPLISHED!", "המשימה הושלמה!", "MISSIONE COMPIUTA!", "¡MISIÓN CUMPLIDA!" },
	{ "Netta stopped the Chief and Shadow Corp!", "נטע עצרה את המפקד ואת שאדו קורפ!", "Netta ha fermato il Capo e la Shadow Corp!",
		"¡Netta detuvo al Comandante y a Shadow Corp!" },
	{ "CREDITS", "קרדיטים", "TITOLI DI CODA", "CRÉDITOS" },

	-- store (after every boss but the last)
	{ "STORE", "חנות", "NEGOZIO", "TIENDA" },
	{ "Boss defeated! Choose one upgrade:", "הבוס הובס! בחרו שדרוג אחד:", "Boss sconfitto! Scegli un potenziamento:",
		"¡Jefe derrotado! Elige una mejora:" },
	{ "+1 HEART  (TOTAL %d)", "לב נוסף  (בסך הכול %d)", "+1 CUORE  (TOTALE %d)", "+1 CORAZÓN  (TOTAL %d)" },
	{ "+1 BULLET PER GUN  (%d BULLETS)", "כדור נוסף לכל אקדח  (%d כדורים)", "+1 PROIETTILE PER PISTOLA  (%d COLPI)",
		"+1 BALA POR PISTOLA  (%d BALAS)" },
	{ "START THE NEXT LEVEL WITH A CLOAK", "גלימת היעלמות בתחילת השלב הבא", "MANTELLO ALL'INIZIO DEL PROSSIMO LIVELLO",
		"CAPA AL EMPEZAR EL SIGUIENTE NIVEL" },
	{ "START THE NEXT LEVEL WITH A GUN  (%d BULLETS)", "אקדח בתחילת השלב הבא  (%d כדורים)",
		"PISTOLA ALL'INIZIO DEL PROSSIMO LIVELLO  (%d COLPI)", "PISTOLA AL EMPEZAR EL SIGUIENTE NIVEL  (%d BALAS)" },

	-- dialogues
	{ "NEXT", "הבא", "AVANTI", "SIGUIENTE" },
	{ "FIGHT!", "לקרב!", "COMBATTI!", "¡A LUCHAR!" },
	{ "START MISSION", "יציאה למשימה", "INIZIA MISSIONE", "EMPEZAR MISIÓN" },
	{ "MISSION BRIEFING", "תדריך משימה", "BRIEFING DELLA MISSIONE", "INFORME DE MISIÓN" },
	{ "Target: Shadow Corp Headquarters", "יעד: המטה של שאדו קורפ", "Obiettivo: quartier generale della Shadow Corp",
		"Objetivo: sede central de Shadow Corp" },
	{ "SUPER BOSS", "סופר בוס", "SUPER BOSS", "SÚPER JEFE" },
	{ "Your own Chief from the Secret Agency!", "המפקד שלך מהסוכנות החשאית!", "Il tuo Capo dell'Agenzia Segreta!",
		"¡Tu propio Comandante de la Agencia Secreta!" },
	{ "CHIEF", "המפקד", "IL CAPO", "COMANDANTE" },
	{ "Agent Netta. My best agent... and my biggest problem.", "הסוכנת נטע. הסוכנת הכי טובה שלי... והבעיה הכי גדולה שלי.",
		"Agente Netta. La mia migliore agente... e il mio problema più grande.", "Agente Netta. Mi mejor agente... y mi mayor problema." },
	{ "The Director, the Mastermind, the Grenadier, the Demolisher, the robots... they all worked for me.",
		"המנהל, המוח, הרימונאי, ההורס, הרובוטים... כולם עבדו בשבילי.",
		"Il Direttore, la Mente, il Granatiere, il Demolitore, i robot... lavoravano tutti per me.",
		"El Director, el Cerebro, el Granadero, el Demoledor, los robots... todos trabajaban para mí." },
	{ "I was coordinating everything, from the very first day!", "אני תיאמתי הכול, מהיום הראשון!",
		"Coordinavo tutto io, fin dal primo giorno!", "¡Yo lo coordinaba todo, desde el primer día!" },
	{ "You are the Chief of the agency! You sent me on every one of these missions!",
		"אתה המפקד של הסוכנות! אתה שלחת אותי לכל המשימות האלה!",
		"Tu sei il Capo dell'agenzia! Mi hai mandata tu in tutte queste missioni!",
		"¡Eres el Comandante de la agencia! ¡Tú me enviaste a cada una de estas misiones!" },
	{ "And this one will be your last. Come and get me, Agent!", "וזו תהיה המשימה האחרונה שלך. בואי לתפוס אותי, סוכנת!",
		"E questa sarà l'ultima. Vieni a prendermi, Agente!", "Y esta será la última. ¡Ven a por mí, Agente!" },
	{ "Agent Netta, we have a new mission for you.", "הסוכנת נטע, יש לנו משימה חדשה בשבילך.",
		"Agente Netta, abbiamo una nuova missione per te.", "Agente Netta, tenemos una nueva misión para ti." },
	{ "This building is the headquarters of SHADOW CORP, an evil corporation with dangerous secret plans.",
		"הבניין הזה הוא המטה של שאדו קורפ, תאגיד מרושע עם תוכניות סודיות מסוכנות.",
		"Questo edificio è il quartier generale della SHADOW CORP, una società malvagia con piani segreti pericolosi.",
		"Este edificio es la sede de SHADOW CORP, una corporación malvada con peligrosos planes secretos." },
	{ "Get inside, get past their guards and reach the exit. Careful: some of the people in there are bad guys in disguise!",
		"צריך להיכנס, לעבור את השומרים ולהגיע ליציאה. זהירות: חלק מהאנשים שם הם רעים בתחפושת!",
		"Entra, supera le guardie e raggiungi l'uscita. Attenzione: alcune persone là dentro sono cattivi travestiti!",
		"Entra, supera a los guardias y llega a la salida. Cuidado: ¡algunas personas allí son malos disfrazados!" },
	{ "Look for bonus boxes: G is a gun, C is a cloaking device that makes you invisible, T gives you 10 more seconds.",
		"חפשי קופסאות בונוס: G זה אקדח, C זה מכשיר היעלמות שהופך אותך לבלתי נראית, T נותן לך עוד 10 שניות.",
		"Cerca le scatole bonus: G è una pistola, C è un dispositivo che ti rende invisibile, T ti dà 10 secondi in più.",
		"Busca las cajas de bonus: G es una pistola, C es un dispositivo que te hace invisible, T te da 10 segundos más." },
	{ "Understood, Chief. Netta is on her way!", "הבנתי, המפקד. נטע בדרך!", "Ricevuto, Capo. Netta è in arrivo!",
		"Entendido, Comandante. ¡Netta va en camino!" },

	-- credits
	{ "Netta stopped the Chief and the evil Shadow Corp.", "נטע עצרה את המפקד ואת שאדו קורפ המרושעת.",
		"Netta ha fermato il Capo e la malvagia Shadow Corp.", "Netta detuvo al Comandante y a la malvada Shadow Corp." },
	{ "The world is safe again... for now!", "העולם שוב בטוח... לעת עתה!", "Il mondo è di nuovo al sicuro... per ora!",
		"El mundo vuelve a estar a salvo... ¡por ahora!" },
	{ "CREATED BY", "נוצר על ידי", "CREATO DA", "CREADO POR" },
	{ "The Berkovski Family", "משפחת ברקובסקי", "La famiglia Berkovski", "La familia Berkovski" },
	{ "with the help of AI", "בעזרת בינה מלאכותית", "con l'aiuto dell'IA", "con la ayuda de la IA" },
	{ "THANKS FOR PLAYING!", "תודה ששיחקתם!", "GRAZIE PER AVER GIOCATO!", "¡GRACIAS POR JUGAR!" },

	-- HUD
	{ "BUTTONS  %d / %d", "כפתורים  %d / %d", "PULSANTI  %d / %d", "BOTONES  %d / %d" },

	-- character designer
	{ "AGENT NETTA", "הסוכנת נטע", "AGENTE NETTA", "AGENTE NETTA" },
	{ "WALK", "הליכה", "CAMMINA", "ANDAR" },
	{ "STAND", "עמידה", "IN PIEDI", "DE PIE" },
	{ "DUCK", "כריעה", "ABBASSA", "AGACHAR" },
	{ "CLIMB", "טיפוס", "SALI", "TREPAR" },
	{ "DONE", "סיום", "FATTO", "LISTO" },
	{ "AGENT", "דמות", "AGENTE", "AGENTE" },
	{ "SKIN", "עור", "PELLE", "PIEL" },
	{ "HAIR", "שיער", "CAPELLI", "PELO" },
	{ "HAIR COLOR", "צבע שיער", "COLORE CAPELLI", "COLOR DE PELO" },
	{ "SUIT", "חליפה", "ABITO", "TRAJE" },
	{ "GADGET", "גאדג'ט", "GADGET", "ACCESORIO" },
	{ "HE", "הוא", "LUI", "ÉL" },
	{ "SHE", "היא", "LEI", "ELLA" },
	{ "SHORT", "קצר", "CORTI", "CORTO" },
	{ "LONG", "ארוך", "LUNGHI", "LARGO" },
	{ "PONYTAIL", "קוקו", "CODA", "COLETA" },
	{ "SPIKY", "קוצים", "A PUNTA", "DE PUNTA" },
	{ "BUZZ", "קצוץ", "RASATI", "RAPADO" },
	{ "NONE", "בלי", "NESSUNO", "NINGUNO" },
	{ "BLACK", "שחור", "NERO", "NEGRO" },
	{ "BROWN", "חום", "CASTANO", "CASTAÑO" },
	{ "AUBURN", "ערמוני", "RAMATO", "CAOBA" },
	{ "BLONDE", "בלונדיני", "BIONDO", "RUBIO" },
	{ "RED", "אדום", "ROSSO", "ROJO" },
	{ "SILVER", "כסוף", "ARGENTO", "PLATEADO" },
	{ "BLUE", "כחול", "BLU", "AZUL" },
	{ "PINK", "ורוד", "ROSA", "ROSA" },
	{ "NAVY", "כחול כהה", "BLU NAVY", "AZUL MARINO" },
	{ "GREY", "אפור", "GRIGIO", "GRIS" },
	{ "WHITE", "לבן", "BIANCO", "BLANCO" },
	{ "GREEN", "ירוק", "VERDE", "VERDE" },
	{ "PURPLE", "סגול", "VIOLA", "MORADO" },
	{ "TAN", "בז'", "BEIGE", "BEIGE" },
	{ "SUNGLASSES", "משקפי שמש", "OCCHIALI", "GAFAS" },
	{ "EARPIECE", "אוזנייה", "AURICOLARE", "AURICULAR" },
	{ "BERET", "כומתה", "BASCO", "BOINA" },

	-- level names (modules/levels.lua keeps the English name as the key)
	{ "Level 1 - Shadow Corp Lobby", "שלב 1 - הלובי של שאדו קורפ", "Livello 1 - Atrio della Shadow Corp", "Nivel 1 - Vestíbulo de Shadow Corp" },
	{ "Level 2 - Open Office", "שלב 2 - משרד פתוח", "Livello 2 - Open space", "Nivel 2 - Oficina abierta" },
	{ "Level 3 - Server Room", "שלב 3 - חדר השרתים", "Livello 3 - Sala server", "Nivel 3 - Sala de servidores" },
	{ "Boss - The Director", "בוס - המנהל", "Boss - Il Direttore", "Jefe - El Director" },
	{ "Level 4 - Executive Suites", "שלב 4 - קומת ההנהלה", "Livello 4 - Uffici dirigenziali", "Nivel 4 - Despachos ejecutivos" },
	{ "Level 5 - Secret Labs", "שלב 5 - המעבדות הסודיות", "Livello 5 - Laboratori segreti", "Nivel 5 - Laboratorios secretos" },
	{ "Level 6 - The Penthouse", "שלב 6 - הפנטהאוז", "Livello 6 - L'attico", "Nivel 6 - El ático" },
	{ "Boss - The Mastermind", "בוס - המוח", "Boss - La Mente", "Jefe - El Cerebro" },
	{ "Level 7 - The Robot Factory", "שלב 7 - מפעל הרובוטים", "Livello 7 - La fabbrica di robot", "Nivel 7 - La fábrica de robots" },
	{ "Level 8 - Data Center", "שלב 8 - חוות השרתים", "Livello 8 - Data center", "Nivel 8 - Centro de datos" },
	{ "Level 9 - Cyber Vault", "שלב 9 - הכספת הדיגיטלית", "Livello 9 - Caveau informatico", "Nivel 9 - Bóveda cibernética" },
	{ "Boss - The Grenadier", "בוס - הרימונאי", "Boss - Il Granatiere", "Jefe - El Granadero" },
	{ "Level 10 - Weapons Lab", "שלב 10 - מעבדת הנשק", "Livello 10 - Laboratorio armi", "Nivel 10 - Laboratorio de armas" },
	{ "Level 11 - Control Tower", "שלב 11 - מגדל הפיקוח", "Livello 11 - Torre di controllo", "Nivel 11 - Torre de control" },
	{ "Level 12 - Agency Headquarters", "שלב 12 - מטה הסוכנות", "Livello 12 - Quartier generale dell'agenzia", "Nivel 12 - Sede de la agencia" },
	{ "Boss - The Demolisher", "בוס - ההורס", "Boss - Il Demolitore", "Jefe - El Demoledor" },
	{ "Super Boss - The Chief", "סופר בוס - המפקד", "Super Boss - Il Capo", "Súper jefe - El Comandante" },
}

M.ROWS = T
local DICT = { he = {}, it = {}, es = {} }
for _, row in ipairs(T) do
	DICT.he[row[1]] = row[2]
	DICT.it[row[1]] = row[3]
	DICT.es[row[1]] = row[4]
end

-- translate (and format) an English key
function M.t(key, ...)
	if key == nil then return "" end
	local d = DICT[M.lang]
	local s = (d and d[key]) or key
	if select("#", ...) > 0 then s = s:format(...) end
	return s
end

-- ------------------------------------------------------------------ text helpers (UTF-8)
local CHAR = "[%z\1-\127\194-\244][\128-\191]*"

function M.chars(s)
	local t = {}
	for ch in s:gmatch(CHAR) do t[#t + 1] = ch end
	return t
end

function M.len(s)
	local n = 0
	for _ in s:gmatch(CHAR) do n = n + 1 end
	return n
end

-- R = Hebrew (U+0590..U+05FF), L = Latin letters / digits (incl. Latin-1 letters), N = everything else
local function class(ch)
	local b1, b2 = ch:byte(1, 2)
	if b1 == 0xD7 or (b1 == 0xD6 and b2 >= 0x90) then return "R" end
	if #ch == 1 and ch:match("%w") then return "L" end
	if b1 == 0xC3 then return "L" end
	return "N"
end

local MIRROR = { ["("] = ")", [")"] = "(", ["["] = "]", ["]"] = "[", ["<"] = ">", [">"] = "<", ["{"] = "}", ["}"] = "{" }

-- One line, logical order -> left-to-right display order (a simple bidi pass with a right-to-left base).
-- Hebrew reads right to left; runs of Latin letters and numbers (and the spaces / signs between them) stay left to right.
local function visual_line(line)
	local cs = M.chars(line)
	local n = #cs
	if n == 0 then return line end
	local cl = {}
	local any_r = false
	for i = 1, n do
		cl[i] = class(cs[i])
		if cl[i] == "R" then any_r = true end
	end
	if not any_r then return line end
	-- neutrals between two left-to-right runs join them, all other neutrals follow the base direction
	local i = 1
	while i <= n do
		if cl[i] == "N" then
			local j = i
			while j + 1 <= n and cl[j + 1] == "N" do j = j + 1 end
			local before = i > 1 and cl[i - 1] or "R"
			local after = j < n and cl[j + 1] or "R"
			local d = (before == "L" and after == "L") and "L" or "R"
			for k = i, j do cl[k] = d end
			i = j + 1
		else
			i = i + 1
		end
	end
	-- reverse everything, then put the left-to-right runs back in reading order
	local out = {}
	local k = n
	while k >= 1 do
		if cl[k] == "L" then
			local j = k
			while j - 1 >= 1 and cl[j - 1] == "L" do j = j - 1 end
			for m = j, k do out[#out + 1] = cs[m] end
			k = j - 1
		else
			out[#out + 1] = MIRROR[cs[k]] or cs[k]
			k = k - 1
		end
	end
	return table.concat(out)
end

-- display form of a (possibly multi-line) string: unchanged unless the language is Hebrew
function M.visual(s)
	if not M.rtl() or s == nil or s == "" then return s end
	local lines = {}
	for line in (s .. "\n"):gmatch("(.-)\n") do lines[#lines + 1] = visual_line(line) end
	return table.concat(lines, "\n")
end

M.visual_line = visual_line

-- word wrap in logical order to at most `width` characters per line (lines joined with \n)
function M.wrap(s, width)
	local lines, cur = {}, ""
	for word in s:gmatch("%S+") do
		if cur == "" then
			cur = word
		elseif M.len(cur) + 1 + M.len(word) <= width then
			cur = cur .. " " .. word
		else
			lines[#lines + 1] = cur
			cur = word
		end
	end
	if cur ~= "" then lines[#lines + 1] = cur end
	return table.concat(lines, "\n")
end

return M
