package com.alpharip.alphaclientrpg.exploration;

import com.alpharip.alphaclientrpg.story.AlphaRPGPrologueScreen;
import com.alpharip.alphaclientrpg.combat.AlphaRPGCombatScreen;
import com.alpharip.alphaclientrpg.combat.AlphaRPGEnemy;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.io.IOException;
import java.util.Arrays;

/**
 * Top-down, walkable government-building map for the opening watch search.
 * The player explores rooms and searches nearby furniture to find the watch.
 */
public final class GovermentBuildingRPG extends GuiScreen {
    private static final int MAP_WIDTH = 32;
    private static final int MAP_HEIGHT = 20;

    private static final int COLOR_GOLD = 0xFFFFC83D;
    private static final int COLOR_TEXT = 0xFFF1F4F8;
    private static final int COLOR_MUTED = 0xFF9AA9BA;
    private static final int TAKE_WATCH_BUTTON = 1;

    private final AlphaRPGPrologueScreen parent;
    private final char[][] map = createMap();

    private int playerX = 4;
    private int playerY = 4;
    private int movementCooldown;
    private int stepsSinceEncounter;
    private static final AlphaRPGEncounterRegion ENCOUNTER_REGION =
            new AlphaRPGEncounterRegion("Government Building", 5, 10,
                    Arrays.asList(new AlphaRPGEnemy(
                            "Government Guard", 45, 5, 8, 35, 1)));
    private boolean watchFound;
    private boolean mycroftDefeated;
    private String status = "Find the hidden watch. Explore the building and speak to staff.";

    private static final BuildingNPC[] NPCS = {
            new BuildingNPC(5, 3, "SECURITY GUARD",
                    "You are not supposed to be here. Return to the holding area."),
            new BuildingNPC(25, 3, "RECORDS CLERK",
                    "These records are restricted. I cannot let visitors search them."),
            new BuildingNPC(4, 14, "OFFICE ASSISTANT",
                    "The building is under strict security. Please keep moving."),
            new BuildingNPC(14, 14, "SECURITY OFFICER",
                    "This section is restricted. I have orders to keep it clear."),
            new BuildingNPC(25, 14, "RESEARCHER",
                    "I cannot discuss the work being carried out in this department.")
    };

    private static final SearchSpot[] SEARCH_SPOTS = {
            new SearchSpot(25, 4, "ARCHIVE CABINET", false),
            new SearchSpot(4, 15, "OFFICE DESK", false),
            new SearchSpot(15, 15, "SECURITY LOCKER", false),
            new SearchSpot(26, 15, "RESEARCH CABINET", true)
    };

    public GovermentBuildingRPG(AlphaRPGPrologueScreen parent) {
        this.parent = parent;
    }

    public void onMycroftDefeated() {
        mycroftDefeated = true;
        watchFound = true;
        status = "Mycroft is defeated. Take the watch from the Research cabinet.";
        initGui();
    }

    private static char[][] createMap() {
        char[][] result = new char[MAP_HEIGHT][MAP_WIDTH];
        for (int y = 0; y < MAP_HEIGHT; y++) {
            for (int x = 0; x < MAP_WIDTH; x++) {
                result[y][x] = '#';
            }
        }

        carveRoom(result, 2, 2, 7, 6);       // Holding area
        carveRoom(result, 23, 2, 29, 6);     // Records
        carveRoom(result, 2, 13, 7, 17);     // Offices
        carveRoom(result, 12, 13, 18, 17);   // Security
        carveRoom(result, 23, 13, 29, 17);   // Research
        carveRoom(result, 8, 8, 26, 10);     // Main corridor

        carveVertical(result, 8, 4, 8);
        carveHorizontal(result, 22, 26, 8);
        carveVertical(result, 26, 7, 8);
        carveVertical(result, 8, 10, 13);
        carveVertical(result, 15, 10, 13);
        carveVertical(result, 23, 10, 13);

        return result;
    }

    private static void carveRoom(char[][] map, int left, int top, int right, int bottom) {
        for (int y = top; y <= bottom; y++) {
            for (int x = left; x <= right; x++) {
                map[y][x] = '.';
            }
        }
    }

    private static void carveVertical(char[][] map, int x, int top, int bottom) {
        for (int y = Math.min(top, bottom); y <= Math.max(top, bottom); y++) {
            map[y][x] = '.';
        }
    }

    private static void carveHorizontal(char[][] map, int left, int right, int y) {
        for (int x = Math.min(left, right); x <= Math.max(left, right); x++) {
            map[y][x] = '.';
        }
    }

    @Override
    public void initGui() {
        buttonList.clear();
        if (watchFound) {
            buttonList.add(new GuiButton(TAKE_WATCH_BUTTON,
                    width - 150, height - 42, 132, 24, "TAKE THE WATCH"));
        }
    }

