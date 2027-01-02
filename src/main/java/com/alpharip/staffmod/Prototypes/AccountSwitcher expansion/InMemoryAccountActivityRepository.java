package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded, synchronized, newest-first process-local account activity history. */
public final class InMemoryAccountActivityRepository implements AccountActivityRepository {
    private final List<AccountActivityEvent> events = new ArrayList<AccountActivityEvent>();
    public synchronized void append(AccountActivityEvent event, int maximumEntries) {
        if (event == null || maximumEntries < 1) {
            throw new IllegalArgumentException("Event and positive capacity are required.");
        }
        events.add(event);
        while (events.size() > maximumEntries) events.remove(0);
    }
    public synchronized List<AccountActivityEvent> getAll() {
        List<AccountActivityEvent> copy = new ArrayList<AccountActivityEvent>(events);
        Collections.reverse(copy);
        return copy;
    }
    public synchronized void clear() { events.clear(); }
}
