package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** Bounded, newest-first in-memory interaction audit log. */
public final class InMemoryInteractionAuditLog implements InteractionAuditLog {
    private int limit;
    private final Deque<InteractionAuditEntry> entries =
            new ArrayDeque<InteractionAuditEntry>();

    public InMemoryInteractionAuditLog(int limit) {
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
    public synchronized void append(InteractionAuditEntry entry) {
        if (entry == null) {
            return;
        }
        entries.addFirst(entry);
        trim();
    }

    @Override
    public synchronized List<InteractionAuditEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<InteractionAuditEntry>(entries));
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
