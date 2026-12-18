#!/usr/bin/env python3
"""Fix Vineflower constructor-resugar failures.

Pattern (same method):
    A = new C;
    B = A;
    ...
    B./* $VF: Unable to resugar constructor */<init>(args);

Rewrite:
    A = null;
    B = A;                      (unchanged)
    ...
    A = new C(args);
    B = A;

Usage: fix_resugar.py <src_dir>
"""
import re, sys, pathlib

ALLOC = re.compile(r'^(\s*)(\w+) = new (\w+);\s*$')
ALLOC_TYPED = re.compile(r'^(\s*)([\w\[\]\.]+) (\w+) = new (\w+);\s*$')
ALIAS = re.compile(r'^(\s*)(\w+) = (\w+);\s*$')
INITC = re.compile(r'^(\s*)(\w+)\./\* \$VF: Unable to resugar constructor \*/<init>\((.*)\);\s*$')

def split_args(s):
    # top-level comma split, respecting (), [], {}, <>, strings
    parts, depth, cur, instr = [], 0, [], False
    for ch in s:
        if instr:
            cur.append(ch)
            if ch == '"':
                instr = False
            continue
        if ch == '"':
            instr = True
            cur.append(ch)
        elif ch in '([{<':
            depth += 1
            cur.append(ch)
        elif ch in ')]}>':
            depth -= 1
            cur.append(ch)
        elif ch == ',' and depth == 0:
            parts.append(''.join(cur).strip())
            cur = []
        else:
            cur.append(ch)
    if cur:
        parts.append(''.join(cur).strip())
    return parts

def fix_file(path):
    lines = path.read_text().splitlines(keepends=True)
    changed = 0
    i = 0
    while i < len(lines):
        m = INITC.match(lines[i].rstrip('\n'))
        if not m:
            i += 1
            continue
        indent, B, args = m.group(1), m.group(2), m.group(3)
        # search backwards for "B = A;"
        j = i - 1
        A = None
        while j >= 0:
            ma = ALIAS.match(lines[j].rstrip('\n'))
            if ma and ma.group(2) == B:
                A = ma.group(3)
                break
            j -= 1
        if A is not None:
            # search backwards from j for "A = new C;"
            k = j - 1
            C = None
            while k >= 0:
                mc = ALLOC.match(lines[k].rstrip('\n'))
                if mc and mc.group(2) == A:
                    C = mc.group(3)
                    alloc_indent = mc.group(1)
                    break
                k -= 1
            if C is None:
                i += 1
                continue
            lines[k] = f"{alloc_indent}{A} = null;\n"
            lines[i] = (f"{indent}{A} = new {C}({args});\n"
                        f"{indent}{B} = {A};\n")
            changed += 1
            i += 1
            continue
        # variant: direct init: "T A = new C;" ... "A.<init>(args);"
        k = i - 1
        C = None
        while k >= 0:
            mc = ALLOC_TYPED.match(lines[k].rstrip('\n'))
            if mc and mc.group(3) == B:
                C = mc.group(4)
                typ, alloc_indent = mc.group(2), mc.group(1)
                break
            k -= 1
        if C is None:
            i += 1
            continue
        lines[k] = f"{alloc_indent}{typ} {B} = null;\n"
        lines[i] = f"{indent}{B} = new {C}({args});\n"
        changed += 1
        i += 1
    if changed:
        path.write_text(''.join(lines))
    return changed

def main():
    root = pathlib.Path(sys.argv[1])
    total = 0
    for p in root.rglob('*.java'):
        n = fix_file(p)
        if n:
            print(f'{p}: fixed {n}')
            total += n
    print(f'total fixed {total}')

if __name__ == '__main__':
    main()
