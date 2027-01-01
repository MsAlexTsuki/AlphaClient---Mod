package com.alpharip.staffmod.Prototypes.CallWheel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe ordered registry with stable callout identifiers. */
public final class CalloutRegistry {
    private final Map<String, Callout> entries = new LinkedHashMap<String, Callout>();
    public synchronized boolean add(Callout callout) {
        if (callout == null || entries.containsKey(callout.getId())) return false;
        entries.put(callout.getId(), callout); return true;
    }
    public synchronized boolean replace(String id, Callout callout) {
        if (id == null || callout == null || !entries.containsKey(id) || !id.equals(callout.getId())) return false;
        entries.put(id, callout); return true;
    }
    public synchronized boolean remove(String id) { return entries.remove(id) != null; }
    public synchronized Callout get(String id) { return entries.get(id); }
    public synchronized Callout getAt(int index) {
        List<Callout> list = sorted(false);
        if (index < 0 || index >= list.size()) throw new IndexOutOfBoundsException("callout index: " + index);
        return list.get(index);
    }
    public synchronized List<Callout> list(boolean enabledOnly) { return Collections.unmodifiableList(sorted(enabledOnly)); }
    public synchronized int size() { return entries.size(); }
    private List<Callout> sorted(boolean enabledOnly) {
        List<Callout> list = new ArrayList<Callout>();
        for (Callout c : entries.values()) if (!enabledOnly || c.isEnabled()) list.add(c);
        Collections.sort(list, new Comparator<Callout>() {
            public int compare(Callout a, Callout b) {
                int order = Integer.compare(a.getOrder(), b.getOrder());
                return order != 0 ? order : a.getId().compareTo(b.getId());
            }
        });
        return list;
    }
}