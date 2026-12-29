// 思维导图：中心是词根 / 词缀，向两侧展开衍生词和相关词素。
// 单词按难度上色（色点 + 信号格双重编码，文字始终用正文色）。可拖动、缩放、折叠分支。
import { esc } from './ui.js';
import { TIERS } from './appdict.js';

const H = 30; const GAP_Y = 7; const GAP_X = 44; const PAD = 12;
let ctx = null;
function measure(text, bold) {
  ctx ||= document.createElement('canvas').getContext('2d');
  ctx.font = `${bold ? 600 : 400} ${bold ? 14 : 12}px -apple-system, "Segoe UI", "PingFang SC", "Microsoft YaHei", sans-serif`;
  return ctx.measureText(text).width;
}
const clip = (s, n) => { s = String(s || '').replace(/\s+/g, ' ').trim(); return s.length > n ? s.slice(0, n - 1) + '…' : s; };

/**
 * tree: { label, sub, art(svg 内部字符串), children:[node] }
 * node: { label, sub, kind:'branch'|'word'|'morph', tier(1-4), href, tip, side:'L'|'R', collapsed, children }
 */
export function mindmap(host, tree, { onNavigate } = {}) {
  let uid = 0;
  const prep = (n, depth, parent) => {
    n._id = ++uid; n._d = depth; n._p = parent;
    n.sub = clip(n.sub, n.kind === 'word' ? 12 : 16);
    n._lw = measure(n.label, true);
    n._sw = n.sub ? measure(n.sub, false) : 0;
    n._w = Math.ceil(PAD + (n.kind === 'word' ? 20 : 0) + n._lw + (n.sub ? 8 + n._sw : 0) + PAD + (n.children?.length ? 8 : 0));
    (n.children || []).forEach((ch) => prep(ch, depth + 1, n));
  };
  tree.children.forEach((ch) => prep(ch, 1, null));
  const cw = Math.max(150, Math.ceil(measure(tree.label, true) * 1.5) + (tree.art ? 78 : 28), Math.ceil(measure(clip(tree.sub, 22), false)) + (tree.art ? 78 : 28));
  const center = { w: Math.min(cw, 300), h: tree.art ? 76 : 56 };

  // 没指定左右的分支：往叶子少的一侧放，让两边高度接近
  const leaves = (n) => (!n.children?.length || n.collapsed ? 1 : n.children.reduce((a, ch) => a + leaves(ch), 0));
  // 窄屏（手机）：所有分支都放右边，像大纲一样从左往右展开
  const narrow = (host.clientWidth || 800) < 560;
  if (narrow) for (const ch of tree.children) ch.side = 'R';
  const load = { L: 0, R: 0 };
  for (const ch of tree.children) if (ch.side) load[ch.side] += leaves(ch);
  for (const ch of tree.children) if (!ch.side) { ch.side = load.R <= load.L ? 'R' : 'L'; load[ch.side] += leaves(ch); }

  const state = { scale: 1, x: 0, y: 0, filter: 0 };
  host.classList.add('mm');
  const counts = [0, 0, 0, 0, 0];
  (function walk(list) { for (const n of list) { if (n.kind === 'word' && n.tier) counts[n.tier]++; walk(n.children || []); } })(tree.children);
  host.innerHTML = `
    <div class="mm-bar">
      <div class="mm-legend">${counts.slice(1).some(Boolean) ? [1, 2, 3, 4].filter((t) => counts[t]).map((t) => `<button class="mm-lg" data-tier="${t}" title="${esc(TIERS[t].desc)}">${pipsHTML(t)}<span>${TIERS[t].name}</span><b class="tabular">${counts[t]}</b></button>`).join('') : ''}</div>
      <div class="mm-tools">
        <button class="icon-btn" data-z="-1" title="缩小">−</button><button class="icon-btn" data-z="1" title="放大">+</button>
        <button class="btn btn-sm" data-z="0">全图</button><button class="btn btn-sm" data-fold>全部展开</button>
      </div>
    </div>
    <div class="mm-stage"><svg class="mm-svg"><g class="mm-root"></g></svg><div class="mm-tip" hidden></div></div>`;
  const stage = host.querySelector('.mm-stage');
  const svg = host.querySelector('.mm-svg');
  const g = host.querySelector('.mm-root');
  const tip = host.querySelector('.mm-tip');
  let box = { x0: 0, y0: 0, x1: 0, y1: 0 };
  const byId = new Map();

  function layout() {
    byId.clear();
    box = { x0: -center.w / 2, x1: center.w / 2, y0: -center.h / 2, y1: center.h / 2 };
    for (const side of ['R', 'L']) {
      const tops = tree.children.filter((n) => n.side === side);
      if (!tops.length) continue;
      const colW = [];
      (function widths(list) { for (const n of list) { colW[n._d] = Math.max(colW[n._d] || 0, n._w); if (n.children?.length && !n.collapsed) widths(n.children); } })(tops);
      const colX = [];
      let x = center.w / 2 + GAP_X;
      for (let d = 1; d < colW.length; d++) { colX[d] = x; x += colW[d] + GAP_X; }
      let cursor = 0;
      (function place(list) {
        for (const n of list) {
          byId.set(n._id, n);
          if (n.children?.length && !n.collapsed) { place(n.children); n._y = (n.children[0]._y + n.children[n.children.length - 1]._y) / 2; }
          else { n._y = cursor; cursor += H + GAP_Y; }
          n._x = side === 'R' ? colX[n._d] : -colX[n._d] - n._w;
          if (n._d === 1) cursor += 6;
        }
      })(tops);
      const mid = (tops[0]._y + tops[tops.length - 1]._y) / 2;
      (function shift(list) { for (const n of list) { n._y -= mid; box.y0 = Math.min(box.y0, n._y - H / 2); box.y1 = Math.max(box.y1, n._y + H / 2); box.x0 = Math.min(box.x0, n._x); box.x1 = Math.max(box.x1, n._x + n._w); if (n.children?.length && !n.collapsed) shift(n.children); } })(tops);
    }
  }

  function pipsHTML(t) {
    return `<svg class="pips t${t}" width="12" height="12" viewBox="0 0 12 12" aria-hidden="true">${[0, 1, 2].map((i) => `<rect class="${t <= 3 && i < t ? 'on' : ''}" x="${i * 4.5}" y="${8 - i * 3.5}" width="3" height="${4 + i * 3.5}" rx="1"/>`).join('')}</svg>`;
  }
  function pips(t, x, y) {
    return [0, 1, 2].map((i) => `<rect class="mm-pip${t <= 3 && i < t ? ' on' : ''}" x="${x + i * 4.5}" y="${y + 2 - i * 3.5}" width="3" height="${4 + i * 3.5}" rx="1"/>`).join('');
  }

  function draw() {
    layout();
    let links = ''; let nodes = '';
    const link = (x1, y1, x2, y2, cls) => { const dx = (x2 - x1) * 0.5; links += `<path class="mm-link ${cls}" d="M${x1} ${y1}C${x1 + dx} ${y1} ${x2 - dx} ${y2} ${x2} ${y2}"/>`; };
    (function walk(list, parent) {
      for (const n of list) {
        const right = n.side === 'R' || (n._p && rootSide(n) === 'R');
        const inX = right ? n._x : n._x + n._w;
        const outX = right ? n._x + n._w : n._x;
        if (parent) link(right ? parent._x + parent._w : parent._x, parent._y, inX, n._y, n.kind === 'word' ? 't' + (n.tier || 0) : '');
        else link(right ? center.w / 2 : -center.w / 2, 0, inX, n._y, '');
        const dim = state.filter && !(n.kind === 'word' && n.tier === state.filter) && n.kind !== 'branch';
        const tx = n._x + PAD + (n.kind === 'word' ? 20 : 0);
        nodes += `<g class="mm-node mm-${n.kind || 'branch'}${n.kind === 'word' ? ' t' + (n.tier || 0) : ''}${dim ? ' dim' : ''}${n.href ? ' link' : ''}" data-id="${n._id}" transform="translate(0 ${n._y - H / 2})" tabindex="0" role="${n.href ? 'link' : 'button'}" aria-label="${esc(n.label + (n.sub ? '，' + n.sub : '') + (n.kind === 'word' && n.tier ? '，' + TIERS[n.tier].name : ''))}">
          <rect x="${n._x}" width="${n._w}" height="${H}" rx="${H / 2}"/>
          ${n.kind === 'word' && n.tier ? pips(n.tier, n._x + PAD, H / 2 + 2) : ''}
          <text class="mm-l" x="${tx}" y="${H / 2 + 5}">${esc(n.label)}</text>
          ${n.sub ? `<text class="mm-s" x="${tx + n._lw + 8}" y="${H / 2 + 4.5}">${esc(n.sub)}</text>` : ''}
          ${n.children?.length ? `<g class="mm-toggle" data-toggle="${n._id}"><circle cx="${outX}" cy="${H / 2}" r="9"/><text x="${outX}" y="${H / 2 + 4}">${n.collapsed ? n.children.length : '−'}</text></g>` : ''}
        </g>`;
        if (n.children?.length && !n.collapsed) walk(n.children, n);
      }
    })(tree.children, null);
    const artX = -center.w / 2 + 10;
    nodes += `<g class="mm-center"><rect x="${-center.w / 2}" y="${-center.h / 2}" width="${center.w}" height="${center.h}" rx="20"/>
      ${tree.art ? `<svg class="artg" x="${artX}" y="${-28}" width="56" height="56" viewBox="0 0 120 120">${tree.art}</svg>` : ''}
      <text class="mm-ct" x="${tree.art ? artX + 64 : 0}" y="${tree.sub ? -3 : 6}" ${tree.art ? '' : 'text-anchor="middle"'}>${esc(clip(tree.label, 18))}</text>
      ${tree.sub ? `<text class="mm-cs" x="${tree.art ? artX + 64 : 0}" y="17" ${tree.art ? '' : 'text-anchor="middle"'}>${esc(clip(tree.sub, 16))}</text>` : ''}</g>`;
    g.innerHTML = links + nodes;
    for (const b of host.querySelectorAll('.mm-lg')) b.classList.toggle('active', +b.dataset.tier === state.filter);
  }
  const rootSide = (n) => { while (n._p) n = n._p; return n.side; };

  function apply() { g.setAttribute('transform', `translate(${state.x} ${state.y}) scale(${state.scale})`); }
  /** overview=true: 整张图缩进画布；否则保证字看得清，放不下的部分靠拖动 */
  function fit(overview) {
    const W = stage.clientWidth || 800;
    const cwid = box.x1 - box.x0 + 48; const chei = box.y1 - box.y0 + 48;
    const maxH = Math.round(window.innerHeight * 0.74);
    state.scale = overview ? Math.max(0.35, Math.min(1, W / cwid, maxH / chei)) : Math.max(0.78, Math.min(1, W / cwid));
    const Hh = Math.max(320, Math.min(chei * state.scale, maxH));
    stage.style.height = Hh + 'px';
    const fitsW = cwid * state.scale <= W + 1;
    // 放得下就整体居中；放不下就把中心节点放在画布中间
    state.x = fitsW ? W / 2 - ((box.x0 + box.x1) / 2) * state.scale : narrow ? (center.w / 2) * state.scale + 10 : W / 2;
    state.y = chei * state.scale > Hh + 1 ? Hh / 2 : Hh / 2 - ((box.y0 + box.y1) / 2) * state.scale;
    apply();
  }
  function zoom(f, px, py) {
    const s = Math.max(0.35, Math.min(2, state.scale * f));
    const k = s / state.scale;
    state.x = px - (px - state.x) * k; state.y = py - (py - state.y) * k; state.scale = s;
    apply();
  }

  // ---- 交互
  let drag = null; let moved = 0;
  stage.addEventListener('pointerdown', (ev) => {
    if (ev.button !== 0) return;
    drag = { x: ev.clientX, y: ev.clientY, ox: state.x, oy: state.y }; moved = 0;
    stage.setPointerCapture(ev.pointerId);
  });
  stage.addEventListener('pointermove', (ev) => {
    if (drag) {
      const dx = ev.clientX - drag.x; const dy = ev.clientY - drag.y;
      moved = Math.max(moved, Math.abs(dx) + Math.abs(dy));
      if (moved > 4) { state.x = drag.ox + dx; state.y = drag.oy + dy; stage.classList.add('dragging'); tip.hidden = true; apply(); }
      return;
    }
    const el = document.elementFromPoint(ev.clientX, ev.clientY)?.closest?.('.mm-node');
    const n = el && byId.get(+el.dataset.id);
    if (!n || (!n.tip && !(n.kind === 'word' && n.tier))) { tip.hidden = true; return; }
    tip.innerHTML = `<b>${esc(n.label)}</b>${n.kind === 'word' && n.tier ? `<span class="mm-tip-t">${pipsHTML(n.tier)}${TIERS[n.tier].name} · ${esc(TIERS[n.tier].desc)}</span>` : ''}${n.tip ? `<span>${esc(n.tip)}</span>` : ''}`;
    tip.hidden = false;
    const r = stage.getBoundingClientRect();
    const tx = Math.min(ev.clientX - r.left + 14, r.width - tip.offsetWidth - 8);
    const ty = ev.clientY - r.top + 16 + tip.offsetHeight > r.height ? ev.clientY - r.top - tip.offsetHeight - 10 : ev.clientY - r.top + 16;
    tip.style.transform = `translate(${Math.max(8, tx)}px, ${Math.max(8, ty)}px)`;
  });
  const act = (target) => {
    const tg = target.closest('[data-toggle]');
    const el = target.closest('.mm-node');
    const n = el && byId.get(+el.dataset.id);
    if (!n) return;
    if (tg || !n.href) { if (n.children?.length) { n.collapsed = !n.collapsed; draw(); apply(); } return; }
    if (onNavigate) onNavigate(n.href); else location.hash = n.href;
  };
  stage.addEventListener('pointerup', (ev) => {
    const wasDrag = moved > 4;
    drag = null; stage.classList.remove('dragging');
    // 指针被 stage 捕获，所以点到哪个节点要自己按坐标找
    if (!wasDrag) { const t = document.elementFromPoint(ev.clientX, ev.clientY); if (t && stage.contains(t)) act(t); }
  });
  stage.addEventListener('pointerleave', () => { tip.hidden = true; });
  stage.addEventListener('keydown', (ev) => { if (ev.key === 'Enter' || ev.key === ' ') { const el = ev.target.closest?.('.mm-node'); if (el) { ev.preventDefault(); act(el); } } });
  stage.addEventListener('wheel', (ev) => {
    if (!ev.ctrlKey && !ev.metaKey) return;          // 普通滚轮留给页面滚动
    ev.preventDefault();
    const r = stage.getBoundingClientRect();
    zoom(ev.deltaY < 0 ? 1.12 : 1 / 1.12, ev.clientX - r.left, ev.clientY - r.top);
  }, { passive: false });
  host.querySelector('.mm-bar').addEventListener('click', (ev) => {
    const z = ev.target.closest('[data-z]');
    if (z) { if (z.dataset.z === '0') fit(true); else zoom(z.dataset.z === '1' ? 1.2 : 1 / 1.2, stage.clientWidth / 2, stage.clientHeight / 2); return; }
    const lg = ev.target.closest('[data-tier]');
    if (lg) { state.filter = state.filter === +lg.dataset.tier ? 0 : +lg.dataset.tier; draw(); return; }
    const fold = ev.target.closest('[data-fold]');
    if (fold) {
      const open = fold.textContent === '全部展开';
      (function walk(list) { for (const n of list) { if (n.children?.length) { n.collapsed = open ? false : n.kind === 'word'; walk(n.children); } } })(tree.children);
      fold.textContent = open ? '收起衍生词' : '全部展开';
      draw(); fit();
    }
  });
  const ro = new ResizeObserver(() => { if (stage.clientWidth) fit(); });
  ro.observe(host);
  const anyCollapsed = (function has(list) { return list.some((n) => (n.children?.length && n.collapsed) || has(n.children || [])); })(tree.children);
  host.querySelector('[data-fold]').textContent = anyCollapsed ? '全部展开' : '收起衍生词';
  draw(); fit();
  return () => ro.disconnect();
}
