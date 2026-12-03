package com.alpharip.staffmod.AlphaCoins.CORE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Wallet state with a bounded visible ledger and durable idempotency markers. */
public final class AlphaCoinWallet {
    private static final int MAX_HISTORY = 250;
    private long balance;
    private final List<AlphaCoinTransaction> history = new ArrayList<AlphaCoinTransaction>();
    private final Set<String> processedKeys = new LinkedHashSet<String>();

    public synchronized long getBalance() { return balance; }

    synchronized boolean spend(long amount, String reason) {
        return spend(amount, reason, null);
    }

    synchronized boolean spend(long amount, String reason, String key) {
        if (amount <= 0L || balance < amount || alreadyProcessed(key)) return false;
        balance -= amount;
        addTransaction(new AlphaCoinTransaction(-amount, reason, System.currentTimeMillis(), key));
        remember(key);
        return true;
    }

    synchronized boolean credit(long amount, String reason) {
        return credit(amount, reason, null);
    }

    synchronized boolean credit(long amount, String reason, String key) {
        if (amount <= 0L || amount > Long.MAX_VALUE - balance || alreadyProcessed(key)) return false;
        balance += amount;
        addTransaction(new AlphaCoinTransaction(amount, reason, System.currentTimeMillis(), key));
        remember(key);
        return true;
    }

    public synchronized boolean hasProcessed(String key) {
        return key != null && processedKeys.contains(key);
    }

    public synchronized List<AlphaCoinTransaction> getHistory() {
        return Collections.unmodifiableList(new ArrayList<AlphaCoinTransaction>(history));
    }

    synchronized Set<String> getProcessedKeys() {
        return new LinkedHashSet<String>(processedKeys);
    }

    synchronized void restore(long savedBalance, List<AlphaCoinTransaction> savedHistory) {
        restore(savedBalance, savedHistory, null);
    }

    synchronized void restore(long savedBalance, List<AlphaCoinTransaction> savedHistory, Set<String> savedKeys) {
        balance = Math.max(0L, savedBalance);
        history.clear();
        processedKeys.clear();
        if (savedHistory != null) {
            int start = Math.max(0, savedHistory.size() - MAX_HISTORY);
            for (int i = start; i < savedHistory.size(); i++) {
                AlphaCoinTransaction transaction = savedHistory.get(i);
                if (transaction != null) history.add(transaction);
            }
        }
        if (savedKeys != null) processedKeys.addAll(savedKeys);
        for (AlphaCoinTransaction transaction : history) {
            if (transaction.getIdempotencyKey() != null) processedKeys.add(transaction.getIdempotencyKey());
        }
    }

    private boolean alreadyProcessed(String key) {
        return key != null && processedKeys.contains(key);
    }

    private void remember(String key) {
        if (key != null) processedKeys.add(key);
    }

    private void addTransaction(AlphaCoinTransaction transaction) {
        history.add(transaction);
        while (history.size() > MAX_HISTORY) history.remove(0);
    }
}
