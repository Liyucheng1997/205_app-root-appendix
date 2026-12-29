// 给卡片 / 小测 / 生词本用的单词摘要：优先用书里的拆解，没有就用 APP 词典的
import { esc } from './ui.js';
import { partsHTML } from './render.js';
import { dictWord, dictRoots } from './appdict.js';
import { appParts } from './views/word.js';

export async function wordInfo(c, w) {
  const bw = c.wordMap.get(w.toLowerCase());
  const [dw, roots] = await Promise.all([dictWord(w), dictRoots()]);
  if (!bw && !dw) return { w, zh: '', parts: '', found: false };
  const zh = dw?.d ? dw.d.split('\n').map((l) => esc(l)).join('<br>') : esc(bw?.zh || '');
  const parts = bw?.p ? partsHTML(c, bw.p) : dw?.p ? appParts(roots, dw.p) : '';
  return {
    w: bw?.w || dw.w, zh, parts, found: true,
    short: bw?.zh || (dw?.d || '').split('\n')[0],
    phon: dw?.us || dw?.uk || '', note: dw?.n || '', morphs: bw?.m || [],
  };
}
