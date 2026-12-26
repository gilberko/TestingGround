"""Expands the annotated sentence files (a1..c1.txt) + lexicon.txt into the app asset.

Sentence line:  French with #tags|English|optional note
  word#n[:lemma]            noun          word#a[.f|.m|.ms|.mp|.fs|.fp]  adjective
  word#p / #c / #d          preposition / conjunction / adverb
  word#pn / #pa             article de after a negative / before an adjective
  word#pi / #pg             preposition before an infinitive / en + gerund
  word#TENSE:infinitive     verb (spaces in the infinitive written as _)
  [several words]#tag       multi-word form
  word#&                    first half of a split verb form, joined to the next verb
  ...=meaning~              overrides the lexicon meaning ("~" alone just ends a tag)
Run: python build.py
"""
import re, pathlib, sys
from collections import defaultdict
H = pathlib.Path(__file__).resolve().parent
OUT = H.parents[1] / "app/src/main/assets/random_sentences.txt"
T = dict(pr="present", pc="passé composé", im="imparfait", pqp="plus-que-parfait", fu="future (futur simple)",
  fp="near future (futur proche: aller + infinitive)", fa="future perfect (futur antérieur)", co="conditional (present)",
  cp="past conditional (conditionnel passé)", sp="present subjunctive", spa="past subjunctive", ip="imperative (command)",
  gd="gerund (gérondif: en + -ant)", pp="present participle", ps="passé simple (literary past)",
  pa="passé antérieur (literary)", rp="recent past (venir de + infinitive)", ri="recent past in the past (venait de + infinitive)",
  ifp="past infinitive", si="imperfect subjunctive (literary)", sq="pluperfect subjunctive (literary)")
T["if"] = "infinitive"
for k, v in dict(xpr="present", xpc="passé composé", xfu="future (futur simple)", xcp="past conditional", xsa="past subjunctive",
  xpa="past participle clause").items(): T[k] = v + ", passive"
T["xif"] = "infinitive, passive"; T["xip"] = "past infinitive, passive"
TAG = re.compile(r"(\[[^\]]+\]|[\w-]+)#(?:(&)|([a-z]+)(?:\.([mfsp]+))?(?::((?:[\w']|-(?!il\b|ce\b|nous\b|vous\b|toi\b|moi\b))+))?(?:=([^~|]*)~|~)?)")
lex = defaultdict(dict); afem = {}
sec = None
for l in (H/"lexicon.txt").read_text("utf-8").splitlines():
    if not l.strip(): continue
    if l[0] == "@": sec = l[1]; continue
    p = [x.strip() for x in l.split("|")]
    if p[0] in lex[sec]: print("dup lexicon", sec, p[0])
    if sec == "a":
        m, f = p[0].split(","); lex["a"][m] = p[1]; afem[m] = f
    else: lex[sec][p[0]] = p[1:]
miss = defaultdict(set); errs = []
def low(s): return s[0].lower() + s[1:]
def noun(form, lem):
    w = low(form); c = [lem.replace("_", " ")] if lem else [form, form[:-1], w, w[:-1] if w[-1] in "sx" else w, w[:-3]+"al" if w.endswith("aux") else w]
    for x in c:
        if x in lex["n"]: return x
    miss["n"].add(w)
def adj(form, ag, where):
    w = low(form); found = set()
    for m, f in afem.items():
        mp = {m[:-2]+"aux"} if m.endswith("al") else {m} if m[-1] in "sx" else {m+"s"}
        if m.endswith("eau"): mp = {m+"x"}
        if m == "final": mp = {"finals"}
        for code, forms in (("ms", {m}), ("fs", {f}), ("mp", mp), ("fp", {f+"s"})):
            if w in forms: found.add((m, code))
    for alt, base in (("bel","beau"),("nouvel","nouveau"),("vieil","vieux")):
        if w == alt: found.add((base, "ms"))
    if not found: miss["a"].add(w); return
    if ag: found = {x for x in found if all(ch in x[1] for ch in ag)}
    if len(found) != 1: errs.append(f"{where}: ambiguous adjective {form} {sorted(found)}"); return
    m, c = found.pop()
    return m, {"m":"masculine","f":"feminine"}[c[0]] + " " + {"s":"singular","p":"plural"}[c[1]]
