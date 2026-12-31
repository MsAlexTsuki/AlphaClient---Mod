package com.alpharip.staffmod.alphalevelsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Session-local reward catalog and delivery ledger for prototype previews only. */
public final class InMemoryLevelRewardStore implements LevelRewardStore {
    private final Map<String, LevelRewardDefinition> rewards = new LinkedHashMap<String, LevelRewardDefinition>();
    private final Set<String> granted = new HashSet<String>();

    private static String rewardKey(int level, String id) { return level + "|" + id; }
    private static String grantKey(String accountId, int level, String id) {
        return accountId + "|" + level + "|" + id;
    }

    @Override
    public synchronized boolean addReward(LevelRewardDefinition reward) {
        if (reward == null) return false;
        String key = rewardKey(reward.getLevel(), reward.getId());
        if (rewards.containsKey(key)) return false;
        rewards.put(key, reward);
        return true;
    }

    @Override
    public synchronized boolean removeReward(int level, String rewardId) {
        if (rewardId == null) return false;
        return rewards.remove(rewardKey(level, rewardId)) != null;
    }

    @Override
    public synchronized List<LevelRewardDefinition> getRewards(int level) {
        List<LevelRewardDefinition> result = new ArrayList<LevelRewardDefinition>();
        for (LevelRewardDefinition reward : rewards.values())
            if (reward.getLevel() == level) result.add(reward);
        return Collections.unmodifiableList(result);
    }

    @Override
    public synchronized List<LevelRewardDefinition> getAllRewards() {
        return Collections.unmodifiableList(new ArrayList<LevelRewardDefinition>(rewards.values()));
    }

    @Override
    public synchronized boolean isGranted(String accountId, int level, String rewardId) {
        return granted.contains(grantKey(accountId, level, rewardId));
    }

    @Override
    public synchronized void markGranted(String accountId, int level, String rewardId) {
        granted.add(grantKey(accountId, level, rewardId));
    }
}
