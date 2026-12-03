package com.alpharip.staffmod.AlphaCoins.AlphaCoinsDailyChallenges;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

/** Daily challenge catalog intentionally cleared; new challenge definitions will be added later. */
public final class DailyChallengeCatalog {
    private DailyChallengeCatalog() { }

    public static List<DailyChallengeDefinition> forDate(LocalDate date) {
        if (date == null) throw new IllegalArgumentException("Date is required.");
        return Collections.emptyList();
    }
}
