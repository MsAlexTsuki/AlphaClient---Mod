// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.Cosmetics.System.CosmeticType;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

/**
 * Cosmetics screen following the layout and visual language of AlphaModMenu.
 * The right-hand panel is reserved for the selected cosmetic preview.
 */
public final class CosmeticsMenuGui extends AlphaGuiScreen {
    private static final int BACK = 1;
    private static final int CATEGORY_BASE = 20;
    private static final ResourceLocation ALPHA_LOGO =
            new ResourceLocation("alphastaffmod", "textures/gui/alpha_client_logo.png");
    private static final int ACCENT = 0xFFFFD866;

    private final GuiScreen parent;
    private CosmeticType selectedType;
    private int panelLeft;
    private int panelTop;
    private int panelWidth;
    private int panelHeight;
    private int sidebarWidth;
    private int contentLeft;
    private int contentRight;
    private int previewLeft;

    public CosmeticsMenuGui(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();

        panelWidth = Math.min(460, Math.max(280, width - 20));
        panelHeight = Math.min(300, Math.max(210, height - 24));
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;

        sidebarWidth = 70;
        contentLeft = panelLeft + sidebarWidth + 10;
        contentRight = panelLeft + panelWidth - 190;
        previewLeft = contentRight + 8;

        buttonList.add(new AlphaMenuButton(BACK, panelLeft + panelWidth - 23,
                panelTop + 5, 16, 16, "X"));

        int categoryY = panelTop + 68;
        int categoryHeight = panelHeight < 250 ? 16 : 20;
        int categoryGap = panelHeight < 250 ? 2 : 3;
        buttonList.add(new AlphaMenuButton(CATEGORY_BASE, panelLeft + 5, categoryY,
                sidebarWidth - 10, categoryHeight, "ALL", selectedType == null));
        categoryY += categoryHeight + categoryGap;

        CosmeticType[] types = CosmeticType.values();
        for (int i = 0; i < types.length; i++) {
            CosmeticType type = types[i];
            buttonList.add(new AlphaMenuButton(CATEGORY_BASE + i + 1,
                    panelLeft + 5, categoryY, sidebarWidth - 10, categoryHeight,
                    getTypeLabel(type), selectedType == type));
            categoryY += categoryHeight + categoryGap;
        }
    }

    private static String getTypeLabel(CosmeticType type) {
        switch (type) {
            case CAPE: return "CAPES";
            case WINGS: return "WINGS";
            case HAT: return "HATS";
            case PARTICLE: return "PARTICLES";
            case AURA: return "AURAS";
            case TRAIL: return "TRAILS";
            default: return type.name();
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (button.id == BACK) {
            mc.displayGuiScreen(parent);
            return;
        }
        if (button.id == CATEGORY_BASE) {
            selectedType = null;
            initGui();
            return;
        }
        if (button.id > CATEGORY_BASE && button.id <= CATEGORY_BASE + CosmeticType.values().length) {
            selectedType = CosmeticType.values()[button.id - CATEGORY_BASE - 1];
            initGui();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        // Match AlphaModMenu: keep the world visible behind a dimmed, rounded menu.
        drawRect(0, 0, width, height, 0x18000000);

        int right = panelLeft + panelWidth;
        int bottom = panelTop + panelHeight;
        AlphaMenuRender.roundedRect(panelLeft + 2, panelTop + 3,
                right + 2, bottom + 3, 11, 0x55000000);
        AlphaMenuRender.roundedRect(panelLeft, panelTop,
                right, bottom, 11, 0xF20D1017);
        AlphaMenuRender.roundedOutline(panelLeft, panelTop,
                right, bottom, 11, 0x99515A68);
        AlphaMenuRender.roundedRect(panelLeft + 5, panelTop + 5,
                panelLeft + sidebarWidth - 5, bottom - 5, 8, 0xA9151922);
        AlphaMenuRender.roundedRect(panelLeft + sidebarWidth + 5, panelTop + 8,
                panelLeft + sidebarWidth + 6, bottom - 8, 1, 0x66515A68);

        // Main cosmetic list area and the dedicated preview area on the right.
        AlphaMenuRender.roundedRect(contentLeft, panelTop + 29,
                contentRight - 2, bottom - 9, 8, 0x55191D26);
        AlphaMenuRender.roundedRect(previewLeft, panelTop + 29,
                right - 9, bottom - 9, 8, 0x55191D26);

        mc.getTextureManager().bindTexture(ALPHA_LOGO);
        GlStateManager.color(1F, 1F, 1F, 1F);
        drawScaledCustomSizeModalRect(panelLeft + 18, panelTop + 8,
                0.0F, 0.0F, 1024, 1024, 34, 34, 1024.0F, 1024.0F);
        drawString(fontRendererObj, "Cosmetics",
                panelLeft + (sidebarWidth - fontRendererObj.getStringWidth("Cosmetics")) / 2,
                panelTop + 45, 0xFFF0F1F4);

        drawString(fontRendererObj, "COSMETIC TYPES",
                panelLeft + 10, panelTop + 58, 0xFFB8BDC8);

        String categoryTitle = selectedType == null ? "All cosmetics" : getTypeLabel(selectedType);
        drawString(fontRendererObj, categoryTitle,
                contentLeft + 4, panelTop + 10, ACCENT);

        drawString(fontRendererObj, "PREVIEW",
                previewLeft + 8, panelTop + 10, 0xFFB8BDC8);
        AlphaMenuRender.roundedRect(previewLeft + 8, panelTop + 34,
                right - 17, bottom - 38, 7, 0xAA11151D);
        AlphaMenuRender.roundedOutline(previewLeft + 8, panelTop + 34,
                right - 17, bottom - 38, 7, 0x66515A68);
        drawCenteredString(fontRendererObj, "No selection",
                previewLeft + (right - previewLeft - 9) / 2,
                panelTop + (panelHeight - 8) / 2, 0xFF8F96A3);
        drawString(fontRendererObj, "Select a cosmetic",
                previewLeft + 8, bottom - 27, 0xFFB8BDC8);

        String emptyMessage = selectedType == null
                ? "No cosmetics registered yet."
                : "No " + getTypeLabel(selectedType).toLowerCase(java.util.Locale.ROOT) + " registered yet.";
        drawCenteredString(fontRendererObj, emptyMessage,
                contentLeft + (contentRight - contentLeft - 2) / 2,
                panelTop + 94, 0xFFE6E8ED);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
