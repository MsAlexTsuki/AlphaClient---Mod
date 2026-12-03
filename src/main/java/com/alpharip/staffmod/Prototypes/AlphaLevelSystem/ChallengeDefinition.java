package com.alpharip.staffmod.alphalevelsystem;

/** Configurable task definition. Metric keys are emitted by approved gameplay/client adapters. */
public final class ChallengeDefinition {
    private final String id;
    private final String title;
    private final String description;
    private final ChallengeCategory category;
    private final ChallengeCadence cadence;
    private final String metricKey;
    private final long target;
    private final long xpReward;

    public ChallengeDefinition(String id, String title, String description, ChallengeCategory category,
                               ChallengeCadence cadence, String metricKey, long target, long xpReward) {
        if (isBlank(id) || isBlank(title) || isBlank(metricKey)) throw new IllegalArgumentException("id, title and metricKey are required");
        if (category == null || cadence == null || target <= 0L || xpReward <= 0L)
            throw new IllegalArgumentException("category, cadence, target and XP reward must be valid");
        this.id = id;
        this.title = title;
        this.description = description == null ? "" : description;
        this.category = category;
        this.cadence = cadence;
        this.metricKey = metricKey;
        this.target = target;
        this.xpReward = xpReward;
    }

    private static boolean isBlank(String value) { return value == null || value.trim().isEmpty(); }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public ChallengeCategory getCategory() { return category; }
    public ChallengeCadence getCadence() { return cadence; }
    public String getMetricKey() { return metricKey; }
    public long getTarget() { return target; }
    public long getXpReward() { return xpReward; }
}
