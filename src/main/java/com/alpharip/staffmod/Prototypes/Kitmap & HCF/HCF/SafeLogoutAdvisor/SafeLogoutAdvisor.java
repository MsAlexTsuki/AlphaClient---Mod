package com.alpharip.staffmod.SafeLogoutAdvisor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Compatibility facade preserving the original idea file's record-management API. */
public final class SafeLogoutAdvisor {
    public static final String NAME = "Safe Logout Advisor";
    public static final String CATEGORY = "Hardcore Factions";
    public static final String STATUS = "ENHANCEMENT";
    public static final String PURPOSE = "Warn before disconnecting while combat-tagged or near enemies.";
    public static final String WORKFLOW = "Intercepts the disconnect button with a short confirmation listing the risk.";
    public static final String REQUIRED_ACCESS = "All users.";
    public static final String DEPENDENCIES = "Client-side only (server tag duration configurable).";
    public static final String TECHNICAL_DIRECTION = "GUI hook on the disconnect action.";
    public static final boolean REQUIRES_SUPABASE = false, REQUIRES_SERVER_SUPPORT = false;

    public static final class Item {
        private final String id;
        private String title, status = "open";
        private long updatedAt = System.currentTimeMillis();
        private final Map<String, String> fields = new LinkedHashMap<String, String>();
        private Item(String id, String title) { this.id = id; this.title = title; }
        public String getId() { return id; }
        public String getTitle() { return title; }
        public String getStatus() { return status; }
        public long getUpdatedAt() { return updatedAt; }
        public Map<String, String> getFields() {
            return Collections.unmodifiableMap(new LinkedHashMap<String, String>(fields));
        }
    }
    private final Map<String, Item> items = new LinkedHashMap<String, Item>();
    private boolean enabled = true;

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean enabled) { this.enabled = enabled; }
    public synchronized Item add(String id, String title) {
        String key = text(id, "id"), value = text(title, "title");
        if (items.containsKey(key)) throw new IllegalArgumentException("Duplicate id: " + key);
        Item item = new Item(key, value); items.put(key, item); return item;
    }
    public synchronized boolean rename(String id, String title) {
        Item item = items.get(text(id, "id")); if (item == null) return false;
        item.title = text(title, "title"); item.updatedAt = System.currentTimeMillis(); return true;
    }
    public synchronized boolean setStatus(String id, String status) {
        Item item = items.get(text(id, "id")); if (item == null) return false;
        item.status = text(status, "status"); item.updatedAt = System.currentTimeMillis(); return true;
    }
    public synchronized boolean setField(String id, String key, String value) {
        Item item = items.get(text(id, "id")); if (item == null) return false;
        item.fields.put(text(key, "key"), value == null ? "" : value);
        item.updatedAt = System.currentTimeMillis(); return true;
    }
    public synchronized Item get(String id) { return items.get(text(id, "id")); }
    public synchronized List<Item> getAll() {
        return Collections.unmodifiableList(new ArrayList<Item>(items.values()));
    }
    public synchronized boolean remove(String id) { return items.remove(text(id, "id")) != null; }
    public synchronized int size() { return items.size(); }
    private static String text(String value, String name) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(name + " must not be blank.");
        return value.trim();
    }
}
