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

    public AlphaLevelSystem(XpLedger xpLedger, LevelCurve levelCurve, ChallengeService challengeService,
                            PlaytimeXpConfig playtimeConfig) {
        if (xpLedger == null || levelCurve == null || challengeService == null || playtimeConfig == null)
            throw new IllegalArgumentException("All prototype services must be supplied");
        this.xpLedger = xpLedger;
        this.progressionService = new LevelProgressionService(xpLedger, levelCurve);
        this.challengeService = challengeService;
        this.playtimeTracker = new PlaytimeXpTracker(xpLedger, playtimeConfig);
    }

    public LevelSnapshot getLevel(String accountId) { return progressionService.getSnapshot(accountId); }
    public ChallengeService getChallenges() { return challengeService; }
    public PlaytimeXpTracker getPlaytimeTracker() { return playtimeTracker; }
    public XpLedger getXpLedger() { return xpLedger; }
}
