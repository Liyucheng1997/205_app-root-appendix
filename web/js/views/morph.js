// 词根 / 前缀 / 后缀 详情页
import { $, $$, esc, icon, toast, speak, KIND, originName, text } from '../ui.js';
import { store } from '../store.js';
import { loadCore, loadMorph } from '../data.js';
import { partsHTML, entryHTML, wireActions, tableHTML, speakBtn, starBtn } from '../render.js';
import { replaceQuery } from '../app.js';
import { book2app, dictRoots, rootWords, dictMeta } from '../appdict.js';
import { wordListHTML, levelChips } from './approot.js';
import { loadTiers } from '../appdict.js';
import { setTiers, tierMark } from '../render.js';
import { loadArt, artOf, artHTML } from '../art.js';
import { mindmap } from '../mindmap.js';
import { bookTree } from '../mapdata.js';

const CIRC = '①②③④⑤⑥⑦⑧⑨⑩⑪⑫⑬⑭⑮⑯⑰⑱⑲⑳';
const LIST = { root: '/roots', prefix: '/prefixes', suffix: '/suffixes' };

export async function render(el, [id], query) {
  const c = await loadCore();
  const m = await loadMorph(id);
  if (!m) { el.innerHTML = `<div class="page"><div class="empty"><p>没有找到这个条目</p></div></div>`; return; }
  store.setLast(id);
  const same = c.index.filter((x) => x.kind === m.kind && x.level === m.level);
  const pos = same.findIndex((x) => x.id === id);
  const prev = same[pos - 1]; const next = same[pos + 1];
  const entries = m.level === 1 ? m.blocks.filter((b) => b.k === 'entry').map((b) => b.e) : [];
  const allWords = m.level === 1 ? entries.flatMap((e) => [e.w, ...(e.der || []).map((d) => d.w)]) : m.words.map((w) => w.w);
  const mainWords = m.level === 1 ? entries.map((e) => e.w) : allWords;
  const exN = (m.exercise || []).length;
  const b2a = await book2app();
  const appIds = (b2a && b2a[id]) || [];
  const [tiers, lib] = await Promise.all([loadTiers(), loadArt()]);
  setTiers(tiers);
  const art = artOf(lib, m);
  let mmOff = null;
  let tab = query.tab || 'learn';
  if (tab === 'ex' && !exN) tab = 'learn';
  if (tab === 'more' && !appIds.length) tab = 'learn';

  el.innerHTML = `
  <div class="page morph">
    <a class="back" href="#${LIST[m.kind]}${m.level === 2 ? '?lv=2' : ''}">${icon('left', 15)}${KIND[m.kind]}${m.level === 1 ? '精讲' : '简介'}</a>
    <section class="hero card${art ? ' with-art' : ''}">
      ${art ? `<figure class="hero-art">${artHTML(art)}<figcaption>${esc(art.own ? art.alt : '')}</figcaption></figure>` : ''}
      <div class="hero-meta">
        <span>${KIND[m.kind]}${m.level === 1 ? ` · 第 ${m.no} 个` : ''}</span>
        ${m.origin ? `<span>${esc(originName(m.origin))}${m.etymon ? ` <i>${esc(m.etymon.replace(/^[A-Za-z]+\s*/, ''))}</i>` : ''}</span>` : ''}
        ${m.pos ? `<span>${esc(m.pos)}</span>` : ''}
        <span class="tabular">${allWords.length} 个单词</span>
      </div>
      <h1 class="hero-title">${esc(m.title)}</h1>
      <p class="hero-mean">${m.en ? `<span class="en">${esc(m.en)}</span>` : ''}${m.zh ? `<span>${esc(m.zh)}</span>` : ''}${!m.en && !m.zh ? esc(m.meaning || '') : ''}</p>
      <div class="hero-forms">${(m.forms || []).map((f) => `<span class="form">${esc(f)}</span>`).join('')}</div>
      <div class="hero-act">
        <button class="btn btn-primary" id="learnedBtn"></button>
        <button class="btn" id="addAll">${icon('plus', 15)}全部加入复习</button>
        ${mainWords.length >= 4 ? `<a class="btn" href="#/quiz?m=${id}">${icon('bolt', 15)}小测</a>` : ''}
        <button class="btn" id="selfBtn">${icon('eyeoff', 15)}<span>先猜后看</span></button>
      </div>
    </section>

    ${m.level === 1 ? `<div class="seg" id="tabs">
      <button data-tab="learn">讲解</button>
      <button data-tab="map">导图</button>
      ${exN ? `<button data-tab="ex">练习 <span class="tabular">${exN}</span></button>` : ''}
      <button data-tab="words">单词表</button>
      ${appIds.length ? `<button data-tab="more">更多同根词</button>` : ''}
    </div>` : ''}
    <div id="body"></div>

    <nav class="pager">
      ${prev ? `<a class="pager-a card" href="#/m/${prev.id}">${icon('left', 16)}<span><small>上一个</small><b>${esc(prev.title)}</b></span></a>` : '<span></span>'}
      ${next ? `<a class="pager-a card next" href="#/m/${next.id}"><span><small>下一个</small><b>${esc(next.title)}</b></span>${icon('right', 16)}</a>` : '<span></span>'}
    </nav>
  </div>`;

  const body = $('#body', el);
  const page = $('.page', el);
  wireActions(page, { speak, toast });

  const paintLearned = () => {
    const on = store.isLearned(id);
    const b = $('#learnedBtn', el);
    b.innerHTML = on ? `${icon('check', 15)}已学完` : '标记为已学';
    b.classList.toggle('btn-primary', !on);
    b.classList.toggle('btn-done', on);
  };
  paintLearned();
  $('#learnedBtn', el).onclick = () => {
    const on = store.toggleLearned(id);
    paintLearned();
    if (on) {
      const n = store.addWords(mainWords, id);
      toast(n ? `已标记为已学，${n} 个单词进入复习` : '已标记为已学', 'success');
      refreshStars();
    }
  };
  $('#addAll', el).onclick = () => {
    const n = store.addWords(allWords, id);
    toast(n ? `${n} 个单词已加入复习` : '这些单词都已在复习里了', n ? 'success' : '');
    refreshStars();
  };
  const refreshStars = () => { for (const b of $$('[data-star]', el)) b.classList.toggle('on', store.hasWord(b.dataset.star)); };
  $('#selfBtn', el).onclick = (ev) => {
    const on = page.classList.toggle('selftest');
    ev.currentTarget.classList.toggle('active', on);
    $('span', ev.currentTarget).textContent = on ? '显示全部' : '先猜后看';
    for (const h of $$('.hideable.shown', el)) h.classList.remove('shown');
    if (on) toast('释义已遮住，点一下就显示');
  };

  function show(t) {
    tab = t;
    for (const b of $$('#tabs button', el)) b.classList.toggle('active', b.dataset.tab === t);
    replaceQuery('/m/' + id, { tab: t === 'learn' ? '' : t });
    if (mmOff) { mmOff(); mmOff = null; }
    if (t === 'map') { drawMap(body); return; }
    if (t === 'more') { moreWords(body); return; }
    if (m.level === 2) { body.innerHTML = `<div id="mapBox"></div>` + briefHTML(c, m) + (appIds.length ? `<h2 class="res-h">词典里的更多同根词</h2><div id="moreBox"></div>` : ''); if (appIds.length) moreWords($('#moreBox', body)); drawMap($('#mapBox', body)); return; }
    else if (t === 'ex') { body.innerHTML = exerciseHTML(m); wireExercise(body, m); }
    else if (t === 'words') body.innerHTML = wordTableHTML(c, m, entries);
    else body.innerHTML = learnHTML(c, m);
  }
  async function drawMap(box) {
    box.innerHTML = `<section class="card mm-card"><div class="empty"><div class="spinner"></div></div></section>`;
    const { tree } = await bookTree(c, m);
    if (!box.isConnected) return;
    box.innerHTML = `<section class="card mm-card"><div class="mm-host"></div>
      <p class="mm-hint muted">拖动画布移动，Ctrl + 滚轮缩放；点单词看详情，点分支上的圆点展开或收起。颜色和信号格表示难度。</p></section>`;
    mmOff = mindmap($('.mm-host', box), tree);
  }
  async function moreWords(box) {
    box.innerHTML = `<div class="empty"><div class="spinner"></div></div>`;
    const [roots, meta, lists] = await Promise.all([dictRoots(), dictMeta(), Promise.all(appIds.map(rootWords))]);
    const have = new Set(allWords.map((w) => w.toLowerCase()));
    const seen = new Set();
    const words = lists.flat().filter((w) => { const k = w[0].toLowerCase(); if (have.has(k) || seen.has(k)) return false; seen.add(k); return true; })
      .sort((a, b) => (!!b[1] - !!a[1]) || a[0].localeCompare(b[0]));
    let bit = 0;
    const paint = () => {
      box.innerHTML = `<p class="prose muted">来自原 APP 词典：${appIds.map((x) => { const r = roots.byId.get(x); return r ? `<a href="#/a/${x}">${esc(r.f.join(', '))}</a>` : ''; }).join('、')}，去掉了书里已经讲过的单词。</p>
        ${levelChips(meta, words, bit)}<section class="card words-card">${wordListHTML(meta, words, bit)}</section>`;
    };
    paint();
    box.onclick = (ev) => { const b = ev.target.closest('#lvchips [data-bit]'); if (b) { bit = +b.dataset.bit; paint(); } };
  }
  for (const b of $$('#tabs button', el)) b.onclick = () => show(b.dataset.tab);
  show(tab);

  // 从查词页跳过来时定位到那个单词
  if (query.w) {
    const t = document.getElementById('w-' + query.w.toLowerCase()) || document.getElementById('w-' + query.w.toLowerCase() + '-1');
    if (t) requestAnimationFrame(() => { t.scrollIntoView({ block: 'center' }); t.classList.add('flash'); });
  }
  return () => { if (mmOff) mmOff(); };
}

