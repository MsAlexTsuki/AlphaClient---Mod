package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.List;

/** Ramer-Douglas-Peucker simplification; returns new points and preserves saved data. */
public final class BreadcrumbPathSimplifier {
    public List<BreadcrumbPoint> simplify(List<BreadcrumbPoint> points, double tolerance) {
        if (points == null || Double.isNaN(tolerance) || Double.isInfinite(tolerance) || tolerance < 0.0D)
            throw new IllegalArgumentException("A point list and finite non-negative tolerance are required.");
        if (points.size() <= 2 || tolerance == 0.0D) return new ArrayList<BreadcrumbPoint>(points);
        boolean[] keep = new boolean[points.size()];
        keep[0] = true; keep[points.size() - 1] = true;
        simplifyRange(points, 0, points.size() - 1, tolerance * tolerance, keep);
        List<BreadcrumbPoint> result = new ArrayList<BreadcrumbPoint>();
        for (int i = 0; i < points.size(); i++) if (keep[i]) result.add(points.get(i));
        return result;
    }
    private void simplifyRange(List<BreadcrumbPoint> points, int first, int last, double limit, boolean[] keep) {
        double maximum = limit; int selected = -1;
        BreadcrumbPosition start = points.get(first).getPosition();
        BreadcrumbPosition end = points.get(last).getPosition();
        for (int i = first + 1; i < last; i++) {
            double distance = squaredDistance(points.get(i).getPosition(), start, end);
            if (distance > maximum) { maximum = distance; selected = i; }
        }
        if (selected >= 0) {
            keep[selected] = true;
            simplifyRange(points, first, selected, limit, keep);
            simplifyRange(points, selected, last, limit, keep);
        }
    }
    private double squaredDistance(BreadcrumbPosition point, BreadcrumbPosition start, BreadcrumbPosition end) {
        double dx = end.getX() - start.getX(), dy = end.getY() - start.getY(), dz = end.getZ() - start.getZ();
        double length = dx * dx + dy * dy + dz * dz;
        if (length == 0.0D) return squared(point, start);
        double t = ((point.getX() - start.getX()) * dx + (point.getY() - start.getY()) * dy
                + (point.getZ() - start.getZ()) * dz) / length;
        t = Math.max(0.0D, Math.min(1.0D, t));
        BreadcrumbPosition projection = new BreadcrumbPosition(start.getX() + t * dx,
                start.getY() + t * dy, start.getZ() + t * dz);
        return squared(point, projection);
    }
    private double squared(BreadcrumbPosition a, BreadcrumbPosition b) {
        double dx = a.getX() - b.getX(), dy = a.getY() - b.getY(), dz = a.getZ() - b.getZ();
        return dx * dx + dy * dy + dz * dz;
    }
}
