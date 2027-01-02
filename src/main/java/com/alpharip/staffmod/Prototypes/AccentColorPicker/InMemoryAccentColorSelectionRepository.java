package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class InMemoryAccentColorSelectionRepository
        implements AccentColorSelectionRepository {
    private String selectedId;
    private final List<String> recent = new ArrayList<String>();
    private final Set<String> favorites = new LinkedHashSet<String>();

    public synchronized String getSelectedId() { return selectedId; }
    public synchronized void setSelectedId(String id) { selectedId = id; }
    public synchronized void addRecent(String id, int capacity) {
        if (id == null || capacity <= 0) { return; }
        recent.remove(id);
        recent.add(0, id);
        while (recent.size() > capacity) { recent.remove(recent.size() - 1); }
    }
    public synchronized List<String> getRecentIds() {
        return Collections.unmodifiableList(new ArrayList<String>(recent));
    }
    public synchronized void setFavorite(String id, boolean favorite) {
        if (id == null) { return; }
        if (favorite) { favorites.add(id); } else { favorites.remove(id); }
    }
    public synchronized boolean isFavorite(String id) { return favorites.contains(id); }
    public synchronized List<String> getFavoriteIds() {
        return Collections.unmodifiableList(new ArrayList<String>(favorites));
    }
}