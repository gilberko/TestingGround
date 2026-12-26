"""Conjugation rules for the Random Sentences data (Palestinian "P", Lebanese "L"), in the app's arabizi."""
import re

PERSONS = ["1s", "2m", "2f", "2p", "3m", "3f", "1p", "3p"]
WHO = {"1s": "I", "2m": "you, m", "2f": "you, f", "2p": "you, pl", "3m": "he / it", "3f": "she / it", "1p": "we", "3p": "they"}
OBJ = {"1s": "me", "2m": "you, m", "2f": "you, f", "2p": "you, pl", "3m": "him / it", "3f": "her / it", "1p": "us", "3p": "them"}
POSS = {"1s": "my", "2m": "your, m", "2f": "your, f", "2p": "your, pl", "3m": "his / its", "3f": "her / its", "1p": "our", "3p": "their"}
VOW = "aeiou"
LONG = {"a": "aa", "i": "ii", "u": "uu", "e": "ii", "o": "uu"}

# consonants written with two letters count as one
def units(s):
    return re.findall(r"kh|gh|sh|.", s)

def is_v(u): return u in VOW
def ends_v(s): return s[-1] in VOW

def leb(s):
    """Palestinian short i/u -> Lebanese e/o (long vowels and ei stay)."""
    s = re.sub(r"(?<![iea])i(?!i)", "e", s)
    return re.sub(r"(?<![uo])u(?!u)", "o", s)

def leb_i(s):
    """Only i -> e; u stays."""
    return re.sub(r"(?<![iea])i(?!i)", "e", s)

def sync(core):
    """Drop the short vowel before the last consonant: fakkir -> fakkr."""
    u = units(core)
    if u[-4:-2] == ["2", "2"]: return core       # wa22i3i, not wa223i
    if len(u) >= 3 and not is_v(u[-1]) and u[-2] in "ieuo" and not is_v(u[-3]):
        return "".join(u[:-2] + u[-1:])
    return core

def past_parts(spec, d):
    """spec: p3[,p1[,p3f stem]] -> (p1 stem, 3m, stem before -at/-u)"""
    a = spec.split(",")
    p3 = a[0]
    p1 = a[1] if len(a) > 1 and a[1] else None
    pf = a[2] if len(a) > 2 and a[2] else None
    u = units(p3)
    if p1 is None:
        if re.fullmatch(r".*aa.", p3) and len(u) == 4: raise ValueError("hollow verb needs p1: " + p3)
        if len(u) == 5 and u[1] in "ie" and u[3] in "ie" and not is_v(u[4]):
            p1 = u[0] + u[2] + u[3] + u[4]
        elif p3[-1] == "a": p1 = p3[:-1] + "ei"
        elif len(u) >= 3 and u[-1] == u[-2]: p1 = p3 + "ei"
        else: p1 = p3
    if pf is None:
        if len(u) == 5 and u[1] in "ie" and u[3] in "ie": pf = sync(p3)
        elif p3[-1] == "a": pf = p3[:-1]
        elif d == "P" and re.fullmatch(r"i(kh|gh|sh|[^aeiou]){2}a(kh|gh|sh|[^aeiou])a(kh|gh|sh|[^aeiou])", p3): pf = "".join(u[:-2] + u[-1:])
        elif p3[-1] in "ie": pf = p3[:-1] + "y"
        else: pf = p3
    return p1, p3, pf

def t_end(p1, d):
    if d == "L" and not ends_v(p1) and not p1.endswith("l"):
        u = units(p1)
        nv = sum(1 for x in u if is_v(x))
        if nv == 1: return p1 + "et"
    return p1 + "t"

def past(spec, d):
    p1, p3, pf = past_parts(spec, d)
    i, u, at = ("i", "u", "at") if d == "P" else ("e", "o", "et")
    t = t_end(p1, d)
    return {"1s": t, "2m": t, "2f": p1 + "t" + i, "2p": p1 + "t" + u, "3m": p3, "3f": pf + at, "1p": p1 + "na",
            "3p": (p3 if units(p3)[-2] == "a" and units(p3)[-4:-3] == ["a"] else pf) + u}

def pres_core(spec):
    typ, core = spec.split(".")
    ss = None
    if ":" in core: core, ss = core.split(":")
    return typ, core, ss

