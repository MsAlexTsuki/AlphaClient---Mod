package com.alpharip.staffmod.alphacoins;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * In-memory prototype adapter for manual checkout-flow testing.
 * Balances disappear when the process ends; do not use for real purchases.
 */
public final class InMemoryAlphaCoinsBalanceProvider implements AlphaCoinsBalanceProvider {
    private final Map<String, Long> balances = new HashMap<String, Long>();
    private final Set<String> processedPaymentReferences = new HashSet<String>();

    public synchronized void setBalance(String accountId, long amount) {
        if (accountId == null || accountId.trim().isEmpty())
            throw new IllegalArgumentException("accountId is required");
        if (amount < 0L) throw new IllegalArgumentException("amount cannot be negative");
        balances.put(accountId, amount);
    }

    @Override
    public synchronized long getBalance(String accountId) {
        Long balance = balances.get(accountId);
        return balance == null ? 0L : balance;
    }

    @Override
    public synchronized boolean debit(String accountId, long amount, String paymentReference) {
        if (accountId == null || paymentReference == null || amount <= 0L) return false;
        if (processedPaymentReferences.contains(paymentReference)) return false;

        long current = getBalance(accountId);
        if (current < amount) return false;

        balances.put(accountId, current - amount);
        processedPaymentReferences.add(paymentReference);
        return true;
    }
}
