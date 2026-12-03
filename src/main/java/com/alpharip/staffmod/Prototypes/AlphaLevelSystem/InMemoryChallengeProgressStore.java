package com.alpharip.staffmod.alphalevelsystem;

import java.util.HashMap;
import java.util.Map;

/** Local preview store only; challenge progress is not persisted or synchronized. */
public final class InMemoryChallengeProgressStore implements ChallengeProgressStore {
    private final Map<String, Long> progress = new HashMap<String, Long>();
    private String key(String accountId, String challengeId, String periodKey) {
        return accountId + "|" + challengeId + "|" + periodKey;
    }
    @Override public synchronized long getProgress(String accountId, String challengeId, String periodKey) {
        Long value = progress.get(key(accountId, challengeId, periodKey));
        return value == null ? 0L : value.longValue();
    }
    @Override public synchronized void setProgress(String accountId, String challengeId, String periodKey, long value) {
        progress.put(key(accountId, challengeId, periodKey), Long.valueOf(Math.max(0L, value)));
    }
}
