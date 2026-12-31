package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Calculates descriptive sample statistics; it does not classify movement as legitimate or cheating. */
public final class GroundMovementAnalysisEngine {
    public GroundMovementAnalysisResult analyze(GroundMovementSnapshot snapshot,
            GroundMovementAnalysisSettings settings) {
        GroundMovementValidation validation =
                new GroundMovementValidator().validate(snapshot, settings);
        if (!validation.isValid()) return new GroundMovementAnalysisResult(validation, null);

        List<Double> values = snapshot.getObservations();
        if (values.isEmpty()) {
            return new GroundMovementAnalysisResult(validation,
                    new GroundMovementStatistics(0, 0, 0, 0, Double.NaN, Double.NaN,
                            0.0D, Double.NaN));
        }

        int negative = 0;
        int zero = 0;
        int positive = 0;
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        double total = 0.0D;
        List<Double> sorted = new ArrayList<Double>(values);
        for (Double value : values) {
            if (value < 0.0D) negative++;
            else if (value == 0.0D) zero++;
            else positive++;
            min = Math.min(min, value);
            max = Math.max(max, value);
            total += value;
        }
        Collections.sort(sorted);
        int middle = sorted.size() / 2;
        double median = (sorted.size() % 2 == 0)
                ? (sorted.get(middle - 1) / 2.0D + sorted.get(middle) / 2.0D)
                : sorted.get(middle);
        // Keep the source implementation's insertion-order sum and division semantics.
        double average = total / values.size();

        return new GroundMovementAnalysisResult(validation,
                new GroundMovementStatistics(values.size(), negative, zero, positive,
                        min, max, average, median));
    }
}
