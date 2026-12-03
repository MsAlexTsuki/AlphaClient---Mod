package com.alpharip.staffmod.AlphaCoins.engine;

/** Immutable challenge tier. Multiple tiers can share one chain and metric. */
public final class ChallengeDefinition {
    private final String id;
    private final String chainId;
    private final int stage;
    private final String title;
    private final String description;
    private final String metric;
    private final ChallengePeriod period;
    private final long target;
    private final long reward;

    /** Backwards-compatible constructor for a standalone challenge. */
    public ChallengeDefinition(String id, String title, String description, String metric,
                               ChallengePeriod period, long target, long reward) {
        this(id, id, 1, title, description, metric, period, target, reward);
    }

    /** Creates one milestone in a sequential challenge chain. Targets are cumulative. */
    public ChallengeDefinition(String id, String chainId, int stage, String title,
                               String description, String metric, ChallengePeriod period,
                               long target, long reward) {
        if (blank(id) || blank(chainId) || stage <= 0 || blank(title) || blank(metric)
                || period == null || period == ChallengePeriod.LIFETIME
                || target <= 0L || reward <= 0L) {
            throw new IllegalArgumentException("Invalid challenge definition.");
        }
        this.id = id.trim();
        this.chainId = chainId.trim().toLowerCase(java.util.Locale.ROOT);
        this.stage = stage;
        this.title = title.trim();
        this.description = description == null ? "" : description;
        this.metric = metric.trim().toUpperCase(java.util.Locale.ROOT);
        this.period = period;
        this.target = target;
        this.reward = reward;
    }

    public String getId() { return id; }
    public String getChainId() { return chainId; }
    public int getStage() { return stage; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getMetric() { return metric; }
    public ChallengePeriod getPeriod() { return period; }
    public long getTarget() { return target; }
    public long getReward() { return reward; }

    private static boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
