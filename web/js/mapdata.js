// 给思维导图准备数据：词根 / 词缀 → 衍生词（按难度）+ 相关词素
import { findMorph } from './data.js';
import { loadTiers, tierOfWord, tierOf, dictRoots, dictPie, book2app, rootWords, TIERS } from './appdict.js';
import { loadArt, artOf } from './art.js';

const enc = (w) => encodeURIComponent(String(w).toLowerCase());
const norm = (f) => String(f).toLowerCase().replace(/[-()（）\s]/g, '');
const shortZh = (zh) => String(zh || '').replace(/^[①-⑳\s]+/, '').replace(/^［[^］]*］/, '').split(/[；;，,]/)[0].trim();
export function shortMean(m) {
  if (!m) return '';
  const q = m.match(/[“"]([^”"]{1,14})[”"]/);
  if (q) return q[1];
  return m.replace(/^=\s*/, '').split(/[，。,;；]/)[0].slice(0, 16);
}
const morphNode = (m) => ({ kind: 'morph', label: m.title.length > 16 ? m.forms[0] : m.title, sub: m.zh || m.en || '', href: '/m/' + m.id, tip: m.meaning || '' });
const appNode = (c, r) => {
  const bm = r.book && c.byId.get(r.book);
  return { kind: 'morph', label: r.f.slice(0, 3).join(', '), sub: shortMean(r.m), href: bm ? '/m/' + bm.id : '/a/' + r.id, tip: r.m };
};

/** 相关词素分支（来自 APP 词典：近义词根、同源词根、更多同根词） */
async function related(c, appIds, exclude, tiers) {
  const out = [];
  if (!appIds.length) return out;
  const [roots, pie, lists] = await Promise.all([dictRoots(), dictPie(), Promise.all(appIds.map(rootWords))]);
  if (!roots) return out;
  const mine = new Set(appIds);
  const rel = [...new Set(appIds.flatMap((id) => roots.byId.get(id)?.rel || []))].filter((x) => !mine.has(x)).map((x) => roots.byId.get(x)).filter(Boolean).slice(0, 6);
  if (rel.length) out.push({ kind: 'branch', label: '含义相近', side: 'L', children: rel.map((r) => appNode(c, r)) });
  const gids = [...new Set(appIds.map((id) => roots.byId.get(id)?.pie).filter(Boolean))];
  for (const gid of gids.slice(0, 1)) {
    const g = pie?.find((x) => x.id === gid);
    const sibs = (g?.roots || []).filter((x) => !mine.has(x)).map((x) => roots.byId.get(x)).filter(Boolean).slice(0, 6);
    if (sibs.length) out.push({ kind: 'branch', label: '同源', sub: g.root, side: 'L', tip: `原始印欧语 ${g.root} ${g.mean}`, children: sibs.map((r) => appNode(c, r)) });
  }
  const seen = new Set(exclude);
  const more = lists.flat().filter((w) => { const k = w[0].toLowerCase(); if (seen.has(k) || !w[1]) return false; seen.add(k); return true; })
    .map((w) => ({ w: w[0], zh: w[2], t: tierOf(w[1]) })).sort((a, b) => a.t - b.t || a.w.length - b.w.length).slice(0, 10);
  if (more.length) out.push({ kind: 'branch', label: '更多同根词', sub: '词典', side: 'L', children: more.map((x) => ({ kind: 'word', label: x.w, sub: shortZh(x.zh.replace(/^[a-z]+\.\s*/, '')), tier: x.t, href: '/w/' + enc(x.w), tip: x.zh })) });
  return out;
}

/** 书里的词根 / 词缀 */
export async function bookTree(c, m) {
  const [tiers, lib, b2a] = await Promise.all([loadTiers(), loadArt(), book2app()]);
  const T = (w) => tierOfWord(tiers, w) || undefined;
  const wordNode = (w, zh, parts) => ({ kind: 'word', label: w, sub: shortZh(zh), tier: T(w), href: '/w/' + enc(w), tip: zh || '', _parts: parts });
  const self = new Set((m.forms || []).map(norm));
  const partKind = m.kind;
  const entries = m.level === 1 ? m.blocks.filter((b) => b.k === 'entry').map((b) => b.e) : m.words;
  const total = entries.reduce((a, e) => a + 1 + (e.der?.length || 0), 0);

  // 按词条里实际出现的形态分组（ag / act，ad- / ac- / af- …）
  const groups = new Map();
  for (const e of entries) {
    const ps = e.parts || [];
    const hit = ps.find((p) => self.has(norm(p.f))) || (partKind === 'suffix' ? [...ps].reverse() : ps).find((p) => p.k === partKind);
    const key = hit ? hit.f.replace(/[()（）]/g, '') : '其他';
    const n = wordNode(e.w, e.zh, ps);
    if (e.der?.length) { n.children = e.der.map((d) => wordNode(d.w, d.zh, d.parts)); n.collapsed = total > 34; }
    (groups.get(key) || groups.set(key, []).get(key)).push(n);
  }
  let branches = [];
  const small = [...groups.entries()].filter(([k, v]) => v.length === 1 && groups.size > 6);
  if (small.length > 1) { for (const [k] of small) groups.delete(k); groups.set('其他形态', small.flatMap(([, v]) => v)); }
  if (groups.size === 1) branches = [...groups.values()][0];
  else branches = [...groups.entries()].sort((a, b) => b[1].length - a[1].length).map(([k, v]) => ({ kind: 'branch', label: k, sub: v.length + ' 词', children: v }));

  // 常搭配的词素：统计这些单词里出现的其它前缀 / 后缀 / 词根
  const cnt = new Map();
  const bump = (parts) => { for (const p of parts || []) { if (!['root', 'prefix', 'suffix'].includes(p.k) || self.has(norm(p.f))) continue; const o = findMorph(c, p.f, p.k); if (o && o.id !== m.id) cnt.set(o, (cnt.get(o) || 0) + 1); } };
  for (const e of entries) { bump(e.parts); for (const d of e.der || []) bump(d.parts); }
  const top = (kind, n) => [...cnt.entries()].filter(([o]) => o.kind === kind).sort((a, b) => b[1] - a[1] || a[0].level - b[0].level).slice(0, n).map(([o]) => morphNode(o));
  const rel = [];
  for (const [kind, name, n] of m.kind === 'root' ? [['prefix', '常搭配的前缀', 5], ['suffix', '常搭配的后缀', 5]] : [['root', '常搭配的词根', 7], [m.kind === 'prefix' ? 'suffix' : 'prefix', m.kind === 'prefix' ? '常搭配的后缀' : '常搭配的前缀', 4]]) {
    const ch = top(kind, n);
    if (ch.length >= 2) rel.push({ kind: 'branch', label: name, side: 'L', children: ch });
  }
  const have = new Set(entries.flatMap((e) => [e.w, ...(e.der || []).map((d) => d.w)]).map((w) => w.toLowerCase()));
  rel.push(...await related(c, (b2a && b2a[m.id]) || [], have, tiers));

  const art = artOf(lib, m);
  return { tree: { label: m.title, sub: m.zh || m.en || m.meaning || '', art: art?.svg, children: [...branches, ...rel] }, art, hasTiers: !!tiers };
}

/** APP 词典里的词根：单词按难度分成几支 */
export async function appTree(c, r, words) {
  const [tiers, lib] = await Promise.all([loadTiers(), loadArt()]);
  const kind = { r: 'root', p: 'prefix', s: 'suffix' }[r.k];
  const by = [[], [], [], [], []];
  for (const w of words) by[tierOf(w[1])].push(w);
  const branches = [1, 2, 3, 4].filter((t) => by[t].length).map((t) => ({
    kind: 'branch', label: TIERS[t].name, sub: by[t].length + ' 词', collapsed: t === 4 && words.length > 30,
    children: by[t].slice(0, t === 4 ? 10 : 14).map((w) => ({ kind: 'word', label: w[0], sub: shortZh(w[2].replace(/^[a-z]+\.\s*/, '')), tier: t, href: '/w/' + enc(w[0]), tip: w[2] })),
  }));
  const rel = await related(c, [r.id], new Set(words.map((w) => w[0].toLowerCase())), tiers);
  const art = artOf(lib, { id: null, book: r.book, kind, en: r.m });
  return { tree: { label: r.f.slice(0, 3).join(', '), sub: shortMean(r.m), art: art?.svg, children: [...branches, ...rel.filter((b) => b.label !== '更多同根词')] }, art };
}
