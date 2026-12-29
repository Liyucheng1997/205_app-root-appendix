#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 extract_app.py 解码出的 APP 词典数据(web/data/app)切成网页按需加载的小文件。

用法:  python tools/extract_app.py --quiet && python tools/build_book.py && python tools/build_app.py
输出:  web/data/dict/
  meta.json            计数、考试位掩码
  w/<键>.json          单词(按前两个字母分片): 音标/释义/拆解/派生词
  x/<键>.json          单词的附加资料: 词源、英英、例句
  roots.json           词根词缀总表(不含单词列表)
  rw/<n>.json          每个词根下的单词列表(按 id//100 分片)
  pie.json             原始印欧语词根分组
  top.json             高频词根 / 前缀 / 后缀
  book2app.json        书里的词素 -> APP 词根 id
"""
import json
import os
import re
import shutil
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SRC = os.path.join(ROOT, 'web', 'data', 'app')
OUT = os.path.join(ROOT, 'web', 'data', 'dict')
BOOK = os.path.join(ROOT, 'web', 'data', 'book')

LEVELS = [[512, '高考'], [16, '四级'], [8, '六级'], [32, '考研'], [4, '专四'], [2, '专八'], [128, '托福'], [256, '雅思'], [64, 'GRE']]
EXAM = 1022
KIND = {1: 's', 2: 'r', 3: 'p', 0: 'r'}


def load(name):
    with open(os.path.join(SRC, name), encoding='utf-8') as f:
        return json.load(f)


def dump(rel, obj):
    p = os.path.join(OUT, rel)
    os.makedirs(os.path.dirname(p), exist_ok=True)
    with open(p, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, separators=(',', ':'))
    return os.path.getsize(p)


def shard_key(word):
    """和 web/js/appdict.js 里的 shardKey 保持一致"""
    w = word.lower()
    k = ''
    for ch in w[:2]:
        k += ch if 'a' <= ch <= 'z' else '_'
    return (k + '__')[:2]


def tier_of(lv):
    """和 web/js/appdict.js 里的 tierOf 保持一致"""
    if lv & (512 | 16):
        return 1
    if lv & (8 | 32 | 4):
        return 2
    if lv & (2 | 128 | 256 | 64):
        return 3
    return 0


def short_def(d, n=46):
    line = (d or '').split('\n')[0].strip()
    return line if len(line) <= n else line[:n - 1] + '…'


def main():
    if not os.path.exists(os.path.join(SRC, 'words.json')):
        sys.exit('没有找到 web/data/app/words.json，请先运行 python tools/extract_app.py')
    words = load('words.json')
    roots = load('roots.json')
    tree = load('tree.json')
    top = load('top_roots.json')
    if os.path.isdir(OUT):
        shutil.rmtree(OUT)

    def spell(ref):
        return words[ref]['w'] if isinstance(ref, int) else ref

    # ---- 单词分片
    derived = tree['derived']
    shards = {}
    n_split = 0
    for w in words:
        e = {'w': w['w']}
        if w.get('t'):
            e['t'] = w['t']
        if w.get('lv', 0) & EXAM:
            e['lv'] = w['lv'] & EXAM
        for a, b in (('uk', 'uk'), ('us', 'us'), ('def', 'd'), ('forms', 'f'), ('split', 's'), ('note', 'n'), ('base', 'b')):
            if w.get(a):
                e[b] = w[a]
        if w.get('parts'):
            segs = (w.get('split') or '').split('.')
            ps = []
            for p in sorted(w['parts'], key=lambda x: (x['p'] if x['p'] > 0 else 99)):
                seg = segs[p['p'] - 1] if 0 < p['p'] <= len(segs) else ''
                if 'r' in p:
                    r = roots[p['r'] - 1]
                    ps.append([seg, KIND.get(r['t'], 'r'), p['r']])
                else:
                    ps.append([seg, 'w', spell(p['w'])])
            e['p'] = ps
            n_split += 1
        kids = derived.get(str(w['id']))
        if kids:
            ks = sorted(kids, key=lambda i: (0 if words[i].get('lv', 0) & EXAM else 1, words[i]['w'].lower()))
            e['c'] = [words[i]['w'] for i in ks[:80]]
        shards.setdefault(shard_key(w['w']), []).append(e)
    total = 0
    for k, lst in shards.items():
        lst.sort(key=lambda x: x['w'].lower())
        total += dump('w/%s.json' % k, lst)
    print('words: %d 条, %d 个分片, %.1f MB, 有拆解 %d' % (len(words), len(shards), total / 1e6, n_split))

    # ---- 难度分级: 1 基础(高考/四级) 2 进阶(六级/考研/专四) 3 高阶(专八/托福/雅思/GRE); 不在任何词表里的不记录
    tiers = {}
    for w in words:
        t = tier_of(w.get('lv', 0))
        if t and w.get('t', 0) == 0:
            k = w['w'].lower()
            tiers[k] = min(t, tiers.get(k, 9))
    sz = dump('lv.json', tiers)
    print('tiers: %d 个考试词, %.0f KB, 各级 %s' % (len(tiers), sz / 1024, [sum(1 for v in tiers.values() if v == i) for i in (1, 2, 3)]))

    # ---- 附加资料分片
    extra = {}

    def put(word, field, val, many=False):
        d = extra.setdefault(shard_key(word), {}).setdefault(word.lower(), {})
        if many:
            d.setdefault(field, []).append(val)
        elif field in d:
            d[field] += '\n\n' + val
        else:
            d[field] = val

    def clean(s):
        s = re.sub(r'\s*</?br\s*/?>\s*', '\n', s)
        return s.strip()

    for k, v in load('etym_tongge.json'):
        put(k, 'tg', re.sub(r'^\d+\s*-\s*', '', clean(v)))
    for k, v in load('etym_qianlei.json'):
        put(k, 'ql', clean(v))
    for k, v in load('etym_moxi.json'):
        put(k, 'mx', clean(v))
    for k, v in load('etym_online.json'):
        put(k, 'on', clean(v))
    for k, v in load('en_defs.json'):
        put(k, 'en', clean(v))
    for k, v in load('sentences.json'):
        d = extra.setdefault(shard_key(k), {}).setdefault(k.lower(), {})
        d['st'] = [[s['e'], s['c'], s.get('s', -1), s.get('l', 0)] for s in v][:8]
    total = sum(dump('x/%s.json' % k, d) for k, d in extra.items())
    print('extras: %d 个分片, %.1f MB' % (len(extra), total / 1e6))

    # ---- 词根
    book_index = []
    if os.path.exists(os.path.join(BOOK, 'index.json')):
        with open(os.path.join(BOOK, 'index.json'), encoding='utf-8') as f:
            book_index = json.load(f)
    bform = {}
    for m in book_index:
        for f in m.get('forms', []):
            key = (m['kind'][0], f.lower().replace('-', ''))
            if key not in bform or bform[key]['level'] > m['level']:
                bform[key] = m
    b2a = {}
    lite = []
    chunks = {}
    for r in roots:
        k = KIND.get(r['t'], 'r')
        forms = [x.strip() for x in r['forms'].split(',') if x.strip()]
        lst = r.get('words') or []
        src = [x[0] for x in lst] if lst else [x[0] for x in (r.get('all') or [])]
        seen, ws = set(), []
        for ref in src:
            if isinstance(ref, int):
                w = words[ref]
                item = [w['w'], w.get('lv', 0) & EXAM, short_def(w.get('def'))]
            else:
                item = [ref, 0, '']
            if item[0].lower() in seen:
                continue
            seen.add(item[0].lower())
            ws.append(item)
        ws.sort(key=lambda x: (0 if x[1] else 1, x[0].lower()))
        ws = ws[:600]
        e = {'id': r['id'], 'k': k, 'f': forms, 'm': r.get('mean', ''), 'n': len(ws),
             'x': sum(1 for x in ws if x[1])}
        if r.get('pie'):
            e['pie'] = r['pie']
        if r.get('rel'):
            e['rel'] = r['rel']
        bm = None
        for f in forms:
            bm = bform.get((k, f.lower().replace('-', '')))
            if bm:
                break
        if bm:
            e['book'] = bm['id']
            b2a.setdefault(bm['id'], []).append(r['id'])
        lite.append(e)
        chunks.setdefault(r['id'] // 100, {})[str(r['id'])] = ws
    sz = dump('roots.json', lite)
    total = sum(dump('rw/%d.json' % k, d) for k, d in chunks.items())
    print('roots: %d 个, 总表 %.0f KB, 单词列表 %.1f MB, 对上书里词素 %d 个' % (len(lite), sz / 1024, total / 1e6, sum(1 for x in lite if 'book' in x)))
    dump('book2app.json', b2a)

    # ---- PIE 分组、高频榜
    pie = [{'id': g['id'], 'root': g['root'], 'mean': g.get('mean', ''), 'roots': g.get('roots', []),
            'words': [spell(i) for i in g.get('words', [])]} for g in tree['pie']]
    dump('pie.json', pie)
    slim = lambda lst: [{'rank': x['rank'], 'id': x['id'], 'count': x['count'], **({'group': x['group']} if 'group' in x else {})} for x in lst]
    dump('top.json', {'roots': slim(top['roots']), 'prefixes': slim(top['prefixes']), 'suffixes': slim(top['suffixes'])})

    dump('meta.json', {'levels': LEVELS, 'words': len(words), 'split': n_split, 'roots': len(lite),
                       'shards': sorted(shards.keys()), 'xshards': sorted(extra.keys())})
    print('完成 ->', OUT)


if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    main()
