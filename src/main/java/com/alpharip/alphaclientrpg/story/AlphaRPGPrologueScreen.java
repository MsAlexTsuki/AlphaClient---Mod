package com.alpharip.alphaclientrpg.story;

import com.alpharip.alphaclientrpg.exploration.GovermentBuildingRPG;
import com.alpharip.alphaclientrpg.combat.AlphaRPGCombatScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;
import java.util.List;

/**
 * The opening story sequence, presented entirely inside Minecraft's GUI.
 * Story details are limited to the established AlphaClient RPG premise.
 */
public final class AlphaRPGPrologueScreen extends GuiScreen {
    private static final int BACK_BUTTON = 0;
    private static final int CONTINUE_BUTTON = 1;

    private static final int COLOR_BACKGROUND = 0xFF080D14;
    private static final int COLOR_PANEL = 0xF0141D29;
    private static final int COLOR_GOLD = 0xFFFFC83D;
    private static final int COLOR_TEXT = 0xFFF1F4F8;
    private static final int COLOR_MUTED = 0xFF9AA9BA;

    private final GuiScreen parent;
    private int sceneIndex;
    private boolean mycroftTrainingComplete;

    private static final StoryScene[] SCENES = {
            new StoryScene(
                    "THE SECRET PROJECT",
                    "Mycroft Holmes, Britain's Foreign Secretary, works with the British Government on a secret invention: time travel.",
                    "The technology is kept hidden from the outside world."
            ),
            new StoryScene(
                    "IN CUSTODY",
                    "You are a criminal. You have been arrested for knowingly possessing dangerous material.",
                    "Your arrest brings you inside a government building."
            ),
            new StoryScene(
                    "THE ESCAPE",
                    "You find a way to escape while still inside the government building.",
                    "As you move through the building, you discover something that was never meant to be found."
            ),
            new StoryScene(
                    "THE WATCH",
                    "You discover a watch containing the time-travel machine.",
                    "You steal it. The secret project is now in your hands."
            ),
            new StoryScene(
                    "THROUGH TIME",
                    "You activate the watch and travel through time.",
                    "The journey exposes you to supernatural events across different periods of history."
            ),
            new StoryScene(
                    "MYCROFT'S LESSON",
                    "Mycroft Holmes confronts you and demonstrates how combat works.",
                    "Learn the turn-based system: ATTACK to deal damage and DEFEND to reduce the next incoming hit. Faster combatants act first."
            )
    };

    public AlphaRPGPrologueScreen(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();

        int buttonY = height - 48;
        if (sceneIndex > 0) {
            buttonList.add(new GuiButton(BACK_BUTTON, 18, buttonY, 92, 24, "BACK"));
        }

        String continueLabel = sceneIndex == 2 ? "BEGIN ESCAPE"
                : sceneIndex == SCENES.length - 1
                ? (mycroftTrainingComplete ? "FINISH" : "TRAIN WITH MYCROFT")
                : "CONTINUE";
        buttonList.add(new GuiButton(CONTINUE_BUTTON, width - 122, buttonY,
                104, 24, continueLabel));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) {
            return;
        }

        if (button.id == BACK_BUTTON && sceneIndex > 0) {
            sceneIndex--;
            initGui();
        } else if (button.id == CONTINUE_BUTTON) {
            if (sceneIndex == 2) {
                mc.displayGuiScreen(new GovermentBuildingRPG(this));
            } else if (sceneIndex == SCENES.length - 1 && !mycroftTrainingComplete) {
                mc.displayGuiScreen(new AlphaRPGCombatScreen(this,
                        "Mycroft Holmes", 60, 4, 50, true));
            } else if (sceneIndex < SCENES.length - 1) {
                sceneIndex++;
                initGui();
            } else {
                mc.displayGuiScreen(parent);
            }
        }
    }

    public void continueAfterWatch() {
        sceneIndex = 3;
        initGui();
        mc.displayGuiScreen(this);
    }

    public void onMycroftTrainingComplete() {
        mycroftTrainingComplete = true;
        initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF0A111B, COLOR_BACKGROUND);

        drawRect(0, 0, width, 54, 0xF0101722);
        drawRect(0, 52, width, 54, COLOR_GOLD);
        drawString(fontRendererObj, "ALPHA CLIENT RPG", 20, 15, COLOR_TEXT);
        drawString(fontRendererObj, "PROLOGUE", 20, 31, COLOR_GOLD);

        int panelLeft = Math.max(20, width / 10);
        int panelRight = width - panelLeft;
        int panelTop = 82;
        int panelBottom = height - 68;

        drawRect(panelLeft, panelTop, panelRight, panelBottom, COLOR_PANEL);
        drawRect(panelLeft, panelTop, panelRight, panelTop + 3, COLOR_GOLD);

        StoryScene scene = SCENES[sceneIndex];
        drawString(fontRendererObj, scene.title, panelLeft + 22,
                panelTop + 24, COLOR_GOLD);

        int textWidth = Math.max(100, panelRight - panelLeft - 44);
        drawWrappedText(scene.body, panelLeft + 22, panelTop + 62,
                textWidth, COLOR_TEXT);
        drawWrappedText(scene.detail, panelLeft + 22, panelTop + 116,
                textWidth, COLOR_MUTED);

        drawString(fontRendererObj, "STORY " + (sceneIndex + 1) + " / " + SCENES.length,
                panelLeft + 22, panelBottom - 24, COLOR_MUTED);

        int progressWidth = Math.max(1, panelRight - panelLeft - 44);
        drawRect(panelLeft + 22, panelBottom - 12,
                panelLeft + 22 + progressWidth, panelBottom - 8, 0xFF293648);
        drawRect(panelLeft + 22, panelBottom - 12,
                panelLeft + 22 + progressWidth * (sceneIndex + 1) / SCENES.length,
                panelBottom - 8, COLOR_GOLD);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawWrappedText(String text, int x, int y, int width, int color) {
        List<String> lines = fontRendererObj.listFormattedStringToWidth(text, width);
        for (String line : lines) {
            drawString(fontRendererObj, line, x, y, color);
            y += fontRendererObj.FONT_HEIGHT + 5;
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1) {
            mc.displayGuiScreen(parent);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static final class StoryScene {
        private final String title;
        private final String body;
        private final String detail;

        private StoryScene(String title, String body, String detail) {
            this.title = title;
            this.body = body;
            this.detail = detail;
        }
    }
}
