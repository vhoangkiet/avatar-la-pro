#!/usr/bin/env python3
"""Declare missing varNN locals as static fields, then refine their types
iteratively from javac diagnostics.

Usage: fix_missing_vars.py <src_dir> <files_list> <classpath> [max_rounds]
Prints error count each round.
"""
import re, subprocess, sys, pathlib, collections

SRC = pathlib.Path(sys.argv[1])
FILES = sys.argv[2]
CP = sys.argv[3]
ROUNDS = int(sys.argv[4]) if len(sys.argv) > 4 else 8
OUT = pathlib.Path('/tmp/fixvars_build')

ERR_MISS = re.compile(r'^(.+\.java):(\d+): error: cannot find symbol')
ERR_INCOMPAT = re.compile(r'^(.+\.java):(\d+): error: incompatible types: (\S+) cannot be converted to (\S+)')
ERR_DEREF = re.compile(r'^(.+\.java):(\d+): error: (int|boolean|byte|short|char) cannot be dereferenced')

def compile_all():
    OUT.mkdir(parents=True, exist_ok=True)
    r = subprocess.run(['javac', '--release', '8', '-encoding', 'UTF-8', '-Xmaxerrs', '100000',
                        '-cp', CP, '-d', str(OUT), '@' + FILES],
                       capture_output=True, text=True)
    return r.stdout + r.stderr

def error_count(log):
    return len(re.findall(r'error:', log))

def main():
    log = compile_all()
    print('initial errors:', error_count(log))
    lines = log.splitlines()
    # 1) collect missing variable names per file
    missing = collections.defaultdict(set)
    for idx, line in enumerate(lines):
        m = ERR_MISS.match(line)
        if not m:
            continue
        # next lines: symbol: variable varNN
        for j in range(idx + 1, min(idx + 4, len(lines))):
            sm = re.search(r'symbol:\s+variable\s+(var\d+)', lines[j])
            if sm:
                missing[m.group(1)].add(sm.group(1))
                break
    total = sum(len(v) for v in missing.values())
    print(f'files with missing vars: {len(missing)}, vars: {total}')
    # 2) declare them as Object fields
    typed = {}  # (file, var) -> type
    for f, names in missing.items():
        p = pathlib.Path(f)
        text = p.read_text()
        decls = ''.join(f'   private static Object {n};\n' for n in sorted(names))
        # insert after first class/interface brace line
        m = re.search(r'^(public |final |abstract )*(class|interface) [\w$]+[^\{]*\{', text, re.M)
        if not m:
            continue
        text = text[:m.end()] + '\n' + decls + text[m.end():]
        p.write_text(text)
    # 3) refine types from diagnostics
    for rnd in range(ROUNDS):
        log = compile_all()
        cnt = error_count(log)
        print(f'round {rnd}: errors {cnt}')
        lines = log.splitlines()
        changes = 0
        wanted = collections.defaultdict(set)  # (file,var) -> types
        for idx, line in enumerate(lines):
            m = ERR_INCOMPAT.match(line)
            if not m:
                continue
            f, src_t, dst_t = m.group(1), m.group(3), m.group(4)
            # find var name in the source line excerpt (next line contains code with ^)
            code = lines[idx + 1] if idx + 1 < len(lines) else ''
            for v in re.findall(r'var\d+', code):
                wanted[(f, v)].add(dst_t)
            for v in re.findall(r'var\d+', line):
                wanted[(f, v)].add(dst_t)
        for (f, v), types in wanted.items():
            p = pathlib.Path(f)
            if not p.exists():
                continue
            text = p.read_text()
            for t in types:
                if t in ('Object', 'java.lang.Object'):
                    continue
                pat = re.compile(r'(private static )Object( ' + re.escape(v) + r';)')
                if pat.search(text) and (f, v) not in typed:
                    text = pat.sub(lambda m: m.group(1) + t + m.group(2), text, count=1)
                    typed[(f, v)] = t
                    changes += 1
            p.write_text(text)
        if changes == 0:
            print('no changes, stop')
            break
    log = compile_all()
    print('final errors:', error_count(log))

if __name__ == '__main__':
    main()
