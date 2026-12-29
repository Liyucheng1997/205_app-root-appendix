#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把李平武《英语词根与单词的说文解字》《英语词缀与英语派生词》的 epub
解析成网页用的结构化 JSON。

用法:  python tools/build_book.py            (自动找工程根目录下的 *.epub)
输出:  web/data/book/*.json  和  web/data/book/img/*
只用标准库。
"""
import html
import json
import os
import re
import sys
import zipfile
from html.parser import HTMLParser

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(ROOT, 'web', 'data', 'book')

# ----------------------------------------------------------------------------
# 1. HTML -> 段落块
# ----------------------------------------------------------------------------
INLINE = {'bold': 'b', 'italic': 'i', 'underline': 'u'}


class Blocks(HTMLParser):
    """把 calibre 输出的 body 摊平成块列表。
    块: {tag:'p'|'bq'|'table'|'hr', cls, depth, h(内联 html), rows(表格)}"""

    def __init__(self):
        super().__init__(convert_charrefs=True)
        self.blocks = []
        self.stack = []          # 每个打开的标签对应输出的闭合串
        self.buf = None          # 当前块的内联 html 片段
        self.cur = None
        self.bq = 0
        self.table = None
        self.cell = None
        self.in_body = False

    # -- 块的开始/结束
    def _open(self, tag, cls):
        self._close()
        self.cur = {'tag': tag, 'cls': cls, 'depth': self.bq}
        self.buf = []

    def _close(self):
        if self.cur is None:
            return
        h = clean_inline(''.join(self.buf))
        if h or self.cur['tag'] == 'hr':
            self.cur['h'] = h
            self.blocks.append(self.cur)
        self.cur = None
        self.buf = None

    def handle_starttag(self, tag, attrs):
        a = dict(attrs)
        cls = a.get('class', '') or ''
        if tag == 'body':
            self.in_body = True
            return
        if not self.in_body:
            return
        if tag == 'table':
            self._close()
            self.table = []
            return
        if self.table is not None:
            if tag == 'tr':
                self.table.append([])
            elif tag in ('td', 'th'):
                self.cell = []
            elif tag == 'span' and self.cell is not None:
                t = INLINE.get(cls)
                self.cell.append('<%s>' % t if t else '')
                self.stack.append('</%s>' % t if t else '')
            elif tag == 'br' and self.cell is not None:
                self.cell.append(' ')
            return
        if tag == 'blockquote':
            self._close()
            self.bq += 1
            self._open('bq', cls)
            return
        if tag in ('p', 'div', 'h1', 'h2', 'h3', 'h4'):
            if self.cur is not None and self.cur['tag'] == 'bq' and not ''.join(self.buf).strip():
                # blockquote 里紧跟的 p: 并入
                self.cur['cls'] = self.cur['cls'] or cls
                return
            self._open('p', cls)
            if a.get('id'):
                self.cur['id'] = a['id']
            return
        if tag == 'hr':
            self._close()
            self.blocks.append({'tag': 'hr', 'cls': cls, 'depth': 0, 'h': ''})
            return
        if self.buf is None:
            self._open('p', '')
        if tag == 'span':
            t = INLINE.get(cls)
            self.buf.append('<%s>' % t if t else '')
            self.stack.append('</%s>' % t if t else '')
        elif tag in ('sup', 'sub'):
            self.buf.append('<%s>' % tag)
        elif tag == 'br':
            self.buf.append('<br>')
        elif tag == 'img':
            src = os.path.basename(a.get('src', ''))
            self.buf.append('<img src="%s">' % src)
        elif tag == 'a':
            href = a.get('href', '')
            m = re.search(r'#(filepos\d+)', href)
            self.buf.append('<a href="#%s">' % m.group(1) if m else '<a>')
        # id 锚点(脚注跳转用)
        if a.get('id', '').startswith('filepos') and self.buf is not None and tag not in ('p', 'div'):
            self.buf.append('<a id="%s"></a>' % a['id'])

    def handle_endtag(self, tag):
        if not self.in_body:
            return
        if tag == 'body':
            self._close()
            self.in_body = False
            return
        if tag == 'table' and self.table is not None:
            rows = [[clean_inline(c) for c in r] for r in self.table]
            rows = [r for r in rows if any(r)]
            if rows:
                self.blocks.append({'tag': 'table', 'cls': '', 'depth': self.bq, 'h': '', 'rows': rows})
            self.table = None
            return
        if self.table is not None:
            if tag in ('td', 'th') and self.cell is not None:
                if self.table:
                    self.table[-1].append(''.join(self.cell))
                self.cell = None
            elif tag == 'span' and self.cell is not None and self.stack:
                self.cell.append(self.stack.pop())
            return
        if tag == 'blockquote':
            self._close()
            self.bq = max(0, self.bq - 1)
            return
        if tag in ('p', 'div', 'h1', 'h2', 'h3', 'h4'):
            self._close()
            return
        if self.buf is None:
            return
        if tag == 'span' and self.stack:
            self.buf.append(self.stack.pop())
        elif tag in ('sup', 'sub'):
            self.buf.append('</%s>' % tag)
        elif tag == 'a':
            self.buf.append('</a>')

    def handle_data(self, data):
        if not self.in_body:
            return
        d = html.escape(data, quote=False)
        if self.table is not None:
            if self.cell is not None:
                self.cell.append(d)
            return
        if self.buf is None:
            if not data.strip():
                return
            self._open('p', '')
        self.buf.append(d)


def clean_inline(h):
    h = h.replace('\u00a0', ' ')
    h = re.sub(r'\s+', ' ', h)
    # 合并相邻的同类标签, 去掉空标签
    for _ in range(4):
        h = re.sub(r'<(b|i|u|sup|sub)>(\s*)</\1>', r'\2', h)
        h = re.sub(r'</(b|i|u)>(\s*)<\1>', r'\2', h)
        h = re.sub(r'<a>\s*</a>', '', h)
    return h.strip()


def text_of(h):
    return html.unescape(re.sub(r'<[^>]+>', '', h)).strip()


def load_blocks(zf, n):
    name = 'index_split_%03d.html' % n
    p = Blocks()
    p.feed(zf.read(name).decode('utf-8'))
    p.close()
    for b in p.blocks:
        b['t'] = text_of(b['h'])
        b['f'] = n
    return p.blocks


# ----------------------------------------------------------------------------
# 2. 词条解析
# ----------------------------------------------------------------------------
CIRC = '①②③④⑤⑥⑦⑧⑨⑩⑪⑫⑬⑭⑮⑯⑰⑱⑲⑳'
CJK = r'\u4e00-\u9fff\u3400-\u4dbf'
RE_CJK = re.compile('[%s]' % CJK)


def split_top(s, seps):
    """在括号/引号外按分隔符切分 (s 是带标签的 html)。"""
    out, cur, depth, i = [], [], 0, 0
    quote = 0
    while i < len(s):
        c = s[i]
        if c == '<':
            j = s.find('>', i)
            cur.append(s[i:j + 1])
            i = j + 1
            continue
        if c == '&':
            j = s.find(';', i)
            if 0 < j - i <= 7:
                cur.append(s[i:j + 1])
                i = j + 1
                continue
        if c in '（(':
            depth += 1
        elif c in '）)':
            depth = max(0, depth - 1)
        elif c == '“':
            quote += 1
        elif c == '”':
            quote = max(0, quote - 1)
        if depth == 0 and quote == 0 and c in seps:
            out.append(''.join(cur))
            cur = []
        else:
            cur.append(c)
        i += 1
    out.append(''.join(cur))
    return [balance(x.strip()) for x in out if text_of(x)]


def balance(h):
    """切分后补齐被切断的内联标签。"""
    opened = []
    for m in re.finditer(r'<(/?)(b|i|u|sup|sub)>', h):
        if m.group(1):
            if opened and opened[-1] == m.group(2):
                opened.pop()
            else:
                h = '<%s>' % m.group(2) + h
        else:
            opened.append(m.group(2))
    for t in reversed(opened):
        h += '</%s>' % t
    return clean_inline(h)


POS_ONE = r'(?:n|v|vt|vi|a|ad|adj|adv|prep|pron|conj|num|int)\.'
POS_TAIL = re.compile(r'\s*(%s(?:\s*&\s*%s)*)\s*$' % (POS_ONE, POS_ONE))


def parse_part(h):
    """方括号里的一个构词成分 -> {f 形态, k 类型, g 含义, pos, note}"""
    eq = re.split(r'[＝=]', h, maxsplit=1)
    left = eq[0]
    gloss = text_of(eq[1]) if len(eq) > 1 else ''
    lt = text_of(left)
    core = lt
    if not gloss:
        # 形态后面直接跟中文释义(如 "action 诉讼" / "back a. & n. 后面（的）")
        m = RE_CJK.search(core)
        if m and re.match(r'[A-Za-z\-]', core):
            i = m.start()
            while i > 0 and core[i - 1] in '（(“':
                i -= 1
            core, gloss = core[:i].strip(), core[i:].strip()
    note = ''
    m = re.search(r'[（(]([^（()）]*)[）)]', core)
    if m:
        inner = m.group(1).strip()
        inword = m.start() > 0 and core[m.start() - 1].isalpha() and len(inner) <= 3 \
            and inner.isalpha() and inner.isascii() and (m.end() >= len(core) or core[m.end()].isalpha() or m.end() == len(core))
        if not inword:
            note = inner
            core = (core[:m.start()] + ' ' + core[m.end():]).strip()
    pos = ''
    pm = POS_TAIL.search(core)
    if pm:
        pos = pm.group(1)
        core = core[:pm.start()].strip()
    form = re.sub(r'\s+', ' ', core).strip(' ;；,，→⇒')
    italic = bool(re.search(r'<i>', left))
    bare = form.replace('（', '(').replace('）', ')')
    if re.match(r'^-.*-$', bare) and len(bare) > 2:
        kind = 'link'            # 连接字母
    elif bare.endswith('-') and not bare.startswith('-'):
        kind = 'prefix'
    elif bare.startswith('-'):
        kind = 'suffix'
    elif italic and not re.search(r'[A-Za-z]{2,}', POS_TAIL.sub('', text_of(re.sub(r'<i>.*?</i>', ' ', left)))):
        kind = 'root'
    else:
        kind = 'base'            # 词基(现成的单词)
    if not re.match(r"^-?[A-Za-z()（）'’\- ]{1,30}-?$", form):
        kind = 'note'            # 解析不了的成分, 原样显示
        form = lt
    d = {'f': form, 'k': kind}
    if gloss:
        d['g'] = gloss
    if pos:
        d['pos'] = pos
    if note:
        d['note'] = note
    return d


def parse_analysis(h):
    """［ ... ］内部 -> (parts, lit 字面含义, raw html)"""
    raw = h
    lit = ''
    m = re.search(r'“(.+?)”', text_of(h))
    if m:
        lit = m.group(1).strip()
    # 去掉 →“...”→ 部分后再切成分
    body = re.split(r'(?:→|⇒)?\s*“', h, maxsplit=1)[0]
    body = re.sub(r'[→⇒]\s*$', '', body.strip())
    parts = []
    for seg in split_top(body, ';；'):
        seg = re.sub(r'[→⇒]\s*$', '', seg).strip()
        if not text_of(seg):
            continue
        p = parse_part(seg)
        if p['f']:
            parts.append(p)
    return parts, lit, raw


RE_POS_START = r'(?:[ⅠⅡI]\s*)?<i>\s*(?:n|v|vt|vi|a|ad)\.'


def find_bracket(h):
    """找第一个顶层 ［...］, 返回 (start, end, 右括号宽度)。容忍原书漏排右括号。"""
    s = h.find('［')
    if s < 0:
        return None
    depth = 0
    for i in range(s, len(h)):
        if h[i] == '［':
            depth += 1
        elif h[i] == '］':
            depth -= 1
            if depth == 0:
                return s, i, 1
    e = h.find('］', s)
    if e > 0:
        return s, e, 1
    m = re.search(r'→\s*(?=%s)' % RE_POS_START, h[s:])
    if m:
        return s, s + m.end(), 0
    return None


ROMAN = r'(?:[ⅠⅡⅢⅣⅤ]|\bI(?=\s*<i>))'
RE_GROUP = re.compile(r'\s*(?:→\s*)?(?=%s\s*<i>\s*%s)' % (ROMAN, POS_ONE))


def split_senses(h):
    """释义部分 -> [{d 释义, ex [例句], r 词性分组序号}]"""
    h = h.strip()
    if not text_of(h):
        return []
    out = []
    groups = [g for g in RE_GROUP.split(h) if text_of(g)]
    for gi, g in enumerate(groups):
        g = balance(g)
        rm = re.match(r'^\s*(%s)\s*' % ROMAN, g)
        roman = ''
        if rm and len(groups) > 1 or rm and re.match(r'^\s*[ⅠⅡⅢⅣⅤ]', g):
            roman = {'I': 'Ⅰ'}.get(rm.group(1), rm.group(1))
            g = g[rm.end():]
        lead = ''
        first = True
        for pc in re.split('(?=[%s])' % CIRC, g):
            pc = balance(pc)
            t = text_of(pc)
            if not t:
                continue
            if t[0] not in CIRC and not RE_CJK.search(t) and len(t) < 16 and re.match(r'^\s*<i>', pc):
                lead = pc           # 只有词性标记, 归到下一义项
                continue
            segs = re.split(r'\s*／\s*|\s+/\s+|(?<=[\u4e00-\u9fff）)])\s*/\s*(?=[A-Za-z“])', pc)
            d = balance((lead + ' ' + segs[0]).strip()) if lead else balance(segs[0])
            lead = ''
            sense = {'d': d}
            ex = [balance(x) for x in segs[1:] if text_of(x)]
            if ex:
                sense['ex'] = ex
            if roman and first:
                sense['r'] = roman
            first = False
            out.append(sense)
    return out


