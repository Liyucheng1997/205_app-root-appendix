#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
把安卓 APP「词根词缀字典」(com.ghosun.dict) assets 里的自定义二进制词典解码成 JSON。

用法:  python tools/extract_app.py            # 提取 + 打印统计和抽查
       python tools/extract_app.py --quiet    # 只提取

输入:  <工程根>/app/src/main/assets/{a,aa,b,c,d,e,f, 以及 UUID 命名的文件}
输出:  <工程根>/web/data/app/*.json   (UTF-8, ensure_ascii=False, 紧凑分隔符)

格式全部按 jadx 反编译出的 Java 推导, 每个加载函数上面都标了对应的 Java 类/方法:
  com.ghosun.dict.d.d  (C0498d)  主词典 a / aa / b
  com.ghosun.dict.d.a  (C0476a)  主词典访问 (二分查找, XOR 36)
  com.ghosun.dict.d.b  (C0495b)  词根库 c / d / e / f
  com.ghosun.dict.d.a.j (C0486j) UUID 文件 (通用 "键 -> 文本" 词典容器)
  activity.WordMeaning / EtymonyTreeActivity / RunnableC0405g  各数据的用法

只用标准库, 路径由脚本位置推算。只读 assets, 只写 web/data/app/。
"""
import collections
import json
import os
import struct
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
ASSETS = os.path.join(ROOT, 'app', 'src', 'main', 'assets')
OUT = os.path.join(ROOT, 'web', 'data', 'app')

XOR_KEY = 36            # 所有"加密"都是逐字节 XOR 36
WORD_REF_BASE = 12589   # e 文件里 etymaId > 10000 时: 主词典下标 = etymaId - 12589
ID_BIAS = 71            # e / f 文件里所有 id 都加了 71

# level 位掩码 (WordMeaning.java 343-378 行 "范围:", MainWordDictActivity 446 行)
LEVEL_BITS = {
    1: '有发音(长按菜单才出现"发音")',
    2: '专八',
    4: '专四',
    8: '六级',
    16: '四级',
    32: '考研',
    64: 'GRE',
    128: '托福',
    256: '雅思',
    512: '高考',
}
WORD_TYPES = {0: '普通单词', 1: '专业词汇(special, 释义多带【医】【计】等学科标记)', 3: '短语'}
ROOT_TYPES = {1: '后缀', 2: '词根', 3: '前缀', 0: '未标类型(仅 1 条 fimbri-, APP 里按词根统计)'}

UUID_FILES = {
    '056454D3-1F43-518A-402E-CBCCBE9701B8': '派生词表: 键=主词典序号(1 起, 6 位补零) -> 派生出的单词序号列表。词源树向下展开 / "派生词"列表用',
    '3A5B2D17-E39A-20AC-E0A5-7DADA2575244': '词源网 (etymonline 词条, 部分已译成中文)',
    '3CC2C276-9346-CDBB-8387-AA355D7B1B3A': '词源说明 (童哥《童哥说单词: 牛津词源全解》)',
    '687E95AC-7317-14A6-1A2B-005977B9ED12': '原始印欧语(PIE)词根分组: 键=分组号 -> 成员(词根/单词)---PIE 词根---含义。Java 里没有任何引用',
    '6EAAA88D-96E6-E0B2-78ED-FEC134270C32': '单词配图路径 (相对 http://pic.dicts.cn, 图片本身不在 APK 里)',
    '723AC2FA-8F81-E9DA-0DF5-3BE4C683324C': '摩西英语 (词源趣谈短文)',
    '7650CEC5-3175-0BD0-24F1-00EDD24FA7B6': '词源故事 (钱磊)',
    '8F5C2078-E3A7-C47B-4C01-A425C8AD336D': '英英释义',
    'BF9817EC-94A1-FA78-F9F3-EBF7892E95D1': '词根拆解文字版 (JSON: wr=拆解/助记, rw=原形词)。APP 里显示为"单词笔记-推荐"',
    'E625532C-82E7-A7CE-FDE6-BE41372DCDC7': '经典例句 (JSON)',
}


# ───────────────────────── 基础工具 ─────────────────────────

def read(name):
    with open(os.path.join(ASSETS, name), 'rb') as fh:
        return fh.read()


_XOR_TABLE = bytes(i ^ XOR_KEY for i in range(256))


def xor36(data):
    return data.translate(_XOR_TABLE)


def s8(b):
    """Java byte 是有符号的。"""
    return b - 256 if b > 127 else b


def be16s(buf, pos):   # C0497c.m1375a
    return struct.unpack_from('>h', buf, pos)[0]


def be16u(buf, pos):   # C0497c.m1374a
    return struct.unpack_from('>H', buf, pos)[0]


def be32(buf, pos):    # C0497c.m1377b
    return struct.unpack_from('>i', buf, pos)[0]


def be24(buf, pos):    # Java: bArr4[0]=0; arraycopy(src,pos,bArr4,1,3); m1376b
    return (buf[pos] << 16) | (buf[pos + 1] << 8) | buf[pos + 2]


_LC = bytes(((c + 32 if 65 <= c <= 90 else c) ^ 0x80) for c in range(256))
_RAW = bytes(c ^ 0x80 for c in range(256))


def dict_key(word_bytes):
    """词典一侧的比较键。Java 的比较函数 (C0502h.m1405a / C0476a.m1293b) 把词典里的
    A-Z 转小写后按 *有符号字节* 逐个比较, 相同前缀时短的在前 —— 等价于对
    (小写化后每字节 ^0x80) 做普通字节串比较。"""
    return word_bytes.translate(_LC)


def query_key(query_bytes):
    """查询一侧不做大小写转换 (调用方自己决定要不要先 toLowerCase)。"""
    return query_bytes.translate(_RAW)


def bsearch_exact(qk, keys, lo, hi):
    """C0495b.m1355a / C0476a.m1295c 的递归二分查找, 改写成循环, 行为一致。"""
    n = len(keys)
    if n == 0:
        return -1
    while True:
        if hi - lo <= 1:
            if lo < n and keys[lo] == qk:
                return lo
            if hi < n and keys[hi] == qk:
                return hi
            return -1
        mid = (hi - lo) // 2 + lo
        if keys[mid] == qk:
            return mid
        if qk < keys[mid]:
            hi = mid
        else:
            lo = mid


def dump(name, obj):
    path = os.path.join(OUT, name)
    with open(path, 'w', encoding='utf-8', newline='\n') as fh:
        json.dump(obj, fh, ensure_ascii=False, separators=(',', ':'))
    return os.path.getsize(path)


# ───────────────────────── 主词典 a / aa / b ─────────────────────────

def load_main():
    """C0498d.m1379b。
    aa : 全文件 XOR 36, 单词名首尾相接, 每个名字后有 1 字节分隔符。
    a  : int32 条数 n, 然后 n 条 9 字节记录:
           [0:2] short  level 位掩码
           [2:4] short  减 9 后: 低 14 位 = 释义字节数, 高 2 位 = type
           [4:8] int32  该词在"逆序(按词尾)排序"里的名次 (1 起)
           [8]   byte   减 10 = 单词名字节数
         名字偏移 / 释义偏移都是前面各条长度的累加 (名字每条 +1)。
    b  : 释义正文, 每字节 XOR 36, UTF-8 (APP 启动时原样拷成 files/dictb 再随机读)。
    """
    a = read('a')
    names = xor36(read('aa'))
    body = xor36(read('b'))
    n = be32(a, 0)
    if len(a) != 4 + 9 * n:
        raise ValueError('a: 长度与条数不符')
    words = []
    rev_order = [None] * n
    name_off = 0
    body_off = 0
    for i in range(n):
        p = 4 + 9 * i
        level = be16s(a, p)
        packed = (be16s(a, p + 2) - 9) & 0xFFFF
        body_len = packed & 0x3FFF
        wtype = (packed & 0xC000) >> 14
        rank = be32(a, p + 4)
        name_len = s8(a[p + 8]) - 10
        wb = names[name_off:name_off + name_len]
        words.append({
            'bytes': wb,
            'w': wb.decode('utf-8'),
            'lv': level,
            't': wtype,
            'raw': body[body_off:body_off + body_len].decode('utf-8'),
        })
        rev_order[rank - 1] = i
        name_off += name_len + 1
        body_off += body_len
    if name_off != len(names) or body_off != len(body):
        raise ValueError('主词典: 偏移没有正好走到文件末尾 (aa %d/%d, b %d/%d)'
                         % (name_off, len(names), body_off, len(body)))
    return words, rev_order


def split_definition(raw):
    """按 WordMeaning.java 380-393、595-603 行的规则拆释义:
       开头 '英[..]'、'美[..]' 是音标 (取到第一个 ']'); 结尾 '【..】' 是词形变化。
       返回 (uk, us, body, forms); 拆不干净时 forms=None、音标留在原处。"""
    text = raw
    uk = us = None
    if text.startswith('英['):
        j = text.find(']')
        if j > 0:
            uk, text = text[2:j], text[j + 1:]
    if text.startswith('美['):
        j = text.find(']')
        if j > 0:
            us, text = text[2:j], text[j + 1:]
    text = text.rstrip('\n')
    forms = None
    if text.endswith('】'):
        k = text.rfind('\n【')
        if k >= 0 and '：' in text[k:]:
            forms, text = text[k + 2:-1], text[:k]
    return uk, us, text, forms


def join_definition(uk, us, body, forms):
    out = ''
    if uk is not None:
        out += '英[' + uk + ']'
    if us is not None:
        out += '美[' + us + ']'
    out += body
    if forms is not None:
        out += '\n【' + forms + '】'
    return out


# ───────────────────────── 词根库 c / d / e / f ─────────────────────────

def load_roots():
    """C0495b.m1353k (文件 c, 明文 UTF-8)。int32 条数, 每条:
         u16    高 2 位 = type (1 后缀 / 2 词根 / 3 前缀), 低 14 位 Java 没用 (每条唯一, 像是原数据库主键)
         i8 len + 词根形态 (多个变体用逗号隔开)
         u16 len + 说明
         i8 cnt + cnt 个 u16   Java 跳过; 数据上是"相关/近义词根"的 etymaId 列表
         u16                    Java 跳过; 数据上是 PIE 分组号 (= 687E95AC 文件的键), 0 表示没有
       etymaId = 记录序号 (1 起)。"""
    c = read('c')
    n = be32(c, 0)
    p = 4
    roots = []
    for i in range(n):
        head = be16u(c, p); p += 2
        ln = s8(c[p]); p += 1
        form = c[p:p + ln].decode('utf-8'); p += ln
        ml = be16u(c, p); p += 2
        mean = c[p:p + ml].decode('utf-8'); p += ml
        cnt = s8(c[p]); p += 1
        rel = []
        if cnt > 0:
            rel = list(struct.unpack_from('>%dH' % cnt, c, p)); p += 2 * cnt
        pie = be16u(c, p); p += 2
        roots.append({'id': i + 1, 't': head >> 14, 'db': head & 0x3FFF,
                      'forms': form, 'mean': mean, 'rel': rel, 'pie': pie})
    if p != len(c):
        raise ValueError('c: 没有正好读到文件末尾')
    return roots


def load_split_words():
    """C0495b.m1363c (文件 d, 明文)。int32 条数, 每条:
         i8 len + 单词 ; i8 len + 拆分写法 (用 '.' 切开, 如 con.gen.it.al) ; u16 (Java 跳过,
         数据上绝大多数等于主词典的 level)。wordId = 记录序号 (1 起), 按小写字节序排好。"""
    d = read('d')
    n = be32(d, 0)
    p = 4
    out = []
    for _ in range(n):
        ln = s8(d[p]); p += 1
        wb = d[p:p + ln]; p += ln
        l2 = s8(d[p]); p += 1
        split = b''
        if l2 > 0:
            split = d[p:p + l2]; p += l2
        lv = be16u(d, p); p += 2
        out.append({'bytes': wb, 'w': wb.decode('utf-8'), 'split': split.decode('utf-8'), 'lv': lv})
    if p != len(d):
        raise ValueError('d: 没有正好读到文件末尾')
    return out


def load_word_parts(n_words):
    """C0495b.m1351i (文件 e)。int32 条数, 每条 8 字节:
         int32-71 = etymaId (<10000 是词根库 c 的序号; 否则 -12589 = 主词典下标, 即"由这个单词派生")
         u24-71   = wordId (文件 d 的序号, 1 起, 升序连续)
         i8       = subPos: 这个成分对应拆分写法里的第几段 (1 起); 0 = 没有对应段
       返回 parts[wordId-1] = [(etymaId, subPos), ...] (保持文件顺序)。"""
    e = read('e')
    n = be32(e, 0)
    if len(e) != 4 + 8 * n:
        raise ValueError('e: 长度与条数不符')
    parts = [[] for _ in range(n_words)]
    last = 0
    for k in range(n):
        p = 4 + 8 * k
        eid = be32(e, p) - ID_BIAS
        wid = be24(e, p + 4) - ID_BIAS
        if wid < last:
            raise ValueError('e: wordId 不是升序')
        last = wid
        parts[wid - 1].append((eid, s8(e[p + 7])))
    return parts, n


def load_root_words(n_roots):
    """C0495b.m1352j (文件 f)。int32 条数, 每条 7 字节:
         u16-71 = etymaId ; u24-71 = wordId (文件 d 序号) ; 2 字节 Java 跳过。
       跳过的 2 字节各减 71 后: 第 1 个与 e 文件同一对 (词根, 单词) 的 subPos 完全一致;
       第 2 个多数等于该词根在单词里占的字母数 (猜测)。
       返回 lst[etymaId-1] = [(wordId, subPos, n), ...]。这是 APP "词根 -> 同根词" 列表用的表。"""
    f = read('f')
    n = be32(f, 0)
    if len(f) != 4 + 7 * n:
        raise ValueError('f: 长度与条数不符')
    lst = [[] for _ in range(n_roots)]
    for k in range(n):
        p = 4 + 7 * k
        eid = be16u(f, p) - ID_BIAS
        wid = be24(f, p + 2) - ID_BIAS
        lst[eid - 1].append((wid, f[p + 5] - ID_BIAS, f[p + 6] - ID_BIAS))
    return lst, n


# ───────────────────────── UUID 文件 ─────────────────────────

def load_uuid(name):
    """C0486j.m1349a + AbstractC0485i.m1342a。
       头 16 字节: int32 版本(=1), int32 索引区长度 L1, int32 名字区长度 L2, int32 正文区长度
       索引区 (明文): int32 条数 n, 然后 n 条 3 字节: i8 键长, i16 正文长
       名字区 (XOR 36): 键首尾相接, 每个键后 1 字节分隔
       正文区 (XOR 36): 从 16+L1+L2 开始, 按索引里的长度顺序排
       返回 [(键, 正文), ...] (文件顺序 = 键的不分大小写字节序)。"""
    data = read(name)
    _ver, l1, l2, _l3 = struct.unpack_from('>iiii', data, 0)
    idx = data[16:16 + l1]
    names = xor36(data[16 + l1:16 + l1 + l2])
    body = xor36(data[16 + l1 + l2:])
    n = be32(idx, 0)
    out = []
    no = bo = 0
    for k in range(n):
        klen = s8(idx[4 + 3 * k])
        blen = be16s(idx, 5 + 3 * k)
        out.append((names[no:no + klen].decode('utf-8'), body[bo:bo + blen].decode('utf-8')))
        no += klen + 1
        bo += blen
    if no != len(names) or bo != len(body):
        raise ValueError('%s: 偏移没有正好走到末尾' % name)
    return out


# ───────────────────────── 高频词根 (RunnableC0405g) ─────────────────────────

def java_hashmap_order(keys_in_insert_order):
    """HashMap<Integer,..>.entrySet() 的遍历顺序 (OpenJDK 8+/Android 7+ 实现):
       桶号 = key & (容量-1) 升序, 桶内按插入先后。只用来决定并列名次的先后。"""
    cap = 16
    while len(keys_in_insert_order) > cap * 0.75:
        cap *= 2
    seq = {k: i for i, k in enumerate(keys_in_insert_order)}
    return sorted(keys_in_insert_order, key=lambda k: ((k ^ (k >> 16)) & (cap - 1), seq[k]))


def compute_top_roots(words, roots, split_words, parts, split_keys):
    """照搬 RunnableC0405g.run():
       遍历 level & 1022 != 0 的单词 (即属于任一考试词表的词) -> 取它的成分;
       成分是"单词"时, 若该单词自己有拆解, 就改用它的成分 (只展开一层);
       成分是词根库条目时按 type 记数: 1 -> 后缀表, 3 -> 前缀表, 其它 -> 词根表。
       同一个词可以给同一词根记多次 (APP 就是这么数的)。按次数降序 (稳定排序)。"""
    maps = {'roots': collections.OrderedDict(), 'prefixes': collections.OrderedDict(),
            'suffixes': collections.OrderedDict()}

    def lookup(qbytes):
        return bsearch_exact(query_key(qbytes), split_keys, 0, len(split_keys) - 1)

    def add(eid, word_id):
        t = roots[eid - 1]['t']
        key = 'suffixes' if t == 1 else 'prefixes' if t == 3 else 'roots'
        maps[key].setdefault(eid, []).append(word_id)

    for i, w in enumerate(words):
        if (w['lv'] & 1022) == 0:
            continue
        di = lookup(w['w'].lower().encode('utf-8'))
        if di == -1:
            continue
        for eid, _pos in parts[di]:
            expanded = False
            if eid > 10000:
                pi = lookup(words[eid - WORD_REF_BASE]['bytes'])   # 这里 Java 没有转小写
                if pi != -1:
                    for eid2, _p2 in parts[pi]:
                        if eid2 <= 10000:
                            add(eid2, i)
                    expanded = True
            if not expanded and eid <= 10000:
                add(eid, i)

    result = {}
    limits = {'roots': 300, 'prefixes': 30, 'suffixes': 30}
    for key, mp in maps.items():
        order = java_hashmap_order(list(mp.keys()))
        order.sort(key=lambda k: -len(mp[k]))          # Python 的 sort 和 Java 的一样是稳定的
        rows = []
        for rank, eid in enumerate(order[:limits[key]], 1):
            r = roots[eid - 1]
            row = {'rank': rank, 'id': eid, 'forms': r['forms'], 'mean': r['mean'],
                   'count': len(mp[eid]), 'words': sorted(set(mp[eid]))}
            if key == 'roots':
                row['group'] = (rank - 1) // 100 + 1     # APP 里分 "高频词根1/2/3" 三页
            rows.append(row)
        result[key] = rows
        result.setdefault('totals', {})[key] = len(mp)
        if len(order) > limits[key]:
            cut = len(mp[order[limits[key] - 1]])
            result.setdefault('tie_at_cut', {})[key] = sum(1 for k in order if len(mp[k]) == cut)
    return result


# ───────────────────────── 主流程 ─────────────────────────

def main():
    quiet = '--quiet' in sys.argv
    log = (lambda *a: None) if quiet else print
    os.makedirs(OUT, exist_ok=True)
    sizes = {}

    words, rev_order = load_main()
    roots = load_roots()
    split_words = load_split_words()
    parts, n_links = load_word_parts(len(split_words))
    root_words, n_root_links = load_root_words(len(roots))
    split_keys = [dict_key(x['bytes']) for x in split_words]

    # ── 单词 -> 拆解条目: WordMeaning 用 m1354a(word.toLowerCase()) 在 d 里二分查找
    word_split = [-1] * len(words)
    split_to_words = collections.defaultdict(list)
    for i, w in enumerate(words):
        di = bsearch_exact(query_key(w['w'].lower().encode('utf-8')), split_keys, 0, len(split_keys) - 1)
        word_split[i] = di
        if di != -1:
            split_to_words[di].append(i)

    def split_main_id(di):
        """拆解条目 (d 序号, 0 起) 对应的主词典下标: 优先拼写完全相同的, 否则取第一个; 没有则 None。"""
        cands = split_to_words.get(di)
        if not cands:
            return None
        for i in cands:
            if words[i]['w'] == split_words[di]['w']:
                return i
        return cands[0]

    def part_objs(di):
        out = []
        for eid, pos in parts[di]:
            if eid > 10000:
                out.append({'w': eid - WORD_REF_BASE, 'p': pos})
            else:
                out.append({'r': eid, 'p': pos})
        return out

    # ── 词根拆解文字版 (BF9817EC): 按单词名接到 words 上
    notes = {}
    notes_lower = {}
    for key, val in load_uuid('BF9817EC-94A1-FA78-F9F3-EBF7892E95D1'):
        j = json.loads(val)
        notes.setdefault(key, j)
        notes_lower.setdefault(key.lower(), j)

    # ── words.json
    out_words = []
    not_lossless = 0
    for i, w in enumerate(words):
        rec = {'id': i, 'w': w['w'], 't': w['t'], 'lv': w['lv']}
        uk, us, body, forms = split_definition(w['raw'])
        if uk is not None:
            rec['uk'] = uk
        if us is not None:
            rec['us'] = us
        rec['def'] = body
        if forms is not None:
            rec['forms'] = forms
        if join_definition(uk, us, body, forms) != w['raw'].rstrip('\n'):
            rec['raw'] = w['raw']
            not_lossless += 1
        di = word_split[i]
        if di != -1:
            if split_words[di]['split']:
                rec['split'] = split_words[di]['split']
            rec['parts'] = part_objs(di)
        note = notes.get(w['w']) or notes_lower.get(w['w'].lower())
        if note:
            if note.get('wr'):
                rec['note'] = note['wr']
            if note.get('rw'):
                rec['base'] = note['rw']
        out_words.append(rec)
    sizes['words.json'] = dump('words.json', out_words)
    sizes['words_rev_order.json'] = dump('words_rev_order.json', rev_order)

    # ── 没有被任何主词典单词引用到的拆解条目
    unlinked = []
    for di, sw in enumerate(split_words):
        if di not in split_to_words:
            unlinked.append({'w': sw['w'], 'split': sw['split'], 'parts': part_objs(di)})
    sizes['breakdown_unlinked.json'] = dump('breakdown_unlinked.json', unlinked)

    # ── roots.json
    def word_ref(wid):
        mi = split_main_id(wid - 1)
        return mi if mi is not None else split_words[wid - 1]['w']

    all_by_root = [[] for _ in roots]
    for di, plist in enumerate(parts):
        for eid, pos in plist:
            if eid <= 10000:
                all_by_root[eid - 1].append([word_ref(di + 1), pos])
    out_roots = []
    for r in roots:
        rec = {'id': r['id'], 't': r['t'], 'forms': r['forms'], 'mean': r['mean'], 'db': r['db']}
        if r['pie']:
            rec['pie'] = r['pie']
        if r['rel']:
            rec['rel'] = r['rel']
        rec['words'] = [[word_ref(wid), pos, n] for wid, pos, n in root_words[r['id'] - 1]]
        rec['all'] = all_by_root[r['id'] - 1]
        out_roots.append(rec)
    sizes['roots.json'] = dump('roots.json', out_roots)

    # ── tree.json: PIE 分组 + 派生词表
    pie = []
    pie_bad = 0
    for key, val in load_uuid('687E95AC-7317-14A6-1A2B-005977B9ED12'):
        ids_s, rest = val.split('---', 1)
        cut = rest.rfind('---')
        rec = {'id': int(key), 'root': rest[:cut], 'mean': rest[cut + 3:], 'roots': [], 'words': []}
        for tok in ids_s.split(','):
            v = int(tok)
            if 1 <= v <= len(roots):
                rec['roots'].append(v)
            elif WORD_REF_BASE <= v < WORD_REF_BASE + len(words):
                rec['words'].append(v - WORD_REF_BASE)
            else:
                pie_bad += 1
        pie.append(rec)
    derived = {}
    n_derived_edges = 0
    for key, val in load_uuid('056454D3-1F43-518A-402E-CBCCBE9701B8'):
        kids = [int(t) - 1 for t in val.split(',') if t]
        if kids:
            derived[str(int(key) - 1)] = kids
            n_derived_edges += len(kids)
    sizes['tree.json'] = dump('tree.json', {'pie': pie, 'derived': derived})

    # ── top_roots.json
    top = compute_top_roots(words, roots, split_words, parts, split_keys)
    sizes['top_roots.json'] = dump('top_roots.json', top)

    # ── 其它按单词查的附加词典
    extras = [
        ('etym_tongge.json', '3CC2C276-9346-CDBB-8387-AA355D7B1B3A'),
        ('etym_qianlei.json', '7650CEC5-3175-0BD0-24F1-00EDD24FA7B6'),
        ('etym_moxi.json', '723AC2FA-8F81-E9DA-0DF5-3BE4C683324C'),
        ('etym_online.json', '3A5B2D17-E39A-20AC-E0A5-7DADA2575244'),
        ('en_defs.json', '8F5C2078-E3A7-C47B-4C01-A425C8AD336D'),
    ]
    extra_counts = {}
    for fname, uuid in extras:
        rows = [[k, v] for k, v in load_uuid(uuid)]
        extra_counts[fname] = len(rows)
        sizes[fname] = dump(fname, rows)
    rows = []
    for k, v in load_uuid('E625532C-82E7-A7CE-FDE6-BE41372DCDC7'):
        sent = json.loads(v).get('sentences') or []
        if sent:
            rows.append([k, sent])
    extra_counts['sentences.json'] = len(rows)
    sizes['sentences.json'] = dump('sentences.json', rows)
    rows = [[k, v.split(',')] for k, v in load_uuid('6EAAA88D-96E6-E0B2-78ED-FEC134270C32')]
    extra_counts['images.json'] = len(rows)
    sizes['images.json'] = dump('images.json', rows)

    # ── meta.json: 字段说明和计数
    type_count = collections.Counter(w['t'] for w in words)
    meta = {
        'source': 'com.ghosun.dict 4.8.81 assets, extracted by tools/extract_app.py',
        'level_bits': {str(k): v for k, v in LEVEL_BITS.items()},
        'word_types': {str(k): v for k, v in WORD_TYPES.items()},
        'root_types': {str(k): v for k, v in ROOT_TYPES.items()},
        'uuid_files': UUID_FILES,
        'counts': {
            'words': len(words),
            'words_by_type': {str(k): v for k, v in sorted(type_count.items())},
            'words_with_breakdown': sum(1 for x in word_split if x != -1),
            'words_with_note': sum(1 for x in out_words if 'note' in x),
            'breakdown_entries': len(split_words),
            'breakdown_unlinked': len(unlinked),
            'word_part_links': n_links,
            'roots': len(roots),
            'roots_by_type': {str(k): v for k, v in sorted(collections.Counter(r['t'] for r in roots).items())},
            'root_word_links_app_list': n_root_links,
            'pie_groups': len(pie),
            'derived_parents': len(derived),
            'derived_edges': n_derived_edges,
        },
        'files': {
            'words.json': '数组, 下标 = id。id 主词典下标(0 起); w 拼写; t 类型(word_types); lv 位掩码(level_bits); '
                          'uk/us 英/美音标(不含方括号); def 释义(纯文本, \\n 分行); forms 词形变化(原文在末尾的【…】里); '
                          'raw 仅当前面几项拼不回原文时才有; split 拆分写法(用 . 分段); '
                          'parts 成分列表 [{r:词根id, p:段号} 或 {w:单词id, p:段号}], p 从 1 起指 split 的第几段, 0 = 没有对应段; '
                          'note 文字版拆解/助记; base 原形词(逗号分隔)。没有的字段不出现',
            'words_rev_order.json': '数组: 按词尾逆序排列时的单词 id 顺序 (APP 的"逆序"词典)',
            'breakdown_unlinked.json': '有拆解但主词典里查不到的条目 [{w, split, parts}]',
            'roots.json': '数组, 下标 = id-1。id 词根号(1 起); t 类型(root_types); forms 形态(逗号分隔变体); mean 说明; '
                          'db 原始文件里的 14 位编号(含义未验证); pie PIE 分组号(对应 tree.json pie[].id); rel 相关词根 id 列表; '
                          'words APP 里"该词根下的单词"列表 [[单词, 段号, n]]; all 所有拆解里用到该词根的单词 [[单词, 段号]]。'
                          '其中"单词"是 words.json 的 id (整数), 主词典里查不到时是拼写 (字符串); n 含义未验证',
            'tree.json': '{pie:[{id, root, mean, roots:[词根id], words:[单词id]}], derived:{父单词id: [派生单词id,…]}}。'
                         '词源树向上 = words.json 的 parts (递归); 向下 = 单词走 derived, 词根走 roots.json 的 words 再走 derived',
            'top_roots.json': '{roots:[300], prefixes:[30], suffixes:[30], totals, tie_at_cut}。每项 {rank, id, forms, mean, '
                              'count(APP 显示的数字), words(去重后的考试词汇 id), group(仅词根: 1/2/3 页)}',
            'etym_tongge.json': '[[单词, 文本]] 词源说明(童哥)。文本开头的 "1 - " 是原数据自带的',
            'etym_qianlei.json': '[[单词, HTML]] 词源故事(钱磊), 用 </br> 换行',
            'etym_moxi.json': '[[单词, HTML]] 摩西英语, 用 </br> 换行',
            'etym_online.json': '[[词条, 文本]] 词源网, 少量 </br> 和 \\n',
            'en_defs.json': '[[单词, HTML]] 英英释义, 用 <br> 换行',
            'sentences.json': '[[单词, [{e 英文, c 中文, s/l 关键词在 e 里的起始下标/长度, sc/lc 在 c 里的}]]]',
            'images.json': '[[单词, [图片路径,…]]] 路径前要加 http://pic.dicts.cn (未验证该站是否还在)',
        },
        'extra_counts': extra_counts,
    }
    sizes['meta.json'] = dump('meta.json', meta)

    if quiet:
        return

    # ───────────── 统计 + 抽查 ─────────────
    log('== 输出 ==')
    for name in sorted(sizes):
        log('  %-26s %12s bytes' % (name, format(sizes[name], ',')))
    log('== 计数 ==')
    for k, v in meta['counts'].items():
        log('  %-28s %s' % (k, v))
    log('  extra', extra_counts)
    log('  释义拆分后拼不回原文(保留 raw) :', not_lossless)
    log('  PIE 成员 id 无法归类           :', pie_bad)
    log('  level 各位计数                 :', {b: sum(1 for w in words if w['lv'] & b) for b in LEVEL_BITS})
    pos_ok = pos_bad = 0
    for di, plist in enumerate(parts):
        nseg = len(split_words[di]['split'].split('.'))
        for _eid, pos in plist:
            if pos > nseg:
                pos_bad += 1
            else:
                pos_ok += 1
    log('  parts 段号在 split 范围内/超出 :', pos_ok, '/', pos_bad)
    n_ok = n_tot = 0
    for r in roots:
        for wid, pos, n in root_words[r['id'] - 1]:
            seg = split_words[wid - 1]['split'].split('.')
            if 1 <= pos <= len(seg):
                n_tot += 1
                n_ok += (len(seg[pos - 1]) == n)
    log('  f 第 2 个未知字节 == 对应段的字母数 : %d / %d' % (n_ok, n_tot))
    sym = tot = 0
    for r in roots:
        for x in r['rel']:
            tot += 1
            sym += (r['id'] in roots[x - 1]['rel'])
    log('  rel(相关词根) 互相对称的比例       : %d / %d' % (sym, tot))
    log('  top_roots totals / 并列:', top.get('totals'), top.get('tie_at_cut'))

    by_name = {}
    for rec in out_words:
        by_name.setdefault(rec['w'], rec)
    sample = ['agent', 'transport', 'visible', 'biology', 'abandon', 'incredible', 'telephone', 'export',
              'predict', 'construction', 'unhappy', 'international', 'manuscript', 'spectator', 'audience',
              'geography', 'democracy', 'benefit', 'conclude', 'inspect', 'aardvark', 'look after']
    log('== 抽查 ==')
    for name in sample:
        rec = by_name.get(name)
        if rec is None:
            log('  [缺] ' + name)
            continue
        lv = [LEVEL_BITS[b].split('(')[0] for b in LEVEL_BITS if rec['lv'] & b]
        log('%s  id=%d t=%d lv=%d %s' % (rec['w'], rec['id'], rec['t'], rec['lv'], '/'.join(lv)))
        log('   音标 英[%s] 美[%s]' % (rec.get('uk'), rec.get('us')))
        log('   释义 ' + rec['def'].replace('\n', ' | ') + ('   【' + rec['forms'] + '】' if 'forms' in rec else ''))
        if 'parts' in rec:
            seg = rec.get('split', '').split('.')
            shown = []
            for pt in rec['parts']:
                s = seg[pt['p'] - 1] if 1 <= pt['p'] <= len(seg) else '?'
                if 'r' in pt:
                    r = roots[pt['r'] - 1]
                    shown.append('%s=<%s#%d %s>' % (s, ROOT_TYPES[r['t']][:2], r['id'], r['forms']))
                else:
                    shown.append('%s=<单词 %s>' % (s, out_words[pt['w']]['w']))
            log('   拆解 %s  ->  %s' % (rec.get('split'), ' + '.join(shown)))
        if 'note' in rec:
            log('   笔记 ' + rec['note'] + ('   (原形: ' + rec['base'] + ')' if 'base' in rec else ''))
        kids = derived.get(str(rec['id']))
        if kids:
            log('   派生 ' + ', '.join(out_words[k]['w'] for k in kids[:8]) + (' …' if len(kids) > 8 else ''))
    log('== 词根抽查 ==')
    for rid in (1, 8, 314, 1878, 2484):
        r = out_roots[rid - 1]
        ws = [out_words[x[0]]['w'] if isinstance(x[0], int) else x[0] for x in r['words'][:8]]
        log('#%d [%s] %s : %s' % (r['id'], ROOT_TYPES[r['t']][:2], r['forms'], r['mean'][:60]))
        log('   pie=%s rel=%s words=%d all=%d  %s' % (r.get('pie'), r.get('rel'), len(r['words']), len(r['all']), ', '.join(ws)))
    log('== 高频 ==')
    for key in ('roots', 'prefixes', 'suffixes'):
        log('  ' + key + ': ' + '  '.join('%s(%d)' % (x['forms'], x['count']) for x in top[key][:10]))


if __name__ == '__main__':
    main()
