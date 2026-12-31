package com.alpharip.staffmod.prototypes.alphadailychallenges;

public final class DailyChallengeGuiModel {
    private final DailyChallengeService service;
    public DailyChallengeGuiModel(DailyChallengeService service) {
        this.service = DailyChallengeValidator.require(service, "service");
    }
    public DailyChallengeSnapshot snapshot() { return new DailyChallengeSnapshot(service.getToday()); }
    public String getProgressText() {
        DailyChallengeSnapshot state = snapshot();
        return "Completed: " + state.getCompleted() + " / " + state.getTotal();
    }
    public String getDateText() { return "Daily challenges - " + snapshot().getDate().toString(); }
}
