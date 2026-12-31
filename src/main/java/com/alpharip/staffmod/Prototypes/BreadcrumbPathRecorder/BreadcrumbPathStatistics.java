package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.List;

/** Derived distance and duration metrics for a recorded path. */
public final class BreadcrumbPathStatistics {
    private final int pointCount;
    private final double totalDistance, horizontalDistance, maximumSegmentDistance;
    private final long durationMillis;
    private BreadcrumbPathStatistics(int count, double total, double horizontal, double maximum, long duration) {
        pointCount = count; totalDistance = total; horizontalDistance = horizontal;
        maximumSegmentDistance = maximum; durationMillis = duration;
    }
    public static BreadcrumbPathStatistics calculate(BreadcrumbPath path, BreadcrumbDistanceCalculator calculator) {
        if (path == null || calculator == null) throw new IllegalArgumentException("Path and calculator are required.");
        List<BreadcrumbPoint> points = path.getPoints();
        double total = 0.0D, horizontal = 0.0D, maximum = 0.0D;
        for (int i = 1; i < points.size(); i++) {
            BreadcrumbPosition a = points.get(i - 1).getPosition();
            BreadcrumbPosition b = points.get(i).getPosition();
            double segment = calculator.distance(a, b);
            total += segment; horizontal += calculator.horizontalDistance(a, b);
            maximum = Math.max(maximum, segment);
        }
        return new BreadcrumbPathStatistics(points.size(), total, horizontal, maximum,
                Math.max(0L, path.getEndedAtMillis() - path.getStartedAtMillis()));
    }
    public int getPointCount() { return pointCount; }
    public double getTotalDistance() { return totalDistance; }
    public double getHorizontalDistance() { return horizontalDistance; }
    public double getMaximumSegmentDistance() { return maximumSegmentDistance; }
    public long getDurationMillis() { return durationMillis; }
}
