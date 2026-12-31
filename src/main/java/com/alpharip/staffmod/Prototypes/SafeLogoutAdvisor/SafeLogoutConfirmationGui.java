package com.alpharip.staffmod.SafeLogoutAdvisor;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public final class SafeLogoutConfirmationGui extends GuiScreen {
    private static final int CANCEL_ID = 0;
    private static final int PROCEED_ID = 1;
    private final GuiScreen parent;
    private final LogoutRiskSnapshot snapshot;
    private final DisconnectAction action;
    private int panelLeft, panelTop, panelRight, panelBottom;

    public SafeLogoutConfirmationGui(GuiScreen parent, LogoutRiskSnapshot snapshot, DisconnectAction action) {
        if (snapshot == null || action == null) throw new IllegalArgumentException("Snapshot and action required");
        this.parent = parent;
        this.snapshot = snapshot;
        this.action = action;
    }
    @Override public void initGui() {
        int panelWidth = Math.min(420, width - 24);
        int panelHeight = Math.min(240, height - 24);
        panelLeft = (width - panelWidth) / 2;
        panelRight = panelLeft + panelWidth;
        panelTop = (height - panelHeight) / 2;
        panelBottom = panelTop + panelHeight;
        buttonList.clear();
        buttonList.add(new GuiButton(CANCEL_ID, width / 2 - 105, panelBottom - 34, 100, 20, "CANCEL"));
        buttonList.add(new GuiButton(PROCEED_ID, width / 2 + 5, panelBottom - 34, 100, 20, "DISCONNECT"));
    }
    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == CANCEL_ID) {
            mc.displayGuiScreen(parent);
        } else if (button.id == PROCEED_ID) {
            mc.displayGuiScreen(null);
            action.disconnect();
        }
    }
    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(panelLeft, panelTop, panelRight, panelBottom, 0xF00D1017);
        drawRect(panelLeft, panelTop, panelRight, panelTop + 2, 0xFFFFC83D);
        drawCenteredString(fontRendererObj, "UNSAFE LOGOUT WARNING", width / 2, panelTop + 14, 0xFFFFC83D);
        drawCenteredString(fontRendererObj, "Disconnecting now may put you at risk.", width / 2, panelTop + 32, 0xFFF3F4F6);
        int y = panelTop + 62;
        for (LogoutRisk risk : snapshot.getRisks()) {
            drawString(fontRendererObj, "- " + risk.getType().getLabel(), panelLeft + 18, y, 0xFFFFC83D);
            y += 12;
            String detail = fontRendererObj.trimStringToWidth(risk.getDescription(), panelRight - panelLeft - 36);
            drawString(fontRendererObj, detail, panelLeft + 28, y, 0xFFB8BDC8);
            y += 22;
            if (y > panelBottom - 64) break;
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
    @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1) mc.displayGuiScreen(parent);
        else super.keyTyped(typedChar, keyCode);
    }
    @Override public boolean doesGuiPauseGame() { return false; }
}
