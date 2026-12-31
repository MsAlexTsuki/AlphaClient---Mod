package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded FIFO sample buffer; oldest samples are evicted at capacity. */
public final class BreadcrumbPointBuffer {
    private final int capacity;
    private final List<BreadcrumbPoint> points = new ArrayList<BreadcrumbPoint>();
    private int nextSequence;
    public BreadcrumbPointBuffer(int capacity) {
        if (capacity < 2) throw new IllegalArgumentException("capacity must be at least 2.");
        this.capacity = capacity;
    }
    public synchronized BreadcrumbPoint append(BreadcrumbPosition position, long timestamp) {
        BreadcrumbPoint point = new BreadcrumbPoint(nextSequence++, position, timestamp);
        if (points.size() == capacity) points.remove(0);
        points.add(point);
        return point;
    }
    public synchronized List<BreadcrumbPoint> snapshot() {
        return Collections.unmodifiableList(new ArrayList<BreadcrumbPoint>(points));
    }
    public synchronized int size() { return points.size(); }
    public int getCapacity() { return capacity; }
    public synchronized void clear() { points.clear(); nextSequence = 0; }
}
