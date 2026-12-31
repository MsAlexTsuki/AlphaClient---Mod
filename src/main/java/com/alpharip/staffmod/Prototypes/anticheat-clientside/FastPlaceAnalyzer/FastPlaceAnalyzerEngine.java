package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

import java.util.ArrayList;
import java.util.List;

/** Calculates descriptive statistics from adjacent timestamps; applies no detection policy. */
public final class FastPlaceAnalyzerEngine {
    public FastPlaceResult analyze(FastPlaceSnapshot snapshot, FastPlaceAnalysisSettings settings) {
        FastPlaceValidation validation = new FastPlaceValidator().validate(snapshot, settings);
        if (!validation.isValid()) return new FastPlaceResult(validation, null);

        List<Long> timestamps = snapshot.getTimestampsMillis();
        List<Long> intervals = new ArrayList<Long>();
        for (int i = 1; i < timestamps.size(); i++) {
            // Deliberately uses Java long subtraction, matching the source's last-interval semantics.
            intervals.add(Long.valueOf(timestamps.get(i).longValue()
                    - timestamps.get(i - 1).longValue()));
        }

        if (intervals.isEmpty()) {
            return new FastPlaceResult(validation, new FastPlaceStatistics(
                    timestamps.size(), 0, 0, 0, -1L, -1L,
                    Double.NaN, Double.NaN, Double.NaN, Double.NaN));
        }

        int negative = 0;
        int zero = 0;
        double mean = 0.0D;
        for (int i = 0; i < intervals.size(); i++) {
            long interval = intervals.get(i).longValue();
            if (interval < 0L) negative++;
            if (interval == 0L) zero++;
            mean += ((double) interval - mean) / (i + 1);
        }

        double squaredDifferenceSum = 0.0D;
        for (Long interval : intervals) {
            double difference = interval.longValue() - mean;
            squaredDifferenceSum += difference * difference;
        }

        FastPlaceIntervalDistribution distribution = new FastPlaceIntervalDistribution(intervals);
        FastPlaceStatistics statistics = new FastPlaceStatistics(
                timestamps.size(), intervals.size(), negative, zero,
                distribution.getAt(0), distribution.getAt(distribution.size() - 1),
                mean, distribution.getMedianMillis(),
                distribution.getNearestRankPercentile(0.95D),
                Math.sqrt(squaredDifferenceSum / intervals.size()));
        return new FastPlaceResult(validation, statistics);
    }
}
