package ru.t0rtik.jennyai;

import net.minecraft.block.Block;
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
    @Override public String getUsage(ICommandSender sender) { return "/jenny <spawn|come|stay|house|help>"; }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        if (!(sender instanceof EntityPlayer)) {
            sender.sendMessage(new TextComponentString("Команда доступна игроку."));
            return;
        }
        EntityPlayer player = (EntityPlayer)sender;
        if (args.length == 0 || "help".equalsIgnoreCase(args[0]) || "помощь".equalsIgnoreCase(args[0])) {
            say(player, "Команды: /jenny spawn, /jenny come, /jenny stay, /jenny house");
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
            for (EntityJenny j : player.world.getEntitiesWithinAABB(EntityJenny.class, player.getEntityBoundingBox().grow(64))) {
                j.setOwner(player);
                j.setStaying(false);
            }
            say(player, "Иду за тобой!");
        } else if ("stay".equals(action) || "стой".equals(action)) {
            for (EntityJenny j : player.world.getEntitiesWithinAABB(EntityJenny.class, player.getEntityBoundingBox().grow(64))) {
                j.setOwner(player);
                j.setStaying(true);
                j.getNavigator().clearPath();
            }
            say(player, "Останусь здесь.");
        } else if ("house".equals(action) || "дом".equals(action)) {
            buildStarterHouse(player);
        } else {
            say(player, "Пока не знаю эту команду. Напиши /jenny help.");
        }
    }

    private void buildStarterHouse(EntityPlayer player) {
        World world = player.world;
        BlockPos origin = player.getPosition().offset(player.getHorizontalFacing(), 5);
        int radius = 3;
        IBlockState wall = Blocks.OAK_PLANKS.getDefaultState();
        IBlockState floor = Blocks.OAK_PLANKS.getDefaultState();
        IBlockState roof = Blocks.SPRUCE_PLANKS.getDefaultState();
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
                if (Math.abs(x) <= radius && Math.abs(z) <= radius) set(world, origin.add(x, 4, z), roof);
            }
        }
        set(world, origin.add(0, 1, -radius), Blocks.AIR.getDefaultState());
        set(world, origin.add(0, 2, -radius), Blocks.AIR.getDefaultState());
        set(world, origin.add(-1, 1, -radius), Blocks.OAK_DOOR.getDefaultState());
        set(world, origin.add(-1, 2, -radius), Blocks.OAK_DOOR.getDefaultState());
        say(player, "Готово! Я построила небольшой деревянный дом. Это стартовый шаблон — дальше добавим выбор проектов.");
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
