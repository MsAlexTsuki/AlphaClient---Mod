package com.alpharip.staffmod.chatspamfilter;

public final class SpamFinding {
    private final SpamCategory category;
    private final SpamSeverity severity;
    private final int score;
    private final String detail;

    public SpamFinding(SpamCategory category, SpamSeverity severity, int score, String detail) {
        if (category == null || severity == null) throw new IllegalArgumentException("category and severity are required");
        if (score < 0 || score > 100) throw new IllegalArgumentException("score must be between 0 and 100");
        this.category = category;
        this.severity = severity;
        this.score = score;
        this.detail = detail == null ? "" : detail;
    }

    public SpamCategory getCategory() { return category; }
    public SpamSeverity getSeverity() { return severity; }
    public int getScore() { return score; }
    public String getDetail() { return detail; }
}