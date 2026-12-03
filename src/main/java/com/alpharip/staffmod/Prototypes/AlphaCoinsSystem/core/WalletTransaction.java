package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

import java.time.Instant;
import java.util.UUID;

/** Immutable journal record. A transaction ID is also its idempotency key. */
public final class WalletTransaction {
    public enum Kind { CREDIT, DEBIT, TRANSFER_IN, TRANSFER_OUT, VAULT_DEPOSIT, VAULT_WITHDRAWAL, HOLD, HOLD_RELEASE, CHECKOUT }
    private final String id, accountId, reference, description;
    private final Kind kind;
    private final CoinAmount amount, balanceAfter;
    private final Instant createdAt;

    public WalletTransaction(String accountId, Kind kind, CoinAmount amount, CoinAmount balanceAfter, String reference, String description) {
        this(UUID.randomUUID().toString(), accountId, kind, amount, balanceAfter, reference, description, Instant.now());
    }
    public WalletTransaction(String id, String accountId, Kind kind, CoinAmount amount, CoinAmount balanceAfter, String reference, String description, Instant createdAt) {
        this.id = required(id, "id"); this.accountId = required(accountId, "accountId");
        if (kind == null || amount == null || amount.isZero() || balanceAfter == null || createdAt == null) throw new IllegalArgumentException("Invalid transaction");
        this.kind = kind; this.amount = amount; this.balanceAfter = balanceAfter;
        this.reference = reference == null ? "" : reference; this.description = description == null ? "" : description; this.createdAt = createdAt;
    }
    private static String required(String value, String name) { if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(name); return value.trim(); }
    public String id() { return id; } public String accountId() { return accountId; } public Kind kind() { return kind; }
    public CoinAmount amount() { return amount; } public CoinAmount balanceAfter() { return balanceAfter; }
    public String reference() { return reference; } public String description() { return description; } public Instant createdAt() { return createdAt; }
}