def zh_gloss(h):
    """从释义里抽出中文部分, 给卡片/选择题用。"""
    t = text_of(h)
    t = re.sub('^[%s]\\s*' % CIRC, '', t)
    m = RE_CJK.search(t)
    if not m:
        return ''
    i = m.start()
    # 中文前紧贴的括号/方括号一并带上
    while i > 0 and t[i - 1] in '（(［〔“':
        i -= 1
    z = t[i:].strip()
    return z


HEAD_WORD = re.compile(r'^\s*(?:[∇▷]\s*)?<b>\s*([^<]{1,60}?)\s*(?:<sup>\s*(?:<b>)?\s*(\d)\s*(?:</b>)?\s*</sup>)?\s*</b>')


def parse_entry(b):
    """一个词条段落 -> dict; 不是词条返回 None"""
    h = b['h']
    m = HEAD_WORD.match(h)
    if not m:
        return None
    word = text_of(m.group(1)).strip()
    if not re.match(r"^[A-Za-z][A-Za-z\-'’. ()/]*$", word):
        return None
    rest = h[m.end():]
    br = find_bracket(rest)
    e = {'w': word}
    if m.group(2):
        e['hom'] = int(m.group(2))
    if br and not text_of(rest[:br[0]]).strip():
        parts, lit, raw = parse_analysis(rest[br[0] + 1:br[1]])
        e['parts'] = parts
        if lit:
            e['lit'] = lit
        e['an'] = balance(rest[br[0] + 1:br[1]])
        rest = rest[br[1] + br[2]:]
    elif br is None and not re.match(r'\s*(<i>|[ⅠI]\s)', rest):
        return None
    senses = split_senses(rest)
    if senses:
        e['senses'] = senses
        z = [zh_gloss(s['d']) for s in senses]
        z = [x for x in z if x]
        if z:
            e['zh'] = '；'.join(z) if len(z) <= 3 else '；'.join(z[:3])
    pm = re.match(r'\s*(?:[ⅠI]\s*)?<i>\s*([a-z.&;\s]+?)\s*</i>', rest)
    if pm:
        e['pos'] = html.unescape(pm.group(1)).strip()
    return e


