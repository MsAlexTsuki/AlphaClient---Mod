package com.alpharip.staffmod.alphalevelsystem;

import com.alpharip.staffmod.Cosmetics.System.CosmeticsRuntime;
import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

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

    @Override public String setLevelXpRequirement(int level, long amount) {
        if (level < 1) return "Level must be at least 1.";
        if (amount <= 0L) return "XP requirement must be a positive whole number.";
        try {
            JsonObject response = SupabaseCommunityService.executeAlphaLevelSetXpRequirement(level, amount);
            return message(response, "XP requirement saved.");
        } catch (Exception exception) {
            return failure(exception);
        }
    }

    @Override public String adjustCoins(String account, long amount, String action, String reason) {
        if (amount <= 0L) return "AlphaCoins amount must be a positive whole number.";
        if (!"givecoins".equals(action) && !"takecoins".equals(action) && !"giveaway".equals(action))
            return "Unsupported AlphaCoins administration action.";
        if ("giveaway".equals(action) && (reason == null || reason.trim().isEmpty() || reason.trim().length() > 160))
            return "Giveaway reason must contain 1-160 characters.";
        try {
            JsonObject response = SupabaseCommunityService.executeAlphaCoinsAdmin(
                    action, account, Long.valueOf(amount), reason, UUID.randomUUID().toString());
            String status = value(response, "status");
            if ("insufficient_funds".equals(status)) {
                return value(response, "alpha_account") + " does not have enough AlphaCoins. Current balance: "
                        + value(response, "balance") + ".";
            }
            if (!"success".equals(status) && !"already_processed".equals(status))
                return message(response, "AlphaCoins administration was rejected.");
            String target = value(response, "alpha_account");
            String balance = value(response, "balance");
            String transaction = value(response, "transaction_id");
            String verb = "takecoins".equals(action) ? "removed from" : "granted to";
            String label = "giveaway".equals(action) ? "Giveaway" : "AlphaCoins";
            return label + ": " + amount + " AlphaCoins " + verb + " " + target
                    + ". New balance: " + balance + ". Transaction: " + transaction + ".";
        } catch (Exception exception) {
            return "AlphaCoins command failed: " + (exception.getMessage() == null
                    ? "unknown backend error" : exception.getMessage());
        }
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
        if (rewardId == null || rewardId.trim().isEmpty()) return "Reward ID is required.";
        String normalizedRewardId = rewardId.trim();
        if (!normalizedRewardId.regionMatches(true, 0, "rank:", 0, 5)
                && !normalizedRewardId.regionMatches(true, 0, "alphacoins:", 0, 11)
                && !normalizedRewardId.regionMatches(true, 0, "cosmetic:", 0, 9)) {
            try {
                boolean eligible = false;
                for (AlphaLevelCommandTerminal.RewardableModuleEntry module : listRewardableModules()) {
                    if (module != null && normalizedRewardId.equals(module.moduleId)) { eligible = true; break; }
                }
                if (!eligible) return "Unknown or disabled AlphaPerms module ID. Run modules to list eligible IDs.";
            } catch (Exception exception) {
                return failure(exception);
            }
        }
        if (rewardId != null && rewardId.regionMatches(true, 0, "cosmetic:", 0, 9)) {
            String cosmeticId = rewardId.substring(9).trim();
            if (cosmeticId.isEmpty() || !CosmeticsRuntime.getInstance().getRegistry().contains(cosmeticId)) {
                return "Unknown cosmetic ID. Use an ID from the loaded Cosmetics catalog.";
            }
        }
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

    @Override public List<AlphaLevelCommandTerminal.RewardableModuleEntry> listRewardableModules() {
        try {
            JsonObject response = SupabaseCommunityService.getAlphaLevelRewardableModules();
            JsonArray modules = array(response, "modules");
            List<AlphaLevelCommandTerminal.RewardableModuleEntry> result =
                    new ArrayList<AlphaLevelCommandTerminal.RewardableModuleEntry>();
            for (JsonElement element : modules) {
                if (element == null || !element.isJsonObject()) continue;
                JsonObject row = element.getAsJsonObject();
                String id = value(row, "module_id");
                String name = value(row, "display_name");
                String category = value(row, "category_key");
                if (id != null && !id.trim().isEmpty()) {
                    result.add(new AlphaLevelCommandTerminal.RewardableModuleEntry(id, name, category));
                }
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
