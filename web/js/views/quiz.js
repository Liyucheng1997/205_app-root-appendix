// 小测：拆解猜词 / 看词选义 / 词根含义
import { $, esc, icon, speak, shuffle, sample, KIND } from '../ui.js';
import { store } from '../store.js';
import { loadCore } from '../data.js';
import { partsHTML } from '../render.js';

const N = 10;
const MODE_NAME = { build: '拆解猜词', mean: '看词选义', root: '词根含义', mix: '混合小测' };

export async function render(el, _p, query) {
  const c = await loadCore();
  const mode = MODE_NAME[query.mode] ? query.mode : 'mix';
  let ids; let label; let back = '#/review';
  if (query.m && c.byId.get(query.m)) { ids = new Set([query.m]); label = c.byId.get(query.m).title; back = '#/m/' + query.m; }
  else if (query.scope === 'learned' && store.learnedIds().length) { ids = new Set(store.learnedIds()); label = '已学的词根词缀'; }
  else if (query.scope === 'book') { ids = null; label = '生词本'; }
  else { ids = new Set(c.index.filter((m) => m.level === 1).map((m) => m.id)); label = '全部精讲'; }

  const bookSet = new Set(store.allWords().map((x) => x.w.toLowerCase()));
  const pool = c.words.filter((w) => w.zh && (ids ? w.m.some((id) => ids.has(id)) : bookSet.has(w.w.toLowerCase())));
  const buildable = pool.filter((w) => w.p && w.p.length >= 2 && w.p.filter((p) => p[2]).length >= 2);
  const morphs = ids ? c.index.filter((m) => ids.has(m.id) && (m.zh || m.en)) : [];
  const allMorphs = c.index.filter((m) => m.level === 1 && (m.zh || m.en));

  const makers = {
    mean() {
      const w = sample(pool, 1)[0]; if (!w) return null;
      const others = sample(pool.length >= 8 ? pool.filter((x) => x !== w && x.zh !== w.zh) : c.words.filter((x) => x.zh && x !== w), 3);
      return { kind: '看词选义', stem: `<h2 class="q-word">${esc(w.w)}</h2>`, say: w.w, opts: shuffle([w, ...others]).map((x) => ({ h: esc(x.zh), ok: x === w })), w };
    },
    build() {
      const w = sample(buildable, 1)[0]; if (!w) return null;
      const sib = pool.filter((x) => x !== w && x.m.some((id) => w.m.includes(id)));
      const others = sample(sib.length >= 3 ? sib : pool.filter((x) => x !== w), 3);
      const hidden = w.p.map((p) => [p[1] === 'base' ? p[0] : '?', p[1], p[2] || (p[1] === 'base' ? '' : '…')]);
      return { kind: '拆解猜词', stem: `<p class="q-tip">这些成分拼起来是哪个单词？</p>${partsHTML(c, hidden.map(([f, k, g]) => ({ f, k, g })), {})}`, opts: shuffle([w, ...others]).map((x) => ({ h: esc(x.w), ok: x === w })), w };
    },
    root() {
      const m = sample(morphs.length ? morphs : allMorphs, 1)[0]; if (!m) return null;
      const mean = (x) => x.zh || x.en;
      const others = sample(allMorphs.filter((x) => x.kind === m.kind && x.id !== m.id && mean(x) !== mean(m)), 3);
      return { kind: KIND[m.kind] + '含义', stem: `<h2 class="q-word">${esc(m.title)}</h2><p class="q-tip">这个${KIND[m.kind]}的含义是？</p>`, opts: shuffle([m, ...others]).map((x) => ({ h: esc(mean(x)), ok: x === m })), morph: m };
    },
  };
  const order = mode === 'mix' ? ['build', 'mean', 'root'] : [mode];
  const qs = [];
  const seen = new Set();
  for (let i = 0, guard = 0; qs.length < N && guard < 80; guard++) {
    let q = makers[order[i % order.length]]();
    // 同一个词根只问一次；重复了就换一种题型
    if (!q || (q.morph && seen.has('m' + q.morph.id))) q = mode === 'root' ? q : makers.mean() || makers.build();
    if (!q) break;
    const key = q.morph ? 'm' + q.morph.id : q.kind + q.w.w;
    if (seen.has(key) && (q.morph || guard < 60)) { if (q.morph && guard > 40) break; continue; }
    seen.add(key); qs.push(q); i++;
  }
  if (qs.length < 3) {
    el.innerHTML = `<div class="page"><a class="back" href="${back}">${icon('left', 15)}返回</a><div class="empty">${icon('info', 34, 1.4)}<p>这个范围里的单词太少，出不了题。先多学几个词根，或者换成「全部精讲」。</p><a class="btn btn-primary" href="#/quiz?scope=all&mode=${mode}">用全部精讲出题</a></div></div>`;
    return;
  }

  let i = 0; let score = 0; let answered = false; const wrong = [];
  el.innerHTML = `<div class="page session">
    <header class="sess-head"><a class="icon-btn" href="${back}" title="结束">${icon('x', 18)}</a>
      <div class="bar"><i id="sbar"></i></div><span class="muted tabular" id="scount"></span></header>
    <p class="eyebrow center">${esc(MODE_NAME[mode])} · ${esc(label)}</p>
    <div id="stage"></div></div>`;
  const stage = $('#stage', el);

  function show() {
    answered = false;
    const q = qs[i];
    $('#sbar', el).style.width = (i / qs.length) * 100 + '%';
    $('#scount', el).textContent = `${i + 1} / ${qs.length}`;
    stage.innerHTML = `<div class="qcard card">
        <span class="fc-box muted">${q.kind}</span>
        <div class="q-stem">${q.stem}</div>
        ${q.say ? `<button class="icon-btn fc-speak" data-sp>${icon('sound', 20)}</button>` : ''}
      </div>
      <div class="opts">${q.opts.map((o, k) => `<button class="opt card" data-k="${k}"><kbd>${k + 1}</kbd><span>${o.h}</span></button>`).join('')}</div>
      <div class="q-foot" id="qfoot"></div>`;
  }
  function answer(k) {
    if (answered) return;
    answered = true;
    const q = qs[i];
    const ok = !!q.opts[k].ok;
    if (ok) score++; else wrong.push(q);
    store.quizResult(ok);
    stage.querySelectorAll('.opt').forEach((b, n) => {
      b.disabled = true;
      if (q.opts[n].ok) b.classList.add('right');
      else if (n === k) b.classList.add('wrong');
    });
    const w = q.w;
    $('#qfoot', stage).innerHTML = `
      <div class="explain card">
        <p class="state ${ok ? 'ok' : 'bad'}"><i></i>${ok ? '答对了' : '答错了'}</p>
        ${w ? `<p><a href="#/w/${encodeURIComponent(w.w.toLowerCase())}"><b>${esc(w.w)}</b></a> ${esc(w.zh)}</p>${partsHTML(c, w.p)}`
          : `<p><a href="#/m/${q.morph.id}"><b>${esc(q.morph.title)}</b></a> ${esc(q.morph.meaning || '')}</p>`}
      </div>
      <button class="btn btn-primary btn-lg" data-next>${i + 1 < qs.length ? '下一题' : '看结果'} <kbd>回车</kbd></button>`;
  }
  function next() {
    if (!answered) return;
    i++;
    if (i < qs.length) return show();
    $('#sbar', el).style.width = '100%';
    const words = wrong.filter((q) => q.w).map((q) => q.w);
    stage.innerHTML = `<div class="finish card">
      <h2 class="big-num tabular">${score}<small> / ${qs.length}</small></h2>
      <p class="muted">${score === qs.length ? '全部答对。' : score >= qs.length * 0.7 ? '不错，把错的几个再看一眼。' : '这一组还不熟，回去把讲解再读一遍。'}</p>
      ${wrong.length ? `<div class="wrong-list">${wrong.map((q) => (q.w ? `<a href="#/w/${encodeURIComponent(q.w.w.toLowerCase())}"><b>${esc(q.w.w)}</b><span>${esc(q.w.zh)}</span></a>` : `<a href="#/m/${q.morph.id}"><b>${esc(q.morph.title)}</b><span>${esc(q.morph.meaning || '')}</span></a>`)).join('')}</div>` : ''}
      <div class="finish-act">
        <a class="btn btn-primary btn-lg" href="${location.hash.replace(/&t=\d+/, '')}&t=${Date.now()}">再来一组</a>
        ${words.length ? `<button class="btn btn-lg" id="addWrong">错词加入生词本</button>` : ''}
        <a class="btn btn-lg" href="${back}">返回</a>
      </div></div>`;
    const b = $('#addWrong', stage);
    if (b) b.onclick = () => { const n = store.addWords(words.map((w) => w.w), 'quiz'); b.textContent = n ? `已加入 ${n} 个` : '都已在生词本里'; b.disabled = true; };
  }
  stage.addEventListener('click', (ev) => {
    if (ev.target.closest('[data-sp]')) return speak(qs[i].say);
    const o = ev.target.closest('.opt');
    if (o) return answer(+o.dataset.k);
    if (ev.target.closest('[data-next]')) next();
  });
  const onKey = (ev) => {
    if (/^[1-4]$/.test(ev.key)) answer(+ev.key - 1);
    else if (ev.key === 'Enter' || ev.key === ' ') { ev.preventDefault(); next(); }
  };
  window.addEventListener('keydown', onKey);
  show();
  return () => window.removeEventListener('keydown', onKey);
}
