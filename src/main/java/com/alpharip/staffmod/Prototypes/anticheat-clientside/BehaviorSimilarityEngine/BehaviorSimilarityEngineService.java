package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Stores player feature profiles and ranks pairwise similarity results. */
public final class BehaviorSimilarityEngineService {
    private final Map<String, BehaviorSimilarityProfile> profiles =
            new LinkedHashMap<String, BehaviorSimilarityProfile>();
    private final BehaviorSimilarityCalculator calculator =
            new BehaviorSimilarityCalculator();

    public synchronized boolean put(BehaviorSimilarityProfile profile) {
        if (profile == null) {
            return false;
        }
        profiles.put(profile.getPlayerId(), profile);
        return true;
    }

    public synchronized boolean remove(String playerId) {
        return playerId != null && profiles.remove(playerId) != null;
    }

    public synchronized BehaviorSimilarityResult compare(String firstId, String secondId) {
        BehaviorSimilarityProfile first = profiles.get(firstId);
        BehaviorSimilarityProfile second = profiles.get(secondId);
        if (first == null || second == null || firstId.equals(secondId)) {
            return null;
        }
        return calculator.compare(first, second);
    }

    public synchronized List<BehaviorSimilarityResult> findSimilar(
            String playerId,
            double minimumScore) {
        if (Double.isNaN(minimumScore)
                || Double.isInfinite(minimumScore)
                || minimumScore < 0.0D
                || minimumScore > 1.0D) {
            throw new IllegalArgumentException("Similarity threshold must be finite and between 0 and 1.");
        }

        BehaviorSimilarityProfile source = profiles.get(playerId);
        if (source == null) {
            return Collections.emptyList();
        }

        List<BehaviorSimilarityResult> results = new ArrayList<BehaviorSimilarityResult>();
        for (BehaviorSimilarityProfile candidate : profiles.values()) {
            if (candidate.getPlayerId().equals(playerId)) {
                continue;
            }

            BehaviorSimilarityResult result = calculator.compare(source, candidate);
            if (result.getScore() >= minimumScore) {
                results.add(result);
            }
        }

        Collections.sort(results, new Comparator<BehaviorSimilarityResult>() {
            @Override
            public int compare(BehaviorSimilarityResult first, BehaviorSimilarityResult second) {
                return Double.compare(second.getScore(), first.getScore());
            }
        });
        return Collections.unmodifiableList(results);
    }

    public synchronized List<BehaviorSimilarityProfile> profiles() {
        return Collections.unmodifiableList(
                new ArrayList<BehaviorSimilarityProfile>(profiles.values()));
    }

    public synchronized void clear() {
        profiles.clear();
    }
}