out = []; n = {}
seen = set()
for lev in ("a1","a2","b1","b2","c1"):
    lines = [l for l in (H/(lev+".txt")).read_text("utf-8").splitlines() if l.strip()]; n[lev] = len(lines)
    for i, l in enumerate(lines, 1):
        w = f"{lev}:{i}"; p = l.split("|"); src = p[0]
        if len(p) not in (2, 3): errs.append(w+": fields")
        rows = []; aux = None; verbs = 0
        for mt in TAG.finditer(src):
            raw, amp, k, ag, lem, mean = mt.groups(); form = raw.strip("[]")
            if amp: aux = form; continue
            if k == "n":
                x = noun(form, lem)
                if x:
                    g, sg = lex["n"][x][0], x
                    if g.endswith("p"): sg, g = "plural only", g[:-1]
                    g = {"m":"masculine","f":"feminine","mf":"masculine or feminine"}[g]
                    rows.append(["N", form, sg, g, mean or lex["n"][x][1]])
            elif k == "a":
                x = adj(form, ag, w)
                if x: rows.append(["A", form, x[0], x[1], mean or lex["a"][x[0]]])
            elif k in ("p","c","d"):
                m = mean or lex[k].get(low(form), [None])[0]
                if not m: miss[k].add(low(form)); continue
                rows.append([k.upper(), form, m])
            elif k == "pi": rows.append(["P", form, "links to the infinitive that follows"])
            elif k == "pn": rows.append(["P", form, "any (article, not a preposition: un / du / des become de after a negative)"])
            elif k == "pa": rows.append(["P", form, "some (article, not a preposition: des becomes de before an adjective)"])
            elif k == "pg": rows.append(["P", form, "while / by (en + -ant)"])
            elif k in T and lem:
                verbs += 1; inf = lem.replace("_", " ")
                if re.match("s[e'] ?", inf) and not aux and (r := re.search(r"(?:\b(?:[mts]'|(?:me|te|se) ))$", src[:mt.start()], re.I)): form = r.group(0) + form
                m = mean or lex["v"].get(inf, [None])[0]
                if not m: miss["v"].add(inf); aux = None; continue
                rows.append(["V", (aux+" … " if aux else "")+form, inf, m, T[k]]); aux = None
            else: errs.append(f"{w}: bad tag {mt.group(0)}")
        s = TAG.sub(lambda m: m.group(1).strip("[]"), src)
        if "#" in s or "~" in s or "[" in s: errs.append(f"{w}: leftover {s}")
        if re.search(r"  |' | [,.]|^[a-zéàê]", s): errs.append(f"{w}: spacing {s}")
        if aux: errs.append(w+": dangling &")
        if not verbs: errs.append(w+": no verb")
        if s in seen: errs.append(w+": duplicate")
        seen.add(s)
        for art in re.findall(r"\b(?:du\b|des\b|de la\b|de l')", TAG.sub("", src), re.I):
            rows.append(["P", art, "some (article, not a preposition here)"])
        neg = re.search(r"\b(ne |n')(?:.*?)\bpas\b", s, re.I)
        if neg: rows.append(["D", neg.group(1).strip()+" … pas", "not"])
        uniq = []
        for r in rows:
            if r not in uniq: uniq.append(r)
        out.append("\n".join(["@"+lev.upper(), "S|"+s, "E|"+p[1]] + ["|".join(r) for r in sorted(uniq, key=lambda r: "NVAPCD".index(r[0]))] + (["T|"+p[2]] if len(p) == 3 else [])))
for e in errs: print(e)
for k in miss: print(f"MISSING {k} ({len(miss[k])}):", ", ".join(sorted(miss[k])))
print(n, sum(n.values()))
if errs or miss: sys.exit(1)
OUT.write_text("\n\n".join(out)+"\n", "utf-8", newline="\n")
print("wrote", OUT)
