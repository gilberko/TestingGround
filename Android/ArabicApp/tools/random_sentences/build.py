"""Builds app/src/main/assets/random_sentences_*.txt from the hand-written sentences and the lexicon.
usage: python build.py P|L [--todo] [--review LEVEL]"""
import re, sys, os, collections
import morph as M
sys.stdout.reconfigure(encoding="utf-8")
from lexicon import VERBS, rd, HERE

D = sys.argv[1]
NAME = {"P": "palestinian", "L": "lebanese"}[D]
PRE = {"P": "pal", "L": "leb"}[D]
PP = M.PERSONS

IDX = collections.defaultdict(list)      # arabizi word -> analyses
def add(_w, **a):
    if a not in IDX[_w]: IDX[_w].append(a)

# ---------- verbs ----------
for k, v in VERBS[D].items():
    T = {"past": M.past(v["past"], D), "subj": M.subj(v["pres"], D), "pres": M.bpres(v["pres"], D), "imp": M.imper(v["pres"], D, v["imp"] or None)}
    v["T"] = T
    for t, forms in T.items():
        for p, f in forms.items():
            tf = t == "past" and p in ("1s", "2m")
            base = dict(kind="v", key=k, t=t, p=p, base=f)
            add(f, **base)
            vf = M.verb_v(t, p, f, v["pres"] if t != "past" else v["past"], D)
            for o in PP:
                if o[0] == p[0] == "2" and t != "imp": continue
                if o == p == "1s": add(M.dat(f, o, D, tf), suf="dat", o=o, **base)
                if o[0] == p[0] == "1": continue
                if o[0] == p[0] == "3" and False: continue
                add(M.obj(f, vf, o, D), suf="obj", o=o, **base)
                add(M.dat(f, o, D, tf), suf="dat", o=o, **base)
            add(M.neg(f), suf="neg", **base)

# ---------- nouns ----------
RANK = {}
def load(n):
    out = [l for l in rd(n + ".txt")]
    if D == "L" and n != "misc":        # Lebanese vowels for the shared words; the plain form stays valid too
        sh = []
        for l in out:
            f = l.split("|")
            for fn in (M.leb, M.leb_i):
                g = [fn(f[0])] + f[1:]
                for i in (3, 4, 5) if n == "nouns" else (2, 3):
                    if len(g) > i: g[i] = fn(g[i])
                if g != f or (fn is M.leb_i and sh and sh[-1][1].split("|")[0] == f[0]): sh.append((fn is M.leb_i, "|".join(g)))
        sh.sort(key=lambda x: x[0])
        for l in out: RANK[l.split("|")[0]] = 0
        for r, l in sh: RANK[l.split("|")[0]] = 1 + r
        out += [l for _, l in sh]
    x = n + "_" + PRE + ".txt"
    if os.path.exists(os.path.join(HERE, x)):
        ex = rd(x); out += ex
        for l in ex: RANK[l.split("|")[0]] = 3
    return [(l.split("|") + [""] * 6)[:6] for l in out]

NOUN = {}
for sg, gl, g, pl, stem, plstem in load("nouns"): NOUN[sg] = dict(sg=sg, gl=gl, g=g, pl=pl, stem=stem, plstem=plstem)
for sg, n in NOUN.items():
    ft = n["g"] == "f" and sg[-1] in "ae" and n["stem"] != "-"
    n["ft"] = ft
    add(sg, kind="n", key=sg, form="sg")
    pls = [x for x in n["pl"].split("/") if x and x != "-"]
    for x in pls:
        if x != sg: add(x, kind="n", key=sg, form="pl", w=x)
    if ft: add(M.noun_construct(sg, D), kind="n", key=sg, form="con")
    if n["g"] in "mf": add(M.noun_dual(sg, ft, D), kind="n", key=sg, form="dual")
    for o in PP:
        add(M.noun_poss(sg, ft, o, D, n["stem"] if n["stem"] not in ("", "-") else None), kind="n", key=sg, form="sg", o=o)
        for x in pls:
            if x != sg: add(M.noun_poss(x, False, o, D, n["plstem"] or None), kind="n", key=sg, form="pl", w=x, o=o)

# ---------- adjectives and participles ----------
for m, gl, f, pl, vk, _ in load("adjs"):
    a, b, c = M.adj_forms(m, f or None, pl or None)
    inf = dict(kind="a", key=m, gl=gl, v=vk, m=a, f=b, pl=c)
    for fm, w in (("m", a), ("f", b), ("pl", c)):
        add(w, form=fm, **inf)
        if vk and f != "=":
            for o in PP:
                w2 = M.obj(w, M.sync(w), o, D) if fm != "f" else M.noun_poss(w, True, o, D)
                add(w2, form=fm, o=o, base=w, **inf)

# ---------- small closed classes ----------
MISC = {}
for w, gl, pos, *_ in load("misc"):
    MISC[w] = (gl, pos); add(w, kind="m", key=w, gl=gl, pos=pos)

