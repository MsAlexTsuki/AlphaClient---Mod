package com.alpharip.staffmod.prototypes.assisttracker;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public final class AssistTrackerGui extends GuiScreen {
    private final AssistTracker tracker;
    private String feedback = "";

    public AssistTrackerGui(AssistTracker tracker) {
        if (tracker == null) throw new IllegalArgumentException("tracker must not be null");
        this.tracker = tracker;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int x = width / 2 - 100;
        int y = height / 2;
        buttonList.add(new GuiButton(0, x, y - 64, 200, 20, "Add demo damage"));
        buttonList.add(new GuiButton(1, x, y - 38, 200, 20, "Resolve demo kill"));
        buttonList.add(new GuiButton(2, x, y - 12, 98, 20, "New session"));
        buttonList.add(new GuiButton(3, x + 102, y - 12, 98, 20, "Clear history"));
        buttonList.add(new GuiButton(4, x, y + 24, 200, 20, "Close"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0:
                tracker.getService().recordDamage(new DamageEvent(
                        "demo-victim", "PracticeTarget", "demo-assistant", "PracticePlayer",
                        4.0D, System.currentTimeMillis()));
                feedback = "Demo damage contribution recorded";
                break;
            case 1:
                AssistResult result = tracker.getService().resolveKill(
                        "demo-victim", "PracticeTarget", "demo-killer", System.currentTimeMillis());
                feedback = "Demo kill resolved: " + result.getAssistCount() + " assist(s)";
                break;
            case 2:
                tracker.getService().startNewSession();
                feedback = "New tracking session started";
                break;
            case 3:
                tracker.getService().clearHistory();
                feedback = "Local history cleared";
                break;
            case 4:
                mc.displayGuiScreen(null);
                break;
            default:
                break;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        AssistSnapshot snapshot = tracker.getGuiModel().snapshot();
        drawCenteredString(fontRendererObj, "ASSIST TRACKER", width / 2, height / 2 - 104, 0xFFC83D);
        drawCenteredString(fontRendererObj, "Tracked victims: " + snapshot.getTrackedVictims(),
                width / 2, height / 2 - 82, 0xAAAAAA);
        drawCenteredString(fontRendererObj, "Recorded assists: " + tracker.getService().getHistory().size(),
                width / 2, height / 2 - 42, 0xFFFFFF);
        drawCenteredString(fontRendererObj, tracker.getGuiModel().getRecentText(),
                width / 2, height / 2 + 54, 0xCCCCCC);
        if (!feedback.isEmpty())
            drawCenteredString(fontRendererObj, feedback, width / 2, height / 2 + 74, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
