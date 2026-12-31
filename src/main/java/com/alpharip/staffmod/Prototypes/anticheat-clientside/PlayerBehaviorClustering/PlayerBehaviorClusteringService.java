package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Deterministic greedy clustering by Jaccard feature similarity. */
public final class PlayerBehaviorClusteringService {
    private PlayerBehaviorClustering clustering = new PlayerBehaviorClustering();
    private final Map<String, PlayerBehaviorProfile> profiles =
            new LinkedHashMap<String, PlayerBehaviorProfile>();
    private final Map<String, String> clusterByPlayer =
            new LinkedHashMap<String, String>();
    private final Map<String, PlayerBehaviorProfile> representatives =
            new LinkedHashMap<String, PlayerBehaviorProfile>();
    private final double threshold;

    public PlayerBehaviorClusteringService(double threshold) {
        this(new PlayerBehaviorClustering(), threshold);
    }

    public PlayerBehaviorClusteringService(PlayerBehaviorClustering clustering, double threshold) {
        if (clustering == null
                || Double.isNaN(threshold)
                || Double.isInfinite(threshold)
                || threshold < 0.0D
                || threshold > 1.0D) {
            throw new IllegalArgumentException(
                    "Clustering engine and finite threshold from 0 to 1 are required.");
        }
        this.clustering = clustering;
        this.threshold = threshold;
    }

    public synchronized PlayerClusterAssignment add(PlayerBehaviorProfile profile) {
        if (profile == null) {
            return null;
        }

        profiles.put(profile.getPlayerId(), profile);
        recluster();

        String clusterId = clusterByPlayer.get(profile.getPlayerId());
        PlayerBehaviorProfile representative = representatives.get(clusterId);
        double score = representative == null ? 0.0D : similarity(profile, representative);
        return new PlayerClusterAssignment(profile.getPlayerId(), clusterId, score);
    }

    public synchronized List<PlayerBehaviorCluster> clusters() {
        Map<String, List<String>> members = new LinkedHashMap<String, List<String>>();
        for (Map.Entry<String, String> entry : clusterByPlayer.entrySet()) {
            List<String> group = members.get(entry.getValue());
            if (group == null) {
                group = new ArrayList<String>();
                members.put(entry.getValue(), group);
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
        clusterByPlayer.clear();
        representatives.clear();
        clustering = new PlayerBehaviorClustering();
    }

    private void recluster() {
        clusterByPlayer.clear();
        representatives.clear();
        clustering = new PlayerBehaviorClustering();

        for (PlayerBehaviorProfile profile : profiles.values()) {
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
            if (best != null && bestScore >= threshold) {
                clusterId = best.getPlayerId();
            } else {
                clusterId = profile.getPlayerId();
                representatives.put(clusterId, profile);
            }

            clusterByPlayer.put(profile.getPlayerId(), clusterId);
            clustering.assign(clusterId, profile.getPlayerId());
        }
    }

    private double similarity(PlayerBehaviorProfile first, PlayerBehaviorProfile second) {
        if (first.getFeatures().isEmpty() && second.getFeatures().isEmpty()) {
            return 1.0D;
        }

        Set<String> intersection = new HashSet<String>(first.getFeatures());
        intersection.retainAll(second.getFeatures());

        Set<String> union = new HashSet<String>(first.getFeatures());
        union.addAll(second.getFeatures());

        return union.isEmpty()
                ? 0.0D
                : (double) intersection.size() / (double) union.size();
    }
}
