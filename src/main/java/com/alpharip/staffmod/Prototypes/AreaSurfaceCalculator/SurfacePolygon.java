package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Ordered polygon vertices; the first vertex is not repeated automatically. */
public final class SurfacePolygon {
    private final String id;
    private final List<SurfacePoint> points;

    public SurfacePolygon(String id, List<SurfacePoint> points) {
        this.id = id;
        this.points = Collections.unmodifiableList(new ArrayList<SurfacePoint>(points));
    }
    public String getId() { return id; }
    public List<SurfacePoint> getPoints() { return points; }
}
