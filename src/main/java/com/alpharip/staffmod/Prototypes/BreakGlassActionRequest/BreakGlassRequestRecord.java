package com.alpharip.staffmod.prototypes.breakglass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/** Immutable request aggregate; approval is metadata and cannot activate emergency access. */
public final class BreakGlassRequestRecord {
    private final String id;
    private final BreakGlassRequester requester;
    private final String reason;
    private final Set<BreakGlassScope> scopes;
    private final long createdAt;
    private final long updatedAt;
    private final BreakGlassStatus status;
    private final List<BreakGlassReviewDecision> decisions;

    public BreakGlassRequestRecord(String id, BreakGlassRequester requester, String reason,
                                   Set<BreakGlassScope> scopes, long createdAt) {
        this(id, requester, reason, scopes, createdAt, createdAt, BreakGlassStatus.PENDING,
                Collections.<BreakGlassReviewDecision>emptyList());
    }

    private BreakGlassRequestRecord(String id, BreakGlassRequester requester, String reason,
                                    Set<BreakGlassScope> scopes, long createdAt, long updatedAt,
                                    BreakGlassStatus status, List<BreakGlassReviewDecision> decisions) {
        if (blank(id) || requester == null || blank(reason) || scopes == null || scopes.isEmpty()) {
            throw new IllegalArgumentException("request identity, requester, reason and scopes are required");
        }
        if (createdAt < 0L || updatedAt < createdAt || status == null) {
            throw new IllegalArgumentException("request state or timestamps are invalid");
        }
        if (scopes.contains(null)) throw new IllegalArgumentException("scopes cannot contain null");
        this.id = id.trim();
        this.requester = requester;
        this.reason = reason.trim();
        this.scopes = Collections.unmodifiableSet(EnumSet.copyOf(scopes));
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
        this.decisions = Collections.unmodifiableList(new ArrayList<BreakGlassReviewDecision>(decisions));
    }

    public BreakGlassRequestRecord review(BreakGlassReviewDecision decision,
                                          BreakGlassStatus nextStatus) {
        if (status != BreakGlassStatus.PENDING || decision == null || nextStatus == null) {
            throw new IllegalStateException("only pending requests can receive a review decision");
        }
        List<BreakGlassReviewDecision> next = new ArrayList<BreakGlassReviewDecision>(decisions);
        next.add(decision);
        return new BreakGlassRequestRecord(id, requester, reason, scopes, createdAt,
                Math.max(updatedAt, decision.getDecidedAt()), nextStatus, next);
    }

    public BreakGlassRequestRecord cancel(long timestamp) {
        if (status != BreakGlassStatus.PENDING || timestamp < updatedAt) {
            throw new IllegalStateException("request cannot be cancelled in its current state");
        }
        return new BreakGlassRequestRecord(id, requester, reason, scopes, createdAt,
                timestamp, BreakGlassStatus.CANCELLED, decisions);
    }

    public String getId() { return id; }
    public BreakGlassRequester getRequester() { return requester; }
    public String getReason() { return reason; }
    public Set<BreakGlassScope> getScopes() { return scopes; }
    public long getCreatedAt() { return createdAt; }
    public long getUpdatedAt() { return updatedAt; }
    public BreakGlassStatus getStatus() { return status; }
    public List<BreakGlassReviewDecision> getDecisions() { return decisions; }

    private static boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
