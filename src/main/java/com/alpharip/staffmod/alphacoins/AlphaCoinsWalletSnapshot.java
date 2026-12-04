package com.alpharip.staffmod.alphacoins;

/** Read-only snapshot returned by the Supabase AlphaCoins wallet RPC. */
public final class AlphaCoinsWalletSnapshot {
    private final String accountId;
    private final long balance;
    private final String updatedAt;

    public AlphaCoinsWalletSnapshot(String accountId, long balance, String updatedAt) {
        this.accountId = accountId;
        this.balance = balance;
        this.updatedAt = updatedAt;
    }

    public String getAccountId() { return accountId; }
    public long getBalance() { return balance; }
    public String getUpdatedAt() { return updatedAt; }
}
