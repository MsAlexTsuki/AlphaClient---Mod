package com.alpharip.staffmod.alphalevelsystem;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Persistent local XP ledger. Replace with an account-backed implementation for Supabase later. */
public final class FileBackedXpLedger implements XpLedger {
    private final Path file;
    private final Map<String, List<XpAward>> awards = new HashMap<String, List<XpAward>>();
    private final Map<String, Set<String>> ids = new HashMap<String, Set<String>>();
    private final Map<String, Long> totals = new HashMap<String, Long>();

    public FileBackedXpLedger(Path file) {
        if (file == null) throw new IllegalArgumentException("file is required");
        this.file = file;
        load();
    }

    private void load() {
        JsonArray rows = LocalJsonFile.read(file).getAsJsonArray("awards");
        if (rows == null) return;
        for (JsonElement element : rows) {
            if (!element.isJsonObject()) continue;
            JsonObject row = element.getAsJsonObject();
            try {
                XpAward award = new XpAward(row.get("account").getAsString(), row.get("id").getAsString(),
                        XpSource.valueOf(row.get("source").getAsString()), row.get("amount").getAsLong(),
                        row.get("description").getAsString(), row.get("createdAt").getAsLong());
                addLoaded(award);
            } catch (RuntimeException invalidRow) {
                throw new IllegalStateException("Invalid XP award in " + file, invalidRow);
            }
        }
    }

    private void addLoaded(XpAward award) {
        Set<String> accountIds = ids.computeIfAbsent(award.getAccountId(), key -> new HashSet<String>());
        if (!accountIds.add(award.getAwardId())) return;
        List<XpAward> list = awards.computeIfAbsent(award.getAccountId(), key -> new ArrayList<XpAward>());
        list.add(award);
        long current = getTotalXp(award.getAccountId());
        totals.put(award.getAccountId(), current > Long.MAX_VALUE - award.getAmount()
                ? Long.MAX_VALUE : current + award.getAmount());
    }

    @Override public synchronized boolean addAward(XpAward award) {
        if (award == null) return false;
        Set<String> accountIds = ids.get(award.getAccountId());
        if (accountIds != null && accountIds.contains(award.getAwardId())) return false;
        addLoaded(award);
        save();
        return true;
    }

    private void save() {
        JsonObject root = new JsonObject();
        JsonArray rows = new JsonArray();
        for (List<XpAward> list : awards.values()) for (XpAward award : list) {
            JsonObject row = new JsonObject();
            row.addProperty("account", award.getAccountId());
            row.addProperty("id", award.getAwardId());
            row.addProperty("source", award.getSource().name());
            row.addProperty("amount", award.getAmount());
            row.addProperty("description", award.getDescription());
            row.addProperty("createdAt", award.getCreatedAtMillis());
            rows.add(row);
        }
        root.add("awards", rows);
        LocalJsonFile.write(file, root);
    }

    @Override public synchronized long getTotalXp(String accountId) {
        Long value = totals.get(accountId);
        return value == null ? 0L : value.longValue();
    }

    @Override public synchronized List<XpAward> getAwards(String accountId) {
        List<XpAward> value = awards.get(accountId);
        return value == null ? Collections.<XpAward>emptyList()
                : Collections.unmodifiableList(new ArrayList<XpAward>(value));
    }
}