def subj(spec, d):
    """Present without b-."""
    typ, core, ss = pres_core(spec)
    i, u = ("i", "u") if d == "P" else ("e", "o")
    pre = {"i": ("a", "ti", "yi", "ni"), "e": ("e", "te", "ye", "ne"), "C": ("a" if d == "P" else "", "t", "y", "n"),
           "a": ("a", "ta", "ya", "na"), "u": ("u", "tu", "yu", "nu"), "o": ("o", "to", "yo", "no"),
           "aa": ("aa", "taa", "yaa", "naa"), "ija": ("aa", "ti", "yi", "ni"), "uu": ("aw" if d == "P" else "uu", "tuu", "yuu", "nuu"), "ii":("ii","tii","yii","nii")}[typ]
    if core[-1] in "aie": fs, pl = core[:-1] + i, core[:-1] + u
    else:
        if ss is None:
            uu = units(core)
            if d == "L": ss = sync(core)
            elif typ in ("aa",) or (typ == "C" and "ii" not in core[-3:]): ss = sync(core)
            else: ss = core
        fs, pl = ss + i, ss + u
    return {"1s": pre[0] + core, "2m": pre[1] + core, "2f": pre[1] + fs, "2p": pre[1] + pl,
            "3m": pre[2] + core, "3f": pre[1] + core, "1p": pre[3] + core, "3p": pre[2] + pl}

def b_one(p, s, d):
    if s == "aaji": return "baaji"
    if p in ("3m", "3p"):
        if d == "P":
            if s.startswith("yi") and not s.startswith("yii"): return "bi" + s[2:]
            if s.startswith("yuu"): return "b" + s[1:]
        if s[1] in VOW: return "b" + s
        return "bi" + s[1:]
    if p == "1p" and d == "L": return "m" + s
    return "b" + s

def bpres(spec, d):
    return {p: b_one(p, s, d) for p, s in subj(spec, d).items()}

def imper(spec, d, over=None):
    if over:
        a = over.split(",")
        i, u = ("i", "u") if d == "P" else ("e", "o")
        if len(a) == 1: a = [a[0], a[0] + i if not ends_v(a[0]) else a[0][:-1] + i, a[0] + u if not ends_v(a[0]) else a[0][:-1] + u]
        return dict(zip(("2m", "2f", "2p"), a))
    typ, core, _ = pres_core(spec)
    s = subj(spec, d)
    out = {}
    for p in ("2m", "2f", "2p"):
        f = s[p][1:]                    # drop t-
        if typ in ("i", "e") :
            f = f[1:]                   # bare core
            u = units(f)
            if core[0] == "t" and len(units(core)) > 4: pass
            elif d == "P": f = ("u" if re.search(r"(?<!u)u[^aeiou]+$", core) else "i") + f
            elif p == "2m" and len(u) == 4 and is_v(u[2]) and not is_v(u[3]): f = u[0] + u[1] + u[2] * 2 + u[3]
            elif len(u) == 4 and is_v(u[3]) and not is_v(u[2]):       # ktbe -> ktebe
                f = u[0] + u[1] + "e" + u[2] + u[3]
            elif core[-1] in VOW or len(units(core)) > 4: f = "e" + f if core[-1] in VOW else f
        out[p] = f
    return out

SUF = {
    "P": {"1s": "i", "2m": "ak", "2f": "ik", "2p": "kum", "3m": "o", "3f": "ha", "1p": "na", "3p": "hum"},
    "L": {"1s": "i", "2m": "ak", "2f": "ik", "2p": "kon", "3m": "o", "3f": "a", "1p": "na", "3p": "on"},
}
SUFV = {
    "P": {"1s": "y", "2m": "k", "2f": "ki", "2p": "kum", "3m": "", "3f": "ha", "1p": "na", "3p": "hum"},
    "L": {"1s": "y", "2m": "k", "2f": "ki", "2p": "kon", "3m": "", "3f": "ha", "1p": "na", "3p": "hon"},
}

def obj(form, vform, p, d):
    """Attach a direct object. vform = the form used before an ending that starts with a vowel."""
    if ends_v(form):
        s = "ni" if p == "1s" else SUFV[d][p]
        return form[:-1] + (LONG[form[-1]] if not form.endswith(LONG[form[-1]]) else form[-1]) + s
    s = "ni" if p == "1s" else SUF[d][p]
    if s == "ha": return form + ("a" if form[-1] in "td" else "ha")
    return (vform if s[0] in VOW else form) + s

DAT = {"P": {"1s": "li", "2m": "lak", "2f": "lik", "2p": "lkum", "3m": "lo", "3f": "lha", "1p": "lna", "3p": "lhum"},
       "L": {"1s": "li", "2m": "lak", "2f": "lik", "2p": "lkon", "3m": "lo", "3f": "la", "1p": "lna", "3p": "lon"}}

def dat(form, p, d, tform=False, short=None):
    """Attach -l- + person (to / for someone)."""
    s = DAT[d][p]
    if ends_v(form): return form[:-1] + LONG[form[-1]] + s
    if tform:
        base = re.sub(r"et$", "t", form) if d == "L" else form
        return base + ("i" if d == "P" else "e") + ("l" if s[1] in VOW else "") + s
    if short: form = short
    else: form = re.sub(r"(aa|ii|uu)(kh|gh|sh|[^aeiou])$", lambda m: m.group(1)[0] + m.group(2), form)
    if form[-1] == "l": return form + s                  # 2al + lna -> 2allna
    return form + (("i" if d == "P" else "e") if s[1] not in VOW else "") + s

