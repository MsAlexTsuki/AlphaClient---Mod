package com.alpharip.staffmod.prototypes.budget;

/** Validatable input model used before a request is stored. */
public final class BudgetRequestDraft {
    private final String id;
    private final String requesterId;
    private final String title;
    private final String description;
    private final BudgetMoney amount;
    private final BudgetCategory category;

    public BudgetRequestDraft(String id, String requesterId, String title, String description,
                              BudgetMoney amount, BudgetCategory category) {
        this.id = id;
        this.requesterId = requesterId;
        this.title = title;
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public String getId() { return id; }
    public String getRequesterId() { return requesterId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public BudgetMoney getAmount() { return amount; }
    public BudgetCategory getCategory() { return category; }
}
