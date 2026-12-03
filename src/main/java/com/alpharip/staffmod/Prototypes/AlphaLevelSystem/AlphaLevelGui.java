package com.alpharip.staffmod.alphalevelsystem;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

/** Minecraft 1.8.9 preview screen for account level and challenge progress. */
public final class AlphaLevelGui extends GuiScreen {
    private static final int BACK_BUTTON = 1;
    private final GuiScreen parent;
    private final LevelSnapshot level;
    private final List<ChallengeProgress> challenges;

    public AlphaLevelGui(GuiScreen parent, LevelSnapshot level, List<ChallengeProgress> challenges) {
        this.parent = parent;
        this.level = level;
        this.challenges = challenges == null ? Collections.<ChallengeProgress>emptyList() : challenges;
    }

    @Override public void initGui() {
        buttonList.clear();
        buttonList.add(new GuiButton(BACK_BUTTON, width / 2 - 42, height - 28, 84, 20, "Back"));
    }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button != null && button.id == BACK_BUTTON) mc.displayGuiScreen(parent);
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        int left = Math.max(12, width / 2 - 190);
        int right = Math.min(width - 12, width / 2 + 190);
        int top = Math.max(12, height / 2 - 120);
        int bottom = Math.min(height - 36, top + 238);
        drawRect(left, top, right, bottom, 0xF00B0D12);
        drawRect(left, top, right, top + 2, 0xFFFFD866);
        drawCenteredString(fontRendererObj, "ALPHA LEVEL", width / 2, top + 10, 0xFFF2F3F5);

        if (level == null) {
            drawCenteredString(fontRendererObj, "No account progression data supplied.", width / 2, top + 54, 0xFF858D9B);
        } else {
            drawCenteredString(fontRendererObj, "LEVEL " + level.getLevel(), width / 2, top + 34, 0xFFFFD866);
            drawCenteredString(fontRendererObj, level.getTotalXp() + " TOTAL XP", width / 2, top + 49, 0xFFB8BDC8);
            if (level.isMaxLevel()) {
                drawCenteredString(fontRendererObj, "Maximum configured level", width / 2, top + 70, 0xFF858D9B);
            } else {
                String progress = level.getXpIntoLevel() + " / " + level.getXpForNextLevel() + " XP";
                drawCenteredString(fontRendererObj, progress, width / 2, top + 70, 0xFFB8BDC8);
                int barLeft = left + 36;
                int barRight = right - 36;
                int barY = top + 86;
                drawRect(barLeft, barY, barRight, barY + 6, 0xFF30343D);
                drawRect(barLeft, barY, barLeft + Math.max(1, (barRight - barLeft) * level.getProgressPercent() / 100), barY + 6, 0xFFFFD866);
            }
        }

        drawString(fontRendererObj, "CHALLENGES", left + 16, top + 108, 0xFFFFD866);
        int rowY = top + 125;
        int visible = Math.min(challenges.size(), Math.max(0, (bottom - rowY - 8) / 24));
        for (int i = 0; i < visible; i++) {
            ChallengeProgress challenge = challenges.get(i);
            String state = challenge.isCompleted() ? "COMPLETE" :
                    challenge.getProgress() + "/" + challenge.getDefinition().getTarget();
            drawString(fontRendererObj, challenge.getDefinition().getTitle(), left + 16, rowY, 0xFFE0E3E8);
            drawString(fontRendererObj, state, right - fontRendererObj.getStringWidth(state) - 16, rowY,
                    challenge.isCompleted() ? 0xFFFFD866 : 0xFF858D9B);
            rowY += 24;
        }
        if (challenges.isEmpty()) drawString(fontRendererObj, "Challenge definitions have not been configured.", left + 16, rowY, 0xFF858D9B);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override public boolean doesGuiPauseGame() { return false; }
}
