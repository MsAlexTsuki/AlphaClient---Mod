package com.alpharip.alphaclientrpg.exploration;

import com.alpharip.alphaclientrpg.combat.AlphaRPGCombatScreen;
import com.alpharip.alphaclientrpg.combat.AlphaRPGEnemy;
import com.alpharip.alphaclientrpg.combat.AlphaRPGPartyMember;
import com.alpharip.alphaclientrpg.progression.AlphaRPGClassSelection;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.io.IOException;
import java.util.Arrays;

/** Chapter Two: Fear of Death. All scenes and maps stay inside Minecraft's GUI. */
public final class AlphaRPGChapterTwoScreen extends GuiScreen {
    private static final int TITLE = 0, MEADOW_ONE = 1, MEADOW_TWO = 2,
            CARRIAGE_APPROACH = 3, CARRIAGE_STOP = 4, JOURNEY = 5, TOWN = 6,
            NPC_TALK = 7, TURN_AROUND = 8, CAFE_CURRENT = 9, DRUNK_TALK = 10,
            HISTORY_BOOK = 11, TIME_TRAVEL_1850 = 12, TOWN_1850 = 13,
            KNIGHT_TALK = 14, HOSTEL = 15, DARK_EVENT = 16,
            RETURN_TEN_MINUTES = 17, DEMON_BATTLE = 18, DEMON_VICTORY = 19, CAFE_1850 = 20, CAFE_ENTER = 21,
            GUILD_INTRO = 22, GUILD_CLASS_SELECT = 23, CLASS_SELECTED = 24,
            DEMON_AWAKENING = 25, DEMON_VOICE = 26, DEMON_REVELATION = 27;
    private static final int CONTINUE = 1, ACCEPT_RIDE = 2, DECLINE_RIDE = 3;
    private static final int CLASS_BUTTON_BASE = 10;
    private static final int W = 20, H = 12;
    private static final int GOLD = 0xFFFFC83D, TEXT = 0xFFF1F4F8, MUTED = 0xFF9AA9BA;
    private final GuiScreen parent;
    private int stage = TITLE;
    private int x = 2, y = 6, cooldown, steps;
    private int npcAttempts;
    private int npcX = 12, npcY = 5;
    private boolean firstSpiritDefeated;
    private boolean demonDefeated;
    private boolean demonRouteAwakened;
    private String selectedClass = "";
    private String status = "Walk through the meadow.";
    private final char[][] meadowOne = createMap();
    private final char[][] meadowTwo = createMap();
    private final char[][] townMap = createTownMap();

    private static final AlphaRPGEnemy RABBIT =
            new AlphaRPGEnemy("Rabbit", 30, 6, 5, 5, 20, 1, true, false, 0);
    private static final AlphaRPGEnemy RABBIT_SPIRIT =
            new AlphaRPGEnemy("Rabbit Spirit", 35, 8, 5, 7, 25, 1, true, true, 1);
    private static final AlphaRPGEnemy SPIRIT =
            new AlphaRPGEnemy("Spirit", 35, 13, 25, 10, 45, 1, false, true, 5);

    // Provisional encounter values; the planned in-game configuration terminal can replace them.
    private static final AlphaRPGEnemy POSSESSED_DEMON =
            new AlphaRPGEnemy("Possessed Demon", 180, 18, 40, 11, 120, 1, false, true, 8);
    private static final AlphaRPGPartyMember KNIGHT_ONE =
            new AlphaRPGPartyMember("spooky-town-knight-one", "Sir Alden", "Knight",
                    125, 20, 19, 5, 12);
    private static final AlphaRPGPartyMember KNIGHT_TWO =
            new AlphaRPGPartyMember("spooky-town-knight-two", "Sir Rowan", "Knight",
                    115, 25, 17, 8, 10);

    private static final AlphaRPGEncounterRegion MEADOW_ONE_ENCOUNTERS =
            new AlphaRPGEncounterRegion("Chapter Two Meadow One", 5, 15, Arrays.asList(RABBIT));
    private static final AlphaRPGEncounterRegion MEADOW_TWO_ENCOUNTERS =
            new AlphaRPGEncounterRegion("Chapter Two Meadow Two", 5, 15, Arrays.asList(RABBIT_SPIRIT));
    private static final AlphaRPGEncounterRegion SPOOKY_TOWN_ENCOUNTERS =
            new AlphaRPGEncounterRegion("Spooky Town", 5, 15, Arrays.asList(SPIRIT));

