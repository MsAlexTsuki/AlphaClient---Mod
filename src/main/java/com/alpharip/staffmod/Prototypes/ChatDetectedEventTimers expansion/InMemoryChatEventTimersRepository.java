package com.alpharip.staffmod.chateventtimersexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Synchronized insertion-ordered timer repository; data is process-local only. */
public final class InMemoryChatEventTimersRepository implements ChatEventTimersRepository {
    private final Map<String, ChatEventTimersTimer> timers =
            new LinkedHashMap<String, ChatEventTimersTimer>();

    public synchronized void put(ChatEventTimersTimer timer) {
        if (timer == null) throw new IllegalArgumentException("timer cannot be null");
        timers.put(key(timer.getName()), timer);
    }

    public synchronized ChatEventTimersTimer get(String name) {
        return name == null ? null : timers.get(key(name));
    }

    public synchronized boolean remove(String name) {
        return name != null && timers.remove(key(name)) != null;
    }

    public synchronized List<ChatEventTimersTimer> snapshot() {
        return Collections.unmodifiableList(
                new ArrayList<ChatEventTimersTimer>(timers.values()));
    }

    private static String key(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }
}
