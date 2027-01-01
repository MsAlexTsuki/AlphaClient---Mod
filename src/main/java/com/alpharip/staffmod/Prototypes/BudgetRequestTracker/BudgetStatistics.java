package com.alpharip.staffmod.prototypes.budget;

/** Aggregated totals for one currency. */
public final class BudgetStatistics {
    private final int requestCount;
    private final int approvedCount;
    private final int rejectedCount;
    private final BudgetMoney requestedTotal;
    private final BudgetMoney approvedTotal;

    public BudgetStatistics(int requestCount, int approvedCount, int rejectedCount,
                            BudgetMoney requestedTotal, BudgetMoney approvedTotal) {
        this.requestCount = requestCount;
        this.approvedCount = approvedCount;
        this.rejectedCount = rejectedCount;
        this.requestedTotal = requestedTotal;
        this.approvedTotal = approvedTotal;
    }

    public int getRequestCount() { return requestCount; }
    public int getApprovedCount() { return approvedCount; }
    public int getRejectedCount() { return rejectedCount; }
    public BudgetMoney getRequestedTotal() { return requestedTotal; }
    public BudgetMoney getApprovedTotal() { return approvedTotal; }
}
