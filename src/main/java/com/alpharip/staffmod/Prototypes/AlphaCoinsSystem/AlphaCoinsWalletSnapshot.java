package com.alpharip.staffmod.alphacoins;

/** Immutable snapshot of the shared AlphaCoins wallet for a Supabase Alpha Account UUID. */
public final class AlphaCoinsWalletSnapshot {
    private final String accountId;
    private final long balance;
    private final String updatedAt;

    public AlphaCoinsWalletSnapshot(String accountId, long balance, String updatedAt) {
        this.accountId = accountId; this.balance = balance; this.updatedAt = updatedAt;
    }
    public String getAccountId() { return accountId; }
    public long getBalance() { return balance; }
    public String getUpdatedAt() { return updatedAt; }
}
