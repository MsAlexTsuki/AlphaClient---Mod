package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemorySurfaceRepository implements SurfaceRepository {
    private final int capacity;
    private final Map<String, SurfacePolygon> polygons = new LinkedHashMap<String, SurfacePolygon>();
    public InMemorySurfaceRepository(int capacity) { this.capacity = Math.max(1, capacity); }
    public synchronized boolean put(SurfacePolygon polygon) {
        if (!polygons.containsKey(polygon.getId()) && polygons.size() >= capacity) return false;
        polygons.put(polygon.getId(), polygon); return true;
    }
    public synchronized SurfacePolygon get(String id) { return polygons.get(id); }
    public synchronized List<SurfacePolygon> snapshot() {
        return new ArrayList<SurfacePolygon>(polygons.values());
    }
    public synchronized boolean remove(String id) { return polygons.remove(id) != null; }
    public synchronized void clear() { polygons.clear(); }
}
