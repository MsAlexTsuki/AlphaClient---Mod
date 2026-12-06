package com.alpharip.staffmod.alphalevelsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Connects terminal reward commands to the generic level reward service.
 * Account and XP administration remains delegated to the host-owned backend.
 */
public final class LevelRewardAdminBackend implements AlphaLevelCommandTerminal.AdminBackend {
    private final AlphaLevelCommandTerminal.AdminBackend accountBackend;
    private final LevelRewardService rewardService;
    private final LevelCatalog levelCatalog;

    public LevelRewardAdminBackend(AlphaLevelCommandTerminal.AdminBackend accountBackend,
                                   LevelRewardService rewardService, LevelCatalog levelCatalog) {
        if (rewardService == null || levelCatalog == null) {
            throw new IllegalArgumentException("rewardService and levelCatalog are required");
        }
        this.accountBackend = accountBackend == null
                ? AlphaLevelCommandTerminal.AdminBackend.UNAVAILABLE : accountBackend;
        this.rewardService = rewardService;
        this.levelCatalog = levelCatalog;
    }

    @Override public String setLevel(String account, int level) {
        return accountBackend.setLevel(account, level);
    }

    @Override public String resetLevel(String account) {
        return accountBackend.resetLevel(account);
    }

    @Override public String adjustXp(String account, long amount, boolean give) {
        return accountBackend.adjustXp(account, amount, give);
    }

    @Override public String setLevelXpRequirement(int level, long amount) {
        return accountBackend.setLevelXpRequirement(level, amount);
    }

    @Override public String adjustCoins(String account, long amount, String action, String reason) {
        return accountBackend.adjustCoins(account, amount, action, reason);
    }

    @Override public String setReward(int level, String rewardId) {
        try {
            return rewardService.addReward(level, rewardId)
                    ? "Added reward ID " + rewardId + " to level " + level + "."
                    : "That reward ID is already assigned to level " + level + ".";
        } catch (IllegalArgumentException exception) {
            return exception.getMessage();
        }
    }

    @Override public String takeReward(int level, String rewardId) {
        return rewardService.removeReward(level, rewardId)
                ? "Removed reward ID " + rewardId + " from level " + level + "."
                : "Reward ID " + rewardId + " was not assigned to level " + level + ".";
    }

    @Override public String createLevel(int level, String id) {
        return accountBackend.createLevel(level, id);
    }

    @Override public List<AlphaLevelCommandTerminal.AccountLevelEntry> listAccounts() {
        return accountBackend.listAccounts();
    }

    @Override public List<AlphaLevelCommandTerminal.RewardableModuleEntry> listRewardableModules() {
        return accountBackend.listRewardableModules();
    }

    @Override public AlphaLevelCommandTerminal.RewardOverview getRewardOverview() {
        Map<Integer, List<String>> byLevel = new LinkedHashMap<Integer, List<String>>();
        for (LevelRewardDefinition definition : rewardService.getAllRewards()) {
            if (definition == null) continue;
            List<String> ids = byLevel.get(definition.getLevel());
            if (ids == null) {
                ids = new ArrayList<String>();
                byLevel.put(definition.getLevel(), ids);
            }
            ids.add(definition.getId());
        }

        List<Integer> configuredLevels = levelCatalog.getLevels();
        Set<Integer> allLevels = new LinkedHashSet<Integer>();
        if (configuredLevels != null) {
            for (Integer level : configuredLevels) {
                if (level != null && level.intValue() > 0) allLevels.add(level);
            }
        }
        allLevels.addAll(byLevel.keySet());

        List<Integer> sortedLevels = new ArrayList<Integer>(allLevels);
        Collections.sort(sortedLevels, new Comparator<Integer>() {
            @Override public int compare(Integer left, Integer right) {
                return left.compareTo(right);
            }
        });

        List<AlphaLevelCommandTerminal.LevelRewardEntry> withRewards =
                new ArrayList<AlphaLevelCommandTerminal.LevelRewardEntry>();
        List<Integer> withoutRewards = new ArrayList<Integer>();
        for (Integer level : sortedLevels) {
            List<String> ids = byLevel.get(level);
            if (ids == null || ids.isEmpty()) {
                withoutRewards.add(level);
            } else {
                withRewards.add(new AlphaLevelCommandTerminal.LevelRewardEntry(level, ids));
            }
        }
        return new AlphaLevelCommandTerminal.RewardOverview(withRewards, withoutRewards);
    }
}
