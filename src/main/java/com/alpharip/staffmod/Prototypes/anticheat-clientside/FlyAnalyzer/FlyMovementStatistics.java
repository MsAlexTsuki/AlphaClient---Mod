package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

/** Descriptive counts and vertical-delta statistics; contains no detection verdict. */
public final class FlyMovementStatistics {
    private final int observationCount;
    private final int groundedCount;
    private final int airborneCount;
    private final int finiteDeltaCount;
    private final int nonFiniteDeltaCount;
    private final double minimumVerticalDelta;
    private final double maximumVerticalDelta;
    private final double meanVerticalDelta;
    private final int descendingTimestampPairCount;

    public FlyMovementStatistics(int observationCount, int groundedCount, int airborneCount,
            int finiteDeltaCount, int nonFiniteDeltaCount, double minimumVerticalDelta,
            double maximumVerticalDelta, double meanVerticalDelta,
            int descendingTimestampPairCount) {
        this.observationCount = observationCount;
        this.groundedCount = groundedCount;
        this.airborneCount = airborneCount;
        this.finiteDeltaCount = finiteDeltaCount;
        this.nonFiniteDeltaCount = nonFiniteDeltaCount;
        this.minimumVerticalDelta = minimumVerticalDelta;
        this.maximumVerticalDelta = maximumVerticalDelta;
        this.meanVerticalDelta = meanVerticalDelta;
        this.descendingTimestampPairCount = descendingTimestampPairCount;
    }
    public int getObservationCount() { return observationCount; }
    public int getGroundedCount() { return groundedCount; }
    public int getAirborneCount() { return airborneCount; }
    public int getFiniteDeltaCount() { return finiteDeltaCount; }
    public int getNonFiniteDeltaCount() { return nonFiniteDeltaCount; }
    public double getMinimumVerticalDelta() { return minimumVerticalDelta; }
    public double getMaximumVerticalDelta() { return maximumVerticalDelta; }
    public double getMeanVerticalDelta() { return meanVerticalDelta; }
    public int getDescendingTimestampPairCount() { return descendingTimestampPairCount; }
    public boolean hasFiniteDeltaStatistics() { return finiteDeltaCount > 0; }
}
