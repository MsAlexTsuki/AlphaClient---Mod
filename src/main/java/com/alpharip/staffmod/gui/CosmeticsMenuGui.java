// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

/** Entry screen for the AlphaClient Cosmetics menu. */
public final class CosmeticsMenuGui extends AlphaGuiScreen {
    private static final int BACK = 1;
    private final GuiScreen parent;
    private int panelLeft;
    private int panelTop;
    private int panelWidth;
    private int panelHeight;

    public CosmeticsMenuGui(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        panelWidth = Math.min(360, Math.max(260, width - 24));
        panelHeight = Math.min(210, Math.max(170, height - 24));
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;
        buttonList.add(new AlphaButton(BACK, panelLeft + panelWidth - 78,
                panelTop + panelHeight - 34, 64, 20, "BACK"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button != null && button.id == BACK) {
            mc.displayGuiScreen(parent);
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        AlphaMenuRender.roundedRect(panelLeft, panelTop,
                panelLeft + panelWidth, panelTop + panelHeight, 8.0F, 0xE8171B24);
        AlphaMenuRender.roundedOutline(panelLeft, panelTop,
                panelLeft + panelWidth, panelTop + panelHeight, 8.0F, 0x88FFD866);
        drawString(fontRendererObj, "COSMETICS", panelLeft + 18, panelTop + 16, 0xFFFFD866);
        drawCenteredString(fontRendererObj, "No cosmetics available yet.",
                width / 2, panelTop + 91, 0xFFE6E8ED);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
