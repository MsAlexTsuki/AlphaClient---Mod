package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Shared Euclidean distance calculations for sampling and path analysis. */
public final class BreadcrumbDistanceCalculator {
    public double distance(BreadcrumbPosition first, BreadcrumbPosition second) {
        require(first, second);
        double dx = second.getX() - first.getX();
        double dy = second.getY() - first.getY();
        double dz = second.getZ() - first.getZ();
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    public double horizontalDistance(BreadcrumbPosition first, BreadcrumbPosition second) {
        require(first, second);
        double dx = second.getX() - first.getX();
        double dz = second.getZ() - first.getZ();
        return Math.sqrt(dx * dx + dz * dz);
    }
    private void require(BreadcrumbPosition first, BreadcrumbPosition second) {
        if (first == null || second == null) throw new IllegalArgumentException("Both positions are required.");
    }
}
