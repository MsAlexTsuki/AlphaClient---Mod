package com.alpharip.staffmod.alphalevelsystem;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Persistent local reward registry and delivery ledger. Reward IDs are stored unchanged. */
public final class FileBackedLevelRewardStore implements LevelRewardStore {
    private final Path file;
    private final Map<String, LevelRewardDefinition> rewards = new LinkedHashMap<String, LevelRewardDefinition>();
    private final Set<String> granted = new HashSet<String>();

    public FileBackedLevelRewardStore(Path file) {
        if (file == null) throw new IllegalArgumentException("file is required");
        this.file = file;
        JsonObject root = LocalJsonFile.read(file);
        JsonArray definitions = root.getAsJsonArray("rewards");
        if (definitions != null) for (JsonElement element : definitions) {
            JsonObject row = element.getAsJsonObject();
            LevelRewardDefinition definition = new LevelRewardDefinition(
                    row.get("level").getAsInt(), row.get("id").getAsString());
            rewards.put(rewardKey(definition.getLevel(), definition.getId()), definition);
        }
        JsonArray deliveries = root.getAsJsonArray("granted");
        if (deliveries != null) for (JsonElement element : deliveries) {
            JsonObject row = element.getAsJsonObject();
            granted.add(grantKey(row.get("account").getAsString(),
                    row.get("level").getAsInt(), row.get("id").getAsString()));
        }
    }

    private static String rewardKey(int level, String id) { return level + "|" + id; }
    private static String grantKey(String account, int level, String id) {
        return account.length() + ":" + account + level + ":" + id.length() + ":" + id;
    }

    @Override public synchronized boolean addReward(LevelRewardDefinition reward) {
        if (reward == null) return false;
        String key = rewardKey(reward.getLevel(), reward.getId());
        if (rewards.containsKey(key)) return false;
        rewards.put(key, reward);
        save();
        return true;
    }

    @Override public synchronized boolean removeReward(int level, String rewardId) {
        if (rewardId == null || rewards.remove(rewardKey(level, rewardId)) == null) return false;
        save();
        return true;
    }

    @Override public synchronized List<LevelRewardDefinition> getRewards(int level) {
        List<LevelRewardDefinition> result = new ArrayList<LevelRewardDefinition>();
        for (LevelRewardDefinition reward : rewards.values())
            if (reward.getLevel() == level) result.add(reward);
        return Collections.unmodifiableList(result);
    }

    @Override public synchronized List<LevelRewardDefinition> getAllRewards() {
        return Collections.unmodifiableList(new ArrayList<LevelRewardDefinition>(rewards.values()));
    }

    @Override public synchronized boolean isGranted(String accountId, int level, String rewardId) {
        return granted.contains(grantKey(accountId, level, rewardId));
    }

    @Override public synchronized void markGranted(String accountId, int level, String rewardId) {
        if (granted.add(grantKey(accountId, level, rewardId))) save();
    }

    private void save() {
        JsonObject root = new JsonObject();
        JsonArray definitions = new JsonArray();
        for (LevelRewardDefinition definition : rewards.values()) {
            JsonObject row = new JsonObject();
            row.addProperty("level", definition.getLevel());
            row.addProperty("id", definition.getId());
            definitions.add(row);
        }
        JsonArray deliveries = new JsonArray();
        for (String key : granted) {
            // Grant keys use length-prefixed account and reward IDs to avoid delimiter collisions.
            int colon = key.indexOf(':');
            int accountLength = Integer.parseInt(key.substring(0, colon));
            int accountStart = colon + 1;
            String account = key.substring(accountStart, accountStart + accountLength);
            int levelStart = accountStart + accountLength;
            int levelEnd = key.indexOf(':', levelStart);
            int level = Integer.parseInt(key.substring(levelStart, levelEnd));
            int idLengthEnd = key.indexOf(':', levelEnd + 1);
            int idLength = Integer.parseInt(key.substring(levelEnd + 1, idLengthEnd));
            String id = key.substring(idLengthEnd + 1);
            if (id.length() != idLength) throw new IllegalStateException("Corrupt reward delivery key.");
            JsonObject row = new JsonObject();
            row.addProperty("account", account);
            row.addProperty("level", level);
            row.addProperty("id", id);
            deliveries.add(row);
        }
        root.add("rewards", definitions);
        root.add("granted", deliveries);
        LocalJsonFile.write(file, root);
    }
}
