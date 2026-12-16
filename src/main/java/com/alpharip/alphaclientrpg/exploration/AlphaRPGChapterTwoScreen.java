package com.alpharip.alphaclientrpg.exploration;

import com.alpharip.alphaclientrpg.combat.AlphaRPGCombatScreen;
import com.alpharip.alphaclientrpg.combat.AlphaRPGEnemy;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.io.IOException;
import java.util.Arrays;

/** Chapter Two: Fear of Death. All scenes and maps stay inside Minecraft's GUI. */
public final class AlphaRPGChapterTwoScreen extends GuiScreen {
    private static final int TITLE = 0, MEADOW_ONE = 1, MEADOW_TWO = 2, CARRIAGE_APPROACH = 3,
            CARRIAGE_STOP = 4, JOURNEY = 5, TOWN = 6, NPC_TALK = 7, TURN_AROUND = 8;
    private static final int CONTINUE = 1, ACCEPT_RIDE = 2, DECLINE_RIDE = 3;
    private static final int W = 20, H = 12;
    private static final int GOLD = 0xFFFFC83D, TEXT = 0xFFF1F4F8, MUTED = 0xFF9AA9BA;
    private final GuiScreen parent;
    private int stage = TITLE;
    private int x = 2, y = 6, cooldown, steps;
    private int npcAttempts;
    private int npcX = 12, npcY = 5;
    private boolean firstSpiritDefeated;
    private String status = "Walk through the meadow.";
    private final char[][] meadowOne = createMap();
    private final char[][] meadowTwo = createMap();

    private static final AlphaRPGEnemy RABBIT =
            new AlphaRPGEnemy("Rabbit", 30, 6, 5, 5, 20, 1, true, false, 0);
    private static final AlphaRPGEnemy RABBIT_SPIRIT =
            new AlphaRPGEnemy("Rabbit Spirit", 35, 8, 5, 7, 25, 1, true, true, 1);
    private static final AlphaRPGEnemy SPIRIT =
            new AlphaRPGEnemy("Spirit", 35, 13, 25, 10, 45, 1, false, true, 5);

    private static final AlphaRPGEncounterRegion MEADOW_ONE_ENCOUNTERS =
            new AlphaRPGEncounterRegion("Chapter Two Meadow One", 5, 15,
                    Arrays.asList(RABBIT));
    private static final AlphaRPGEncounterRegion MEADOW_TWO_ENCOUNTERS =
            new AlphaRPGEncounterRegion("Chapter Two Meadow Two", 5, 15,
                    Arrays.asList(RABBIT_SPIRIT));
    private static final AlphaRPGEncounterRegion SPOOKY_TOWN_ENCOUNTERS =
            new AlphaRPGEncounterRegion("Spooky Town", 5, 15,
                    Arrays.asList(SPIRIT));

    public AlphaRPGChapterTwoScreen(GuiScreen parent) { this.parent = parent; }

    private static char[][] createMap() {
        char[][] map = new char[H][W];
        for (int row = 0; row < H; row++) {
            for (int col = 0; col < W; col++) {
                map[row][col] = (row == 0 || col == 0 || row == H - 1 || col == W - 1)
                        ? '#' : '.';
            }
        }
        for (int col = 4; col < 9; col++) map[3][col] = '#';
        for (int col = 12; col < 17; col++) map[8][col] = '#';
        return map;
    }

