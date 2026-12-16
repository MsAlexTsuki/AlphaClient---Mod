package com.alpharip.alphaclientrpg.story;

import com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterOneScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

/** Chapter title card shown after the prologue's Through Time scene. */
public final class AlphaRPGChapterTitleScreen extends GuiScreen {
    private final GuiScreen parent;

    public AlphaRPGChapterTitleScreen(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        buttonList.add(new GuiButton(1, width / 2 - 72, height - 58,
                144, 28, "BEGIN CHAPTER ONE"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button != null && button.id == 1) {
            mc.displayGuiScreen(new AlphaRPGChapterOneScreen(parent));
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF080D14, 0xFF172331);
        drawRect(0, height / 2 - 72, width, height / 2 + 72, 0xCC101A27);
        drawRect(0, height / 2 - 72, width, height / 2 - 68, 0xFFFFC83D);
        drawCenteredString(fontRendererObj, "ALPHA CLIENT RPG",
                width / 2, height / 2 - 42, 0xFF9AA9BA);
        drawCenteredString(fontRendererObj, "CHAPTER ONE",
                width / 2, height / 2 - 12, 0xFFFFC83D);
        drawCenteredString(fontRendererObj, "THE MAN WHO ESCAPES",
                width / 2, height / 2 + 13, 0xFFF1F4F8);
        drawCenteredString(fontRendererObj, "LONDON, 1980",
                width / 2, height / 2 + 43, 0xFF9AA9BA);
        super.drawScreen(mouseX, mouseY, partialTicks);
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
}
