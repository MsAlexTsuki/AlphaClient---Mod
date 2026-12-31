package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Maintains bounded per-player sequences and exposes repeated-sequence analysis. */
public final class BehaviorSequenceEngineService {
    private BehaviorSequenceEngine engine;
    private final BehaviorSequenceAnalyzer analyzer = new BehaviorSequenceAnalyzer();
    private final Map<String, List<BehaviorSequenceEvent>> byPlayer =
            new LinkedHashMap<String, List<BehaviorSequenceEvent>>();
    private final int maximumEventsPerPlayer;

    public BehaviorSequenceEngineService(int maximumEventsPerPlayer) {
        this(new BehaviorSequenceEngine(), maximumEventsPerPlayer);
    }

    public BehaviorSequenceEngineService(
            BehaviorSequenceEngine engine,
            int maximumEventsPerPlayer) {
        if (engine == null || maximumEventsPerPlayer < 1) {
            throw new IllegalArgumentException("Engine and positive event capacity are required.");
        }
        this.engine = engine;
        this.maximumEventsPerPlayer = maximumEventsPerPlayer;
    }

    public synchronized boolean record(String playerId, String label, long timestampMillis) {
        final BehaviorSequenceEvent event;
        try {
            event = new BehaviorSequenceEvent(playerId, label, timestampMillis);
        } catch (IllegalArgumentException invalid) {
            return false;
        }

        List<BehaviorSequenceEvent> events = byPlayer.get(event.getPlayerId());
        if (events == null) {
            events = new ArrayList<BehaviorSequenceEvent>();
            byPlayer.put(event.getPlayerId(), events);
        }
        if (!events.isEmpty()
                && timestampMillis < events.get(events.size() - 1).getTimestampMillis()) {
            return false;
        }

        events.add(event);
        while (events.size() > maximumEventsPerPlayer) {
            events.remove(0);
        }
        rebuildEngine();
        return true;
    }

    public synchronized List<BehaviorSequenceMatch> repeated(
            String playerId,
            int minimumLength,
            int maximumLength,
            int minimumOccurrences) {
        List<BehaviorSequenceEvent> events = byPlayer.get(playerId);
        if (events == null) {
            return Collections.emptyList();
        }
        return analyzer.repeated(
                playerId,
                new ArrayList<BehaviorSequenceEvent>(events),
                minimumLength,
                maximumLength,
                minimumOccurrences);
    }

    public synchronized List<BehaviorSequenceEvent> events(String playerId) {
        List<BehaviorSequenceEvent> events = byPlayer.get(playerId);
        return events == null
                ? Collections.<BehaviorSequenceEvent>emptyList()
                : Collections.unmodifiableList(new ArrayList<BehaviorSequenceEvent>(events));
    }

    public synchronized void clear(String playerId) {
        if (playerId != null) {
            byPlayer.remove(playerId);
            rebuildEngine();
        }
    }

    public synchronized void clearAll() {
        byPlayer.clear();
        engine.clear();
    }

    public synchronized int playerCount() {
        return byPlayer.size();
    }

    public synchronized int totalEvents() {
        int total = 0;
        for (List<BehaviorSequenceEvent> events : byPlayer.values()) {
            total += events.size();
        }
        return total;
    }

    private void rebuildEngine() {
        engine = new BehaviorSequenceEngine();
        for (List<BehaviorSequenceEvent> events : byPlayer.values()) {
            for (BehaviorSequenceEvent event : events) {
                engine.add(event.getLabel());
            }
        }
    }
}
