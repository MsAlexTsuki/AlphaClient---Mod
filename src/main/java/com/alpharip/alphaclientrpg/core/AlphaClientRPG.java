package com.alpharip.alphaclientrpg.core;

import com.alpharip.alphaclientrpg.gui.AlphaRPGScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

/**
 * Entry point for the standalone AlphaClient RPG sister mod.
 * AlphaClient is required; AlphaClient itself does not depend on this addon.
 */
@Mod(
        modid = AlphaClientRPG.MOD_ID,
        name = AlphaClientRPG.NAME,
        version = AlphaClientRPG.VERSION,
        dependencies = "required-after:alphaclient",
        clientSideOnly = true,
        acceptedMinecraftVersions = "[1.8.9]"
)
public final class AlphaClientRPG {
    public static final String MOD_ID = "alphaclientrpg";
    public static final String NAME = "AlphaClient RPG";
    public static final String VERSION = BuildInfo.VERSION;

    private static final Logger LOGGER = LogManager.getLogger(NAME);
    private KeyBinding openRpgKey;

    @Mod.EventHandler
    public void initialize(FMLInitializationEvent event) {
        openRpgKey = new KeyBinding("AlphaClient RPG: Open RPG",
                Keyboard.KEY_NONE, "AlphaClient RPG");
        ClientRegistry.registerKeyBinding(openRpgKey);
        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("{} {} initialized.", NAME, VERSION);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || openRpgKey == null || !openRpgKey.isPressed()) {
            return;
        }

        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft != null && minecraft.currentScreen == null) {
            minecraft.displayGuiScreen(new AlphaRPGScreen());
        }
    }
}
