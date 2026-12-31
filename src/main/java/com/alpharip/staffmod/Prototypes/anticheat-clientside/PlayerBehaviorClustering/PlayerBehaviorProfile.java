package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Immutable set of observed behavioral features for one player. */
public final class PlayerBehaviorProfile {
    private final String playerId;
    private final Set<String> features;

    public PlayerBehaviorProfile(String playerId, Set<String> features) {
        if (playerId == null || playerId.trim().isEmpty() || features == null) {
            throw new IllegalArgumentException("Player ID and features are required.");
        }
        Set<String> normalized = new LinkedHashSet<String>();
        for (String feature : features) {
            if (feature != null && !feature.trim().isEmpty()) {
                normalized.add(feature.trim());
            }
        }
        this.playerId = playerId.trim();
        this.features = Collections.unmodifiableSet(normalized);
    }

    public String getPlayerId() { return playerId; }
    public Set<String> getFeatures() { return features; }
}
