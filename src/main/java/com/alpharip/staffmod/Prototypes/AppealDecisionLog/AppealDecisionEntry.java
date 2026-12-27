package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.time.Instant;

/** Immutable, append-only record of one decision made about an appeal. */
public final class AppealDecisionEntry {
    private final String id;
    private final String appealId;
    private final String actorId;
    private final AppealDecisionType decision;
    private final String rationale;
    private final Instant decidedAt;
    private final String supersedesDecisionId;

    public AppealDecisionEntry(String id, String appealId, String actorId,
            AppealDecisionType decision, String rationale, Instant decidedAt,
            String supersedesDecisionId) {
        this.id = required(id, "id");
        this.appealId = required(appealId, "appealId");
        this.actorId = required(actorId, "actorId");
        if (decision == null || decidedAt == null) throw new IllegalArgumentException("Decision and timestamp are required");
        this.decision = decision;
        this.rationale = clean(rationale);
        this.decidedAt = decidedAt;
        this.supersedesDecisionId = clean(supersedesDecisionId);
    }
    private static String required(String value, String field) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(field + " is required");
        return value.trim();
    }
    private static String clean(String value) { return value == null ? "" : value.trim(); }
    public String getId() { return id; }
    public String getAppealId() { return appealId; }
    public String getActorId() { return actorId; }
    public AppealDecisionType getDecision() { return decision; }
    public String getRationale() { return rationale; }
    public Instant getDecidedAt() { return decidedAt; }
    public String getSupersedesDecisionId() { return supersedesDecisionId; }
}
