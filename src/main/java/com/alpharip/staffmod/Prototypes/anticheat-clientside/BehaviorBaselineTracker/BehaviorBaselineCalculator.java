package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Calculates descriptive statistics; it does not classify behavior as legitimate or cheating. */
public final class BehaviorBaselineCalculator {
    public BehaviorBaselineStatistics calculate(List<Double> values) {
        if (values == null || values.isEmpty()) {
            return null;
        }

        List<Double> sorted = new ArrayList<Double>();
        double mean = 0.0D;
        double squaredDifferences = 0.0D;
        int count = 0;

        for (Double boxed : values) {
            if (boxed == null || !finite(boxed.doubleValue())) {
                continue;
            }

            double value = boxed.doubleValue();
            sorted.add(boxed);
            count++;
            double delta = value - mean;
            mean += delta / count;
            squaredDifferences += delta * (value - mean);
        }

        if (sorted.isEmpty()) {
            return null;
        }

        Collections.sort(sorted);
        int size = sorted.size();
        double median = size % 2 == 1
                ? sorted.get(size / 2).doubleValue()
                : (sorted.get(size / 2 - 1).doubleValue()
                + sorted.get(size / 2).doubleValue()) / 2.0D;
        double variance = squaredDifferences / size;

        return new BehaviorBaselineStatistics(
                size,
                sorted.get(0).doubleValue(),
                sorted.get(size - 1).doubleValue(),
                mean,
                median,
                Math.sqrt(Math.max(0.0D, variance)));
    }

    private boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