function learnHTML(c, m) {
  return `<div class="flow">` + m.blocks.map((b) => {
    if (b.k === 'entry') return entryHTML(c, b.e, m);
    if (b.k === 'table') return tableHTML(b.rows);
    return `<p class="prose">${b.h}</p>`;
  }).join('') + `</div>`;
}

function briefHTML(c, m) {
  return `<section class="card words-card">
    ${m.words.map((w) => `
      <div class="wrow" id="w-${esc(w.w.toLowerCase())}">
        <a class="wrow-w" href="#/w/${encodeURIComponent(w.w.toLowerCase())}">${tierMark(w.w)}${esc(w.w)}</a>
        <div class="wrow-mid">
          ${partsHTML(c, w.parts, { gloss: false, self: m.id, small: true })}
          <span class="hideable">${w.pos ? `<i class="pos">${esc(w.pos)}</i> ` : ''}${w.d || ''}${w.note ? ` <span class="muted">［${w.note}］</span>` : ''}</span>
        </div>
        <span class="wrow-act">${speakBtn(w.w)}${starBtn(w.w, m.id)}</span>
      </div>`).join('')}
    ${(m.notes || []).map((n) => `<p class="prose">${n}</p>`).join('')}
  </section>`;
}

function wordTableHTML(c, m, entries) {
  const rows = entries.flatMap((e) => [{ ...e, main: true }, ...(e.der || [])]);
  return `<section class="card words-card">
    ${rows.map((w) => `
      <div class="wrow${w.main ? ' main' : ' sub'}">
        <a class="wrow-w" href="#/w/${encodeURIComponent(w.w.toLowerCase())}">${tierMark(w.w)}${esc(w.w)}</a>
        <div class="wrow-mid">
          ${partsHTML(c, w.parts, { gloss: false, self: m.id, small: true })}
          <span class="hideable">${w.pos ? `<i class="pos">${esc(w.pos)}</i> ` : ''}${esc(w.zh || '')}</span>
        </div>
        <span class="wrow-act">${speakBtn(w.w)}${starBtn(w.w, m.id)}</span>
      </div>`).join('')}
  </section>`;
}

