"""Adds verb meanings, nouns, adjectives, adverbs and conjunction types to app/src/main/assets/sentences.json.

The sentences, verbs, prepositions, conjunctions and notes live in sentences.json itself;
everything else comes from the word lists in this folder. Safe to run again after editing
either one. Fails when a word is neither explained nor in ignore.txt, or a list line is unused.
"""
import json
import re
import sys
from collections import defaultdict
from pathlib import Path

sys.stdout.reconfigure(encoding="utf-8")
HERE = Path(__file__).parent
ASSET = HERE.parents[1] / "app/src/main/assets/sentences.json"
WORD = re.compile(r"\w+(?:-\w+)*")
GENDERS = {"m": ("o", "masculine"), "f": ("a", "feminine"),
           "c": ("o / a", "masculine for a man, feminine for a woman"),
           "mp": ("os", "masculine, used in the plural"), "fp": ("as", "feminine, used in the plural")}
AGREEMENT = {"ms": "Masculine singular", "fs": "Feminine singular",
             "mp": "Masculine plural", "fp": "Feminine plural"}
errors = []


def lines(name):
    for raw in (HERE / name).read_text(encoding="utf-8").splitlines():
        if raw.strip() and not raw.startswith("#"):
            yield raw, raw.split("|")


def ids(text):
    return [int(i) for i in text.split(",")]


def find(pt, form, start=0):
    m = re.compile(r"(?<!\w)" + re.escape(form) + r"(?!\w)", re.I).search(pt, start)
    return m or re.compile(re.escape(form), re.I).search(pt, start)


class Senses:
    """key -> value, where a value given for one sentence wins over the general one."""

    def __init__(self):
        self.general, self.special, self.used = {}, {}, set()

    def add(self, key, value, where, raw):
        for k in [(key, i) for i in where] if where else [key]:
            table = self.special if where else self.general
            if k in table:
                errors.append(f"duplicate: {raw}")
            table[k] = value

    def get(self, key, sid):
        for table, k in ((self.special, (key, sid)), (self.general, key)):
            if k in table:
                self.used.add(k)
                return table[k]
        return None

    def report(self, name):
        for k in [*self.general, *self.special]:
            if k not in self.used:
                errors.append(f"unused in {name}: {k}")


verbs, nouns, adverbs, conjunctions = Senses(), Senses(), Senses(), Senses()
phrases, adjectives = defaultdict(list), defaultdict(list)
for raw, p in lines("verbs.txt"):
    verbs.add(p[0], p[1], ids(p[2]) if len(p) > 2 else [], raw)
for raw, p in lines("nouns.txt"):
    article, gender = GENDERS[p[2]]
    # Months take no article
    months = "janeiro março abril maio junho setembro novembro dezembro".split()
    singular = p[1] if p[1] in months else f"{article} {p[1]}"
    for form in p[0].split(","):
        nouns.add(form, {"singular": singular, "gender": gender, "meaning": p[3]},
                  ids(p[4]) if len(p) > 4 else [], raw)
for raw, p in lines("adverbs.txt"):
    entry = {"type": p[1], "meaning": p[2]}
    if " " in p[0]:
        for i in ids(p[3]):
            phrases[i].append((p[0], entry, p[-1] == "+"))
    else:
        adverbs.add(p[0], entry, ids(p[3]) if len(p) > 3 else [], raw)
for raw, p in lines("conjunctions.txt"):
    conjunctions.add(p[0], p[1], ids(p[2]) if len(p) > 2 else [], raw)
for raw, p in lines("adjectives.txt"):
    if len(p) != 6:
        errors.append(f"bad line: {raw}")
        continue
    adjectives[int(p[0])].append(p[1:])
ignored = {w for raw, _ in lines("ignore.txt") for w in raw.split()}