def parse_brief_word(h):
    """第三部分的例词行: 'acuity［acu; -ity n.］ n. 尖锐；敏锐'
    或 'acrobat n. 走钢丝者［bat＝going］' """
    m = re.match(r"^\s*((?:<b>)?[A-Za-z][A-Za-z\-'’. ]*?(?:</b>)?)\s*(?=［|<i>|[%s（(])" % CJK, h)
    if not m:
        return None
    word = text_of(m.group(1))
    rest = h[m.end():]
    e = {'w': word}
    br = find_bracket(rest)
    if br:
        inner = rest[br[0] + 1:br[1]]
        if not text_of(rest[:br[0]]).strip():
            parts, lit, _ = parse_analysis(inner)
            e['parts'] = parts
            e['an'] = balance(inner)
            rest = rest[br[1] + br[2]:]
        else:
            # 方括号在后面: 是对词基/词根的补充说明
            tail = rest[br[1] + br[2]:]
            if not text_of(tail):
                e['note'] = balance(inner)
                rest = rest[:br[0]]
    pm = re.match(r'\s*<i>\s*([a-z.&;\s]+?)\s*</i>', rest)
    if pm:
        e['pos'] = html.unescape(pm.group(1)).strip()
        rest = rest[pm.end():]
    e['d'] = balance(rest)
    e['zh'] = text_of(rest)
    return e


