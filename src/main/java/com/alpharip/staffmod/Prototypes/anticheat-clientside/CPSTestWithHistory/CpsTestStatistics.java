package com.alpharip.staffmod.cpstestwithhistory;

/** Descriptive statistics calculated from an immutable result collection. */
public final class CpsTestStatistics {
    private final int testCount;
    private final int totalClicks;
    private final double averageCps;
    private final double bestCps;
    private final double lowestCps;

    public CpsTestStatistics(int testCount, int totalClicks, double averageCps,
                             double bestCps, double lowestCps) {
        this.testCount = testCount;
        this.totalClicks = totalClicks;
        this.averageCps = averageCps;
        this.bestCps = bestCps;
        this.lowestCps = lowestCps;
    }

    public int getTestCount() {
        return testCount;
    }

    public int getTotalClicks() {
        return totalClicks;
    }

    public double getAverageCps() {
        return averageCps;
    }

    public double getBestCps() {
        return bestCps;
    }

    public double getLowestCps() {
        return lowestCps;
    }
}
