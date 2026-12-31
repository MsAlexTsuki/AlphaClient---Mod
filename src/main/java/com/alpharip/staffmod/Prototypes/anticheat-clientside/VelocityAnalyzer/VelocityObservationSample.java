package com.alpharip.staffmod.staffops.ideas;

/** Indexed immutable view of one supplied 3D velocity observation. */
public final class VelocityObservationSample {
    private final int index;
    private final long timestampMillis;
    private final double x;
    private final double y;
    private final double z;
    private final double magnitude;

    public VelocityObservationSample(int index, VelocityAnalyzer.Observation observation) {
        this.index = index;
        this.timestampMillis = observation.getTimestampMillis();
        this.x = observation.getX();
        this.y = observation.getY();
        this.z = observation.getZ();
        this.magnitude = observation.magnitude();
    }
    public int getIndex() { return index; }
    public long getTimestampMillis() { return timestampMillis; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public double getMagnitude() { return magnitude; }
}
