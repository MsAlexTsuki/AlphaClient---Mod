package com.alpharip.staffmod.SafeLogoutAdvisor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public final class SafeLogoutController {
    private final SafeLogoutAdvisorService service;
    public SafeLogoutController(SafeLogoutAdvisorService service) {
        if (service == null) throw new IllegalArgumentException("service");
        this.service = service;
    }
    public DisconnectDecision requestDisconnect(GuiScreen parent, DisconnectAction action) {
        if (action == null) throw new IllegalArgumentException("action");
        LogoutRiskSnapshot snapshot = service.assess(System.currentTimeMillis());
        if (!snapshot.hasRisk()) {
            action.disconnect();
            return DisconnectDecision.PROCEED;
        }
        Minecraft.getMinecraft().displayGuiScreen(new SafeLogoutConfirmationGui(parent, snapshot, action));
        return DisconnectDecision.CONFIRM_REQUIRED;
    }
}
