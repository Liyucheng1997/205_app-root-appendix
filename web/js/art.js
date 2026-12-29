// 意象小画：每个精讲词根 / 词缀一幅 SVG 线稿（web/js/art/*.js），其余的按含义关键词借用
let P = null;
const compile = (keys) => (keys || []).map(([src, id]) => { try { return [new RegExp('\\b(' + src + ')\\b', 'i'), id]; } catch (e) { return null; } }).filter(Boolean);
export function loadArt() {
  return (P ||= Promise.all([import('./art/roots.js').catch(() => null), import('./art/affixes.js').catch(() => null)]).then(([r, a]) => ({
    ART: { ...(r?.ART || {}), ...(a?.ART || {}) },
    keys: { root: compile(r?.KEYS), prefix: compile(a?.KEYS_PREFIX), suffix: compile(a?.KEYS_SUFFIX) },
  })));
}
/** 找一幅画。m: {id, kind: 'root'|'prefix'|'suffix', en 英文含义, book 对应的书中词素 id} */
export function artOf(lib, m) {
  if (!lib || !m) return null;
  for (const id of [m.id, m.book]) if (id && lib.ART[id]) return { ...lib.ART[id], own: true };
  const text = String(m.en || '').replace(/[\u3400-\u9fff“”"]/g, ' ');
  if (!text.trim()) return null;
  for (const [re, id] of lib.keys[m.kind] || []) if (re.test(text) && lib.ART[id]) return { ...lib.ART[id], own: false };
  return null;
}
export const artSVG = (a) => `<svg class="artg" viewBox="0 0 120 120" role="img" aria-label="${String(a.alt || '').replace(/"/g, '&quot;')}">${a.svg}</svg>`;
export const artHTML = (a, cls = '') => (a ? `<span class="art ${cls}" title="${String(a.alt || '').replace(/"/g, '&quot;')}">${artSVG(a)}</span>` : '');
