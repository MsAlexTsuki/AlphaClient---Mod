package com.alpharip.staffmod.alphalevelsystem;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Supabase-backed Founder terminal adapter for Alpha Level administration. */
public final class SupabaseAlphaLevelAdminBackend implements AlphaLevelCommandTerminal.AdminBackend {
    @Override public String setLevel(String account, int level) {
        return accountAction("setlevel", account, Integer.valueOf(level), null);
    }

    @Override public String resetLevel(String account) {
        return accountAction("resetlevel", account, null, null);
    }

    @Override public String adjustXp(String account, long amount, boolean give) {
        if (amount <= 0L) return "XP amount must be a positive whole number.";
        return accountAction(give ? "givexp" : "takexp", account, null, Long.valueOf(amount));
    }

    private String accountAction(String action, String account, Integer level, Long amount) {
        try {
            JsonObject response = SupabaseCommunityService.executeAlphaLevelAdmin(
                    action, account, level, amount, null, null);
            if (response.has("ok") && !response.get("ok").getAsBoolean())
                return message(response, "Alpha Level administration was rejected.");
            String currentLevel = value(response, "level");
            String totalXp = value(response, "total_xp");
            if (currentLevel != null && totalXp != null)
                return "Updated " + account + ": Level " + currentLevel + ", " + totalXp + " total XP.";
            return message(response, "Alpha Level account updated.");
        } catch (Exception exception) {
            return failure(exception);
        }
    }

    @Override public String setReward(int level, String rewardId) {
        return catalogAction("setreward", level, rewardId, null);
    }

    @Override public String takeReward(int level, String rewardId) {
        return catalogAction("takereward", level, rewardId, null);
    }

    @Override public String createLevel(int level, String id) {
        return catalogAction("newlevel", level, null, id);
    }

    private String catalogAction(String action, int level, String rewardId, String levelId) {
        try {
            JsonObject response = SupabaseCommunityService.executeAlphaLevelCatalog(
                    action, level, rewardId, levelId);
            return message(response, "Alpha Level catalogue updated.");
        } catch (Exception exception) {
            return failure(exception);
        }
    }

    @Override public List<AlphaLevelCommandTerminal.AccountLevelEntry> listAccounts() {
        try {
            JsonObject response = SupabaseCommunityService.executeAlphaLevelAdmin(
                    "list", null, null, null, null, null);
            JsonArray accounts = array(response, "accounts");
            List<AlphaLevelCommandTerminal.AccountLevelEntry> result =
                    new ArrayList<AlphaLevelCommandTerminal.AccountLevelEntry>();
            for (JsonElement element : accounts) {
                if (element == null || !element.isJsonObject()) continue;
                JsonObject row = element.getAsJsonObject();
                String account = value(row, "alphaAccount");
                String level = value(row, "level");
                if (account != null && level != null)
                    result.add(new AlphaLevelCommandTerminal.AccountLevelEntry(account, Integer.parseInt(level)));
            }
            return result;
        } catch (Exception exception) {
            throw new IllegalStateException(failure(exception));
        }
    }

    @Override public AlphaLevelCommandTerminal.RewardOverview getRewardOverview() {
        try {
            JsonObject response = SupabaseCommunityService.executeAlphaLevelAdmin(
                    "rewardlist", null, null, null, null, null);
            List<AlphaLevelCommandTerminal.LevelRewardEntry> withRewards =
                    new ArrayList<AlphaLevelCommandTerminal.LevelRewardEntry>();
            for (JsonElement element : array(response, "levelsWithRewards")) {
                if (element == null || !element.isJsonObject()) continue;
                JsonObject row = element.getAsJsonObject();
                String levelValue = value(row, "level");
                if (levelValue == null) continue;
                List<String> rewardIds = new ArrayList<String>();
                JsonArray ids = array(row, "rewardIds");
                for (JsonElement id : ids) if (id != null && !id.isJsonNull()) rewardIds.add(id.getAsString());
                withRewards.add(new AlphaLevelCommandTerminal.LevelRewardEntry(
                        Integer.parseInt(levelValue), rewardIds));
            }
            List<Integer> withoutRewards = new ArrayList<Integer>();
            for (JsonElement element : array(response, "levelsWithoutRewards")) {
                if (element != null && !element.isJsonNull()) withoutRewards.add(Integer.valueOf(element.getAsInt()));
            }
            return new AlphaLevelCommandTerminal.RewardOverview(withRewards, withoutRewards);
        } catch (Exception exception) {
            throw new IllegalStateException(failure(exception));
        }
    }

    private static JsonArray array(JsonObject object, String key) {
        JsonElement value = object == null ? null : object.get(key);
        return value != null && value.isJsonArray() ? value.getAsJsonArray() : new JsonArray();
    }

    private static String value(JsonObject object, String key) {
        if (object == null) return null;
        JsonElement value = object.get(key);
        return value == null || value.isJsonNull() ? null : value.getAsString();
    }

    private static String message(JsonObject response, String fallback) {
        String message = value(response, "message");
        return message == null || message.trim().isEmpty() ? fallback : message;
    }

    private static String failure(Exception exception) {
        String message = exception.getMessage();
        return "Command failed: " + (message == null || message.trim().isEmpty()
                ? "unknown Alpha Level backend error" : message);
    }
}
