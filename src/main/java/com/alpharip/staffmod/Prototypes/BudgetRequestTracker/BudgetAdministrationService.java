package com.alpharip.staffmod.prototypes.budget;

import java.time.Clock;
import java.util.UUID;

/** Creates and adjusts budget allocations behind a host authorization check. */
public final class BudgetAdministrationService {
    private final BudgetAllocationRepository budgets;
    private final BudgetAuditRepository audit;
    private final BudgetReviewerAuthorizer authorizer;
    private final Clock clock;

    public BudgetAdministrationService(BudgetAllocationRepository budgets, BudgetAuditRepository audit,
                                       BudgetReviewerAuthorizer authorizer, Clock clock) {
        if (budgets == null || audit == null || authorizer == null || clock == null) {
            throw new IllegalArgumentException("Dependencies are required.");
        }
        this.budgets = budgets;
        this.audit = audit;
        this.authorizer = authorizer;
        this.clock = clock;
    }

    public synchronized boolean create(String actorId, String key, String name, BudgetMoney limit) {
        if (!authorizer.canManageBudget(actorId, key)) return false;
        if (budgets.find(key) != null || limit == null || limit.isNegative()) return false;
        BudgetMoney zero = new BudgetMoney(java.math.BigDecimal.ZERO, limit.getCurrency());
        budgets.save(new BudgetAllocation(key, name, limit, zero, zero));
        audit.append(new BudgetAuditEntry(UUID.randomUUID().toString(), actorId, key,
                BudgetAuditAction.BUDGET_CREATED, limit.toString(), clock.instant()));
        return true;
    }

    public synchronized boolean changeLimit(String actorId, String key, BudgetMoney limit) {
        if (!authorizer.canManageBudget(actorId, key)) return false;
        BudgetAllocation current = budgets.find(key);
        if (current == null || limit == null || limit.isNegative()
                || !current.getLimit().getCurrency().equals(limit.getCurrency())) return false;
        if (limit.isGreaterThan(current.getLimit())
                || limit.compareTo(current.getReserved().add(current.getSpent())) >= 0) {
            BudgetAllocation updated = new BudgetAllocation(key, current.getName(), limit,
                    current.getReserved(), current.getSpent());
            budgets.save(updated);
            audit.append(new BudgetAuditEntry(UUID.randomUUID().toString(), actorId, key,
                    BudgetAuditAction.BUDGET_UPDATED, limit.toString(), clock.instant()));
            return true;
        }
        return false;
    }
}
