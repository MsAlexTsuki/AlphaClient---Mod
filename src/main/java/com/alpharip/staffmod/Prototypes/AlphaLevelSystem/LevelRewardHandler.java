package com.alpharip.staffmod.alphalevelsystem;

/** Adapter for one reward family. Reward IDs remain owned by their respective handler. */
public interface LevelRewardHandler {
    boolean supports(String rewardId);

    /**
     * Executes a reward for an Alpha account.
     * transactionId is stable across retries and must be used for idempotent delivery.
     */
    boolean grant(String accountId, int level, String rewardId, String transactionId);
}
