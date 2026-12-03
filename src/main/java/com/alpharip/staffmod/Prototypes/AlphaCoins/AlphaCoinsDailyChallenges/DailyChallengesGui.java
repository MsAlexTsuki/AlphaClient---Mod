package com.alpharip.staffmod.AlphaCoins.AlphaCoinsDailyChallenges;

import com.alpharip.staffmod.AlphaCoins.engine.ChallengePeriod;
import com.alpharip.staffmod.AlphaCoins.engine.ChallengeProgress;
import com.alpharip.staffmod.AlphaCoins.engine.LeaderboardService;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/** Period-aware AlphaCoins challenges and leaderboard interface. */
public final class DailyChallengesGui extends GuiScreen {
    private static final int BACK_BUTTON = 1;
    private static final int TAB_DAILY = 10;
    private static final int TAB_WEEKLY = 11;
    private static final int TAB_MONTHLY = 12;
    private static final int TAB_LEADERBOARD = 13;
    private static final int LEADERBOARD_DAILY = 20;
    private static final int LEADERBOARD_WEEKLY = 21;
    private static final int LEADERBOARD_MONTHLY = 22;
    private static final int LEADERBOARD_LIFETIME = 23;
    private static final int CLAIM_BUTTON_BASE = 100;
    private static final DateTimeFormatter RESET_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");

    private final GuiScreen parent;
    private final DailyChallengeManager manager;
    private String statusMessage = "";
    private ChallengePeriod selectedPeriod = ChallengePeriod.DAILY;
    private ChallengePeriod leaderboardPeriod = ChallengePeriod.LIFETIME;
    private boolean leaderboardView;

