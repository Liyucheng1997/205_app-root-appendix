# 词根词缀字典 · 网页版

交互式学习网站，纯静态页面（原生 JS，无需构建）。[打开 GitHub Pages](https://liyucheng1997.github.io/205_app-root-appendix/)

## 部署

推送 `web/` 或 `.github/workflows/pages.yml` 的改动到 `main` 后，GitHub Actions 自动发布网站。也可以在 Actions 中手动运行 Deploy GitHub Pages。

网站使用仓库中的 `web/data/book/` 和 `web/data/dict/`。更新数据时，在本机运行下方生成命令并提交这两个目录的改动。原始 EPUB、解码中间文件 `web/data/app/` 和 Android 工程均不进入 Pages 发布包。

## 运行

双击工程根目录的 `启动网页版.bat`，或在工程根目录运行 `python -m http.server 8195 --bind 127.0.0.1 --directory web`。
仅在需要重新生成数据时运行以下命令（需要本机的 EPUB 和 APP 资源）。

```
python tools/build_book.py                                   # epub → web/data/book
python tools/extract_app.py --quiet && python tools/build_app.py   # APP 数据 → web/data/dict
```

启动本地服务器后打开 http://localhost:8195 。

## 结构

- `tools/build_book.py`：解析李平武两本书的 epub（词根/词缀精讲、简介、练习与答案、理论章节）。
- `tools/extract_app.py`：把 APK assets 里的二进制词典解码成 JSON（`web/data/app`，中间产物）。
- `tools/build_app.py`：把上一步的结果切成按需加载的小文件（`web/data/dict`）。
- `web/js/views/*`：各页面；`web/js/store.js`：学习进度（存在浏览器 localStorage，可在「设置」里导出/导入）。
- `web/css/tokens.css`：设计变量；`web/css/app.css`：页面样式。
- `web/js/art/roots.js`、`affixes.js`：每个精讲词根 / 词缀的意象小画（SVG 线稿，只用 `.a/.af/.ff/.f/.s/.t` 几个 class 上色）；
  `web/art-preview.html` 是全部小画的预览页，改画时用。
- `web/js/mindmap.js`：思维导图组件（拖动、缩放、折叠、按难度筛选）；`web/js/mapdata.js`：把词根 / 词缀的衍生词和相关词素组装成导图。
- 难度分级：按考试词表分成 基础（高考 / 四级）、进阶（六级 / 考研 / 专四）、高阶（专八 / 托福 / 雅思 / GRE）、生僻 四档，
  由 `tools/build_app.py` 生成 `web/data/dict/lv.json`。

## 关于内容版权

书的内容版权属于作者和外语教学与研究出版社，
词典数据出自「词根词缀字典」APP（开发者高伟东）。转载或另行发布前请取得相应授权。