def neg(form):
    if ends_v(form): return form[:-1] + (LONG[form[-1]]) + "sh"
    u = units(form)
    return form + ("ish" if len(u) > 1 and not is_v(u[-2]) else "sh")

def verb_v(tense, p, form, spec, d):
    """Form used before a vowel-initial object."""
    if tense == "past":
        if p in ("1s", "2m") : return re.sub(r"et$", "t", form) if d == "L" else form
        if p == "3m" and not ends_v(form):
            pf = past_parts(spec, d)[2]
            return pf
        return form
    if p in ("2m", "3m", "3f", "1p", "1s") and not ends_v(form):
        typ, core, ss = pres_core(spec)
        full = subj(spec, d)
        s = full["2f"][:-1]
        t = full["2m"]
        # replace the core at the end of the form
        k = 0
        while k < min(len(s), len(t)) and s[k] == t[k]: k += 1
        tail_t, tail_s = t[k:], s[k:]
        if tail_t and form.endswith(tail_t): return form[: -len(tail_t)] + tail_s
    return form

# ---- nouns ----
HEAVY = ("7", "3", "kh", "gh", "S", "D", "T", "Z", "2")

def noun_poss(sg, fem_t, p, d, stem=None):
    if stem:                              # explicit stem before any ending
        if ends_v(stem):
            s = SUFV[d][p]
            if stem.endswith("ei"): s = {"1s": "yy", "3m": "h"}.get(p, s)
            return stem + s
        s = SUF[d][p]
        u = units(stem)
        if s[0] not in VOW and u[-1] == "y" and not is_v(u[-2]) and u[-2] not in ("y", "2"):   # 7aky + na -> 7akiina
            return stem[:-1] + "ii" + s
        if s[0] not in VOW and len(u) > 2 and not is_v(u[-1]) and not is_v(u[-2]) and u[-1] != u[-2] and u[-1] != "y" and (u[-1] != "t" or d == "L" and u[-2] != "kh"):
            stem = "".join(u[:-1]) + (("u" if "u" in stem else "i") if d == "P" else "e") + u[-1]
        if s == "ha" and stem[-1] in "td": s = "a"
        return stem + s
    if fem_t:
        b = sg[:-1]
        if ends_v(b) and False: pass
        s = SUF[d][p]
        ev = "i" if d == "P" else "e"
        if s[0] in VOW:
            u = units(b)
            if len(u) > 2 and not is_v(u[-1]) and not is_v(u[-2]) and u[-1] != u[-2]:
                ins = "u" if d == "P" and "u" in b and "uu" not in b else ev
                b = "".join(u[:-1]) + ins + u[-1]
            return b + "t" + s
        if s == "ha": s = "a"
        return b + ev + "t" + s
    if ends_v(sg): return sg[:-1] + LONG[sg[-1]] + SUFV[d][p]
    s = SUF[d][p]
    u = units(sg)
    if s[0] in VOW:
        if len(u) >= 5 and u[-2] in "ie" and u[-3] not in VOW and u[-4] == "a" and u[-5] == "a":
            return "".join(u[:-2] + u[-1:]) + s
        return sg + s
    if len(u) > 2 and u[-1] in "lrnm" and not is_v(u[-2]) and u[-1] != u[-2]:
        ins = ("u" if "u" in sg else "i") if d == "P" else "e"
        sg = "".join(u[:-1]) + ins + u[-1]
    elif s == "ha" and sg[-1] in "td": s = "a"
    return sg + s

def noun_dual(sg, fem_t, d):
    if fem_t:
        return re.sub("(ak|ik|o)$", "", noun_poss(sg, True, "2m", d)) + "ein"
    if ends_v(sg): return sg[:-1] + LONG[sg[-1]] + "yein"
    return sg + "ein"

def noun_construct(sg, d): return sg[:-1] + ("it" if d == "P" else "et")

def adj_forms(m, f=None, pl=None):
    e = lambda b: b + ("a" if b.endswith(HEAVY) else "e")
    if m.endswith("u") or m.endswith("o"): b = m[:-1] + "w"; ff = b + "e"
    elif m.endswith("i") or (m.endswith("e") ): b = m[:-1] + "iyy"; ff = b + "e"
    else:
        u = units(m); b = m
        if len(u) >= 5 and u[-2] in "ieu" and u[-3] not in VOW and (is_v(u[-4]) or (u[-3] == u[-4]) or not is_v(u[-4])): b = "".join(u[:-2] + u[-1:])
        ff = e(b)
    return m, f or ff, pl or b + "iin"
