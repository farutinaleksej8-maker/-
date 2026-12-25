package ru.t0rtik.jennyai;

import net.fabricmc.api.ModInitializer;
import ru.t0rtik.jennyai.command.JennyCommands;
import ru.t0rtik.jennyai.entity.JennyEntities;

public final class JennyAI implements ModInitializer {
    public static final String MOD_ID = "jennyai";

    @Override
    public void onInitialize() {
        JennyEntities.register();
        JennyCommands.register();
    }
}
