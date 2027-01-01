package com.alpharip.staffmod.prototypes.budget;

/** Optional filters for request listings. */
public final class BudgetRequestQuery {
    private final BudgetRequestStatus status;
    private final BudgetCategory category;
    private final String requesterId;
    private final String currency;

    public BudgetRequestQuery(BudgetRequestStatus status, BudgetCategory category,
                              String requesterId, String currency) {
        this.status = status;
        this.category = category;
        this.requesterId = requesterId;
        this.currency = currency;
    }

    public BudgetRequestStatus getStatus() { return status; }
    public BudgetCategory getCategory() { return category; }
    public String getRequesterId() { return requesterId; }
    public String getCurrency() { return currency; }
}
