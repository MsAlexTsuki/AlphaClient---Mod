package com.alpharip.staffmod.staffops.ideas;

/** One accepted scalar observation with its original insertion index. */
public final class TeleportMovementSample {
    private final int index;
    private final double value;

    public TeleportMovementSample(int index, double value) {
        this.index = index;
        this.value = value;
    }

    public int getIndex() {
        return index;
    }

    public double getValue() {
        return value;
    }
}
