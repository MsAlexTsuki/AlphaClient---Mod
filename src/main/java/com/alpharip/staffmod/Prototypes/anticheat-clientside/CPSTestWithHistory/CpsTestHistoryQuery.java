package com.alpharip.staffmod.cpstestwithhistory;

/** Optional CPS bounds and result-count limit for history filtering. */
public final class CpsTestHistoryQuery {
    private final double minimumCps;
    private final double maximumCps;
    private final int limit;

    public CpsTestHistoryQuery(double minimumCps, double maximumCps, int limit) {
        if (Double.isNaN(minimumCps) || Double.isNaN(maximumCps)
                || minimumCps < 0.0D || maximumCps < minimumCps || limit < 0) {
            throw new IllegalArgumentException("Invalid history query.");
        }
        this.minimumCps = minimumCps;
        this.maximumCps = maximumCps;
        this.limit = limit;
    }

    public static CpsTestHistoryQuery all() {
        return new CpsTestHistoryQuery(0.0D, Double.MAX_VALUE, Integer.MAX_VALUE);
    }

    public double getMinimumCps() {
        return minimumCps;
    }

    public double getMaximumCps() {
        return maximumCps;
    }

    public int getLimit() {
        return limit;
    }
}
