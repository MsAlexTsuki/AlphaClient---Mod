package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Pairwise similarity result; it is descriptive and not a cheat verdict. */
public final class BehaviorSimilarityResult {
    private final String firstPlayerId;
    private final String secondPlayerId;
    private final double score;
    private final Set<String> sharedFeatures;

    public BehaviorSimilarityResult(
            String firstPlayerId,
            String secondPlayerId,
            double score,
            Set<String> sharedFeatures) {
        this.firstPlayerId = firstPlayerId;
        this.secondPlayerId = secondPlayerId;
        this.score = score;
        this.sharedFeatures = Collections.unmodifiableSet(
                new LinkedHashSet<String>(sharedFeatures));
    }

    public String getFirstPlayerId() { return firstPlayerId; }
    public String getSecondPlayerId() { return secondPlayerId; }
    public double getScore() { return score; }
    public Set<String> getSharedFeatures() { return sharedFeatures; }
}