    @Override
    public void updateScreen() {
        super.updateScreen();

        boolean moved = false;
        if (movementCooldown > 0) {
            movementCooldown--;
        }

        if (movementCooldown == 0) {
            if (Keyboard.isKeyDown(Keyboard.KEY_W) || Keyboard.isKeyDown(Keyboard.KEY_UP)) {
                moved = movePlayer(0, -1);
            } else if (Keyboard.isKeyDown(Keyboard.KEY_S) || Keyboard.isKeyDown(Keyboard.KEY_DOWN)) {
                moved = movePlayer(0, 1);
            } else if (Keyboard.isKeyDown(Keyboard.KEY_A) || Keyboard.isKeyDown(Keyboard.KEY_LEFT)) {
                moved = movePlayer(-1, 0);
            } else if (Keyboard.isKeyDown(Keyboard.KEY_D) || Keyboard.isKeyDown(Keyboard.KEY_RIGHT)) {
                moved = movePlayer(1, 0);
            }
            if (moved) {
                movementCooldown = 4;
                checkForRandomGuardEncounter();
            }
        }
    }

    private void checkForRandomGuardEncounter() {
        stepsSinceEncounter++;
        AlphaRPGEnemy enemy = ENCOUNTER_REGION.rollEncounter(stepsSinceEncounter);
        if (enemy == null) {
            return;
        }

        stepsSinceEncounter = 0;
        status = "A government guard has spotted you!";
        mc.displayGuiScreen(new AlphaRPGCombatScreen(this, enemy));
    }

    private boolean movePlayer(int dx, int dy) {
        int nextX = playerX + dx;
        int nextY = playerY + dy;
        if (nextX < 0 || nextY < 0 || nextX >= MAP_WIDTH || nextY >= MAP_HEIGHT
                || map[nextY][nextX] == '#' || isFurniture(nextX, nextY)
                || isNPC(nextX, nextY)) {
            return false;
        }

        playerX = nextX;
        playerY = nextY;
        status = watchFound
                ? "The watch is in your possession. Take it to continue."
                : "Search the rooms for the hidden watch.";
        return true;
    }

    private boolean isNPC(int x, int y) {
        for (BuildingNPC npc : NPCS) {
            if (npc.x == x && npc.y == y) {
                return true;
            }
        }
        return false;
    }

