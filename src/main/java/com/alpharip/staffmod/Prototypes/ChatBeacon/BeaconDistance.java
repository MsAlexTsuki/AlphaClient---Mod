package com.alpharip.staffmod.chatbeacon;

/** Immutable horizontal and spatial distance values. */
public final class BeaconDistance {
    private final double horizontal;
    private final double spatial;
    private final boolean includesVerticalAxis;

    public BeaconDistance(double horizontal, double spatial,
                          boolean includesVerticalAxis) {
        if (horizontal < 0.0 || spatial < 0.0
                || Double.isNaN(horizontal) || Double.isNaN(spatial)
                || Double.isInfinite(horizontal) || Double.isInfinite(spatial)) {
            throw new IllegalArgumentException("Distances must be finite and non-negative.");
        }
        this.horizontal = horizontal;
        this.spatial = spatial;
        this.includesVerticalAxis = includesVerticalAxis;
    }

    public double getHorizontal() { return horizontal; }
    public double getSpatial() { return spatial; }
    public boolean includesVerticalAxis() { return includesVerticalAxis; }
}
