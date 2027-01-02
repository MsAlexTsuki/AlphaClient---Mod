package com.alpharip.staffmod.accountswitchexpansion;

/** Immutable account activity event; contains only an opaque account key. */
public final class AccountActivityEvent {
    private final long id;
    private final String accountKey;
    private final AccountActivityType type;
    private final long timestamp;
    private final String detail;

    public AccountActivityEvent(long id, String accountKey, AccountActivityType type,
            long timestamp, String detail) {
        if (id < 1 || accountKey == null || accountKey.trim().isEmpty()
                || type == null || timestamp < 0) {
            throw new IllegalArgumentException("Invalid account activity event.");
        }
        this.id = id;
        this.accountKey = accountKey;
        this.type = type;
        this.timestamp = timestamp;
        this.detail = detail == null ? "" : detail.trim();
    }
    public long getId() { return id; }
    public String getAccountKey() { return accountKey; }
    public AccountActivityType getType() { return type; }
    public long getTimestamp() { return timestamp; }
    public String getDetail() { return detail; }
}
