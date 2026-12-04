package com.alpharip.staffmod.alphacoins.clientapi;

/** Result returned by the atomic AlphaCoins payment RPC. */
public final class AlphaCoinsPaymentResult {
    private final String status;
    private final String transactionId;
    private final String accountId;
    private final String itemId;
    private final long amount;
    private final long balance;

    public AlphaCoinsPaymentResult(String status, String transactionId,
                                   String accountId, String itemId,
                                   long amount, long balance) {
        this.status = status;
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.itemId = itemId;
        this.amount = amount;
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getItemId() {
        return itemId;
    }

    public long getAmount() {
        return amount;
    }

    public long getBalance() {
        return balance;
    }

    public boolean isSuccessful() {
        return "success".equals(status) || "already_processed".equals(status);
    }

    public boolean isInsufficientFunds() {
        return "insufficient_funds".equals(status);
    }
}
