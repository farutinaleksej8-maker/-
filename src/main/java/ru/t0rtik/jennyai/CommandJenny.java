package ru.t0rtik.jennyai;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

public class CommandJenny extends CommandBase {
    @Override
    public String getName() {
        return "jenny";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/jenny <привет|помощь>";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        if (args.length == 0 || "помощь".equalsIgnoreCase(args[0]) || "help".equalsIgnoreCase(args[0])) {
            sender.sendMessage(new TextComponentString("§dJenny AI: §fдоступные команды: /jenny привет, /jenny помощь"));
            return;
        }

        if ("привет".equalsIgnoreCase(args[0]) || "hello".equalsIgnoreCase(args[0])) {
            sender.sendMessage(new TextComponentString("§dJenny: §fПривет! Я пока базовая версия Jenny AI."));
            return;
        }

        sender.sendMessage(new TextComponentString("§dJenny: §fПока я не знаю эту команду. Напиши /jenny помощь."));
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}
