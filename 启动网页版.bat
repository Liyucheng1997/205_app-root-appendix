@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist "web\data\book\index.json" (
  echo 第一次运行，正在从 epub 生成书籍数据...
  python tools\build_book.py || goto :err
)
if not exist "web\data\dict\meta.json" (
  echo 正在解码 APP 词典数据（约半分钟）...
  python tools\extract_app.py --quiet || goto :err
  python tools\build_app.py || goto :err
)
start "" http://localhost:8195
echo 网页版已启动：http://localhost:8195   （关掉这个窗口就停止）
python -m http.server 8195 --bind 127.0.0.1 --directory web
goto :eof
:err
echo 数据生成失败，请看上面的报错。
pause
