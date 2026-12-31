package com.alpharip.staffmod.alphalevelsystem;

import java.util.List;

/** Storage boundary for level reward definitions and per-account delivery records. */
public interface LevelRewardStore {
    boolean addReward(LevelRewardDefinition reward);
    boolean removeReward(int level, String rewardId);
    List<LevelRewardDefinition> getRewards(int level);
    List<LevelRewardDefinition> getAllRewards();
    boolean isGranted(String accountId, int level, String rewardId);
    void markGranted(String accountId, int level, String rewardId);
}
