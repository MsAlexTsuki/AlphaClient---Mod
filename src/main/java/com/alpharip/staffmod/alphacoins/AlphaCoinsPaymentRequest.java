package com.alpharip.staffmod.alphacoins;

/** Immutable request for one Supabase-backed AlphaCoins purchase. */
public final class AlphaCoinsPaymentRequest {
    private final String requestId;
    private final String accountId;
    private final String itemId;
    private final long amount;

    public AlphaCoinsPaymentRequest(String requestId, String accountId, String itemId, long amount) {
        this.requestId = requestId;
        this.accountId = accountId;
        this.itemId = itemId;
        this.amount = amount;
    }

    public String getRequestId() { return requestId; }
    public String getAccountId() { return accountId; }
    public String getItemId() { return itemId; }
    public long getAmount() { return amount; }

    public boolean isValid() {
        return present(requestId) && present(accountId) && present(itemId) && amount > 0L;
    }

    private static boolean present(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
