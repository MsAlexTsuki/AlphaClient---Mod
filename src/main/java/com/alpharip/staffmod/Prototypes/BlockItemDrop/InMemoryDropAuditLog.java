package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** Bounded, newest-first in-memory audit log. */
public final class InMemoryDropAuditLog implements DropAuditLog {
    private int limit;
    private final Deque<DropAuditEntry> entries = new ArrayDeque<DropAuditEntry>();

    public InMemoryDropAuditLog(int limit) {
        setLimit(limit);
    }

    public synchronized void setLimit(int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("Audit history limit must be positive.");
        }
        this.limit = limit;
        trim();
    }

    @Override
    public synchronized void append(DropAuditEntry entry) {
        if (entry == null) {
            return;
        }
        entries.addFirst(entry);
        trim();
    }

    @Override
    public synchronized List<DropAuditEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<DropAuditEntry>(entries));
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
