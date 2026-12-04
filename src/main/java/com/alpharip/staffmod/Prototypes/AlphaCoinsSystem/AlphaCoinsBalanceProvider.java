package com.alpharip.staffmod.alphacoins;

/**
 * Boundary to the account balance source.
 *
 * A production implementation must perform the debit atomically on the trusted
 * server/backend. Client-side balance checks alone are not sufficient for payment.
 */
public interface AlphaCoinsBalanceProvider {
    long getBalance(String accountId);

    /**
     * Atomically subtracts amount from accountId.
     *
     * @return true only when the debit was committed; false when funds are insufficient
     */
    boolean debit(String accountId, long amount, String paymentReference);
}
