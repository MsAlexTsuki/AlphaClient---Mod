package com.alpharip.staffmod.alphalevelsystem;

/**
 * Entry point for the standalone Alpha Level System prototype.
 * Production startup, account identity, synchronization and event wiring are intentionally external.
 */
public final class AlphaLevelSystem {
    private final XpLedger xpLedger;
    private final LevelProgressionService progressionService;
    private final ChallengeService challengeService;
    private final PlaytimeXpTracker playtimeTracker;
    private final LevelRewardService rewardService;

    public AlphaLevelSystem(XpLedger xpLedger, LevelCurve levelCurve, ChallengeService challengeService,
                            PlaytimeXpConfig playtimeConfig) {
        this(xpLedger, levelCurve, challengeService, playtimeConfig, null);
    }

    public AlphaLevelSystem(XpLedger xpLedger, LevelCurve levelCurve, ChallengeService challengeService,
                            PlaytimeXpConfig playtimeConfig, LevelRewardService rewardService) {
        if (xpLedger == null || levelCurve == null || challengeService == null || playtimeConfig == null)
            throw new IllegalArgumentException("All core prototype services must be supplied");
        this.xpLedger = xpLedger;
        this.progressionService = new LevelProgressionService(xpLedger, levelCurve);
        this.challengeService = challengeService;
        this.playtimeTracker = new PlaytimeXpTracker(xpLedger, playtimeConfig);
        this.rewardService = rewardService;
    }

    public LevelSnapshot getLevel(String accountId) { return progressionService.getSnapshot(accountId); }
    public ChallengeService getChallenges() { return challengeService; }
    public PlaytimeXpTracker getPlaytimeTracker() { return playtimeTracker; }
    public XpLedger getXpLedger() { return xpLedger; }
    public LevelRewardService getRewardService() { return rewardService; }

    /** Called by the host after it confirms that the account has reached the supplied level. */
    public int grantLevelRewards(String accountId, int reachedLevel) {
        return rewardService == null ? 0 : rewardService.grantRewardsForLevel(accountId, reachedLevel);
    }
}
