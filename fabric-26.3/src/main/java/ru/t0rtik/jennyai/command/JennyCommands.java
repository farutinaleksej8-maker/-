package ru.t0rtik.jennyai.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import ru.t0rtik.jennyai.entity.JennyEntities;
import ru.t0rtik.jennyai.entity.JennyEntity;

import java.util.List;
import java.util.function.Consumer;

public final class JennyCommands {
    private JennyCommands() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> registerCommands(dispatcher));
    }

    private static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("jenny")
                .then(Commands.literal("summon").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    ServerLevel level = serverLevel(player);
                    JennyEntity jenny = JennyEntities.JENNY.create(level, EntitySpawnReason.COMMAND);
                    if (jenny == null) {
                        player.sendSystemMessage(Component.literal("Jenny не смогла появиться в этом измерении."));
                        return 0;
                    }
                    jenny.setPos(player.getX() + 1.4, player.getY(), player.getZ() + 1.0);
                    jenny.follow(player);
                    level.addFreshEntity(jenny);
                    player.sendSystemMessage(Component.literal("§dJenny: §fЯ здесь, милый! ♥"));
                    return 1;
                }))
                .then(Commands.literal("come").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    return withJenny(player, j -> j.follow(player), "Иду к тебе!");
                }))
                .then(Commands.literal("stay").executes(ctx -> withJenny(ctx.getSource().getPlayerOrException(), JennyEntity::stay, "Останусь здесь.")))
                .then(Commands.literal("winter").executes(ctx -> outfit(ctx.getSource().getPlayerOrException(), 0, "Зимний комплект готов!")))
                .then(Commands.literal("beach").executes(ctx -> outfit(ctx.getSource().getPlayerOrException(), 1, "Пляжный образ — самое время к морю!")))
                .then(Commands.literal("boss").executes(ctx -> outfit(ctx.getSource().getPlayerOrException(), 2, "Деловой образ включён.")))
                .then(Commands.literal("lingerie").executes(ctx -> outfit(ctx.getSource().getPlayerOrException(), 3, "Новый вечерний образ ♥")))
                .then(Commands.literal("wave").executes(ctx -> emote(ctx.getSource().getPlayerOrException(), 1, "Привет-привет!")))
                .then(Commands.literal("heart").executes(ctx -> emote(ctx.getSource().getPlayerOrException(), 2, "Лови сердечко ♥")))
                .then(Commands.literal("hug").executes(ctx -> emote(ctx.getSource().getPlayerOrException(), 3, "Иди сюда, обниму!")))
                .then(Commands.literal("kiss").executes(ctx -> emote(ctx.getSource().getPlayerOrException(), 4, "Воздушный поцелуй тебе 😘")))
                .then(Commands.literal("dance").executes(ctx -> emote(ctx.getSource().getPlayerOrException(), 5, "Смотри, это для тебя!")))
                .then(Commands.literal("status").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    List<JennyEntity> entities = nearby(player);
                    player.sendSystemMessage(Component.literal(entities.isEmpty()
                            ? "Jenny сейчас не рядом. Напиши /jenny summon."
                            : "Jenny рядом: " + entities.size() + ". Я слежу за твоим здоровьем и окружением."));
                    return entities.size();
                }))
                .then(Commands.literal("help").executes(ctx -> {
                    ctx.getSource().sendSuccess(() -> Component.literal(
                            "§dJenny §7| /jenny summon, come, stay, winter, beach, boss, lingerie, wave, heart, hug, kiss, dance, status"), false);
                    return 1;
                }))
        );
    }

    private static int outfit(ServerPlayer player, int id, String line) {
        return withJenny(player, j -> j.setOutfit(id), line);
    }

    private static int emote(ServerPlayer player, int id, String line) {
        return withJenny(player, j -> j.playEmote(id), line);
    }

    private static int withJenny(ServerPlayer player, Consumer<JennyEntity> action, String line) {
        List<JennyEntity> list = nearby(player);
        if (list.isEmpty()) {
            player.sendSystemMessage(Component.literal("Jenny не рядом. Сначала напиши /jenny summon."));
            return 0;
        }
        for (JennyEntity jenny : list) action.accept(jenny);
        player.sendSystemMessage(Component.literal("§dJenny: §f" + line));
        return list.size();
    }

    private static List<JennyEntity> nearby(ServerPlayer player) {
        return serverLevel(player).getEntitiesOfClass(JennyEntity.class, player.getBoundingBox().inflate(64.0));
    }

    private static ServerLevel serverLevel(ServerPlayer player) {
        return (ServerLevel) player.level();
    }
}
