// 阅读：两本书的理论章节
import { $, esc, icon } from '../ui.js';
import { loadArticles, loadArticle } from '../data.js';
import { tableHTML } from '../render.js';
import { go } from '../app.js';

export async function render(el, [id], query) {
  const arts = await loadArticles();
  if (!id) {
    const books = [...new Set(arts.map((a) => a.book))];
    el.innerHTML = `<div class="page"><header class="page-head"><div><h1>阅读</h1><p class="lead">李平武两本书里讲原理的章节：词根词缀是什么、从哪来、怎么用。</p></div></header>
      ${books.map((b) => `<h2 class="res-h">《${esc(b)}》</h2><div class="card res">${arts.filter((a) => a.book === b).map((a) => `
        <a class="res-row" href="#/read/${a.id}"><b class="res-w wide">${esc(a.title)}</b><span class="grow"></span>${icon('right', 15)}</a>`).join('')}</div>`).join('')}
    </div>`;
    return;
  }
  const a = await loadArticle(id);
  const pos = arts.findIndex((x) => x.id === id);
  const prev = arts[pos - 1]; const next = arts[pos + 1];
  el.innerHTML = `<div class="page article">
    <a class="back" href="#/read">${icon('left', 15)}阅读</a>
    <article class="card paper">
      <p class="eyebrow">《${esc(a.book)}》</p>
      <h1>${esc(a.title)}</h1>
      ${a.blocks.map((b) => {
        const h = (b.h || '').replace(/<img src="([^"]+)">/g, '<img src="data/book/img/$1" alt="">');
        const idAttr = b.id ? ` id="${b.id}"` : '';
        if (b.k === 'table') return tableHTML(b.rows);
        if (b.k === 'h') return `<h2${idAttr}>${h}</h2>`;
        if (b.k === 'img') return `<p class="fig"${idAttr}>${h}</p>`;
        if (b.k[0] === 'q') return `<p class="quote ${b.k}"${idAttr}>${h}</p>`;
        return `<p${idAttr}>${h}</p>`;
      }).join('')}
    </article>
    <nav class="pager">
      ${prev ? `<a class="pager-a card" href="#/read/${prev.id}">${icon('left', 16)}<span><small>上一篇</small><b>${esc(prev.title)}</b></span></a>` : '<span></span>'}
      ${next ? `<a class="pager-a card next" href="#/read/${next.id}"><span><small>下一篇</small><b>${esc(next.title)}</b></span>${icon('right', 16)}</a>` : '<span></span>'}
    </nav></div>`;
  // 脚注链接：本页有就滚过去，没有就去注释页
  $('.paper', el).addEventListener('click', (ev) => {
    const l = ev.target.closest('a[href^="#filepos"]');
    if (!l) return;
    ev.preventDefault();
    const tid = l.getAttribute('href').slice(1);
    const t = document.getElementById(tid);
    if (t) { t.scrollIntoView({ block: 'center' }); t.classList.add('flash'); setTimeout(() => t.classList.remove('flash'), 1600); }
    else if (id.startsWith('b1-') && id !== 'b1-notes') go('/read/b1-notes?at=' + tid);
  });
  if (query.at) {
    const t = document.getElementById(query.at);
    if (t) requestAnimationFrame(() => { t.scrollIntoView({ block: 'center' }); t.classList.add('flash'); });
  }
}
