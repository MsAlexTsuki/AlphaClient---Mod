package com.alpharip.staffmod.prototypes.breakglass;

/** Immutable reviewer decision, including actor, note and decision time. */
public final class BreakGlassReviewDecision {
    private final String reviewerId;
    private final BreakGlassDecisionType type;
    private final String note;
    private final long decidedAt;

    public BreakGlassReviewDecision(String reviewerId, BreakGlassDecisionType type,
                                    String note, long decidedAt) {
        if (reviewerId == null || reviewerId.trim().isEmpty() || type == null || decidedAt < 0L) {
            throw new IllegalArgumentException("reviewer, decision type and valid timestamp are required");
        }
        this.reviewerId = reviewerId.trim();
        this.type = type;
        this.note = note == null ? "" : note.trim();
        this.decidedAt = decidedAt;
    }

    public String getReviewerId() { return reviewerId; }
    public BreakGlassDecisionType getType() { return type; }
    public String getNote() { return note; }
    public long getDecidedAt() { return decidedAt; }
}
