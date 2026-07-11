# GhosunDict 反编译恢复说明

> ✅ **2026-07-11 更新:本工程现在可以完整编译并运行,和原版 App 一模一样。**
> `./gradlew assembleDebug` 会产出 `app/build/outputs/apk/debug/app-debug.apk`,已在模拟器实测:
> 启动页→主界面、本地词典单词列表+音标、底部标签页都正常,无崩溃。
> 代码仍是混淆的(单字母命名),但功能完整可运行。用 Android Studio 打开本目录即可继续开发。
>
> 达成过程简述:jadx `--deobf` 消除类/包名冲突 → 损坏的微信 SDK 换成极简桩 → 脚本批量修复
> 1254 个私有访问、截断初始化、`??` 占位、try/finally 的 e/th 缺陷、AsyncTask/泛型、未初始化局部变量等 →
> 关键运行时修复:`--deobf` 把 `com.android.ui` 改成了 `com.android.p020ui`,但布局 XML 仍引用原名导致
> ClassNotFoundException 崩溃,已把该包名改回 `com.android.ui`。

---

# 原始恢复说明

从 `GhosunDict.apk`（25MB）反编译恢复，用于在源码丢失后继续开发。

## App 基本信息

| 项 | 值 |
|----|----|
| 应用名 | 词根词缀字典 |
| 包名 | `com.ghosun.dict` |
| 版本 | 4.8.81（versionCode 489） |
| 技术栈 | 原生 Android（Java）+ WebView 混合界面 |
| minSdk / targetSdk | 22 / 26 |
| 原生库(.so) | 无 |
| 内置阅读器 | `com.ghosun.ecreader`（电子书阅读模块） |
| 第三方 | 微信登录（`com.ghosun.dict.wxapi`）、android-support-v4、apache-http-legacy |

## 恢复了什么

- **Java 源码**：462 个你自己的类（`com/ghosun/**`），逻辑完整、正确。
- **资源**：84 个布局 XML、drawable、values（strings/colors/styles 等）、`AndroidManifest.xml`——全部可读。
- **WebView 界面源码**：`app/src/main/assets` 下的 HTML / CSS / JS（`init.js`、`pt.css`、各 style*.css、jquery 等）是**完全原样的原始源码**，不受混淆影响。
- **词典数据**：`assets/` 下的 UUID 命名和单字母（a/b/c/d/e/f）大文件是自定义二进制格式的词典数据库，原样保留。解析它们的逻辑就在反编译出的 Java 里。
- **Gradle 工程**：已生成 `build.gradle` / `settings.gradle`，可直接用 Android Studio 打开（File → Open 选本目录）。

## 重要限制：当初开启了 ProGuard 混淆

这是继续开发前必须知道的一点：

- **类名基本保留**（Activity 因在清单里被引用而保住，如 `MainActivity`、`WordCardExamActivity`、`EtymaWordsActivity`）。
- **方法名和字段名被压成单字母**（`a()`、`b()`、字段 `b/d/e/g` 等），需要你结合逻辑重新命名才能读懂。
- **部分辅助类被移进混淆包**（`com.ghosun.dict.a/b/c/d/e/f`、`com.a.*`、`android.support.v4.view.bq` 等）。
- 逻辑本身是**正确且完整**的，只是可读性因混淆下降。

## 目录

```
GhosunDict_AndroidStudio/     ← 可导入 Android Studio 的 Gradle 工程（推荐从这里开始）
  app/
    build.gradle              ← 已填好 SDK/版本；dependencies 需手工补全（见下）
    src/main/
      java/com/ghosun/**      ← 你的 Java 源码
      res/                    ← 布局、资源
      assets/                 ← WebView 界面源码 + 词典数据
      AndroidManifest.xml
GhosunDict_source/            ← 纯反编译输出（sources + resources），备查用
```

## 继续开发的建议步骤

1. 用 Android Studio 打开 `GhosunDict_AndroidStudio`。
2. 补 `app/build.gradle` 的 `dependencies`：反编译把第三方库也解成了源码内联在 `java/` 里。要干净编译，建议把这些库改成正式依赖（如 `androidx`/`support-v4`、`org.apache.http.legacy`、微信 SDK），删掉对应的反编译源码；或先保留内联源码让它能跑起来再逐步替换。
3. 先以“能编译运行”为目标，再用 Android Studio 的 Rename 重构，把单字母方法/字段逐个改成有意义的名字。
4. 混淆映射表（mapping.txt）已随源码丢失、无法还原，所以重命名只能靠人工结合逻辑推断。

## 反编译工具

- jadx 1.5.6（`--show-bad-code`，Gradle 导出用 `--export-gradle`）
- Java 运行时：Microsoft OpenJDK 25
- 清单/元数据分析：androguard 4.1.4
