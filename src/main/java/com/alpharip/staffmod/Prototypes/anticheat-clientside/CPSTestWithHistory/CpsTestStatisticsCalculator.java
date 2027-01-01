package com.alpharip.staffmod.cpstestwithhistory;

import java.util.List;

/** Calculates average, best and lowest CPS from completed test results. */
public final class CpsTestStatisticsCalculator {
    public CpsTestStatistics calculate(List<CpsTestResult> results) {
        if (results == null || results.isEmpty()) {
            return new CpsTestStatistics(0, 0, 0.0D, 0.0D, 0.0D);
        }
        int clicks = 0;
        double totalCps = 0.0D;
        double best = Double.NEGATIVE_INFINITY;
        double lowest = Double.POSITIVE_INFINITY;
        for (CpsTestResult result : results) {
            if (result == null) {
                continue;
            }
            clicks += result.getClicks();
            totalCps += result.getCps();
            best = Math.max(best, result.getCps());
            lowest = Math.min(lowest, result.getCps());
        }
        int count = results.size();
        if (best == Double.NEGATIVE_INFINITY) {
            best = 0.0D;
            lowest = 0.0D;
        }
        return new CpsTestStatistics(count, clicks, totalCps / count, best, lowest);
    }
}
