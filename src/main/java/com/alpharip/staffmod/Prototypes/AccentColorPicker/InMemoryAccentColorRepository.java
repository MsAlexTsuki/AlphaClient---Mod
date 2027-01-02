package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemoryAccentColorRepository implements AccentColorRepository {
    private final Map<String, AccentColor> colors = new LinkedHashMap<String, AccentColor>();

    public synchronized AccentColor get(String id) { return colors.get(id); }
    public synchronized boolean put(AccentColor color) {
        if (color == null || color.getId() == null) { return false; }
        boolean added = !colors.containsKey(color.getId());
        colors.put(color.getId(), color);
        return added;
    }
    public synchronized boolean remove(String id) { return colors.remove(id) != null; }
    public synchronized List<AccentColor> getAll() {
        return Collections.unmodifiableList(new ArrayList<AccentColor>(colors.values()));
    }
    public synchronized int size() { return colors.size(); }
    public synchronized void clear() { colors.clear(); }
}