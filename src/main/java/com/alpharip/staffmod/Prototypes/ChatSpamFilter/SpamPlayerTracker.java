package com.alpharip.staffmod.chatspamfilter;

import java.util.LinkedHashMap;
import java.util.Map;

public final class SpamPlayerTracker {
    private final Map<String, SpamPlayerState> states = new LinkedHashMap<String, SpamPlayerState>();
    private final int capacity;

    public SpamPlayerTracker(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
    }

    public synchronized SpamPlayerState getOrCreate(String playerId) {
        SpamPlayerState state = states.get(playerId);
        if (state == null) {
            if (states.size() >= capacity) {
                String oldest = states.keySet().iterator().next();
                states.remove(oldest);
            }
            state = new SpamPlayerState();
            states.put(playerId, state);
        }
        return state;
    }

    public synchronized boolean remove(String playerId) { return states.remove(playerId) != null; }
    public synchronized int size() { return states.size(); }
    public synchronized Map<String, SpamPlayerState> snapshot() {
        return new LinkedHashMap<String, SpamPlayerState>(states);
    }
    public synchronized void clear() { states.clear(); }
}