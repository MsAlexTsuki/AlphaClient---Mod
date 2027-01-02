package com.alpharip.staffmod.chatspamfilter;

public final class SpamRule {
    private final SpamCategory category;
    private final boolean enabled;
    private final int threshold;
    private final int weight;

    public SpamRule(SpamCategory category, boolean enabled, int threshold, int weight) {
        if (category == null) throw new IllegalArgumentException("category is required");
        if (threshold < 1 || threshold > 100) throw new IllegalArgumentException("threshold must be 1..100");
        if (weight < 1 || weight > 100) throw new IllegalArgumentException("weight must be 1..100");
        this.category = category;
        this.enabled = enabled;
        this.threshold = threshold;
        this.weight = weight;
    }

    public SpamCategory getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public int getThreshold() { return threshold; }
    public int getWeight() { return weight; }
}