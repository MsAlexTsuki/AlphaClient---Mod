package com.alpharip.staffmod.alphacoins;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * In-memory prototype adapter for checkout and reward-flow testing.
 * Balances and transaction references disappear when the process ends.
 * Do not use for real purchases or production reward delivery.
 */
public final class InMemoryAlphaCoinsBalanceProvider implements AlphaCoinsBalanceProvider {
    private final Map<String, Long> balances = new HashMap<String, Long>();
    private final Set<String> processedPaymentReferences = new HashSet<String>();
    private final Set<String> processedCreditReferences = new HashSet<String>();

    public synchronized void setBalance(String accountId, long amount) {
        if (accountId == null || accountId.trim().isEmpty())
            throw new IllegalArgumentException("accountId is required");
        if (amount < 0L) throw new IllegalArgumentException("amount cannot be negative");
        balances.put(accountId, amount);
    }

    @Override
    public synchronized long getBalance(String accountId) {
        Long balance = balances.get(accountId);
        return balance == null ? 0L : balance.longValue();
    }

    @Override
    public synchronized boolean debit(String accountId, long amount, String paymentReference) {
        if (!isPresent(accountId) || !isPresent(paymentReference) || amount <= 0L) return false;
        if (processedPaymentReferences.contains(paymentReference)) return false;
        long current = getBalance(accountId);
        if (current < amount) return false;
        balances.put(accountId, Long.valueOf(current - amount));
        processedPaymentReferences.add(paymentReference);
        return true;
    }

    @Override
    public synchronized boolean credit(String accountId, long amount, String transactionReference) {
        if (!isPresent(accountId) || !isPresent(transactionReference) || amount <= 0L) return false;
        if (processedCreditReferences.contains(transactionReference)) return false;
        long current = getBalance(accountId);
        if (current > Long.MAX_VALUE - amount) return false;
        balances.put(accountId, Long.valueOf(current + amount));
        processedCreditReferences.add(transactionReference);
        return true;
    }

    private static boolean isPresent(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
