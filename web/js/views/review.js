// 练习中心 + 卡片复习
import { $, esc, icon, toast, speak } from '../ui.js';
import { store, STEPS } from '../store.js';
import { loadCore } from '../data.js';
import { wordInfo } from '../wordinfo.js';

export async function render(el, _p, query) {
  const c = await loadCore();
  if (query.go) return session(el, c, query.go);
  const due = store.dueWords();
  const all = store.allWords();
  const learned = store.learnedIds().length;
  const boxes = [0, 0, 0, 0];
  for (const w of all) boxes[w.b >= 5 ? 3 : w.b >= 3 ? 2 : w.b >= 1 ? 1 : 0]++;
  const scope = learned ? 'learned' : 'all';
  el.innerHTML = `
  <div class="page">
    <header class="page-head"><div><h1>练习</h1><p class="lead">卡片按记忆曲线安排复习；小测从你学过的词根词缀里出题。</p></div>
      <a class="btn" href="#/wordbook">${icon('list', 15)}生词本 <span class="tabular">${all.length}</span></a></header>

    <section class="card review-card">
      <div>
        <p class="eyebrow">卡片复习</p>
        <h2 class="big-num tabular">${due.length}<small> 个到期</small></h2>
        <p class="muted">${all.length ? `生词本共 ${all.length} 个单词` : '把词根标记为「已学」，或者给单词点星标，它们就会进入复习。'}</p>
        <div class="boxes">${['新词', '学习中', '熟悉', '已掌握'].map((n, i) => `<span><b class="tabular">${boxes[i]}</b>${n}</span>`).join('')}</div>
      </div>
      <div class="review-act">
        ${due.length ? `<a class="btn btn-primary btn-lg" href="#/review?go=due">开始复习</a>` : all.length ? `<a class="btn btn-lg" href="#/review?go=all">提前复习</a>` : `<a class="btn btn-primary btn-lg" href="#/roots">去学词根</a>`}
      </div>
    </section>

    <div class="sec-head"><div><p class="eyebrow">QUIZ</p><h2>小测</h2></div>
      <div class="seg" id="scope">
        <button data-s="learned"${learned ? '' : ' disabled'}>已学的</button><button data-s="all">全部精讲</button><button data-s="book"${all.length >= 4 ? '' : ' disabled'}>生词本</button>
      </div></div>
    <div class="three" id="modes">
      ${[['build', 'shuffle', '拆解猜词', '看构词成分的含义，猜出是哪个单词'], ['mean', 'pen', '看词选义', '看到单词，选出它的中文意思'], ['root', 'root', '词根含义', '看到词根词缀，选出它的含义'], ['mix', 'bolt', '混合', '三种题型混在一起']].map(([m, ico, t, d]) => `
        <a class="card act" data-mode="${m}" href="#"><span class="line-ico">${icon(ico, 22)}</span><div><h3>${t}</h3><p>${d}</p></div></a>`).join('')}
    </div>
    <p class="muted center">累计作答 ${store.quiz.n} 题，正确率 ${store.quiz.n ? Math.round((store.quiz.ok / store.quiz.n) * 100) : 0}%</p>
  </div>`;
  let cur = scope;
  const paint = () => {
    for (const b of el.querySelectorAll('#scope button')) b.classList.toggle('active', b.dataset.s === cur);
    for (const a of el.querySelectorAll('#modes [data-mode]')) a.href = `#/quiz?scope=${cur}&mode=${a.dataset.mode}`;
  };
  $('#scope', el).onclick = (ev) => { const b = ev.target.closest('button:not([disabled])'); if (b) { cur = b.dataset.s; paint(); } };
  paint();
}

