package com.alpharip.staffmod.alphalevelsystem;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/** Persistent local challenge progress store; account IDs remain data keys, not filenames. */
public final class FileBackedChallengeProgressStore implements ChallengeProgressStore {
    private final Path file;
    private final Map<String, Long> progress = new HashMap<String, Long>();

    public FileBackedChallengeProgressStore(Path file) {
        if (file == null) throw new IllegalArgumentException("file is required");
        this.file = file;
        JsonArray rows = LocalJsonFile.read(file).getAsJsonArray("progress");
        if (rows != null) for (JsonElement element : rows) {
            if (!element.isJsonObject()) continue;
            JsonObject row = element.getAsJsonObject();
            progress.put(key(row.get("account").getAsString(), row.get("challenge").getAsString(),
                    row.get("period").getAsString()), Math.max(0L, row.get("value").getAsLong()));
        }
    }

    private static String key(String account, String challenge, String period) {
        return account.length() + ":" + account + challenge.length() + ":" + challenge + period;
    }

    @Override public synchronized long getProgress(String accountId, String challengeId, String periodKey) {
        Long value = progress.get(key(accountId, challengeId, periodKey));
        return value == null ? 0L : value.longValue();
    }

    @Override public synchronized void setProgress(String accountId, String challengeId, String periodKey, long value) {
        if (accountId == null || challengeId == null || periodKey == null)
            throw new IllegalArgumentException("accountId, challengeId and periodKey are required");
        progress.put(key(accountId, challengeId, periodKey), Math.max(0L, value));
        save();
    }

    private void save() {
        JsonObject root = new JsonObject();
        JsonArray rows = new JsonArray();
        for (Map.Entry<String, Long> entry : progress.entrySet()) {
            // Keep structured keys in the file; the in-memory composite key is never parsed back.
            String composite = entry.getKey();
            // Values are stored separately by decoding the length-prefixed key.
            int firstColon = composite.indexOf(':');
            int accountLength = Integer.parseInt(composite.substring(0, firstColon));
            int accountStart = firstColon + 1;
            String account = composite.substring(accountStart, accountStart + accountLength);
            int challengeLengthStart = accountStart + accountLength;
            int secondColon = composite.indexOf(':', challengeLengthStart);
            int challengeLength = Integer.parseInt(composite.substring(challengeLengthStart, secondColon));
            int challengeStart = secondColon + 1;
            String challenge = composite.substring(challengeStart, challengeStart + challengeLength);
            String period = composite.substring(challengeStart + challengeLength);
            JsonObject row = new JsonObject();
            row.addProperty("account", account);
            row.addProperty("challenge", challenge);
            row.addProperty("period", period);
            row.addProperty("value", entry.getValue());
            rows.add(row);
        }
        root.add("progress", rows);
        LocalJsonFile.write(file, root);
    }
}
