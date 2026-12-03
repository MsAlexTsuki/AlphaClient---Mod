package com.alpharip.staffmod.alphalevelsystem;

/** Account-owned progression totals. The account ID must be a stable Alpha account identifier. */
public final class AccountLevelProfile {
    private final String accountId;
    private final long totalXp;

    public AccountLevelProfile(String accountId, long totalXp) {
        if (accountId == null || accountId.trim().isEmpty()) throw new IllegalArgumentException("accountId is required");
        this.accountId = accountId;
        this.totalXp = Math.max(0L, totalXp);
    }

    public String getAccountId() { return accountId; }
    public long getTotalXp() { return totalXp; }
}
