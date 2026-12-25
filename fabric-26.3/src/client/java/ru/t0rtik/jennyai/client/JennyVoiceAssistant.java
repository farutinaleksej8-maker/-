package ru.t0rtik.jennyai.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class JennyVoiceAssistant {
    private static final AtomicBoolean BUSY = new AtomicBoolean(false);
    private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor(r -> {
        Thread thread = new Thread(r, "Jenny-Voice-Assistant");
        thread.setDaemon(true);
        return thread;
    });

    private JennyVoiceAssistant() {}

    public static void listen(Minecraft client) {
        if (!BUSY.compareAndSet(false, true)) return;
        client.player.displayClientMessage(Component.literal("§dJenny: §fСлушаю тебя…"), true);

        String context = "Minecraft " + (client.level == null ? "" : client.level.dimension().location())
                + "; health=" + client.player.getHealth()
                + "; food=" + client.player.getFoodData().getFoodLevel()
                + "; position=" + client.player.blockPosition()
                + "; main_hand=" + client.player.getMainHandItem().getHoverName().getString();

        CompletableFuture.runAsync(() -> {
            try {
                Path config = FabricLoader.getInstance().getConfigDir().resolve("jennyai");
                Files.createDirectories(config);
                Path script = config.resolve("voice_bridge.py");
                try (InputStream input = JennyVoiceAssistant.class.getResourceAsStream("/voice_bridge.py")) {
                    if (input == null) throw new IllegalStateException("voice_bridge.py missing from mod resources");
                    Files.copy(input, script, StandardCopyOption.REPLACE_EXISTING);
                }

                String python = System.getenv().getOrDefault("JENNY_PYTHON", "python");
                ProcessBuilder builder = new ProcessBuilder(python, script.toString(), context);
                builder.redirectError(ProcessBuilder.Redirect.DISCARD);
                Process process = builder.start();
                String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
                int exit = process.waitFor();
                if (exit != 0) throw new IllegalStateException("voice helper exit code " + exit);

                JsonObject result = JsonParser.parseString(output.trim()).getAsJsonObject();
                String reply = result.has("reply") ? result.get("reply").getAsString() : "Я тебя услышала!";
                String command = result.has("command") ? result.get("command").getAsString() : "";

                client.execute(() -> {
                    if (client.player != null) {
                        client.player.displayClientMessage(Component.literal("§dJenny: §f" + reply), false);
                        if (command.matches("jenny (summon|come|stay|winter|beach|boss|lingerie|wave|heart|hug|kiss|dance|status)")) {
                            client.player.connection.sendCommand(command);
                        }
                    }
                });
            } catch (Exception exception) {
                String message = exception.getMessage() == null ? exception.getClass().getSimpleName() : exception.getMessage();
                client.execute(() -> {
                    if (client.player != null) {
                        client.player.displayClientMessage(Component.literal("§cJenny Voice: " + message), false);
                    }
                });
            } finally {
                BUSY.set(false);
            }
        }, EXECUTOR);
    }
}
