package com.alpharip.staffmod.chatspamfilter;

public final class SpamSettings {
    private final boolean enabled;
    private final int scoreThreshold;
    private final int maxMessageLength;
    private final int maxPlayers;
    private final int historyCapacity;
    private final long floodWindowMillis;
    private final int floodMessageLimit;
    private final long duplicateWindowMillis;
    private final double similarityThreshold;
    private final int repeatedCharacterLimit;
    private final int capsMinimumLetters;
    private final double capsRatioThreshold;
    private final int linkLimit;
    private final long cooldownMillis;

    public SpamSettings(boolean enabled, int scoreThreshold, int maxMessageLength, int maxPlayers,
            int historyCapacity, long floodWindowMillis, int floodMessageLimit, long duplicateWindowMillis,
            double similarityThreshold, int repeatedCharacterLimit, int capsMinimumLetters,
            double capsRatioThreshold, int linkLimit, long cooldownMillis) {
        this.enabled = enabled;
        this.scoreThreshold = scoreThreshold;
        this.maxMessageLength = maxMessageLength;
        this.maxPlayers = maxPlayers;
        this.historyCapacity = historyCapacity;
        this.floodWindowMillis = floodWindowMillis;
        this.floodMessageLimit = floodMessageLimit;
        this.duplicateWindowMillis = duplicateWindowMillis;
        this.similarityThreshold = similarityThreshold;
        this.repeatedCharacterLimit = repeatedCharacterLimit;
        this.capsMinimumLetters = capsMinimumLetters;
        this.capsRatioThreshold = capsRatioThreshold;
        this.linkLimit = linkLimit;
        this.cooldownMillis = cooldownMillis;
    }

    public static SpamSettings defaults() {
        return new SpamSettings(true, 60, 12000, 2048, 2000, 5000L, 6, 10000L,
            0.88, 8, 12, 0.80, 2, 3000L);
    }

    public boolean isEnabled() { return enabled; }
    public int getScoreThreshold() { return scoreThreshold; }
    public int getMaxMessageLength() { return maxMessageLength; }
    public int getMaxPlayers() { return maxPlayers; }
    public int getHistoryCapacity() { return historyCapacity; }
    public long getFloodWindowMillis() { return floodWindowMillis; }
    public int getFloodMessageLimit() { return floodMessageLimit; }
    public long getDuplicateWindowMillis() { return duplicateWindowMillis; }
    public double getSimilarityThreshold() { return similarityThreshold; }
    public int getRepeatedCharacterLimit() { return repeatedCharacterLimit; }
    public int getCapsMinimumLetters() { return capsMinimumLetters; }
    public double getCapsRatioThreshold() { return capsRatioThreshold; }
    public int getLinkLimit() { return linkLimit; }
    public long getCooldownMillis() { return cooldownMillis; }
}