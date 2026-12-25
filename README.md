# Jenny AI Companion — Minecraft 1.12.2 Forge

This is an actively developing starter companion mod. It is not a port or copy of the original Jenny Mod.

## Implemented in 0.2.0
- Forge 1.12.2 mod entry point and entity registration.
- Summonable Jenny companion: `/jenny spawn`.
- Follow/stay commands: `/jenny come`, `/jenny stay`.
- Right-click toggles stay/follow.
- Custom articulated ModelRenderer model with idle sway, head tracking, arm and leg walk cycles, and hair sway.
- Starter wooden house blueprint: `/jenny house`.
- GitHub Actions build for Forge 1.12.2.

## In-game
Run `/jenny help` for commands. Jenny follows the player after spawning. Right-click her to toggle following.

## Build
GitHub Actions uses Temurin Java 8 and Gradle 4.10.3. Push to main or manually run the workflow. Download the JAR from the workflow Artifacts section.

## Not implemented yet
Natural-language LLM conversation, microphone speech recognition, text-to-speech, screenshot vision, persistent memory, advanced animation library, first-person scenes, custom HD texture art, and robust multi-blueprint construction are future work. The current model uses Minecraft ModelRenderer cuboids and needs a proper authored texture.