    public AlphaRPGChapterTwoScreen(GuiScreen parent) { this.parent = parent; }

    private static char[][] createMap() {
        char[][] map = new char[H][W];
        for (int row = 0; row < H; row++) {
            for (int col = 0; col < W; col++) {
                map[row][col] = (row == 0 || col == 0 || row == H - 1 || col == W - 1) ? '#' : '.';
            }
        }
        for (int col = 4; col < 9; col++) map[3][col] = '#';
        for (int col = 12; col < 17; col++) map[8][col] = '#';
        return map;
    }

    private static char[][] createTownMap() {
        char[][] map = new char[H][W];
        for (int row = 0; row < H; row++) for (int col = 0; col < W; col++)
            map[row][col] = (row == 0 || col == 0 || row == H - 1 || col == W - 1) ? '#' : '.';
        return map;
    }

    @Override public void initGui() {
        buttonList.clear();
        if (stage == TITLE) addButton(CONTINUE, "BEGIN CHAPTER TWO");
        else if (stage == CARRIAGE_APPROACH || stage == JOURNEY || stage == NPC_TALK
                || stage == TURN_AROUND || stage == DRUNK_TALK || stage == HISTORY_BOOK
                || stage == TIME_TRAVEL_1850 || stage == KNIGHT_TALK || stage == HOSTEL
                || stage == DARK_EVENT || stage == RETURN_TEN_MINUTES || stage == DEMON_VICTORY || stage == CAFE_ENTER
                || stage == GUILD_INTRO || stage == CLASS_SELECTED || stage == DEMON_AWAKENING
                || stage == DEMON_VOICE || stage == DEMON_REVELATION) {
            String label = stage == TURN_AROUND ? "TURN AROUND"
                    : stage == HOSTEL ? "RESERVE BED (FREE)"
                    : stage == DARK_EVENT ? "USE THE WATCH"
                    : stage == RETURN_TEN_MINUTES ? "RUN OUTSIDE"
                    : stage == GUILD_INTRO ? "CHOOSE CLASS"
                    : stage == DEMON_VICTORY ? "CONTINUE" : "CONTINUE";
            addButton(CONTINUE, label);
        } else if (stage == GUILD_CLASS_SELECT) {
            int buttonWidth = Math.min(210, (width - 72) / 2);
            int left = width / 2 - buttonWidth - 8;
            int top = height / 2 - 43;
            for (int i = 0; i < AlphaRPGClassSelection.CLASSES.length; i++) {
                int column = i % 2;
                int row = i / 2;
                buttonList.add(new GuiButton(CLASS_BUTTON_BASE + i,
                        left + column * (buttonWidth + 16), top + row * 34,
                        buttonWidth, 26, AlphaRPGClassSelection.CLASSES[i]));
            }
        } else if (stage == CARRIAGE_STOP) {
            buttonList.add(new GuiButton(ACCEPT_RIDE, width / 2 - 112, height - 48, 104, 24, "YES, PLEASE"));
            buttonList.add(new GuiButton(DECLINE_RIDE, width / 2 + 8, height - 48, 104, 24, "NOT YET"));
        }
    }

