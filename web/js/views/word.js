// 单词页：书里的讲解 + APP 词典的拆解、词源树、词源说明、例句
import { $, esc, icon, toast, speak, KIND } from '../ui.js';
import { loadCore, loadMorph } from '../data.js';
import { partsHTML, entryHTML, wireActions, speakBtn, starBtn } from '../render.js';
import { dictWord, dictExtra, dictRoots, dictMeta, levelTags, KIND_NAME, KIND_FULL, tierOf, TIERS } from '../appdict.js';
import { pipsHTML } from '../render.js';

const wlink = (w) => `<a href="#/w/${encodeURIComponent(w.toLowerCase())}">${esc(w)}</a>`;

/** APP 的拆解 → 一排小块 */
export function appParts(roots, parts, small = false) {
  if (!parts || !parts.length) return '';
  return `<div class="parts${small ? ' parts-sm' : ''}">` + parts.map(([seg, k, ref], i) => {
    const r = k !== 'w' && roots ? roots.byId.get(ref) : null;
    const label = seg || (r ? r.f[0] : ref);
    const shown = k === 'w' ? label : k === 's' ? '-' + label.replace(/^-/, '') : label.replace(/-$/, '') + (seg ? '-' : '');
    const href = k === 'w' ? `#/w/${encodeURIComponent(String(ref).toLowerCase())}` : `#/a/${ref}`;
    const gloss = r ? shortMean(r.m) : '';
    return (i ? '<i class="plus">+</i>' : '') + `<a class="part part-${KIND_FULL[k]}" href="${href}">
      <b>${esc(shown)}</b>${gloss && !small ? `<small>${esc(gloss)}</small>` : ''}${small ? '' : `<em>${KIND_NAME[k]}</em>`}</a>`;
  }).join('') + '</div>';
}
export function shortMean(m) {
  if (!m) return '';
  const q = m.match(/[“"]([^”"]{1,14})[”"]/);
  if (q) return q[1];
  return m.replace(/^=\s*/, '').split(/[，。,;；]/)[0].slice(0, 16);
}

export async function render(el, [raw]) {
  const word = decodeURIComponent(raw);
  const key = word.toLowerCase();
  const c = await loadCore();
  const bw = c.wordMap.get(key);
  const [dw, roots, meta] = await Promise.all([dictWord(word), dictRoots(), dictMeta()]);
  const title = bw?.w || dw?.w || word;

  if (!bw && !dw) {
    el.innerHTML = `<div class="page"><a class="back" href="#/search">${icon('left', 15)}查词</a>
      <div class="empty">${icon('search', 34, 1.4)}<p>没有收录「${esc(word)}」</p><a class="btn btn-primary" href="#/search?q=${encodeURIComponent(word)}">搜一下相近的词</a></div></div>`;
    return;
  }
  const tags = dw ? levelTags(meta, dw.lv) : [];
  el.innerHTML = `
  <div class="page word">
    <a class="back" href="#/search?q=${encodeURIComponent(key)}">${icon('left', 15)}查词</a>
    <section class="hero card">
      <div class="word-head">
        <h1 class="hero-title">${esc(title)}</h1>
        ${speakBtn(title)}${starBtn(title)}
      </div>
      ${dw && (dw.uk || dw.us) ? `<p class="phon">${dw.uk ? `<span>英 /${esc(dw.uk)}/</span>` : ''}${dw.us ? `<span>美 /${esc(dw.us)}/</span>` : ''}</p>` : ''}
      ${dw?.d ? `<div class="defs">${dw.d.split('\n').map((l) => `<p>${esc(l)}</p>`).join('')}</div>` : bw?.zh ? `<div class="defs"><p>${esc(bw.zh)}</p></div>` : ''}
      ${dw ? `<div class="tags"><span class="tag tier" title="${TIERS[tierOf(dw.lv || 0)].desc}">${pipsHTML(tierOf(dw.lv || 0))}${TIERS[tierOf(dw.lv || 0)].name}</span>${tags.map((t) => `<span class="tag">${t}</span>`).join('')}</div>` : ''}
      ${dw?.f ? `<p class="forms-line muted">${esc(dw.f)}</p>` : ''}
    </section>

    ${dw?.p || bw?.p ? `<section class="card block">
      <h2 class="block-h">${icon('shuffle', 17)}拆解</h2>
      ${dw?.p ? appParts(roots, dw.p) : partsHTML(c, bw.p)}
      ${dw?.n ? `<p class="note">${esc(dw.n)}</p>` : ''}
      ${dw?.p && bw?.p ? `<details class="alt"><summary>李平武书中的拆法</summary>${partsHTML(c, bw.p)}</details>` : ''}
    </section>` : dw?.n ? `<section class="card block"><h2 class="block-h">${icon('shuffle', 17)}拆解</h2><p class="note">${esc(dw.n)}</p></section>` : ''}

    <div id="tree"></div>
    <div id="book"></div>
    <div id="extra"></div>
  </div>`;
  const page = $('.page', el);
  wireActions(page, { speak, toast });
  let alive = true;

  // ---- 词源树：向上追到词根，向下列出派生词
  if (dw && (dw.p || dw.c)) {
    (async () => {
      async function up(w, depth) {
        const d = w === dw.w ? dw : await dictWord(w);
        if (!d || !d.p || depth > 3) return '';
        const kids = await Promise.all(d.p.map(async ([seg, k, ref]) => {
          if (k === 'w') {
            const sub = await up(String(ref), depth + 1);
            const dd = await dictWord(String(ref));
            return `<li><span class="tn tn-w">${wlink(String(ref))}<small>${esc((dd?.d || '').split('\n')[0].slice(0, 28))}</small></span>${sub}</li>`;
          }
          const r = roots?.byId.get(ref);
          return `<li><a class="tn tn-${k}" href="#/a/${ref}"><b>${esc(r ? r.f.join(', ') : seg)}</b><small>${KIND_NAME[k]} · ${esc(r ? shortMean(r.m) : '')}</small></a></li>`;
        }));
        return `<ul>${kids.join('')}</ul>`;
      }
      const upHTML = dw.p ? await up(dw.w, 0) : '';
      if (!alive) return;
      $('#tree', el).innerHTML = `<section class="card block">
        <h2 class="block-h">${icon('tree', 17)}词源树</h2>
        <div class="etree"><ul><li><span class="tn tn-self"><b>${esc(dw.w)}</b></span>${upHTML}</li></ul></div>
        ${dw.b ? `<p class="muted">原形词：${dw.b.split(',').map((x) => wlink(x.trim())).join('、')}</p>` : ''}
        ${dw.c ? `<div class="kids"><p class="kids-h">派生词 <span class="tabular muted">${dw.c.length}</span></p><div class="chips wrap">${dw.c.map((x) => `<a class="chip" href="#/w/${encodeURIComponent(x.toLowerCase())}">${esc(x)}</a>`).join('')}</div></div>` : ''}
      </section>`;
    })();
  }

  // ---- 书里的讲解
  if (bw) {
    (async () => {
      let html = '';
      for (const id of bw.m.slice(0, 6)) {
        const m = await loadMorph(id);
        if (!m) continue;
        let inner = '';
        if (m.level === 1) {
          for (const b of m.blocks) {
            if (b.k !== 'entry') continue;
            if (b.e.w.toLowerCase() === key) inner += entryHTML(c, b.e, null);
            else if ((b.e.der || []).some((d) => d.w.toLowerCase() === key)) {
              const d = b.e.der.find((x) => x.w.toLowerCase() === key);
              inner += `<div class="card entry"><p class="muted">${wlink(b.e.w)} 的派生词</p>${partsHTML(c, d.parts)}<div class="def">${d.d || esc(d.zh || '')}</div></div>`;
            }
          }
        } else {
          const w = m.words.find((x) => x.w.toLowerCase() === key);
          if (w) inner += `<div class="card entry">${partsHTML(c, w.parts)}<div class="def">${w.pos ? `<i class="pos">${esc(w.pos)}</i> ` : ''}${w.d || ''}${w.note ? ` <span class="muted">［${w.note}］</span>` : ''}</div></div>`;
        }
        html += `<a class="from card" href="#/m/${m.id}?w=${encodeURIComponent(key)}">
          <span class="res-kind">${KIND[m.kind]}</span><b>${esc(m.title)}</b><span class="res-d">${esc(m.meaning || '')}</span>
          <span class="muted">在书中查看</span>${icon('right', 15)}</a>${inner}`;
      }
      if (alive && html) $('#book', el).innerHTML = `<h2 class="res-h">书中讲解</h2><div class="flow">${html}</div>`;
    })();
  }

  // ---- 词源说明、英英、例句
  if (dw) {
    dictExtra(dw.w).then((x) => {
      if (!alive || !x) return;
      const para = (s) => s.split(/\n+/).map((l) => `<p>${esc(l)}</p>`).join('');
      const sec = (h, body, open) => `<details class="card block fold"${open ? ' open' : ''}><summary>${h}</summary><div class="fold-body">${body}</div></details>`;
      let html = '';
      if (x.st) {
        html += `<section class="card block"><h2 class="block-h">${icon('pen', 17)}例句</h2>${x.st.map(([e, zh, s, l]) => {
          const en = s >= 0 && l > 0 ? `${esc(e.slice(0, s))}<mark>${esc(e.slice(s, s + l))}</mark>${esc(e.slice(s + l))}` : esc(e);
          return `<p class="ex"><span>${en}</span><span class="ex-zh">${esc(zh)}</span></p>`;
        }).join('')}</section>`;
      }
      if (x.tg) html += sec('词源说明', para(x.tg), true);
      if (x.ql) html += sec('词源故事', para(x.ql), false);
      if (x.mx) html += sec('词源短文', para(x.mx), false);
      if (x.on) html += sec('词源词典', para(x.on), false);
      if (x.en) html += sec('英英释义', para(x.en), false);
      $('#extra', el).innerHTML = html;
    });
  }
  return () => { alive = false; };
}
