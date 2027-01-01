package com.alpharip.staffmod.prototypes.budget;

import java.time.Instant;

/** Immutable audit record. */
public final class BudgetAuditEntry {
    private final String id;
    private final String actorId;
    private final String subjectId;
    private final BudgetAuditAction action;
    private final String details;
    private final Instant timestamp;

    public BudgetAuditEntry(String id, String actorId, String subjectId,
                            BudgetAuditAction action, String details, Instant timestamp) {
        this.id = required(id);
        this.actorId = required(actorId);
        this.subjectId = required(subjectId);
        if (action == null || timestamp == null) throw new IllegalArgumentException("Action and timestamp are required.");
        this.action = action;
        this.details = details == null ? "" : details;
        this.timestamp = timestamp;
    }

    private static String required(String value) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Audit identifiers are required.");
        return value.trim();
    }

    public String getId() { return id; }
    public String getActorId() { return actorId; }
    public String getSubjectId() { return subjectId; }
    public BudgetAuditAction getAction() { return action; }
    public String getDetails() { return details; }
    public Instant getTimestamp() { return timestamp; }
}