def tab(s): return dict(zip(PP, s.split()))
PREP = {"P": {
    "ma3": ("with", tab("ma3i ma3ak ma3ik ma3kum ma3o ma3ha ma3na ma3hum")),
    "la": ("to / for", tab("ili ilak ilik ilkum ilo ilha ilna ilhum")),
    "3ala": ("on", tab("3alayy 3aleik 3aleiki 3aleikum 3alei 3aleiha 3aleina 3aleihum")),
    "fi": ("in", tab("fiyyi fiik fiiki fiikum fii fiiha fiina fiihum")),
    "min": ("from", tab("minni minnak minnik minkum minno minha minna minhum")),
    "3an": ("about", tab("3anni 3annak 3annik 3ankum 3anno 3anha 3anna 3anhum")),
    "3ind": ("at / with", tab("3indi 3indak 3indik 3indkum 3indo 3inda 3inna 3indhum")),
    "bein": ("between", tab("beini beinak beinik beinkum beino beinha beinna beinhum")),
    "beinaat": ("between, among", tab("beinaati beinaatak beinaatik beinaatkum beinaato beinaatha beinaatna beinaathum")),
    "2uddaam": ("in front of", tab("2uddaami 2uddaamak 2uddaamik 2uddaamkum 2uddaamo 2uddaamha 2uddaamna 2uddaamhum")),
    "wara": ("behind, after", tab("waraay waraak waraaki waraakum waraa waraaha waraana waraahum")),
    "ta7t": ("under", tab("ta7ti ta7tak ta7tik ta7tkum ta7to ta7ta ta7tna ta7thum")),
    "foo2": ("above, over", tab("foo2i foo2ak foo2ik foo2kum foo2o foo2ha foo2na foo2hum")),
    "janb": ("next to", tab("janbi janbak janbik janbkum janbo janbha janbna janbhum")),
    "7awaleen": ("around", tab("7awalayy 7awaleik 7awaleiki 7awaleikum 7awalei 7awaleiha 7awaleina 7awaleihum")),
    "2abl": ("before", tab("2abli 2ablak 2ablik 2ablkum 2ablo 2ablha 2ablna 2ablhum")),
    "ba3d": ("after", tab("ba3di ba3dak ba3dik ba3dkum ba3do ba3da ba3dna ba3dhum")),
    "zayy": ("like", tab("zayyi zayyak zayyik zayykum zayyo zayyha zayyna zayyhum")),
    "mitil": ("like", tab("mitli mitlak mitlik mitilkum mitlo mitilha mitilna mitilhum")),
    "gheir": ("other than", tab("gheiri gheirak gheirik gheirkum gheiro gheirha gheirna gheirhum")),
    "biduun": ("without", None), "juwwa": ("inside", None), "barra": ("outside", None), "bala": ("without", None),
    "7asab": ("according to", None), "raghm": ("despite", None), "illa": ("except", None),
}, "L": {
    "ma3": ("with", tab("ma3i ma3ak ma3ik ma3kon ma3o ma3a ma3na ma3on")),
    "la": ("to / for", tab("eli elak elik elkon elo ela elna elon")),
    "3ala": ("on", tab("3layyi 3leik 3leiki 3leikon 3lei 3leiha 3leina 3leihon")),
    "bi": ("in / at", tab("fiyyi fiik fiiki fiikon fii fiiha fiina fiyon")),
    "men": ("from", tab("menni mennak mennik menkon menno menna menna mennon")),
    "3an": ("about", tab("3anni 3annak 3annik 3ankon 3anno 3anna 3anna 3annon")),
    "3end": ("at / with", tab("3ande 3andak 3andik 3andkon 3ando 3anda 3anna 3andon")),
    "bein": ("between", tab("beini beinak beinik beinkon beino beina beinna beinon")),
    "beinaat": ("between, among", tab("beinaati beinaatak beinaatik beinaatkon beinaato beinaata beinaatna beinaaton")),
    "2eddaam": ("in front of", tab("2eddaami 2eddaamak 2eddaamik 2eddaamkon 2eddaamo 2eddaama 2eddaamna 2eddaamon")),
    "wara": ("behind, after", tab("waraayi waraak waraaki waraakon waraa waraaha waraana waraahon")),
    "ta7et": ("under", tab("ta7ti ta7tak ta7tik ta7etkon ta7to ta7ta ta7etna ta7ton")),
    "foo2": ("above, over", tab("foo2i foo2ak foo2ik foo2kon foo2o foo2a foo2na foo2on")),
    "7add": ("next to", tab("7addi 7addak 7addik 7addkon 7addo 7adda 7addna 7addon")),
    "7awaleen": ("around", tab("7awalayyi 7awaleik 7awaleiki 7awaleikon 7awalei 7awaleiha 7awaleina 7awaleihon")),
    "2abel": ("before", tab("2abli 2ablak 2ablik 2abelkon 2ablo 2abla 2abelna 2ablon")),
    "ba3ed": ("after", tab("ba3di ba3dak ba3dik ba3edkon ba3do ba3da ba3edna ba3don")),
    "metel": ("like", tab("metli metlak metlik metelkon metlo metla metelna metlon")),
    "gheir": ("other than", tab("gheiri gheirak gheirik gheirkon gheiro gheira gheirna gheiron")),
    "bala": ("without", tab("balaayi balaak balaaki balaakon balaa balaaha balaana balaahon")),
    "juwwa": ("inside", None), "barra": ("outside", None),
    "7asab": ("according to", None), "raghm": ("despite", None), "ella": ("except", None), "kermaal": ("for, for the sake of", tab("kermaali kermaalak kermaalik kermaalkon kermaalo kermaala kermaalna kermaalon")),
}}[D]
PREPIDX = {}
for k, (g, t) in PREP.items():
    PREPIDX.setdefault(k, (k, None))
    for p, w in (t or {}).items(): PREPIDX.setdefault(w, (k, p))
if D == "L": PREPIDX["2abl"] = ("2abel", None)
PREPIDX["fii"] = ("fi" if D == "P" else "bi", "3m")

PSEUDO = {"P": {"biddi": ("biddi", "بدّ", "want", tab("biddi biddak biddik bidkum biddo bidda bidna bidhum")),
                "Saarl": ("Saarlo", "صارل", "it has been … for", tab("Saarli Saarlak Saarlik Saarlkum Saarlo Saarlha Saarlna Saarlhum")),
                "ba3d": ("ba3d-", "بعد", "still", tab("ba3dni ba3dak ba3dik ba3dkum ba3do ba3da ba3dna ba3dhum"))},
          "L": {"baddi": ("baddi", "بدّ", "want", tab("baddi baddak baddik baddkon baddo badda badna baddon")),
                "fiyyi": ("fiyyi", "في", "can", tab("fiyyi fiik fiiki fiikon fii fiiha fiina fiyon")),
                "Sarl": ("Sarlo", "صرل", "it has been … for", tab("Sarli Sarlak Sarlik Sarlkon Sarlo Sarla Sarlna Sarlon")),
                "ba3d": ("ba3d-", "بعد", "still", tab("ba3dni ba3dak ba3dik ba3dkon ba3do ba3da ba3dna ba3don"))}}[D]
