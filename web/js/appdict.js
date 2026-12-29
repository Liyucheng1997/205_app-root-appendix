// APP 词典数据(web/data/dict)。数据不存在时所有函数都安静地返回空。
import { getJSON } from './data.js';

const opt = (p) => getJSON(p).catch(() => null);
/** 和 tools/build_app.py 的 shard_key 保持一致 */
export function shardKey(word) {
  let k = '';
  for (const ch of word.toLowerCase().slice(0, 2)) k += ch >= 'a' && ch <= 'z' ? ch : '_';
  return (k + '__').slice(0, 2);
}

let metaP = null;
export const dictMeta = () => (metaP ||= opt('dict/meta.json'));

async function shard(kind, word) {
  const meta = await dictMeta();
  if (!meta) return null;
  const k = shardKey(word);
  if (!(kind === 'w' ? meta.shards : meta.xshards).includes(k)) return null;
  return opt(`dict/${kind}/${k}.json`);
}

export async function dictWord(word) {
  const list = await shard('w', word);
  if (!list) return null;
  const k = word.toLowerCase();
  return list.find((x) => x.w === word) || list.find((x) => x.w.toLowerCase() === k) || null;
}
export async function dictExtra(word) {
  const d = await shard('x', word);
  return d ? d[word.toLowerCase()] || null : null;
}

/** 前缀匹配搜索：至少两个字母才查（一个分片对应前两个字母） */
export async function appSearch(needle, limit = 40) {
  if (needle.length < 2 || /[\u3400-\u9fff]/.test(needle)) return [];
  const list = await shard('w', needle);
  if (!list) return [];
  const out = [];
  for (const x of list) {
    if (x.w.toLowerCase().startsWith(needle)) {
      out.push({ w: x.w, zh: (x.d || '').split('\n')[0], lv: x.lv || 0, t: x.t || 0 });
    }
  }
  // 精确匹配、考试词、普通词优先
  out.sort((a, b) => (b.w.toLowerCase() === needle) - (a.w.toLowerCase() === needle) || (a.t - b.t) || (!!b.lv - !!a.lv) || a.w.length - b.w.length || a.w.localeCompare(b.w));
  return out.slice(0, limit);
}

let rootsP = null;
export function dictRoots() {
  return (rootsP ||= opt('dict/roots.json').then((list) => {
    if (!list) return null;
    return { list, byId: new Map(list.map((r) => [r.id, r])) };
  }));
}
export async function rootWords(id) {
  const d = await opt(`dict/rw/${Math.floor(id / 100)}.json`);
  return d ? d[String(id)] || [] : [];
}
export const dictPie = () => opt('dict/pie.json');
export const dictTop = () => opt('dict/top.json');
export const book2app = () => opt('dict/book2app.json');

export function levelTags(meta, lv) {
  if (!meta || !lv) return [];
  return meta.levels.filter(([bit]) => lv & bit).map(([, name]) => name);
}
export const KIND_NAME = { r: '词根', p: '前缀', s: '后缀', w: '单词' };
export const KIND_FULL = { r: 'root', p: 'prefix', s: 'suffix', w: 'base' };

// ---- 难度分级（按考试词表）。和 tools/build_app.py 的 tier_of 保持一致
export const TIERS = [null, { name: '基础', desc: '高考 / 四级' }, { name: '进阶', desc: '六级 / 考研 / 专四' }, { name: '高阶', desc: '专八 / 托福 / 雅思 / GRE' }, { name: '生僻', desc: '不在常见考试词表里' }];
export function tierOf(lv) {
  if (lv & (512 | 16)) return 1;
  if (lv & (8 | 32 | 4)) return 2;
  if (lv & (2 | 128 | 256 | 64)) return 3;
  return 4;
}
let tiersP = null;
/** 单词(小写) → 1/2/3；查不到的算 4(生僻)。没有词典数据时返回 null */
export const loadTiers = () => (tiersP ||= opt('dict/lv.json'));
export const tierOfWord = (tiers, w) => (tiers ? tiers[String(w).toLowerCase()] || 4 : 0);
