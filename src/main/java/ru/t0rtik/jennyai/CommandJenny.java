package ru.t0rtik.jennyai;

import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class CommandJenny extends CommandBase {
    @Override public String getName() { return "jenny"; }
    @Override public String getUsage(ICommandSender sender) { return "/jenny <spawn|come|stay|house|wave|dance|heart|hug|bow|laugh|cheer|kiss|status|help>"; }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        if (!(sender instanceof EntityPlayer)) { sender.sendMessage(new TextComponentString("Команда доступна игроку.")); return; }
        EntityPlayer player = (EntityPlayer)sender;
        if (args.length == 0 || "help".equalsIgnoreCase(args[0]) || "помощь".equalsIgnoreCase(args[0])) {
            say(player, "Команды: spawn, come, stay, house, wave, dance, heart, hug, bow, laugh, cheer, kiss, status");
            return;
        }
        String action = args[0].toLowerCase();
        if ("spawn".equals(action) || "появись".equals(action)) {
            EntityJenny jenny = new EntityJenny(player.world);
            jenny.setPosition(player.posX + 1.5D, player.posY, player.posZ + 1.5D);
            jenny.setOwner(player);
            player.world.spawnEntity(jenny);
            say(player, "Привет! Я рядом. Нажми на меня, чтобы переключить следование.");
        } else if ("come".equals(action) || "иди".equals(action)) {
            for (EntityJenny j : nearby(player)) { j.setOwner(player); j.setStaying(false); }
            say(player, "Иду за тобой!");
        } else if ("stay".equals(action) || "стой".equals(action)) {
            for (EntityJenny j : nearby(player)) { j.setOwner(player); j.setStaying(true); j.getNavigator().clearPath(); }
            say(player, "Останусь здесь.");
        } else if ("wave".equals(action) || "помаши".equals(action)) {
            emote(player, 1, "Привет-привет!");
        } else if ("dance".equals(action) || "танцуй".equals(action)) {
            emote(player, 2, "Смотри, как я умею!");
        } else if ("heart".equals(action) || "сердечко".equals(action)) {
            emote(player, 3, "Лови сердечко!");
        } else if ("hug".equals(action) || "обними".equals(action)) {
            emote(player, 4, "Обнимашки!");
        } else if ("bow".equals(action) || "поклонись".equals(action)) {
            emote(player, 5, "Рада тебя видеть!");
        } else if ("laugh".equals(action) || "смейся".equals(action)) {
            emote(player, 6, "Ахаха!");
        } else if ("cheer".equals(action) || "ура".equals(action)) {
            emote(player, 7, "Ура! Получилось!");
        } else if ("kiss".equals(action) || "поцелуй".equals(action)) {
            emote(player, 8, "Лови воздушный поцелуй!");
        } else if ("status".equals(action) || "статус".equals(action)) {
            int count = nearby(player).size();
            say(player, count == 0 ? "Я пока не рядом. Напиши /jenny spawn." : "Я рядом! Компаньонов поблизости: " + count + ".");
        } else if ("house".equals(action) || "дом".equals(action) || "build".equals(action)) {
            buildStarterHouse(player);
        } else {
            say(player, "Пока не знаю эту команду. Напиши /jenny help.");
        }
    }

    private java.util.List<EntityJenny> nearby(EntityPlayer player) {
        return player.world.getEntitiesWithinAABB(EntityJenny.class, player.getEntityBoundingBox().grow(64));
    }

    private void emote(EntityPlayer player, int id, String line) {
        for (EntityJenny j : nearby(player)) { j.setOwner(player); j.setStaying(false); j.playAnimation(id); }
        say(player, line);
    }

    private void buildStarterHouse(EntityPlayer player) {
        World world = player.world;
        BlockPos origin = player.getPosition().offset(player.getHorizontalFacing(), 5);
        int radius = 3;
        IBlockState wall = Blocks.PLANKS.getStateFromMeta(0);
        IBlockState floor = Blocks.PLANKS.getStateFromMeta(0);
        IBlockState roof = Blocks.PLANKS.getStateFromMeta(1);
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                set(world, origin.add(x, 0, z), floor);
                boolean edge = Math.abs(x) == radius || Math.abs(z) == radius;
                for (int y = 1; y <= 3; y++) {
                    if (edge) {
                        boolean door = x == 0 && z == -radius && y <= 2;
                        boolean window = y == 2 && ((x == -radius && Math.abs(z) == 1) || (x == radius && Math.abs(z) == 1));
                        if (!door && !window) set(world, origin.add(x, y, z), wall);
                    }
                }
                set(world, origin.add(x, 4, z), roof);
            }
        }
        set(world, origin.add(0, 1, -radius), Blocks.AIR.getDefaultState());
        set(world, origin.add(0, 2, -radius), Blocks.AIR.getDefaultState());
        for (int z : new int[] {-1, 1}) {
            set(world, origin.add(-radius, 2, z), Blocks.GLASS.getDefaultState());
            set(world, origin.add(radius, 2, z), Blocks.GLASS.getDefaultState());
        }
        for (int x : new int[] {-2, 2}) {
            set(world, origin.add(x, 1, -2), Blocks.TORCH.getDefaultState());
            set(world, origin.add(x, 1, 2), Blocks.TORCH.getDefaultState());
        }
        for (int x = -radius; x <= radius; x++) set(world, origin.add(x, 5, 0), roof);
        say(player, "Готово! Домик с окнами, освещением и приподнятым коньком крыши.");
    }

    private void set(World world, BlockPos pos, IBlockState state) {
        if (world.isBlockLoaded(pos) && (world.isAirBlock(pos) || world.getBlockState(pos).getBlock().isReplaceable(world, pos))) {
            world.setBlockState(pos, state, 3);
        }
    }

    private void say(EntityPlayer player, String message) {
        player.sendMessage(new TextComponentString("§dJenny: §f" + message));
    }

    @Override public int getRequiredPermissionLevel() { return 0; }
}
