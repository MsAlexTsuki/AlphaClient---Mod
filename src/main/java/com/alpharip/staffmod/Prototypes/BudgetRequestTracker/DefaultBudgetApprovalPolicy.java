package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.List;

/** Requires a positive amount, matching currency and sufficient available budget. */
public final class DefaultBudgetApprovalPolicy implements BudgetApprovalPolicy {
    public BudgetValidationResult validateApproval(BudgetRequest request, BudgetMoney availableBudget) {
        List<BudgetValidationIssue> issues = new ArrayList<BudgetValidationIssue>();
        if (request == null || availableBudget == null) {
            issues.add(new BudgetValidationIssue("budget", "Request and available budget are required."));
        } else {
            if (request.getRequested().getAmount().signum() <= 0) {
                issues.add(new BudgetValidationIssue("amount", "Approved requests must have a positive amount."));
            }
            if (!request.getRequested().getCurrency().equals(availableBudget.getCurrency())) {
                issues.add(new BudgetValidationIssue("currency", "Request and budget currencies must match."));
            } else if (request.getRequested().isGreaterThan(availableBudget)) {
                issues.add(new BudgetValidationIssue("amount", "Requested amount exceeds available budget."));
            }
        }
        return new BudgetValidationResult(issues);
    }
}
