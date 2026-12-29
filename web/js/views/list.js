// 词根 / 前缀 / 后缀 列表
import { $, $$, esc, icon, debounce } from '../ui.js';
import { store } from '../store.js';
import { loadCore } from '../data.js';
import { morphCard } from '../render.js';
import { replaceQuery } from '../app.js';
import { dictRoots, dictTop } from '../appdict.js';
import { shortMean } from './word.js';
import { loadArt, artOf, artHTML } from '../art.js';

const META = {
  roots: { kind: 'root', title: '词根', book: '《英语词根与单词的说文解字》', a: '120 个最常用的词根，逐词拆解、配例句和练习。', b: '另外 330 多个常用词根，每个配一组同根词。' },
  prefixes: { kind: 'prefix', title: '前缀', book: '《英语词缀与英语派生词》', a: '56 个最常见的前缀，逐词拆解、配例句和练习。', b: '另外 180 多个较常见的前缀，多为术语前缀。' },
  suffixes: { kind: 'suffix', title: '后缀', book: '《英语词缀与英语派生词》', a: '45 个最常见的后缀，逐词拆解、配例句和练习。', b: '另外 120 多个较常见的后缀，多为术语后缀。' },
};

export async function render(el, [which], query) {
  const c = await loadCore();
  const meta = META[which];
  const all = c.index.filter((m) => m.kind === meta.kind);
  const [dict, top, lib] = await Promise.all([dictRoots(), dictTop(), loadArt()]);
  const dk = meta.kind[0];
  const rankOf = new Map((top ? top[which] : []).map((x) => [x.id, x.rank]));
  const dictList = dict ? dict.list.filter((r) => r.k === dk)
    .sort((a, b) => (rankOf.get(a.id) || 9999) - (rankOf.get(b.id) || 9999) || b.x - a.x || b.n - a.n) : [];
  let lv = query.lv === '2' ? 2 : query.lv === '3' && dictList.length ? 3 : 1;
  let q = query.q || '';
  let origin = query.o || '';
  const affix = which !== 'roots';

  el.innerHTML = `
  <div class="page">
    <header class="page-head">
      <div>
        <p class="eyebrow">${esc(meta.book)}</p>
        <h1>${meta.title}</h1>
        <p class="lead" id="lead"></p>
      </div>
      ${affix ? `<div class="seg kind-seg"><a href="#/prefixes" class="${which === 'prefixes' ? 'active' : ''}">前缀</a><a href="#/suffixes" class="${which === 'suffixes' ? 'active' : ''}">后缀</a></div>` : ''}
    </header>
    <div class="toolbar">
      <div class="seg" id="lv">
        <button data-lv="1">精讲 <span class="tabular">${all.filter((m) => m.level === 1).length}</span></button>
        <button data-lv="2">简介 <span class="tabular">${all.filter((m) => m.level === 2).length}</span></button>
        ${dictList.length ? `<button data-lv="3">词典 <span class="tabular">${dictList.length}</span></button>` : ''}
      </div>
      <div class="chips" id="origins"></div>
      <span class="grow"></span>
      <label class="searchbox">${icon('search', 16)}<input type="search" id="q" placeholder="搜形态或含义，如 spect / 看" value="${esc(q)}" autocomplete="off"></label>
    </div>
    <div class="progress-line"><div class="bar"><i id="bar"></i></div><span class="muted tabular" id="barText"></span></div>
    <div class="grid" id="grid"></div>
  </div>`;

  const grid = $('#grid', el);
  function paintDict() {
    $('#lead', el).textContent = `原 APP 词典收录的全部${meta.title}，按构词能力排序，每个都列出同根词。`;
    for (const b of $$('#lv button', el)) b.classList.toggle('active', +b.dataset.lv === 3);
    $('#origins', el).innerHTML = '';
    $('.progress-line', el).hidden = true;
    const needle = q.trim().toLowerCase();
    const shown = dictList.filter((r) => !needle || (r.f.join(' ') + ' ' + r.m).toLowerCase().includes(needle));
    grid.innerHTML = shown.length ? shown.slice(0, 400).map((r) => `<a class="mcard card has-art" href="#/a/${r.id}">${artHTML(artOf(lib, { book: r.book, kind: meta.kind, en: r.m }), 'mcard-art')}
      <div class="mcard-top"><span class="mcard-no">${rankOf.has(r.id) ? 'TOP ' + rankOf.get(r.id) : ''}</span>${r.book ? '<span class="state"><i></i>有精讲</span>' : ''}</div>
      <div class="mcard-title">${esc(r.f.join(', '))}</div>
      <div class="mcard-mean">${esc(shortMean(r.m))}</div>
      <div class="mcard-foot"><span></span><span class="tabular">${r.n} 词</span></div></a>`).join('')
      : `<div class="empty">${icon('search', 34, 1.4)}<p>没有匹配的${meta.title}</p></div>`;
    replaceQuery('/' + which, { lv: 3, q });
  }
  function paint() {
    if (lv === 3) return paintDict();
    $('.progress-line', el).hidden = false;
    const list = all.filter((m) => m.level === lv);
    $('#lead', el).textContent = lv === 1 ? meta.a : meta.b;
    for (const b of $$('#lv button', el)) b.classList.toggle('active', +b.dataset.lv === lv);
    // 语源筛选
    const os = new Map();
    for (const m of list) for (const o of (m.origin || '').split(/,\s*/).filter(Boolean)) os.set(o, (os.get(o) || 0) + 1);
    const top = [...os.entries()].sort((a, b) => b[1] - a[1]).slice(0, 5);
    const names = { L: '拉丁', GK: '希腊', F: '法语', OE: '古英语', ME: '中古英语', OF: '古法语', ON: '古诺斯', MnE: '现代英语' };
    $('#origins', el).innerHTML = top.length > 1 ? top.map(([o, n]) => `<button class="chip${origin === o ? ' active' : ''}" data-o="${o}">${names[o] || o} <span class="tabular">${n}</span></button>`).join('') : '';
    const needle = q.trim().toLowerCase();
    const shown = list.filter((m) => {
      if (origin && !(m.origin || '').split(/,\s*/).includes(origin)) return false;
      if (!needle) return true;
      return (m.title + ' ' + (m.forms || []).join(' ') + ' ' + (m.meaning || '')).toLowerCase().includes(needle);
    });
    const done = list.filter((m) => store.isLearned(m.id)).length;
    $('#bar', el).style.width = (list.length ? (done / list.length) * 100 : 0) + '%';
    $('#barText', el).textContent = `已学 ${done} / ${list.length}`;
    grid.innerHTML = shown.length ? shown.map((m) => morphCard(m, artHTML(artOf(lib, m), 'mcard-art'))).join('')
      : `<div class="empty">${icon('search', 34, 1.4)}<p>没有匹配的${meta.title}</p></div>`;
    replaceQuery('/' + which, { lv: lv === 2 ? 2 : '', q, o: origin });
  }
  for (const b of $$('#lv button', el)) b.onclick = () => { lv = +b.dataset.lv; origin = ''; paint(); };
  $('#origins', el).onclick = (ev) => { const b = ev.target.closest('[data-o]'); if (!b) return; origin = origin === b.dataset.o ? '' : b.dataset.o; paint(); };
  $('#q', el).oninput = debounce((ev) => { q = ev.target.value; paint(); }, 120);
  paint();
}
