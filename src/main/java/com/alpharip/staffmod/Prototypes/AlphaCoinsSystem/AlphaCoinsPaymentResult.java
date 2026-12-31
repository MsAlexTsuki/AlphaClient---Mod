package com.alpharip.staffmod.alphacoins;

/** Result returned by either the local prototype checkout or authenticated wallet payment RPC. */
public final class AlphaCoinsPaymentResult {
    private final AlphaCoinsPaymentStatus status;
    private final String message;
    private final AlphaCoinsPaymentReceipt receipt;
    private final String remoteStatus, transactionId, accountId, itemId;
    private final long amount, balance;
    private final boolean remoteResult;

    private AlphaCoinsPaymentResult(AlphaCoinsPaymentStatus status, String message,
                                    AlphaCoinsPaymentReceipt receipt) {
        this.status = status; this.message = message; this.receipt = receipt;
        this.remoteStatus = null; this.transactionId = null; this.accountId = null;
        this.itemId = null; this.amount = 0L; this.balance = 0L; this.remoteResult = false;
    }

    private AlphaCoinsPaymentResult(String status, String transactionId, String accountId,
                                    String itemId, long amount, long balance) {
        this.status = "success".equals(status) || "already_processed".equals(status)
                ? AlphaCoinsPaymentStatus.SUCCESS
                : "insufficient_funds".equals(status) ? AlphaCoinsPaymentStatus.INSUFFICIENT_FUNDS
                : AlphaCoinsPaymentStatus.PAYMENT_FAILED;
        this.message = status == null ? "Unknown payment status." : status;
        this.receipt = null; this.remoteStatus = status; this.transactionId = transactionId;
        this.accountId = accountId; this.itemId = itemId; this.amount = amount;
        this.balance = balance; this.remoteResult = true;
    }

    public static AlphaCoinsPaymentResult success(AlphaCoinsPaymentReceipt receipt) {
        return new AlphaCoinsPaymentResult(AlphaCoinsPaymentStatus.SUCCESS, "Payment completed.", receipt);
    }

    public static AlphaCoinsPaymentResult failure(AlphaCoinsPaymentStatus status, String message) {
        if (status == null || status == AlphaCoinsPaymentStatus.SUCCESS)
            throw new IllegalArgumentException("A failure status is required");
        return new AlphaCoinsPaymentResult(status, message, null);
    }

    /** Factory used by the authenticated AlphaCoins RPC adapter. */
    public static AlphaCoinsPaymentResult fromRemote(String status, String transactionId,
                                                    String accountId, String itemId,
                                                    long amount, long balance) {
        return new AlphaCoinsPaymentResult(status, transactionId, accountId, itemId, amount, balance);
    }

    public AlphaCoinsPaymentStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public AlphaCoinsPaymentReceipt getReceipt() { return receipt; }
    public boolean isSuccessful() { return remoteResult
            ? "success".equals(remoteStatus) || "already_processed".equals(remoteStatus)
            : status == AlphaCoinsPaymentStatus.SUCCESS; }
    public boolean isInsufficientFunds() { return remoteResult
            ? "insufficient_funds".equals(remoteStatus)
            : status == AlphaCoinsPaymentStatus.INSUFFICIENT_FUNDS; }
    public String getRemoteStatus() { return remoteStatus; }
    public String getTransactionId() { return transactionId; }
    public String getAccountId() { return accountId; }
    public String getItemId() { return itemId; }
    public long getAmount() { return amount; }
    public long getBalance() { return balance; }
}