    @Override public void initGui() {
        buttonList.clear();
        if (stage == TITLE) {
            buttonList.add(new GuiButton(CONTINUE, width / 2 - 78, height - 54, 156, 26, "BEGIN CHAPTER TWO"));
        } else if (stage == CARRIAGE_APPROACH || stage == JOURNEY || stage == NPC_TALK
                || stage == TURN_AROUND) {
            buttonList.add(new GuiButton(CONTINUE, width / 2 - 72, height - 48, 144, 24,
                    stage == TURN_AROUND ? "TURN AROUND" : "CONTINUE"));
        } else if (stage == CARRIAGE_STOP) {
            buttonList.add(new GuiButton(ACCEPT_RIDE, width / 2 - 112, height - 48, 104, 24, "YES, PLEASE"));
            buttonList.add(new GuiButton(DECLINE_RIDE, width / 2 + 8, height - 48, 104, 24, "NOT YET"));
        }
    }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (stage == TITLE && button.id == CONTINUE) {
            stage = MEADOW_ONE; status = "MEADOW. Find your way through the open fields.";
        } else if (stage == CARRIAGE_APPROACH && button.id == CONTINUE) {
            stage = CARRIAGE_STOP;
        } else if (stage == CARRIAGE_STOP && button.id == ACCEPT_RIDE) {
            stage = JOURNEY;
        } else if (stage == CARRIAGE_STOP && button.id == DECLINE_RIDE) {
            stage = MEADOW_TWO; status = "The carriage waits nearby. You can speak to the driver again.";
        } else if (stage == JOURNEY && button.id == CONTINUE) {
            stage = TOWN; x = 2; y = 6;
            status = "SPOOKY TOWN. The carriage driver has brought you here.";
        } else if (stage == NPC_TALK && button.id == CONTINUE) {
            stage = TURN_AROUND;
        } else if (stage == TURN_AROUND && button.id == CONTINUE) {
            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, SPIRIT));
            return;
        }
        initGui();
    }

    @Override public void updateScreen() {
        super.updateScreen();
        if (stage != MEADOW_ONE && stage != MEADOW_TWO && stage != TOWN) return;
        if (cooldown > 0) cooldown--;
        if (cooldown != 0) return;
        int dx = 0, dy = 0;
        if (Keyboard.isKeyDown(Keyboard.KEY_W) || Keyboard.isKeyDown(Keyboard.KEY_UP)) dy = -1;
        else if (Keyboard.isKeyDown(Keyboard.KEY_S) || Keyboard.isKeyDown(Keyboard.KEY_DOWN)) dy = 1;
        else if (Keyboard.isKeyDown(Keyboard.KEY_A) || Keyboard.isKeyDown(Keyboard.KEY_LEFT)) dx = -1;
        else if (Keyboard.isKeyDown(Keyboard.KEY_D) || Keyboard.isKeyDown(Keyboard.KEY_RIGHT)) dx = 1;
        if ((dx != 0 || dy != 0) && move(dx, dy)) {
            cooldown = 4;
            onMove();
        }
    }

    private boolean move(int dx, int dy) {
        int nx = x + dx, ny = y + dy;
        char[][] map = stage == MEADOW_ONE ? meadowOne : meadowTwo;
        if (nx < 1 || ny < 1 || nx >= W - 1 || ny >= H - 1 || map[ny][nx] == '#') return false;
        if (stage == TOWN && nx == npcX && ny == npcY) return false;
        x = nx; y = ny; return true;
    }

    private void onMove() {
        if ((stage == MEADOW_ONE || stage == MEADOW_TWO) && x >= W - 2) {
            if (stage == MEADOW_ONE) {
                stage = MEADOW_TWO; x = 1; steps = 0;
                status = "MEADOW TWO. Strange movement can be seen in the grass.";
            } else {
                stage = CARRIAGE_APPROACH;
                status = "A carriage appears behind you. It follows along the meadow path and gradually comes closer.";
                initGui(); return;
            }
        }
        if (stage == MEADOW_ONE || stage == MEADOW_TWO) {
            steps++;
            AlphaRPGEnemy encounter = (stage == MEADOW_ONE
                    ? MEADOW_ONE_ENCOUNTERS : MEADOW_TWO_ENCOUNTERS).rollEncounter(steps);
            if (encounter != null) {
                steps = 0;
                status = encounter.getName() + " approaches!";
                mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter));
                return;
            }
        } else if (stage == TOWN && firstSpiritDefeated) {
            AlphaRPGEnemy encounter = SPOOKY_TOWN_ENCOUNTERS.rollEncounter(++steps);
            if (encounter != null) {
                steps = 0;
                status = "A spirit emerges nearby!";
                mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter));
                return;
            }
        }
        if (stage == TOWN) status = "SPOOKY TOWN. Speak with the resident near the houses.";
    }

    @Override protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0 && stage == TOWN) {
            int size = tileSize(), left = mapLeft(size), top = mapTop(size);
            int tx = (mouseX - left) / size, ty = (mouseY - top) / size;
            if (mouseX >= left && mouseY >= top && tx == npcX && ty == npcY) {
                if (Math.abs(x - npcX) + Math.abs(y - npcY) > 2) {
                    status = "Move closer to the town resident.";
                } else if (npcAttempts < 2) {
                    npcAttempts++;
                    npcX = Math.min(W - 3, npcX + 2);
                    status = "The resident is startled, runs inside and disappears from view. Try approaching again.";
                } else {
                    stage = NPC_TALK;
                    initGui();
                }
                return;
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    public void onCombatVictory(String enemyName) {
        if ("Spirit".equals(enemyName) && stage == TURN_AROUND) {
            firstSpiritDefeated = true;
            stage = TOWN;
            steps = 0;
            status = "You defeated the Spirit. Spirits now roam Spooky Town and can appear as random encounters.";
        }
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF080D14, 0xFF172331);
        if (stage == TITLE) {
            drawCenteredString(fontRendererObj, "ALPHA CLIENT RPG", width / 2, height / 2 - 70, MUTED);
            drawCenteredString(fontRendererObj, "CHAPTER TWO", width / 2, height / 2 - 32, GOLD);
            drawCenteredString(fontRendererObj, "FEAR OF DEATH", width / 2, height / 2, TEXT);
            drawCenteredString(fontRendererObj, "THE MEADOWS", width / 2, height / 2 + 28, MUTED);
        } else if (stage == CARRIAGE_APPROACH || stage == CARRIAGE_STOP
                || stage == JOURNEY || stage == NPC_TALK || stage == TURN_AROUND) {
            drawRect(20, 68, width - 20, height - 68, 0xE8101722);
            drawRect(20, 68, width - 20, 71, GOLD);
            String title = stage == CARRIAGE_APPROACH ? "A CARRIAGE APPROACHES"
                    : stage == CARRIAGE_STOP ? "THE CARRIAGE STOPS"
                    : stage == JOURNEY ? "ONE DAY LATER"
                    : stage == NPC_TALK ? "A TOWN RESIDENT" : "SOMETHING BEHIND YOU";
            String body = stage == CARRIAGE_APPROACH
                    ? "A carriage follows behind you, draws closer and finally pulls up beside you."
                    : stage == CARRIAGE_STOP ? "Driver: Do you need to go somewhere?"
                    : stage == JOURNEY ? "The carriage journey lasts one full day. As you arrive, the driver speaks."
                    : stage == NPC_TALK ? "Resident: They call this Spooky Town because spirits live here. People avoid going out alone."
                    : "You turn around after the conversation. A Spirit is suddenly standing right behind you!";
            drawCenteredString(fontRendererObj, title, width / 2, 100, GOLD);
            drawWrapped(body, 42, 142, width - 84, TEXT);
            if (stage == JOURNEY) drawCenteredString(fontRendererObj,
                    "Driver: This is the spooky town.", width / 2, 206, MUTED);
            if (stage == CARRIAGE_APPROACH || stage == CARRIAGE_STOP) {
                drawCarriage(stage == CARRIAGE_APPROACH ? width - 92 : width / 2,
                        height / 2 + 38);
            }
        } else {
            drawRect(0, 0, width, 42, 0xE8101722);
            drawString(fontRendererObj, stage == TOWN ? "SPOOKY TOWN" : "MEADOW " + (stage == MEADOW_ONE ? "I" : "II"),
                    16, 13, GOLD);
            drawMap(stage == MEADOW_ONE ? meadowOne : meadowTwo, tileSize(), mapLeft(tileSize()), mapTop(tileSize()));
            drawRect(12, height - 62, width - 12, height - 12, 0xE8101722);
            drawWrapped(status, 22, height - 49, width - 44, TEXT);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawMap(char[][] map, int size, int left, int top) {
        for (int row = 0; row < H; row++) for (int col = 0; col < W; col++) {
            int px = left + col * size, py = top + row * size;
            int color = map[row][col] == '#' ? 0xFF34433A
                    : stage == TOWN ? 0xFF393640 : 0xFF526C45;
            drawRect(px, py, px + size - 1, py + size - 1, color);
        }
        if (stage == TOWN) {
            drawRect(left + npcX * size + 3, top + npcY * size + 3,
                    left + (npcX + 1) * size - 3, top + (npcY + 1) * size - 3, 0xFF6D8CA8);
            drawCenteredString(fontRendererObj, "NPC", left + npcX * size + size / 2,
                    top + npcY * size + size, TEXT);
        }
        drawRect(left + x * size + 3, top + y * size + 3,
                left + (x + 1) * size - 3, top + (y + 1) * size - 3, GOLD);
    }


    /** Simple in-GUI carriage artwork; the user's custom sprites can replace it later. */
    private void drawCarriage(int centerX, int groundY) {
        // Horse
        drawRect(centerX - 72, groundY - 25, centerX - 35, groundY - 8, 0xFF79563C);
        drawRect(centerX - 42, groundY - 36, centerX - 25, groundY - 20, 0xFF79563C);
        drawRect(centerX - 29, groundY - 32, centerX - 21, groundY - 25, 0xFF2A2522);
        drawRect(centerX - 67, groundY - 8, centerX - 61, groundY + 5, 0xFF3A2D27);
        drawRect(centerX - 43, groundY - 8, centerX - 37, groundY + 5, 0xFF3A2D27);
        // Carriage body and wheels
        drawRect(centerX - 18, groundY - 40, centerX + 43, groundY - 8, 0xFF8A6538);
        drawRect(centerX - 12, groundY - 34, centerX + 36, groundY - 25, 0xFFB88A4A);
        drawRect(centerX - 10, groundY - 8, centerX + 2, groundY + 4, 0xFF252525);
        drawRect(centerX + 27, groundY - 8, centerX + 39, groundY + 4, 0xFF252525);
        drawRect(centerX - 7, groundY - 5, centerX - 1, groundY + 1, 0xFF9AA9BA);
        drawRect(centerX + 30, groundY - 5, centerX + 36, groundY + 1, 0xFF9AA9BA);
    }

    private int tileSize() { return Math.max(12, Math.min(24, Math.min((width - 48) / W, (height - 110) / H))); }
    private int mapLeft(int size) { return (width - W * size) / 2; }
    private int mapTop(int size) { return 50 + Math.max(0, (height - 110 - H * size) / 2); }
    private void drawWrapped(String value, int x, int y, int maxWidth, int color) {
        for (String line : fontRendererObj.listFormattedStringToWidth(value, maxWidth)) {
            drawCenteredString(fontRendererObj, line, width / 2, y, color);
            y += fontRendererObj.FONT_HEIGHT + 5;
        }
    }
    @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == Keyboard.KEY_ESCAPE) { mc.displayGuiScreen(parent); return; }
        super.keyTyped(typedChar, keyCode);
    }
    @Override public boolean doesGuiPauseGame() { return false; }
}