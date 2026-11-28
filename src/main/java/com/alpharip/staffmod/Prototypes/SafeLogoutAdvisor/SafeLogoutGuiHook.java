package com.alpharip.staffmod.SafeLogoutAdvisor;
import net.minecraft.client.gui.GuiScreen;

/** Call this from the approved disconnect-button hook. This class does not install a Mixin or Forge hook itself. */
public final class SafeLogoutGuiHook {
    private final SafeLogoutController controller;
    public SafeLogoutGuiHook(SafeLogoutController controller) {
        if (controller == null) throw new IllegalArgumentException("controller");
        this.controller = controller;
    }
    public DisconnectDecision onDisconnectButton(GuiScreen currentScreen, DisconnectAction vanillaDisconnect) {
        return controller.requestDisconnect(currentScreen, vanillaDisconnect);
    }
}
