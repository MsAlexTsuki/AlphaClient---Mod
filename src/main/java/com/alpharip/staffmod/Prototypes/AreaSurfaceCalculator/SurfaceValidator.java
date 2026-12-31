package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.List;

public final class SurfaceValidator {
    public String validate(SurfacePolygon polygon, int maxVertices) {
        if (polygon == null) return "Polygon is required.";
        if (polygon.getId() == null || polygon.getId().trim().isEmpty()) return "Polygon ID is required.";
        List<SurfacePoint> points = polygon.getPoints();
        if (points == null || points.size() < 3) return "At least three vertices are required.";
        if (points.size() > maxVertices) return "Polygon exceeds the vertex limit.";
        for (SurfacePoint point : points) {
            if (point == null || !finite(point.getX()) || !finite(point.getY()))
                return "Vertices must contain finite coordinates.";
        }
        return null;
    }
    private boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
