package com.alpharip.staffmod.prototypes.budget;

/** Secure default: no reviewer or budget-management action is authorized. */
public final class DenyAllBudgetReviewerAuthorizer implements BudgetReviewerAuthorizer {
    public boolean canReview(String actorId, BudgetRequest request) { return false; }
    public boolean canManageBudget(String actorId, String budgetKey) { return false; }
}
