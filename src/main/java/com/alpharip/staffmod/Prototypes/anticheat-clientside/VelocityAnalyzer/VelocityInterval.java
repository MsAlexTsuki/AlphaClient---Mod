package com.alpharip.staffmod.staffops.ideas;

/** Describes the change between two adjacent supplied velocity vectors. */
public final class VelocityInterval {
    private final int fromIndex;
    private final int toIndex;
    private final long elapsedMillis;
    private final double deltaX;
    private final double deltaY;
    private final double deltaZ;
    private final double magnitudeChange;
    private final double vectorChangeMagnitude;

    public VelocityInterval(VelocityObservationSample from, VelocityObservationSample to) {
        this.fromIndex = from.getIndex();
        this.toIndex = to.getIndex();
        this.elapsedMillis = to.getTimestampMillis() - from.getTimestampMillis();
        this.deltaX = to.getX() - from.getX();
        this.deltaY = to.getY() - from.getY();
        this.deltaZ = to.getZ() - from.getZ();
        this.magnitudeChange = to.getMagnitude() - from.getMagnitude();
        this.vectorChangeMagnitude = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
    }
    public int getFromIndex() { return fromIndex; }
    public int getToIndex() { return toIndex; }
    public long getElapsedMillis() { return elapsedMillis; }
    public double getDeltaX() { return deltaX; }
    public double getDeltaY() { return deltaY; }
    public double getDeltaZ() { return deltaZ; }
    public double getMagnitudeChange() { return magnitudeChange; }
    public double getVectorChangeMagnitude() { return vectorChangeMagnitude; }
}