// ---------------------------------------------------------------- 练习
/** 把参考答案按 ①②③ 对到每道小题上；对不上就返回 null，整段显示 */
function alignAnswers(sec) {
  const lines = (sec.answer || []).filter((x) => typeof x === 'string');
  if (!lines.length) return null;
  const tokens = [];
  for (const ln of lines) {
    const parts = ln.split(new RegExp(`(?=[${CIRC}])`));
    for (const p of parts) {
      const t = text(p).trim();
      if (!t) continue;
      if (CIRC.includes(t[0])) tokens.push({ n: t[0], h: p.replace(new RegExp(`^\\s*[${CIRC}]\\s*`), '') });
      else if (tokens.length && !/^[A-H]\s*[．.]\s*$/.test(t)) tokens[tokens.length - 1].h += '<br>' + p;
    }
  }
  const qs = sec.items.filter((it) => it.k === 'q');
  if (!qs.length || !tokens.length) return null;
  const map = new Map();
  let ti = 0; let hit = 0;
  for (const q of qs) {
    const n = text(q.h).trim()[0];
    for (let k = ti; k < Math.min(tokens.length, ti + 3); k++) {
      if (tokens[k].n === n) { map.set(q, tokens[k].h); ti = k + 1; hit++; break; }
    }
  }
  return hit >= qs.length * 0.7 ? map : null;
}

