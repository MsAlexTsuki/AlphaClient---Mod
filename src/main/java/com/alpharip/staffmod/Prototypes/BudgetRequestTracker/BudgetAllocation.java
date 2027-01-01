package com.alpharip.staffmod.prototypes.budget;

/** Approved budget capacity for one named budget and currency. */
public final class BudgetAllocation {
    private final String key;
    private final String name;
    private final BudgetMoney limit;
    private final BudgetMoney reserved;
    private final BudgetMoney spent;

    public BudgetAllocation(String key, String name, BudgetMoney limit,
                            BudgetMoney reserved, BudgetMoney spent) {
        if (key == null || key.trim().isEmpty() || name == null || name.trim().isEmpty()
                || limit == null || reserved == null || spent == null
                || limit.isNegative() || reserved.isNegative() || spent.isNegative()) {
            throw new IllegalArgumentException("Budget allocation fields must be valid and non-negative.");
        }
        if (!limit.getCurrency().equals(reserved.getCurrency())
                || !limit.getCurrency().equals(spent.getCurrency())) {
            throw new IllegalArgumentException("Budget allocation currencies must match.");
        }
        this.key = key.trim();
        this.name = name.trim();
        this.limit = limit;
        this.reserved = reserved;
        this.spent = spent;
    }

    public BudgetMoney available() { return limit.subtract(reserved).subtract(spent); }

    public BudgetAllocation reserve(BudgetMoney amount) {
        return new BudgetAllocation(key, name, limit, reserved.add(amount), spent);
    }

    public BudgetAllocation release(BudgetMoney amount) {
        return new BudgetAllocation(key, name, limit, reserved.subtract(amount), spent);
    }

    public BudgetAllocation recordSpend(BudgetMoney amount) {
        return new BudgetAllocation(key, name, limit, reserved.subtract(amount), spent.add(amount));
    }

    public String getKey() { return key; }
    public String getName() { return name; }
    public BudgetMoney getLimit() { return limit; }
    public BudgetMoney getReserved() { return reserved; }
    public BudgetMoney getSpent() { return spent; }
}
