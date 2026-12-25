Write-Host "=== Jenny AI Voice setup ===" -ForegroundColor Magenta
$ErrorActionPreference = "Stop"
$Python = Get-Command python -ErrorAction SilentlyContinue
if (-not $Python) {
    throw "Python 3.10+ не найден. Установи Python с https://www.python.org/downloads/ и включи Add Python to PATH."
}
python -m pip install --upgrade pip
python -m pip install numpy sounddevice faster-whisper requests pyttsx3
$Ollama = Get-Command ollama -ErrorAction SilentlyContinue
if ($Ollama) {
    ollama pull qwen3:4b
} else {
    Write-Host "Ollama не найден. Установи Ollama, затем выполни: ollama pull qwen3:4b" -ForegroundColor Yellow
}
Write-Host "Готово. Запусти Minecraft 26.3 Fabric и нажми V рядом с Дженни." -ForegroundColor Green
