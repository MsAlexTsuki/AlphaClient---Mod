package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized process-local store; data does not survive restart. */
public final class InMemoryBreadcrumbPathStore implements BreadcrumbPathStore {
    private final Map<String, BreadcrumbPath> paths = new LinkedHashMap<String, BreadcrumbPath>();
    public synchronized void save(BreadcrumbPath path) {
        if (path == null) throw new IllegalArgumentException("path is required.");
        paths.put(path.getId(), path);
    }
    public synchronized BreadcrumbPath find(String id) { return paths.get(id); }
    public synchronized List<BreadcrumbPath> getAll() {
        return Collections.unmodifiableList(new ArrayList<BreadcrumbPath>(paths.values()));
    }
    public synchronized boolean delete(String id) { return paths.remove(id) != null; }
    public synchronized void clear() { paths.clear(); }
}
