package com.alpharip.staffmod.alphacoins;

/**
 * Immutable request to pay for one store item with AlphaCoins.
 * accountId must be the same Supabase Auth UUID used by AlphaLevelSystem.AccountLevelProfile.accountId;
 * AlphaCoins does not generate a separate account ID.
 */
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
        return isPresent(requestId) && isPresent(accountId) && isPresent(itemId) && amount > 0L;
    }

    private static boolean isPresent(String value) {
        return value != null && !value.trim().isEmpty();
    }

    String fingerprint() {
        return String.valueOf(accountId) + "|" + String.valueOf(itemId) + "|" + amount;
    }
}