PSIDX = {w: (k, p) for k, x in PSEUDO.items() for p, w in x[3].items()}

INNO = {"P": {"inno": ("that", "in"), "la2anno": ("because", "la2an"), "ka2anno": ("as if", "ka2an")},
        "L": {"enno": ("that", "en"), "la2anno": ("because", "la2an"), "ka2anno": ("as if", "ka2an")}}[D]
CONJ = {}; INNOTAB = {}
for k, (g, b) in INNO.items():
    t = dict(zip(PP, [b + x for x in (("ni nak nik nkum no nha na nhum" if D == "P" else "ni nak nik nkon no na na non").split())]))
    INNOTAB[k] = t
    CONJ[k] = (g, k, None)
    for p, w in t.items():
        if w not in CONJ: CONJ[w] = (g, k, p)
if D == "P": CONJ["innkum"] = ("that", "inno", "2p"); INNOTAB["inno"]["2p"] = "innkum"
for l in rd("conj.txt"):
    f = l.split("|")
    if len(f) > 2 and f[2] and D not in f[2]: continue
    if f[0] not in CONJ: CONJ[f[0]] = (f[1], f[0], None)
PHR = sorted([k for k in CONJ if " " in k], key=lambda x: -len(x.split()))

# ---------- adverbs ----------
# adverbs.txt: phrase|meaning|type|dialects|mode|contexts
# mode "=": explained only as an adverb; "+": its nouns and prepositions are still explained too.
# The words are written without a leading w- (and). contexts: "in:a b;c d" = only inside these words, "not:a b;c d" = never inside them.
ADVTYPE = {"time": "of time", "duration": "of time (how long)", "frequency": "of frequency (how often)", "place": "of place", "manner": "of manner (how)",
           "degree": "of degree (how much)", "certainty": "of certainty (how sure)", "focus": "that points at one part of the sentence", "sentence": "about the whole sentence"}
ADV = []
for l in rd("adverbs.txt"):
    f = (l.split("|") + [""])[:6]
    if D in f[3]:
        how, _, cx = f[5].partition(":")
        if f[2] not in ADVTYPE or f[4] not in ("=", "+") or how not in ("", "in", "not"): raise SystemExit("bad adverb line: " + l)
        ADV.append(dict(k=f[0].split(), gl=f[1], type=f[2], own=f[4] == "=", how=how, cx=[c.split() for c in cx.split(";") if c], n=0))
ADV.sort(key=lambda a: -len(a["k"]))

def find_adverb(L0, i):
    """The longest adverb that starts at word i, or None. L0: the words without w- / fa-."""
    def inside(c, k):
        return any(c[j:j + len(k)] == k and i >= j and L0[i - j:i - j + len(c)] == c for j in range(len(c)))
    for a in ADV:
        if L0[i:i + len(a["k"])] == a["k"] and (not a["how"] or any(inside(c, a["k"]) for c in a["cx"]) == (a["how"] == "in")):
            a["n"] += 1
            return a

ARTS = "l|t|T|d|D|s|S|sh|n|r|z|Z|j|kh"
V = "i" if D == "P" else "e"
RART = re.compile(r"^(%s)(%s)$" % (V, ARTS))
RCON = re.compile(r"^(b%s|la|3a|ha)(%s)$" % (V if D == "P" else "[ei]", ARTS))

def split(tok):
    """bis-suu2 -> (['b','il'], 'suu2')"""
    ps = tok.split("-"); out = []
    for x in ps[:-1]:
        m = RCON.match(x)
        if x in ("w", "fa", "b", "la", "3a", "ka", "bi"): out.append({"bi": "b", "3a": "3ala"}.get(x, x))
        elif m: out += [{"bi": "b", "be": "b", "la": "la", "3a": "3ala", "ha": "hal"}[m.group(1)]] + ([] if m.group(1) == "ha" else ["art"])
        elif RART.match(x) or (D == "L" and (x in ("le", "l") or re.fullmatch(ARTS, x))): out.append("art")
        else: raise ValueError("prefix? " + tok)
    return out, ps[-1], (ps[-2] if len(ps) > 1 else "")

ENG_IRR = {"be": ("am", "are", "is"), "have": ("have", "have", "has")}
def en3(base):
    out = []
    for i, part in enumerate(base.split(", ")):
        w = part.split(" ", 1); h = w[0]
        if h == "be": h = "is"
        elif re.search(r"(s|sh|ch|x|o)$", h): h += "es"
        elif re.search(r"[^aeiou]y$", h): h = h[:-1] + "ies"
        else: h += "s"
        out.append(" ".join([h] + w[1:]))
    return ", ".join(out)
def row(forms, skip=()): return " · ".join("%s (%s)" % (forms[p], M.WHO[p]) for p in PP if p in forms and p not in skip)

BASEP = {"past": {"1s": "-t", "2m": "-t", "2f": "-ti", "2p": "-tu", "3f": "-at", "1p": "-na", "3p": "-u"},
         "pres": {"1s": "a-", "2m": "t-", "2f": "t- … -i", "2p": "t- … -u", "3m": "y-", "3f": "t-", "1p": "n-", "3p": "y- … -u"}}
