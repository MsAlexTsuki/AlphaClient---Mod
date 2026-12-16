package com.alpharip.alphaclientrpg.combat;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

/**
 * Scripted Chapter One encounter: three guards overwhelm the party and capture
 * the player. The player can fight back, but this story outcome is mandatory.
 */
public final class AlphaRPGCaptureCombatScreen extends GuiScreen {
    private static final int ATTACK = 1;
    private static final int DEFEND = 2;
    private static final int CONTINUE = 3;
    private static final int GOLD = 0xFFFFC83D;
    private static final int TEXT = 0xFFF1F4F8;
    private static final int MUTED = 0xFF9AA9BA;

    private final GuiScreen parent;
    private final AlphaRPGParty party;
    private int memberIndex;
    private int guardsRemaining = 3;
    private int actionsTaken;
    private boolean finished;
    private String message = "Three Security Guards surround you. Fight back!";
    private String result = "";

    public AlphaRPGCaptureCombatScreen(GuiScreen parent) {
        this.parent = parent;
        this.party = AlphaRPGParty.load(AlphaRPGProgressionLevel.current());
        for (AlphaRPGPartyMember member : party.getMembers()) member.resetForBattle();
        advanceToLivingMember();
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int x = 18;
        int y = height - 78;
        if (finished) {
            buttonList.add(new GuiButton(CONTINUE, x, y, 150, 24, "CONTINUE"));
        } else {
            buttonList.add(new GuiButton(ATTACK, x, y, 150, 22, "ATTACK"));
            buttonList.add(new GuiButton(DEFEND, x, y + 27, 150, 22, "DEFEND"));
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

        AlphaRPGPartyMember actor = party.getMembers().get(memberIndex);
        if (button.id == ATTACK) {
            message = actor.getName() + " fights back against the guards.";
            actionsTaken++;
        } else if (button.id == DEFEND) {
            actor.defend();
            message = actor.getName() + " tries to defend against the guards.";
            actionsTaken++;
        } else {
            return;
        }

        int incomingDamage = 0;
        for (int guard = 0; guard < 3; guard++) {
            incomingDamage += actor.receiveDamage(5);
        }
        message += " All three guards counterattack. " + actor.getName()
                + " takes " + incomingDamage + " damage.";

        memberIndex++;
        advanceToLivingMember();
        if (memberIndex >= party.getMembers().size()) resolveGuardOverrun();
        initGui();
    }

    private void advanceToLivingMember() {
        while (memberIndex < party.getMembers().size()
                && !party.getMembers().get(memberIndex).isAlive()) memberIndex++;
        if (memberIndex >= party.getMembers().size()) resolveGuardOverrun();
    }

    private void resolveGuardOverrun() {
        if (finished) return;
        // The capture is a fixed story event, not a normal victory/defeat check.
        guardsRemaining = 0;
        finished = true;
        result = "The three guards overpower you. You are restrained and taken into custody.";
        message = "You cannot escape this encounter.";
        if (parent instanceof com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterOneScreen) {
            ((com.alpharip.alphaclientrpg.exploration.AlphaRPGChapterOneScreen) parent)
                    .onCaptureBattleDefeat();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF101A20, 0xFF17251C);
        drawRect(0, 0, width, height - 112, 0xFF263B2A);
        drawRect(0, 0, width, 48, 0xE8101722);
        drawCenteredString(fontRendererObj, "GOVERNMENT BUILDING - 1980", width / 2, 9, GOLD);
        drawCenteredString(fontRendererObj, "THREE SECURITY GUARDS", width / 2, 26, TEXT);

        int center = width / 2;
        drawGuard(center - 100, height / 2 - 30, "GUARD 1");
        drawGuard(center, height / 2 - 30, "GUARD 2");
        drawGuard(center + 100, height / 2 - 30, "GUARD 3");
        drawCenteredString(fontRendererObj, "YOUR PARTY", center, height / 2 + 38, TEXT);
        int partyY = height / 2 + 54;
        for (AlphaRPGPartyMember member : party.getMembers()) {
            drawCenteredString(fontRendererObj,
                    member.getName() + "  HP " + member.getHp() + "/" + member.getMaxHp(),
                    center, partyY, member.isAlive() ? TEXT : 0xFFFF7777);
            partyY += 12;
        }

        int y = height - 112;
        drawRect(0, y, width, height, 0xF00A111B);
        drawRect(0, y, width, y + 2, GOLD);
        drawString(fontRendererObj, message, 18, y + 12, TEXT);
        if (!finished && memberIndex < party.getMembers().size()) {
            drawString(fontRendererObj, "TURN: " + party.getMembers().get(memberIndex).getName(),
                    18, y + 30, GOLD);
        }
        if (finished) {
            drawCenteredString(fontRendererObj, result, center, y + 42, GOLD);
        }
        drawString(fontRendererObj, "Three guards attack together. This confrontation ends in capture.",
                18, height - 17, MUTED);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawGuard(int x, int y, String label) {
        drawRect(x - 34, y - 18, x + 34, y + 34, 0xFF172432);
        drawRect(x - 34, y - 18, x + 34, y - 16, 0xFFB64E54);
        drawCenteredString(fontRendererObj, label, x, y + 2, TEXT);
        drawCenteredString(fontRendererObj, "ACTIVE", x, y + 17, MUTED);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static final class AlphaRPGProgressionLevel {
        private static int current() {
            return com.alpharip.alphaclientrpg.progression.AlphaRPGProgression.load().getLevel();
        }
    }
}
