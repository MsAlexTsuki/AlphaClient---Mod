package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Coordinates validation, descriptive sequence analysis and report formatting. */
public final class TeleportMovementAnalysisService {
    private final TeleportMovementValidator validator;

    public TeleportMovementAnalysisService() {
        this(new TeleportMovementValidator());
    }

    public TeleportMovementAnalysisService(TeleportMovementValidator validator) {
        if (validator == null) {
            throw new IllegalArgumentException("validator must not be null");
        }
        this.validator = validator;
    }

    public TeleportMovementResult analyze(TeleportMovementSnapshot snapshot,
                                          TeleportMovementSettings settings) {
        TeleportMovementValidation validation = validator.validate(snapshot, settings);
        if (!validation.isValid()) {
            return new TeleportMovementResult(validation,
                    Collections.<TeleportMovementSample>emptyList(),
                    Collections.<TeleportMovementDelta>emptyList(), null);
        }

        List<TeleportMovementSample> samples = new ArrayList<TeleportMovementSample>();
        List<Double> sorted = new ArrayList<Double>();
        for (int i = 0; i < snapshot.getValues().size(); i++) {
            double value = snapshot.getValues().get(i);
            samples.add(new TeleportMovementSample(i, value));
            sorted.add(value);
        }

        List<TeleportMovementDelta> deltas = new ArrayList<TeleportMovementDelta>();
        for (int i = 1; i < samples.size(); i++) {
            TeleportMovementSample previous = samples.get(i - 1);
            TeleportMovementSample current = samples.get(i);
            deltas.add(new TeleportMovementDelta(previous.getIndex(),
                    current.getIndex(), previous.getValue(), current.getValue()));
        }

        TeleportMovementStatistics statistics = calculateStatistics(sorted);
        return new TeleportMovementResult(validation, samples, deltas, statistics);
    }

    private TeleportMovementStatistics calculateStatistics(List<Double> values) {
        if (values.isEmpty()) {
            return new TeleportMovementStatistics(0, 0.0D, 0.0D,
                    0.0D, 0.0D, 0.0D);
        }
        List<Double> ordered = new ArrayList<Double>(values);
        Collections.sort(ordered);
        double minimum = ordered.get(0);
        double maximum = ordered.get(ordered.size() - 1);
        double sum = 0.0D;
        for (Double value : values) {
            sum += value;
        }
        double mean = sum / values.size();
        double median;
        int middle = ordered.size() / 2;
        if (ordered.size() % 2 == 0) {
            median = (ordered.get(middle - 1) + ordered.get(middle)) / 2.0D;
        } else {
            median = ordered.get(middle);
        }
        double squaredDifferenceTotal = 0.0D;
        for (Double value : values) {
            double difference = value - mean;
            squaredDifferenceTotal += difference * difference;
        }
        double variance = squaredDifferenceTotal / values.size();
        return new TeleportMovementStatistics(values.size(), minimum, maximum,
                mean, median, variance);
    }

    public String format(TeleportMovementResult result) {
        if (result == null) {
            return "Teleport movement analysis: no result supplied.";
        }
        StringBuilder report = new StringBuilder();
        report.append("Teleport movement analysis").append('\n');
        report.append("Validation: ")
                .append(result.getValidation() != null && result.getValidation().isValid()
                        ? "valid" : "invalid").append('\n');
        if (!result.hasAnalysis()) {
            if (result.getValidation() != null) {
                for (TeleportMovementIssue issue : result.getValidation().getIssues()) {
                    report.append("- ").append(issue.getCode()).append(": ")
                            .append(issue.getMessage()).append('\n');
                }
            }
            report.append("No analysis was produced.").append('\n');
            return report.toString();
        }
        TeleportMovementStatistics stats = result.getStatistics();
        report.append("Samples: ").append(stats.getCount()).append('\n');
        report.append("Adjacent differences: ").append(result.getDeltas().size()).append('\n');
        report.append("Minimum: ").append(stats.getMinimum()).append('\n');
        report.append("Maximum: ").append(stats.getMaximum()).append('\n');
        report.append("Mean: ").append(stats.getMean()).append('\n');
        report.append("Median: ").append(stats.getMedian()).append('\n');
        report.append("Population standard deviation: ")
                .append(stats.getStandardDeviation()).append('\n');
        report.append("Range: ").append(stats.getRange()).append('\n');
        report.append("Values and differences are descriptive only; no teleport verdict is produced.");
        return report.toString();
    }
}
