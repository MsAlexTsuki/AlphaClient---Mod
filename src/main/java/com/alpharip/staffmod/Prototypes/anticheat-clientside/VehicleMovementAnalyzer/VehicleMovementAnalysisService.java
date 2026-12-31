package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validation-gated scalar analysis and human-readable report generation. */
public final class VehicleMovementAnalysisService {
    private final VehicleMovementValidator validator;

    public VehicleMovementAnalysisService() {
        this(new VehicleMovementValidator());
    }

    public VehicleMovementAnalysisService(VehicleMovementValidator validator) {
        if (validator == null) {
            throw new IllegalArgumentException("validator must not be null");
        }
        this.validator = validator;
    }

    public VehicleMovementResult analyze(VehicleMovementSnapshot snapshot,
                                         VehicleMovementSettings settings) {
        VehicleMovementValidation validation = validator.validate(snapshot, settings);
        if (!validation.isValid()) {
            return new VehicleMovementResult(validation,
                    Collections.<VehicleMovementSample>emptyList(),
                    Collections.<VehicleMovementDelta>emptyList(), null);
        }

        List<VehicleMovementSample> samples = new ArrayList<VehicleMovementSample>();
        List<Double> ordered = new ArrayList<Double>();
        for (int i = 0; i < snapshot.size(); i++) {
            double value = snapshot.getValues().get(i);
            samples.add(new VehicleMovementSample(i, value));
            ordered.add(value);
        }

        List<VehicleMovementDelta> deltas = new ArrayList<VehicleMovementDelta>();
        for (int i = 1; i < samples.size(); i++) {
            VehicleMovementSample previous = samples.get(i - 1);
            VehicleMovementSample current = samples.get(i);
            deltas.add(new VehicleMovementDelta(previous.getIndex(),
                    current.getIndex(), previous.getValue(), current.getValue()));
        }
        return new VehicleMovementResult(validation, samples, deltas,
                calculateStatistics(ordered));
    }

    private VehicleMovementStatistics calculateStatistics(List<Double> values) {
        if (values.isEmpty()) {
            return new VehicleMovementStatistics(0, 0.0D, 0.0D,
                    0.0D, 0.0D, 0.0D);
        }
        List<Double> sorted = new ArrayList<Double>(values);
        Collections.sort(sorted);
        double minimum = sorted.get(0);
        double maximum = sorted.get(sorted.size() - 1);
        double sum = 0.0D;
        for (Double value : values) { sum += value; }
        double mean = sum / values.size();
        int middle = sorted.size() / 2;
        double median = sorted.size() % 2 == 0
                ? (sorted.get(middle - 1) + sorted.get(middle)) / 2.0D
                : sorted.get(middle);
        double squared = 0.0D;
        for (Double value : values) {
            double difference = value - mean;
            squared += difference * difference;
        }
        return new VehicleMovementStatistics(values.size(), minimum, maximum,
                mean, median, squared / values.size());
    }

    public String format(VehicleMovementResult result) {
        if (result == null) { return "Vehicle movement analysis: no result supplied."; }
        StringBuilder out = new StringBuilder("Vehicle movement analysis\n");
        out.append("Validation: ")
                .append(result.getValidation() != null && result.getValidation().isValid()
                        ? "valid" : "invalid").append('\n');
        if (!result.hasAnalysis()) {
            if (result.getValidation() != null) {
                for (VehicleMovementIssue issue : result.getValidation().getIssues()) {
                    out.append("- ").append(issue.getCode()).append(": ")
                            .append(issue.getMessage()).append('\n');
                }
            }
            return out.append("No analysis was produced.").toString();
        }
        VehicleMovementStatistics stats = result.getStatistics();
        out.append("Samples: ").append(stats.getCount()).append('\n');
        out.append("Adjacent differences: ").append(result.getDeltas().size()).append('\n');
        out.append("Minimum: ").append(stats.getMinimum()).append('\n');
        out.append("Maximum: ").append(stats.getMaximum()).append('\n');
        out.append("Mean: ").append(stats.getMean()).append('\n');
        out.append("Median: ").append(stats.getMedian()).append('\n');
        out.append("Population standard deviation: ")
                .append(stats.getStandardDeviation()).append('\n');
        out.append("Range: ").append(stats.getRange()).append('\n');
        out.append("Observations are descriptive only; no vehicle or cheat verdict is produced.");
        return out.toString();
    }
}
