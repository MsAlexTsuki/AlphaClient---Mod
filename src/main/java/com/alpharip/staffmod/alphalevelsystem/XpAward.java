package com.alpharip.staffmod.alphalevelsystem;

/** One idempotent XP transaction. awardId must be unique within an account. */
public final class XpAward {
    private final String accountId;
    private final String awardId;
    private final XpSource source;
    private final long amount;
    private final String description;
    private final long createdAtMillis;

    public XpAward(String accountId, String awardId, XpSource source, long amount, String description, long createdAtMillis) {
        if (accountId == null || accountId.trim().isEmpty()) throw new IllegalArgumentException("accountId is required");
        if (awardId == null || awardId.trim().isEmpty()) throw new IllegalArgumentException("awardId is required");
        if (source == null) throw new IllegalArgumentException("source is required");
        if (amount <= 0L) throw new IllegalArgumentException("amount must be positive");
        this.accountId = accountId;
        this.awardId = awardId;
        this.source = source;
        this.amount = amount;
        this.description = description == null ? "" : description;
        this.createdAtMillis = createdAtMillis;
    }

    public String getAccountId() { return accountId; }
    public String getAwardId() { return awardId; }
    public XpSource getSource() { return source; }
    public long getAmount() { return amount; }
    public String getDescription() { return description; }
    public long getCreatedAtMillis() { return createdAtMillis; }
}
