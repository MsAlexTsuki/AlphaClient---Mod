package com.alpharip.staffmod.chatspamfilter;

public final class SpamSignal {
    private final SpamCategory category;
    private final int score;
    private final String detail;

    public SpamSignal(SpamCategory category, int score, String detail) {
        if (category == null) throw new IllegalArgumentException("category is required");
        if (score < 0 || score > 100) throw new IllegalArgumentException("score must be between 0 and 100");
        this.category = category;
        this.score = score;
        this.detail = detail == null ? "" : detail;
    }

    public SpamCategory getCategory() { return category; }
    public int getScore() { return score; }
    public String getDetail() { return detail; }
}