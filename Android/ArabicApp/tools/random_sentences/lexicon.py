import re, os, morph as M
HERE = os.path.dirname(os.path.abspath(__file__))
def rd(n): return [l.rstrip("\n") for l in open(os.path.join(HERE, n), encoding="utf-8") if l.strip() and l[0] != "#"]
FIX = {}
def l_past(s):
    a = s.split(",")
    a[0] = re.sub(r"^i(?=[^aeiouj])", "", a[0]); a[0] = M.leb(a[0])
    if len(a) > 1 and a[1]:
        a[1] = re.sub(r"^i(?=[^aeiouj])", "", a[1])
        a[1] = re.sub(r"(?<![iu])[iu](?=[^aeiou]+$)", "e", a[1])
    if len(a) > 2: a[2] = M.leb(a[2])
    return ",".join(a)
def l_pres(s):
    t, c = s.split(".")
    return {"i": "e", "u": "o"}.get(t, t) + "." + re.sub("w$", "w", M.leb(c.split(":")[0]))
VERBS = {"P": {}, "L": {}}
for l in rd("verbs.txt"):
    f = (l.split("|") + [""] * 8)[:8]
    base, pst = f[3].split("/")[:2]
    key = f[0].split(",")[0]
    for D, pa, pr, im in (("P", f[0], f[1], f[6]), ("L", f[4] or l_past(f[0]), f[5] or l_pres(f[1]), f[7])):
        k = pa.split(",")[0]
        VERBS[D][k] = dict(key=k, past=pa, pres=pr, imp=im, ar=f[2], base=base, pst=pst)
for l in rd("verbs_leb.txt"):
    f = (l.split("|") + [""])[:5]
    k = f[0].split(",")[0]; b, p = f[3].split("/")
    VERBS["L"][k] = dict(key=k, past=f[0], pres=f[1], imp=f[4], ar=f[2], base=b, pst=p)
del VERBS["L"]["a3Ta"]
