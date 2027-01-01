package com.alpharip.staffmod.prototypes.budget;

import java.time.Clock;
import java.util.UUID;

/** Converts reserved approval into recorded expenditure. */
public final class BudgetExpenditureService {
    private final BudgetAllocationRepository budgets;
    private final BudgetAuditRepository audit;
    private final BudgetReviewerAuthorizer authorizer;
    private final Clock clock;

    public BudgetExpenditureService(BudgetAllocationRepository budgets, BudgetAuditRepository audit,
                                    BudgetReviewerAuthorizer authorizer, Clock clock) {
        if (budgets == null || audit == null || authorizer == null || clock == null) throw new IllegalArgumentException("Dependencies are required.");
        this.budgets = budgets;
        this.audit = audit;
        this.authorizer = authorizer;
        this.clock = clock;
    }

    public synchronized boolean record(String actorId, String budgetKey, BudgetMoney amount, String reference) {
        if (!authorizer.canManageBudget(actorId, budgetKey)) return false;
        BudgetAllocation current = budgets.find(budgetKey);
        if (current == null || amount == null || amount.isNegative() || amount.isZeroOrPositive() == false
                || !current.getReserved().getCurrency().equals(amount.getCurrency())
                || amount.isGreaterThan(current.getReserved())) return false;
        budgets.save(current.recordSpend(amount));
        audit.append(new BudgetAuditEntry(UUID.randomUUID().toString(), actorId, budgetKey,
                BudgetAuditAction.EXPENDITURE_RECORDED, amount + " reference=" + (reference == null ? "" : reference),
                clock.instant()));
        return true;
    }
}
