package com.alpharip.staffmod.alphacoins;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Coordinates AlphaCoins checkout.
 *
 * Request IDs are idempotent within this service instance. Durable idempotency,
 * authoritative balance validation and atomic debits must be implemented by the
 * production balance provider/backend before real purchases are enabled.
 */
public final class AlphaCoinsPaymentService {
    private final AlphaCoinsBalanceProvider balanceProvider;
    private final Map<String, String> requestFingerprints = new HashMap<String, String>();
    private final Map<String, AlphaCoinsPaymentResult> completedPayments =
            new HashMap<String, AlphaCoinsPaymentResult>();

    public AlphaCoinsPaymentService(AlphaCoinsBalanceProvider balanceProvider) {
        if (balanceProvider == null) throw new IllegalArgumentException("balanceProvider is required");
        this.balanceProvider = balanceProvider;
    }

    public long getBalance(String accountId) {
        if (accountId == null || accountId.trim().isEmpty())
            throw new IllegalArgumentException("accountId is required");
        return balanceProvider.getBalance(accountId);
    }

    public synchronized AlphaCoinsPaymentResult pay(AlphaCoinsPaymentRequest request) {
        if (request == null || !request.isValid()) {
            return AlphaCoinsPaymentResult.failure(
                    AlphaCoinsPaymentStatus.INVALID_REQUEST,
                    "A request ID, account, item and positive amount are required.");
        }

        String requestId = request.getRequestId();
        String fingerprint = request.fingerprint();
        String previousFingerprint = requestFingerprints.get(requestId);

        if (previousFingerprint != null && !previousFingerprint.equals(fingerprint)) {
            return AlphaCoinsPaymentResult.failure(
                    AlphaCoinsPaymentStatus.INVALID_REQUEST,
                    "This request ID has already been used for a different payment.");
        }

        AlphaCoinsPaymentResult previousResult = completedPayments.get(requestId);
        if (previousResult != null) return previousResult;

        requestFingerprints.put(requestId, fingerprint);

        try {
            long balance = balanceProvider.getBalance(request.getAccountId());
            if (balance < request.getAmount()) {
                return AlphaCoinsPaymentResult.failure(
                        AlphaCoinsPaymentStatus.INSUFFICIENT_FUNDS,
                        "Not enough AlphaCoins for this purchase.");
            }

            boolean debited = balanceProvider.debit(
                    request.getAccountId(), request.getAmount(), requestId);
            if (!debited) {
                return AlphaCoinsPaymentResult.failure(
                        AlphaCoinsPaymentStatus.INSUFFICIENT_FUNDS,
                        "The balance provider rejected the debit.");
            }

            AlphaCoinsPaymentReceipt receipt = new AlphaCoinsPaymentReceipt(
                    UUID.randomUUID().toString(),
                    requestId,
                    request.getAccountId(),
                    request.getItemId(),
                    request.getAmount(),
                    System.currentTimeMillis());

            AlphaCoinsPaymentResult result = AlphaCoinsPaymentResult.success(receipt);
            completedPayments.put(requestId, result);
            return result;
        } catch (Exception exception) {
            return AlphaCoinsPaymentResult.failure(
                    AlphaCoinsPaymentStatus.PAYMENT_FAILED,
                    "The AlphaCoins payment could not be completed.");
        }
    }
}
