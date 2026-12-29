// 各页面共用的展示片段：构词成分、词条卡片、词素小卡片
import { esc, icon, PART, KIND, originName, text } from './ui.js';
import { store } from './store.js';
import { findMorph } from './data.js';

const CJK = /[\u3400-\u9fff]/;

// 难度标记：三格信号条 + 颜色（1 基础 / 2 进阶 / 3 高阶 / 4 生僻）
const TIER_NAME = ['', '基础', '进阶', '高阶', '生僻'];
let TIER_MAP = null;
export const setTiers = (map) => { TIER_MAP = map; };
export function pipsHTML(t) {
  if (!t) return '';
  return `<svg class="pips t${t}" width="12" height="12" viewBox="0 0 12 12" role="img" aria-label="难度：${TIER_NAME[t]}"><title>难度：${TIER_NAME[t]}</title>${[0, 1, 2].map((i) => `<rect class="${t <= 3 && i < t ? 'on' : ''}" x="${i * 4.5}" y="${8 - i * 3.5}" width="3" height="${4 + i * 3.5}" rx="1"/>`).join('')}</svg>`;
}
export const tierMark = (w) => (TIER_MAP ? pipsHTML(TIER_MAP[String(w).toLowerCase()] || 4) : '');

/** 构词成分 → 一排小块。parts: [{f,k,g,pos,note}] 或 [[f,k,g]] */
export function partsHTML(c, parts, { gloss = true, self = null, small = false, link = true } = {}) {
  if (!parts || !parts.length) return '';
  const items = parts.map((p) => (Array.isArray(p) ? { f: p[0], k: p[1], g: p[2] } : p));
  return `<div class="parts${small ? ' parts-sm' : ''}">` + items.map((p, i) => {
    if (p.k === 'note') return `<span class="part part-note">${esc(p.f)}</span>`;
    const m = findMorph(c, p.f, p.k);
    const tag = link && m && m.id !== self ? 'a' : 'span';
    const href = tag === 'a' ? ` href="#/m/${m.id}" title="${esc(KIND[m.kind])} ${esc(m.title)}：${esc(m.meaning || '')}"` : '';
    const g = gloss && (p.g || (m && m.id !== self && !small ? (m.zh || m.en || '') : ''));
    return (i ? '<i class="plus">+</i>' : '') +
      `<${tag} class="part part-${p.k}${m && m.id === self ? ' part-self' : ''}"${href}>
        <b>${esc(p.f)}</b>${p.pos ? `<span class="ppos">${esc(p.pos)}</span>` : ''}
        ${g ? `<small>${esc(g)}</small>` : ''}
        ${small ? '' : `<em>${PART[p.k] || ''}${p.note ? ' · ' + esc(p.note) : ''}</em>`}
      </${tag}>`;
  }).join('') + '</div>';
}

/** 例句: 英文一行、译文一行 */
export function exampleHTML(h) {
  // 在标签外找第一个汉字
  let i = -1; let inTag = false;
  for (let k = 0; k < h.length; k++) {
    const ch = h[k];
    if (ch === '<') inTag = true; else if (ch === '>') inTag = false;
    else if (!inTag && CJK.test(ch)) { i = k; break; }
  }
  if (i <= 0) return `<p class="ex"><span>${h}</span></p>`;
  while (i > 0 && '“（(《'.includes(h[i - 1])) i--;
  return `<p class="ex"><span>${h.slice(0, i).trim()}</span><span class="ex-zh">${h.slice(i).trim()}</span></p>`;
}

export const starBtn = (w, src = '') =>
  `<button class="icon-btn star${store.hasWord(w) ? ' on' : ''}" data-star="${esc(w)}" data-src="${esc(src)}" title="加入 / 移出生词本">${icon('star', 17)}</button>`;
export const speakBtn = (w) => `<button class="icon-btn" data-speak="${esc(w)}" title="朗读">${icon('sound', 17)}</button>`;

