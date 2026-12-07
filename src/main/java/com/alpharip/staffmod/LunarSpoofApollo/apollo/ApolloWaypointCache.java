// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.lunarclient.apollo.waypoint.v1.DisplayWaypointMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Session-only storage for server-provided Apollo waypoints.
 * These records are deliberately kept separate from AlphaClient's local waypoint store.
 */
public final class ApolloWaypointCache {
    private static final ConcurrentHashMap<String, Entry> WAYPOINTS =
            new ConcurrentHashMap<String, Entry>();

    private ApolloWaypointCache() {
    }

    public static void put(DisplayWaypointMessage message) {
        if (message == null || message.getName().trim().isEmpty() || !message.hasLocation()) {
            return;
        }
        WAYPOINTS.put(message.getName(), new Entry(message, message.getHidden()));
    }

    public static void remove(String name) {
        if (name != null && !name.isEmpty()) {
            WAYPOINTS.remove(name);
        }
    }

    public static void show(String name) {
        Entry entry = name == null ? null : WAYPOINTS.get(name);
        if (entry != null) {
            entry.hidden = false;
        }
    }

    public static void hide(String name) {
        Entry entry = name == null ? null : WAYPOINTS.get(name);
        if (entry != null) {
            entry.hidden = true;
        }
    }

    public static List<Entry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<Entry>(WAYPOINTS.values()));
    }

    public static void clear() {
        WAYPOINTS.clear();
    }

    public static final class Entry {
        private final DisplayWaypointMessage message;
        private volatile boolean hidden;

        private Entry(DisplayWaypointMessage message, boolean hidden) {
            this.message = message;
            this.hidden = hidden;
        }

        public DisplayWaypointMessage getMessage() {
            return message;
        }

        public boolean isHidden() {
            return hidden;
        }
    }
}
