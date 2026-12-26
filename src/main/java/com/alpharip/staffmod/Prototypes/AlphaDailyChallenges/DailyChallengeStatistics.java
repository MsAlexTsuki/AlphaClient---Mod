package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;
import java.util.List;

/** Small statistics view over the current in-memory history. */
public final class DailyChallengeStatistics {
    private final DailyChallengeHistory history;
    public DailyChallengeStatistics(DailyChallengeHistory history) {
        this.history = DailyChallengeValidator.require(history, "history");
    }
    public int getLifetimeCompletions() { return history.getTotalCompletions(); }
    public int getCompletionsOn(LocalDate date) { return history.getCompleted(date).size(); }
    public List<String> getCompletedIds(LocalDate date) { return history.getCompleted(date); }
}