if D == "L":
    BASEP["past"].update({"2f": "-te", "2p": "-to", "3f": "-et", "3p": "-o"})
    BASEP["pres"].update({"1s": "(no person letter, or e- / a-)", "2f": "t- … -e", "2p": "t- … -o", "3p": "y- … -o"})

TRIG = {"ra7": "future"}
def want_after(prev, d): return prev

KAAN = "kaan" if D == "P" else "keen"
class Err(Exception): pass

def sufv_name(o): return M.OBJ[o]

def ending(full, stem):
    k = 0
    while k < min(len(full), len(stem)) and full[k] == stem[k]: k += 1
    return full[k:]

def verb_item(a, ar, az, ctx):
    v = VERBS[D][a["key"]]; t, p = a["t"], a["p"]; f = a["base"]
    who = M.WHO[p]
    if t == "past":
        name = "past, %s" % who
        how = ("the past form for he / it, with no ending (also the dictionary form)" if p == "3m" else "past stem + %s (%s)" % (BASEP["past"][p], who))
        if ctx["kaan"] and a["key"] not in ("kaan", "keen"): name = "past after %s (had done / would have done), %s" % (KAAN, who)
        forms = v["T"]["past"]; lab = "Past"
    elif t == "imp":
        name = "command, to %s" % {"2m": "a man", "2f": "a woman", "2p": "a group"}[p]
        how = "the you-form without b- and t-"
        forms = v["T"]["imp"]; lab = "Command"
    else:
        lead = BASEP["pres"][p]
        if t == "pres":
            bb = "m- (used instead of b-)" if D == "L" and p == "1p" else "b-"
            name = "present, %s" % who
            if ctx["prev"] == "3am": name = "happening right now (3am + present), %s" % who
            how = "%s + %s (%s)" % (bb, lead, who) if not lead.startswith("(") else "b- + the verb, with no person letter for I (or e- / a-)"
            forms = v["T"]["pres"]; lab = "Present"
        else:
            pv = ctx["prev"]
            how = "%s (%s), without b-" % (lead, who) if not lead.startswith("(") else "No person letter for I (or e- / a-), without b-"
            if pv == "ra7": name = "future (ra7 + verb), %s" % who
            elif pv == "3am": name = "happening right now (3am + verb), %s" % who
            elif pv in ("ma", "la", "wala") and p[0] == "2" and not ctx["subord"]: name = "negative command (don't …), to %s" % who
            elif ctx["kaan"] and pv in ("kaanform",): name = "used to / was …ing (%s + verb), %s" % (KAAN, who)
            elif pv in ("yalla", "2uum"): name = "suggestion (let's …), %s" % who
            elif pv and (SUBJ_TRIG(pv) or pv in PSIDX): name = "form without b- (after %s), %s" % (ctx["pw"], who)
            else: name = "form without b- (because of the word before it), %s" % who
            forms = v["T"]["subj"]; lab = "Without b-"
    dform = v["T"]["past"]["3m"]
    s = "**%s** — **%s** — %s: %s. %s. From **%s** %s = to %s." % (
        ar, az, name, eng_gloss(v, t, p, name), how[0].upper() + how[1:], dform, v["ar"], v["base"].replace("oneself", "yourself"))
    extra = [lab + ": " + row(forms)]
    if a.get("suf") == "neg":
        s += " The ending **-sh** goes with ma and strengthens the \"not\": %s + -sh; without it the meaning is the same." % f
    if a.get("suf") in ("obj", "dat"):
        o = a["o"]
        tf = t == "past" and p in ("1s", "2m")
        if a["suf"] == "obj":
            vf = M.verb_v(t, p, f, v["pres"] if t != "past" else v["past"], D)
            mk = lambda q: M.obj(f, vf, q, D)
            e = "ni" if o == "1s" else (M.SUFV if M.ends_v(f) else M.SUF)[D][o]
            if o == "3m" and M.ends_v(f): d = "%s with its last vowel made long = %s" % (f, M.OBJ[o])
            else: d = "%s + -%s (%s)" % (f, e, M.OBJ[o])
            note = ""
            if M.ends_v(f) and o != "3m": note = "; the last vowel of %s gets longer before the ending" % f
            elif e == "ha" and f[-1] in "td": note = "; the h of -ha drops in speech"
            elif not M.ends_v(f) and vf != f and e[0] in "aio" and not (D == "L" and tf): note = "; a short vowel of %s drops when the ending is added" % f
            s += " Object: **%s**%s." % (d, note); olab = "With other objects"
        else:
            mk = lambda q: M.dat(f, q, D, tf)
            s += " Object: **%s + -l- (to / for) + %s**%s." % (f, M.OBJ[o], "; a short helping vowel comes before the -l-" if tf else "")
            olab = "To / for others"
        skip = [q for q in PP if q[0] == p[0] and q[0] in "12"] + [q for q in PP if (p[0] == "1" and q[0] == "1")]
        if t == "imp": skip += ["2m", "2f", "2p"]
        extra.append(olab + ": " + " · ".join("%s (%s)" % (mk(q), M.OBJ[q]) for q in PP if q not in skip))
    return s + "".join(" >> " + x for x in extra)

def eng_gloss(v, t, p, name):
    who = {"1s": "I", "2m": "you", "2f": "you", "2p": "you all", "3m": "he / it", "3f": "she / it", "1p": "we", "3p": "they"}[p]
    b = v["base"].split(", ")[0].replace("oneself", "yourself"); ps = v["pst"].split(", ")[0]
    if t == "imp": return "\"%s!\"" % b
    if t == "past":
        if v["pst"].startswith("was") and p in ("2m", "2f", "2p", "1p", "3p"): ps = re.sub("^was", "were", ps)
        return "\"%s %s\"" % (who, ps)
    if name.startswith("future"): return "\"%s will %s\"" % (who, b)
    if name.startswith("negative"): return "\"don't %s\"" % b
    if t == "subj": return "\"(that) %s %s\"" % (who, en3(b) if p in ("3m", "3f") else re.sub("^be ", "am " if p == "1s" else "are ", b))
    if p[0] == "3" and p != "3p": return "\"%s %s\"" % (who, en3(b))
    if b.startswith("be "): b = ("am" if p == "1s" else "are") + b[2:]
    return "\"%s %s\"" % (who, b)

