package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** Bounded, newest-first in-memory audit log for local prototype use. */
public final class InMemoryUseAuditLog implements UseAuditLog {
    private final int limit;
    private final Deque<UseAuditEntry> entries = new ArrayDeque<UseAuditEntry>();

    public InMemoryUseAuditLog(int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("Audit limit must be positive.");
        }
        this.limit = limit;
    }

    @Override
    public synchronized void append(UseAuditEntry entry) {
        if (entry == null) {
            return;
        }
        entries.addFirst(entry);
        while (entries.size() > limit) {
            entries.removeLast();
        }
    }

    @Override
    public synchronized List<UseAuditEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<UseAuditEntry>(entries));
    }

    @Override
    public synchronized void clear() {
        entries.clear();
    }
}
