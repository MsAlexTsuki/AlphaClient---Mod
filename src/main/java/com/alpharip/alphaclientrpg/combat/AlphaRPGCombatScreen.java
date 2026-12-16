package com.alpharip.alphaclientrpg.combat;

import com.alpharip.alphaclientrpg.progression.AlphaRPGProgression;
import com.alpharip.alphaclientrpg.story.AlphaRPGPrologueScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Classic command-based, speed-ordered RPG combat screen. */
public final class AlphaRPGCombatScreen extends GuiScreen {
    private static final int ATTACK = 1;
    private static final int DEFEND = 2;
    private static final int FLEE = 3;
    private static final int CONTINUE = 4;
    private static final int GOLD = 0xFFFFC83D;
    private static final int TEXT = 0xFFF1F4F8;
    private static final int MUTED = 0xFF9AA9BA;

    private final GuiScreen parent;
    private final String enemyName;
    private final int enemyMaxHp;
    private final int enemyDamage;
    private final int enemySpeed;
    private final int xpReward;
    private final boolean tutorial;
    private final AlphaRPGProgression progression = AlphaRPGProgression.load();

    private int playerHp;
    private int enemyHp;
    private boolean defending;
    private boolean finished;
    private boolean victory;
    private String message;
    private String resultText = "";

    public AlphaRPGCombatScreen(GuiScreen parent, String enemyName, int enemyHp,
                                int enemyDamage, int xpReward, boolean tutorial) {
        this(parent, new AlphaRPGEnemy(enemyName, enemyHp, enemyDamage,
                tutorial ? 7 : 8, xpReward, 1), tutorial);
    }

