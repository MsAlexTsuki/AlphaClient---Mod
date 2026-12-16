package com.alpharip.alphaclientrpg.combat;

import com.alpharip.alphaclientrpg.progression.AlphaRPGProgression;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Classic command-based RPG combat with individually controlled party members. */
public final class AlphaRPGCombatScreen extends GuiScreen {
    private static final int ATTACK = 1;
    private static final int DEFEND = 2;
    private static final int FLEE = 3;
    private static final int CONTINUE = 4;
    private static final int GOLD = 0xFFFFC83D;
    private static final int TEXT = 0xFFF1F4F8;
    private static final int MUTED = 0xFF9AA9BA;

    private final GuiScreen parent;
    private final AlphaRPGEnemy enemy;
    private final String enemyName;
    private final int enemyMaxHp;
    private final int xpReward;
    private final boolean tutorial;
    private final AlphaRPGProgression progression = AlphaRPGProgression.load();
    private final AlphaRPGParty party;

    private int enemyHp;
    private int enemyMana;
    private boolean finished;
    private boolean victory;
    private String message;
    private String resultText = "";
    private List<BattleTurn> turnQueue = new ArrayList<BattleTurn>();
    private int turnIndex;
    private int round = 1;

    public AlphaRPGCombatScreen(GuiScreen parent, String enemyName, int enemyHp,
                                int enemyDamage, int xpReward, boolean tutorial) {
        this(parent, new AlphaRPGEnemy(enemyName, enemyHp, enemyDamage,
                tutorial ? 7 : 8, xpReward, 1), tutorial);
    }