GEN = {"m": "masculine", "f": "feminine", "pl": "plural"}
def noun_item(a, ar, az, pre):
    n = NOUN[a["key"]]; sg = n["sg"]; fm = a["form"]; o = a.get("o")
    s = "**%s** — **%s** — %s (%s" % (ar, az, n["gl"], GEN[n["g"]])
    w = a.get("w", sg)
    if fm == "sg" and n["pl"] and n["pl"] != "-": s += "; plural %s" % n["pl"].split("/")[0]
    if fm == "pl": s += "), here in the plural: %s is the plural of %s" % (w, sg)
    elif fm == "dual": s += "), here in the dual (two of them): %s + -ein%s" % (sg, "; the ة is pronounced t" if n["ft"] else "")
    elif fm == "con": s += "), joined to the noun after it (\"… of …\"), so the ة is pronounced t: %s → %s" % (sg, M.noun_construct(sg, D))
    else: s += ")"
    ext = []
    if "art" in pre: s += ", with %s- (the)%s" % ("il" if D == "P" else "el", "")
    if "hal" in pre: s += ", with hal- (this / that / these)"
    if o:
        if fm == "sg":
            st = n["stem"] if n["stem"] not in ("", "-") else None
            mk = lambda q: M.noun_poss(sg, n["ft"], q, D, st)
        else: mk = lambda q: M.noun_poss(w, False, q, D, n["plstem"] or None)
        e = (M.SUFV if M.ends_v(w) and not (n["ft"] and fm == "sg") and not n["stem"] else M.SUF)[D][o]
        if fm == "sg" and n["stem"] and M.ends_v(n["stem"]): w, e = n["stem"], M.SUFV[D][o]
        why = "; the ة turns into t before an ending" if n["ft"] and fm == "sg" else ""
        s += ". Ending: **%s + -%s (%s)**%s" % (w, e, M.POSS[o], why) if e else ". Ending: **%s with a long last vowel (%s)**" % (w, M.POSS[o])
        ext.append("Other endings: " + " · ".join("%s (%s)" % (mk(q), M.POSS[q]) for q in PP if q != o))
    return s + "." + "".join(" >> " + x for x in ext)

def adj_item(a, ar, az, pre):
    inv = a["m"] == a["f"]
    lab = {"m": "masculine", "f": "feminine", "pl": "plural"}[a["form"]]
    if a["v"]: kind = "participle (a verb form used like an adjective)" if a["v"] else ""
    elif inv: kind = "comparative (more / most), the same for everyone"
    else: kind = "adjective"
    if inv and a["gl"].startswith("="): kind = "adjective that doesn't change"
    s = "**%s** — **%s** — %s: %s" % (ar, az, a["gl"].lstrip("="), kind + ("" if inv else ", " + lab))
    if a["v"] and a["v"] in VERBS[D]: s += ". From the verb %s (to %s)" % (a["v"], VERBS[D][a["v"]]["base"])
    if a.get("o"):
        s += ". Object: **%s + the ending for \"%s\"**" % (a["base"], M.OBJ[a["o"]])
    ext = [] if inv else ["Forms: %s (m) · %s (f) · %s (pl)" % (a["m"], a["f"], a["pl"])]
    if a.get("o"):
        mk = (lambda q: M.obj(a["base"], M.sync(a["base"]), q, D)) if a["form"] != "f" else (lambda q: M.noun_poss(a["base"], True, q, D))
        ext.append("With other objects: " + " · ".join("%s (%s)" % (mk(q), M.OBJ[q]) for q in PP if q != a["o"]))
    return s + "." + "".join(" >> " + x for x in ext)

PUNA = "،؟.:!؛,\"«»"
def words(s, p): return [w.strip(p) for w in s.split() if w.strip(p)]

