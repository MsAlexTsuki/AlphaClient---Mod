package com.alpharip.staffmod.blockguide;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;

/** Draws a compact WAILA-style information panel for the targeted block. */
public final class BlockGuideRenderer {
    private final BlockGuideSettings settings;
    public BlockGuideRenderer(BlockGuideSettings settings) { this.settings = settings; }

    public void render(BlockGuideSnapshot data, ScaledResolution resolution) {
        if (data == null || resolution == null) return;
        Minecraft mc = Minecraft.getMinecraft();
        FontRenderer font = mc.fontRendererObj;
        int x = settings.getXOffset();
        int y = settings.getYOffset();
        int width = Math.min(230, resolution.getScaledWidth() - x - 4);
        if (width < 110) return;

        int rows = 1;
        if (settings.isShowRegistryId()) rows++;
        if (settings.isShowHardness()) rows++;
        if (settings.isShowHarvestTool()) rows++;
        if (settings.isShowHarvestLevel()) rows++;
        if (settings.isShowHarvestability()) rows++;
        int shownDrops = settings.isShowDrops() ? Math.min(settings.getMaxDrops(), data.getDrops().size()) : 0;
        int height = 28 + rows * 11 + (shownDrops > 0 ? 14 + ((shownDrops + 2) / 3) * 20 : 0);

        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_COLOR_BUFFER_BIT | GL11.GL_CURRENT_BIT);
        try {
            drawRect(x, y, x + width, y + height, 0xE90B0D12);
            drawRect(x, y, x + width, y + 2, 0xFFFFC83D);
            int textY = y + 8;
            if (settings.isShowBlockName()) {
                font.drawString(trim(font, data.getDisplayName(), width - 16), x + 8, textY, 0xFFF4F5F7);
                textY += 12;
            }
            if (settings.isShowRegistryId()) {
                font.drawString(trim(font, data.getRegistryId(), width - 16), x + 8, textY, 0xFF9DA5B2); textY += 11;
            }
            if (settings.isShowHardness()) {
                line(font, x, textY, "Hardness", BlockGuideFormatter.hardness(data.getHardness()), width); textY += 11;
            }
            if (settings.isShowHarvestTool()) {
                line(font, x, textY, "Tool", BlockGuideFormatter.harvestTool(data.getHarvestTool()), width); textY += 11;
            }
            if (settings.isShowHarvestLevel()) {
                line(font, x, textY, "Tool level", BlockGuideFormatter.harvestLevel(data.getHarvestLevel()), width); textY += 11;
            }
            if (settings.isShowHarvestability()) {
                line(font, x, textY, "You can harvest", data.canHarvest() ? "Yes" : "No", width); textY += 11;
            }
            if (shownDrops > 0) {
                font.drawString("Possible drops", x + 8, textY + 1, 0xFFFFC83D);
                textY += 13;
                RenderItem itemRenderer = mc.getRenderItem();
                RenderHelper.enableGUIStandardItemLighting();
                for (int i = 0; i < shownDrops; i++) {
                    ItemStack stack = data.getDrops().get(i).getStack();
                    int ix = x + 8 + (i % 3) * 42;
                    int iy = textY + (i / 3) * 20;
                    itemRenderer.renderItemAndEffectIntoGUI(stack, ix, iy);
                    itemRenderer.renderItemOverlayIntoGUI(font, stack, ix, iy, null);
                }
                RenderHelper.disableStandardItemLighting();
            }
        } finally {
            GL11.glPopAttrib();
        }
    }

    private void line(FontRenderer font, int x, int y, String label, String value, int width) {
        font.drawString(label, x + 8, y, 0xFF9DA5B2);
        String safe = trim(font, value, width - 96);
        font.drawString(safe, x + width - 8 - font.getStringWidth(safe), y, 0xFFF4F5F7);
    }
    private String trim(FontRenderer font, String text, int maxWidth) {
        if (text == null) return "";
        return font.trimStringToWidth(text, Math.max(0, maxWidth));
    }
    private void drawRect(int left, int top, int right, int bottom, int color) {
        net.minecraft.client.gui.Gui.drawRect(left, top, right, bottom, color);
    }
}
