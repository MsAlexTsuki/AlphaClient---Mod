package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** Bounded, newest-first in-memory audit log for local prototype use. */
public final class InMemoryUseAuditLog implements UseAuditLog {
    private int limit;
    private final Deque<UseAuditEntry> entries = new ArrayDeque<UseAuditEntry>();

    public InMemoryUseAuditLog(int limit) {
        setLimit(limit);
    }

    public synchronized void setLimit(int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("Audit limit must be positive.");
        }
        this.limit = limit;
        trim();
    }

    @Override
    public synchronized void append(UseAuditEntry entry) {
        if (entry == null) {
            return;
        }
        entries.addFirst(entry);
        trim();
    }

    @Override
    public synchronized List<UseAuditEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<UseAuditEntry>(entries));
    }

    @Override
    public synchronized void clear() {
        entries.clear();
    }

    private void trim() {
        while (entries.size() > limit) {
            entries.removeLast();
        }
    }
}