def pick(c, w, ann, eng, W, i, L):
    """Choose one analysis; raise if it isn't certain."""
    if w in ann or L[i] in ann:
        t = ann.get(w) or ann.get(L[i]); used.add(w); used.add(L[i])
        def ok(a):
            for x in t.split("."):
                if x in ("1s", "2m", "2f", "2p", "3m", "3f", "1p", "3p"):
                    if a.get("p") != x: return False
                elif x in ("imp", "past", "pres", "subj"):
                    if a.get("t") != x: return False
                elif x in ("n", "a", "m", "v"):
                    if a["kind"] != x: return False
                elif x in ("obj", "dat", "plain"):
                    if (a.get("suf") or "plain") != x: return False
                elif x == "noend":
                    if a.get("o"): return False
                elif x in ("sg", "pl", "dual", "con"):
                    if a.get("form") != x: return False
                elif a["key"] != x: return False
            return True
        c2 = [a for a in c if ok(a)]
        if not c2: raise Err("annotation %s:%s fits nothing %s" % (w, t, [(a["kind"], a["key"], a.get("t"), a.get("p")) for a in c]))
        c = c2
    else:
        hard = [a for a in c if not (a["kind"] == "v" and (a["t"] == "imp" or (a["t"] == "subj" and a["p"] == "1s")))]
        if any(a["kind"] in "na" for a in hard): c = [a for a in hard if a["kind"] in "na"] if all(a["kind"] in "na" or a.get("suf") for a in hard) else hard
        elif {a["t"] for a in c if a["kind"] == "v"} == {"past", "imp"}: c = [a for a in c if a["t"] == "past"]
    na = [a for a in c if a["kind"] in "na"]
    if D == "L" and len(na) > 1:         # prefer the Lebanese entry over a converted Palestinian one
        top = max(RANK.get(a["key"], 0) for a in na)
        c = [a for a in c if a["kind"] not in "na" or RANK.get(a["key"], 0) == top]
        if all(a["kind"] == "a" for a in c) and len({(a["key"], a["form"], a.get("o")) for a in c}) == 1: c = c[-1:]
    if len(c) > 1:                       # plain form beats a form with an ending
        q = [a for a in c if not a.get("o") and a.get("form") != "con"]
        if q: c = q
    if len(c) > 1 and c[0]["kind"] == "n" and all(a["kind"] == "n" and a["key"] == c[0]["key"] for a in c): c = c[:1]
    if len(c) > 1 and any(a["kind"] == "m" for a in c): c = [a for a in c if a["kind"] == "m"][:1]
    vs = all(a["kind"] == "v" for a in c)
    if len(c) > 1 and vs:
        prev = L[i - 1] if i else ""
        trig = SUBJ_TRIG(prev) or any(SUBJ_TRIG(x) for x in L[max(0, i - 3):i])
        if len({a["t"] for a in c}) > 1:
            if {a["t"] for a in c} == {"subj", "imp"}:
                c = [a for a in c if a["t"] == ("subj" if trig else "imp")]
            elif "past" in {a["t"] for a in c}:
                if prev in ("ra7", "3am") or SUBJ_TRIG(prev): c = [a for a in c if a["t"] != "past"] or c
        if len({a["key"] for a in c}) == 1 and len(c) > 1:
            ps = {a["p"] for a in c}
            if {a["t"] for a in c} == {"imp"} and ps == {"2m", "2f"}: c = [a for a in c if a["p"] == "2m"]; ps = {"2m"}
            if len({a.get("o") for a in c}) == 1:
                yy = re.search(r"\b(you|You|Don't)\b", eng); ii = re.search(r"\b(I|I'm|I'd|I've|I'll)\b", eng); she = re.search(r"\b(she|She|her|Her|it|It)\b", eng)
                yq = eng.rstrip().endswith("?")
                if ps == {"1s", "2m"} and bool(yy) != bool(ii): c = [a for a in c if a["p"] == ("2m" if yy else "1s")]
                elif ps == {"2m", "2f", "3f"} and ("inti" in L[:i] or "enti" in L[:i]): c = [a for a in c if a["p"] == "2f"]
                elif ps in ({"2m", "3f"}, {"2m", "2f", "3f"}):
                    if L[:i].count("inta") or L[:i].count("enta"): c = [a for a in c if a["p"] == "2m"]
                    elif "hiyye" in L[:i]: c = [a for a in c if a["p"] == "3f"]
                    elif not yy: c = [a for a in c if a["p"] == "3f"]
            if len(c) > 1 and {a["p"] for a in c} == {"3m", "3p"}: pass
    if len(c) > 1:
        # same reading twice (for example he-object vs. they-subject)
        raise Err("ambiguous %s %s" % (w, [".".join(str(a.get(x)) for x in ("kind", "key", "t", "p", "form", "suf", "o") if a.get(x)) for a in c][:6]))
    return c[0]

ST = set("ra7 3am laazim lezim mumkin 2abl ma yalla 7atta la khalli laazem barke eza badal biduun inno 3ashaan ta kermel balki yimkin yemkin mafruuD Daruuri 7a22ak".split())
def SUBJ_TRIG(x):
    x = x.split("-")[-1]
    return x in ST or x in PSIDX or any(a["kind"] == "v" and a["key"] in ("ballash", "Saar", "7abb", "kaan", "2idir", "2eder", "7aawal", "2arrar", "khalla", "t3allam", "raa7", "nisi", "nese", "3irif", "3eref") for a in IDX.get(x, []))

