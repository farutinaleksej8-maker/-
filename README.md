# Jenny AI Companion — Minecraft 1.12.2 Forge

## Current prototype features (0.2.x)
- Summonable Jenny entity: `/jenny spawn`.
- Follow and stay commands: `/jenny come`, `/jenny stay`.
- Right-click toggles follow/stay.
- Custom articulated ModelRenderer character with idle sway, head tracking, arm/leg walk cycles and hair sway.
- Starter wooden house blueprint: `/jenny house`.
- GitHub Actions build for Forge 1.12.2.

## Build
GitHub Actions uses Temurin Java 8 and Gradle 5.6.4 with ForgeGradle 3.0.200. Push to main or manually run the workflow, then download the JAR from Artifacts.

## Current limitations
The character currently uses cuboid ModelRenderer geometry and has no finished hand-painted texture yet. Natural-language AI, microphone speech recognition, text-to-speech, screenshot vision, persistent memory, richer animation states, first-person camera interactions and robust blueprint editing are not implemented yet.
