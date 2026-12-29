// 设置
import { $, esc, icon, toast } from '../ui.js';
import { store } from '../store.js';
import { loadCore } from '../data.js';
import { dictMeta } from '../appdict.js';

export async function render(el) {
  const [c, meta] = await Promise.all([loadCore(), dictMeta()]);
  const n = (k, lv) => c.index.filter((m) => m.kind === k && m.level === lv).length;
  el.innerHTML = `<div class="page narrow">
    <header class="page-head"><div><h1>设置</h1></div></header>
    <section class="card block">
      <h2 class="block-h">外观</h2>
      <div class="set-row"><span>主题</span><div class="seg" id="theme"><button data-t="auto">跟随系统</button><button data-t="light">浅色</button><button data-t="dark">深色</button></div></div>
    </section>
    <section class="card block">
      <h2 class="block-h">学习进度</h2>
      <p class="muted">进度只保存在这个浏览器里。换电脑或清浏览器数据之前，先导出备份。</p>
      <div class="set-row"><span>已学 ${store.learnedIds().length} 个词根词缀，生词本 ${store.allWords().length} 个单词</span>
        <span class="set-act"><button class="btn" id="exp">${icon('down', 15)}导出</button><button class="btn" id="imp">${icon('up', 15)}导入</button><input type="file" id="file" accept="application/json,.json" hidden></span></div>
      <div class="set-row"><span>清空全部学习进度</span><button class="btn btn-danger" id="reset">清空</button></div>
    </section>
    <section class="card block">
      <h2 class="block-h">内容</h2>
      <div class="kv">
        <span>词根</span><b class="tabular">精讲 ${n('root', 1)} · 简介 ${n('root', 2)}</b>
        <span>前缀</span><b class="tabular">精讲 ${n('prefix', 1)} · 简介 ${n('prefix', 2)}</b>
        <span>后缀</span><b class="tabular">精讲 ${n('suffix', 1)} · 简介 ${n('suffix', 2)}</b>
        <span>书中带拆解的单词</span><b class="tabular">${c.words.length}</b>
        <span>词典</span><b class="tabular">${meta ? `${meta.words} 词条 · ${meta.split} 个有拆解 · ${meta.roots} 个词根词缀` : '未生成'}</b>
      </div>
      <p class="muted small">讲解、例句和练习出自李平武《英语词根与单词的说文解字》《英语词缀与英语派生词》（外语教学与研究出版社）；词典、词源树和词源说明出自「词根词缀字典」APP（开发者高伟东）。这些内容的版权属于各自的作者和出版社，本页面只供自己在本机学习使用，请不要公开发布。</p>
    </section></div>`;
  const paint = () => { for (const b of el.querySelectorAll('#theme button')) b.classList.toggle('active', b.dataset.t === (store.theme || 'auto')); };
  $('#theme', el).onclick = (ev) => { const b = ev.target.closest('button'); if (b) { store.setTheme(b.dataset.t); paint(); } };
  paint();
  $('#exp', el).onclick = () => {
    const a = document.createElement('a');
    a.href = URL.createObjectURL(new Blob([store.export()], { type: 'application/json' }));
    a.download = `词根词缀字典-进度-${new Date().toISOString().slice(0, 10)}.json`;
    a.click(); URL.revokeObjectURL(a.href);
  };
  $('#imp', el).onclick = () => $('#file', el).click();
  $('#file', el).onchange = async (ev) => {
    const f = ev.target.files[0]; if (!f) return;
    try { store.import(await f.text()); toast('进度已导入', 'success'); render(el); } catch (e) { toast('导入失败：' + e.message, 'error'); }
  };
  let armed = false;
  $('#reset', el).onclick = (ev) => {
    if (!armed) { armed = true; ev.target.textContent = '再点一次确认清空'; setTimeout(() => { armed = false; if (ev.target.isConnected) ev.target.textContent = '清空'; }, 4000); return; }
    store.reset(); toast('已清空'); render(el);
  };
}
