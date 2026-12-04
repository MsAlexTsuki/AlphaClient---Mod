package com.alpharip.staffmod.alphalevelsystem;

/**
 * Generic adapter for opaque AlphaPerms IDs.
 * The Alpha Level System does not classify or interpret reward IDs.
 */
public interface LevelRewardHandler {
    /** Returns true when this handler accepts the supplied opaque ID. */
    boolean supports(String rewardId);

    /**
     * Passes the ID through for an Alpha account.
     * transactionId is stable across retries and must be used for idempotent delivery.
     */
    boolean grant(String accountId, int level, String rewardId, String transactionId);
}
