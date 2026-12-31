package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

import java.util.List;

/** Computes descriptive statistics only; no detection threshold is applied. */
public final class FastBreakAnalyzerEngine {
    public FastBreakResult analyze(FastBreakSnapshot snapshot, FastBreakAnalysisSettings settings) {
        FastBreakValidation validation = new FastBreakValidator().validate(snapshot, settings);
        if (!validation.isValid()) return new FastBreakResult(validation, null);

        List<Long> durations = snapshot.getDurationsMillis();
        if (durations.isEmpty()) {
            return new FastBreakResult(validation,
                    new FastBreakStatistics(0, 0, -1L, -1L, Double.NaN, Double.NaN,
                            Double.NaN, Double.NaN));
        }

        FastBreakDistribution distribution = new FastBreakDistribution(durations);
        long shortest = distribution.getAt(0);
        long longest = distribution.getAt(distribution.size() - 1);
        int zeros = 0;
        double mean = 0.0D;
        for (int i = 0; i < durations.size(); i++) {
            long duration = durations.get(i).longValue();
            if (duration == 0L) zeros++;
            mean += ((double) duration - mean) / (i + 1);
        }

        double squaredDifferenceSum = 0.0D;
        for (Long value : durations) {
            double difference = value.longValue() - mean;
            squaredDifferenceSum += difference * difference;
        }
        double standardDeviation = Math.sqrt(squaredDifferenceSum / durations.size());

        FastBreakStatistics statistics = new FastBreakStatistics(
                durations.size(), zeros, shortest, longest, mean,
                distribution.getMedianMillis(), distribution.getNearestRankPercentile(0.95D),
                standardDeviation);
        return new FastBreakResult(validation, statistics);
    }
}
