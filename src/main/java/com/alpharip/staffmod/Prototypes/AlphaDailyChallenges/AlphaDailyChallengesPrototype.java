package com.alpharip.staffmod.prototypes.alphadailychallenges;

/** Standalone entry point for the Alpha Daily Challenges prototype. */
public final class AlphaDailyChallengesPrototype {
    public static final String FEATURE_NAME = "Alpha Daily Challenges";
    public static final String CATEGORY = "Cross-Category";
    public static final String STATUS = "PROTOTYPE";

    private final DailyChallengeService service;
    private final DailyChallengeGuiModel guiModel;

    public AlphaDailyChallengesPrototype() {
        this(new DailyChallengeClock());
    }

    public AlphaDailyChallengesPrototype(DailyChallengeClock clock) {
        DailyChallengeValidator.require(clock, "clock");
        this.service = new DailyChallengeService(clock, new DailyChallengeGenerator(),
                DailyChallengeCatalog.createDefault(), new DailyChallengeHistory());
        this.guiModel = new DailyChallengeGuiModel(service);
    }

    public DailyChallengeService getService() { return service; }
    public DailyChallengeGuiModel getGuiModel() { return guiModel; }
    public DailyChallengesGui createGui() { return new DailyChallengesGui(this); }
}
