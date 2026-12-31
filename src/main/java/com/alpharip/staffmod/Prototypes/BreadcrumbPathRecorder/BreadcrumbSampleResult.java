package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Immutable result of one sampling attempt. */
public final class BreadcrumbSampleResult {
    private final BreadcrumbSampleDecision decision;
    private final int pointCount;
    private final double distanceFromPrevious;
    public BreadcrumbSampleResult(BreadcrumbSampleDecision decision, int pointCount, double distance) {
        if (decision == null) throw new IllegalArgumentException("decision is required.");
        this.decision = decision; this.pointCount = pointCount; this.distanceFromPrevious = distance;
    }
    public BreadcrumbSampleDecision getDecision() { return decision; }
    public int getPointCount() { return pointCount; }
    public double getDistanceFromPrevious() { return distanceFromPrevious; }
    public boolean wasAccepted() { return decision == BreadcrumbSampleDecision.ACCEPTED; }
}
