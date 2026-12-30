@echo off
setlocal
cd /d "%~dp0"
if not exist "target\demo" mkdir "target\demo"
javac -encoding UTF-8 --release 17 -d "target\demo" src\main\java\phongtro\*.java
if errorlevel 1 (
  echo Can JDK 17 tro len. Kiem tra lai javac va PATH.
  pause
  exit /b 1
)
java -Djava.library.path=lib -cp "target\demo;lib\*" phongtro.FrmDangNhap
if errorlevel 1 pause
