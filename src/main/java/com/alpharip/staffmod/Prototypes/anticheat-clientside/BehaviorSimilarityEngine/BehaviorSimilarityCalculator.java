package com.alpharip.staffmod.staffops.ideas;

import java.util.HashSet;
import java.util.Set;

/** Calculates Jaccard similarity and the intersection of two feature sets. */
public final class BehaviorSimilarityCalculator {
    private final BehaviorSimilarityEngine engine = new BehaviorSimilarityEngine();

    public BehaviorSimilarityResult compare(
            BehaviorSimilarityProfile first,
            BehaviorSimilarityProfile second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Both profiles are required.");
        }

        Set<String> shared = new HashSet<String>(first.getFeatures());
        shared.retainAll(second.getFeatures());
        double score = engine.similarity(first.getFeatures(), second.getFeatures());
        return new BehaviorSimilarityResult(
                first.getPlayerId(),
                second.getPlayerId(),
                score,
                shared);
    }
}