    private boolean isFurniture(int x, int y) {
        for (SearchSpot spot : SEARCH_SPOTS) {
            if (spot.x == x && spot.y == y) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == Keyboard.KEY_ESCAPE) {
            mc.displayGuiScreen(parent);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button != null && button.id == TAKE_WATCH_BUTTON && watchFound) {
            parent.continueAfterWatch();
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0) {
            int tileSize = getTileSize();
            int mapX = getMapX(tileSize);
            int mapY = getMapY(tileSize);
            int tileX = (mouseX - mapX) / tileSize;
            int tileY = (mouseY - mapY) / tileSize;

            if (mouseX >= mapX && mouseY >= mapY
                    && tileX >= 0 && tileY >= 0
                    && tileX < MAP_WIDTH && tileY < MAP_HEIGHT) {
                for (BuildingNPC npc : NPCS) {
                    if (npc.x == tileX && npc.y == tileY) {
                        if (Math.abs(playerX - npc.x) + Math.abs(playerY - npc.y) > 2) {
                            status = "Move closer to speak to the " + npc.name.toLowerCase() + ".";
                        } else {
                            status = npc.name + ": " + npc.dialogue;
                        }
                        return;
                    }
                }

                for (SearchSpot spot : SEARCH_SPOTS) {
                    if (spot.x == tileX && spot.y == tileY) {
                        if (Math.abs(playerX - spot.x) + Math.abs(playerY - spot.y) > 2) {
                            status = "Move closer to search the " + spot.label.toLowerCase() + ".";
                        } else if (spot.containsWatch) {
                            if (!mycroftDefeated) {
                                status = "Mycroft Holmes has caught you in the Research department!";
                                mc.displayGuiScreen(new AlphaRPGCombatScreen(this,
                                        "Mycroft Holmes", 60, 4, 50, true));
                            } else {
                                watchFound = true;
                                status = "You found the watch. Take it to continue.";
                                initGui();
                            }
                        } else {
                            status = "You searched the " + spot.label.toLowerCase()
                                    + ". Nothing useful was inside.";
                        }
                        return;
                    }
                }
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF0A111B, 0xFF080D14);
        drawRect(0, 0, width, 48, 0xF0101722);
        drawRect(0, 46, width, 48, COLOR_GOLD);
        drawString(fontRendererObj, "THE GOVERNMENT BUILDING", 18, 10, COLOR_TEXT);
        drawString(fontRendererObj, "SEARCH THE BUILDING FOR THE WATCH", 18, 28, COLOR_GOLD);

        int tileSize = getTileSize();
        int mapX = getMapX(tileSize);
        int mapY = getMapY(tileSize);
        drawMap(mapX, mapY, tileSize);

        drawRect(16, height - 48, width - 16, height - 14, 0xF0141D29);
        drawString(fontRendererObj, status, 26, height - 36,
                watchFound ? COLOR_GOLD : COLOR_MUTED);
        drawString(fontRendererObj, "WASD / ARROWS: MOVE  |  CLICK NPC: TALK  |  CLICK FURNITURE: SEARCH  |  ESC: BACK",
                26, height - 22, COLOR_TEXT);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawMap(int mapX, int mapY, int tileSize) {
        for (int y = 0; y < MAP_HEIGHT; y++) {
            for (int x = 0; x < MAP_WIDTH; x++) {
                int left = mapX + x * tileSize;
                int top = mapY + y * tileSize;
                int color = map[y][x] == '#'
                        ? 0xFF465365
                        : ((x + y) % 2 == 0 ? 0xFF263440 : 0xFF2B3946);
                drawRect(left, top, left + tileSize - 1, top + tileSize - 1, color);
            }
        }

        drawRoomLabel("HOLDING", 4, 3, mapX, mapY, tileSize);
        drawRoomLabel("RECORDS", 25, 3, mapX, mapY, tileSize);
        drawRoomLabel("OFFICES", 4, 13, mapX, mapY, tileSize);
        drawRoomLabel("SECURITY", 13, 13, mapX, mapY, tileSize);
        drawRoomLabel("RESEARCH", 24, 13, mapX, mapY, tileSize);
        drawRoomLabel("MAIN HALL", 15, 8, mapX, mapY, tileSize);

        for (BuildingNPC npc : NPCS) {
            int left = mapX + npc.x * tileSize;
            int top = mapY + npc.y * tileSize;
            drawRect(left + 3, top + 3, left + tileSize - 3, top + tileSize - 3, 0xFF4C8DB8);
            drawCenteredString(fontRendererObj, "NPC",
                    left + tileSize / 2, top + tileSize + 1, COLOR_TEXT);
        }

        for (SearchSpot spot : SEARCH_SPOTS) {
            int left = mapX + spot.x * tileSize;
            int top = mapY + spot.y * tileSize;
            int color = spot.containsWatch && watchFound ? COLOR_GOLD : 0xFF9A7546;
            drawRect(left + 3, top + 3, left + tileSize - 3, top + tileSize - 3, color);
            drawCenteredString(fontRendererObj, spot.containsWatch && watchFound ? "WATCH" : "SEARCH",
                    left + tileSize / 2, top + tileSize + 1, COLOR_TEXT);
        }

        int playerLeft = mapX + playerX * tileSize;
        int playerTop = mapY + playerY * tileSize;
        drawRect(playerLeft + 3, playerTop + 3,
                playerLeft + tileSize - 3, playerTop + tileSize - 3, COLOR_GOLD);
        drawRect(playerLeft + 7, playerTop + 7,
                playerLeft + tileSize - 7, playerTop + tileSize - 7, 0xFF172231);
    }

    private void drawRoomLabel(String label, int x, int y, int mapX, int mapY, int tileSize) {
        drawCenteredString(fontRendererObj, label,
                mapX + x * tileSize + tileSize / 2,
                mapY + y * tileSize + tileSize / 2 - 4, COLOR_MUTED);
    }

    private int getTileSize() {
        return Math.max(12, Math.min(24,
                Math.min((width - 48) / MAP_WIDTH, (height - 116) / MAP_HEIGHT)));
    }

    private int getMapX(int tileSize) {
        return (width - MAP_WIDTH * tileSize) / 2;
    }

    private int getMapY(int tileSize) {
        return 56 + Math.max(0, (height - 116 - MAP_HEIGHT * tileSize) / 2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static final class BuildingNPC {
        private final int x;
        private final int y;
        private final String name;
        private final String dialogue;

        private BuildingNPC(int x, int y, String name, String dialogue) {
            this.x = x;
            this.y = y;
            this.name = name;
            this.dialogue = dialogue;
        }
    }

    private static final class SearchSpot {
        private final int x;
        private final int y;
        private final String label;
        private final boolean containsWatch;

        private SearchSpot(int x, int y, String label, boolean containsWatch) {
            this.x = x;
            this.y = y;
            this.label = label;
            this.containsWatch = containsWatch;
        }
    }
}
