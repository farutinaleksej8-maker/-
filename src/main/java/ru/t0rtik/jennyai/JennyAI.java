package ru.t0rtik.jennyai;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;

@Mod(
    modid = JennyAI.MODID,
    name = JennyAI.NAME,
    version = JennyAI.VERSION,
    acceptedMinecraftVersions = "[1.12.2]"
)
public class JennyAI {
    public static final String MODID = "jennyai";
    public static final String NAME = "Jenny AI";
    public static final String VERSION = "0.1.0";

    @EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onServerStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandJenny());
    }
}
