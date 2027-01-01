package com.alpharip.staffmod.prototypes.budget;

/** Host-provided authorization boundary for review and budget administration. */
public interface BudgetReviewerAuthorizer {
    boolean canReview(String actorId, BudgetRequest request);
    boolean canManageBudget(String actorId, String budgetKey);
}
