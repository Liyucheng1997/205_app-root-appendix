// 生词本
import { $, esc, icon, toast, speak } from '../ui.js';
import { store, STEPS } from '../store.js';
import { loadCore } from '../data.js';
import { partsHTML, wireActions, speakBtn } from '../render.js';

export async function render(el) {
  const c = await loadCore();
  let filter = 'all';
  el.innerHTML = `<div class="page">
    <a class="back" href="#/review">${icon('left', 15)}练习</a>
    <header class="page-head"><div><h1>生词本</h1><p class="lead">加了星标的单词，和已学词根里的单词，都在这里按记忆曲线复习。</p></div></header>
    <div class="toolbar"><div class="seg" id="f"><button data-f="all">全部</button><button data-f="due">待复习</button><button data-f="new">新词</button><button data-f="done">已掌握</button></div></div>
    <section class="card words-card" id="list"></section></div>`;
  const page = $('.page', el);
  wireActions(page, { speak, toast });
  const fmt = (t) => { const d = Math.ceil((t - Date.now()) / 86400000); return d <= 0 ? '现在' : d === 1 ? '明天' : `${d} 天后`; };
  function paint() {
    const now = Date.now();
    for (const b of el.querySelectorAll('#f button')) b.classList.toggle('active', b.dataset.f === filter);
    const all = store.allWords().sort((a, b) => a.due - b.due);
    const list = all.filter((x) => (filter === 'due' ? x.due <= now : filter === 'new' ? !x.b : filter === 'done' ? x.b >= 5 : true));
    $('#list', el).innerHTML = list.length ? list.slice(0, 500).map((x) => {
      const bw = c.wordMap.get(x.w.toLowerCase());
      return `<div class="wrow">
        <a class="wrow-w" href="#/w/${encodeURIComponent(x.w.toLowerCase())}">${esc(x.w)}</a>
        <div class="wrow-mid">${bw?.p ? partsHTML(c, bw.p, { gloss: false, small: true }) : ''}<span>${esc(bw?.zh || '')}</span></div>
        <span class="wrow-meta muted tabular"><span class="lvl" title="熟悉程度">${'●'.repeat(Math.min(5, x.b || 0))}${'○'.repeat(Math.max(0, 5 - (x.b || 0)))}</span>${fmt(x.due)}</span>
        <span class="wrow-act">${speakBtn(x.w)}<button class="icon-btn" data-del="${esc(x.w)}" title="移出生词本">${icon('trash', 16)}</button></span>
      </div>`;
    }).join('') : `<div class="empty">${icon('star', 34, 1.4)}<p>${all.length ? '这个分类里没有单词' : '生词本还是空的。看到想记的单词，点它旁边的星标。'}</p></div>`;
  }
  $('#f', el).onclick = (ev) => { const b = ev.target.closest('button'); if (b) { filter = b.dataset.f; paint(); } };
  page.addEventListener('click', (ev) => { const b = ev.target.closest('[data-del]'); if (b) { store.removeWord(b.dataset.del); paint(); } });
  paint();
}
export { STEPS };
