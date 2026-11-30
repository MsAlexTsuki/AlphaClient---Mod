// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

/**
 * Compact AlphaClient overlay opened with Right Control.
 * The game remains visible behind it and HUD elements can be dragged directly.
 */
public final class AlphaClientHomeMenu extends HudEditorGui {
    private static final int MODS = 900;
    private static final int CLANS = 901;
    private static final int RECORDING_STUDIO = 902;
    private static final int COSMETICS = 903;
    private static final ResourceLocation COSMETICS_ICON =
            new ResourceLocation("alphastaffmod", "textures/gui/cosmetics_menu_icon.png");
    private static final ResourceLocation LOGO =
            new ResourceLocation("alphastaffmod", "textures/gui/alpha_client_logo.png");
    private static final int ACCENT = 0xFFFFD866;

    private int modsX;
    private int modsY;
    private int modsWidth;
    private int modsHeight;

    public AlphaClientHomeMenu() {
        super(null);
    }

    @Override
    public void initGui() {
        super.initGui();
        buttonList.clear();
        modsWidth = Math.min(220, Math.max(150, width - 32));
        modsHeight = 30;
        modsX = (width - modsWidth) / 2;
        modsY = Math.max(84, height / 2 - 4);
        buttonList.add(new AlphaButton(MODS, modsX, modsY, modsWidth, modsHeight, "MODS", true));
        int iconStartX = (width - 62) / 2;
        int iconY = modsY + modsHeight + 7;
        buttonList.add(new ClanIconButton(CLANS, iconStartX, iconY));
        // Keep the Recording Studio and Cosmetics shortcuts together beside AlphaClans.
        buttonList.add(new RecordingStudioIconButton(RECORDING_STUDIO, iconStartX + 22, iconY));
        buttonList.add(new CosmeticsIconButton(COSMETICS, iconStartX + 44, iconY));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        // No opaque background: keep the live Minecraft world visible.
        int logoWidth = Math.min(170, Math.max(120, width - 32));
        int logoHeight = logoWidth;
        int logoX = (width - logoWidth) / 2;
        int logoY = Math.max(8, modsY - logoHeight - 28);

        Minecraft.getMinecraft().getTextureManager().bindTexture(LOGO);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableBlend();
        drawScaledCustomSizeModalRect(logoX, logoY, 0.0F, 0.0F, 1024, 1024,
                logoWidth, logoHeight, 1024.0F, 1024.0F);
        GlStateManager.disableBlend();

        // Parent editor renders the actual HUD previews and handles dragging/scaling.
        super.drawScreen(mouseX, mouseY, partialTicks);
        drawCenteredString(fontRendererObj, "DRAG HUD ELEMENTS TO MOVE", width / 2,
                height - 16, 0xBFFFFFFF);
    }

    /** Small, clean shield-and-members shortcut for AlphaClans. */
    private static final class ClanIconButton extends GuiButton {
        private static final int SIZE = 18;

        ClanIconButton(int id, int x, int y) {
            super(id, x, y, SIZE, SIZE, "");
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY) {
            if (!visible) return;
            hovered = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;

            int accent = hovered ? 0xFFFFD866 : 0xFFE6E8ED;
            // A restrained, nearly transparent hit area; no oversized panel.
            if (hovered) {
                drawRect(xPosition, yPosition, xPosition + width,
                        yPosition + height, 0x552A2D35);
            }

            // Compact shield silhouette.
            int x = xPosition + 4;
            int y = yPosition + 2;
            drawRect(x + 2, y, x + 10, y + 1, accent);
            drawRect(x + 1, y + 1, x + 11, y + 3, accent);
            drawRect(x, y + 3, x + 12, y + 8, accent);
            drawRect(x + 1, y + 8, x + 11, y + 10, accent);
            drawRect(x + 3, y + 10, x + 9, y + 12, accent);

            // Dark inset and two small member silhouettes.
            drawRect(x + 2, y + 2, x + 10, y + 8, 0xFF171A21);
            drawRect(x + 3, y + 3, x + 5, y + 5, accent);
            drawRect(x + 7, y + 3, x + 9, y + 5, accent);
            drawRect(x + 2, y + 6, x + 6, y + 7, accent);
            drawRect(x + 6, y + 6, x + 10, y + 7, accent);
        }
    }

    /** Compact camera-and-record indicator for the optional Recording Studio addon. */
    private static final class RecordingStudioIconButton extends GuiButton {
        private static final int SIZE = 18;

        RecordingStudioIconButton(int id, int x, int y) {
            super(id, x, y, SIZE, SIZE, "");
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY) {
            if (!visible) return;
            hovered = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;
            int accent = hovered ? 0xFFFFD866 : 0xFFE6E8ED;
            if (hovered) {
                drawRect(xPosition, yPosition, xPosition + width,
                        yPosition + height, 0x552A2D35);
            }

            // Pixel-art camera body, lens and recording indicator.
            int x = xPosition + 2;
            int y = yPosition + 4;
            drawRect(x + 1, y + 1, x + 10, y + 9, accent);
            drawRect(x + 3, y - 1, x + 7, y + 1, accent);
            drawRect(x + 11, y + 2, x + 15, y + 8, accent);
            drawRect(x + 3, y + 3, x + 8, y + 7, 0xFF171A21);
            drawRect(x + 4, y + 4, x + 7, y + 6, accent);
            drawRect(x + 12, y - 2, x + 15, y + 1, 0xFFFF5A5A);
        }
    }

    /** Small texture-backed shortcut for the Cosmetics menu. */
    private static final class CosmeticsIconButton extends GuiButton {
        CosmeticsIconButton(int id, int x, int y) {
            super(id, x, y, 18, 18, "");
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY) {
            if (!visible) return;
            hovered = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;
            if (hovered) {
                drawRect(xPosition, yPosition, xPosition + width,
                        yPosition + height, 0x552A2D35);
            }

            mc.getTextureManager().bindTexture(COSMETICS_ICON);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.enableBlend();
            // Preserve the source image's 2728:1280 aspect ratio inside the 18px hit area.
            drawScaledCustomSizeModalRect(xPosition + 1, yPosition + 5,
                    0.0F, 0.0F, 2728, 1280, 16, 8, 2728.0F, 1280.0F);
            GlStateManager.disableBlend();
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button != null && button.id == MODS) {
            Minecraft.getMinecraft().displayGuiScreen(new AlphaModMenu(this));
            return;
        }
        if (button != null && button.id == CLANS) {
            com.alpharip.staffmod.AlphaClans.AlphaClanService.INSTANCE.refresh();
            Minecraft.getMinecraft().displayGuiScreen(new com.alpharip.staffmod.AlphaClans.AlphaClansGui(this));
            return;
        }
        if (button != null && button.id == RECORDING_STUDIO) {
            RecordingStudioAddonBridge.open(Minecraft.getMinecraft());
            return;
        }
        if (button != null && button.id == COSMETICS) {
            Minecraft.getMinecraft().displayGuiScreen(new CosmeticsMenuGui(this));
            return;
        }
        super.actionPerformed(button);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
