package com.alpharip.staffmod.blockguide;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

/** Standalone settings screen for the Block Guide prototype. */
public final class BlockGuideGui extends GuiScreen {
    private final BlockGuide module;
    private final GuiScreen parent;
    private int left, top, panelWidth, panelHeight;

    public BlockGuideGui(BlockGuide module, GuiScreen parent) {
        this.module = module;
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        BlockGuideSettings s = module.getSettings();
        panelWidth = Math.min(340, Math.max(270, width - 16));
        panelHeight = 252;
        left = (width - panelWidth) / 2;
        top = (height - panelHeight) / 2;
        int x = left + 14, w = panelWidth - 28, y = top + 38;
        buttonList.add(toggle(1, x, y, w, "Module", s.isEnabled())); y += 22;
        buttonList.add(toggle(2, x, y, w, "Block name", s.isShowBlockName())); y += 22;
        buttonList.add(toggle(3, x, y, w, "Registry ID", s.isShowRegistryId())); y += 22;
        buttonList.add(toggle(4, x, y, w, "Hardness", s.isShowHardness())); y += 22;
        buttonList.add(toggle(5, x, y, w, "Required tool", s.isShowHarvestTool())); y += 22;
        buttonList.add(toggle(6, x, y, w, "Harvest level", s.isShowHarvestLevel())); y += 22;
        buttonList.add(toggle(7, x, y, w, "Can harvest", s.isShowHarvestability())); y += 22;
        buttonList.add(toggle(8, x, y, w, "Possible drops", s.isShowDrops()));
        buttonList.add(new GuiButton(9, left + panelWidth - 90, top + panelHeight - 26, 76, 18, "Done"));
    }

    private GuiButton toggle(int id, int x, int y, int w, String label, boolean enabled) {
        return new GuiButton(id, x, y, w, 20, label + ": " + (enabled ? "On" : "Off"));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        if (b == null) return;
        BlockGuideSettings s = module.getSettings();
        switch (b.id) {
            case 1: s.setEnabled(!s.isEnabled()); break;
            case 2: s.setShowBlockName(!s.isShowBlockName()); break;
            case 3: s.setShowRegistryId(!s.isShowRegistryId()); break;
            case 4: s.setShowHardness(!s.isShowHardness()); break;
            case 5: s.setShowHarvestTool(!s.isShowHarvestTool()); break;
            case 6: s.setShowHarvestLevel(!s.isShowHarvestLevel()); break;
            case 7: s.setShowHarvestability(!s.isShowHarvestability()); break;
            case 8: s.setShowDrops(!s.isShowDrops()); break;
            case 9: module.saveSettings(); mc.displayGuiScreen(parent); return;
            default: return;
        }
        initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(left, top, left + panelWidth, top + panelHeight, 0xF00B0D12);
        drawRect(left, top, left + panelWidth, top + 2, 0xFFFFC83D);
        drawString(fontRendererObj, "BLOCK GUIDE", left + 14, top + 13, 0xFFF2F3F5);
        drawString(fontRendererObj, "Information shown for the block under your crosshair", left + 14,
                top + panelHeight - 44, 0xFF9DA5B2);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1) { module.saveSettings(); mc.displayGuiScreen(parent); return; }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
