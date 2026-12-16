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
        int panelTop = height - 150;
        int commandX = 18;
        int commandY = panelTop + 17;
        int commandWidth = Math.min(148, Math.max(112, width / 6));
        if (finished) {
            buttonList.add(new GuiButton(CONTINUE, commandX, commandY + 8,
                    commandWidth, 24, tutorial ? "FINISH TRAINING" : "CONTINUE"));
        } else {
            buttonList.add(new GuiButton(ATTACK, commandX, commandY,
                    commandWidth, 22, "ATTACK"));
            buttonList.add(new GuiButton(DEFEND, commandX, commandY + 27,
                    commandWidth, 22, "DEFEND"));
            if (!tutorial) {
                buttonList.add(new GuiButton(FLEE, commandX, commandY + 54,
                        commandWidth, 22, "FLEE"));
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
        drawGradientRect(0, 0, width, height, 0xFF101A20, 0xFF17251C);

        // Battle arena: party stays on the left, enemies stay on the right.
        int arenaBottom = height - 158;
        drawRect(0, 0, width, arenaBottom, 0xFF263B2A);
        drawGradientRect(0, 48, width, arenaBottom, 0x00283D2B, 0x663B281C);
        drawRect(0, arenaBottom - 5, width, arenaBottom, 0xFF493A27);
        drawRect(0, 0, width, 48, 0xE8101722);
        drawCenteredString(fontRendererObj, tutorial ? "COMBAT TRAINING" : "BATTLE",
                width / 2, 9, GOLD);
        drawCenteredString(fontRendererObj, tutorial ? "MYCROFT HOLMES" : "ENCOUNTER",
                width / 2, 25, TEXT);

        int groundY = arenaBottom - 34;
        drawRect(0, groundY, width, arenaBottom, 0x3320160F);

        // Party formation on the left. Character art can replace these placeholders later.
        int partyX = Math.max(74, width / 5);
        int enemyX = width - Math.max(100, width / 5);
        drawCombatantPlaceholder(partyX, groundY - 65, 0xFF4D83B8, 0xFFE2B88A, false);
        drawCenteredString(fontRendererObj, "YOU", partyX, groundY + 5, TEXT);

        // Enemy formation on the right.
        drawCombatantPlaceholder(enemyX, groundY - 65, 0xFF9B4242, 0xFFB8C5D3, true);
        drawCenteredString(fontRendererObj, enemyName.toUpperCase(), enemyX,
                groundY + 5, TEXT);

        // Enemy health is displayed above the enemy side of the battlefield.
        int enemyBarWidth = Math.min(210, Math.max(130, width / 4));
        int enemyBarX = Math.max(12, width - enemyBarWidth - 18);
        drawString(fontRendererObj, enemyName + "  HP " + enemyHp + " / " + enemyMaxHp,
                enemyBarX, 56, TEXT);
        drawRect(enemyBarX, 69, enemyBarX + enemyBarWidth, 78, 0xFF26313B);
        drawRect(enemyBarX, 69, enemyBarX + enemyBarWidth * enemyHp / enemyMaxHp,
                78, 0xFFB64E54);

        // Lower command and party-status interface.
        int panelTop = height - 150;
        drawRect(0, panelTop, width, height, 0xF00A111B);
        drawRect(0, panelTop, width, panelTop + 2, GOLD);
        drawRect(10, panelTop + 9, Math.min(width - 10, 174), height - 10, 0xFF172432);
        drawString(fontRendererObj, "COMMAND", 20, panelTop + 12, GOLD);

        int statusX = 190;
        int available = Math.max(100, width - statusX - 16);
        int cardGap = 8;
        int cardWidth = Math.max(100, (available - cardGap) / 2);
        drawPartyStatusCard(statusX, panelTop + 12, cardWidth, 116,
                "PLAYER", playerHp, getMaxPlayerHp(), 0xFF4AAB75, 0xFF4D83B8);
        drawPartyStatusCard(statusX + cardWidth + cardGap, panelTop + 12,
                cardWidth, 116, enemyName, enemyHp, enemyMaxHp,
                0xFFB64E54, 0xFF9B4242);

        if (finished) {
            drawCenteredString(fontRendererObj, resultText, width / 2,
                    panelTop - 18, victory ? GOLD : MUTED);
        }
        drawRect(184, height - 25, width - 12, height - 9, 0xD9141D29);
        drawString(fontRendererObj, message, 192, height - 20,
                finished ? GOLD : TEXT);
        if (tutorial && !finished) {
            drawString(fontRendererObj, "ATTACK deals damage. DEFEND reduces the next hit.",
                    192, panelTop + 4, MUTED);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawPartyStatusCard(int x, int y, int cardWidth, int cardHeight,
                                     String name, int hp, int maxHp,
                                     int barColor, int portraitColor) {
        drawRect(x, y, x + cardWidth, y + cardHeight, 0xFF172432);
        drawRect(x, y, x + cardWidth, y + 2, portraitColor);
        drawRect(x + 9, y + 12, x + 43, y + 46, 0xFF263747);
        drawRect(x + 18, y + 18, x + 34, y + 40, portraitColor);
        drawString(fontRendererObj, name, x + 50, y + 12, TEXT);
        drawString(fontRendererObj, "HP", x + 50, y + 29, MUTED);
        int barX = x + 70;
        int barWidth = Math.max(20, cardWidth - 82);
        drawRect(barX, y + 29, barX + barWidth, y + 37, 0xFF354052);
        drawRect(barX, y + 29, barX + barWidth * hp / maxHp, y + 37, barColor);
        drawString(fontRendererObj, hp + " / " + maxHp, x + 50, y + 42, TEXT);
        drawString(fontRendererObj, "LV " + progression.getLevel(),
                x + 50, y + 57, MUTED);
    }

    /**
     * Temporary pixel-style battle marker. Replace with character/enemy sprites
     * when the RPG sprite assets are added.
     */
    private void drawCombatantPlaceholder(int centerX, int topY, int bodyColor,
                                          int headColor, boolean enemy) {
        int direction = enemy ? 1 : -1;
        drawRect(centerX - 10, topY, centerX + 10, topY + 19, headColor);
        drawRect(centerX - 14, topY + 19, centerX + 14, topY + 49, bodyColor);
        drawRect(centerX - 20, topY + 23, centerX - 14, topY + 43, bodyColor);
        drawRect(centerX + 14, topY + 23, centerX + 20, topY + 43, bodyColor);
        drawRect(centerX - 12, topY + 49, centerX - 3, topY + 65, 0xFF20252C);
        drawRect(centerX + 3, topY + 49, centerX + 12, topY + 65, 0xFF20252C);
        drawRect(centerX + direction * 5, topY + 7, centerX + direction * 8 + 3,
                topY + 10, 0xFF17202A);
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
