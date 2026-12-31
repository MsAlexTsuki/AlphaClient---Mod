package com.alpharip.staffmod.prototypes.bowaccuracytracker;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public final class BowAccuracyGui extends GuiScreen {
    private final BowAccuracyTracker tracker;
    private String feedback = "";

    public BowAccuracyGui(BowAccuracyTracker tracker) {
        if (tracker == null) throw new IllegalArgumentException("tracker must not be null");
        this.tracker = tracker;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int x = width / 2 - 100;
        int y = height / 2 - 5;
        buttonList.add(new GuiButton(0, x, y - 70, 200, 20, "Start / New session"));
        buttonList.add(new GuiButton(1, x, y - 44, 98, 20, "Record hit"));
        buttonList.add(new GuiButton(2, x + 102, y - 44, 98, 20, "Record miss"));
        buttonList.add(new GuiButton(3, x, y - 18, 98, 20, "Undo last"));
        buttonList.add(new GuiButton(4, x + 102, y - 18, 98, 20, "Clear session"));
        buttonList.add(new GuiButton(5, x, y + 34, 98, 20, "Finish"));
        buttonList.add(new GuiButton(6, x + 102, y + 34, 98, 20, "Close"));
        updateButtons();
    }

    private void updateButtons() {
        BowAccuracySnapshot s = tracker.getService().snapshot();
        boolean active = s.isSessionActive();
        buttonList.get(1).enabled = active;
        buttonList.get(2).enabled = active;
        buttonList.get(3).enabled = active && s.getSummary().getShots() > 0;
        buttonList.get(4).enabled = active;
        buttonList.get(5).enabled = active;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (!button.enabled) return;
        switch (button.id) {
            case 0:
                tracker.getService().startSession();
                feedback = "New session started";
                break;
            case 1:
                feedback = tracker.getService().recordHit() ? "Hit recorded" : "Shot limit reached";
                break;
            case 2:
                feedback = tracker.getService().recordMiss() ? "Miss recorded" : "Shot limit reached";
                break;
            case 3:
                feedback = tracker.getService().undoLast() ? "Last shot removed" : "Nothing to undo";
                break;
            case 4:
                tracker.getService().clearCurrentSession();
                feedback = "Current session cleared";
                break;
            case 5:
                tracker.getService().finishSession();
                feedback = "Session saved to in-memory history";
                break;
            case 6:
                mc.displayGuiScreen(null);
                break;
            default:
                break;
        }
        updateButtons();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        BowAccuracyGuiModel model = tracker.getGuiModel();
        BowAccuracySummary s = tracker.getService().currentSummary();
        drawCenteredString(fontRendererObj, "BOW ACCURACY TRACKER", width / 2, height / 2 - 112, 0xFFC83D);
        drawCenteredString(fontRendererObj, model.getAccuracyText(), width / 2, height / 2 - 86, 0xFFFFFF);
        drawCenteredString(fontRendererObj, model.getRecordText(), width / 2, height / 2 - 62, 0xCCCCCC);
        drawCenteredString(fontRendererObj, model.getStreakText(), width / 2, height / 2 - 44, 0xAAAAAA);
        drawCenteredString(fontRendererObj, "Duration: " + BowAccuracyFormatter.duration(s.getDurationMillis()),
                width / 2, height / 2 + 12, 0xAAAAAA);
        drawCenteredString(fontRendererObj, "Saved sessions: " + tracker.getService().getHistory().size(),
                width / 2, height / 2 + 60, 0x999999);
        if (!feedback.isEmpty())
            drawCenteredString(fontRendererObj, feedback, width / 2, height / 2 + 78, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}