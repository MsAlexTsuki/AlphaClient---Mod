package com.alpharip.alphaclientrpg.exploration;

import com.alpharip.alphaclientrpg.combat.AlphaRPGCombatScreen;
import com.alpharip.alphaclientrpg.combat.AlphaRPGCaptureCombatScreen;
import com.alpharip.alphaclientrpg.combat.AlphaRPGEnemy;
import com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterTwoScreen;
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
    private static final int LONDON_1974 = 2;
    private static final int MAP_WIDTH = 32;
    private static final int MAP_HEIGHT = 20;
    private static final int GOLD = 0xFFFFC83D;
    private static final int TEXT = 0xFFF1F4F8;
    private static final int MUTED = 0xFF9AA9BA;
    private static final int STREET_X = 16;
    private static final int STREET_Y = 10;
    private static final int EXIT_X = 29;
    private static final int EXIT_Y = 3;

    private static final int STORY_NONE = 0;
    private static final int STORY_RADIO_AVAILABLE = 1;
    private static final int STORY_RADIO_MESSAGE = 2;
    private static final int STORY_SELF_LINE = 3;
    private static final int STORY_WATCH_PROMPT = 4;
    private static final int STORY_YEAR_1560 = 5;
    private static final int STORY_RETURN_1980 = 6;
    private static final int STORY_REALIZATION = 7;
    private static final int STORY_COMPLETE = 8;
    private static final int STORY_YEAR_REALIZATION = 9;
    private static final int STORY_BAKER_DISCOVERY = 10;
    private static final int STORY_BAKER_NAME = 11;
    private static final int STORY_AGE_MYSTERY = 12;
    private static final int STORY_FINAL_THOUGHT = 13;
    private static final int STORY_BAKER_COMPLETE = 14;
    private static final int STORY_RETURN_BUILDING = 15;
    private static final int STORY_CELL = 16;
    private static final int STORY_CELL_GUARD = 17;
    private static final int STORY_1974_ARRIVAL = 18;
    private static final int STORY_1974_GUARD_BATTLE = 19;
    private static final int STORY_1974_EXIT = 20;
    private static final int STORY_HOSPITAL_APPROACH = 21;
    private static final int STORY_HOSPITAL_HELP = 22;
    private static final int STORY_HOSPITAL_TWO_DAYS = 23;
    private static final int STORY_DEPARTURE = 24;
    private static final int STORY_CHAPTER_ONE_COMPLETE = 25;
    private static final int STORY_CONTINUE_BUTTON = 90;
    private static final int GOVERNMENT_RETURN_X = 10;
    private static final int GOVERNMENT_RETURN_Y = 10;
    private static final int HOSPITAL_X = 22;
    private static final int HOSPITAL_Y = 10;
    private static final int NURSE_X = 24;
    private static final int NURSE_Y = 10;

    private static final int BAKER_STREET_X = 28;
    private static final int BAKER_STREET_Y = 10;

    private final GuiScreen parent;
    private int area = BUILDING;
    private boolean in1974;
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
    private boolean radioCollected;
    private int storyStage = STORY_NONE;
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
        if (isStoryOverlay() || storyStage == STORY_CHAPTER_ONE_COMPLETE) {
            String label = storyStage == STORY_WATCH_PROMPT || storyStage == STORY_CELL_GUARD
                    ? "ACTIVATE WATCH"
                    : storyStage == STORY_YEAR_1560 ? "RETURN TO 1980"
                    : storyStage == STORY_CHAPTER_ONE_COMPLETE ? "BEGIN CHAPTER TWO" : "CONTINUE";
            buttonList.add(new GuiButton(STORY_CONTINUE_BUTTON,
                    width / 2 - 70, height - 48, 140, 24, label));
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null || button.id != STORY_CONTINUE_BUTTON) return;
        if (storyStage == STORY_CHAPTER_ONE_COMPLETE) {
            mc.displayGuiScreen(new AlphaRPGChapterTwoScreen(this));
            return;
        }
        if (storyStage == STORY_RADIO_MESSAGE) storyStage = STORY_SELF_LINE;
        else if (storyStage == STORY_SELF_LINE) storyStage = STORY_WATCH_PROMPT;
        else if (storyStage == STORY_WATCH_PROMPT) storyStage = STORY_YEAR_1560;
        else if (storyStage == STORY_YEAR_1560) storyStage = STORY_RETURN_1980;
        else if (storyStage == STORY_RETURN_1980) storyStage = STORY_REALIZATION;
        else if (storyStage == STORY_REALIZATION) storyStage = STORY_YEAR_REALIZATION;
        else if (storyStage == STORY_YEAR_REALIZATION) {
            storyStage = STORY_COMPLETE;
            status = "LONDON, 1980. Make your way to Baker Street 31B.";
        } else if (storyStage == STORY_BAKER_DISCOVERY) storyStage = STORY_BAKER_NAME;
        else if (storyStage == STORY_BAKER_NAME) storyStage = STORY_AGE_MYSTERY;
        else if (storyStage == STORY_AGE_MYSTERY) storyStage = STORY_FINAL_THOUGHT;
        else if (storyStage == STORY_FINAL_THOUGHT) {
            storyStage = STORY_BAKER_COMPLETE;
            status = "Return to the Government Building. You need to investigate what you discovered.";
        } else if (storyStage == STORY_RETURN_BUILDING) {
            area = BUILDING;
            in1974 = false;
            playerX = 26;
            playerY = 15;
            mc.displayGuiScreen(new AlphaRPGCaptureCombatScreen(this));
            return;
        } else if (storyStage == STORY_CELL) storyStage = STORY_CELL_GUARD;
        else if (storyStage == STORY_CELL_GUARD) {
            in1974 = true;
            storyStage = STORY_1974_ARRIVAL;
        }
        else if (storyStage == STORY_1974_ARRIVAL) {
            storyStage = STORY_1974_GUARD_BATTLE;
            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, RETURNING_GUARD));
            return;
        } else if (storyStage == STORY_HOSPITAL_APPROACH) storyStage = STORY_HOSPITAL_HELP;
        else if (storyStage == STORY_HOSPITAL_HELP) storyStage = STORY_HOSPITAL_TWO_DAYS;
        else if (storyStage == STORY_HOSPITAL_TWO_DAYS) storyStage = STORY_DEPARTURE;
        else if (storyStage == STORY_DEPARTURE) {
            storyStage = STORY_CHAPTER_ONE_COMPLETE;
            status = "You leave the hospital and begin your journey to another city.";
        }
        initGui();
    }

    private boolean isStoryOverlay() {
        return (storyStage >= STORY_RADIO_MESSAGE && storyStage <= STORY_REALIZATION)
                || (storyStage >= STORY_YEAR_REALIZATION && storyStage <= STORY_FINAL_THOUGHT)
                || (storyStage >= STORY_RETURN_BUILDING && storyStage <= STORY_HOSPITAL_TWO_DAYS)
                || storyStage == STORY_DEPARTURE
                || storyStage == STORY_CHAPTER_ONE_COMPLETE;
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (isStoryOverlay()) return;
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
                if (in1974 && storyStage == STORY_1974_EXIT) {
                    enter1974London();
                } else if (in1974 && storyStage == STORY_1974_GUARD_BATTLE) {
                    status = "The guard is still blocking the exit. You must defeat him first.";
                    mc.displayGuiScreen(new AlphaRPGCombatScreen(this, RETURNING_GUARD));
                } else if (!in1974 && !firstGuardDefeated) {
                    status = "A security guard blocks the exit and catches you!";
                    mc.displayGuiScreen(new AlphaRPGCombatScreen(this, FIRST_GUARD));
                } else if (!in1974) enterLondon();
            } else {
                status = in1974
                        ? "The building is an ordinary, lightly guarded place in 1974. Find the exit."
                        : "Find the building exit. The guard is searching the corridors.";
            }
            return;
        }
        if (area == LONDON && guardChasing && playerX == STREET_X && playerY == STREET_Y
                && !secondGuardDefeated) {
            status = "The guard catches up with you in the street!";
            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, RETURNING_GUARD));
            return;
        }
        if (area == LONDON && storyStage == STORY_COMPLETE
                && playerX == BAKER_STREET_X && playerY == BAKER_STREET_Y) {
            storyStage = STORY_BAKER_DISCOVERY;
            initGui();
            return;
        }
        if (area == LONDON && storyStage == STORY_BAKER_COMPLETE
                && playerX == GOVERNMENT_RETURN_X && playerY == GOVERNMENT_RETURN_Y) {
            storyStage = STORY_RETURN_BUILDING;
            initGui();
            return;
        }
        if (area == LONDON_1974 && playerX == HOSPITAL_X && playerY == HOSPITAL_Y
                && storyStage == STORY_HOSPITAL_APPROACH) {
            storyStage = STORY_HOSPITAL_HELP;
            initGui();
            return;
        }
        if (area == LONDON && isInStreetTraining()) {
            trainingSteps++;
            AlphaRPGEnemy encounter = STREET_TRAINING.rollEncounter(trainingSteps);
            if (encounter != null) {
                trainingSteps = 0;
                status = "A hostile local approaches!";
                mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter));
                return;
            }
        } else if (area == LONDON && isInMarketTraining()) {
            trainingSteps++;
            AlphaRPGEnemy encounter = MARKET_TRAINING.rollEncounter(trainingSteps);
            if (encounter != null) {
                trainingSteps = 0;
                status = "Someone in the market challenges you!";
                mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter));
                return;
            }
        } else trainingSteps = 0;

        if (guardChasing) status = "The security guard is chasing you. Reach the marked street!";
        else if (area == LONDON_1974) status = "LONDON, 1974. You are injured. Find a hospital.";
        else if (area == LONDON && storyStage == STORY_BAKER_COMPLETE)
            status = "Return to the Government Building to investigate the mystery.";
        else status = "Explore London, speak with its residents and look for useful shops.";
    }

    private void enterLondon() {
        area = LONDON;
        in1974 = false;
        playerX = 2;
        playerY = 10;
        trainingSteps = 0;
        status = "LONDON, 1980. Explore the city, visit shops and speak with the locals.";
    }

    private void enter1974London() {
        area = LONDON_1974;
        in1974 = true;
        playerX = 2;
        playerY = 10;
        status = "LONDON, 1974. You are injured. Find a hospital.";
    }

    public void onCaptureBattleDefeat() {
        area = BUILDING;
        in1974 = false;
        playerX = 26;
        playerY = 15;
        storyStage = STORY_CELL;
        status = "You are taken to a holding cell inside the Government Building.";
        initGui();
    }

    /** Called by combat only after a confirmed victory. */
    public void onCombatVictory(String defeatedEnemyName) {
        if (!"Security Guard".equals(defeatedEnemyName)) return;
        if (storyStage == STORY_1974_GUARD_BATTLE && in1974) {
            storyStage = STORY_1974_EXIT;
            status = "You defeat the guard, but you are badly wounded. Find the building exit.";
        } else if (area == BUILDING && !in1974) {
            firstGuardDefeated = true;
            status = "The guard is down. The exit is clear; leave the building.";
        } else if (area == LONDON && guardChasing) {
            secondGuardDefeated = true;
            guardChasing = false;
            storyStage = STORY_RADIO_AVAILABLE;
            status = "The guard's radio is lying on the street. Move close and click it to pick it up.";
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
                        if (in1974 && storyStage == STORY_1974_EXIT) enter1974London();
                        else if (in1974 && storyStage == STORY_1974_GUARD_BATTLE) {
                            status = "The guard is still blocking the exit. You must defeat him first.";
                            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, RETURNING_GUARD));
                        } else if (!in1974 && firstGuardDefeated) enterLondon();
                        else if (!in1974) {
                            status = "The security guard stops you before you can leave.";
                            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, FIRST_GUARD));
                        }
                    } else status = "Move closer to the building exit.";
                    return;
                }
                if (area == LONDON && storyStage == STORY_RADIO_AVAILABLE
                        && tileX == STREET_X && tileY == STREET_Y) {
                    if (Math.abs(playerX - tileX) + Math.abs(playerY - tileY) <= 1) {
                        radioCollected = true;
                        storyStage = STORY_RADIO_MESSAGE;
                        initGui();
                    } else {
                        status = "Move closer to the Security Guard's radio.";
                    }
                    return;
                }
                if (area == LONDON_1974 && tileX == HOSPITAL_X && tileY == HOSPITAL_Y) {
                    if (Math.abs(playerX - tileX) + Math.abs(playerY - tileY) <= 1) {
                        storyStage = STORY_HOSPITAL_APPROACH;
                        initGui();
                    } else status = "Move closer to the hospital entrance.";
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
        if (isStoryOverlay()) {
            drawStoryScene();
            super.drawScreen(mouseX, mouseY, partialTicks);
            return;
        }

        drawGradientRect(0, 0, width, height, 0xFF080D14, 0xFF111C27);
        drawRect(0, 0, width, 48, 0xF0101722);
        drawRect(0, 46, width, 48, GOLD);
        drawString(fontRendererObj, area == BUILDING
                ? "GOVERNMENT BUILDING - " + (in1974 ? "1974" : "1980")
                : area == LONDON_1974 ? "LONDON - 1974" : "LONDON - 1980", 18, 9, TEXT);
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
        } else if (area == LONDON_1974) {
            int hx = mapX + HOSPITAL_X * tileSize;
            int hy = mapY + HOSPITAL_Y * tileSize;
            drawRect(hx + 2, hy + 2, hx + tileSize - 2, hy + tileSize - 2, 0xFF4D83B8);
            drawCenteredString(fontRendererObj, "HOSPITAL", hx + tileSize / 2, hy - 10, GOLD);
            int nx = mapX + NURSE_X * tileSize;
            int ny = mapY + NURSE_Y * tileSize;
            drawRect(nx + 3, ny + 3, nx + tileSize - 3, ny + tileSize - 3, 0xFFE6A5B5);
            drawCenteredString(fontRendererObj, "NURSE", nx + tileSize / 2, ny - 9, TEXT);
        } else {
            if (storyStage == STORY_BAKER_COMPLETE) {
                int targetX = mapX + GOVERNMENT_RETURN_X * tileSize;
                int targetY = mapY + GOVERNMENT_RETURN_Y * tileSize;
                drawRect(targetX + 2, targetY + 2, targetX + tileSize - 2,
                        targetY + tileSize - 2, 0xFF8A6A35);
                drawCenteredString(fontRendererObj, "GOVERNMENT BUILDING",
                        targetX + tileSize / 2, targetY - 10, GOLD);
            }
            if (storyStage == STORY_COMPLETE) {
                int bakerX = mapX + BAKER_STREET_X * tileSize;
                int bakerY = mapY + BAKER_STREET_Y * tileSize;
                drawRect(bakerX + 2, bakerY + 2, bakerX + tileSize - 2,
                        bakerY + tileSize - 2, 0xFF8A6A35);
                drawCenteredString(fontRendererObj, "BAKER STREET 31B",
                        bakerX + tileSize / 2, bakerY - 10, GOLD);
            }
            if (storyStage == STORY_RADIO_AVAILABLE && !radioCollected) {
                int radioX = mapX + STREET_X * tileSize;
                int radioY = mapY + STREET_Y * tileSize;
                drawRect(radioX + 5, radioY + tileSize / 2 - 2,
                        radioX + tileSize - 5, radioY + tileSize / 2 + 2, GOLD);
                drawCenteredString(fontRendererObj, "RADIO",
                        radioX + tileSize / 2, radioY - 9, GOLD);
            }
            if (area == LONDON) {
                drawTrainingSign("TRAINING AREA", "STREET", 5, 9, mapX, mapY, tileSize);
                drawTrainingSign("TRAINING AREA", "OLD MARKET", 26, 16, mapX, mapY, tileSize);
            }
            for (CityNPC npc : (area == LONDON ? CITY_NPCS : new CityNPC[0])) {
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

    private void drawStoryScene() {
        if (storyStage == STORY_YEAR_1560) {
            drawGradientRect(0, 0, width, height, 0xFF6D9BB8, 0xFFB8D0D9);
            drawRect(0, height / 2, width, height, 0xFF557B3D);
            drawRect(0, height / 2 + 28, width, height, 0xFF668E45);
            drawRect(0, height / 2 + 52, width, height, 0xFF789B50);
            drawRect(0, height / 2 - 18, width, height / 2 + 5, 0xFF6D8650);
            drawCenteredString(fontRendererObj, "1560", width / 2, 34, 0xFFFFFFFF);
        } else {
            drawGradientRect(0, 0, width, height, 0xFF080D14, 0xFF182A35);
            if (storyStage == STORY_RETURN_1980 || storyStage == STORY_REALIZATION
                    || storyStage >= STORY_YEAR_REALIZATION) {
                drawRect(0, height / 2, width, height, 0xFF27343A);
                for (int i = 0; i < 7; i++) {
                    int buildingWidth = Math.max(24, width / 12);
                    int left = i * (width / 7);
                    int buildingHeight = 45 + (i % 3) * 22;
                    drawRect(left, height / 2 - buildingHeight,
                            left + buildingWidth, height / 2, 0xFF35434A);
                    for (int window = 0; window < 3; window++) {
                        drawRect(left + 6 + window * 7, height / 2 - buildingHeight + 10,
                                left + 10 + window * 7, height / 2 - buildingHeight + 16,
                                0xFFB69B59);
                    }
                }
            }
        }

        drawRect(18, 68, width - 18, height - 68, 0xE8101722);
        drawRect(18, 68, width - 18, 71, GOLD);

        String title;
        String body;
        String detail = "";
        if (storyStage == STORY_CHAPTER_ONE_COMPLETE) {
            title = "CHAPTER ONE COMPLETE";
            body = "You leave the hospital and begin your journey towards another city.";
            detail = "Your next destination lies beyond the meadows.";
        } else if (storyStage == STORY_RETURN_BUILDING) {
            title = "BACK TO THE GOVERNMENT BUILDING";
            body = "You return to the building to investigate the mystery. You walk straight into enemy territory.";
            detail = "Three Security Guards block your way.";
        } else if (storyStage == STORY_CELL) {
            title = "IN CUSTODY";
            body = "The three guards overpower you, restrain you and take you to a holding cell.";
            detail = "You are trapped inside the Government Building.";
        } else if (storyStage == STORY_CELL_GUARD) {
            title = "THE WATCH";
            body = "One Security Guard is still holding you. You reach for your watch while he restrains you.";
            detail = "Click the watch and activate it.";
        } else if (storyStage == STORY_1974_ARRIVAL) {
            title = "1974";
            body = "The watch transports you to 1974. The Security Guard who was holding you has travelled with you.";
            detail = "You must defeat him before you can escape.";
        } else if (storyStage == STORY_HOSPITAL_APPROACH) {
            title = "A PLACE TO RECOVER";
            body = "Wounded and exhausted, you find a hospital nearby and make your way inside.";
            detail = "A woman working there notices your injuries.";
        } else if (storyStage == STORY_HOSPITAL_HELP) {
            title = "THE HOSPITAL";
            body = "A nurse notices your injuries and helps treat your wounds. She takes you in for recovery.";
            detail = "\"Nurse: You need rest. We will take care of you.\"";
        } else if (storyStage == STORY_HOSPITAL_TWO_DAYS) {
            title = "TWO DAYS LATER";
            body = "You spend two days in the hospital while your wounds are treated.";
            detail = "You are well enough to leave.";
        } else if (storyStage == STORY_DEPARTURE) {
            title = "THE NEXT JOURNEY";
            body = "You leave the hospital and set out towards another city.";
            detail = "\"I need to get stronger and have more people with me if I'm going to get through this.\"";
        } else if (storyStage == STORY_RADIO_MESSAGE) {
            title = "THE SECURITY GUARD'S RADIO";
            body = "You pick up the Security Guard's radio. It crackles to life, and an unfamiliar voice comes through: "
                    + "\"Did you catch him? Mycroft says he has THAT project\"";
        } else if (storyStage == STORY_SELF_LINE) {
            title = "THE WATCH";
            body = "You look down at the watch in your hand.";
            detail = "\"Does he mean... this?\"";
        } else if (storyStage == STORY_WATCH_PROMPT) {
            title = "ACTIVATE THE WATCH";
            body = "You click the watch and activate its controls.";
            detail = "The world around you begins to disappear.";
        } else if (storyStage == STORY_YEAR_1560) {
            title = "1560";
            body = "You are standing in an open meadow. The street and everything around you in 1980 are completely gone.";
            detail = "You are no longer in the same time.";
        } else if (storyStage == STORY_RETURN_1980) {
            title = "BACK TO 1980";
            body = "You experiment with the buttons on the watch. The meadow vanishes and London returns around you.";
            detail = "You have found a way to travel back.";
        } else if (storyStage == STORY_REALIZATION) {
            title = "THE WATCH'S POWER";
            body = "You are startled by what just happened. Then you begin to understand what this watch could mean.";
            detail = "\"I can do so much with this...\"";
        } else if (storyStage == STORY_YEAR_REALIZATION) {
            title = "FORTY YEARS";
            body = "You begin to understand how you arrived in this year.";
            detail = "\"So this is how I came to 1980... I live in the year 2020...\"";
        } else if (storyStage == STORY_BAKER_DISCOVERY) {
            title = "BAKER STREET 31B";
            body = "You arrive at Baker Street 31B. Walking along the street, you see Sherlock Holmes beside John Watson.";
            detail = "Sherlock Holmes is real. You always believed his stories were fictional.";
        } else if (storyStage == STORY_BAKER_NAME) {
            title = "A FAMILIAR NAME";
            body = "You watch Sherlock Holmes and John Watson walking together.";
            detail = "\"That's insane... that's how I know the name Mycroft!\"";
        } else if (storyStage == STORY_AGE_MYSTERY) {
            title = "THE AGE MYSTERY";
            body = "Sherlock looks 28 years old. Mycroft is ten years older: 38.";
            detail = "\"How can Mycroft still look like he's 30 in 2020... while Sherlock and Mycroft are 28 and 38 here...\"";
        } else {
            title = "AN UNANSWERED QUESTION";
            body = "The connection between the two brothers and the man you met in 2020 makes no sense.";
            detail = "\"I need to figure out how this... is possible...\"";
        }

        drawCenteredString(fontRendererObj, title, width / 2, 92, GOLD);
        drawStoryText(body, 42, 132, width - 84, TEXT);
        if (!detail.isEmpty()) {
            drawStoryText(detail, 42, 194, width - 84, MUTED);
        }
    }

    private void drawStoryText(String value, int x, int y, int maxWidth, int color) {
        java.util.List<String> lines =
                fontRendererObj.listFormattedStringToWidth(value, maxWidth);
        for (String line : lines) {
            drawCenteredString(fontRendererObj, line, width / 2, y, color);
            y += fontRendererObj.FONT_HEIGHT + 5;
        }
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
