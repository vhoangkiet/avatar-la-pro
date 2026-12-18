#!/usr/bin/env python3
"""Move `static { ... return; ... }` bodies into a private static method so the
`return` becomes legal. The static block is replaced by a call to it.

Usage: fix_static_return.py <src_dir>
"""
import sys, pathlib, re

def mask_literals(text):
    out = []
    i, n = 0, len(text)
    while i < n:
        c = text[i]
        if c == '"' or c == "'":
            q = c
            j = i + 1
            while j < n:
                if text[j] == '\\':
                    j += 2
                    continue
                if text[j] == q:
                    j += 1
                    break
                if text[j] == '\n':
                    break
                j += 1
            out.append(text[i:j] if j > i else q)
            i = j
        elif c == '/' and i + 1 < n and text[i+1] == '/':
            j = text.find('\n', i)
            j = n if j < 0 else j
            out.append(' ' * (j - i))
            i = j
        elif c == '/' and i + 1 < n and text[i+1] == '*':
            j = text.find('*/', i + 2)
            j = n if j < 0 else j + 2
            out.append(''.join('\n' if ch == '\n' else ' ' for ch in text[i:j]))
            i = j
        else:
            out.append(c)
            i += 1
    return ''.join(out)

def find_blocks(masked):
    """Yield (open_brace_idx, close_brace_idx) of each static initializer."""
    for m in re.finditer(r'\bstatic\s*\{', masked):
        start = m.end() - 1
        depth = 0
        i = start
        while i < len(masked):
            if masked[i] == '{': depth += 1
            elif masked[i] == '}':
                depth -= 1
                if depth == 0:
                    break
            i += 1
        yield start, i

def fix_file(path, counter):
    text = path.read_text()
    changed = 0
    while True:
        masked = mask_literals(text)
        target = None
        for s, e in find_blocks(masked):
            body = masked[s+1:e]
            if re.search(r'\breturn\s*;', body):
                target = (s, e)
                break
        if not target:
            break
        s, e = target
        body_text = text[s+1:e]
        name = f'initStatic{counter[0]}'
        counter[0] += 1
        replacement = f'{{\n      {name}();\n   }}\n\n   private static void {name}() {{{body_text}\n   }}'
        text = text[:s] + replacement + text[e+1:]
        changed += 1
    if changed:
        path.write_text(text)
    return changed

def main():
    root = pathlib.Path(sys.argv[1])
    counter = [0]
    total = 0
    for p in sorted(root.rglob('*.java')):
        n = fix_file(p, counter)
        if n:
            print(f'{p}: {n}')
            total += n
    print('total', total)

if __name__ == '__main__':
    main()
