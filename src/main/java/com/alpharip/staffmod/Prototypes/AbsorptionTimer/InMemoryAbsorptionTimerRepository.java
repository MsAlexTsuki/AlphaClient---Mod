package com.alpharip.staffmod.absorptiontimer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemoryAbsorptionTimerRepository implements AbsorptionTimerRepository {
    private final Map<String, AbsorptionTimerEntry> entries =
        new LinkedHashMap<String, AbsorptionTimerEntry>();

    public synchronized AbsorptionTimerEntry get(String id) { return entries.get(id); }

    public synchronized boolean put(AbsorptionTimerEntry entry) {
        if (entry == null || entry.getEffect() == null
                || entry.getEffect().getId() == null) {
            return false;
        }
        boolean added = !entries.containsKey(entry.getEffect().getId());
        entries.put(entry.getEffect().getId(), entry);
        return added;
    }

    public synchronized boolean remove(String id) { return entries.remove(id) != null; }

    public synchronized List<AbsorptionTimerEntry> getAll() {
        return Collections.unmodifiableList(
            new ArrayList<AbsorptionTimerEntry>(entries.values()));
    }

    public synchronized void clear() { entries.clear(); }
    public synchronized int size() { return entries.size(); }
}