# ----------------------------------------------------------------------------
# 3. 词素标题解析
# ----------------------------------------------------------------------------
def parse_morph_head(h):
    """'ag, act［L］= to do or drive 做；驱使' -> forms/origin/en/zh"""
    SUP = str.maketrans('0123456789', '⁰¹²³⁴⁵⁶⁷⁸⁹')
    h = re.sub(r'<sup>(?:<b>)?\s*(\d)\s*(?:</b>)?</sup>', lambda m: m.group(1).translate(SUP), h)
    t = text_of(h)
    t = re.sub(r'^〔\d+〕\s*', '', t)
    t = re.sub(r'^\d+\s+', '', t)
    t = t.replace('i n-', 'in-')
    t = re.sub(r'\s+([⁰¹²³⁴⁵⁶⁷⁸⁹])', r'\1', t)
    d = {}
    # 语源: ［L］ 或 （L acus）
    m = re.search(r'［([A-Za-z, ]+)］', t)
    src = ''
    if m:
        d['origin'] = m.group(1).strip()
        head, tail = t[:m.start()], t[m.end():]
    else:
        m = re.search(r'[（(]\s*((?:L|GK|F|OE|ME|ON|OF|G|IT|SP|SKT|AR|OHG|MnE|D|Du|Gmc|Sp|It|Celt|Scand|AF|LL|ML|NL|Heb|Pers|Skt)\b[^）)]*)[）)]', t)
        if m:
            src = m.group(1).strip()
            d['origin'] = re.match(r'[A-Za-z]+', src).group(0)
            d['etymon'] = src
            head, tail = t[:m.start()], t[m.end():]
        else:
            mm = re.search(r'[＝=]', t)
            head, tail = (t[:mm.start()], t[mm.start():]) if mm else (t, '')
    head = head.strip()
    # 词性标记(后缀)
    pm = re.search(r'\s*((?:n|v|a|ad)\.(?:\s*&\s*(?:n|v|a|ad)\.)*)\s*$', head)
    tail = tail.strip()
    pm2 = re.match(r'^((?:n|v|a|ad)\.(?:\s*&\s*(?:n|v|a|ad)\.)*)\s*', tail)
    if pm:
        d['pos'] = pm.group(1)
        head = head[:pm.start()].strip()
    elif pm2:
        d['pos'] = pm2.group(1)
        tail = tail[pm2.end():]
    d['title'] = head
    d['forms'] = morph_forms(head)
    tail = re.sub(r'^[＝=]\s*', '', tail).strip()
    d['meaning'] = tail
    m = RE_CJK.search(tail)
    if m and not tail.startswith('表示'):
        i = m.start()
        while i > 0 and tail[i - 1] in '“（(':
            i -= 1
        en = tail[:i].strip(' ;；,，')
        if en:
            d['en'] = en
        d['zh'] = tail[i:].strip()
    else:
        d['zh'] = tail if RE_CJK.search(tail) else ''
        if not d['zh']:
            d['en'] = tail
    return d


