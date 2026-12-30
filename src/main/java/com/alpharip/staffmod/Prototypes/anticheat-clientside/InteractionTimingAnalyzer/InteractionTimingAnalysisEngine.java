package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Computes descriptive statistics without mutating or reordering source samples. */
public final class InteractionTimingAnalysisEngine {
    public InteractionTimingStatistics analyze(InteractionTimingSnapshot snapshot,
            InteractionTimingAnalysisSettings settings) {
        List<Long> original = snapshot.getSamples();
        List<Long> sorted = new ArrayList<Long>(original);
        Collections.sort(sorted);
        int count = original.size();
        long min = sorted.get(0).longValue();
        long max = sorted.get(count - 1).longValue();

        double sum = 0.0D;
        int zeros = 0;
        int positives = 0;
        int increasingOrEqual = 0;
        int decreasing = 0;
        double differenceSum = 0.0D;
        for (int i = 0; i < count; i++) {
            long value = original.get(i).longValue();
            sum += value;
            if (value == 0L) zeros++; else positives++;
            if (i > 0) {
                long previous = original.get(i - 1).longValue();
                if (value >= previous) increasingOrEqual++; else decreasing++;
                differenceSum += (double) value - (double) previous;
            }
        }
        double average = sum / count;
        double varianceSum = 0.0D;
        for (Long value : original) {
            double delta = (double) value.longValue() - average;
            varianceSum += delta * delta;
        }
        double stddev = Math.sqrt(varianceSum / count);
        double median = count % 2 == 0
                ? ((double) sorted.get(count / 2 - 1).longValue()
                    + (double) sorted.get(count / 2).longValue()) / 2.0D
                : sorted.get(count / 2).doubleValue();
        long p90 = percentileNearestRank(sorted, 90);
        long p95 = percentileNearestRank(sorted, 95);

        Map<Integer, Integer> histogram = buildHistogram(sorted,
                settings.getHistogramBuckets(), min, max);
        return new InteractionTimingStatistics(count, min, max, average, median,
                p90, p95, stddev, zeros, positives, increasingOrEqual, decreasing,
                count < 2 ? 0.0D : differenceSum / (count - 1),
                histogram, sorted);
    }

    private static long percentileNearestRank(List<Long> sorted, int percentile) {
        int index = (int) Math.ceil((percentile / 100.0D) * sorted.size()) - 1;
        if (index < 0) index = 0;
        if (index >= sorted.size()) index = sorted.size() - 1;
        return sorted.get(index).longValue();
    }

    private static Map<Integer, Integer> buildHistogram(List<Long> sorted,
            int bucketCount, long min, long max) {
        Map<Integer, Integer> buckets = new LinkedHashMap<Integer, Integer>();
        for (int i = 0; i < bucketCount; i++) buckets.put(i, 0);
        if (min == max) {
            buckets.put(0, sorted.size());
            return buckets;
        }
        double range = (double) max - (double) min;
        for (Long sample : sorted) {
            double normalized = ((double) sample.longValue() - (double) min) / range;
            int index = (int) (normalized * bucketCount);
            if (index >= bucketCount) index = bucketCount - 1;
            if (index < 0) index = 0;
            buckets.put(index, buckets.get(index) + 1);
        }
        return buckets;
    }
}
