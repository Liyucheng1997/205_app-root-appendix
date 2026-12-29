// 首页
import { $, esc, icon, toast, speak, KIND } from '../ui.js';
import { store, today } from '../store.js';
import { loadCore } from '../data.js';
import { partsHTML, wireActions, speakBtn, starBtn } from '../render.js';
import { go } from '../app.js';

export async function render(el) {
  const c = await loadCore();
  const lv1 = c.index.filter((m) => m.level === 1);
  const count = (kind) => {
    const list = lv1.filter((m) => m.kind === kind);
    return { total: list.length, done: list.filter((m) => store.isLearned(m.id)).length };
  };
  const stat = { root: count('root'), prefix: count('prefix'), suffix: count('suffix') };
  const doneAll = stat.root.done + stat.prefix.done + stat.suffix.done;
  const due = store.dueWords().length;
  const total = store.allWords().length;

  // 继续学习：上次看的那个（没学完），否则第一个没学的词根
  const last = store.last && c.byId.get(store.last);
  const nextUp = (last && !store.isLearned(last.id) ? last : null)
    || lv1.find((m) => m.kind === 'root' && !store.isLearned(m.id))
    || lv1.find((m) => !store.isLearned(m.id)) || lv1[0];

  // 今日词根：按日期固定挑一个精讲词根
  const roots = lv1.filter((m) => m.kind === 'root');
  const seed = [...today()].reduce((a, ch) => (a * 31 + ch.charCodeAt(0)) >>> 0, 7);
  const daily = roots[seed % roots.length];
  const dailyWords = c.words.filter((w) => w.m.includes(daily.id) && w.p && w.p.length > 1 && w.zh).slice(0, 4);

  const hour = new Date().getHours();
  const hello = hour < 5 ? '夜深了' : hour < 11 ? '早上好' : hour < 13 ? '中午好' : hour < 18 ? '下午好' : '晚上好';
  const streak = store.streak();

  el.innerHTML = `
  <div class="page home">
    <section class="home-hero">
      <p class="hello">${hello}${streak > 1 ? `，已连续学习 <b class="tabular">${streak}</b> 天` : ''}</p>
      <h1>把单词<span class="hl">拆开</span>来记</h1>
      <form class="search-pill card" id="homeSearch">
        ${icon('search', 19)}
        <input type="search" name="q" placeholder="查一个单词或词根，看它怎么拆" autocomplete="off" spellcheck="false">
        <kbd>/</kbd>
        <button class="btn btn-primary">查词</button>
      </form>
    </section>

    <section class="stats">
      <div class="stat card"><span class="stat-l">已学词根词缀</span><b class="tabular">${doneAll}<small> / ${lv1.length}</small></b><span class="stat-d">精讲部分</span></div>
      <a class="stat card link" href="#/review"><span class="stat-l">待复习</span><b class="tabular${due ? ' accent' : ''}">${due}</b><span class="stat-d">${due ? '现在去复习' : total ? '今天的都复习完了' : '还没有加入单词'}</span></a>
      <a class="stat card link" href="#/wordbook"><span class="stat-l">生词本</span><b class="tabular">${total}</b><span class="stat-d">已掌握 ${store.mastered()} 个</span></a>
      <div class="stat card"><span class="stat-l">今日练习</span><b class="tabular">${store.todayCount()}</b><span class="stat-d">次作答</span></div>
    </section>

    <section class="two">
      <a class="card continue" href="#/m/${nextUp.id}">
        <p class="eyebrow">${last && nextUp === last ? '继续学习' : '下一个'}</p>
        <div class="continue-main">
          <div>
            <h2>${esc(nextUp.title)}</h2>
            <p>${esc(nextUp.en || '')} ${esc(nextUp.zh || '')}</p>
          </div>
          <span class="go-circle">${icon('right', 18)}</span>
        </div>
        <p class="muted">${KIND[nextUp.kind]}精讲 · 第 ${nextUp.no} 个 · ${nextUp.n} 个单词</p>
      </a>
      <div class="card daily">
        <p class="eyebrow">今日词根</p>
        <a class="daily-head" href="#/m/${daily.id}"><h2>${esc(daily.title)}</h2><span>${esc(daily.zh || daily.en || '')}</span></a>
        <div class="daily-words">
          ${dailyWords.map((w) => `<div class="dw">
            <a class="dw-w" href="#/w/${encodeURIComponent(w.w.toLowerCase())}">${esc(w.w)}</a>
            ${partsHTML(c, w.p, { gloss: false, self: daily.id, small: true })}
            <span class="dw-zh">${esc(w.zh)}</span>
          </div>`).join('')}
        </div>
      </div>
    </section>

    <section>
      <div class="sec-head"><div><p class="eyebrow">LEARN</p><h2>三条主线</h2></div></div>
      <div class="three">
        ${[['roots', 'root', '词根', '单词的核心，决定基本含义'], ['prefixes', 'prefix', '前缀', '加在前面，改变方向或程度'], ['suffixes', 'suffix', '后缀', '加在后面，决定词性']].map(([path, kind, name, desc]) => `
        <a class="card line" href="#/${path}">
          <span class="line-ico">${icon(kind, 22)}</span>
          <div class="line-text"><h3>${name}</h3><p>${desc}</p>
            <div class="bar"><i style="width:${(stat[kind].done / stat[kind].total) * 100}%"></i></div>
            <span class="muted tabular">${stat[kind].done} / ${stat[kind].total}</span>
          </div>
        </a>`).join('')}
      </div>
    </section>

    <section>
      <div class="sec-head"><div><p class="eyebrow">PRACTICE</p><h2>练一练</h2></div></div>
      <div class="three">
        <a class="card act" href="#/review"><span class="line-ico">${icon('review', 22)}</span><div><h3>卡片复习</h3><p>按记忆曲线安排，到期的单词会出现在这里</p></div></a>
        <a class="card act" href="#/quiz?scope=${doneAll ? 'learned' : 'all'}&mode=build"><span class="line-ico">${icon('shuffle', 22)}</span><div><h3>拆解猜词</h3><p>看构词成分的含义，猜出是哪个单词</p></div></a>
        <a class="card act" href="#/read"><span class="line-ico">${icon('book', 22)}</span><div><h3>读原理</h3><p>词根、词缀的基本知识与构词理论</p></div></a>
      </div>
    </section>
  </div>`;

  wireActions($('.page', el), { speak, toast });
  $('#homeSearch', el).onsubmit = (ev) => {
    ev.preventDefault();
    const q = new FormData(ev.target).get('q').trim();
    go('/search' + (q ? '?q=' + encodeURIComponent(q) : ''));
  };
}
