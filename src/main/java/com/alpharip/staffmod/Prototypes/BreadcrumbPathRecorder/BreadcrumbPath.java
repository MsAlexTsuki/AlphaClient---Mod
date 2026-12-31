package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable completed path. */
public final class BreadcrumbPath {
    private final String id, name;
    private final BreadcrumbWorldContext world;
    private final long startedAtMillis, endedAtMillis;
    private final List<BreadcrumbPoint> points;
    public BreadcrumbPath(String id, String name, BreadcrumbWorldContext world, long started,
            long ended, List<BreadcrumbPoint> points) {
        if (blank(id) || blank(name) || world == null) throw new IllegalArgumentException("Path metadata is required.");
        this.id = id; this.name = name; this.world = world; this.startedAtMillis = started;
        this.endedAtMillis = Math.max(started, ended);
        this.points = Collections.unmodifiableList(new ArrayList<BreadcrumbPoint>(
                points == null ? Collections.<BreadcrumbPoint>emptyList() : points));
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public BreadcrumbWorldContext getWorld() { return world; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public long getEndedAtMillis() { return endedAtMillis; }
    public List<BreadcrumbPoint> getPoints() { return points; }
    private static boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
