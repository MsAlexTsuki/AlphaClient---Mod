package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory completion history for this prototype session. */
public final class DailyChallengeHistory {
    private final Map<LocalDate, List<String>> completed = new LinkedHashMap<LocalDate, List<String>>();
    public synchronized void record(LocalDate date, String challengeId) {
        List<String> ids = completed.get(date);
        if (ids == null) { ids = new ArrayList<String>(); completed.put(date, ids); }
        if (!ids.contains(challengeId)) ids.add(challengeId);
    }
    public synchronized List<String> getCompleted(LocalDate date) {
        List<String> ids = completed.get(date);
        return ids == null ? Collections.<String>emptyList()
                : Collections.unmodifiableList(new ArrayList<String>(ids));
    }
    public synchronized int getTotalCompletions() {
        int count = 0;
        for (List<String> ids : completed.values()) count += ids.size();
        return count;
    }
    public synchronized Map<LocalDate, List<String>> snapshot() {
        Map<LocalDate, List<String>> copy = new LinkedHashMap<LocalDate, List<String>>();
        for (Map.Entry<LocalDate, List<String>> entry : completed.entrySet())
            copy.put(entry.getKey(), Collections.unmodifiableList(new ArrayList<String>(entry.getValue())));
        return Collections.unmodifiableMap(copy);
    }
}