    public AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy) {
        this(parent, enemy, false);
    }

    private AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy, boolean tutorial) {
        this.parent = parent;
        this.enemyName = enemy.getName();
        this.enemyMaxHp = enemy.getMaxHp();
        this.enemyHp = enemy.getMaxHp();
        this.enemyDamage = enemy.getDamage();
        this.enemySpeed = enemy.getSpeed();
        this.xpReward = enemy.getExperienceReward();
        this.tutorial = tutorial;
        this.playerHp = getMaxPlayerHp();
        this.message = tutorial
                ? "Mycroft: Combat is turn-based. Choose ATTACK or DEFEND."
                : this.enemyName + " blocks your path. Choose your action.";
    }

    private int getMaxPlayerHp() {
        return 100 + progression.getLevel() * 10;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        if (finished) {
            buttonList.add(new GuiButton(CONTINUE, width / 2 - 65, height - 48,
                    130, 24, tutorial ? "FINISH TRAINING" : "CONTINUE"));
        } else {
            int y = height - 48;
            buttonList.add(new GuiButton(ATTACK, width / 2 - 156, y, 100, 24, "ATTACK"));
            buttonList.add(new GuiButton(DEFEND, width / 2 - 50, y, 100, 24, "DEFEND"));
            if (!tutorial) {
                buttonList.add(new GuiButton(FLEE, width / 2 + 56, y, 100, 24, "FLEE"));
            }
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (finished && button.id == CONTINUE) {
            mc.displayGuiScreen(parent);
            return;
        }
        if (finished) return;

        boolean enemyActed = false;
        if (enemyActsFirst()) {
            enemyTurn();
            enemyActed = true;
            if (playerHp <= 0) return;
        }

        if (button.id == ATTACK) {
            int damage = 12 + progression.getLevel() * 2;
            enemyHp = Math.max(0, enemyHp - damage);
            message = "You attack " + enemyName + " for " + damage + " damage.";
            if (enemyHp == 0) {
                finish(true);
                return;
            }
            if (!enemyActed) enemyTurn();
        } else if (button.id == DEFEND) {
            defending = true;
            message = "You take a defensive stance. Incoming damage is reduced.";
            if (!enemyActed) enemyTurn();
        } else if (button.id == FLEE && !tutorial) {
            message = "You retreat from the encounter.";
            finished = true;
            victory = false;
            resultText = "You escaped. No experience was awarded.";
            initGui();
        }
    }

    private boolean enemyActsFirst() {
        List<TurnParticipant> participants = new ArrayList<TurnParticipant>();
        participants.add(new TurnParticipant("PLAYER", 10));
        participants.add(new TurnParticipant(enemyName, enemySpeed));
        List<TurnParticipant> order = AlphaRPGTurnOrder.sortBySpeed(participants);
        return !order.isEmpty() && enemyName.equals(order.get(0).name);
    }

    private void enemyTurn() {
        if (enemyHp > 0) {
            int damage = defending ? Math.max(1, enemyDamage / 2) : enemyDamage;
            defending = false;
            playerHp = Math.max(0, playerHp - damage);
            message += " " + enemyName + " acts for " + damage + " damage.";
            if (playerHp == 0) finish(false);
        }
    }

    private void finish(boolean won) {
        finished = true;
        victory = won;
        if (won) {
            int levels = progression.addExperience(xpReward, 2, automaticGrowth());
            resultText = "Victory! +" + xpReward + " XP";
            if (levels > 0) resultText += "  LEVEL UP! You reached level " + progression.getLevel() + ".";
            else resultText += "  Level " + progression.getLevel() + ".";
            if (tutorial && parent instanceof AlphaRPGPrologueScreen) {
                ((AlphaRPGPrologueScreen) parent).onMycroftTrainingComplete();
            }
        } else if (tutorial) {
            playerHp = getMaxPlayerHp();
            enemyHp = enemyMaxHp;
            finished = false;
            message = "Mycroft: Do not worry. Regroup and try again. Choose ATTACK or DEFEND.";
            return;
        } else {
            playerHp = Math.max(1, getMaxPlayerHp() / 2);
            resultText = "You were defeated. You recover with half HP. No XP was awarded.";
        }
        initGui();
    }

    private Map<String, Integer> automaticGrowth() {
        Map<String, Integer> growth = new HashMap<String, Integer>();
        growth.put("Vitality", 2);
        growth.put("Strength", 1);
        return growth;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF0A111B, 0xFF080D14);
        drawRect(0, 0, width, 54, 0xF0101722);
        drawRect(0, 52, width, 54, GOLD);
        drawCenteredString(fontRendererObj, tutorial ? "COMBAT TRAINING" : "RANDOM ENCOUNTER",
                width / 2, 17, GOLD);
        drawCenteredString(fontRendererObj, tutorial ? "MYCROFT HOLMES" : enemyName,
                width / 2, 31, TEXT);

        int panelWidth = Math.min(420, width - 36);
        int left = (width - panelWidth) / 2;
        int top = 88;
        drawRect(left, top, left + panelWidth, top + 150, 0xF0141D29);
        drawString(fontRendererObj, "PLAYER  -  LEVEL " + progression.getLevel(),
                left + 18, top + 18, TEXT);
        drawRect(left + 18, top + 34, left + panelWidth - 18, top + 43, 0xFF354052);
        drawRect(left + 18, top + 34,
                left + 18 + (panelWidth - 36) * playerHp / getMaxPlayerHp(),
                top + 43, 0xFF4AAB75);
        drawString(fontRendererObj, "HP " + playerHp + " / " + getMaxPlayerHp(),
                left + 18, top + 49, MUTED);

        drawString(fontRendererObj, enemyName.toUpperCase(), left + 18, top + 76, TEXT);
        drawRect(left + 18, top + 92, left + panelWidth - 18, top + 101, 0xFF354052);
        drawRect(left + 18, top + 92,
                left + 18 + (panelWidth - 36) * enemyHp / enemyMaxHp,
                top + 101, 0xFFB65A5A);
        drawString(fontRendererObj, "HP " + enemyHp + " / " + enemyMaxHp,
                left + 18, top + 107, MUTED);

        drawRect(18, height - 88, width - 18, height - 60, 0xF0141D29);
        drawCenteredString(fontRendererObj, message, width / 2, height - 78,
                finished ? GOLD : TEXT);
        if (finished) {
            drawCenteredString(fontRendererObj, resultText, width / 2, height - 100, victory ? GOLD : MUTED);
        } else if (tutorial) {
            drawCenteredString(fontRendererObj, "ATTACK deals damage. DEFEND halves the next enemy hit.",
                    width / 2, height - 104, MUTED);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static final class TurnParticipant implements AlphaRPGTurnOrder.Combatant {
        private final String name;
        private final int speed;
        private TurnParticipant(String name, int speed) {
            this.name = name;
            this.speed = speed;
        }
        @Override
        public int getSpeed() { return speed; }
    }
}
