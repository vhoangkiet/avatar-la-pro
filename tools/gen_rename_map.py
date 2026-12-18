#!/usr/bin/env python3
"""Generate field/method rename map between original jar classes and recompiled src classes.

Usage: gen_rename_map.py <orig_members.txt> <new_members.txt> <out.tsv>
Member dump format (tools/DumpAll.java):
  <internalName>\t<F|M>\t<name>\t<descriptor>

Matching per class: (1) same name + canonical descriptor, (2) zip remaining by
canonical descriptor group, (3) same-name fallback (descriptor changed).
Canonicalises the exception helper a(Exception|IOException|InterruptedException)->RuntimeException.
"""
import re, collections, sys

def norm_owner(n):
    return n[7:] if n.startswith('avatar/') else n

def norm_desc(d):
    return re.sub(r'L([A-Za-z0-9_/$]+);',
                  lambda m: 'L' + m.group(1) + ';' if '/' in m.group(1) else 'Lavatar/' + m.group(1) + ';', d)

def load(path):
    d = collections.defaultdict(lambda: {'F': [], 'M': []})
    for line in open(path):
        p = line.rstrip('\n').split('\t')
        if len(p) != 4:
            continue
        o, k, n, desc = p
        d[norm_owner(o)][k].append((n, norm_desc(desc)))
    return d

def canon(name, desc):
    if name == 'a' and re.match(r'^\(Ljava/lang/(Exception|IOException|InterruptedException);\)Ljava/lang/(Exception|IOException|InterruptedException);$', desc):
        return desc[:desc.index(')') + 1] + 'Ljava/lang/RuntimeException;'
    return desc

def main():
    orig = load(sys.argv[1]); new = load(sys.argv[2]); out_path = sys.argv[3]
    rows = []
    for cls in sorted(set(orig) & set(new)):
        onw = cls if '/' in cls else 'avatar/' + cls
        for kind in ('F', 'M'):
            o = list(orig[cls][kind]); n = list(new[cls][kind])
            o_matched = [False] * len(o); n_matched = [False] * len(n); pairs = []
            for i, (on, od) in enumerate(o):
                for j, (nn, nd) in enumerate(n):
                    if not n_matched[j] and on == nn and canon(on, od) == canon(nn, nd):
                        pairs.append((i, j)); o_matched[i] = True; n_matched[j] = True; break
            og = collections.defaultdict(list); ng = collections.defaultdict(list)
            for i, (on, od) in enumerate(o):
                if not o_matched[i]: og[canon(on, od)].append(i)
            for j, (nn, nd) in enumerate(n):
                if not n_matched[j]: ng[canon(nn, nd)].append(j)
            for desc in og:
                if desc in ng:
                    for i, j in zip(og[desc], ng[desc]):
                        pairs.append((i, j)); o_matched[i] = True; n_matched[j] = True
            og2 = collections.defaultdict(list); ng2 = collections.defaultdict(list)
            for i, (on, od) in enumerate(o):
                if not o_matched[i]: og2[on].append(i)
            for j, (nn, nd) in enumerate(n):
                if not n_matched[j]: ng2[nn].append(j)
            for nm in og2:
                if nm in ng2:
                    for i, j in zip(og2[nm], ng2[nm]):
                        pairs.append((i, j)); o_matched[i] = True; n_matched[j] = True
            for i, j in pairs:
                on, od = o[i]; nn, nd = n[j]
                rows.append((onw, kind, on, od, nn, nd))
    with open(out_path, 'w') as f:
        for r in rows:
            f.write('\t'.join(r) + '\n')
    print(f'wrote {len(rows)} mappings to {out_path}')

if __name__ == '__main__':
    main()