    private void addButton(int id, String label) {
        buttonList.add(new GuiButton(id, width / 2 - 82, height - 48, 164, 24, label));
    }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (stage == GUILD_CLASS_SELECT && button.id >= CLASS_BUTTON_BASE
                && button.id < CLASS_BUTTON_BASE + AlphaRPGClassSelection.CLASSES.length) {
            String chosen = AlphaRPGClassSelection.CLASSES[button.id - CLASS_BUTTON_BASE];
            if (AlphaRPGClassSelection.save(chosen)) {
                selectedClass = chosen;
                stage = CLASS_SELECTED;
            }
            initGui();
            return;
        }
        if (stage == TITLE && button.id == CONTINUE) {
            stage = MEADOW_ONE; status = "MEADOW. Find your way through the open fields.";
        } else if (stage == CARRIAGE_APPROACH && button.id == CONTINUE) stage = CARRIAGE_STOP;
        else if (stage == CARRIAGE_STOP && button.id == ACCEPT_RIDE) stage = JOURNEY;
        else if (stage == CARRIAGE_STOP && button.id == DECLINE_RIDE) {
            stage = MEADOW_TWO; status = "The carriage waits nearby. You can speak to the driver again.";
        } else if (stage == JOURNEY && button.id == CONTINUE) {
            stage = TOWN; x = 2; y = 6;
            status = "SPOOKY TOWN. The carriage driver has brought you here.";
        } else if (stage == NPC_TALK && button.id == CONTINUE) stage = TURN_AROUND;
        else if (stage == TURN_AROUND && button.id == CONTINUE) {
            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, SPIRIT)); return;
        } else if (stage == CAFE_ENTER && button.id == CONTINUE) stage = CAFE_CURRENT;
        else if (stage == DRUNK_TALK && button.id == CONTINUE) stage = CAFE_CURRENT;
        else if (stage == HISTORY_BOOK && button.id == CONTINUE) stage = TIME_TRAVEL_1850;
        else if (stage == TIME_TRAVEL_1850 && button.id == CONTINUE) {
            stage = TOWN_1850; x = 2; y = 6;
            status = "SPOOKY TOWN, 1850. The town is alive, and the café has been restored.";
        } else if (stage == KNIGHT_TALK && button.id == CONTINUE) stage = TOWN_1850;
        else if (stage == HOSTEL && button.id == CONTINUE) stage = DARK_EVENT;
        else if (stage == DARK_EVENT && button.id == CONTINUE) stage = RETURN_TEN_MINUTES;
        else if (stage == RETURN_TEN_MINUTES && button.id == CONTINUE) {
            stage = DEMON_BATTLE;
            mc.displayGuiScreen(new AlphaRPGCombatScreen(this, POSSESSED_DEMON, true,
                    KNIGHT_ONE, KNIGHT_TWO));
            return;
        } else if (stage == DEMON_VICTORY && button.id == CONTINUE) {
            stage = TOWN_1850; x = 9; y = 6;
            status = "The Knights escort you to the Guild. Find its entrance in town.";
        } else if (stage == GUILD_INTRO && button.id == CONTINUE) {
            stage = GUILD_CLASS_SELECT;
        } else if (stage == CLASS_SELECTED && button.id == CONTINUE) {
            if ("Demon".equals(selectedClass)) stage = DEMON_AWAKENING;
            else {
                stage = TOWN_1850;
                status = "The Guild has registered you as a " + selectedClass + ". The Knights remain with you.";
            }
        } else if (stage == DEMON_AWAKENING && button.id == CONTINUE) {
            stage = DEMON_VOICE;
        } else if (stage == DEMON_VOICE && button.id == CONTINUE) {
            stage = DEMON_REVELATION;
        } else if (stage == DEMON_REVELATION && button.id == CONTINUE) {
            demonRouteAwakened = true;
            stage = TOWN_1850;
            status = "Your Demon class has awakened. Something dark now lives within you.";
        }
        initGui();
    }

    @Override public void updateScreen() {
        super.updateScreen();
        if (stage != MEADOW_ONE && stage != MEADOW_TWO && stage != TOWN && stage != TOWN_1850) return;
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
        char[][] map = stage == MEADOW_ONE ? meadowOne
                : (stage == TOWN || stage == TOWN_1850) ? townMap : meadowTwo;
        if (nx < 1 || ny < 1 || nx >= W - 1 || ny >= H - 1 || map[ny][nx] == '#') return false;
        if ((stage == TOWN || stage == TOWN_1850)
                && ((nx == npcX && ny == npcY) || (nx == 3 && ny == 5)
                || (stage == TOWN_1850 && (nx == 15 && ny == 8
                || (demonDefeated && nx == 8 && ny == 5))))) return false;
        x = nx; y = ny; return true;
    }

    private void onMove() {
        if ((stage == MEADOW_ONE || stage == MEADOW_TWO) && x >= W - 2) {
            if (stage == MEADOW_ONE) {
                stage = MEADOW_TWO; x = 1; steps = 0;
                status = "MEADOW TWO. Strange movement can be seen in the grass.";
            } else {
                stage = CARRIAGE_APPROACH;
                status = "A carriage appears behind you and gradually comes closer.";
                initGui(); return;
            }
        }
        if (stage == MEADOW_ONE || stage == MEADOW_TWO) {
            steps++;
            AlphaRPGEnemy encounter = (stage == MEADOW_ONE
                    ? MEADOW_ONE_ENCOUNTERS : MEADOW_TWO_ENCOUNTERS).rollEncounter(steps);
            if (encounter != null) {
                steps = 0; mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter)); return;
            }
        } else if (stage == TOWN && firstSpiritDefeated) {
            AlphaRPGEnemy encounter = SPOOKY_TOWN_ENCOUNTERS.rollEncounter(++steps);
            if (encounter != null) {
                steps = 0; mc.displayGuiScreen(new AlphaRPGCombatScreen(this, encounter)); return;
            }
        }
        if (stage == TOWN) status = "SPOOKY TOWN. The ruined café stands on the left side of town.";
        if (stage == TOWN_1850) status = "SPOOKY TOWN, 1850. The café is open and fully built.";
    }

    @Override protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0 && (stage == TOWN || stage == TOWN_1850)) {
            int size = tileSize(), left = mapLeft(size), top = mapTop(size);
            int tx = (mouseX - left) / size, ty = (mouseY - top) / size;
            if (mouseX >= left && mouseY >= top) {
                if (stage == TOWN_1850 && tx == 3 && ty == 5) {
                    if (Math.abs(x - 3) + Math.abs(y - 5) <= 2) { stage = CAFE_1850; return; }
                    status = "Walk closer to the restored café."; return;
                }
                if (stage == TOWN && tx == 3 && ty == 5 && firstSpiritDefeated) {
                    if (Math.abs(x - 3) + Math.abs(y - 5) <= 2) {
                        stage = CAFE_ENTER; initGui(); return;
                    }
                    status = "Walk closer to the ruined café entrance."; return;
                }
                if (stage == TOWN && tx == npcX && ty == npcY) {
                    if (Math.abs(x - npcX) + Math.abs(y - npcY) > 2) status = "Move closer to the town resident.";
                    else if (npcAttempts < 2) {
                        npcAttempts++; npcX = Math.min(W - 3, npcX + 2);
                        status = "The resident is startled and runs inside. Try approaching again.";
                    } else { stage = NPC_TALK; initGui(); }
                    return;
                }
                if (stage == TOWN_1850 && demonDefeated
                        && tx >= 7 && tx <= 9 && ty >= 4 && ty <= 5) {
                    if (Math.abs(x - tx) + Math.abs(y - ty) <= 2) {
                        stage = GUILD_INTRO; initGui();
                    } else status = "Walk closer to the Guild entrance.";
                    return;
                }
                if (stage == TOWN_1850 && tx == 11 && ty == 5) {
                    if (Math.abs(x - tx) + Math.abs(y - ty) <= 2) { stage = KNIGHT_TALK; initGui(); }
                    else status = "Walk closer to the Knight.";
                    return;
                }
                if (stage == TOWN_1850 && tx == 15 && ty == 8) {
                    if (Math.abs(x - tx) + Math.abs(y - ty) <= 2) { stage = HOSTEL; initGui(); }
                    else status = "Walk closer to the hostel entrance.";
                    return;
                }
            }
        } else if (mouseButton == 0 && stage == CAFE_1850) {
            stage = TOWN_1850; return;
        } else if (mouseButton == 0 && stage == CAFE_CURRENT) {
            int cx = width / 2, cy = height / 2;
            if (mouseX >= cx - 120 && mouseX <= cx - 20 && mouseY >= cy - 25 && mouseY <= cy + 55) {
                stage = DRUNK_TALK; initGui(); return;
            }
            if (mouseX >= cx + 35 && mouseX <= cx + 120 && mouseY >= cy - 70 && mouseY <= cy - 5) {
                stage = HISTORY_BOOK; initGui(); return;
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    public void onCombatVictory(String enemyName) {
        if ("Spirit".equals(enemyName) && stage == TURN_AROUND) {
            firstSpiritDefeated = true; stage = TOWN; steps = 0;
            status = "You defeated the Spirit. Spirits now roam Spooky Town. The ruined café is on the left.";
        } else if ("Possessed Demon".equals(enemyName) && stage == DEMON_BATTLE) {
            demonDefeated = true; stage = DEMON_VICTORY; initGui();
        }
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF080D14, 0xFF172331);
        if (stage == TITLE) {
            drawCenteredString(fontRendererObj, "ALPHA CLIENT RPG", width / 2, height / 2 - 70, MUTED);
            drawCenteredString(fontRendererObj, "CHAPTER TWO", width / 2, height / 2 - 32, GOLD);
            drawCenteredString(fontRendererObj, "FEAR OF DEATH", width / 2, height / 2, TEXT);
            drawCenteredString(fontRendererObj, "THE MEADOWS", width / 2, height / 2 + 28, MUTED);
        } else if (isStoryStage()) {
            drawStoryPanel();
        } else if (stage == CAFE_CURRENT) {
            drawCafe(false);
        } else if (stage == GUILD_CLASS_SELECT) {
            drawGuildClassSelection();
        } else if (stage == CAFE_1850) {
            drawCafe(true);
        } else {
            drawRect(0, 0, width, 42, 0xE8101722);
            String heading = stage == TOWN ? "SPOOKY TOWN"
                    : stage == TOWN_1850 ? "SPOOKY TOWN — 1850"
                    : "MEADOW " + (stage == MEADOW_ONE ? "I" : "II");
            drawString(fontRendererObj, heading, 16, 13, GOLD);
            drawMap(stage == MEADOW_ONE ? meadowOne : stage == MEADOW_TWO ? meadowTwo : townMap,
                    tileSize(), mapLeft(tileSize()), mapTop(tileSize()));
            drawRect(12, height - 62, width - 12, height - 12, 0xE8101722);
            drawWrapped(status, 22, height - 49, width - 44, TEXT);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private boolean isStoryStage() {
        return stage == CARRIAGE_APPROACH || stage == CARRIAGE_STOP || stage == JOURNEY
                || stage == NPC_TALK || stage == TURN_AROUND || stage == DRUNK_TALK
                || stage == HISTORY_BOOK || stage == TIME_TRAVEL_1850 || stage == KNIGHT_TALK
                || stage == HOSTEL || stage == DARK_EVENT || stage == RETURN_TEN_MINUTES
                || stage == DEMON_VICTORY || stage == CAFE_ENTER
                || stage == GUILD_INTRO || stage == CLASS_SELECTED || stage == DEMON_AWAKENING
                || stage == DEMON_VOICE || stage == DEMON_REVELATION;
    }

    private void drawStoryPanel() {
        drawRect(20, 54, width - 20, height - 62, 0xE8101722);
        drawRect(20, 54, width - 20, 57, GOLD);
        String title, body;
        switch (stage) {
            case CARRIAGE_APPROACH: title = "A CARRIAGE APPROACHES"; body = "A carriage follows behind you, draws closer and finally pulls up beside you."; break;
            case CARRIAGE_STOP: title = "THE CARRIAGE STOPS"; body = "Driver: Do you need to go somewhere?"; break;
            case JOURNEY: title = "ONE DAY LATER"; body = "After a full day of travel, the carriage reaches its destination. Driver: This is the spooky town."; break;
            case NPC_TALK: title = "A TOWN RESIDENT"; body = "Resident: They call this Spooky Town because spirits live here. People are afraid to walk alone."; break;
            case TURN_AROUND: title = "SOMETHING BEHIND YOU"; body = "You turn around. A Spirit is suddenly standing right behind you!"; break;
            case CAFE_ENTER: title = "THE ABANDONED CAFE"; body = "You step inside. The building is broken and falling apart. You think: What is this city... where have I ended up now? Looking around, you notice a man lying on the floor."; break;
            case DRUNK_TALK: title = "THE MAN ON THE FLOOR"; body = "The man is barely able to speak. He mutters in fear about Spirits roaming the streets and says he is terrified of them.\n\nYou think: Spirits... like the one I just defeated?"; break;
            case HISTORY_BOOK: title = "THE HISTORY OF SPOOKY TOWN"; body = "You find an old history book. It says the town has been haunted by Spirits since 1850. You adjust the watch and choose 1850."; break;
            case TIME_TRAVEL_1850: title = "SPOOKY TOWN, 1850"; body = "You arrive just before the haunting begins. The café is newly built, intact and cheerful. Outside, the town is full of people."; break;
            case KNIGHT_TALK: title = "A REAL KNIGHT"; body = "You approach a man carrying a sword. He introduces himself as a town Knight and explains that the town is peaceful, though the people have noticed strange signs lately."; break;
            case HOSTEL: title = "THE HOSTEL"; body = "You enter the hostel and reserve a bed. The stay is free; it is part of your journey."; break;
            case DARK_EVENT: title = "THE NIGHT FALLS"; body = "The daylight vanishes in an instant. The sky turns dark. People scream and panic spreads through the town."; break;
            case RETURN_TEN_MINUTES: title = "TEN MINUTES EARLIER"; body = "You turn the watch back ten minutes and rush outside. A dark, black cloud is engulfing a person. A demon is possessing them! Two Knights rush to your side."; break;
            case GUILD_INTRO: title = "THE GUILD"; body = "The two Knights escort you to the town Guild. Inside, the Guildmaster explains the six available classes: Warrior, Mage, Archer, Saint, Detective and Demon. You recognise the names immediately. They sound strangely modern for 1850. Why do they seem so familiar?"; break;
            case CLASS_SELECTED: title = "CLASS REGISTERED"; body = "Guildmaster: Very well. You will be registered as a " + selectedClass + ". The name still sounds strangely familiar..."; break;
            case DEMON_AWAKENING: title = "SOMETHING STIRS WITHIN YOU"; body = "As soon as the Guildmaster records your choice, the watch grows cold. A dark presence stirs inside your body. It feels exactly like the demon you defeated. You realise the demon was not completely destroyed."; break;
            case DEMON_VOICE: title = "THE DEMON'S VOICE"; body = "A voice echoes inside your mind: \"You believed you had defeated me. You only drove me deeper inside you. Now you have chosen my name... and given me a way back.\" Your body feels harder to control. For a moment, the demon takes over."; break;
            case DEMON_REVELATION: title = "YOUR DARK SIDE"; body = "The presence releases its grip, but it does not leave. You can feel it beneath your thoughts. The anger, cruelty and hunger for power do not feel entirely foreign. You were never as pure as you believed. Your darker side is finally coming to the surface."; break;
            default: title = "THE DEMON IS DEFEATED"; body = "With the help of the two Knights, you defeat the demon. The possessed person is free."; break;
        }
        drawCenteredString(fontRendererObj, title, width / 2, 82, GOLD);
        drawWrapped(body, 42, 120, width - 84, TEXT);
        if (stage == RETURN_TEN_MINUTES) drawPossessionCloud();
        if (stage == DEMON_AWAKENING || stage == DEMON_VOICE || stage == DEMON_REVELATION)
            drawDemonPossessionEffect();
        if (stage == CARRIAGE_APPROACH || stage == CARRIAGE_STOP)
            drawCarriage(stage == CARRIAGE_APPROACH ? width - 92 : width / 2, height / 2 + 55);
        if (stage == DEMON_VICTORY && demonDefeated)
            drawCenteredString(fontRendererObj, "SIR ALDEN  •  SIR ROWAN", width / 2, height - 88, MUTED);
    }

    private void drawMap(char[][] map, int size, int left, int top) {
        for (int row = 0; row < H; row++) for (int col = 0; col < W; col++) {
            int px = left + col * size, py = top + row * size;
            int color = map[row][col] == '#' ? 0xFF34433A
                    : (stage == TOWN || stage == TOWN_1850) ? (stage == TOWN_1850 ? 0xFF536B50 : 0xFF393640)
                    : 0xFF526C45;
            drawRect(px, py, px + size - 1, py + size - 1, color);
        }
        if (stage == TOWN || stage == TOWN_1850) {
            // Café occupies the western side. Its 1850 exterior is intact and lit;
            // the present-day version is visibly broken down.
            int cafeColor = stage == TOWN_1850 ? 0xFFB88A4A : 0xFF4A4140;
            drawRect(left + 2 * size, top + 4 * size, left + 5 * size, top + 6 * size, cafeColor);
            drawRect(left + 3 * size, top + 4 * size, left + 4 * size, top + 5 * size,
                    stage == TOWN_1850 ? 0xFFFFD978 : 0xFF17191D);
            if (stage == TOWN) {
                drawRect(left + 2 * size, top + 4 * size, left + 5 * size, top + 4 * size + 3, 0xFF201D20);
                drawRect(left + 4 * size, top + 3 * size, left + 5 * size, top + 4 * size, 0xFF282326);
                drawCenteredString(fontRendererObj, "RUINED CAFE", left + 3 * size, top + 6 * size, MUTED);
            } else {
                drawRect(left + 2 * size, top + 4 * size - 3, left + 5 * size, top + 4 * size, 0xFF70452B);
                drawCenteredString(fontRendererObj, "CAFE", left + 3 * size, top + 6 * size, GOLD);
                drawRect(left + 11 * size + 3, top + 5 * size + 3,
                        left + 12 * size - 3, top + 6 * size - 3, 0xFF9AADB9);
                drawCenteredString(fontRendererObj, "KNIGHT", left + 11 * size + size / 2,
                        top + 6 * size, TEXT);
                drawRect(left + 14 * size, top + 7 * size, left + 16 * size, top + 9 * size, 0xFF8A6749);
                if (demonDefeated) {
                    drawRect(left + 7 * size, top + 4 * size, left + 10 * size, top + 6 * size, 0xFF795B43);
                    drawRect(left + 8 * size, top + 4 * size, left + 9 * size, top + 5 * size, 0xFFFFC56A);
                    drawCenteredString(fontRendererObj, "GUILD", left + 8 * size + size / 2,
                            top + 6 * size, GOLD);
                }
                drawCenteredString(fontRendererObj, "HOSTEL", left + 15 * size, top + 9 * size, TEXT);
                // Small civilian markers make the 1850 streets feel populated.
                drawRect(left + 6 * size + 5, top + 3 * size + 5,
                        left + 6 * size + size - 5, top + 3 * size + size - 5, 0xFFB7A28A);
                drawRect(left + 8 * size + 5, top + 7 * size + 5,
                        left + 8 * size + size - 5, top + 7 * size + size - 5, 0xFF8F9DA8);
                drawRect(left + 17 * size + 5, top + 4 * size + 5,
                        left + 17 * size + size - 5, top + 4 * size + size - 5, 0xFFB7A28A);
                drawRect(left + 5 * size + 5, top + 9 * size + 5,
                        left + 5 * size + size - 5, top + 9 * size + size - 5, 0xFF8F9DA8);
            }
            if (stage == TOWN) {
                drawRect(left + npcX * size + 3, top + npcY * size + 3,
                        left + (npcX + 1) * size - 3, top + (npcY + 1) * size - 3, 0xFF6D8CA8);
                drawCenteredString(fontRendererObj, "NPC", left + npcX * size + size / 2,
                        top + npcY * size + size, TEXT);
            }
        }
        if (stage == TOWN_1850 && demonDefeated) {
            int knightOneX = Math.max(1, x - 1);
            int knightTwoX = Math.min(W - 2, x + 1);
            drawRect(left + knightOneX * size + 5, top + y * size + 5,
                    left + (knightOneX + 1) * size - 5, top + (y + 1) * size - 5, 0xFFB7C7D8);
            drawRect(left + knightTwoX * size + 5, top + y * size + 5,
                    left + (knightTwoX + 1) * size - 5, top + (y + 1) * size - 5, 0xFF8D9AA8);
        }
        int playerColor = demonRouteAwakened ? 0xFF8F343D : GOLD;
        drawRect(left + x * size + 3, top + y * size + 3,
                left + (x + 1) * size - 3, top + (y + 1) * size - 3, playerColor);
    }

    /** Abstract environmental effect; character sprite positions remain open for custom art. */
    private void drawPossessionCloud() {
        int cx = width / 2, cy = height / 2 + 34;
        drawRect(cx - 88, cy - 22, cx + 88, cy + 42, 0xDD050609);
        drawRect(cx - 64, cy - 39, cx + 64, cy + 52, 0xCC080A0F);
        drawRect(cx - 42, cy - 52, cx + 42, cy + 58, 0xBB050609);
        drawRect(cx - 112, cy - 4, cx - 78, cy + 28, 0xCC050609);
        drawRect(cx + 78, cy - 8, cx + 112, cy + 24, 0xCC050609);
        drawCenteredString(fontRendererObj, "POSSESSED CIVILIAN", cx, cy + 66, 0xFFD0D4DC);
        drawCenteredString(fontRendererObj, "A DEMON HIDES IN THE BLACK CLOUD", cx, cy + 80, 0xFF9A9AA8);
    }

    private void drawDemonPossessionEffect() {
        int cx = width / 2, cy = height / 2 + 34;
        drawRect(cx - 100, cy - 35, cx + 100, cy + 42, 0xDD080609);
        drawRect(cx - 72, cy - 52, cx + 72, cy + 56, 0xCC16080D);
        drawRect(cx - 42, cy - 62, cx + 42, cy + 62, 0xBB080609);
        drawRect(cx - 18, cy - 8, cx - 8, cy, 0xFFFF3434);
        drawRect(cx + 8, cy - 8, cx + 18, cy, 0xFFFF3434);
        drawCenteredString(fontRendererObj, "THE DEMON IS INSIDE YOU", cx, cy + 75, 0xFFE7A0A0);
    }

    private void drawGuildClassSelection() {
        drawRect(20, 42, width - 20, height - 38, 0xE8101722);
        drawRect(20, 42, width - 20, 45, GOLD);
        drawCenteredString(fontRendererObj, "THE GUILD — CHOOSE YOUR CLASS", width / 2, 64, GOLD);
        drawCenteredString(fontRendererObj, "The class names sound oddly familiar for the year 1850.",
                width / 2, 84, TEXT);
        drawCenteredString(fontRendererObj, "Choose one path. Your selection will be saved to your character.",
                width / 2, 101, MUTED);
        String saved = AlphaRPGClassSelection.load();
        if (!saved.isEmpty())
            drawCenteredString(fontRendererObj, "CURRENT CLASS: " + saved,
                    width / 2, height - 55, GOLD);
    }

    private void drawCafe(boolean restored) {
        drawGradientRect(0, 0, width, height, restored ? 0xFF6D4930 : 0xFF17191D,
                restored ? 0xFFB58B56 : 0xFF302A2A);
        drawRect(24, 48, width - 24, height - 58, restored ? 0xFF9B7048 : 0xFF514544);
        drawRect(32, 56, width - 32, height - 66, restored ? 0xFFBD9562 : 0xFF3B3536);
        drawRect(width / 2 - 150, 88, width / 2 + 150, 116, restored ? 0xFF70452B : 0xFF292528);
        drawRect(width / 2 - 142, 94, width / 2 + 142, 98, restored ? 0xFFFFD978 : 0xFF6B5550);
        // Tables, stools and a counter. The 1850 room is whole and warmly lit;
        // the present-day room has broken furniture and missing floor sections.
        drawRect(width / 2 - 125, height / 2 - 5, width / 2 - 35, height / 2 + 8,
                restored ? 0xFF7C4C2E : 0xFF302729);
        drawRect(width / 2 + 42, height / 2 + 35, width / 2 + 122, height / 2 + 47,
                restored ? 0xFF7C4C2E : 0xFF302729);
        drawRect(width / 2 - 110, height / 2 + 8, width / 2 - 102, height / 2 + 34, 0xFF38251D);
        drawRect(width / 2 + 52, height / 2 + 47, width / 2 + 60, height / 2 + 69, 0xFF38251D);
        if (!restored) {
            drawRect(width / 2 - 20, height / 2 + 55, width / 2 + 12, height / 2 + 64, 0xFF181719);
            drawRect(width / 2 + 90, 72, width / 2 + 142, 83, 0xFF211F20);
            drawRect(width / 2 - 154, height / 2 + 18, width / 2 - 132, height / 2 + 29, 0xFF181719);
            drawCenteredString(fontRendererObj, "BROKEN CAFE", width / 2, 65, 0xFFD4B7A0);
            drawCenteredString(fontRendererObj, "DRUNK MAN", width / 2 - 70, height / 2 + 62, TEXT);
            drawCenteredString(fontRendererObj, "HISTORY BOOK", width / 2 + 78, height / 2 - 42, GOLD);
            drawCenteredString(fontRendererObj, "Click the man, then the book.", width / 2, height - 36, TEXT);
        } else {
            drawRect(width / 2 - 20, height / 2 - 55, width / 2 + 12, height / 2 - 43, 0xFFFFD978);
            drawCenteredString(fontRendererObj, "THE NEWLY BUILT CAFE — 1850", width / 2, 65, GOLD);
            drawCenteredString(fontRendererObj, "A cheerful, intact café.", width / 2, height - 36, TEXT);
        }
    }

    private void drawCarriage(int centerX, int groundY) {
        drawRect(centerX - 72, groundY - 25, centerX - 35, groundY - 8, 0xFF79563C);
        drawRect(centerX - 42, groundY - 36, centerX - 25, groundY - 20, 0xFF79563C);
        drawRect(centerX - 29, groundY - 32, centerX - 21, groundY - 25, 0xFF2A2522);
        drawRect(centerX - 67, groundY - 8, centerX - 61, groundY + 5, 0xFF3A2D27);
        drawRect(centerX - 43, groundY - 8, centerX - 37, groundY + 5, 0xFF3A2D27);
        drawRect(centerX - 18, groundY - 40, centerX + 43, groundY - 8, 0xFF8A6538);
        drawRect(centerX - 12, groundY - 34, centerX + 36, groundY - 25, 0xFFB88A4A);
        drawRect(centerX - 10, groundY - 8, centerX + 2, groundY + 4, 0xFF252525);
        drawRect(centerX + 27, groundY - 8, centerX + 39, groundY + 4, 0xFF252525);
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
