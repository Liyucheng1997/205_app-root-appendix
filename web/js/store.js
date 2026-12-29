// 学习进度：全部存在浏览器 localStorage 里
const KEY = 'rootdict.v1';
const DAY = 86400000;
// 记忆曲线：每升一级，下次复习间隔(天)
const STEPS = [0, 1, 2, 4, 7, 15, 30, 60, 120];

let S = load();
function load() {
  let s = {};
  try { s = JSON.parse(localStorage.getItem(KEY) || '{}'); } catch (e) { s = {}; }
  return Object.assign({ v: 1, theme: 'auto', learned: {}, words: {}, days: {}, last: null, quiz: { n: 0, ok: 0 } }, s);
}
function save() { try { localStorage.setItem(KEY, JSON.stringify(S)); } catch (e) { /* 存满了就算了 */ } }

const listeners = new Set();
export const onChange = (fn) => { listeners.add(fn); return () => listeners.delete(fn); };
const emit = () => listeners.forEach((fn) => fn());
const commit = () => { save(); emit(); };

export const today = (t = Date.now()) => { const d = new Date(t); return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`; };
const key = (w) => String(w).toLowerCase();

export const store = {
  get theme() { return S.theme; },
  setTheme(t) { S.theme = t; commit(); },

  // ---- 词素(词根/词缀)的学习状态
  isLearned: (id) => !!S.learned[id],
  learnedIds: () => Object.keys(S.learned),
  toggleLearned(id) { if (S.learned[id]) delete S.learned[id]; else S.learned[id] = Date.now(); commit(); return !!S.learned[id]; },
  setLast(id) { S.last = id; save(); },
  get last() { return S.last; },

  // ---- 单词卡片
  word: (w) => S.words[key(w)] || null,
  hasWord: (w) => !!S.words[key(w)],
  addWord(w, src) {
    const k = key(w);
    if (S.words[k]) return false;
    S.words[k] = { w, b: 0, due: Date.now(), add: Date.now(), src: src || '' };
    return true;
  },
  addWords(list, src) { let n = 0; for (const w of list) if (this.addWord(w, src)) n++; if (n) commit(); return n; },
  toggleWord(w, src) {
    const k = key(w);
    if (S.words[k]) { delete S.words[k]; commit(); return false; }
    this.addWord(w, src); commit(); return true;
  },
  removeWord(w) { delete S.words[key(w)]; commit(); },
  allWords: () => Object.values(S.words),
  dueWords(now = Date.now()) { return Object.values(S.words).filter((x) => x.due <= now).sort((a, b) => a.due - b.due); },
  /** grade: 0 不认识 / 1 模糊 / 2 认识 */
  grade(w, g) {
    const r = S.words[key(w)];
    if (!r) return;
    const now = Date.now();
    r.n = (r.n || 0) + 1;
    if (g === 2) { r.b = Math.min(STEPS.length - 1, (r.b || 0) + 1); r.due = now + STEPS[r.b] * DAY; }
    else if (g === 1) { r.b = Math.max(1, r.b || 0); r.due = now + DAY; }
    else { r.b = 0; r.bad = (r.bad || 0) + 1; r.due = now + 10 * 60000; }
    r.last = now;
    this.tick(1);
    commit();
  },
  mastered: () => Object.values(S.words).filter((x) => (x.b || 0) >= 5).length,

  // ---- 每日统计
  tick(n = 1) { const d = today(); S.days[d] = (S.days[d] || 0) + n; save(); },
  todayCount: () => S.days[today()] || 0,
  streak() {
    let n = 0; let t = Date.now();
    if (!S.days[today(t)]) t -= DAY;
    while (S.days[today(t)]) { n++; t -= DAY; }
    return n;
  },
  days: () => S.days,
  quizResult(ok) { S.quiz.n++; if (ok) S.quiz.ok++; this.tick(1); commit(); },
  get quiz() { return S.quiz; },

  // ---- 备份
  export: () => JSON.stringify(S, null, 2),
  import(json) {
    const s = JSON.parse(json);
    if (!s || typeof s !== 'object' || !s.words || !s.learned) throw new Error('不是有效的进度文件');
    S = Object.assign(load(), s);
    commit();
  },
  reset() { const theme = S.theme; localStorage.removeItem(KEY); S = load(); S.theme = theme; commit(); },
};
export { STEPS };
