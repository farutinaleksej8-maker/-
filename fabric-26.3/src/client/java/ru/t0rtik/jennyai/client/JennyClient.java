package ru.t0rtik.jennyai.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import ru.t0rtik.jennyai.JennyAI;
import ru.t0rtik.jennyai.client.render.JennyRenderer;
import ru.t0rtik.jennyai.entity.JennyEntities;

public final class JennyClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(JennyAI.MOD_ID, "main"));
    private static KeyMapping voiceKey;

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(JennyEntities.JENNY, JennyRenderer::new);
        voiceKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.jennyai.voice",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_V,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (voiceKey.consumeClick()) {
                if (client.player != null && client.level != null) {
                    JennyVoiceAssistant.listen(client);
                }
            }
        });
    }
}
