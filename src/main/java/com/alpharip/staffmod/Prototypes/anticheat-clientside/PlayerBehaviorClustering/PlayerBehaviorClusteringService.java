package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Deterministic greedy clustering by Jaccard feature similarity. */
public final class PlayerBehaviorClusteringService {
    private final PlayerBehaviorClustering clustering;
    private final Map<String, PlayerBehaviorProfile> profiles =
            new LinkedHashMap<String, PlayerBehaviorProfile>();
    private final Map<String, PlayerBehaviorProfile> representatives =
            new LinkedHashMap<String, PlayerBehaviorProfile>();
    private final double threshold;

    public PlayerBehaviorClusteringService(double threshold) {
        this(new PlayerBehaviorClustering(), threshold);
    }

    public PlayerBehaviorClusteringService(PlayerBehaviorClustering clustering, double threshold) {
        if (clustering == null || threshold < 0.0D || threshold > 1.0D) {
            throw new IllegalArgumentException("Clustering engine and threshold from 0 to 1 are required.");
        }
        this.clustering = clustering;
        this.threshold = threshold;
    }

    public synchronized PlayerClusterAssignment add(PlayerBehaviorProfile profile) {
        if (profile == null) {
            return null;
        }
        PlayerBehaviorProfile best = null;
        double bestScore = -1.0D;

        for (PlayerBehaviorProfile representative : representatives.values()) {
            double score = similarity(profile, representative);
            if (score > bestScore) {
                best = representative;
                bestScore = score;
            }
        }

        String clusterId;
        double score;
        if (best != null && bestScore >= threshold) {
            clusterId = best.getPlayerId();
            score = bestScore;
        } else {
            clusterId = profile.getPlayerId();
            score = 1.0D;
            representatives.put(clusterId, profile);
        }

        profiles.put(profile.getPlayerId(), profile);
        clustering.assign(profile.getPlayerId(), clusterId);
        return new PlayerClusterAssignment(profile.getPlayerId(), clusterId, score);
    }

    public synchronized List<PlayerBehaviorCluster> clusters() {
        Map<String, List<String>> members = new LinkedHashMap<String, List<String>>();
        for (Map.Entry<String, PlayerBehaviorProfile> entry : profiles.entrySet()) {
            String clusterId = clustering.clusterOf(entry.getKey());
            if (clusterId == null) {
                continue;
            }
            List<String> group = members.get(clusterId);
            if (group == null) {
                group = new ArrayList<String>();
                members.put(clusterId, group);
            }
            group.add(entry.getKey());
        }

        List<PlayerBehaviorCluster> result = new ArrayList<PlayerBehaviorCluster>();
        for (Map.Entry<String, List<String>> entry : members.entrySet()) {
            result.add(new PlayerBehaviorCluster(entry.getKey(), entry.getValue()));
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized void clear() {
        profiles.clear();
        representatives.clear();
        clustering.clear();
    }

    private double similarity(PlayerBehaviorProfile first, PlayerBehaviorProfile second) {
        if (first.getFeatures().isEmpty() && second.getFeatures().isEmpty()) {
            return 1.0D;
        }
        java.util.Set<String> intersection =
                new java.util.HashSet<String>(first.getFeatures());
        intersection.retainAll(second.getFeatures());
        java.util.Set<String> union =
                new java.util.HashSet<String>(first.getFeatures());
        union.addAll(second.getFeatures());
        return union.isEmpty() ? 0.0D : (double) intersection.size() / (double) union.size();
    }
}
