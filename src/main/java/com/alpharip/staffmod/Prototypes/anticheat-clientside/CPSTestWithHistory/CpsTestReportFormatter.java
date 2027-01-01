package com.alpharip.staffmod.cpstestwithhistory;

import java.util.List;
import java.util.Locale;

/** Formats completed tests and aggregate history as readable plain text. */
public final class CpsTestReportFormatter {
    public String format(CpsTestResult result) {
        if (result == null) {
            return "No completed CPS test is available.";
        }
        return String.format(Locale.ROOT,
            "CPS Test%nClicks: %d%nDuration: %d ms%nResult: %.2f CPS",
            result.getClicks(), result.getDurationMillis(), result.getCps());
    }

    public String formatHistory(List<CpsTestResult> results) {
        CpsTestStatistics stats = new CpsTestStatisticsCalculator().calculate(results);
        return String.format(Locale.ROOT,
            "CPS Test History%nTests: %d%nTotal clicks: %d%nAverage: %.2f CPS%nBest: %.2f CPS%nLowest: %.2f CPS",
            stats.getTestCount(), stats.getTotalClicks(), stats.getAverageCps(),
            stats.getBestCps(), stats.getLowestCps());
    }
}