    public AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy) {
        this(parent, enemy, new AlphaRPGPartyMember[0]);
    }

    /** Story battles can temporarily add companions without saving them to the roster. */
    public AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy,
                                AlphaRPGPartyMember... temporaryMembers) {
        this(parent, enemy, false, temporaryMembers, false);
    }

    /** Creates a story-only battle party, ensuring the scripted companions always fit. */
    public AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy,
                                boolean useStoryOnlyParty, AlphaRPGPartyMember... companions) {
        this(parent, enemy, false, companions, useStoryOnlyParty);
    }

    private AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy, boolean tutorial) {
        this(parent, enemy, tutorial, new AlphaRPGPartyMember[0], false);
    }

    private AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy, boolean tutorial,
                                 AlphaRPGPartyMember[] temporaryMembers) {
        this(parent, enemy, tutorial, temporaryMembers, false);
    }

    private AlphaRPGCombatScreen(GuiScreen parent, AlphaRPGEnemy enemy, boolean tutorial,
                                 AlphaRPGPartyMember[] temporaryMembers,
                                 boolean useStoryOnlyParty) {
        this.parent = parent;
        this.enemy = enemy;
        this.enemyName = enemy.getName();
        this.enemyMaxHp = enemy.getMaxHp();
        this.enemyHp = enemy.getMaxHp();
        this.enemyMana = enemy.getMaxMana();
        this.xpReward = enemy.getExperienceReward();
        this.tutorial = tutorial;
        this.party = useStoryOnlyParty
                ? AlphaRPGParty.loadForStoryBattle(progression.getLevel(), temporaryMembers)
                : AlphaRPGParty.load(progression.getLevel());
        if (!useStoryOnlyParty && temporaryMembers != null) {
            for (AlphaRPGPartyMember companion : temporaryMembers) {
                if (companion != null) party.addTemporaryMember(companion);
            }
        }
        for (AlphaRPGPartyMember member : party.getMembers()) {
            member.resetForBattle();
        }
        this.message = tutorial
                ? "Mycroft: Each party member takes their own turn. Choose an action."
                : this.enemyName + " blocks your path. Choose an action for your active character.";
        startRound();
        advanceToPlayerTurn();
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int panelTop = height - 150;
        int commandX = 18;
        int commandY = panelTop + 29;
        int commandWidth = Math.min(148, Math.max(112, width / 6));
        if (finished) {
            buttonList.add(new GuiButton(CONTINUE, commandX, commandY + 8,
                    commandWidth, 24, "CONTINUE"));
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

        BattleTurn activeTurn = getCurrentTurn();
        if (activeTurn == null || activeTurn.enemyTurn) return;
        AlphaRPGPartyMember actor = party.getMembers().get(activeTurn.partyIndex);

        if (button.id == ATTACK) {
            int damage = actor.getAttack();
            enemyHp = Math.max(0, enemyHp - damage);
            message = actor.getName() + " attacks " + enemyName + " for " + damage + " damage.";
            if (enemyHp == 0) {
                finish(true);
                return;
            }
            advanceAfterAction();
        } else if (button.id == DEFEND) {
            actor.defend();
            message = actor.getName() + " takes a defensive stance.";
            advanceAfterAction();
        } else if (button.id == FLEE && !tutorial) {
            message = "You retreat from the encounter.";
            finished = true;
            victory = false;
            resultText = "You escaped. No experience was awarded.";
            initGui();
        }
    }

    private void startRound() {
        turnQueue = new ArrayList<BattleTurn>();
        for (int i = 0; i < party.getMembers().size(); i++) {
            AlphaRPGPartyMember member = party.getMembers().get(i);
            if (member.isAlive()) {
                turnQueue.add(new BattleTurn(member.getName(), member.getSpeed(), i, false));
            }
        }
        if (enemyHp > 0) {
            turnQueue.add(new BattleTurn(enemyName, enemy.getSpeed(), -1, true));
        }
        turnQueue = AlphaRPGTurnOrder.sortBySpeed(turnQueue);
        turnIndex = 0;
    }

    private void advanceAfterAction() {
        turnIndex++;
        advanceToPlayerTurn();
        initGui();
    }

    /** Automatically resolves enemy turns until the next living party member can act. */
    private void advanceToPlayerTurn() {
        while (!finished && enemyHp > 0) {
            if (!hasLivingPartyMember()) {
                finish(false);
                return;
            }
            if (turnIndex >= turnQueue.size()) {
                round++;
                startRound();
                continue;
            }

            BattleTurn turn = turnQueue.get(turnIndex);
            if (!turn.enemyTurn) {
                AlphaRPGPartyMember member = party.getMembers().get(turn.partyIndex);
                if (member.isAlive()) return;
                turnIndex++;
                continue;
            }

            performEnemyTurn();
            turnIndex++;
        }
    }

    private void performEnemyTurn() {
        List<AlphaRPGPartyMember> living = new ArrayList<AlphaRPGPartyMember>();
        for (AlphaRPGPartyMember member : party.getMembers()) {
            if (member.isAlive()) living.add(member);
        }
        if (living.isEmpty()) {
            finish(false);
            return;
        }

        // Target selection rotates through living party members instead of
        // allowing the enemy to ignore the rest of the party.
        AlphaRPGPartyMember target = living.get((round - 1) % living.size());
        boolean castSpell = enemy.canCastSpells()
                && enemyMana >= enemy.getSpellManaCost()
                && (!enemy.canUseNormalAttack() || round % 2 == 0);
        if (castSpell) {
            enemyMana -= enemy.getSpellManaCost();
            int damage = target.receiveDamage(enemy.getDamage());
            message = enemyName + " casts a spell on " + target.getName()
                    + " for " + damage + " damage. (MP " + enemyMana + "/" + enemy.getMaxMana() + ")";
        } else if (enemy.canUseNormalAttack()) {
            int damage = target.receiveDamage(enemy.getDamage());
            message = enemyName + " attacks " + target.getName() + " for " + damage + " damage.";
        } else {
            message = enemyName + " has no Mana left to cast a spell.";
        }
        if (!hasLivingPartyMember()) finish(false);
    }

    private BattleTurn getCurrentTurn() {
        if (turnIndex < 0 || turnIndex >= turnQueue.size()) return null;
        return turnQueue.get(turnIndex);
    }

    private boolean hasLivingPartyMember() {
        for (AlphaRPGPartyMember member : party.getMembers()) {
            if (member.isAlive()) return true;
        }
        return false;
    }

    private void finish(boolean won) {
        finished = true;
        victory = won;
        if (won) {
            int levels = progression.addExperience(xpReward, 2, automaticGrowth());
            resultText = "Victory! +" + xpReward + " XP";
            if (levels > 0) resultText += "  LEVEL UP! You reached level " + progression.getLevel() + ".";
            else resultText += "  Level " + progression.getLevel() + ".";
            if (parent instanceof com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterOneScreen) {
                ((com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterOneScreen) parent)
                        .onCombatVictory(enemyName);
            }
            if (parent instanceof com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterTwoScreen) {
                ((com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterTwoScreen) parent)
                        .onCombatVictory(enemyName);
            }
            if (tutorial && parent instanceof com.alpharip.alphaclientrpg.exploration.GovermentBuildingRPG) {
                ((com.alpharip.alphaclientrpg.exploration.GovermentBuildingRPG) parent)
                        .onMycroftDefeated();
            }
        } else if (tutorial) {
            for (AlphaRPGPartyMember member : party.getMembers()) member.resetForBattle();
            enemyHp = enemyMaxHp;
            finished = false;
            round = 1;
            startRound();
            message = "Mycroft: Regroup and try again. Choose an action for each party member.";
            advanceToPlayerTurn();
            initGui();
            return;
        } else {
            resultText = "Your party was defeated. No XP was awarded.";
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

        // Battlefield layout: party formation on the left, enemy formation on the right.
        int arenaBottom = height - 158;
        drawRect(0, 0, width, arenaBottom, 0xFF263B2A);
        drawGradientRect(0, 48, width, arenaBottom, 0x00283D2B, 0x663B281C);
        drawRect(0, arenaBottom - 5, width, arenaBottom, 0xFF493A27);
        drawRect(0, 0, width, 48, 0xE8101722);
        drawCenteredString(fontRendererObj, tutorial ? "MYCROFT'S CHALLENGE" : "BATTLE",
                width / 2, 9, GOLD);
        drawCenteredString(fontRendererObj, "ROUND " + round, width / 2, 25, TEXT);

        // Sprite positions are intentionally left clear for the user's own artwork.
        int groundY = arenaBottom - 34;
        drawRect(0, groundY, width, arenaBottom, 0x3320160F);
        drawString(fontRendererObj, "YOUR PARTY", 24, groundY - 16, TEXT);
        drawString(fontRendererObj, enemyName.toUpperCase(),
                width - fontRendererObj.getStringWidth(enemyName.toUpperCase()) - 24,
                groundY - 16, TEXT);

        int enemyBarWidth = Math.min(210, Math.max(130, width / 4));
        int enemyBarX = Math.max(12, width - enemyBarWidth - 18);
        drawString(fontRendererObj, enemyName + "  HP " + enemyHp + " / " + enemyMaxHp,
                enemyBarX, 56, TEXT);
        drawRect(enemyBarX, 69, enemyBarX + enemyBarWidth, 78, 0xFF26313B);
        drawRect(enemyBarX, 69, enemyBarX + enemyBarWidth * enemyHp / enemyMaxHp,
                78, 0xFFB64E54);
        if (enemy.getMaxMana() > 0) {
            drawString(fontRendererObj, "MP " + enemyMana + " / " + enemy.getMaxMana(),
                    enemyBarX, 83, 0xFF72B8E8);
            drawRect(enemyBarX, 96, enemyBarX + enemyBarWidth, 102, 0xFF26313B);
            drawRect(enemyBarX, 96, enemyBarX + enemyBarWidth * enemyMana
                    / enemy.getMaxMana(), 102, 0xFF4D9BD0);
        }

        int panelTop = height - 150;
        drawRect(0, panelTop, width, height, 0xF00A111B);
        drawRect(0, panelTop, width, panelTop + 2, GOLD);
        drawRect(10, panelTop + 9, Math.min(width - 10, 174), height - 10, 0xFF172432);
        drawString(fontRendererObj, "COMMAND", 20, panelTop + 12, GOLD);

        int statusX = 190;
        int available = Math.max(100, width - statusX - 16);
        int cardGap = 5;
        int cardWidth = Math.max(1, (available - cardGap * 3) / 4);
        for (int i = 0; i < AlphaRPGParty.MAX_PARTY_SIZE; i++) {
            int cardX = statusX + i * (cardWidth + cardGap);
            if (i < party.getMembers().size()) {
                AlphaRPGPartyMember member = party.getMembers().get(i);
                BattleTurn active = getCurrentTurn();
                boolean isActive = !finished && active != null && !active.enemyTurn
                        && active.partyIndex == i;
                drawPartyStatusCard(cardX, panelTop + 12, cardWidth, 116,
                        member, isActive);
            } else {
                drawEmptyPartySlot(cardX, panelTop + 12, cardWidth, 116, i + 1);
            }
        }

        BattleTurn active = getCurrentTurn();
        if (!finished && active != null && !active.enemyTurn) {
            AlphaRPGPartyMember actor = party.getMembers().get(active.partyIndex);
            drawString(fontRendererObj, "TURN: " + actor.getName(),
                    192, panelTop + 4, GOLD);
        }
        if (finished) {
            drawCenteredString(fontRendererObj, resultText, width / 2,
                    panelTop - 18, victory ? GOLD : MUTED);
        }
        drawRect(184, height - 25, width - 12, height - 9, 0xD9141D29);
        drawString(fontRendererObj, message, 192, height - 20,
                finished ? GOLD : TEXT);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawPartyStatusCard(int x, int y, int cardWidth, int cardHeight,
                                     AlphaRPGPartyMember member, boolean active) {
        drawRect(x, y, x + cardWidth, y + cardHeight,
                active ? 0xFF263449 : 0xFF172432);
        drawRect(x, y, x + cardWidth, y + 2,
                active ? GOLD : member.isAlive() ? 0xFF4D83B8 : 0xFF8A4141);
        drawString(fontRendererObj, trimToWidth(member.getName(), cardWidth - 12),
                x + 6, y + 9, active ? GOLD : TEXT);
        drawBar(x + 6, y + 28, cardWidth - 12, member.getHp(),
                member.getMaxHp(), 0xFF4AAB75);
        drawString(fontRendererObj, "HP " + member.getHp() + "/" + member.getMaxHp(),
                x + 6, y + 38, TEXT);
        drawBar(x + 6, y + 59, cardWidth - 12, member.getMp(),
                Math.max(1, member.getMaxMp()), 0xFF4D9BD0);
        drawString(fontRendererObj, "MP " + member.getMp() + "/" + member.getMaxMp(),
                x + 6, y + 69, TEXT);
        drawString(fontRendererObj, trimToWidth(member.getCharacterClass(), cardWidth - 12),
                x + 6, y + 91, MUTED);
        if (!member.isAlive()) {
            drawRect(x, y, x + cardWidth, y + cardHeight, 0x66300000);
            drawCenteredString(fontRendererObj, "DOWN",
                    x + cardWidth / 2, y + cardHeight / 2, 0xFFFF7777);
        }
    }

    private void drawEmptyPartySlot(int x, int y, int cardWidth, int cardHeight, int slot) {
        drawRect(x, y, x + cardWidth, y + cardHeight, 0x99121B26);
        drawRect(x, y, x + cardWidth, y + 2, 0xFF35465A);
        drawCenteredString(fontRendererObj, "EMPTY",
                x + cardWidth / 2, y + 43, MUTED);
        drawCenteredString(fontRendererObj, "SLOT " + slot,
                x + cardWidth / 2, y + 58, MUTED);
    }

    private void drawBar(int x, int y, int barWidth, int value, int maximum, int color) {
        drawRect(x, y, x + barWidth, y + 6, 0xFF354052);
        int filled = maximum <= 0 ? 0 : barWidth * Math.max(0, value) / maximum;
        if (filled > 0) drawRect(x, y, x + filled, y + 6, color);
    }

    private String trimToWidth(String value, int maxWidth) {
        if (fontRendererObj.getStringWidth(value) <= maxWidth) return value;
        String result = value;
        while (result.length() > 1
                && fontRendererObj.getStringWidth(result + "...") > maxWidth) {
            result = result.substring(0, result.length() - 1);
        }
        return result + "...";
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static final class BattleTurn implements AlphaRPGTurnOrder.Combatant {
        private final String name;
        private final int speed;
        private final int partyIndex;
        private final boolean enemyTurn;

        private BattleTurn(String name, int speed, int partyIndex, boolean enemyTurn) {
            this.name = name;
            this.speed = speed;
            this.partyIndex = partyIndex;
            this.enemyTurn = enemyTurn;
        }

        @Override
        public int getSpeed() { return speed; }
    }
}
