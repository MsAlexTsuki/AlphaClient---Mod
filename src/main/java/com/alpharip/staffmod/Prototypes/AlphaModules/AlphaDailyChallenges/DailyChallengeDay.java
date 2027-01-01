package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of the challenges assigned to a date. */
public final class DailyChallengeDay {
    private final LocalDate date;
    private final List<DailyChallengeProgress> challenges;
    public DailyChallengeDay(LocalDate date, List<DailyChallengeProgress> challenges) {
        this.date = DailyChallengeValidator.require(date, "date");
        this.challenges = Collections.unmodifiableList(new ArrayList<DailyChallengeProgress>(challenges));
    }
    public LocalDate getDate() { return date; }
    public List<DailyChallengeProgress> getChallenges() { return challenges; }
    public int getCompletedCount() {
        int count = 0;
        for (DailyChallengeProgress item : challenges) if (item.isCompleted()) count++;
        return count;
    }
    public int getTotalCount() { return challenges.size(); }
    public boolean isComplete() { return !challenges.isEmpty() && getCompletedCount() == challenges.size(); }
}
