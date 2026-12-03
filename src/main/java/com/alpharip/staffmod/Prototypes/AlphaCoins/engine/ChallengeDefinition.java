package com.alpharip.staffmod.AlphaCoins.engine;

/** Immutable, reusable challenge template. A template can be assigned to any timed period. */
public final class ChallengeDefinition {
    private final String id;
    private final String title;
    private final String description;
    private final String metric;
    private final ChallengePeriod period;
    private final long target;
    private final long reward;

    public ChallengeDefinition(String id, String title, String description, String metric,
                               ChallengePeriod period, long target, long reward) {
        if (blank(id) || blank(title) || blank(metric) || period == null
                || period == ChallengePeriod.LIFETIME || target <= 0L || reward <= 0L) {
            throw new IllegalArgumentException("Invalid challenge definition.");
        }
        this.id = id.trim();
        this.title = title.trim();
        this.description = description == null ? "" : description;
        this.metric = metric.trim().toUpperCase(java.util.Locale.ROOT);
        this.period = period;
        this.target = target;
        this.reward = reward;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getMetric() { return metric; }
    public ChallengePeriod getPeriod() { return period; }
    public long getTarget() { return target; }
    public long getReward() { return reward; }

    private static boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
