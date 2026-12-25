# Jenny AI Companion — Minecraft 1.12.2 Forge

## Current prototype (0.2.3)
- Summon Jenny: `/jenny spawn`.
- Follow/stay: `/jenny come`, `/jenny stay`; right-click also toggles follow/stay.
- Emotes: `/jenny wave`, `dance`, `heart`, `hug`, `bow`, `laugh`, `cheer`, `kiss`.
- Status: `/jenny status`; help: `/jenny help`.
- Starter wooden house: `/jenny house` (floor, walls, windows, lighting and raised roof ridge).
- Articulated ModelRenderer character with idle movement, head tracking, walk cycle, hair parts and eight emote states.
- Runtime-generated character texture, so the entity no longer depends on a missing PNG resource.
- GitHub Actions build for Forge 1.12.2.

## Build
GitHub Actions uses Temurin Java 8, Gradle 5.6.4 and ForgeGradle 3.0.200. Push to `main) or manually run **Build Jenny AI (Forge 1.12.2)**. Download `JennyAI-Forge-1.12.2-JAR` from the workflow run's Artifacts section.

## Install
Put `JennyAI-0.2.3.jar` into `.minecraft/mods` for Minecraft 1.12.2 Forge.

## Important limitations
This is an early playable mod prototype, not a finished replacement for the original Jenny Mod. The model still uses cuboid ModelRenderer geometry; the generated texture is a basic placeholder, not a high-detail smooth model. The emotes are procedural arm/head/body poses, not cinematic animation clips. Natural-language AI, microphone speech recognition, text-to-speech, screenshot vision, persistent conversation memory, first-person camera scenes, and a full build-planning assistant are not implemented yet.
