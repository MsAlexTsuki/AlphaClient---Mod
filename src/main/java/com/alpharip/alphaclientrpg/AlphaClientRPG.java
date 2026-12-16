package com.alpharip.alphaclientrpg;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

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

    @Mod.EventHandler
    public void initialize(FMLInitializationEvent event) {
        LOGGER.info("{} {} initialized.", NAME, VERSION);
    }
}
