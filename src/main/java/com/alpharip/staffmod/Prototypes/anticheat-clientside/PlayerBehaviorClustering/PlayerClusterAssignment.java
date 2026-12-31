package com.alpharip.staffmod.staffops.ideas;

/** Describes a player's assigned cluster and similarity to its representative. */
public final class PlayerClusterAssignment {
    private final String playerId;
    private final String clusterId;
    private final double similarity;

    public PlayerClusterAssignment(String playerId, String clusterId, double similarity) {
        this.playerId = playerId;
        this.clusterId = clusterId;
        this.similarity = similarity;
    }

    public String getPlayerId() { return playerId; }
    public String getClusterId() { return clusterId; }
    public double getSimilarity() { return similarity; }
}
