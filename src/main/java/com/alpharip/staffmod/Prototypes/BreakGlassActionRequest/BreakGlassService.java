package com.alpharip.staffmod.prototypes.breakglass;

import java.util.EnumSet;
import java.util.Set;

/** Orchestrates the review workflow. It never issues or activates emergency access. */
public final class BreakGlassService {
    private final BreakGlassStore store;
    private final BreakGlassAuditStore audit;
    private final BreakGlassReviewerAuthorizer authorizer;
    private final BreakGlassRequestValidator validator;
    private final BreakGlassSettings settings;
    private final BreakGlassClock clock;
    private final BreakGlassIdGenerator ids;

    public BreakGlassService(BreakGlassStore store, BreakGlassAuditStore audit,
                             BreakGlassReviewerAuthorizer authorizer,
                             BreakGlassRequestValidator validator, BreakGlassSettings settings,
                             BreakGlassClock clock, BreakGlassIdGenerator ids) {
        if (store == null || audit == null || authorizer == null || validator == null
                || settings == null || clock == null || ids == null) {
            throw new IllegalArgumentException("all workflow dependencies are required");
        }
        this.store = store;
        this.audit = audit;
        this.authorizer = authorizer;
        this.validator = validator;
        this.settings = settings;
        this.clock = clock;
        this.ids = ids;
    }

    public synchronized BreakGlassOperationResult create(BreakGlassRequester requester,
                                                           String reason,
                                                           Set<BreakGlassScope> scopes) {
        if (!settings.isEnabled()) return failure("DISABLED", "Break-glass requests are disabled.");
        BreakGlassValidationResult validation = validator.validate(requester, reason, scopes, settings);
        if (!validation.isValid()) {
            return failure("INVALID_REQUEST", validation.getIssues().get(0).getMessage());
        }
        int pending = 0;
        for (BreakGlassRequestRecord item : store.snapshot()) {
            if (item.getStatus() == BreakGlassStatus.PENDING) pending++;
        }
        if (pending >= settings.getMaximumOpenRequests()) {
            return failure("OPEN_LIMIT", "The open request limit has been reached.");
        }
        String id = ids.nextId();
        if (id == null || id.trim().isEmpty() || store.findById(id) != null) {
            return failure("ID_COLLISION", "A unique request ID could not be generated.");
        }
        long now = clock.now();
        BreakGlassRequestRecord request =
                new BreakGlassRequestRecord(id, requester, reason, EnumSet.copyOf(scopes), now);
        store.insert(request);
        audit.append(new BreakGlassAuditEntry(id, requester.getAccountId(),
                BreakGlassAuditType.REQUEST_CREATED, "Request submitted for review.", now));
        return success("CREATED", "Request submitted for review.", request);
    }

    public synchronized BreakGlassOperationResult review(String requestId, String reviewerId,
                                                           BreakGlassDecisionType decision,
                                                           String note) {
        BreakGlassRequestRecord current = store.findById(requestId);
        if (current == null) return failure("NOT_FOUND", "Request was not found.");
        if (reviewerId == null || !authorizer.canReview(reviewerId, current)) {
            return failure("NOT_AUTHORIZED", "Reviewer authorization was denied.");
        }
        if (current.getStatus() != BreakGlassStatus.PENDING) {
            return failure("NOT_PENDING", "Only pending requests can be reviewed.");
        }
        if (current.getDecisions().size() >= settings.getMaximumDecisionsPerRequest()) {
            return failure("DECISION_LIMIT", "The decision limit has been reached.");
        }
        if (reviewerId.equals(current.getRequester().getAccountId())) {
            return failure("SELF_REVIEW", "Requesters cannot review their own requests.");
        }
        if (decision == null) return failure("INVALID_DECISION", "A decision is required.");

        long now = clock.now();
        BreakGlassReviewDecision entry = new BreakGlassReviewDecision(reviewerId, decision, note, now);
        BreakGlassStatus next = decision == BreakGlassDecisionType.APPROVE
                ? BreakGlassStatus.APPROVED
                : decision == BreakGlassDecisionType.REJECT
                ? BreakGlassStatus.REJECTED : BreakGlassStatus.PENDING;
        BreakGlassRequestRecord updated = current.review(entry, next);
        store.update(updated);
        BreakGlassAuditType type = decision == BreakGlassDecisionType.APPROVE
                ? BreakGlassAuditType.REQUEST_APPROVED
                : decision == BreakGlassDecisionType.REJECT
                ? BreakGlassAuditType.REQUEST_REJECTED
                : BreakGlassAuditType.REQUEST_CHANGES_REQUESTED;
        audit.append(new BreakGlassAuditEntry(requestId, reviewerId, type, entry.getNote(), now));
        String message = decision == BreakGlassDecisionType.APPROVE
                ? "Review approved; no access was granted."
                : decision == BreakGlassDecisionType.REJECT
                ? "Request rejected." : "Changes requested; request remains pending.";
        return success("REVIEW_RECORDED", message, updated);
    }

    public synchronized BreakGlassOperationResult cancel(String requestId, String requesterId) {
        BreakGlassRequestRecord current = store.findById(requestId);
        if (current == null) return failure("NOT_FOUND", "Request was not found.");
        if (requesterId == null || !requesterId.equals(current.getRequester().getAccountId())) {
            return failure("NOT_OWNER", "Only the requester can cancel this request.");
        }
        if (current.getStatus() != BreakGlassStatus.PENDING) {
            return failure("NOT_PENDING", "Only pending requests can be cancelled.");
        }
        long now = clock.now();
        BreakGlassRequestRecord updated = current.cancel(now);
        store.update(updated);
        audit.append(new BreakGlassAuditEntry(requestId, requesterId,
                BreakGlassAuditType.REQUEST_CANCELLED, "Requester cancelled the request.", now));
        return success("CANCELLED", "Request cancelled.", updated);
    }

    private BreakGlassOperationResult failure(String code, String message) {
        return new BreakGlassOperationResult(false, code, message, null);
    }

    private BreakGlassOperationResult success(String code, String message,
                                               BreakGlassRequestRecord request) {
        return new BreakGlassOperationResult(true, code, message, request);
    }
}
