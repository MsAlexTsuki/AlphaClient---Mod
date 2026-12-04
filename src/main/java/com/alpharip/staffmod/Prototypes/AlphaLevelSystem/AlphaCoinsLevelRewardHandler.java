package com.alpharip.staffmod.alphalevelsystem;

import com.alpharip.staffmod.alphacoins.AlphaCoinsBalanceProvider;

/**
 * AlphaCoins reward adapter.
 *
 * Reward ID format: alphacoins:<positive integer amount>
 * Example: alphacoins:250 grants 250 AlphaCoins to the account that reaches the level.
 */
public final class AlphaCoinsLevelRewardHandler implements LevelRewardHandler {
    private static final String PREFIX = "alphacoins:";
    private final AlphaCoinsBalanceProvider balanceProvider;

    public AlphaCoinsLevelRewardHandler(AlphaCoinsBalanceProvider balanceProvider) {
        if (balanceProvider == null) throw new IllegalArgumentException("balanceProvider is required");
        this.balanceProvider = balanceProvider;
    }

    @Override
    public boolean supports(String rewardId) {
        return parseAmount(rewardId) > 0L;
    }

    @Override
    public boolean grant(String accountId, int level, String rewardId, String transactionId) {
        long amount = parseAmount(rewardId);
        if (amount <= 0L || accountId == null || accountId.trim().isEmpty()) return false;
        return balanceProvider.credit(accountId, amount, transactionId);
    }

    private static long parseAmount(String rewardId) {
        if (rewardId == null || !rewardId.startsWith(PREFIX)) return -1L;
        try {
            long amount = Long.parseLong(rewardId.substring(PREFIX.length()));
            return amount > 0L ? amount : -1L;
        } catch (NumberFormatException ignored) {
            return -1L;
        }
    }
}