LOG = []; used = set(); TODO = collections.Counter(); ERR = []
def explain(line, where):
    global used
    f = (line.split("|") + ["", ""])[:5]
    ar, az, en, ann_s, note = f
    if len(line.split("|")) > 5: raise Err("too many fields")
    A = words(ar, PUNA); L = words(az, "?,.!:;\"")
    if len(A) != len(L): raise Err("word count %d Arabic / %d arabizi: %s | %s" % (len(A), len(L), ar, az))
    ann, pg = {}, {}
    for x in re.split(r",(?=[^,()=:]+[=:])", ann_s):
        if not x: continue
        m = re.match(r"([^=:]+)([=:])(.*)", x)
        (pg if m.group(2) == "=" else ann)[m.group(1).strip()] = m.group(3).strip()
    force = {k: v[-2:] for k, v in pg.items() if v[-3:-2] == "@"}
    pg = {k: v[:-3] if k in force else v for k, v in pg.items()}
    used = set(); pused = set()
    vb, nn, av, pp, cc, other = [], [], [], [], [], []
    L0 = [re.sub("^(w|fa)-", "", t) for t in L]; covered = -1    # last word of the adverb phrase being read
    you = set()
    n = len(L); skip = set(); S = []
    for t in L: S.append(split(t))
    def put(lst, x):
        if x not in lst: lst.append(x)
    def prep(k, arw, azw, per, combined=None):
        dflt, tb = PREP.get(k) or ("in / at", None)
        if k == "b": dflt = "in / at"
        if k == "3ala" and combined: dflt = "to"
        g = dflt
        cand = [azw, k] + (["bi"] if k == "b" else [])
        if k == "fi" or k == "bi": cand += ["b"] if D == "L" else []
        for c in cand:
            if c in pg: g = pg[c]; pused.add(c); break
        if per:
            pr = re.sub("your, ", "you, ", M.OBJ[per])
            put(pp, "**%s** — **%s** — %s (%s) + the ending for \"%s\". >> With other endings: %s" % (
                arw, azw, k if k != "la" else "la-", g, pr, " · ".join("%s (%s)" % (w, M.OBJ[p]) for p, w in tb.items() if p != per)))
        elif combined: put(pp, "**%s** — **%s** — %s = %s." % (arw, azw, combined, g))
        else: put(pp, "**%s** — **%s** — %s.%s" % (arw, azw, g, " Takes endings: %s." % ", ".join(tb[p] for p in ("1s", "2m", "3m", "3f")) if tb else " Doesn't take endings here."))
    i = 0
    while i < n:
        pre, w, lastp = S[i]; a_ar, tok = A[i], L[i]
        # phrases acting as conjunctions
        hit = None
        for ph in PHR:
            k = ph.split()
            if i + len(k) <= n:
                seq = [L[i + j] for j in range(len(k))]
                seq0 = [re.sub("^(w|fa)-", "", seq[0])] + seq[1:]
                norm = [CONJ[x][1] if x in CONJ and " " not in x and CONJ[x][2] else x for x in seq0]
                if seq0 == k or norm == k: hit = (ph, k, seq); break
        if pre[:1] == ["w"]: put(cc, "**و** — **w-** — and / while. Attached to the next word; doesn't change.")
        if pre[:1] == ["fa"]: put(cc, "**فـ** — **fa-** — so / and so. Attached to the next word; doesn't change.")
        adv = find_adverb(L0, i) if i > covered else None
        if adv:
            m = len(adv["k"])
            ars = [re.sub("^[وف]", "", A[i]) if L0[i] != tok else A[i]] + A[i + 1:i + m]
            put(av, "**%s** — **%s** — %s. %s %s." % (" ".join(ars), " ".join([L0[i]] + L[i + 1:i + m]), adv["gl"], "Adverb" if m == 1 and "-" not in L0[i] else "Used as an adverb", ADVTYPE[adv["type"]]))
            covered = i + m - 1
            if adv["own"]:
                for x in range(i, i + m): used.update((L[x], S[x][1])); pused.update([L[x], L0[x], S[x][1]] + S[x][0])
                i += m; continue
        if hit:
            ph, k, seq = hit
            put(cc, "**%s** — **%s** — %s." % (" ".join(A[i:i + len(k)]), " ".join(seq), CONJ[ph][0]))
            last = seq[-1]
            pused.update(seq + ["la", "min", "ma3", "b"])
            if last in CONJ and CONJ[last][2]: conj_end(cc, A[i + len(k) - 1], last)
            i += len(k); continue
        rest = [x for x in pre if x not in ("w", "fa")]
        stripped = re.sub("^(w|fa)-", "", tok)
        # prefixed prepositions
        for x in rest:
            if x in ("b", "la", "3ala", "ka"):
                nm = {"b": "b-", "la": "la-", "3ala": "3a- (short for 3ala)", "ka": "ka- (as)"}[x]
                nx = rest[rest.index(x) + 1:] 
                prep(x, a_ar, tok if not tok.startswith(("w-", "fa-")) else stripped, None, nm + (" + %s- (the)" % ("il" if D == "P" else "el") if "art" in nx else ""))
        ctxprev = L[i - 1].split("-")[-1] if i else ""
        if not rest and w in CONJ and w not in ann and stripped == w:
            g, k, p = CONJ[w]
            if p and k in INNOTAB: conj_end(cc, re.sub("^و", "", a_ar) if pre else a_ar, w)
            else: put(cc, "**%s** — **%s** — %s.%s" % (re.sub("^و", "", a_ar) if pre else a_ar, w, g, " Takes endings: %s." % ", ".join(INNOTAB[k][q] for q in ("1s", "2m", "3f", "3p")) if k in INNOTAB else " Doesn't change."))
            i += 1; continue
        arw = re.sub("^و", "", a_ar) if pre[:1] == ["w"] else (re.sub("^ف", "", a_ar) if pre[:1] == ["fa"] else a_ar)
        nxt = L[i + 1] if i + 1 < n else ""
        # pseudo verbs
        if not rest and w in PSIDX and w not in ann and (w not in PREPIDX or PSIDX[w][0] in ("ba3d",) and w in PREPIDX and w not in pg or PSIDX[w][0] == "fiyyi" and nxt.split("-")[-1] in IDX and any(a["kind"] == "v" and a["t"] == "subj" for a in IDX[nxt]) and w not in pg):
            k, p = PSIDX[w]; nm, arb, g, t = PSEUDO[k]
            note1 = {"want": "Not a real verb: it takes the endings of a noun, and a verb after it has no b-", "still": "ba3d + an ending = still", "can": "Not a real verb: bi- (in) with an ending; the verb after it has no b-"}.get(g, "Literally \"it became for …\"; used with a length of time")
            put(vb, "**%s** — **%s** — %s: \"%s\". %s. >> All persons: %s" % (arw, w, {"want": "want", "can": "can", "still": "still"}.get(g, "how long"), {"want": "%s want", "can": "%s can", "still": "%s … still"}.get(g, "it has been … for %s") % (M.WHO[p] if g in ("want", "can", "still") else M.OBJ[p]), note1, row(t)))
            if p[0] == "2": you.add(p)
            i += 1; continue
        if not rest and w in PREPIDX and w not in ann:
            k, p = PREPIDX[w]
            if w == "3anna" and "3anna" not in pg and re.search(r"\b(have|had)\b", en): k, p = "3end", "1p"
            if w in force: p = force[w]; k = "3end" if w == "3anna" else k
            three = D == "P" and k == "3ind" or D == "L" and k == "3end"
            if w == "fii" and not ({"fii", "fi"} & set(pg)):
                put(vb, "**%s** — **fii** — there is / there are. Doesn't change; negative: ma fii." % arw); i += 1; continue
            if three and p and k not in pg and w not in pg:
                put(vb, "**%s** — **%s** — have: \"%s %s\". Not a real verb: %s (at) + an ending. The past adds %s before it. >> All persons: %s" % (arw, w, M.WHO[p], "has" if p in ("3m", "3f") else "have", k, KAAN, row(PREP[k][1])))
            else: prep(k, arw, w, p)
            if p and p[0] == "2": you.add(p)
            i += 1; continue
        if stripped in ("il-yoom", "el-yoom"):
            if i > covered: put(other, stripped + " = " + ("the day" if L[i - 1] == "b-nafs" else "today (literally \"the day\")"))
            i += 1; continue
        c = IDX.get(w)
        if not c:
            TODO[w + "  [" + arw + "]"] += 1
            i += 1; continue
        if rest and any(x in ("art", "hal") or x in ("b", "la", "3ala") for x in rest) and w not in ann:
            cn = [a for a in c if a["kind"] != "v"]
            if cn and not (rest == ["la"]): c = cn
        a = pick(c, w, ann, en, S, i, L)
        if len(c) > 1 and "--log" in sys.argv and a["kind"] != "m" and w not in ann and tok not in ann:
            alt = {(z["kind"], z["key"], z.get("t"), z.get("p"), z.get("o")) for z in c}
            if len(alt) > 1 and (a["kind"] == "v" or any(z["kind"] != a["kind"] for z in c) or len({z["key"] for z in c}) > 1):
                LOG.append("%s:%d %s=%s.%s%s | %s" % (where[0][4:6], where[1], w, a["key"], ".".join(str(a[x]) for x in ("t", "p") if x in a) or a["kind"], ("+" + a["suf"] + a.get("o", "")) if a.get("suf") else ("+" + a["o"] if a.get("o") else ""), en))
        if a["kind"] == "v":
            pk = ""
            if i:
                q = L[i - 1]; pw = S[i - 1][1]
                pk = pw
                if any(z["kind"] == "v" and z["key"] in ("kaan", "keen") for z in IDX.get(pw, [])): pk = "kaanform"
            j = i - 1; kf = False
            while j >= 0 and j >= i - 2:
                if any(z["kind"] == "v" and z["key"] in ("kaan", "keen") for z in IDX.get(S[j][1], [])): kf = True
                j -= 1
            sub = any(CONJ.get(" ".join(L[max(0, i - 2):i])) or (" ".join(L[max(0, i - m):i]) in CONJ) for m in (2, 3)) or (i > 1 and (SUBJ_TRIG(L[i - 2]) and L[i - 2] not in ("bass",)))
            put(vb, verb_item(a, arw, w, dict(prev=pk, pw=L[i - 1] if i else "", kaan=kf, subord=sub)))
            if a["p"][0] == "2": you.add(a["p"])
            if a.get("o", "x")[0] == "2": you.add(a["o"])
        elif a["kind"] == "n":
            put(nn, noun_item(a, arw, stripped, rest))
            if a.get("o", "x")[0] == "2": you.add(a["o"])
        elif a["kind"] == "a": put(vb if a["v"] else nn, adj_item(a, arw, stripped, rest))
        elif a["pos"] == "v": put(vb, "**%s** — **%s** — %s." % (arw, w, a["gl"]))
        elif a["pos"] != "name" and i > covered: put(other, "%s = %s" % (w, a["gl"]))
        i += 1
    for k in pg:
        if k not in pused: raise Err("preposition gloss not used: " + k)
    for k in ann:
        if k not in used: raise Err("annotation not used: " + k)
    if not vb and re.search(r"\b(am|is|are)\b|'(s|m|re)\b", en): vb.append("No verb here: Arabic leaves out \"am / is / are\" in the present.")
    notes = [x for x in [note] if x]
    if you and "aid to" not in note:
        t = {frozenset(["2m"]): "Said to a man.", frozenset(["2f"]): "Said to a woman.", frozenset(["2p"]): "Said to a group."}.get(frozenset(you))
        if t: notes.append(t)
    if other: notes.append("Other words: " + " · ".join(other) + ".")
    j = " ;; ".join
    return [ar, az, en, j(vb), j(nn), j(av), j(pp), j(cc), j(notes)]

