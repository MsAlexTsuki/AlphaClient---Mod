package com.alpharip.staffmod.prototypes.budget;

/** Policy contract for amount/category-based approval limits. */
public interface BudgetApprovalPolicy {
    BudgetValidationResult validateApproval(BudgetRequest request, BudgetMoney availableBudget);
}
