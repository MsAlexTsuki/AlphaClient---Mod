package com.alpharip.staffmod.prototypes.budget;

import java.time.Clock;
import java.util.UUID;

/** Applies authorized and explicitly validated workflow transitions. */
public final class BudgetReviewService {
    private final BudgetRequestRepository requests;
    private final BudgetAllocationRepository budgets;
    private final BudgetAuditRepository audit;
    private final BudgetReviewerAuthorizer authorizer;
    private final BudgetApprovalPolicy approvalPolicy;
    private final BudgetTransitionPolicy transitions;
    private final Clock clock;

    public BudgetReviewService(BudgetRequestRepository requests, BudgetAllocationRepository budgets,
                               BudgetAuditRepository audit, BudgetReviewerAuthorizer authorizer,
                               BudgetApprovalPolicy approvalPolicy, Clock clock) {
        if (requests == null || budgets == null || audit == null || authorizer == null
                || approvalPolicy == null || clock == null) throw new IllegalArgumentException("Dependencies are required.");
        this.requests = requests;
        this.budgets = budgets;
        this.audit = audit;
        this.authorizer = authorizer;
        this.approvalPolicy = approvalPolicy;
        this.clock = clock;
        this.transitions = new BudgetTransitionPolicy();
    }

    public synchronized BudgetRequestResult transition(String requestId, String actorId,
                                                        BudgetRequestStatus next, String budgetKey,
                                                        String comment) {
        BudgetRequest current = requests.find(requestId);
        if (current == null) return failure("Unknown request.");
        if (actorId == null || actorId.trim().isEmpty() || !authorizer.canReview(actorId, current)) {
            return failure("Reviewer is not authorized.");
        }
        if (!transitions.canTransition(current.getStatus(), next)) {
            return failure("This status transition is not permitted.");
        }
        if (next == BudgetRequestStatus.APPROVED) {
            BudgetAllocation allocation = budgets.find(budgetKey);
            if (allocation == null) return failure("A valid budget allocation is required for approval.");
            BudgetValidationResult approval = approvalPolicy.validateApproval(current, allocation.available());
            if (!approval.isValid()) return new BudgetRequestResult(false, "Approval policy rejected this request.", current, approval);
            budgets.save(allocation.reserve(current.getRequested()));
        }
        BudgetRequest updated = current.withStatus(next, actorId, comment, clock.instant());
        requests.update(updated);
        BudgetAuditAction action = actionFor(next);
        audit.append(new BudgetAuditEntry(UUID.randomUUID().toString(), actorId, requestId,
                action, comment == null ? "" : comment, clock.instant()));
        return new BudgetRequestResult(true, "Request status updated.", updated, null);
    }

    private BudgetAuditAction actionFor(BudgetRequestStatus status) {
        switch (status) {
            case UNDER_REVIEW: return BudgetAuditAction.REVIEW_STARTED;
            case NEEDS_CHANGES: return BudgetAuditAction.CHANGES_REQUESTED;
            case APPROVED: return BudgetAuditAction.REQUEST_APPROVED;
            case REJECTED: return BudgetAuditAction.REQUEST_REJECTED;
            case CANCELLED: return BudgetAuditAction.REQUEST_CANCELLED;
            default: throw new IllegalArgumentException("Unsupported review status.");
        }
    }

    private BudgetRequestResult failure(String message) {
        return new BudgetRequestResult(false, message, null, null);
    }
}
