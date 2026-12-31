package com.alpharip.staffmod.alphalevelsystem;

/** Routes every opaque level reward ID directly to AlphaPerms without classifying it. */
public final class AlphaPermsLevelRewardHandler implements LevelRewardHandler {
    private final AlphaPermsRewardProvider provider;

    public AlphaPermsLevelRewardHandler(AlphaPermsRewardProvider provider) {
        if (provider == null) throw new IllegalArgumentException("provider is required");
        this.provider = provider;
    }

    @Override
    public boolean supports(String rewardId) {
        return rewardId != null && !rewardId.trim().isEmpty();
    }

    @Override
    public boolean grant(String accountId, int level, String rewardId, String transactionId) {
        if (accountId == null || accountId.trim().isEmpty() || !supports(rewardId)
                || transactionId == null || transactionId.trim().isEmpty()) {
            return false;
        }
        return provider.grantId(accountId, rewardId, transactionId);
    }
}
