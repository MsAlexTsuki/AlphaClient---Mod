package com.alpharip.staffmod.Prototypes.PlayerPingViewer;

import com.alpharip.staffmod.Prototypes.PlayerPingViewer.config.PingViewerSettings;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.data.MinecraftPlayerPingSource;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.gui.GuiPlayerPingViewer;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic.PingViewController;
import net.minecraft.client.Minecraft;

/** Preserves the original local model API and exposes an unregistered viewer entry point. */
public final class PlayerPingViewer {
    private String playerName = "";
    private int pingMillis = -1;
    private long capturedAtMillis;

    public PlayerPingViewer() { }

    public void update(String playerName, int pingMillis, long capturedAtMillis) {
        this.playerName = playerName == null ? "" : playerName;
        this.pingMillis = pingMillis < 0 ? -1 : pingMillis;
        this.capturedAtMillis = capturedAtMillis;
    }

    public boolean hasPingValue() { return pingMillis >= 0; }
    public String getPlayerName() { return playerName; }
    public int getPingMillis() { return pingMillis; }
    public long getCapturedAtMillis() { return capturedAtMillis; }

    /** Call on the Minecraft client thread. This method registers nothing. */
    public static void open() {
        PingViewerSettings settings = PingViewerSettings.defaults();
        PingViewController controller = new PingViewController(
                new MinecraftPlayerPingSource(), settings);
        Minecraft.getMinecraft().displayGuiScreen(new GuiPlayerPingViewer(controller));
    }
}
