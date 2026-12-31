package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Calculates distribution and adjacent-sequence metrics without mutating the snapshot. */
public final class MovementBaselineAnalysisEngine {
    public MovementBaselineStatistics analyze(MovementBaselineSnapshot snapshot) {
        if (snapshot == null || snapshot.isEmpty()) { return null; }

        List<Double> values = snapshot.getObservations();
        double total = 0.0D;
        double minimum = Double.POSITIVE_INFINITY;
        double maximum = Double.NEGATIVE_INFINITY;
        int rising = 0;
        int falling = 0;
        int equal = 0;
        double absoluteChangeTotal = 0.0D;

        for (int i = 0; i < values.size(); i++) {
            double value = values.get(i).doubleValue();
            total += value;
            minimum = Math.min(minimum, value);
            maximum = Math.max(maximum, value);
            if (i > 0) {
                double previous = values.get(i - 1).doubleValue();
                if (value > previous) { rising++; }
                else if (value < previous) { falling++; }
                else { equal++; }
                absoluteChangeTotal += Math.abs(value - previous);
            }
        }

        double mean = total / values.size();
        double squaredDeviationTotal = 0.0D;
        for (Double boxed : values) {
            double difference = boxed.doubleValue() - mean;
            squaredDeviationTotal += difference * difference;
        }

        List<Double> sorted = new ArrayList<Double>(values);
        Collections.sort(sorted);
        int middle = sorted.size() / 2;
        double median = sorted.size() % 2 == 0
                ? sorted.get(middle - 1).doubleValue() / 2.0D + sorted.get(middle).doubleValue() / 2.0D
                : sorted.get(middle).doubleValue();
        double averageAbsoluteChange = values.size() < 2 ? 0.0D
                : absoluteChangeTotal / (values.size() - 1);

        return new MovementBaselineStatistics(values.size(), rising, falling, equal,
                minimum, maximum, mean, median,
                Math.sqrt(squaredDeviationTotal / values.size()), averageAbsoluteChange);
    }
}