def morph_forms(head):
    """'am(at)' -> ['am','amat'];  'ag, act' -> ['ag','act'];  'a-（an-）' -> ['a-','an-']"""
    s = head.replace('（', '(').replace('）', ')').replace('，', ',')
    s = re.sub(r'[\d⁰¹²³⁴⁵⁶⁷⁸⁹]+', '', s)          # 去掉同形编号上标
    s = re.sub(r'\betc\.?', '', s)
    out = []
    for seg in re.split(r'[,;]\s*', s):
        seg = seg.strip()
        if not seg:
            continue
        m = re.match(r'^(-?[A-Za-z]+-?)\s*\(\s*(-?[A-Za-z]+-?)\s*\)\s*(-?)$', seg)
        if m:
            a, b, tail = m.group(1), m.group(2), m.group(3)
            if tail == '-' and not b.startswith('-') and not a.endswith('-'):
                out += [a + '-', a + b + '-']           # acr(o)-  -> acr-, acro-
            elif a.endswith('-') or a.startswith('-') or b.startswith('-') or b.endswith('-'):
                out += [a, b]                           # a-(an-) -> a-, an-
            else:
                out += [a, a + b]                       # am(at) -> am, amat
            continue
        for x in re.findall(r'-?[A-Za-z]+-?', seg):
            out.append(x)
    seen, res = set(), []
    for x in out:
        if x not in seen:
            seen.add(x)
            res.append(x)
    return res


# ----------------------------------------------------------------------------
# 4. 练习与答案
# ----------------------------------------------------------------------------
RE_SEC = re.compile(r'^<b>\s*(\d+)\s*．\s*［(.+?)］\s*[：:]?\s*</b>\s*[：:]?')


def parse_exercise(blocks):
    """练习块 -> sections[{no,type,items[...]}]"""
    secs = []
    cur = None
    for b in blocks:
        h = b['h']
        m = RE_SEC.match(h)
        if m:
            cur = {'no': int(m.group(1)), 'type': m.group(2), 'items': []}
            secs.append(cur)
            rest = h[m.end():].strip()
            if text_of(rest):
                cur['items'].append({'k': 'p', 'h': rest})
            continue
        if cur is None:
            cur = {'no': 0, 'type': '', 'items': []}
            secs.append(cur)
        if b['tag'] == 'table':
            cur['items'].append({'k': 'table', 'rows': b['rows']})
            continue
        t = b['t']
        if re.match(r'^［?提示', t):
            cur['items'].append({'k': 'hint', 'h': h})
        elif re.match(r'^<b>\s*[A-H]\s*</b>|^<b>\s*[A-H]\s*[．.]', h) or re.match(r'^[A-H]\s+\S', t) and b['tag'] == 'p':
            cur['items'].append({'k': 'sub', 'h': h})
        elif t and t[0] in CIRC:
            cur['items'].append({'k': 'q', 'h': h})
        else:
            cur['items'].append({'k': 'p', 'h': h})
    for s in secs:
        build_match(s)
    return [s for s in secs if s['items'] or s['type']]


def build_match(sec):
    """［同义相连］: 把左右两列整理成可交互的配对题组。"""
    if sec['type'] != '同义相连':
        return
    groups = []
    cur = None
    label = ''
    for it in sec['items']:
        if it['k'] == 'sub':
            label = it['h']
            cur = None
            continue
        pairs = []
        if it['k'] == 'table':
            for r in it['rows']:
                cells = [c for c in r if text_of(c)]
                if len(cells) >= 2 and text_of(cells[0])[:1] in CIRC:
                    pairs.append((cells[0], cells[1]))
        elif it['k'] == 'q':
            m = re.match(r'^(.*?)\s*[（(]\s*[）)]\s*([a-z]\s*[.．].*)$', it['h'])
            if m:
                pairs.append((m.group(1), m.group(2)))
        if not pairs:
            continue
        if cur is None:
            cur = {'label': label, 'left': [], 'right': []}
            groups.append(cur)
        for l, r in pairs:
            lt = text_of(l)
            cur['left'].append({'n': lt[0], 'h': balance(l[l.find(lt[0]) + 1:]) if lt[0] in l else l})
            rt = text_of(r)
            mm = re.match(r'^([a-z])\s*[.．]\s*', rt)
            if mm:
                idx = r.find(mm.group(0)[-1]) if mm.group(0)[-1] in r else -1
                rh = re.sub(r'^\s*[a-z]\s*[.．]\s*', '', r, count=1)
                cur['right'].append({'n': mm.group(1), 'h': balance(rh)})
    groups = [g for g in groups if len(g['left']) >= 2 and len(g['left']) == len(g['right'])]
    if groups:
        sec['match'] = groups


def split_answers(blocks, head_re):
    """答案附录 -> {练习号: {题号: [html 行]}}"""
    res = {}
    cur_ex = None
    cur_sec = None
    for b in blocks:
        t = b['t']
        m = head_re.match(t)
        if m and len(t) < 12:
            cur_ex = res.setdefault(int(m.group(1)), {})
            cur_sec = None
            continue
        if cur_ex is None:
            continue
        if b['tag'] == 'table':
            if cur_sec is not None:
                cur_sec.append({'rows': b['rows']})
            continue
        m = re.match(r'^(\d+)\s*．\s*', t)
        h = b['h']
        if m:
            cur_sec = cur_ex.setdefault(int(m.group(1)), [])
            h = re.sub(r'^\s*(?:<b>)?\s*\d+\s*．\s*(?:</b>)?\s*', '', h, count=1)
        if cur_sec is None:
            cur_sec = cur_ex.setdefault(0, [])
        if text_of(h):
            cur_sec.append(h)
    return res


