package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Selects a stable daily set from the local catalog using the date as its seed. */
public final class DailyChallengeGenerator {
    public List<DailyChallenge> generate(LocalDate date, List<DailyChallenge> catalog, int count) {
        DailyChallengeValidator.require(date, "date");
        if (catalog == null || catalog.isEmpty()) throw new IllegalArgumentException("catalog required");
        if (count <= 0) throw new IllegalArgumentException("count must be positive");
        List<DailyChallenge> shuffled = new ArrayList<DailyChallenge>(catalog);
        Collections.shuffle(shuffled, new Random(date.toEpochDay()));
        return new ArrayList<DailyChallenge>(shuffled.subList(0, Math.min(count, shuffled.size())));
    }
}
