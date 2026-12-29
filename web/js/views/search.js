// 查词：同时搜 词根词缀 / 书里的单词 / APP 词典
import { $, esc, icon, toast, speak, debounce, KIND } from '../ui.js';
import { loadCore } from '../data.js';
import { partsHTML, wireActions, speakBtn, starBtn } from '../render.js';
import { replaceQuery } from '../app.js';
import { appSearch } from '../appdict.js';

export async function render(el, _p, query) {
  const c = await loadCore();
  let q = query.q || '';
  el.innerHTML = `
  <div class="page">
    <header class="page-head"><div><h1>查词</h1><p class="lead">输入单词、词根词缀或中文含义。</p></div></header>
    <label class="search-pill card big">${icon('search', 19)}
      <input type="search" id="q" placeholder="例如 transport、spect、-tion、看" value="${esc(q)}" autocomplete="off" spellcheck="false" autofocus>
    </label>
    <div id="out"></div>
  </div>`;
  const out = $('#out', el);
  wireActions($('.page', el), { speak, toast });
  let seq = 0;

  async function run() {
    const my = ++seq;
    const needle = q.trim().toLowerCase();
    replaceQuery('/search', { q });
    if (!needle) {
      out.innerHTML = `<div class="hint-grid">
        ${['transport', 'inspect', 'biology', 'predict', 'spect', 'un-', '-able', '水'].map((x) => `<button class="chip" data-q="${esc(x)}">${esc(x)}</button>`).join('')}
      </div>`;
      return;
    }
    const bare = needle.replace(/^-|-$/g, '');
    const isZh = /[\u3400-\u9fff]/.test(needle);
    // 词素
    const wordRe = new RegExp('(^|[^a-z])' + needle.replace(/[^a-z ]/g, ''), 'i');
    const morphs = c.index.map((m) => {
      const forms = (m.forms || []).map((f) => f.toLowerCase());
      const fb = forms.map((f) => f.replace(/-/g, ''));
      let s = 0;
      if (forms.includes(needle) || fb.includes(bare)) s = 100;
      else if (!isZh && bare.length >= 2 && fb.some((f) => f.startsWith(bare))) s = 60;
      else if (isZh ? (m.meaning || '').includes(needle) : wordRe.test(m.meaning || '')) s = isZh ? 50 : 30;
      if (s && needle.startsWith('-') && m.kind !== 'suffix') s -= 40;
      if (s && needle.endsWith('-') && m.kind !== 'prefix') s -= 40;
      return s > 0 ? { m, s: s + (m.level === 1 ? 5 : 0) } : null;
    }).filter(Boolean).sort((a, b) => b.s - a.s).slice(0, 12);
    // 书里的单词
    const words = [];
    if (!isZh && bare !== needle && bare.length >= 2) {
      // "-tion" 找以它结尾的词，"un-" 找以它开头的词
      for (const w of c.words) { const k = w.w.toLowerCase(); if (needle.startsWith('-') ? k.endsWith(bare) : k.startsWith(bare)) words.push(w); }
    } else if (!isZh) {
      for (const w of c.words) { const k = w.w.toLowerCase(); if (k === needle) words.unshift(w); else if (k.startsWith(needle)) words.push(w); }
      if (words.length < 30 && needle.length >= 3) for (const w of c.words) { const k = w.w.toLowerCase(); if (!k.startsWith(needle) && k.includes(needle)) words.push(w); }
    } else {
      for (const w of c.words) if ((w.zh || '').includes(needle)) words.push(w);
    }
    const shown = words.slice(0, 60);

    let html = '';
    if (morphs.length) {
      html += `<h2 class="res-h">词根词缀 <span class="tabular muted">${morphs.length}</span></h2><div class="card res">` + morphs.map(({ m }) => `
        <a class="res-row" href="#/m/${m.id}">
          <span class="res-kind">${KIND[m.kind]}</span>
          <b class="res-w">${esc(m.title)}</b>
          <span class="res-d">${esc(m.meaning || '')}</span>
          <span class="muted tabular">${m.n} 词</span>${icon('right', 15)}
        </a>`).join('') + `</div>`;
    }
    if (shown.length) {
      html += `<h2 class="res-h">书中单词 <span class="tabular muted">${words.length}</span></h2><div class="card res">` + shown.map((w) => `
        <a class="res-row" href="#/w/${encodeURIComponent(w.w.toLowerCase())}">
          <b class="res-w">${esc(w.w)}</b>
          ${partsHTML(c, w.p, { gloss: false, small: true, link: false })}
          <span class="res-d">${esc(w.zh || '')}</span>
          <span class="res-act">${speakBtn(w.w)}${starBtn(w.w)}</span>
        </a>`).join('') + (words.length > shown.length ? `<p class="res-more muted">还有 ${words.length - shown.length} 个，继续输入可以缩小范围</p>` : '') + `</div>`;
    }
    out.innerHTML = html || `<div class="empty">${icon('search', 34, 1.4)}<p>正在查找…</p></div>`;

    // APP 词典（数据量大，分片按需加载）
    const app = await appSearch(needle, 40).catch(() => null);
    if (my !== seq) return;
    if (app && app.length) {
      const have = new Set(shown.map((w) => w.w.toLowerCase()));
      const extra = app.filter((w) => !have.has(w.w.toLowerCase()));
      if (extra.length) {
        html += `<h2 class="res-h">词典 <span class="tabular muted">${extra.length}</span></h2><div class="card res">` + extra.map((w) => `
          <a class="res-row" href="#/w/${encodeURIComponent(w.w.toLowerCase())}">
            <b class="res-w">${esc(w.w)}</b>
            <span class="res-d">${esc(w.zh || '')}</span>
            <span class="res-act">${speakBtn(w.w)}${starBtn(w.w)}</span>
          </a>`).join('') + `</div>`;
      }
    }
    out.innerHTML = html || `<div class="empty">${icon('search', 34, 1.4)}<p>没有找到「${esc(q)}」</p></div>`;
  }
  $('#q', el).oninput = debounce((ev) => { q = ev.target.value; run(); }, 140);
  out.addEventListener('click', (ev) => { const b = ev.target.closest('[data-q]'); if (b) { q = b.dataset.q; $('#q', el).value = q; run(); } });
  run();
}
