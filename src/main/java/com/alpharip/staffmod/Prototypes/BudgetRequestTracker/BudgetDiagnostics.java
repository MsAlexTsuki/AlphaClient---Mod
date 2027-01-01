package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Checks repository consistency and highlights unconfigured authorization. */
public final class BudgetDiagnostics {
    public List<String> inspect(BudgetRequestRepository requests, BudgetAllocationRepository budgets,
                                BudgetReviewerAuthorizer authorizer) {
        List<String> issues = new ArrayList<String>();
        if (requests == null) issues.add("Request repository is missing.");
        if (budgets == null) issues.add("Budget allocation repository is missing.");
        if (authorizer == null) issues.add("Reviewer authorization provider is missing.");
        if (authorizer instanceof DenyAllBudgetReviewerAuthorizer) {
            issues.add("Default deny-all authorization is active; host permissions must be connected.");
        }
        if (requests != null) {
            for (BudgetRequest request : requests.findAll()) {
                if (request.getRequested().isNegative()) issues.add("Negative amount found in request " + request.getId());
            }
        }
        if (budgets != null) {
            for (BudgetAllocation allocation : budgets.findAll()) {
                if (allocation.available().isNegative()) issues.add("Budget is over-allocated: " + allocation.getKey());
            }
        }
        return Collections.unmodifiableList(issues);
    }
}
