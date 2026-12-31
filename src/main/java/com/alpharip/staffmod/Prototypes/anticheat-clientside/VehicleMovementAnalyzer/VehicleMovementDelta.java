package com.alpharip.staffmod.staffops.ideas;

/** Raw arithmetic difference between adjacent scalar observations. */
public final class VehicleMovementDelta {
    private final int fromIndex;
    private final int toIndex;
    private final double fromValue;
    private final double toValue;
    private final double difference;

    public VehicleMovementDelta(int fromIndex, int toIndex,
                                double fromValue, double toValue) {
        this.fromIndex = fromIndex;
        this.toIndex = toIndex;
        this.fromValue = fromValue;
        this.toValue = toValue;
        this.difference = toValue - fromValue;
    }

    public int getFromIndex() { return fromIndex; }
    public int getToIndex() { return toIndex; }
    public double getFromValue() { return fromValue; }
    public double getToValue() { return toValue; }
    public double getDifference() { return difference; }
}
