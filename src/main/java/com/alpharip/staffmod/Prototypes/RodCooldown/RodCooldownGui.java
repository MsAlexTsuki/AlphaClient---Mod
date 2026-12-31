package com.alpharip.staffmod.prototypes.rodcooldown;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public final class RodCooldownGui extends GuiScreen {
    private final RodCooldown prototype;
    private String feedback = "";
    public RodCooldownGui(RodCooldown prototype) {
        if (prototype == null) throw new IllegalArgumentException("prototype must not be null");
        this.prototype = prototype;
    }
    @Override public void initGui() {
        buttonList.clear();
        int x = width / 2 - 100;
        int y = height / 2;
        buttonList.add(new GuiButton(0, x, y - 52, 200, 20, "Simulate rod cast"));
        buttonList.add(new GuiButton(1, x, y - 26, 200, 20, "Reset cooldown"));
        buttonList.add(new GuiButton(2, x, y, 200, 20, "Toggle HUD"));
        buttonList.add(new GuiButton(3, x, y + 34, 200, 20, "Close"));
    }
    @Override protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0:
                boolean started = prototype.onRodCast("GUI demonstration");
                feedback = started ? "Demo cast recorded" : "Demo cast rejected";
                break;
            case 1:
                prototype.getTracker().reset();
                feedback = "Cooldown reset";
                break;
            case 2:
                prototype.getConfig().setHudEnabled(!prototype.getConfig().isHudEnabled());
                feedback = "HUD " + (prototype.getConfig().isHudEnabled() ? "enabled" : "disabled");
                break;
            case 3:
                mc.displayGuiScreen(null);
                break;
            default: break;
        }
    }
    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        RodCooldownSnapshot snapshot = prototype.getGuiModel().snapshot();
        drawCenteredString(fontRendererObj, "ROD COOLDOWN", width / 2, height / 2 - 96, 0xFFC83D);
        drawCenteredString(fontRendererObj, "Status: " + RodCooldownFormatter.status(snapshot,
                prototype.getConfig().isShowMilliseconds()), width / 2, height / 2 - 76, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Configured duration: " +
                RodCooldownFormatter.format(prototype.getConfig().getCooldownMillis(), true),
                width / 2, height / 2 - 58, 0xAAAAAA);
        drawCenteredString(fontRendererObj, "Casts recorded: " + snapshot.getCastsRecorded(),
                width / 2, height / 2 + 68, 0xCCCCCC);
        drawCenteredString(fontRendererObj, "Latest: " + prototype.getGuiModel().getLatestContext(),
                width / 2, height / 2 + 84, 0xCCCCCC);
        if (!feedback.isEmpty()) drawCenteredString(fontRendererObj, feedback,
                width / 2, height / 2 + 102, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
    @Override public boolean doesGuiPauseGame() { return false; }
}
