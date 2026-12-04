package com.alpharip.staffmod.alphacoins.clientapi;

/** Immutable entry from the shared AlphaCoins transaction ledger. */
public final class AlphaCoinsTransaction {
    private final String id;
    private final String transactionType;
    private final long amount;
    private final long balanceAfter;
    private final String referenceId;
    private final String description;
    private final String createdAt;

    public AlphaCoinsTransaction(String id, String transactionType, long amount,
                                 long balanceAfter, String referenceId,
                                 String description, String createdAt) {
        this.id = id;
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.referenceId = referenceId;
        this.description = description;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getTransactionType() {
        return transactionType;
    }

    /** Positive amounts are credits; negative amounts are debits. */
    public long getAmount() {
        return amount;
    }

    public long getBalanceAfter() {
        return balanceAfter;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public String getDescription() {
        return description;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
