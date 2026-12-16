package com.alpharip.alphaclientrpg.exploration;

import com.alpharip.alphaclientrpg.combat.AlphaRPGCombatScreen;
import com.alpharip.alphaclientrpg.combat.AlphaRPGEnemy;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.io.IOException;
import java.util.Arrays;

/**
 * Chapter One: The Man Who Escapes.
 * The chapter is played in the maps and through NPC interactions, not story slides.
 */
public final class AlphaRPGChapterOneScreen extends GuiScreen {
    private static final int BUILDING = 0;
    private static final int LONDON = 1;
    private static final int MAP_WIDTH = 32;
    private static final int MAP_HEIGHT = 20;
    private static final int GOLD = 0xFFFFC83D;
    private static final int TEXT = 0xFFF1F4F8;
    private static final int MUTED = 0xFF9AA9BA;
    private static final int STREET_X = 16;
    private static final int STREET_Y = 10;
    private static final int EXIT_X = 29;
    private static final int EXIT_Y = 3;

    private final GuiScreen parent;
    private int area = BUILDING;
    private final char[][] buildingMap = createBuildingMap();
    private final char[][] londonMap = createLondonMap();
    private int playerX = 26;
    private int playerY = 15;
    private int movementCooldown;
    private int trainingSteps;
    private boolean firstGuardDefeated;
    private boolean secondGuardDefeated;
    private boolean secretHeard;
    private boolean guardChasing;
    private String status = "1980. You have arrived in the same Research room. Find a way out.";

    private static final AlphaRPGEnemy FIRST_GUARD =
            new AlphaRPGEnemy("Security Guard", 45, 5, 8, 35, 1);
    // Exactly double the first encounter's HP and damage; all other values stay unchanged.
    private static final AlphaRPGEnemy RETURNING_GUARD =
            new AlphaRPGEnemy("Security Guard", 90, 10, 8, 35, 1);

    private static final AlphaRPGEncounterRegion STREET_TRAINING =
            new AlphaRPGEncounterRegion("London Street Training", 5, 15,
                    Arrays.asList(
                            new AlphaRPGEnemy("Street Tough", 32, 4, 7, 18, 3),
                            new AlphaRPGEnemy("Pickpocket", 24, 3, 10, 16, 2)));
    private static final AlphaRPGEncounterRegion MARKET_TRAINING =
            new AlphaRPGEncounterRegion("London Market Training", 5, 15,
                    Arrays.asList(
                            new AlphaRPGEnemy("Market Thug", 38, 5, 6, 22, 3),
                            new AlphaRPGEnemy("Street Tough", 32, 4, 7, 18, 2)));

    private static final CityNPC[] CITY_NPCS = {
            new CityNPC(5, 5, "ARMS DEALER", "shop",
                    "Weapons and equipment. Have a look around; I deal in practical tools, not questions."),
            new CityNPC(11, 5, "APOTHECARY", "shop",
                    "Potions, remedies and supplies. London has a way of wearing people down."),
            new CityNPC(5, 15, "GENERAL TRADER", "shop",
                    "Maps, food and useful odds and ends. You never know what a day in this city will require."),
            new CityNPC(19, 5, "DOCK WORKER", "person",
                    "London is changing, but some places never do. Keep your head down and you'll be fine."),
            new CityNPC(21, 14, "LOCAL RESIDENT", "person",
                    "There are government buildings around here that ordinary people are not allowed anywhere near."),
            new CityNPC(25, 8, "INFORMANT", "story",
                    "There are rumours about a government department running experiments behind closed doors. Strange equipment goes in, and nobody seems willing to explain what they are trying to achieve. Some say the people involved are attempting things that should not be possible. That's all I know. Forget I mentioned it.")
    };

    public AlphaRPGChapterOneScreen(GuiScreen parent) {
        this.parent = parent;
    }

    private static char[][] createBuildingMap() {
        // Reuse the Government Building's established room and corridor layout.
        char[][] map = new char[MAP_HEIGHT][MAP_WIDTH];
        for (int y = 0; y < MAP_HEIGHT; y++) {
            for (int x = 0; x < MAP_WIDTH; x++) map[y][x] = '#';
        }

        carveRoom(map, 2, 2, 7, 6);       // Holding
        carveRoom(map, 23, 2, 29, 6);     // Records
        carveRoom(map, 2, 13, 7, 17);     // Offices
        carveRoom(map, 12, 13, 18, 17);   // Security
        carveRoom(map, 23, 13, 29, 17);   // Research
        carveRoom(map, 8, 8, 26, 10);     // Main Hall

        carveVertical(map, 8, 4, 8);
        carveHorizontal(map, 22, 26, 8);
        carveVertical(map, 26, 7, 8);
        carveVertical(map, 8, 10, 13);
        carveVertical(map, 15, 10, 13);
        carveVertical(map, 23, 10, 13);

        // The Records room's outer doorway is the Chapter One escape route.
        map[3][29] = '.';
        return map;
    }

