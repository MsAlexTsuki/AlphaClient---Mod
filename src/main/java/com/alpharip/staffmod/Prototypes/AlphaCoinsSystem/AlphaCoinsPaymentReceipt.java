package com.alpharip.staffmod.alphacoins;

/** Receipt created after the balance provider confirms a successful debit. */
public final class AlphaCoinsPaymentReceipt {
    private final String paymentId;
    private final String requestId;
    private final String accountId;
    private final String itemId;
    private final long amount;
    private final long createdAtEpochMillis;

    public AlphaCoinsPaymentReceipt(String paymentId, String requestId, String accountId,
                                    String itemId, long amount, long createdAtEpochMillis) {
        this.paymentId = paymentId;
        this.requestId = requestId;
        this.accountId = accountId;
        this.itemId = itemId;
        this.amount = amount;
        this.createdAtEpochMillis = createdAtEpochMillis;
    }

    public String getPaymentId() { return paymentId; }
    public String getRequestId() { return requestId; }
    public String getAccountId() { return accountId; }
    public String getItemId() { return itemId; }
    public long getAmount() { return amount; }
    public long getCreatedAtEpochMillis() { return createdAtEpochMillis; }
}
