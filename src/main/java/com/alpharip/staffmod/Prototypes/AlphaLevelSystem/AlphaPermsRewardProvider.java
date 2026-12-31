package com.alpharip.staffmod.alphalevelsystem;

/**
 * Integration boundary to AlphaPerms.
 *
 * The implementation supplied by the host is responsible for resolving the Alpha account,
 * validating the ID against AlphaPerms, applying its configured effect, and ensuring that
 * the transaction ID cannot be delivered more than once.
 */
public interface AlphaPermsRewardProvider {
    /**
     * Grants the exact AlphaPerms ID to the account.
     *
     * @return true only when the ID was accepted and delivered, or was already delivered
     *         for this same transaction ID.
     */
    boolean grantId(String accountId, String id, String transactionId);
}
