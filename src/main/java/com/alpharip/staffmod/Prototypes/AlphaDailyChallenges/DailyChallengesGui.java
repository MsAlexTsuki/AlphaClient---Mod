package com.alpharip.staffmod.prototypes.alphadailychallenges;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

/** Initial Minecraft 1.8.9 GUI. The caller must open it; no keybind/menu is registered. */
public final class DailyChallengesGui extends GuiScreen {
    private final AlphaDailyChallengesPrototype prototype;
    private GuiButton[] progressButtons = new GuiButton[3];
    private GuiButton closeButton;

    public DailyChallengesGui(AlphaDailyChallengesPrototype prototype) {
        this.prototype = DailyChallengeValidator.require(prototype, "prototype");
    }
    @Override
    public void initGui() {
        buttonList.clear();
        progressButtons = new GuiButton[3];
        int center = width / 2;
        for (int i = 0; i < progressButtons.length; i++) {
            progressButtons[i] = new GuiButton(10 + i, center + 112, height / 2 - 43 + i * 48, 86, 20, "+1 progress");
            buttonList.add(progressButtons[i]);
        }
        closeButton = new GuiButton(99, center - 50, height - 34, 100, 20, "Close");
        buttonList.add(closeButton);
        updateButtons();
    }
    private void updateButtons() {
        DailyChallengeSnapshot state = prototype.getGuiModel().snapshot();
        for (int i = 0; i < progressButtons.length; i++) {
            boolean available = i < state.getItems().size();
            progressButtons[i].visible = available;
            progressButtons[i].enabled = available && !"COMPLETED".equals(state.getItems().get(i).status);
        }
    }
    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 99) { mc.displayGuiScreen(null); return; }
        if (button.id >= 10 && button.id <= 12) {
            DailyChallengeSnapshot state = prototype.getGuiModel().snapshot();
            int index = button.id - 10;
            if (index < state.getItems().size()) {
                DailyChallengeSnapshot.Item item = state.getItems().get(index);
                prototype.getService().addProgress(item.id, 1);
            }
            updateButtons();
        }
    }
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        DailyChallengeSnapshot state = prototype.getGuiModel().snapshot();
        drawCenteredString(fontRendererObj, "ALPHA DAILY CHALLENGES", width / 2, 28, 0xFFC83D);
        drawCenteredString(fontRendererObj, prototype.getGuiModel().getDateText(), width / 2, 46, 0xCCCCCC);
        drawCenteredString(fontRendererObj, prototype.getGuiModel().getProgressText(), width / 2, 64, 0xFFFFFF);
        int left = width / 2 - 190;
        for (int i = 0; i < state.getItems().size(); i++) {
            DailyChallengeSnapshot.Item item = state.getItems().get(i);
            int y = height / 2 - 43 + i * 48;
            int color = "COMPLETED".equals(item.status) ? 0x55DD77 : 0xFFFFFF;
            drawString(fontRendererObj, item.title, left, y, color);
            drawString(fontRendererObj, item.description, left, y + 12, 0xBBBBBB);
            drawString(fontRendererObj, DailyChallengeFormatter.details(item) + " | " + DailyChallengeFormatter.status(item),
                    left, y + 25, 0x999999);
        }
        if (state.getItems().isEmpty()) drawCenteredString(fontRendererObj, "No challenges available", width / 2, height / 2, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
    @Override
    public boolean doesGuiPauseGame() { return false; }
}