    private static void carveRoom(char[][] map, int left, int top, int right, int bottom) {
        for (int y = top; y <= bottom; y++) {
            for (int x = left; x <= right; x++) map[y][x] = '.';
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

    private static char[][] createLondonMap() {
        char[][] map = new char[MAP_HEIGHT][MAP_WIDTH];
        for (int y = 0; y < MAP_HEIGHT; y++) {
            for (int x = 0; x < MAP_WIDTH; x++) {
                map[y][x] = (x == 0 || y == 0 || x == MAP_WIDTH - 1 || y == MAP_HEIGHT - 1)
                        ? '#' : '.';
            }
        }
        // Building blocks leave a broad central street and side lanes walkable.
        for (int y = 2; y <= 7; y++) {
            for (int x = 2; x <= 8; x++) map[y][x] = '#';
            for (int x = 12; x <= 17; x++) map[y][x] = '#';
            for (int x = 22; x <= 29; x++) map[y][x] = '#';
        }
        for (int y = 13; y <= 17; y++) {
            for (int x = 2; x <= 8; x++) map[y][x] = '#';
            for (int x = 12; x <= 18; x++) map[y][x] = '#';
            for (int x = 22; x <= 29; x++) map[y][x] = '#';
        }
        // Doors/openings into the blocks and the cross-street.
        map[5][5] = '.';
        map[5][14] = '.';
        map[5][25] = '.';
        map[15][5] = '.';
        map[15][15] = '.';
        map[15][25] = '.';
        for (int x = 1; x < MAP_WIDTH - 1; x++) map[10][x] = '.';
        for (int y = 1; y < MAP_HEIGHT - 1; y++) map[y][10] = '.';
        map[8][25] = '.';
        map[14][21] = '.';
        // Walkable entrances to the shops and a clear open market training square.
        map[6][5] = '.';
        map[7][5] = '.';
        map[8][5] = '.';
        map[14][5] = '.';
        map[13][5] = '.';
        map[12][5] = '.';
        for (int y = 13; y <= 17; y++) {
            for (int x = 23; x <= 29; x++) map[y][x] = '.';
        }
        return map;
    }

    @Override
    public void initGui() {
        buttonList.clear();
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (movementCooldown > 0) movementCooldown--;
        if (movementCooldown != 0) return;

        int dx = 0;
        int dy = 0;
        if (Keyboard.isKeyDown(Keyboard.KEY_W) || Keyboard.isKeyDown(Keyboard.KEY_UP)) dy = -1;
        else if (Keyboard.isKeyDown(Keyboard.KEY_S) || Keyboard.isKeyDown(Keyboard.KEY_DOWN)) dy = 1;
        else if (Keyboard.isKeyDown(Keyboard.KEY_A) || Keyboard.isKeyDown(Keyboard.KEY_LEFT)) dx = -1;
        else if (Keyboard.isKeyDown(Keyboard.KEY_D) || Keyboard.isKeyDown(Keyboard.KEY_RIGHT)) dx = 1;

        if ((dx != 0 || dy != 0) && movePlayer(dx, dy)) {
            movementCooldown = 4;
            onPlayerMoved();
        }
    }

    private boolean movePlayer(int dx, int dy) {
        int nextX = playerX + dx;
        int nextY = playerY + dy;
        char[][] map = area == BUILDING ? buildingMap : londonMap;
        if (nextX < 1 || nextY < 1 || nextX >= MAP_WIDTH - 1
                || nextY >= MAP_HEIGHT - 1 || map[nextY][nextX] == '#') return false;
        for (CityNPC npc : CITY_NPCS) {
            if (area == LONDON && npc.x == nextX && npc.y == nextY) return false;
        }
        playerX = nextX;
        playerY = nextY;
        return true;
    }

    private void onPlayerMoved() {
        if (area == BUILDING) {
            if (playerX == EXIT_X && playerY == EXIT_Y) {
                if (!firstGuardDefeated) {
                    status = "A security guard blocks the exit and catches you!";
                    mc.displayGuiScreen(new AlphaRPGCombatScreen(this, FIRST_GUARD));
                } else {
                    enterLondon();
                }
            } else {
                status = "Find the building exit. The guard is searching the corridors.";
            }
            return;
        }

        if (guardChasing && playerX == STREET_X && playerY == STREET_Y
                && !secondGuardDefeated) {
            status = "The guard catches up with you in the street!";
            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, RETURNING_GUARD));
            return;
        }

        if (isInStreetTraining()) {
            trainingSteps++;
            AlphaRPGEnemy encounter = STREET_TRAINING.rollEncounter(trainingSteps);
            if (encounter != null) {
                trainingSteps = 0;
                status = "A hostile local approaches!";
                mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter));
                return;
            }
        } else if (isInMarketTraining()) {
            trainingSteps++;
            AlphaRPGEnemy encounter = MARKET_TRAINING.rollEncounter(trainingSteps);
            if (encounter != null) {
                trainingSteps = 0;
                status = "Someone in the market challenges you!";
                mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter));
                return;
            }
        } else {
            trainingSteps = 0;
        }

        if (guardChasing) {
            status = "The security guard is chasing you. Reach the marked street!";
        } else {
            status = "Explore London, speak with its residents and look for useful shops.";
        }
    }

    private void enterLondon() {
        area = LONDON;
        playerX = 2;
        playerY = 10;
        trainingSteps = 0;
        status = "LONDON, 1980. Explore the city, visit shops and speak with the locals.";
    }

    /** Called by combat only after a confirmed victory. */
    public void onCombatVictory(String defeatedEnemyName) {
        if ("Security Guard".equals(defeatedEnemyName)) {
            if (area == BUILDING) {
                firstGuardDefeated = true;
                status = "The guard is down. The exit is clear; leave the building.";
            } else if (guardChasing) {
                secondGuardDefeated = true;
                guardChasing = false;
                status = "You defeated the same security guard again. The street is clear.";
            }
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
            if (mouseX >= mapX && mouseY >= mapY && tileX >= 0 && tileY >= 0
                    && tileX < MAP_WIDTH && tileY < MAP_HEIGHT) {
                if (area == BUILDING && tileX == EXIT_X && tileY == EXIT_Y) {
                    if (Math.abs(playerX - tileX) + Math.abs(playerY - tileY) <= 1) {
                        if (firstGuardDefeated) enterLondon();
                        else {
                            status = "The security guard stops you before you can leave.";
                            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, FIRST_GUARD));
                        }
                    } else status = "Move closer to the building exit.";
                    return;
                }
                if (area == LONDON) {
                    for (CityNPC npc : CITY_NPCS) {
                        if (npc.x == tileX && npc.y == tileY) {
                            if (Math.abs(playerX - npc.x) + Math.abs(playerY - npc.y) > 2) {
                                status = "Move closer to speak with " + npc.name + ".";
                            } else {
                                interactWithNPC(npc);
                            }
                            return;
                        }
                    }
                    if (isStreetTrainingTile(tileX, tileY)) {
                        status = "TRAINING AREA: street encounters can appear here. Keep moving to practise and earn XP.";
                        return;
                    }
                    if (isMarketTrainingTile(tileX, tileY)) {
                        status = "TRAINING AREA: market encounters can appear here. Keep moving to practise and earn XP.";
                        return;
                    }
                }
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    private void interactWithNPC(CityNPC npc) {
        if ("shop".equals(npc.type)) {
            status = npc.name + ": " + npc.dialogue
                    + " Shop stock: weapons, potions and general supplies.";
        } else if ("story".equals(npc.type)) {
            status = npc.name + ": " + npc.dialogue;
            if (!secretHeard) {
                secretHeard = true;
                guardChasing = true;
                status += " You notice a familiar uniform watching you from across the street. RUN!";
            }
        } else {
            status = npc.name + ": " + npc.dialogue;
        }
    }

    private boolean isInStreetTraining() {
        return area == LONDON && playerX >= 2 && playerX <= 8
                && playerY >= 8 && playerY <= 12;
    }

    private boolean isInMarketTraining() {
        return area == LONDON && playerX >= 23 && playerX <= 29
                && playerY >= 13 && playerY <= 17;
    }

    private boolean isStreetTrainingTile(int x, int y) {
        return x >= 2 && x <= 8 && y >= 8 && y <= 12;
    }

    private boolean isMarketTrainingTile(int x, int y) {
        return x >= 23 && x <= 29 && y >= 13 && y <= 17;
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
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF080D14, 0xFF111C27);
        drawRect(0, 0, width, 48, 0xF0101722);
        drawRect(0, 46, width, 48, GOLD);
        drawString(fontRendererObj, area == BUILDING
                ? "GOVERNMENT BUILDING - 1980" : "LONDON - 1980", 18, 9, TEXT);
        drawString(fontRendererObj, area == BUILDING
                ? "ESCAPE THE BUILDING" : "EXPLORE THE CITY", 18, 27, GOLD);

        int tileSize = getTileSize();
        int mapX = getMapX(tileSize);
        int mapY = getMapY(tileSize);
        drawMap(area == BUILDING ? buildingMap : londonMap, mapX, mapY, tileSize);

        drawRect(12, height - 82, width - 12, height - 12, 0xF0141D29);
        java.util.List<String> statusLines =
                fontRendererObj.listFormattedStringToWidth(status, Math.max(100, width - 48));
        int statusY = height - 74;
        int lineCount = Math.min(5, statusLines.size());
        for (int i = 0; i < lineCount; i++) {
            String line = statusLines.get(i);
            if (i == 4 && statusLines.size() > 5) line += "...";
            drawString(fontRendererObj, line, 22, statusY + i * 10,
                    guardChasing ? GOLD : MUTED);
        }
        drawString(fontRendererObj, "WASD / ARROWS: MOVE  |  CLICK NPCs AND SIGNS: INTERACT  |  ESC: EXIT",
                22, height - 23, TEXT);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawMap(char[][] map, int mapX, int mapY, int tileSize) {
        for (int y = 0; y < MAP_HEIGHT; y++) {
            for (int x = 0; x < MAP_WIDTH; x++) {
                int left = mapX + x * tileSize;
                int top = mapY + y * tileSize;
                int color = map[y][x] == '#'
                        ? (area == BUILDING ? 0xFF465365 : 0xFF4A4540)
                        : (area == BUILDING ? 0xFF293744 : 0xFF55534B);
                drawRect(left, top, left + tileSize - 1, top + tileSize - 1, color);
            }
        }

        if (area == BUILDING) {
            drawCenteredString(fontRendererObj, "RESEARCH", mapX + 25 * tileSize,
                    mapY + 15 * tileSize - 5, MUTED);
            drawCenteredString(fontRendererObj, "EXIT", mapX + EXIT_X * tileSize,
                    mapY + EXIT_Y * tileSize - 5, GOLD);
        } else {
            drawTrainingSign("TRAINING AREA", "STREET", 5, 9, mapX, mapY, tileSize);
            drawTrainingSign("TRAINING AREA", "OLD MARKET", 26, 16, mapX, mapY, tileSize);
            for (CityNPC npc : CITY_NPCS) {
                int left = mapX + npc.x * tileSize;
                int top = mapY + npc.y * tileSize;
                drawRect(left + 3, top + 3, left + tileSize - 3,
                        top + tileSize - 3, "story".equals(npc.type) ? GOLD : 0xFF4C8DB8);
                drawCenteredString(fontRendererObj, "NPC",
                        left + tileSize / 2, top + tileSize + 1, TEXT);
            }
            if (guardChasing) {
                drawCenteredString(fontRendererObj, "RUN TO THE MARKED STREET",
                        mapX + STREET_X * tileSize, mapY + STREET_Y * tileSize - 8, GOLD);
                drawRect(mapX + STREET_X * tileSize + 2, mapY + STREET_Y * tileSize + 2,
                        mapX + (STREET_X + 1) * tileSize - 2,
                        mapY + (STREET_Y + 1) * tileSize - 2, 0xFF9C4141);
            }
        }

        int px = mapX + playerX * tileSize;
        int py = mapY + playerY * tileSize;
        drawRect(px + 3, py + 3, px + tileSize - 3, py + tileSize - 3, GOLD);
        drawRect(px + 7, py + 7, px + tileSize - 7, py + tileSize - 7, 0xFF172231);
    }

    private void drawTrainingSign(String first, String second, int x, int y,
                                  int mapX, int mapY, int tileSize) {
        int left = mapX + x * tileSize;
        int top = mapY + y * tileSize;
        drawRect(left - 17, top - 8, left + tileSize + 17, top + tileSize + 9, 0xFF172231);
        drawRect(left - 17, top - 8, left + tileSize + 17, top - 6, GOLD);
        drawCenteredString(fontRendererObj, first, left + tileSize / 2, top - 3, GOLD);
        drawCenteredString(fontRendererObj, second, left + tileSize / 2, top + 7, TEXT);
    }

    private int getTileSize() {
        return Math.max(12, Math.min(22,
                Math.min((width - 48) / MAP_WIDTH, (height - 116) / MAP_HEIGHT)));
    }

    private int getMapX(int tileSize) {
        return (width - MAP_WIDTH * tileSize) / 2;
    }

    private int getMapY(int tileSize) {
        return 54 + Math.max(0, (height - 116 - MAP_HEIGHT * tileSize) / 2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static final class CityNPC {
        private final int x;
        private final int y;
        private final String name;
        private final String type;
        private final String dialogue;

        private CityNPC(int x, int y, String name, String type, String dialogue) {
            this.x = x;
            this.y = y;
            this.name = name;
            this.type = type;
            this.dialogue = dialogue;
        }
    }
}