def attach_answers(ex_secs, ans):
    if not ans:
        return
    for s in ex_secs:
        a = ans.get(s['no'])
        if not a:
            continue
        s['answer'] = a
        if 'match' in s:
            # 把 "A．①—b" / "①—b ②—c" 解析成 key
            txt = ' '.join(x if isinstance(x, str) else '' for x in a)
            txt = text_of(txt)
            chunks = re.split(r'(?=(?<![A-Za-z])[A-H]\s*[．.])', txt)
            keys = []
            for ch in chunks:
                pairs = re.findall('([%s])\\s*[—－\\-–]+\\s*([a-z])' % CIRC, ch)
                if pairs:
                    keys.append({p: q for p, q in pairs})
            if len(keys) == len(s['match']):
                for g, k in zip(s['match'], keys):
                    if all(l['n'] in k for l in g['left']):
                        g['key'] = k


# ----------------------------------------------------------------------------
# 5. 各部分组装
# ----------------------------------------------------------------------------
def is_derived(b):
    return b['t'][:1] in '∇▷'


def build_detailed(blocks, head_test, ex_test, kind, id_prefix):
    """精讲部分(120 词根 / 56 前缀 / 45 后缀)。返回 (intro_blocks, items)"""
    intro, items = [], []
    cur = None
    mode = 'intro'
    exbuf = []
    last_entry = None
    merged = []
    for b in blocks:
        if merged and merged[-1].get('_cut') and b['tag'] == merged[-1]['tag']:
            p = merged[-1]
            p['h'] = clean_inline(p['h'] + ' ' + b['h'])
            p['t'] = text_of(p['h'])
            p.pop('_cut')
            continue
        b = dict(b)
        if HEAD_WORD.match(b['h']) and '［' in b['h'] and find_bracket(b['h']) is None:
            b['_cut'] = True
        merged.append(b)
    for b in merged:
        if head_test(b):
            if cur is not None and exbuf:
                cur['exercise'] = parse_exercise(exbuf)
            exbuf = []
            hd = parse_morph_head(b['h'])
            m = re.match(r'^〔?(\d+)〕?', b['t'])
            no = int(m.group(1))
            if items and no <= items[-1]['no']:
                no = items[-1]['no'] + 1      # 原书有重号(如两个〔62〕), 按顺序顺延
            cur = {'id': '%s%d' % (id_prefix, no), 'no': no, 'kind': kind, 'level': 1,
                   'head': b['h'], 'blocks': []}
            cur.update(hd)
            items.append(cur)
            mode = 'body'
            last_entry = None
            continue
        if cur is None:
            intro.append(b)
            continue
        if ex_test(b):
            mode = 'ex'
            continue
        if mode == 'ex':
            exbuf.append(b)
            continue
        if b['tag'] == 'table':
            cur['blocks'].append({'k': 'table', 'rows': b['rows']})
            last_entry = None
            continue
        e = parse_entry(b)
        if e is not None:
            derived = is_derived(b) or (b['tag'] == 'bq' and last_entry is not None) \
                or (last_entry is not None and 'parts' not in e and last_entry.get('_open'))
            if derived and last_entry is not None:
                e.pop('senses', None)
                br = find_bracket(b['h'])
                rest = b['h'][br[1] + br[2]:] if br else b['h'][HEAD_WORD.match(b['h']).end():]
                e['d'] = balance(rest)
                e['zh'] = zh_gloss(rest) or text_of(rest)
                last_entry.setdefault('der', []).append(e)
                last_entry['_open'] = True
            else:
                if last_entry is not None:
                    last_entry.pop('_open', None)
                cur['blocks'].append({'k': 'entry', 'e': e})
                last_entry = e
            continue
        # 普通段落: 如果紧跟词条且很像被拆开的例句译文, 并回上一词条
        cur['blocks'].append({'k': 'p', 'h': b['h']})
        if last_entry is not None:
            last_entry.pop('_open', None)
        last_entry = None
    if cur is not None and exbuf:
        cur['exercise'] = parse_exercise(exbuf)
    for it in items:
        for bl in it['blocks']:
            if bl['k'] == 'entry':
                bl['e'].pop('_open', None)
    return intro, items


def build_brief(blocks, head_test, kind, id_prefix):
    """简介部分(330 词根 / 182 前缀 / 162 后缀)"""
    intro, items = [], []
    cur = None
    started = False
    outro = []
    for b in blocks:
        t = b['t']
        if re.match(r'^[A-Z]$', t):
            started = True
            continue
        if not started:
            intro.append(b)
            continue
        if head_test(b):
            hd = parse_morph_head(b['h'])
            if not hd['forms']:
                continue
            cur = {'id': '%s%d' % (id_prefix, len(items) + 1), 'no': len(items) + 1, 'kind': kind,
                   'level': 2, 'head': b['h'], 'words': []}
            cur.update(hd)
            items.append(cur)
            continue
        if cur is None:
            continue
        if b['tag'] == 'bq':
            w = parse_brief_word(b['h'])
            if w:
                cur['words'].append(w)
            else:
                cur.setdefault('notes', []).append(b['h'])
        else:
            outro.append(b)
    return intro, items, outro


