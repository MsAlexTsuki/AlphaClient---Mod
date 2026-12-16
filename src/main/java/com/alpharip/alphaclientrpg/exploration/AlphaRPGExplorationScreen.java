package com.alpharip.alphaclientrpg.exploration;

import com.alpharip.alphaclientrpg.story.AlphaRPGPrologueScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.io.IOException;

/**
 * Initial walkable escape-area prototype, rendered entirely inside Minecraft.
 * Interactions deliberately expose missing content instead of inventing story data.
 */
public final class AlphaRPGExplorationScreen extends GuiScreen {
    private static final int COLOR_GOLD = 0xFFFFC83D;
    private static final int COLOR_TEXT = 0xFFF1F4F8;
    private static final int COLOR_MUTED = 0xFF9AA9BA;

    private final AlphaRPGPrologueScreen parent;
    private int playerX = 2;
    private int playerY = 4;
    private String status = "WASD: move    Click an object when nearby to interact.";
    private Interactable selected;

    private static final Interactable[] OBJECTS = {
            new Interactable(InteractableType.NPC, 4, 3, "NPC"),
            new Interactable(InteractableType.ITEM, 10, 2, "ITEM"),
            new Interactable(InteractableType.CHEST, 11, 6, "CHEST"),
            new Interactable(InteractableType.EXIT, 13, 4, "EXIT")
    };

    public AlphaRPGExplorationScreen(AlphaRPGPrologueScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == Keyboard.KEY_ESCAPE) {
            mc.displayGuiScreen(parent);
            return;
        }

        int nextX = playerX;
        int nextY = playerY;
        if (keyCode == Keyboard.KEY_W) nextY--;
        else if (keyCode == Keyboard.KEY_S) nextY++;
        else if (keyCode == Keyboard.KEY_A) nextX--;
        else if (keyCode == Keyboard.KEY_D) nextX++;

        if (nextX != playerX || nextY != playerY) {
            if (isWalkable(nextX, nextY)) {
                playerX = nextX;
                playerY = nextY;
                selected = null;
                status = "WASD: move    Click an object when nearby to interact.";
            } else {
                status = "The way is blocked.";
            }
            return;
        }

        super.keyTyped(typedChar, keyCode);
    }

    private boolean isWalkable(int x, int y) {
        if (x <= 0 || y <= 0 || x >= 14 || y >= 8) return false;
        // Interior partition with one passage through the middle.
        if (x == 7 && y != 4) return false;
        return !(y == 5 && x >= 8 && x <= 11);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0) {
            int tileSize = getTileSize();
            int mapX = getMapX(tileSize);
            int mapY = getMapY(tileSize);
            for (Interactable object : OBJECTS) {
                int left = mapX + object.x * tileSize;
                int top = mapY + object.y * tileSize;
                if (mouseX >= left && mouseX < left + tileSize
                        && mouseY >= top && mouseY < top + tileSize) {
                    if (Math.abs(playerX - object.x) + Math.abs(playerY - object.y) > 3) {
                        selected = null;
                        status = "Move closer before interacting with " + object.label + ".";
                    } else if (object.type == InteractableType.EXIT) {
                        parent.continueAfterEscape();
                    } else {
                        selected = object;
                        status = interactionMessage(object);
                    }
                    return;
                }
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    private String interactionMessage(Interactable object) {
        switch (object.type) {
            case NPC:
                return "NPC selected. Dialogue content has not been implemented yet.";
            case ITEM:
                return "Item selected. Item data and pickup behavior have not been implemented yet.";
            case CHEST:
                return "Chest selected. Contents and opening behavior have not been implemented yet.";
            case EXIT:
                return "Exit selected. The next area has not been implemented yet.";
            default:
                return "Interaction unavailable.";
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF0A111B, 0xFF080D14);
        drawRect(0, 0, width, 48, 0xF0101722);
        drawRect(0, 46, width, 48, COLOR_GOLD);
        drawString(fontRendererObj, "THE GOVERNMENT BUILDING", 18, 12, COLOR_TEXT);
        drawString(fontRendererObj, "ESCAPE AREA — PLAYABLE MOVEMENT PROTOTYPE",
                18, 29, COLOR_MUTED);

        int tileSize = getTileSize();
        int mapX = getMapX(tileSize);
        int mapY = getMapY(tileSize);
        drawMap(mapX, mapY, tileSize);

        drawRect(16, height - 48, width - 16, height - 14, 0xF0141D29);
        drawString(fontRendererObj, status, 26, height - 36, selected == null ? COLOR_MUTED : COLOR_GOLD);
        drawString(fontRendererObj, "WASD MOVE  |  CLICK TO INTERACT  |  ESC BACK",
                26, height - 22, COLOR_TEXT);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawMap(int mapX, int mapY, int tileSize) {
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 15; x++) {
                int left = mapX + x * tileSize;
                int top = mapY + y * tileSize;
                boolean wall = x == 0 || y == 0 || x == 14 || y == 8
                        || (x == 7 && y != 4)
                        || (y == 5 && x >= 8 && x <= 11);
                int color = wall ? 0xFF394657 : ((x + y) % 2 == 0 ? 0xFF202D39 : 0xFF243442);
                drawRect(left, top, left + tileSize - 1, top + tileSize - 1, color);
            }
        }

        for (Interactable object : OBJECTS) {
            int left = mapX + object.x * tileSize;
            int top = mapY + object.y * tileSize;
            int color = object.type == InteractableType.NPC ? 0xFF4C8DB8
                    : object.type == InteractableType.ITEM ? 0xFF70A86B
                    : object.type == InteractableType.CHEST ? 0xFFB58A45 : COLOR_GOLD;
            drawRect(left + 5, top + 5, left + tileSize - 5, top + tileSize - 5, color);
            drawCenteredString(fontRendererObj, object.label,
                    left + tileSize / 2, top + tileSize + 2, COLOR_TEXT);
        }

        int playerLeft = mapX + playerX * tileSize;
        int playerTop = mapY + playerY * tileSize;
        drawRect(playerLeft + 5, playerTop + 4,
                playerLeft + tileSize - 5, playerTop + tileSize - 4, COLOR_GOLD);
        drawRect(playerLeft + 9, playerTop + 8,
                playerLeft + tileSize - 9, playerTop + tileSize - 8, 0xFF172231);
    }

    private int getTileSize() {
        return Math.max(16, Math.min(34, Math.min((width - 48) / 15, (height - 126) / 9)));
    }

    private int getMapX(int tileSize) {
        return (width - tileSize * 15) / 2;
    }

    private int getMapY(int tileSize) {
        return 62 + Math.max(0, (height - 126 - tileSize * 9) / 2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private enum InteractableType { NPC, ITEM, CHEST, EXIT }

    private static final class Interactable {
        private final InteractableType type;
        private final int x;
        private final int y;
        private final String label;

        private Interactable(InteractableType type, int x, int y, String label) {
            this.type = type;
            this.x = x;
            this.y = y;
            this.label = label;
        }
    }
}
