package com.alpharip.staffmod.AlphaCoins.CORE;

/** Immutable ledger entry. Positive amounts are credits; negative amounts are debits. */
public final class AlphaCoinTransaction {
    private final long amount;
    private final String reason;
    private final long timestamp;
    private final String idempotencyKey;

    public AlphaCoinTransaction(long amount, String reason, long timestamp) {
        this(amount, reason, timestamp, null);
    }

    public AlphaCoinTransaction(long amount, String reason, long timestamp, String idempotencyKey) {
        if (amount == 0L) throw new IllegalArgumentException("Transaction amount cannot be zero.");
        this.amount = amount;
        this.reason = reason == null ? "" : reason;
        this.timestamp = timestamp;
        this.idempotencyKey = idempotencyKey == null || idempotencyKey.trim().isEmpty()
                ? null : idempotencyKey.trim();
    }

    public long getAmount() { return amount; }
    public String getReason() { return reason; }
    public long getTimestamp() { return timestamp; }
    public String getIdempotencyKey() { return idempotencyKey; }
}
