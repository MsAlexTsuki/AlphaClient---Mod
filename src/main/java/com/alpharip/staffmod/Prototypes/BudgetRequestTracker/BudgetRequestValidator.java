package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.List;

/** Validates request fields and safe monetary values before creation. */
public final class BudgetRequestValidator {
    public BudgetValidationResult validate(BudgetRequestDraft draft) {
        List<BudgetValidationIssue> issues = new ArrayList<BudgetValidationIssue>();
        if (draft == null) {
            issues.add(new BudgetValidationIssue("request", "Request data is required."));
            return new BudgetValidationResult(issues);
        }
        required(issues, "id", draft.getId());
        required(issues, "requesterId", draft.getRequesterId());
        required(issues, "title", draft.getTitle());
        required(issues, "description", draft.getDescription());
        if (draft.getAmount() == null) {
            issues.add(new BudgetValidationIssue("amount", "Amount is required."));
        } else if (draft.getAmount().isNegative()) {
            issues.add(new BudgetValidationIssue("amount", "Amount cannot be negative."));
        }
        if (draft.getCategory() == null) {
            issues.add(new BudgetValidationIssue("category", "Category is required."));
        }
        return new BudgetValidationResult(issues);
    }

    private void required(List<BudgetValidationIssue> issues, String field, String value) {
        if (value == null || value.trim().isEmpty()) {
            issues.add(new BudgetValidationIssue(field, field + " is required."));
        }
    }
}
