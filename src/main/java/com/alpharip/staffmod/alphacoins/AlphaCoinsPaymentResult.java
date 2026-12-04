package com.alpharip.staffmod.alphacoins;

/** Result returned by the authoritative Supabase payment RPC. */
public final class AlphaCoinsPaymentResult {
    private final AlphaCoinsPaymentStatus status;
    private final String message;
    private final AlphaCoinsPaymentReceipt receipt;
    private final String remoteStatus;
    private final String transactionId;
    private final String accountId;
    private final String itemId;
    private final long amount;
    private final long balance;

    private AlphaCoinsPaymentResult(AlphaCoinsPaymentStatus status, String message,
                                     AlphaCoinsPaymentReceipt receipt, String remoteStatus,
                                     String transactionId, String accountId, String itemId,
                                     long amount, long balance) {
        this.status = status;
        this.message = message;
        this.receipt = receipt;
        this.remoteStatus = remoteStatus;
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.itemId = itemId;
        this.amount = amount;
        this.balance = balance;
    }

    public static AlphaCoinsPaymentResult fromRemote(String status, String requestId,
            String transactionId, String accountId, String itemId, long amount, long balance, String createdAt) {
        AlphaCoinsPaymentStatus mapped = "success".equals(status) || "already_processed".equals(status)
                ? AlphaCoinsPaymentStatus.SUCCESS
                : "insufficient_funds".equals(status) ? AlphaCoinsPaymentStatus.INSUFFICIENT_FUNDS
                : AlphaCoinsPaymentStatus.PAYMENT_FAILED;
        String message = "success".equals(status) ? "Payment completed."
                : "already_processed".equals(status) ? "This payment was already processed."
                : "insufficient_funds".equals(status) ? "Not enough AlphaCoins for this purchase."
                : "The AlphaCoins payment failed.";
        AlphaCoinsPaymentReceipt receipt = mapped == AlphaCoinsPaymentStatus.SUCCESS
                ? new AlphaCoinsPaymentReceipt(transactionId, requestId, accountId, itemId,
                    amount, balance, createdAt)
                : null;
        return new AlphaCoinsPaymentResult(mapped, message, receipt, status, transactionId,
                accountId, itemId, amount, balance);
    }

    public AlphaCoinsPaymentStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public AlphaCoinsPaymentReceipt getReceipt() { return receipt; }
    public boolean isSuccessful() { return status == AlphaCoinsPaymentStatus.SUCCESS; }
    public boolean isInsufficientFunds() { return status == AlphaCoinsPaymentStatus.INSUFFICIENT_FUNDS; }
    public String getRemoteStatus() { return remoteStatus; }
    public String getTransactionId() { return transactionId; }
    public String getAccountId() { return accountId; }
    public String getItemId() { return itemId; }
    public long getAmount() { return amount; }
    public long getBalance() { return balance; }
}
