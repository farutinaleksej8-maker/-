@echo off
setlocal
cd /d "%~dp0"
echo === Jenny AI Companion / Fabric 26.3 ===
where python >nul 2>nul || (echo Python 3 is required & pause & exit /b 1)
where gradle >nul 2>nul || (echo Gradle 9.9.4 is required. You can download the ready JAR from GitHub Actions. & pause & exit /b 1)
python -m pip install pillow
if errorlevel 1 exit /b 1
python tools\generate_textures.py
if errorlevel 1 exit /b 1
gradle --no-daemon clean build --stacktrace
if errorlevel 1 exit /b 1
echo Build complete: build\libs
pause
