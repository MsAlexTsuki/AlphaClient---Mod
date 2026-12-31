package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SurfaceEventHistory {
    private final int capacity;
    private final List<SurfaceEvent> events = new ArrayList<SurfaceEvent>();
    public SurfaceEventHistory(int capacity) { this.capacity = Math.max(1, capacity); }
    public synchronized void add(SurfaceEvent event) {
        if (events.size() == capacity) events.remove(0);
        events.add(event);
    }
    public synchronized List<SurfaceEvent> snapshot() {
        return Collections.unmodifiableList(new ArrayList<SurfaceEvent>(events));
    }
    public synchronized void clear() { events.clear(); }
}
