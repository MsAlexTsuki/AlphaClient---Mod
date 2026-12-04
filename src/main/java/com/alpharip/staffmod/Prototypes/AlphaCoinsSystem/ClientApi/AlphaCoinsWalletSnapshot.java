package com.alpharip.staffmod.alphacoins.clientapi;

/**
 * Immutable snapshot of the shared AlphaCoins wallet.
 *
 * accountId is the Supabase Auth UUID for the Alpha Account. It is the same
 * stable identity used by the Alpha Level System's AccountLevelProfile.accountId;
 * it is not a Minecraft UUID and AlphaCoins does not generate a separate account ID.
 */
public final class AlphaCoinsWalletSnapshot {
    private final String accountId;
    private final long balance;
    private final String updatedAt;

    public AlphaCoinsWalletSnapshot(String accountId, long balance, String updatedAt) {
        this.accountId = accountId;
        this.balance = balance;
        this.updatedAt = updatedAt;
    }

    public String getAccountId() {
        return accountId;
    }

    public long getBalance() {
        return balance;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }
}