def conj_end(cc, arw, w):
    g, k, p = CONJ[w]
    x = "**%s** — **%s** — %s: %s + the ending for \"%s\". >> With other endings: %s" % (arw, w, g, k, M.OBJ[p] if p != "1s" else "I / me", " · ".join("%s (%s)" % (z, M.WHO[q]) for q, z in INNOTAB[k].items() if q != p))
    if x not in cc: cc.append(x)

if __name__ == "__main__":
    out = []
    for lv in ("a1", "a2", "b1", "b2", "c1"):
        p = "%s_%s.txt" % (PRE, lv)
        if not os.path.exists(os.path.join(HERE, p)): continue
        for no, l in enumerate(rd(p), 1):
            try: out.append([lv.upper()] + explain(l, (p, no)))
            except (Err, ValueError) as e: ERR.append("%s:%d %s" % (p, no, e))
    if "--log" in sys.argv: print("\n".join(LOG)); sys.exit()
    if "--review" in sys.argv:
        for o in out: print("\n".join(x for x in o if x).replace("**", ""), "\n")
        sys.exit()
    print(len(out), "ok", len(ERR), "errors", len(TODO), "unknown words")
    if "--todo" in sys.argv: print("   ".join(k for k, _ in sorted(TODO.items())))
    print("\n".join(ERR))
    unused = [" ".join(a["k"]) for a in ADV if not a["n"]]
    if unused: print("adverbs never found:", ", ".join(unused))
    if not ERR and not TODO:
        with open(os.path.join(HERE, "../../app/src/main/assets/random_sentences_%s.txt" % NAME), "w", encoding="utf-8", newline="\n") as fh:
            fh.write("\n".join("|".join(o) for o in out) + "\n")
        print("written")
