package com.alpharip.staffmod.alphacoins;

/**
 * Boundary to the account balance source.
 *
 * A production implementation must perform both debit and credit atomically on
 * the trusted account backend. Client-side balance checks are not authoritative.
 */
public interface AlphaCoinsBalanceProvider {
    long getBalance(String accountId);

    /** Atomically subtracts amount from accountId. */
    boolean debit(String accountId, long amount, String paymentReference);

    /**
     * Atomically credits amount to accountId.
     * Implementations must make paymentReference idempotent so retries cannot
     * issue the same level reward more than once.
     */
    boolean credit(String accountId, long amount, String transactionReference);
}
