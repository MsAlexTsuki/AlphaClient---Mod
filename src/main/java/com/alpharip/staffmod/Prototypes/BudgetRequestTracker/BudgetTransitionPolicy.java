package com.alpharip.staffmod.prototypes.budget;

/** Defines legal state transitions for requests. */
public final class BudgetTransitionPolicy {
    public boolean canTransition(BudgetRequestStatus current, BudgetRequestStatus next) {
        if (current == null || next == null || current == next) return false;
        switch (current) {
            case PENDING:
                return next == BudgetRequestStatus.UNDER_REVIEW
                        || next == BudgetRequestStatus.CANCELLED;
            case UNDER_REVIEW:
                return next == BudgetRequestStatus.NEEDS_CHANGES
                        || next == BudgetRequestStatus.APPROVED
                        || next == BudgetRequestStatus.REJECTED;
            case NEEDS_CHANGES:
                return next == BudgetRequestStatus.PENDING
                        || next == BudgetRequestStatus.CANCELLED;
            case APPROVED:
            case REJECTED:
            case CANCELLED:
            default:
                return false;
        }
    }
}
