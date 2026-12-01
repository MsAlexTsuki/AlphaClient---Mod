package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.Cosmetics.System.EmoteController;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

import java.io.IOException;

/** Non-pausing radial selector. The wheel stays open only while its key is held. */
public final class EmoteWheelGui extends GuiScreen {
    private final KeyBinding holdKey;
    private int centerX;
    private int centerY;
    private int waveX;
    private int waveY;

    public EmoteWheelGui(KeyBinding holdKey) {
        this.holdKey = holdKey;
    }

    @Override
    public void initGui() {
        centerX = width / 2;
        centerY = height / 2;
        waveX = centerX;
        waveY = centerY - 76;
    }

    @Override
    public void updateScreen() {
        if (holdKey == null || !holdKey.isKeyDown()) {
            mc.displayGuiScreen(null);
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton != 0) return;
        int dx = mouseX - waveX;
        int dy = mouseY - waveY;
        if (dx * dx + dy * dy <= 34 * 34) {
            if (EmoteController.startWave()) mc.displayGuiScreen(null);
            return;
        }
        // Clicking outside the available emote cancels the wheel without playing anything.
        mc.displayGuiScreen(null);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == Keyboard.KEY_ESCAPE) {
            mc.displayGuiScreen(null);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0x52060910);

        drawCircle(centerX, centerY, 112, 0xD90D111A, GL11.GL_TRIANGLE_FAN);
        drawCircle(centerX, centerY, 112, 0xFF596273, GL11.GL_LINE_LOOP);
        drawCircle(centerX, centerY, 45, 0xE51A202C, GL11.GL_TRIANGLE_FAN);
        drawCircle(centerX, centerY, 45, 0xAAFFC83D, GL11.GL_LINE_LOOP);

        boolean hoveringWave = (mouseX - waveX) * (mouseX - waveX)
                + (mouseY - waveY) * (mouseY - waveY) <= 34 * 34;
        drawCircle(waveX, waveY, 34, hoveringWave ? 0xFFFFC83D : 0xE52A3445,
                GL11.GL_TRIANGLE_FAN);
        drawCircle(waveX, waveY, 34, 0xFFFFC83D, GL11.GL_LINE_LOOP);

        drawCenteredString(fontRendererObj, "EMOTES", centerX, centerY - 4, 0xFFFFFFFF);
        drawCenteredString(fontRendererObj, "WAVE", waveX, waveY - 4,
                hoveringWave ? 0xFF11151D : 0xFFFFFFFF);
        drawCenteredString(fontRendererObj, "CLICK TO PLAY", centerX, centerY + 126, 0xFFE0E4EC);
        drawCenteredString(fontRendererObj, "HOLD THE EMOTE KEY • RELEASE TO CLOSE",
                centerX, centerY + 140, 0xFF9BA4B4);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private static void drawCircle(int x, int y, int radius, int color, int mode) {
        float alpha = ((color >>> 24) & 255) / 255F;
        float red = ((color >>> 16) & 255) / 255F;
        float green = ((color >>> 8) & 255) / 255F;
        float blue = (color & 255) / 255F;
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(red, green, blue, alpha);
        GL11.glLineWidth(1.6F);
        GL11.glBegin(mode);
        if (mode == GL11.GL_TRIANGLE_FAN) GL11.glVertex2f(x, y);
        for (int i = 0; i <= 64; i++) {
            double angle = Math.PI * 2D * i / 64D;
            GL11.glVertex2d(x + Math.cos(angle) * radius, y + Math.sin(angle) * radius);
        }
        GL11.glEnd();
        GlStateManager.color(1F, 1F, 1F, 1F);
        GlStateManager.disableBlend();
        GlStateManager.enableTexture2D();
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
