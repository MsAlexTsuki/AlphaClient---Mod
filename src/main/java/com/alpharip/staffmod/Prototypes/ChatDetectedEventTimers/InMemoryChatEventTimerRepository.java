package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Synchronized timer storage with case-insensitive names. */
public final class InMemoryChatEventTimerRepository implements ChatEventTimerRepository {
    private final Map<String, ChatEventTimer> timers =
            new LinkedHashMap<String, ChatEventTimer>();

    public synchronized void put(ChatEventTimer timer) {
        if (timer == null) throw new IllegalArgumentException("timer cannot be null");
        timers.put(key(timer.getName()), timer);
    }

    public synchronized ChatEventTimer get(String name) {
        return name == null ? null : timers.get(key(name));
    }

    public synchronized boolean contains(String name) {
        return name != null && timers.containsKey(key(name));
    }

    public synchronized boolean remove(String name) {
        return name != null && timers.remove(key(name)) != null;
    }

    public synchronized List<ChatEventTimer> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatEventTimer>(timers.values()));
    }

    private static String key(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }
}
