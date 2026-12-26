package com.alpharip.staffmod.prototypes.reactiontimetest;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

/**
 * Initial Minecraft 1.8.9 screen for the standalone prototype.
 * The owning module must open this screen; no menu or keybind is registered here.
 */
public final class ReactionTimeTestGui extends GuiScreen {
    private final ReactionTimeTest prototype;
    private GuiButton startButton;
    private GuiButton continueButton;
    private GuiButton cancelButton;
    private GuiButton closeButton;
    private String feedback = "";

    public ReactionTimeTestGui(ReactionTimeTest prototype) {
        if (prototype == null) throw new IllegalArgumentException("prototype must not be null");
        this.prototype = prototype;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int center = width / 2;
        startButton = new GuiButton(0, center - 100, height / 2 + 54, 200, 20, "Start session");
        continueButton = new GuiButton(1, center - 100, height / 2 + 54, 200, 20, "Continue");
        cancelButton = new GuiButton(2, center - 100, height / 2 + 78, 98, 20, "Cancel");
        closeButton = new GuiButton(3, center + 2, height / 2 + 78, 98, 20, "Close");
        buttonList.add(startButton);
        buttonList.add(continueButton);
        buttonList.add(cancelButton);
        buttonList.add(closeButton);
        updateButtons();
    }

    @Override
    public void updateScreen() {
        prototype.getService().tick();
        ReactionTimePhase phase = prototype.getService().snapshot().getPhase();
        if (phase == ReactionTimePhase.FINISHED) {
            try { prototype.getService().finishAndStore(); }
            catch (IllegalStateException ignored) { }
        }
        updateButtons();
    }

    private void updateButtons() {
        ReactionTimePhase phase = prototype.getService().snapshot().getPhase();
        if (startButton == null) return;
        startButton.visible = phase == ReactionTimePhase.IDLE || phase == ReactionTimePhase.CANCELLED
                || phase == ReactionTimePhase.FINISHED;
        continueButton.visible = phase == ReactionTimePhase.RESULT || phase == ReactionTimePhase.FALSE_START;
        cancelButton.visible = phase == ReactionTimePhase.WAITING || phase == ReactionTimePhase.READY
                || phase == ReactionTimePhase.RESULT || phase == ReactionTimePhase.FALSE_START;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (!button.enabled) return;
        if (button.id == 0) {
            prototype.getService().startSession();
            feedback = "Session started";
        } else if (button.id == 1) {
            prototype.getService().continueSession();
            feedback = "Next trial";
        } else if (button.id == 2) {
            prototype.getService().cancelSession();
            feedback = "Session cancelled";
        } else if (button.id == 3) {
            mc.displayGuiScreen(null);
        }
        updateButtons();
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        if (mouseButton != 0 || isOverButton(mouseX, mouseY)) return;
        ReactionTimePhase phase = prototype.getService().snapshot().getPhase();
        if (phase == ReactionTimePhase.WAITING || phase == ReactionTimePhase.READY) {
            long result = prototype.getService().press();
            feedback = result < 0L ? "False start or input not ready" : result + " ms";
            updateButtons();
        }
    }

    private boolean isOverButton(int x, int y) {
        for (Object value : buttonList) {
            GuiButton button = (GuiButton) value;
            if (button.visible && x >= button.xPosition && x < button.xPosition + button.width
                    && y >= button.yPosition && y < button.yPosition + button.height) return true;
        }
        return false;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        ReactionTimeGuiModel model = prototype.getGuiModel();
        ReactionTimeSnapshot state = model.snapshot();
        drawCenteredString(fontRendererObj, "REACTION TIME TEST", width / 2, height / 2 - 88, 0xFFC83D);
        drawCenteredString(fontRendererObj, model.getMainInstruction(), width / 2, height / 2 - 48,
                state.getPhase() == ReactionTimePhase.READY ? 0x55FF55 : 0xFFFFFF);
        drawCenteredString(fontRendererObj, model.getLastResultText(), width / 2, height / 2 - 20, 0xFFFFFF);
        drawCenteredString(fontRendererObj, model.getSummaryText(), width / 2, height / 2 + 12, 0xCCCCCC);
        drawCenteredString(fontRendererObj, "Elapsed: " + state.getElapsedMillis() + " ms", width / 2,
                height / 2 + 30, 0x999999);
        if (!feedback.isEmpty()) drawCenteredString(fontRendererObj, feedback, width / 2, height / 2 + 43, 0xAAAAAA);
        if (state.getPhase() == ReactionTimePhase.READY) {
            drawRect(width / 2 - 90, height / 2 - 8, width / 2 + 90, height / 2 + 5, 0xFF35B84A);
        } else if (state.getPhase() == ReactionTimePhase.WAITING) {
            drawRect(width / 2 - 90, height / 2 - 8, width / 2 + 90, height / 2 + 5, 0xFFB83A3A);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