/** 精讲词条卡片 */
export function entryHTML(c, e, morph) {
  const senses = (e.senses || []).map((s) => `
    <div class="sense">
      ${s.r ? `<span class="roman">${s.r}</span>` : ''}
      <div class="def hideable">${s.d}</div>
      ${(s.ex || []).map(exampleHTML).join('')}
    </div>`).join('');
  const der = (e.der || []).map((d) => `
    <div class="der-row" id="w-${esc(d.w.toLowerCase())}">
      <a class="der-w" href="#/w/${encodeURIComponent(d.w.toLowerCase())}">${tierMark(d.w)}${esc(d.w)}</a>
      ${partsHTML(c, d.parts, { gloss: false, self: morph?.id, small: true })}
      <span class="der-d hideable">${d.d || esc(d.zh || '')}</span>
      <span class="der-act">${speakBtn(d.w)}${starBtn(d.w, morph?.id)}</span>
    </div>`).join('');
  return `
  <article class="entry card" id="w-${esc(e.w.toLowerCase())}${e.hom ? '-' + e.hom : ''}">
    <header class="entry-head">
      <h3><a href="#/w/${encodeURIComponent(e.w.toLowerCase())}">${esc(e.w)}</a>${e.hom ? `<sup>${e.hom}</sup>` : ''}</h3>
      ${e.pos ? `<span class="pos">${esc(e.pos)}</span>` : ''}${tierMark(e.w)}
      <span class="grow"></span>
      ${speakBtn(e.w)}${starBtn(e.w, morph?.id)}
    </header>
    ${partsHTML(c, e.parts, { self: morph?.id })}
    ${e.lit ? `<p class="lit"><span class="lit-tag">字面义</span><span class="hideable">${esc(e.lit)}</span></p>` : ''}
    ${!e.parts?.length && e.an ? `<p class="lit">${e.an}</p>` : ''}
    <div class="senses">${senses}</div>
    ${der ? `<div class="der"><div class="der-title">派生词</div>${der}</div>` : ''}
  </article>`;
}

/** 词素列表里的小卡片 */
export function morphCard(m, art = '') {
  const done = store.isLearned(m.id);
  return `<a class="mcard card${done ? ' done' : ''}${art ? ' has-art' : ''}" href="#/m/${m.id}">${art}
    <div class="mcard-top">
      <span class="mcard-no">${m.level === 1 ? String(m.no).padStart(2, '0') : ''}</span>
      ${done ? `<span class="state ok"><i></i>已学</span>` : ''}
    </div>
    <div class="mcard-title">${esc(m.title)}</div>
    <div class="mcard-mean">${esc(m.zh || m.en || m.meaning || '')}</div>
    <div class="mcard-foot"><span>${m.origin ? esc(originName(m.origin)) : ''}</span><span class="tabular">${m.n || 0} 词</span></div>
  </a>`;
}

/** 给容器里的 朗读 / 收藏 按钮接上事件（事件委托，调用一次即可） */
export function wireActions(root, { speak, toast }) {
  root.addEventListener('click', (ev) => {
    const sp = ev.target.closest('[data-speak]');
    if (sp) { ev.preventDefault(); ev.stopPropagation(); speak(sp.dataset.speak); return; }
    const st = ev.target.closest('[data-star]');
    if (st) {
      ev.preventDefault(); ev.stopPropagation();
      const on = store.toggleWord(st.dataset.star, st.dataset.src);
      for (const b of root.querySelectorAll(`[data-star="${CSS.escape(st.dataset.star)}"]`)) b.classList.toggle('on', on);
      toast(on ? `已把 ${st.dataset.star} 加入生词本` : `已移出生词本`, on ? 'success' : '');
      return;
    }
    const hd = ev.target.closest('.selftest .hideable:not(.shown)');
    if (hd) { hd.classList.add('shown'); }
  });
}

export const tableHTML = (rows) => `<div class="tbl-wrap"><table class="tbl">${rows.map((r) => `<tr>${r.map((cell) => `<td>${cell}</td>`).join('')}</tr>`).join('')}</table></div>`;
export { text };
