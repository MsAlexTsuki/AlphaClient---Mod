package com.alpharip.staffmod.alphalevelsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Registers generic level rewards and dispatches them through matching reward handlers. */
public final class LevelRewardService {
    private final LevelRewardStore store;
    private final List<LevelRewardHandler> handlers;

    public LevelRewardService(LevelRewardStore store, List<LevelRewardHandler> handlers) {
        if (store == null || handlers == null) throw new IllegalArgumentException("store and handlers are required");
        this.store = store;
        this.handlers = Collections.unmodifiableList(new ArrayList<LevelRewardHandler>(handlers));
    }

    public boolean addReward(int level, String rewardId) {
        return store.addReward(new LevelRewardDefinition(level, rewardId));
    }

    public boolean removeReward(int level, String rewardId) {
        return store.removeReward(level, rewardId);
    }

    public List<LevelRewardDefinition> getRewards(int level) {
        return store.getRewards(level);
    }

    public List<LevelRewardDefinition> getAllRewards() {
        return store.getAllRewards();
    }

    /**
     * Attempts every reward configured for the reached level.
     * Returns the number successfully delivered. Unknown reward IDs remain pending.
     */
    public synchronized int grantRewardsForLevel(String accountId, int level) {
        if (accountId == null || accountId.trim().isEmpty() || level < 1) return 0;
        int delivered = 0;
        for (LevelRewardDefinition reward : store.getRewards(level)) {
            if (store.isGranted(accountId, level, reward.getId())) continue;
            LevelRewardHandler handler = findHandler(reward.getId());
            if (handler == null) continue;
            String transactionId = "alpha-level:" + accountId + ":" + level + ":" + reward.getId();
            if (handler.grant(accountId, level, reward.getId(), transactionId)) {
                store.markGranted(accountId, level, reward.getId());
                delivered++;
            }
        }
        return delivered;
    }

    private LevelRewardHandler findHandler(String rewardId) {
        for (LevelRewardHandler handler : handlers)
            if (handler != null && handler.supports(rewardId)) return handler;
        return null;
    }
}
