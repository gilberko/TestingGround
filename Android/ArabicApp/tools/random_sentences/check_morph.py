"""Compares the engine with the hand-checked tables in ElaborateVerbsScreen.kt."""
import re, sys, morph as M
sys.path.insert(0, ".")
from lexicon import VERBS
src = open("../../app/src/main/java/com/example/arabicapp/screens/ElaborateVerbsScreen.kt", encoding="utf-8").read()
bad = tot = 0
for key, tr in re.findall(r'key = "(\w+)", tr = "([^"]+)"', src):
    blk = src[src.index('key = "%s"' % key):][:3500]
    k = tr.split(" ")[0]
    for d, D in (("Pal", "P"), ("Leb", "L")):
        v = VERBS[D].get(k)
        if not v: continue
        for lab, fn, sp in (("pres" + d, M.bpres, v["pres"]), ("subj" + d, M.subj, v["pres"]), ("past" + d, M.past, v["past"])):
            m = re.search(lab + r' = "([^"]+)"', blk)
            if not m: continue
            want = [w.replace("(e)", "") for w in m.group(1).split("|")]
            got = list(fn(sp, D).values())
            for w, g in zip(want, got):
                tot += 1
                if w != g and w != re.sub("et$", "t", g): bad += 1; print(D, k, lab, w, "!=", g)
print("compared", tot, "different", bad)
