package com.alpharip.staffmod.blockguide;

import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.MinecraftForge;

/** Standalone block-information guide for Minecraft 1.8.9. */
public final class BlockGuide {
    public static final String NAME = "Block Guide";
    public static final String CATEGORY = "World";
    public static final boolean REQUIRES_SUPABASE = false;

    private final BlockGuideSettings settings = new BlockGuideSettings();
    private final BlockGuideStorage storage = new BlockGuideStorage();
    private final File settingsFile;
    private final BlockGuideDataProvider dataProvider = new BlockGuideDataProvider();
    private final BlockGuideRenderer renderer = new BlockGuideRenderer(settings);
    private final BlockGuideEventHandler eventHandler = new BlockGuideEventHandler(this, dataProvider, renderer);
    private boolean running;

    public BlockGuide() {
        File root = Minecraft.getMinecraft().mcDataDir == null ? new File(".") : Minecraft.getMinecraft().mcDataDir;
        settingsFile = new File(root, "config/alphaclient/block_guide.properties");
        storage.load(settingsFile, settings);
    }

    /** Registers the HUD overlay listener. Call explicitly from the owning module lifecycle. */
    public void start() {
        if (running) return;
        MinecraftForge.EVENT_BUS.register(eventHandler);
        running = true;
    }

    public void stop() {
        if (!running) return;
        MinecraftForge.EVENT_BUS.unregister(eventHandler);
        running = false;
        saveSettings();
    }

    public boolean isRunning() { return running; }
    public boolean isEnabled() { return settings.isEnabled(); }
    public BlockGuideSettings getSettings() { return settings; }
    public BlockGuideDataProvider getDataProvider() { return dataProvider; }

    public void openSettings(GuiScreen parent) {
        Minecraft.getMinecraft().displayGuiScreen(new BlockGuideGui(this, parent));
    }

    public void saveSettings() {
        storage.save(settingsFile, settings);
    }
}
