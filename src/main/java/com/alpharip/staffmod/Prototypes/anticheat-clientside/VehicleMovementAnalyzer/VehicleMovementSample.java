package com.alpharip.staffmod.staffops.ideas;

/** One scalar observation retaining its original insertion index. */
public final class VehicleMovementSample {
    private final int index;
    private final double value;

    public VehicleMovementSample(int index, double value) {
        this.index = index;
        this.value = value;
    }

    public int getIndex() { return index; }
    public double getValue() { return value; }
}
