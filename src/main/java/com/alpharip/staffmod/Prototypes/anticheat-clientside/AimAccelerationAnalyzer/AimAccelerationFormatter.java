package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.Locale;
public final class AimAccelerationFormatter {
    private AimAccelerationFormatter() { }
    public static String format(AimAccelerationAnalysisResult result) {
        if (result == null) { return "No analysis available"; }
        AimAccelerationStatistics s = result.getStatistics();
        return String.format(Locale.ROOT, "count=%d mean=%.5f min=%.5f max=%.5f stddev=%.5f trend=%s",
                s.getCount(), s.getMean(), s.getMinimum(), s.getMaximum(), s.getStandardDeviation(), result.getTrend());
    }
}
