package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.List;

/** Shoelace area, edge perimeter, bounds and polygon centroid calculations. */
public final class SurfaceGeometry {
    public SurfaceMeasurement measure(SurfacePolygon polygon) {
        List<SurfacePoint> p = polygon.getPoints();
        double twiceArea = 0.0, perimeter = 0.0, cx = 0.0, cy = 0.0;
        double minX = Double.POSITIVE_INFINITY, minY = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY, maxY = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < p.size(); i++) {
            SurfacePoint a = p.get(i), b = p.get((i + 1) % p.size());
            double cross = a.getX() * b.getY() - b.getX() * a.getY();
            twiceArea += cross; cx += (a.getX() + b.getX()) * cross;
            cy += (a.getY() + b.getY()) * cross;
            perimeter += Math.hypot(b.getX() - a.getX(), b.getY() - a.getY());
            minX = Math.min(minX, a.getX()); minY = Math.min(minY, a.getY());
            maxX = Math.max(maxX, a.getX()); maxY = Math.max(maxY, a.getY());
        }
        double signedArea = twiceArea / 2.0;
        SurfacePoint centroid;
        if (Math.abs(twiceArea) < 1.0E-12) {
            double sx = 0.0, sy = 0.0;
            for (SurfacePoint point : p) { sx += point.getX(); sy += point.getY(); }
            centroid = new SurfacePoint(sx / p.size(), sy / p.size());
        } else {
            centroid = new SurfacePoint(cx / (3.0 * twiceArea), cy / (3.0 * twiceArea));
        }
        return new SurfaceMeasurement(polygon.getId(), Math.abs(signedArea), perimeter,
                minX, minY, maxX, maxY, centroid);
    }
}
