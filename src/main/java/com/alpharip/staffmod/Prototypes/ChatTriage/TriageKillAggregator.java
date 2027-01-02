package com.alpharip.staffmod.chattriage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Groups structured kill events by player within a rolling time window. */
public final class TriageKillAggregator {
    public static final int MAX_TRACKED_PLAYERS = 256;

    private final Map<String, List<TriageKillEvent>> recent =
            new LinkedHashMap<String, List<TriageKillEvent>>();
    private final int windowMillis;
    private final int maxEntries;

    public TriageKillAggregator(int windowMillis, int maxEntries) {
        if (windowMillis < 0 || maxEntries < 1) {
            throw new IllegalArgumentException("Invalid kill aggregation limits");
        }

        this.windowMillis = windowMillis;
        this.maxEntries = maxEntries;
    }

    public synchronized TriageKillGroup add(TriageKillEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("event");
        }

        List<TriageKillEvent> events = recent.get(event.getPlayer());
        if (events == null) {
            if (recent.size() >= MAX_TRACKED_PLAYERS) {
                Iterator<String> oldestPlayer = recent.keySet().iterator();
                if (oldestPlayer.hasNext()) {
                    oldestPlayer.next();
                    oldestPlayer.remove();
                }
            }

            events = new ArrayList<TriageKillEvent>();
            recent.put(event.getPlayer(), events);
        }

        events.add(event);
        Collections.sort(events, new Comparator<TriageKillEvent>() {
            @Override
            public int compare(TriageKillEvent first, TriageKillEvent second) {
                return Long.compare(first.getTimestamp(), second.getTimestamp());
            }
        });

        long latestTimestamp = events.get(events.size() - 1).getTimestamp();
        long cutoff = latestTimestamp - windowMillis;

        for (int index = events.size() - 1; index >= 0; index--) {
            if (events.get(index).getTimestamp() < cutoff) {
                events.remove(index);
            }
        }

        while (events.size() > maxEntries) {
            events.remove(0);
        }

        return new TriageKillGroup(event.getPlayer(), events);
    }

    public synchronized void clear() {
        recent.clear();
    }
}