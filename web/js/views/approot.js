// APP 词典里的词根 / 词缀页
import { $, $$, esc, icon, toast, speak } from '../ui.js';
import { loadCore } from '../data.js';
import { wireActions, speakBtn, starBtn } from '../render.js';
import { dictRoots, rootWords, dictPie, dictMeta, dictTop, levelTags, KIND_NAME } from '../appdict.js';
import { shortMean } from './word.js';
import { tierOf } from '../appdict.js';
import { pipsHTML } from '../render.js';
import { loadArt, artOf, artHTML } from '../art.js';
import { mindmap } from '../mindmap.js';
import { appTree } from '../mapdata.js';

const LIST = { r: '/roots', p: '/prefixes', s: '/suffixes' };

/** 一个词根下的单词列表（带考试筛选），book 词素页也复用 */
export function wordListHTML(meta, words, bit = 0, limit = 200) {
  const list = bit ? words.filter((w) => w[1] & bit) : words;
  if (!list.length) return `<p class="muted pad">这个范围里没有单词</p>`;
  return list.slice(0, limit).map(([w, lv, zh]) => `
    <div class="wrow">
      <a class="wrow-w" href="#/w/${encodeURIComponent(w.toLowerCase())}">${pipsHTML(tierOf(lv))}${esc(w)}</a>
      <div class="wrow-mid"><span class="hideable">${esc(zh)}</span>${levelTags(meta, lv).slice(0, 3).map((t) => `<span class="tag">${t}</span>`).join('')}</div>
      <span class="wrow-act">${speakBtn(w)}${starBtn(w)}</span>
    </div>`).join('') + (list.length > limit ? `<p class="muted pad">共 ${list.length} 个，只显示前 ${limit} 个</p>` : '');
}
export function levelChips(meta, words, cur) {
  const have = meta.levels.filter(([bit]) => words.some((w) => w[1] & bit));
  if (!have.length) return '';
  return `<div class="chips wrap" id="lvchips"><button class="chip${!cur ? ' active' : ''}" data-bit="0">全部 <span class="tabular">${words.length}</span></button>` +
    have.map(([bit, name]) => `<button class="chip${cur === bit ? ' active' : ''}" data-bit="${bit}">${name} <span class="tabular">${words.filter((w) => w[1] & bit).length}</span></button>`).join('') + `</div>`;
}

export async function render(el, [idStr]) {
  const id = +idStr;
  const [c, roots, meta, pie, top] = await Promise.all([loadCore(), dictRoots(), dictMeta(), dictPie(), dictTop()]);
  const r = roots?.byId.get(id);
  if (!r) { el.innerHTML = `<div class="page"><div class="empty"><p>没有找到这个词根</p></div></div>`; return; }
  const words = await rootWords(id);
  const bm = r.book && c.byId.get(r.book);
  const g = r.pie && pie ? pie.find((x) => x.id === r.pie) : null;
  const rankList = top ? top[{ r: 'roots', p: 'prefixes', s: 'suffixes' }[r.k]] : [];
  const rank = rankList.find((x) => x.id === id);
  let bit = 0;
  const { tree, art } = await appTree(c, r, words);

  el.innerHTML = `
  <div class="page morph">
    <a class="back" href="#${LIST[r.k]}?lv=3">${icon('left', 15)}${KIND_NAME[r.k]} · 词典</a>
    <section class="hero card${art ? ' with-art' : ''}">
      ${art ? `<figure class="hero-art">${artHTML(art)}<figcaption></figcaption></figure>` : ''}
      <div class="hero-meta"><span>${KIND_NAME[r.k]}</span><span class="tabular">${r.n} 个单词</span>
        ${rank ? `<span>高频榜第 ${rank.rank} 位</span>` : ''}</div>
      <h1 class="hero-title">${esc(r.f.join(', '))}</h1>
      <p class="hero-mean"><span>${esc(r.m)}</span></p>
      ${bm ? `<div class="hero-act"><a class="btn btn-primary" href="#/m/${bm.id}">看李平武的精讲：${esc(bm.title)}</a></div>` : ''}
    </section>

    <section class="card mm-card"><div class="mm-host"></div></section>
    ${g ? `<section class="card block">
      <h2 class="block-h">${icon('tree', 17)}同源词根 <span class="muted">原始印欧语 ${esc(g.root)} ${esc(g.mean)}</span></h2>
      <div class="chips wrap">${g.roots.filter((x) => x !== id).map((x) => { const o = roots.byId.get(x); return o ? `<a class="chip" href="#/a/${x}">${esc(o.f.join(', '))} <span class="muted">${esc(shortMean(o.m))}</span></a>` : ''; }).join('')}
      ${g.words.slice(0, 30).map((w) => `<a class="chip" href="#/w/${encodeURIComponent(w.toLowerCase())}">${esc(w)}</a>`).join('')}</div>
    </section>` : ''}
    ${r.rel ? `<section class="card block"><h2 class="block-h">${icon('list', 17)}含义相近的词根</h2>
      <div class="chips wrap">${r.rel.map((x) => { const o = roots.byId.get(x); return o ? `<a class="chip" href="#/a/${x}">${esc(o.f.join(', '))} <span class="muted">${esc(shortMean(o.m))}</span></a>` : ''; }).join('')}</div></section>` : ''}

    <h2 class="res-h">单词</h2>
    ${meta ? levelChips(meta, words, bit) : ''}
    <section class="card words-card" id="wl">${wordListHTML(meta, words, bit)}</section>
  </div>`;
  const page = $('.page', el);
  wireActions(page, { speak, toast });
  const off = tree.children.length ? mindmap($('.mm-host', el), tree) : ($('.mm-card', el).remove(), null);
  page.addEventListener('click', (ev) => {
    const b = ev.target.closest('#lvchips [data-bit]');
    if (!b) return;
    bit = +b.dataset.bit;
    for (const x of $$('#lvchips .chip', el)) x.classList.toggle('active', x === b);
    $('#wl', el).innerHTML = wordListHTML(meta, words, bit);
  });
  return () => { if (off) off(); };
}
