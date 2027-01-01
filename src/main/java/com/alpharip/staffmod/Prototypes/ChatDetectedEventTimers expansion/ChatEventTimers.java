package com.alpharip.staffmod.chateventtimersexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Compatibility facade for the original ChatEventTimers idea.
 * The original set/get/active/remove method shapes and manual map semantics are retained.
 */
public class ChatEventTimers {
    public static final class Timer {
        public final String name;
        public final long endAt;

        private Timer(String name, long endAt) {
            this.name = name;
            this.endAt = endAt;
        }

        public long remaining(long now) {
            if (now >= endAt) return 0L;
            return endAt - now;
        }

        public boolean expired(long now) { return now >= endAt; }
    }

    private final Map<String, Timer> timers = new LinkedHashMap<String, Timer>();
    private final ChatEventTimersService service;

    public ChatEventTimers() {
        this.service = new ChatEventTimersService();
    }

    public synchronized void set(String name, long now, long duration) {
        String cleanName = requiredName(name);
        if (now < 0L || duration < 0L) {
            throw new IllegalArgumentException("Timestamp and duration cannot be negative");
        }
        long endAt = duration > Long.MAX_VALUE - now
                ? Long.MAX_VALUE : now + duration;
        timers.put(key(cleanName), new Timer(cleanName, endAt));
    }

    public synchronized Timer get(String name) {
        return name == null ? null : timers.get(key(name));
    }

    public synchronized List<Timer> active(long now) {
        List<Timer> active = new ArrayList<Timer>();
        for (Timer timer : timers.values()) {
            if (!timer.expired(now)) active.add(timer);
        }
        return Collections.unmodifiableList(active);
    }

    public synchronized void remove(String name) {
        if (name != null) timers.remove(key(name));
    }

    /** Access to the expanded manual-management service. */
    public ChatEventTimersService getService() { return service; }

    private static String requiredName(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Timer name cannot be blank");
        }
        return value.trim();
    }

    private static String key(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }
}
