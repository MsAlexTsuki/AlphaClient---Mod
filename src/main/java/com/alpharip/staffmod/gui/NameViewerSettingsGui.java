// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.config.AlphaClientConfig;
import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

/** Compact settings screen for Name Viewer and individual Apollo nametag lines. */
public final class NameViewerSettingsGui extends AlphaGuiScreen {
    private static final int BACK = 1;
    private static final int NAME_VIEWER_TOGGLE = 10;
    private static final int APOLLO_TOGGLE = 11;
    private static final int PLAYER_NAME = 20;
    private static final int FACTION_DTR = 21;
    private static final int HP = 22;
    private static final int CPS = 23;
    private static final int MS = 24;
    private final GuiScreen parent;
    private int left, top, right, bottom;

    public NameViewerSettingsGui(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        left = Math.max(12, width / 2 - 170);
        right = Math.min(width - 12, left + 340);
        top = Math.max(12, height / 2 - 112);
        bottom = Math.min(height - 12, top + 224);

        AlphaModule nameViewer = AlphaModuleRegistry.find("name-viewer");
        boolean nameViewerEnabled = nameViewer != null && nameViewer.isEnabled();
        boolean nameViewerAvailable = nameViewer != null
                && nameViewer.isImplemented() && nameViewer.isUnlocked();

        buttonList.add(new ApolloLineToggle(NAME_VIEWER_TOGGLE, left + 12, top + 42,
                right - left - 24, 20, "Name Viewer", nameViewerEnabled, nameViewerAvailable));
        buttonList.add(new ApolloLineToggle(APOLLO_TOGGLE, left + 12, top + 65,
                right - left - 24, 20, "Apollo Nametags",
                AlphaClientConfig.isApolloNametagsEnabled(), true));

        int columnWidth = (right - left - 32) / 2;
        int firstColumn = left + 12;
        int secondColumn = firstColumn + columnWidth + 8;
        int rowOne = top + 100;
        int rowTwo = top + 128;
        int rowThree = top + 156;

        buttonList.add(new ApolloLineToggle(PLAYER_NAME, firstColumn, rowOne,
                columnWidth, 20, "Player Name", AlphaClientConfig.isApolloNametagLineEnabled(0), true));
        buttonList.add(new ApolloLineToggle(FACTION_DTR, secondColumn, rowOne,
                columnWidth, 20, "Faction / DTR", AlphaClientConfig.isApolloNametagLineEnabled(1), true));
        buttonList.add(new ApolloLineToggle(HP, firstColumn, rowTwo,
                columnWidth, 20, "HP", AlphaClientConfig.isApolloNametagLineEnabled(2), true));
        buttonList.add(new ApolloLineToggle(CPS, secondColumn, rowTwo,
                columnWidth, 20, "CPS", AlphaClientConfig.isApolloNametagLineEnabled(3), true));
        buttonList.add(new ApolloLineToggle(MS, firstColumn, rowThree,
                columnWidth, 20, "MS", AlphaClientConfig.isApolloNametagLineEnabled(4), true));

        buttonList.add(new AlphaSettingsButton(BACK, left + 12, bottom - 27, 70, 18, "BACK"));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0x18000000);
        AlphaSettingsRender.drawPanel(left, top, right, bottom);
        drawCenteredString(fontRendererObj, "APOLLO SETTINGS", width / 2, top + 16, 0xFFF3F4F6);
        drawCenteredString(fontRendererObj, "Choose which server-provided nametag lines are visible.",
                width / 2, top + 29, 0xFFB8BDC8);
        drawString(fontRendererObj, "NAMETAG LINES", left + 14, top + 89, 0xFFB8BDC8);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (button.id == BACK) {
            mc.displayGuiScreen(parent);
            return;
        }
        if (button.id == NAME_VIEWER_TOGGLE) {
            AlphaModule module = AlphaModuleRegistry.find("name-viewer");
            if (module != null && module.isImplemented() && module.isUnlocked()) {
                module.setEnabled(!module.isEnabled());
            }
        } else if (button.id == APOLLO_TOGGLE) {
            AlphaClientConfig.setApolloNametagsEnabled(!AlphaClientConfig.isApolloNametagsEnabled());
        } else if (button.id >= PLAYER_NAME && button.id <= MS) {
            int lineIndex = button.id - PLAYER_NAME;
            AlphaClientConfig.setApolloNametagLineEnabled(lineIndex,
                    !AlphaClientConfig.isApolloNametagLineEnabled(lineIndex));
        }
        initGui();
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    /** Small horizontal switch control used by the compact Apollo settings layout. */
    private static final class ApolloLineToggle extends GuiButton {
        private final String label;
        private final boolean active;

        private ApolloLineToggle(int id, int x, int y, int width, int height,
                                  String label, boolean active, boolean enabled) {
            super(id, x, y, width, height, "");
            this.label = label;
            this.active = active;
            this.enabled = enabled;
        }

        @Override
        public void drawButton(Minecraft minecraft, int mouseX, int mouseY) {
            if (!visible || minecraft == null || minecraft.fontRendererObj == null) return;
            hovered = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;

            int labelColor = !enabled ? 0xFF777F8D : (hovered ? 0xFFFFD866 : 0xFFE6E8ED);
            minecraft.fontRendererObj.drawString(label, xPosition + 7,
                    yPosition + (height - 8) / 2, labelColor);

            int trackX = xPosition + width - 32;
            int trackY = yPosition + (height - 12) / 2;
            int trackColor = !enabled ? 0xFF30343C
                    : (active ? 0xFFD6A83E : 0xFF343A45);
            AlphaMenuRender.roundedRect(trackX, trackY, trackX + 25, trackY + 12, 6.0F, trackColor);
            AlphaMenuRender.roundedOutline(trackX, trackY, trackX + 25, trackY + 12,
                    6.0F, active && enabled ? 0xFFFFD866 : 0x66515A68);

            int knobX = active ? trackX + 14 : trackX + 3;
            int knobColor = enabled ? 0xFFF4F5F7 : 0xFF858B95;
            AlphaMenuRender.roundedRect(knobX, trackY + 2, knobX + 8, trackY + 10, 4.0F, knobColor);
        }
    }
}