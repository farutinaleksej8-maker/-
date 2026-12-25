package ru.t0rtik.jennyai;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;

@Mod(modid = JennyAI.MODID, name = JennyAI.NAME, version = JennyAI.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class JennyAI {
    public static final String MODID = "jennyai";
    public static final String NAME = "Jenny AI Companion";
    public static final String VERSION = "0.2.0";

    @SidedProxy(clientSide = "ru.t0rtik.jennyai.ClientProxy", serverSide = "ru.t0rtik.jennyai.CommonProxy")
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        EntityRegistry.registerModEntity(new ResourceLocation(MODID, "jenny"), EntityJenny.class,
            "Jenny", 1, this, 64, 3, true, 0xD98A45, 0x6C3D91);
        proxy.preInit();
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
        proxy.init();
    }

    @EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandJenny());
    }
}