sentences = json.loads(ASSET.read_text(encoding="utf-8"))
out = []
for s in sentences:
    pt, sid = s["pt"], s["id"]
    covered = set()
    for kind in ("verbs", "prepositions", "conjunctions"):
        for e in s.get(kind, []):
            at = 0
            for part in e["form"].split(" ... "):
                m = find(pt, part, at)
                covered.update(range(m.start(), m.end()))
                at = m.end()
    for v in s["verbs"]:
        v.pop("meaning", None)
        meaning = verbs.get(v["infinitive"], sid)
        if meaning is None:
            errors.append(f"{sid}: verb {v['infinitive']}")
        v["meaning"] = meaning
    for c in s.get("conjunctions", []):
        c["type"] = conjunctions.get(c["form"].lower(), sid)
        if c["type"] is None:
            errors.append(f"{sid}: conjunction {c['form']}")
    found_n, found_a, found_r = [], [], []
    keep_nouns = set()
    for form, entry, keep in phrases.pop(sid, []):
        m = find(pt, form)
        if not m:
            errors.append(f"{sid}: phrase {form}")
            continue
        found_r.append((m.start(), {"form": m.group(), **entry}))
        (keep_nouns if keep else covered).update(range(m.start(), m.end()))
    for form, masc, agr, meaning, who in adjectives.pop(sid, []):
        m = next((m for m in WORD.finditer(pt) if m.group().lower() == form and m.start() not in covered), None)
        if not m:
            errors.append(f"{sid}: adjective {form}")
            continue
        covered.update(range(m.start(), m.end()))
        why = AGREEMENT[agr] + (": " if who.startswith("used ") else ". Describes ") + who + "."
        if masc.endswith(("e", "l", "z")) or masc in ("melhor", "impopular"):
            why += " Same form for masculine and feminine."
        elif masc in ("prestes", "só"):
            why = f"Describes {who}." + (" This adjective never changes." if masc == "prestes" else "")
        found_a.append((m.start(), {"form": m.group(), "masculine": masc, "meaning": meaning, "why": why}))
    for m in WORD.finditer(pt):
        if m.start() in covered:
            continue
        form, low = m.group(), m.group().lower()
        in_phrase = m.start() in keep_nouns
        noun = nouns.get(low, sid)
        adverb = None if in_phrase else adverbs.get(low, sid)
        if noun and adverb:
            # A sense tied to this sentence decides between a noun and an adverb
            if (low, sid) in nouns.special:
                adverb = None
            else:
                noun = None
        if noun:
            found_n.append((m.start(), {"form": form, **noun}))
        elif adverb:
            # Type "-": here the word is a determiner or pronoun, not an adverb
            if adverb["type"] != "-":
                found_r.append((m.start(), {"form": form, **adverb}))
        elif not in_phrase and low not in ignored:
            errors.append(f"{sid}: {form} in {pt}")
    ordered = {k: s[k] for k in ("id", "level", "pt", "en", "verbs")}
    for key, found in (("nouns", found_n), ("adjectives", found_a), ("adverbs", found_r)):
        unique = []
        for _, e in sorted(found, key=lambda f: f[0]):
            if e not in unique:
                unique.append(e)
        if unique:
            ordered[key] = unique
    for key in ("prepositions", "conjunctions", "note"):
        if s.get(key):
            ordered[key] = s[key]
    out.append(ordered)

for table, name in ((verbs, "verbs"), (nouns, "nouns"), (adverbs, "adverbs"),
                    (conjunctions, "conjunctions")):
    table.report(name)
errors += [f"no such sentence: {i}" for i in [*phrases, *adjectives]]
if errors:
    sys.exit("\n".join(errors) + f"\n{len(errors)} problems, nothing written")
ASSET.write_text("[\n" + ",\n".join(json.dumps(s, ensure_ascii=False, separators=(",", ":")) for s in out) + "\n]\n",
                 encoding="utf-8", newline="\n")
for key in ("verbs", "nouns", "adjectives", "adverbs", "conjunctions"):
    print(key, sum(len(s.get(key, [])) for s in out))
