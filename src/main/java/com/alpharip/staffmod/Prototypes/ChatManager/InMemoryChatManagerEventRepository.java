package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized bounded event store; contents are not persisted between runs. */
public final class InMemoryChatManagerEventRepository implements ChatManagerEventRepository {
    private final List<ChatManagerEvent> events = new ArrayList<ChatManagerEvent>();
    private int capacity;
    public InMemoryChatManagerEventRepository(int capacity) { setCapacity(capacity); }
    @Override public synchronized void add(ChatManagerEvent event) {
        if (event == null) return;
        while (events.size() >= capacity) events.remove(0);
        events.add(event);
    }
    @Override public synchronized List<ChatManagerEvent> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatManagerEvent>(events));
    }
    @Override public synchronized void setCapacity(int value) {
        if (value < 1) throw new IllegalArgumentException("Capacity must be positive.");
        capacity = value;
        while (events.size() > capacity) events.remove(0);
    }
    @Override public synchronized void clear() { events.clear(); }
}