function exerciseHTML(m) {
  return `<div class="flow">` + m.exercise.map((sec, si) => {
    const amap = sec.match ? null : alignAnswers(sec);
    const matchByLabel = new Map((sec.match || []).map((g, gi) => [g.label, gi]));
    let html = ''; let gi = 0; let skipping = false;
    const usedGroups = new Set();
    for (const it of sec.items) {
      if (sec.match) {
        // 配对题：原文的表格/题目行由交互组件代替
        if (it.k === 'sub') {
          skipping = false;
          html += `<p class="ex-sub">${it.h}</p>`;
          if (matchByLabel.has(it.h) && !usedGroups.has(matchByLabel.get(it.h))) {
            const g = matchByLabel.get(it.h); usedGroups.add(g);
            html += matchHTML(sec.match[g], si, g); skipping = true;
          }
          continue;
        }
        if (it.k === 'table' || it.k === 'q') {
          if (skipping) continue;
          const g = sec.match.findIndex((_, i) => !usedGroups.has(i));
          if (g >= 0) { usedGroups.add(g); html += matchHTML(sec.match[g], si, g); skipping = true; continue; }
        }
      }
      if (it.k === 'table') html += tableHTML(it.rows);
      else if (it.k === 'sub') html += `<p class="ex-sub">${it.h}</p>`;
      else if (it.k === 'hint') html += `<p class="ex-hint">${it.h}</p>`;
      else if (it.k === 'q') {
        const a = amap && amap.get(it);
        html += `<div class="ex-q"><div class="ex-q-h">${it.h}</div>${a ? `<button class="reveal" data-reveal>答案</button><div class="ex-a" hidden>${a}</div>` : ''}</div>`;
      } else html += `<p class="ex-p">${it.h}</p>`;
      gi++;
    }
    const whole = sec.answer && !sec.match && !amap;
    const matchNoKey = sec.match && sec.match.some((g) => !g.key);
    return `<section class="card exsec">
      <header class="exsec-head"><span class="exsec-no tabular">${sec.no}</span><h3>${esc(sec.type || '练习')}</h3>
        ${!sec.answer ? `<span class="muted">开放题，无标准答案</span>` : ''}</header>
      ${html}
      ${whole || matchNoKey ? `<details class="ans"><summary>参考答案</summary>${sec.answer.map((a) => (typeof a === 'string' ? `<p>${a}</p>` : tableHTML(a.rows))).join('')}</details>` : ''}
    </section>`;
  }).join('') + `</div>`;
}

function matchHTML(g, si, gi) {
  if (!g.key) {
    return tableHTML(g.left.map((l, i) => [`${l.n} ${l.h}`, `${g.right[i].n}． ${g.right[i].h}`]));
  }
  return `<div class="match" data-si="${si}" data-gi="${gi}">
    <div class="match-col">${g.left.map((l) => `<button class="mi ml" data-n="${l.n}"><span class="mi-n">${l.n}</span><span>${l.h}</span></button>`).join('')}</div>
    <div class="match-col">${g.right.map((r) => `<button class="mi mr" data-n="${r.n}"><span class="mi-n">${r.n}</span><span>${r.h}</span></button>`).join('')}</div>
    <div class="match-foot"><span class="match-state muted">先点左边的单词，再点右边的释义</span><button class="btn btn-sm" data-reset>重来</button></div>
  </div>`;
}

function wireExercise(body, m) {
  body.addEventListener('click', (ev) => {
    const rv = ev.target.closest('[data-reveal]');
    if (rv) { const a = rv.nextElementSibling; a.hidden = !a.hidden; rv.textContent = a.hidden ? '答案' : '收起'; return; }
    const box = ev.target.closest('.match');
    if (!box) return;
    const g = m.exercise[+box.dataset.si].match[+box.dataset.gi];
    const state = $('.match-state', box);
    if (ev.target.closest('[data-reset]')) {
      for (const b of $$('.mi', box)) { b.className = b.classList.contains('ml') ? 'mi ml' : 'mi mr'; b.disabled = false; }
      box.dataset.miss = 0; state.textContent = '先点左边的单词，再点右边的释义'; state.className = 'match-state muted';
      return;
    }
    const b = ev.target.closest('.mi');
    if (!b || b.disabled) return;
    if (b.classList.contains('ml')) {
      for (const x of $$('.ml.sel', box)) x.classList.remove('sel');
      b.classList.add('sel');
      return;
    }
    const left = $('.ml.sel', box);
    if (!left) { state.textContent = '先点左边的单词'; return; }
    if (g.key[left.dataset.n] === b.dataset.n) {
      for (const x of [left, b]) { x.classList.remove('sel'); x.classList.add('ok'); x.disabled = true; }
      const rest = $$('.ml:not(.ok)', box).length;
      if (!rest) {
        const miss = +(box.dataset.miss || 0);
        state.textContent = miss ? `全部配对完成，错了 ${miss} 次` : '全部答对';
        state.className = 'match-state ' + (miss ? '' : 'good');
        store.tick(g.left.length);
      } else state.textContent = `还剩 ${rest} 组`;
    } else {
      box.dataset.miss = +(box.dataset.miss || 0) + 1;
      for (const x of [left, b]) { x.classList.add('bad'); setTimeout(() => x.classList.remove('bad'), 420); }
      state.textContent = '不对，再想想';
    }
  });
}
