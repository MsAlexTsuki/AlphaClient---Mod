package com.alpharip.staffmod.alphacoins;

/** Receipt for a payment confirmed by the Supabase wallet RPC. */
public final class AlphaCoinsPaymentReceipt {
    private final String paymentId;
    private final String requestId;
    private final String accountId;
    private final String itemId;
    private final long amount;
    private final long balanceAfter;
    private final String createdAt;

    public AlphaCoinsPaymentReceipt(String paymentId, String requestId, String accountId,
                                    String itemId, long amount, long balanceAfter,
                                    String createdAt) {
        this.paymentId = paymentId;
        this.requestId = requestId;
        this.accountId = accountId;
        this.itemId = itemId;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.createdAt = createdAt;
    }

    public String getPaymentId() { return paymentId; }
    public String getRequestId() { return requestId; }
    public String getAccountId() { return accountId; }
    public String getItemId() { return itemId; }
    public long getAmount() { return amount; }
    public long getBalanceAfter() { return balanceAfter; }
    public String getCreatedAt() { return createdAt; }
}
