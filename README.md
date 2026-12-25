# Jenny AI — Minecraft 1.12.2 Forge

This repository currently contains a **minimal buildable starter mod**, not the previously described full-featured companion.

## Build
Push to `main` or open **Actions → Build Jenny AI (Forge 1.12.2)** and run the workflow manually.

The workflow uses Java 8 and Gradle 4.10.3, then uploads `build/libs/*.jar` as the artifact `JennyAI-Forge-1.12.2-JAR`.

## In-game test
After installing the JAR into the Forge 1.12.2 `mods` folder, run:
- `/jenny`
- `/jenny привет`

## Current scope
- Forge 1.12.2 mod entry point
- Basic server command registration
- GitHub Actions JAR build

Voice chat, AI model integration, custom 3D model, animations, first-person scenes, persistent character memory, and autonomous building are **not implemented yet**.
