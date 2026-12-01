package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.Cosmetics.System.CosmeticDefinition;
import com.alpharip.staffmod.Cosmetics.System.CosmeticRegistry;
import com.alpharip.staffmod.Cosmetics.System.CosmeticType;
import com.alpharip.staffmod.Cosmetics.System.CosmeticsRuntime;
import com.alpharip.staffmod.Cosmetics.System.EmoteController;
import com.alpharip.staffmod.Cosmetics.System.EmoteWheelConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Non-pausing radial selector populated from the player's selected emote list. */
public final class EmoteWheelGui extends GuiScreen {
    private static final int SLOT_RADIUS = 30;
    private static final int WHEEL_RADIUS = 78;

    private final KeyBinding holdKey;
    private final List<CosmeticDefinition> wheelEmotes = new ArrayList<CosmeticDefinition>();
    private int centerX;
    private int centerY;

    public EmoteWheelGui(KeyBinding holdKey) {
        this.holdKey = holdKey;
        loadWheelEmotes();
    }

    private void loadWheelEmotes() {
        wheelEmotes.clear();
        CosmeticRegistry registry = CosmeticsRuntime.getInstance().getRegistry();
        if (registry == null) return;

        Set<String> selectedIds = EmoteWheelConfig.getSelectedEmoteIds();
        for (String id : selectedIds) {
            CosmeticDefinition definition = registry.get(id);
            if (definition != null && definition.getType() == CosmeticType.EMOTE) {
                wheelEmotes.add(definition);
            }
        }
    }

    @Override
    public void initGui() {
        centerX = width / 2;
        centerY = height / 2;
    }

    @Override
    public void updateScreen() {
        if (!isHoldKeyPhysicallyDown()) {
            mc.displayGuiScreen(null);
        }
    }

    /**
     * Minecraft clears KeyBinding's pressed state when opening a GUI.
     * Read the physical input state instead so the wheel remains open until
     * the user actually releases the configured keyboard or mouse button.
     */
    private boolean isHoldKeyPhysicallyDown() {
        if (holdKey == null) return false;

        int keyCode = holdKey.getKeyCode();
        if (keyCode < 0) {
            return Mouse.isButtonDown(keyCode + 100);
        }
        return keyCode > 0 && Keyboard.isKeyDown(keyCode);
    }

    private int getSlotRadius() {
        return wheelEmotes.size() > 8 ? 24 : SLOT_RADIUS;
    }

    private int getSlotX(int index) {
        double angle = -Math.PI / 2D + (Math.PI * 2D * index / Math.max(1, wheelEmotes.size()));
        return centerX + (int) Math.round(Math.cos(angle) * WHEEL_RADIUS);
    }

    private int getSlotY(int index) {
        double angle = -Math.PI / 2D + (Math.PI * 2D * index / Math.max(1, wheelEmotes.size()));
        return centerY + (int) Math.round(Math.sin(angle) * WHEEL_RADIUS);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton != 0) return;
        for (int i = 0; i < wheelEmotes.size(); i++) {
            int dx = mouseX - getSlotX(i);
            int dy = mouseY - getSlotY(i);
            int radius = getSlotRadius();
            if (dx * dx + dy * dy <= radius * radius) {
                if (EmoteController.startEmote(wheelEmotes.get(i).getId())) {
                    mc.displayGuiScreen(null);
                }
                return;
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0x52060910);

        drawCircle(centerX, centerY, 112, 0xD90D111A, GL11.GL_TRIANGLE_FAN);
        drawCircle(centerX, centerY, 112, 0xFF596273, GL11.GL_LINE_LOOP);
        drawCircle(centerX, centerY, 45, 0xE51A202C, GL11.GL_TRIANGLE_FAN);
        drawCircle(centerX, centerY, 45, 0xAAFFC83D, GL11.GL_LINE_LOOP);
        drawCenteredString(fontRendererObj, "EMOTES", centerX, centerY - 4, 0xFFFFFFFF);

        if (wheelEmotes.isEmpty()) {
            drawCenteredString(fontRendererObj, "NO EMOTES SELECTED", centerX, centerY + 126, 0xFFE0E4EC);
            drawCenteredString(fontRendererObj, "ADD EMOTES IN COSMETICS > OWNED", centerX, centerY + 140, 0xFF9BA4B4);
        } else {
            for (int i = 0; i < wheelEmotes.size(); i++) {
                int slotX = getSlotX(i);
                int slotY = getSlotY(i);
                int dx = mouseX - slotX;
                int dy = mouseY - slotY;
                boolean hovered = dx * dx + dy * dy <= SLOT_RADIUS * SLOT_RADIUS;
                int radius = getSlotRadius();
                drawCircle(slotX, slotY, radius, hovered ? 0xFFFFC83D : 0xE52A3445,
                        GL11.GL_TRIANGLE_FAN);
                drawCircle(slotX, slotY, radius, 0xFFFFC83D, GL11.GL_LINE_LOOP);
                String label = wheelEmotes.get(i).getDisplayName().toUpperCase(java.util.Locale.ROOT);
                if (label.length() > 10) label = label.substring(0, 9) + "...";
                drawCenteredString(fontRendererObj, label, slotX, slotY - 4,
                        hovered ? 0xFF11151D : 0xFFFFFFFF);
            }
            drawCenteredString(fontRendererObj, "CLICK AN EMOTE TO PLAY", centerX, centerY + 126, 0xFFE0E4EC);
            drawCenteredString(fontRendererObj, "HOLD THE EMOTE KEY • RELEASE TO CLOSE",
                    centerX, centerY + 140, 0xFF9BA4B4);
        }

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
