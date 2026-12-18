#!/usr/bin/env python3
"""Normalise unbalanced trailing braces after decompile fixes.

Uses a proper scanner (strings/comments handled sequentially) to count braces.
If more '}' than '{': drop trailing '}'-only lines until balanced.
If more '{': append closing braces. Only touches the file end.

Usage: fix_braces.py <src_dir>
"""
import sys, pathlib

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
            out.append(text[i:j])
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

def balance(s):
    m = mask_literals(s)
    return m.count('{') - m.count('}')

def fix(path):
    text = path.read_text()
    bal = balance(text)
    if bal == 0:
        return 0
    if bal > 0:
        text += '\n' + '}\n' * bal
        path.write_text(text)
        return bal
    lines = text.splitlines(keepends=True)
    removed = 0
    while bal < 0 and lines:
        k = len(lines) - 1
        while k >= 0 and lines[k].strip() == '':
            k -= 1
        if k < 0 or lines[k].strip() != '}':
            break
        del lines[k]
        removed += 1
        bal += 1
    path.write_text(''.join(lines))
    return -removed

def main():
    root = pathlib.Path(sys.argv[1])
    total = 0
    for p in sorted(root.rglob('*.java')):
        n = fix(p)
        if n:
            print(f'{p}: {n}')
            total += 1
    print('files fixed', total)

if __name__ == '__main__':
    main()
