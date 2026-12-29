import { $, $$, icon, esc } from './ui.js';
import { store, onChange } from './store.js';

const NAV = [
  { path: '/', label: '首页', ico: 'home' },
  { path: '/roots', label: '词根', ico: 'root', match: /^\/(roots|m\/rb?\d)/ },
  { path: '/prefixes', label: '前缀', ico: 'prefix', match: /^\/(prefixes|m\/pb?\d)/ },
  { path: '/suffixes', label: '后缀', ico: 'suffix', match: /^\/(suffixes|m\/sb?\d)/ },
  { path: '/search', label: '查词', ico: 'search', match: /^\/(search|w\/)/ },
  { path: '/review', label: '练习', ico: 'review', match: /^\/(review|quiz|wordbook)/ },
  { path: '/read', label: '阅读', ico: 'book', match: /^\/read/ },
];

const ROUTES = [
  [/^\/$/, () => import('./views/home.js')],
  [/^\/(roots|prefixes|suffixes)$/, () => import('./views/list.js')],
  [/^\/m\/([a-z]+\d+)$/, () => import('./views/morph.js')],
  [/^\/w\/(.+)$/, () => import('./views/word.js')],
  [/^\/a\/(\d+)$/, () => import('./views/approot.js')],
  [/^\/search$/, () => import('./views/search.js')],
  [/^\/review$/, () => import('./views/review.js')],
  [/^\/quiz$/, () => import('./views/quiz.js')],
  [/^\/wordbook$/, () => import('./views/wordbook.js')],
  [/^\/read$/, () => import('./views/read.js')],
  [/^\/read\/([\w-]+)$/, () => import('./views/read.js')],
  [/^\/settings$/, () => import('./views/settings.js')],
];

export function parseHash() {
  const raw = decodeURI(location.hash.replace(/^#/, '') || '/');
  const [path, qs = ''] = raw.split('?');
  return { path: path || '/', query: Object.fromEntries(new URLSearchParams(qs)) };
}
export const go = (path) => { location.hash = '#' + path; };
/** 不留历史记录地改查询参数（筛选、搜索框用） */
export function replaceQuery(path, query) {
  const qs = new URLSearchParams(Object.entries(query).filter(([, v]) => v !== '' && v != null)).toString();
  history.replaceState(null, '', '#' + path + (qs ? '?' + qs : ''));
}

function applyTheme() {
  let t = store.theme;
  if (!t || t === 'auto') t = matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light';
  document.documentElement.dataset.theme = t;
  const b = $('#themeBtn');
  if (b) b.innerHTML = icon(t === 'dark' ? 'sun' : 'moon', 17);
}
matchMedia('(prefers-color-scheme: dark)').addEventListener('change', applyTheme);

function shell() {
  $('#side').innerHTML = `
    <a class="brand" href="#/">
      <span class="logo-mark">根</span>
      <span class="brand-text"><b>词根词缀字典</b><small>说文解字 · 拆词记忆</small></span>
    </a>
    <div class="nav">
      ${NAV.map((n) => `<a class="nav-item" href="#${n.path}" data-path="${n.path}">${icon(n.ico)}<span>${n.label}</span><i class="badge" hidden></i></a>`).join('')}
    </div>
    <div class="side-foot">
      <a class="nav-item" href="#/settings" data-path="/settings">${icon('gear')}<span>设置</span></a>
      <button class="icon-btn" id="themeBtn" title="切换深色 / 浅色"></button>
    </div>`;
  $('#tabbar').innerHTML = NAV.filter((n) => n.path !== '/prefixes' && n.path !== '/suffixes' ? true : n.path === '/prefixes')
    .map((n) => `<a class="tab" href="#${n.path}" data-path="${n.path}">${icon(n.ico, 21)}<span>${n.path === '/prefixes' ? '词缀' : n.label}</span></a>`).join('');
  $('#themeBtn').onclick = () => {
    const cur = document.documentElement.dataset.theme;
    store.setTheme(cur === 'dark' ? 'light' : 'dark');
  };
  applyTheme();
}

function markNav(path) {
  for (const a of $$('[data-path]')) {
    const n = NAV.find((x) => x.path === a.dataset.path);
    let on = n ? (n.match ? n.match.test(path) : path === n.path) : path === a.dataset.path;
    if (a.classList.contains('tab') && a.dataset.path === '/prefixes') on = /^\/(prefixes|suffixes|m\/[ps]b?\d)/.test(path);
    a.classList.toggle('active', on);
  }
}
function badges() {
  const due = store.dueWords().length;
  const b = $('.nav-item[data-path="/review"] .badge');
  if (b) { b.hidden = !due; b.textContent = due > 99 ? '99+' : due; }
}

let cleanup = null;
let token = 0;
const scrollPos = new Map();
async function route() {
  const { path, query } = parseHash();
  const my = ++token;
  const view = $('#view');
  const main = $('#main');
  if (cleanup) { try { cleanup(); } catch (e) { console.error(e); } cleanup = null; }
  markNav(path);
  let hit = null;
  for (const [re, load] of ROUTES) {
    const m = path.match(re);
    if (m) { hit = { m, load }; break; }
  }
  if (!hit) { view.innerHTML = `<div class="page"><div class="empty">${icon('info', 34, 1.4)}<p>没有这个页面</p><a class="btn btn-primary" href="#/">回首页</a></div></div>`; return; }
  try {
    const mod = await hit.load();
    if (my !== token) return;
    view.className = '';
    const c = await mod.render(view, hit.m.slice(1), query, path);
    if (my !== token) { if (typeof c === 'function') c(); return; }
    cleanup = typeof c === 'function' ? c : null;
    const key = location.hash;
    main.scrollTop = navBack ? (scrollPos.get(key) || 0) : 0;
    navBack = false;
  } catch (e) {
    console.error(e);
    if (my !== token) return;
    const noData = /加载 .* 失败/.test(e.message);
    view.innerHTML = `<div class="page"><div class="empty">${icon('info', 34, 1.4)}
      <p>${noData ? '还没有生成数据。请先在工程目录运行：' : '页面出错了：' + esc(e.message)}</p>
      ${noData ? '<code class="cmd">python tools/build_book.py</code>' : ''}</div></div>`;
  }
}

let navBack = false;
window.addEventListener('popstate', () => { navBack = true; });
window.addEventListener('hashchange', route);
$('#main').addEventListener('scroll', () => { scrollPos.set(location.hash, $('#main').scrollTop); }, { passive: true });

// 全局快捷键： / 聚焦搜索
window.addEventListener('keydown', (e) => {
  if (e.key === '/' && !/^(INPUT|TEXTAREA)$/.test(document.activeElement.tagName)) {
    e.preventDefault();
    const box = $('#view input[type="search"]');
    if (box) box.focus(); else go('/search');
  }
});

onChange(() => { applyTheme(); badges(); });
shell();
badges();
route();
