// 数据加载：全部是 web/data 下的静态 JSON，按需取、取过就缓存
const cache = new Map();
export function getJSON(path) {
  if (!cache.has(path)) {
    cache.set(path, fetch('data/' + path).then((r) => {
      if (!r.ok) throw new Error(`加载 ${path} 失败 (${r.status})`);
      return r.json();
    }).catch((e) => { cache.delete(path); throw e; }));
  }
  return cache.get(path);
}
const optional = (path) => getJSON(path).catch(() => null);

const GROUP = { r: 'roots', rb: 'roots3', p: 'prefixes', pb: 'prefixes3', s: 'suffixes', sb: 'suffixes3' };
export const groupOf = (id) => GROUP[id.replace(/\d+$/, '')];

let core = null;
/** 书的总索引 + 单词表，整站共用 */
export function loadCore() {
  if (!core) {
    core = Promise.all([getJSON('book/index.json'), getJSON('book/words.json')]).then(([index, words]) => {
      const byId = new Map(index.map((m) => [m.id, m]));
      const wordMap = new Map(words.map((w) => [w.w.toLowerCase(), w]));
      // 形态 -> 词素。精讲优先于简介。
      const formMap = new Map();
      for (const m of index) {
        for (const f of m.forms || []) {
          const k = m.kind + ':' + f.toLowerCase().replace(/-/g, '');
          const old = formMap.get(k);
          if (!old || old.level > m.level) formMap.set(k, m);
        }
      }
      return { index, byId, words, wordMap, formMap };
    });
  }
  return core;
}

export async function loadMorph(id) {
  const g = groupOf(id);
  if (!g) return null;
  const list = await getJSON(`book/${g}.json`);
  return list.find((m) => m.id === id) || null;
}

/** 根据拆解成分的形态找到对应的词素条目 */
export function findMorph(c, form, kind) {
  const f = String(form).toLowerCase().replace(/[()（）]/g, '').replace(/-/g, '').trim();
  if (!f) return null;
  const kinds = kind === 'base' || kind === 'note' || kind === 'link' ? [] : [kind];
  for (const k of kinds) {
    const m = c.formMap.get(k + ':' + f);
    if (m) return m;
  }
  return null;
}

export const loadArticles = () => getJSON('book/articles.json');
export const loadArticle = (id) => getJSON(`book/art-${id}.json`);

// ---- APP 词典数据（可选：web/data/app 存在才有）
let appMeta = null;
export function loadApp() {
  if (!appMeta) appMeta = optional('app/meta.json');
  return appMeta;
}
export const appShard = (name) => optional(`app/${name}.json`);
