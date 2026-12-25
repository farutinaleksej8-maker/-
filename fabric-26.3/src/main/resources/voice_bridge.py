import json
import re
import sys
import wave

def emit(reply, command=""):
    print(json.dumps({"reply": reply, "command": command}, ensure_ascii=False))
    sys.stdout.flush()

def main():
    context = sys.argv[1] if len(sys.argv) > 1 else "Minecraft"
    try:
        import numpy as np
        import sounddevice as sd
        from faster_whisper import WhisperModel
    except Exception as exc:
        emit("Голосовой модуль ещё не установлен. Запусти setup_voice.ps1 в папке мода.", "")
        return

    try:
        rate = 16000
        duration = 5
        print("Recording microphone input...", file=sys.stderr)
        recording = sd.rec(int(duration * rate), samplerate=rate, channels=1, dtype="float32")
        sd.wait()
        audio = recording.reshape(-1)

        model = WhisperModel("base", device="cpu", compute_type="int8")
        segments, _ = model.transcribe(audio, language="ru", vad_filter=True)
        heard = " ".join(segment.text.strip() for segment in segments).strip()
        if not heard:
            emit("Я не расслышала. Скажи ещё раз, пожалуйста ♥", "")
            return

        low = heard.lower().replace("ё", "е")
        command = ""
        if any(x in low for x in ["появись", "призови", "позови меня", "появляйся"]):
            command = "jenny summon"
        elif any(x in low for x in ["иди за мной", "следуй за мной", "ко мне", "иди сюда"]):
            command = "jenny come"
        elif any(x in low for x in ["стой", "останься", "жди здесь"]):
            command = "jenny stay"
        elif "зимн" in low:
            command = "jenny winter"
        elif any(x in low for x in ["пляж", "купальник", "море"]):
            command = "jenny beach"
        elif any(x in low for x in ["босс", "начальник", "деловой костюм"]):
            command = "jenny boss"
        elif any(x in low for x in ["белье", "нижнее", "лингери", "вечерний наряд"]):
            command = "jenny lingerie"
        elif any(x in low for x in ["помаши", "привет"]):
            command = "jenny wave"
        elif any(x in low for x in ["сердечко", "сердце"]):
            command = "jenny heart"
        elif any(x in low for x in ["обними", "обнять"]):
            command = "jenny hug"
        elif any(x in low for x in ["поцелуй", "чмокни"]):
            command = "jenny kiss"
        elif any(x in low for x in ["танцуй", "потанцуй"]):
            command = "jenny dance"
        elif "статус" in low:
            command = "jenny status"

        reply = "Я услышала: " + heard
        try:
            import requests
            payload = {
                "model": "qwen3:4b",
                "stream": False,
                "format": "json",
                "think": False,
                "messages": [
                    {"role": "system", "content":
                     "Ты Дженни, взрослая вымышленная компаньонка в Minecraft. Ты тепло, игриво и кокетливо флиртуешь, но не описываешь откровенный секс. Помогаешь выживать, исследовать мир, строить и сражаться. Отвечай по-русски кратко, максимум 2 предложения. Верни JSON с полями reply и command. command должен быть пустым или одной из команд: jenny summon, jenny come, jenny stay, jenny winter, jenny beach, jenny boss, jenny lingerie, jenny wave, jenny heart, jenny hug, jenny kiss, jenny dance, jenny status."},
                    {"role": "user", "content": "Контекст игры: " + context + "\nИгрок сказал: " + heard +
                     "\nКоманда по распознанным словам: " + (command or "нет")}
                ],
                "options": {"temperature": 0.65}
            }
            response = requests.post("http://127.0.0.1:11434/api/chat", json=payload, timeout=90)
            response.raise_for_status()
            content = response.json().get("message", {}).get("content", "")
            parsed = json.loads(content)
            reply = str(parsed.get("reply", reply)).strip()[:360]
            proposed = str(parsed.get("command", "")).strip()
            allowed = {
                "jenny summon", "jenny come", "jenny stay", "jenny winter", "jenny beach",
                "jenny boss", "jenny lingerie", "jenny wave", "jenny heart", "jenny hug",
                "jenny kiss", "jenny dance", "jenny status"
            }
            if proposed in allowed:
                command = proposed
        except Exception:
            pass

        try:
            import pyttsx3
            speaker = pyttsx3.init()
            speaker.setProperty("rate", 178)
            speaker.say(reply)
            speaker.runAndWait()
        except Exception:
            pass

        emit(reply, command)
    except Exception as exc:
        emit("У меня возникла ошибка микрофона: " + str(exc)[:160], "")

if __name__ == "__main__":
    main()