    public DailyChallengesGui(GuiScreen parent, DailyChallengeManager manager) {
        if (manager == null) throw new IllegalArgumentException("Challenge manager is required.");
        this.parent = parent;
        this.manager = manager;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int center = width / 2;
        int tabY = 34;
        buttonList.add(new GuiButton(TAB_DAILY, center - 190, tabY, 88, 20, "Daily"));
        buttonList.add(new GuiButton(TAB_WEEKLY, center - 98, tabY, 88, 20, "Weekly"));
        buttonList.add(new GuiButton(TAB_MONTHLY, center - 6, tabY, 88, 20, "Monthly"));
        buttonList.add(new GuiButton(TAB_LEADERBOARD, center + 86, tabY, 104, 20, "Leaderboards"));

        if (leaderboardView) {
            buttonList.add(new GuiButton(LEADERBOARD_DAILY, center - 190, 62, 88, 18, "Daily"));
            buttonList.add(new GuiButton(LEADERBOARD_WEEKLY, center - 98, 62, 88, 18, "Weekly"));
            buttonList.add(new GuiButton(LEADERBOARD_MONTHLY, center - 6, 62, 88, 18, "Monthly"));
            buttonList.add(new GuiButton(LEADERBOARD_LIFETIME, center + 86, 62, 104, 18, "Lifetime"));
        } else {
            List<ChallengeProgress> challenges = manager.getChallenges(selectedPeriod);
            int top = 112;
            for (int i = 0; i < challenges.size() && i < 8; i++) {
                ChallengeProgress progress = challenges.get(i);
                if (progress.isComplete() && !progress.isClaimed()) {
                    buttonList.add(new GuiButton(CLAIM_BUTTON_BASE + i, center + 105,
                            top + i * 42 + 14, 86, 18,
                            "Claim +" + progress.getDefinition().getReward()));
                }
            }
        }
        buttonList.add(new GuiButton(BACK_BUTTON, center - 45, height - 28, 90, 20, "Done"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == BACK_BUTTON) {
            manager.save();
            mc.displayGuiScreen(parent);
            return;
        }
        if (button.id == TAB_DAILY || button.id == TAB_WEEKLY || button.id == TAB_MONTHLY) {
            leaderboardView = false;
            selectedPeriod = button.id == TAB_DAILY ? ChallengePeriod.DAILY
                    : button.id == TAB_WEEKLY ? ChallengePeriod.WEEKLY : ChallengePeriod.MONTHLY;
            statusMessage = "";
            initGui();
            return;
        }
        if (button.id == TAB_LEADERBOARD) {
            leaderboardView = true;
            statusMessage = "";
            initGui();
            return;
        }
        if (button.id >= LEADERBOARD_DAILY && button.id <= LEADERBOARD_LIFETIME) {
            leaderboardPeriod = button.id == LEADERBOARD_DAILY ? ChallengePeriod.DAILY
                    : button.id == LEADERBOARD_WEEKLY ? ChallengePeriod.WEEKLY
                    : button.id == LEADERBOARD_MONTHLY ? ChallengePeriod.MONTHLY
                    : ChallengePeriod.LIFETIME;
            initGui();
            return;
        }
        int index = button.id - CLAIM_BUTTON_BASE;
        List<ChallengeProgress> challenges = manager.getChallenges(selectedPeriod);
        if (index >= 0 && index < challenges.size()) {
            ChallengeProgress progress = challenges.get(index);
            if (manager.claim(selectedPeriod, progress.getDefinition().getId())) {
                statusMessage = "AlphaCoins added to your wallet.";
            } else {
                statusMessage = "This reward could not be claimed.";
            }
            initGui();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        int center = width / 2;
        drawCenteredString(fontRendererObj, "ALPHACOINS", center, 12, 0xFFD34E);
        drawCenteredString(fontRendererObj, "Balance: " + manager.getCoinBalance(),
                center, 23, 0xFFFFFF);

        if (leaderboardView) {
            drawLeaderboard(center);
        } else {
            drawChallenges(center);
        }

        if (!statusMessage.isEmpty()) {
            drawCenteredString(fontRendererObj, statusMessage, center, height - 48, 0xAAAAAA);
        }
        if (!manager.wasLastSaveSuccessful()) {
            drawCenteredString(fontRendererObj, "Warning: AlphaCoins data could not be saved.",
                    center, height - 60, 0xFF5555);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawChallenges(int center) {
        String title = selectedPeriod == ChallengePeriod.DAILY ? "Daily Challenges"
                : selectedPeriod == ChallengePeriod.WEEKLY ? "Weekly Challenges" : "Monthly Challenges";
        drawCenteredString(fontRendererObj, title, center, 82, 0xFFFFFF);
        ZonedDateTime reset = manager.getNextReset(selectedPeriod);
        if (reset != null) {
            drawCenteredString(fontRendererObj, "Resets: " + RESET_FORMAT.format(reset),
                    center, 96, 0xAAAAAA);
        }

        List<ChallengeProgress> challenges = manager.getChallenges(selectedPeriod);
        if (challenges.isEmpty()) {
            drawCenteredString(fontRendererObj, "No challenges have been configured for this period yet.",
                    center, 142, 0xAAAAAA);
            return;
        }

        int left = center - 190;
        int top = 116;
        for (int i = 0; i < challenges.size() && i < 8; i++) {
            ChallengeProgress progress = challenges.get(i);
            int rowY = top + i * 42;
            String state = progress.isClaimed() ? "CLAIMED"
                    : progress.isComplete() ? "COMPLETE"
                    : progress.getProgress() + " / " + progress.getDefinition().getTarget();
            drawString(fontRendererObj, progress.getDefinition().getTitle(), left, rowY, 0xFFFFFF);
            drawString(fontRendererObj, progress.getDefinition().getDescription(), left, rowY + 12, 0xAAAAAA);
            drawString(fontRendererObj, state + "   Reward: "
                    + progress.getDefinition().getReward() + " AlphaCoins",
                    left, rowY + 24, progress.isClaimed() ? 0x55CC77 : 0xFFD34E);
        }
    }

    private void drawLeaderboard(int center) {
        drawCenteredString(fontRendererObj, leaderboardPeriod.name() + " Leaderboard", center, 88, 0xFFFFFF);
        String periodKey = leaderboardPeriod == ChallengePeriod.LIFETIME
                ? "lifetime" : manager.getPeriodKey(leaderboardPeriod);
        drawCenteredString(fontRendererObj, "Period: " + periodKey, center, 102, 0xAAAAAA);

        List<LeaderboardService.Entry> entries = manager.getLeaderboard(leaderboardPeriod);
        if (entries.isEmpty()) {
            drawCenteredString(fontRendererObj, "No leaderboard entries recorded on this installation.",
                    center, 140, 0xAAAAAA);
            return;
        }
        int top = 126;
        for (int i = 0; i < entries.size() && i < 10; i++) {
            LeaderboardService.Entry entry = entries.get(i);
            String line = (i + 1) + ". " + entry.getProfileId() + "  -  " + entry.getScore() + " coins";
            drawCenteredString(fontRendererObj, line, center, top + i * 16,
                    i == 0 ? 0xFFD34E : 0xFFFFFF);
        }
    }
}
