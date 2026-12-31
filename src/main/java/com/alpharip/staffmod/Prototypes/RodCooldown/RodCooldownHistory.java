package com.alpharip.staffmod.prototypes.rodcooldown;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class RodCooldownHistory {
    private final List<RodCooldownHistoryEntry> entries = new ArrayList<RodCooldownHistoryEntry>();
    private final int limit;
    public RodCooldownHistory(int limit) {
        if (limit < 1) throw new IllegalArgumentException("limit must be positive");
        this.limit = limit;
    }
    public void add(RodCooldownHistoryEntry entry) {
        if (entry == null) return;
        entries.add(0, entry);
        while (entries.size() > limit) entries.remove(entries.size() - 1);
    }
    public List<RodCooldownHistoryEntry> getEntries() {
        return Collections.unmodifiableList(new ArrayList<RodCooldownHistoryEntry>(entries));
    }
    public int size() { return entries.size(); }
    public void clear() { entries.clear(); }
}
