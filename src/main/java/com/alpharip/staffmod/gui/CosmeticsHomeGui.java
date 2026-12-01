// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

/**
 * Entry screen that separates the full Cosmetics collection from account-owned items.
 */
public final class CosmeticsHomeGui extends AlphaGuiScreen {
    private static final int BACK = 1;
    private static final int ALL = 2;
    private static final int OWNED = 3;
    private static final ResourceLocation ALPHA_LOGO =
            new ResourceLocation("alphastaffmod", "textures/gui/alpha_client_logo.png");

    private final GuiScreen parent;
    private int panelLeft;
    private int panelTop;
    private int panelWidth;
    private int panelHeight;

    public CosmeticsHomeGui(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        panelWidth = Math.min(460, Math.max(300, width - 24));
        panelHeight = Math.min(230, Math.max(190, height - 24));
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;

        buttonList.add(new AlphaMenuButton(BACK, panelLeft + panelWidth - 23,
                panelTop + 6, 16, 16, "X"));

        int cardWidth = Math.min(176, (panelWidth - 48) / 2);
        int cardHeight = 58;
        int gap = 12;
        int cardsWidth = cardWidth * 2 + gap;
        int cardsLeft = panelLeft + (panelWidth - cardsWidth) / 2;
        int cardsTop = panelTop + 112;

        buttonList.add(new AlphaMenuButton(ALL, cardsLeft, cardsTop,
                cardWidth, cardHeight, "ALL COSMETICS", true));
        buttonList.add(new AlphaMenuButton(OWNED, cardsLeft + cardWidth + gap, cardsTop,
                cardWidth, cardHeight, "OWNED", true));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (button.id == BACK) {
            mc.displayGuiScreen(parent);
        } else if (button.id == ALL) {
            mc.displayGuiScreen(new CosmeticsMenuGui(this, false));
        } else if (button.id == OWNED) {
            mc.displayGuiScreen(new CosmeticsMenuGui(this, true));
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        int right = panelLeft + panelWidth;
        int bottom = panelTop + panelHeight;

        drawRect(0, 0, width, height, 0x18000000);
        AlphaMenuRender.roundedRect(panelLeft + 2, panelTop + 3,
                right + 2, bottom + 3, 11, 0x55000000);
        AlphaMenuRender.roundedRect(panelLeft, panelTop,
                right, bottom, 11, 0xF20D1017);
        AlphaMenuRender.roundedOutline(panelLeft, panelTop,
                right, bottom, 11, 0x99515A68);

        mc.getTextureManager().bindTexture(ALPHA_LOGO);
        GlStateManager.color(1F, 1F, 1F, 1F);
        drawScaledCustomSizeModalRect(panelLeft + 18, panelTop + 13,
                0F, 0F, 1024, 1024, 34, 34, 1024F, 1024F);

        drawCenteredString(fontRendererObj, "Cosmetics",
                panelLeft + panelWidth / 2, panelTop + 32, 0xFFF0F1F4);
        drawCenteredString(fontRendererObj, "Choose which collection you want to browse",
                panelLeft + panelWidth / 2, panelTop + 78, 0xFFB8BDC8);

        int cardWidth = Math.min(176, (panelWidth - 48) / 2);
        int gap = 12;
        int cardsWidth = cardWidth * 2 + gap;
        int cardsLeft = panelLeft + (panelWidth - cardsWidth) / 2;
        int cardsTop = panelTop + 112;

        drawCenteredString(fontRendererObj, "Browse every cosmetic in AlphaClient",
                cardsLeft + cardWidth / 2, cardsTop + 68, 0xFFB8BDC8);
        drawCenteredString(fontRendererObj, "Only cosmetics owned by your Alpha Account",
                cardsLeft + cardWidth + gap + cardWidth / 2, cardsTop + 68, 0xFFB8BDC8);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
