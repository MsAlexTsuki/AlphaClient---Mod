package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

import java.util.*;

/** Account wallet with available funds, reserved funds, and an append-only transaction view. */
public final class Wallet {
    private final String accountId;
    private CoinAmount balance;
    private CoinAmount reserved;
    private final List<WalletTransaction> journal;
    private final Set<String> processedRequests;

    public Wallet(String accountId) { this(accountId, CoinAmount.ZERO, CoinAmount.ZERO, Collections.<WalletTransaction>emptyList(), Collections.<String>emptySet()); }
    public Wallet(String accountId, CoinAmount balance, CoinAmount reserved, List<WalletTransaction> journal, Set<String> processedRequests) {
        if (accountId == null || accountId.trim().isEmpty() || balance == null || reserved == null || reserved.compareTo(balance) > 0) throw new IllegalArgumentException("Invalid wallet");
        this.accountId = accountId.trim(); this.balance = balance; this.reserved = reserved;
        this.journal = new ArrayList<WalletTransaction>(journal == null ? Collections.<WalletTransaction>emptyList() : journal);
        this.processedRequests = new HashSet<String>(processedRequests == null ? Collections.<String>emptySet() : processedRequests);
    }
    public String accountId() { return accountId; }
    public synchronized CoinAmount balance() { return balance; }
    public synchronized CoinAmount reserved() { return reserved; }
    public synchronized CoinAmount available() { return balance.minus(reserved); }
    public synchronized List<WalletTransaction> journal() { return Collections.unmodifiableList(new ArrayList<WalletTransaction>(journal)); }
    public synchronized boolean hasProcessed(String requestId) { return processedRequests.contains(requestId); }
    public synchronized Set<String> processedRequests() { return Collections.unmodifiableSet(new HashSet<String>(processedRequests)); }
    public synchronized void markProcessed(String requestId) { processedRequests.add(requestId); }
    public synchronized void apply(WalletTransaction transaction) {
        if (!accountId.equals(transaction.accountId())) throw new IllegalArgumentException("Transaction belongs to another wallet");
        balance = transaction.balanceAfter(); journal.add(transaction);
    }
    public synchronized void reserve(CoinAmount amount) {
        if (available().compareTo(amount) < 0) throw new IllegalStateException("Insufficient available balance");
        reserved = reserved.plus(amount);
    }
    public synchronized void release(CoinAmount amount) { reserved = reserved.minus(amount); }
}
