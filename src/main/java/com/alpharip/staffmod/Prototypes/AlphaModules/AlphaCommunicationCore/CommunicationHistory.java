package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded, thread-safe in-memory message history. */
public class CommunicationHistory {
    private final List<CommunicationMessage> messages = new ArrayList<CommunicationMessage>();
    private final int maximumEntries;

    public CommunicationHistory(int maximumEntries) {
        this.maximumEntries = Math.max(1, maximumEntries);
    }

    public synchronized void add(CommunicationMessage message) {
        if (message == null) return;
        messages.add(message);
        while (messages.size() > maximumEntries) messages.remove(0);
    }

    public synchronized List<CommunicationMessage> query(CommunicationMessageFilter filter) {
        CommunicationMessageFilter actual = filter == null ? CommunicationMessageFilter.all() : filter;
        List<CommunicationMessage> result = new ArrayList<CommunicationMessage>();
        for (CommunicationMessage message : messages) if (actual.matches(message)) result.add(message);
        return Collections.unmodifiableList(result);
    }

    public synchronized List<CommunicationMessage> snapshot() {
        return Collections.unmodifiableList(new ArrayList<CommunicationMessage>(messages));
    }

    public synchronized void clear() { messages.clear(); }
    public synchronized int size() { return messages.size(); }
}