def article(blocks, title=None, aid=None):
    out = []
    for b in blocks:
        if b['tag'] == 'table':
            out.append({'k': 'table', 'rows': b['rows']})
        elif b['tag'] == 'hr':
            continue
        else:
            cls = b['cls']
            k = 'p'
            if b['tag'] == 'bq':
                k = 'q%d' % min(b['depth'], 3)
            if re.match(r'^<b>[^<]{1,40}</b>$', b['h']) and len(b['t']) < 40:
                k = 'h'
            if '<img' in b['h'] and not text_of(b['h']):
                k = 'img'
            out.append({'k': k, 'h': b['h'], **({'id': b['id']} if b.get('id') else {})})
    return out


# ----------------------------------------------------------------------------
# main
# ----------------------------------------------------------------------------
def main():
    epubs = [f for f in os.listdir(ROOT) if f.lower().endswith('.epub')]
    if not epubs:
        sys.exit('工程根目录下没有找到 epub')
    zf = zipfile.ZipFile(os.path.join(ROOT, epubs[0]))
    os.makedirs(os.path.join(OUT, 'img'), exist_ok=True)
    F = {}

    def blk(a, b=None):
        res = []
        for n in range(a, (b or a) + 1):
            if n not in F:
                F[n] = load_blocks(zf, n)
            res += F[n]
        return res

    # ---------------- 书一: 词根 ----------------
    root_head = lambda b: bool(re.match(r'^〔\d+〕', b['t'])) and re.search(r'[＝=]', b['t']) is not None \
        and b['h'].startswith('<b>')
    root_ex = lambda b: bool(re.match(r'^练习\s*〔?\d+〕?$', b['t']))
    intro2, roots = build_detailed(blk(21, 28), root_head, root_ex, 'root', 'r')
    ans1 = split_answers(blk(35), re.compile(r'^练习\s*(\d+)$'))
    for r in roots:
        attach_answers(r.get('exercise', []), ans1.get(r['no']))

    brief_root_head = lambda b: b['tag'] == 'p' and b['h'].startswith('<i>') and re.search(r'[＝=]', b['t']) is not None
    intro3, roots3, outro3 = build_brief(blk(30, 33), brief_root_head, 'root', 'rb')

    # ---------------- 书二: 词缀 ----------------
    aff_head = lambda b: bool(re.match(r'^<b>\s*\d+\s', b['h'])) and re.search(r'[＝=]', b['t']) is not None \
        and '［' in b['t'] and b['tag'] in ('p', 'bq') and b['depth'] <= 1
    aff_ex = lambda b: bool(re.match(r'^练习\s*\d+$', b['t']))
    intro_p, prefixes = build_detailed(blk(50, 53), aff_head, aff_ex, 'prefix', 'p')
    intro_s, suffixes = build_detailed(blk(54, 57), aff_head, aff_ex, 'suffix', 's')
    ans_p = split_answers(blk(60), re.compile(r'^练习\s*(\d+)$'))
    ans_s = split_answers(blk(61), re.compile(r'^练习\s*(\d+)$'))
    for x in prefixes:
        attach_answers(x.get('exercise', []), ans_p.get(x['no']))
    for x in suffixes:
        attach_answers(x.get('exercise', []), ans_s.get(x['no']))

    brief_aff_head = lambda b: b['tag'] == 'p' and re.match(r'^-?<i>', b['h']) is not None \
        and re.search(r'［<b>', b['h']) is not None
    intro_p3, prefixes3, _ = build_brief(blk(58), brief_aff_head, 'prefix', 'pb')
    intro_s3, suffixes3, outro_s3 = build_brief(blk(59), brief_aff_head, 'suffix', 'sb')

    # ---------------- 理论章节 ----------------
    arts = []

    def add(aid, book, title, a, b=None, blocks=None):
        bl = blocks if blocks is not None else blk(a, b)
        # 去掉首个标题块
        body = article(bl)
        squash = lambda x: re.sub(r'\s+', '', x)
        if body and squash(text_of(body[0]['h'])).startswith(squash(title)[:4]):
            body = body[1:]
        arts.append({'id': aid, 'book': book, 'title': title, 'blocks': body})

    b1 = '英语词根与单词的说文解字'
    b2 = '英语词缀与英语派生词'
    add('b1-pre1', b1, '新版前言', 6)
    add('b1-pre2', b1, '再版前言', 7)
    add('b1-pre3', b1, '初版前言', 8)
    add('b1-p1', b1, '第一部分　英语词根的基本知识', 9)
    ch = ['一　什么是词根', '二　英语词汇中的词根', '三　英语词根的形态与含义之由来', '四　从词根看词缀',
          '五　从词素角度反思英语构词法', '六　形：词根的形态与派生词的词形', '七　音：词根的读音与派生词的重音',
          '八　义：词根的含义与派生词的词义', '九　性：词根的属性与派生词的词性', '十　单根词及其与同形词根的判别问题及其他']
    for i, t in enumerate(ch):
        add('b1-c%d' % (i + 1), b1, t, 10 + i)
    add('b1-notes', b1, '第一部分注释', 20)
    add('b1-p2', b1, '第二部分导读：如何阅读 120 个词根', 0, blocks=intro2)
    add('b1-p3', b1, '第三部分导读：330 个常用词根简介', 0, blocks=blk(29) + intro3 + outro3)
    add('b2-author', b2, '作者简介', 44)
    add('b2-pre1', b2, '新版前言', 45)
    add('b2-pre2', b2, '再版前言', 46)
    add('b2-pre3', b2, '前言', 47)
    add('b2-p1', b2, '第一部分　英语词缀的基本知识', 48)
    add('b2-p1q', b2, '第一部分复习思考题', 49)
    add('b2-p2a', b2, '第二部分（上）导读：56 个最常见的前缀', 0, blocks=intro_p)
    add('b2-p2b', b2, '第二部分（下）导读：45 个最常见的后缀', 0, blocks=intro_s)
    add('b2-p3a', b2, '第三部分（上）导读：较常见的前缀', 0, blocks=intro_p3)
    add('b2-p3b', b2, '第三部分（下）导读：较常见的后缀', 0, blocks=intro_s3 + outro_s3)

    # 第三部分练习(书一)
    ex3 = parse_exercise(blk(34)[1:])
    ans3 = split_answers([{'t': '练习1', 'h': '', 'tag': 'p'}] + blk(36)[1:], re.compile(r'^练习\s*(\d+)$'))
    attach_answers(ex3, ans3.get(1))

    # 图片
    used = set()
    for a in arts:
        for b in a['blocks']:
            for m in re.finditer(r'<img src="([^"]+)"', b.get('h', '')):
                used.add(m.group(1))
    for name in used:
        with open(os.path.join(OUT, 'img', name), 'wb') as f:
            f.write(zf.read('images/' + name))

    morphs = roots + roots3 + prefixes + prefixes3 + suffixes + suffixes3

    # ---------------- 索引 ----------------
    index = []
    words = {}

    def add_word(w, mid, zh, parts, lvl):
        key = w.lower()
        rec = words.get(key)
        if rec is None:
            rec = words[key] = {'w': w, 'zh': zh or '', 'm': []}
        if mid not in rec['m']:
            rec['m'].append(mid)
        if zh and (not rec['zh'] or lvl == 0 and len(zh) > len(rec['zh'])):
            rec['zh'] = zh
        if parts and 'p' not in rec:
            rec['p'] = [[p['f'], p['k'], p['g']] if p.get('g') else [p['f'], p['k']] for p in parts]

    for m in morphs:
        n_words = 0
        if m['level'] == 1:
            for bl in m['blocks']:
                if bl['k'] != 'entry':
                    continue
                e = bl['e']
                add_word(e['w'], m['id'], e.get('zh', ''), e.get('parts'), 0)
                n_words += 1
                for d in e.get('der', []):
                    add_word(d['w'], m['id'], d.get('zh', ''), d.get('parts'), 1)
                    n_words += 1
        else:
            for w in m['words']:
                add_word(w['w'], m['id'], w.get('zh', ''), w.get('parts'), 1)
                n_words += 1
        m['n'] = n_words
        index.append({k: m.get(k) for k in ('id', 'no', 'kind', 'level', 'title', 'forms', 'origin', 'pos', 'en', 'zh', 'meaning', 'n')
                      if m.get(k) not in (None, '')})

    def dump(name, obj):
        p = os.path.join(OUT, name)
        with open(p, 'w', encoding='utf-8') as f:
            json.dump(obj, f, ensure_ascii=False, separators=(',', ':'))
        return os.path.getsize(p)

    sizes = {}
    sizes['index.json'] = dump('index.json', index)
    sizes['words.json'] = dump('words.json', sorted(words.values(), key=lambda x: x['w'].lower()))
    sizes['articles.json'] = dump('articles.json', [{k: a[k] for k in ('id', 'book', 'title')} for a in arts])
    for a in arts:
        dump('art-%s.json' % a['id'], a)
    # 词素详情按组分文件
    groups = {'roots': roots, 'roots3': roots3, 'prefixes': prefixes, 'prefixes3': prefixes3,
              'suffixes': suffixes, 'suffixes3': suffixes3}
    for g, lst in groups.items():
        sizes[g + '.json'] = dump(g + '.json', lst)
    sizes['ex-roots3.json'] = dump('ex-roots3.json', ex3)

    # ---------------- 报告 ----------------
    def stat(lst):
        ent = sum(1 for m in lst for bl in m.get('blocks', []) if bl['k'] == 'entry')
        der = sum(len(bl['e'].get('der', [])) for m in lst for bl in m.get('blocks', []) if bl['k'] == 'entry')
        bw = sum(len(m.get('words', [])) for m in lst)
        exs = sum(len(m.get('exercise', [])) for m in lst)
        ans = sum(1 for m in lst for s in m.get('exercise', []) if 'answer' in s)
        mt = sum(len(s.get('match', [])) for m in lst for s in m.get('exercise', []))
        mk = sum(1 for m in lst for s in m.get('exercise', []) for g in s.get('match', []) if 'key' in g)
        return 'items=%d entries=%d derived=%d briefwords=%d exsec=%d withans=%d match=%d keyed=%d' % (
            len(lst), ent, der, bw, exs, ans, mt, mk)

    for g, lst in groups.items():
        print('%-10s %s' % (g, stat(lst)))
    print('words', len(words), 'articles', len(arts), 'images', len(used))
    for k, v in sizes.items():
        print('  %-16s %8.1f KB' % (k, v / 1024))


if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    main()
