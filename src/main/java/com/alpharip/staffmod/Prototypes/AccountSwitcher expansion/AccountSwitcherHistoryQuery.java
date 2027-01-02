package com.alpharip.staffmod.accountswitchexpansion;

/** Optional account and event-type filters for recent switch activity. */
public final class AccountSwitcherHistoryQuery {
    private final String accountKey;
    private final AccountActivityType type;
    private final int limit;
    public AccountSwitcherHistoryQuery(String accountKey, AccountActivityType type, int limit) {
        if (limit < 1 || limit > 5000) throw new IllegalArgumentException("Limit must be 1..5000.");
        this.accountKey = accountKey == null ? "" : accountKey.trim();
        this.type = type;
        this.limit = limit;
    }
    public String getAccountKey() { return accountKey; }
    public AccountActivityType getType() { return type; }
    public int getLimit() { return limit; }
}
