package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded in-memory action audit; does not persist personal or chat content. */
public final class UtilityAuditLog {
    private final int limit;
    private final List<UtilityAuditEntry> entries = new ArrayList<UtilityAuditEntry>();
    public UtilityAuditLog(int limit) {
        if (limit < 1 || limit > 5000) throw new IllegalArgumentException("limit must be 1..5000");
        this.limit = limit;
    }
    public synchronized void append(UtilityAuditEntry entry) {
        if (entry == null) throw new IllegalArgumentException("entry is required");
        entries.add(entry);
        while (entries.size() > limit) entries.remove(0);
    }
    public synchronized List<UtilityAuditEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<UtilityAuditEntry>(entries));
    }
    public synchronized void clear() { entries.clear(); }
}