async function session(el, c, mode) {
  let queue = (mode === 'due' ? store.dueWords() : store.allWords().sort((a, b) => a.due - b.due)).slice(0, 30).map((x) => x.w);
  const total = queue.length;
  let done = 0; let again = 0; let flipped = false; let info = null; let alive = true;
  el.innerHTML = `<div class="page session">
    <header class="sess-head"><a class="icon-btn" href="#/review" title="结束">${icon('x', 18)}</a>
      <div class="bar"><i id="sbar"></i></div><span class="muted tabular" id="scount"></span></header>
    <div id="stage"></div></div>`;
  const stage = $('#stage', el);

  async function next() {
    if (!queue.length) return finish();
    flipped = false;
    const w = queue[0];
    info = await wordInfo(c, w);
    if (!alive) return;
    const rec = store.word(w);
    $('#sbar', el).style.width = (done / total) * 100 + '%';
    $('#scount', el).textContent = `${done} / ${total}`;
    stage.innerHTML = `
      <div class="fcard card" id="fcard">
        <span class="fc-box muted">${rec && rec.b ? `第 ${rec.b} 级` : '新词'}</span>
        <h2 class="fc-word">${esc(info.w)}</h2>
        ${info.phon ? `<p class="phon"><span>/${esc(info.phon)}/</span></p>` : ''}
        <button class="icon-btn fc-speak" data-sp title="朗读 (S)">${icon('sound', 20)}</button>
        <div class="fc-back" hidden>
          ${info.parts}
          <div class="fc-zh">${info.zh || '<span class="muted">没有找到释义</span>'}</div>
          ${info.note ? `<p class="note">${esc(info.note)}</p>` : ''}
          <a class="fc-more" href="#/w/${encodeURIComponent(info.w.toLowerCase())}">查看详情</a>
        </div>
      </div>
      <div class="fc-act" id="fcact">
        <button class="btn btn-primary btn-lg" data-flip>显示答案 <kbd>空格</kbd></button>
      </div>`;
  }
  function flip() {
    if (flipped) return;
    flipped = true;
    $('.fc-back', stage).hidden = false;
    $('#fcact', stage).innerHTML = `
      <button class="btn btn-lg g0" data-g="0"><i class="dot danger"></i>不认识 <kbd>1</kbd></button>
      <button class="btn btn-lg g1" data-g="1"><i class="dot warn"></i>模糊 <kbd>2</kbd></button>
      <button class="btn btn-lg g2" data-g="2"><i class="dot ok"></i>认识 <kbd>3</kbd></button>`;
  }
  function grade(g) {
    if (!flipped) return;
    const w = queue.shift();
    store.grade(w, g);
    if (g === 0) { queue.splice(Math.min(queue.length, 4), 0, w); again++; } else done++;
    next();
  }
  function finish() {
    $('#sbar', el).style.width = '100%';
    $('#scount', el).textContent = `${total} / ${total}`;
    const left = store.dueWords().length;
    stage.innerHTML = `<div class="finish card">
      <span class="finish-ico">${icon('check', 30, 2)}</span>
      <h2>${total ? '这一组复习完了' : '现在没有要复习的单词'}</h2>
      <p class="muted">${total ? `共 ${total} 个单词${again ? `，其中 ${again} 次没想起来` : '，全部一次通过'}。` : '到期的单词会自动出现在这里。'}</p>
      <div class="finish-act">${left ? `<a class="btn btn-primary btn-lg" href="#/review?go=due&t=${Date.now()}">再来一组（还剩 ${left}）</a>` : ''}<a class="btn btn-lg" href="#/review">返回</a></div>
    </div>`;
  }
  stage.addEventListener('click', (ev) => {
    if (ev.target.closest('[data-sp]')) return speak(info.w);
    if (ev.target.closest('[data-flip]')) return flip();
    const g = ev.target.closest('[data-g]');
    if (g) return grade(+g.dataset.g);
    if (ev.target.closest('#fcard') && !ev.target.closest('a')) flip();
  });
  const onKey = (ev) => {
    if (ev.target.tagName === 'INPUT') return;
    if (ev.key === ' ' || ev.key === 'Enter') { ev.preventDefault(); flip(); }
    else if (ev.key === '1') grade(0); else if (ev.key === '2') grade(1); else if (ev.key === '3') grade(2);
    else if (ev.key === 's' || ev.key === 'S') speak(info?.w);
  };
  window.addEventListener('keydown', onKey);
  await next();
  return () => { alive = false; window.removeEventListener('keydown', onKey); };
}
export { STEPS };
