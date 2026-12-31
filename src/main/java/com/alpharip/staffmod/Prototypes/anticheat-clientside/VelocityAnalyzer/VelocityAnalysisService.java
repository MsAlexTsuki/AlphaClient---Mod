package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validates observations, derives vector changes and formats a descriptive report. */
public final class VelocityAnalysisService {
    private final VelocityObservationValidator validator;

    public VelocityAnalysisService() { this(new VelocityObservationValidator()); }

    public VelocityAnalysisService(VelocityObservationValidator validator) {
        if (validator == null) {
            throw new IllegalArgumentException("validator must not be null");
        }
        this.validator = validator;
    }

    public VelocityAnalysisResult analyze(VelocityObservationSnapshot snapshot,
                                           VelocityAnalysisSettings settings) {
        VelocityAnalysisValidation validation = validator.validate(snapshot, settings);
        if (!validation.isValid()) {
            return new VelocityAnalysisResult(validation,
                    Collections.<VelocityObservationSample>emptyList(),
                    Collections.<VelocityInterval>emptyList(), null);
        }
        List<VelocityObservationSample> samples = new ArrayList<VelocityObservationSample>();
        for (int i = 0; i < snapshot.size(); i++) {
            samples.add(new VelocityObservationSample(i, snapshot.getObservations().get(i)));
        }
        List<VelocityInterval> intervals = new ArrayList<VelocityInterval>();
        for (int i = 1; i < samples.size(); i++) {
            intervals.add(new VelocityInterval(samples.get(i - 1), samples.get(i)));
        }
        return new VelocityAnalysisResult(validation, samples, intervals,
                statistics(samples));
    }

    private VelocityAnalysisStatistics statistics(List<VelocityObservationSample> samples) {
        if (samples.isEmpty()) {
            return new VelocityAnalysisStatistics(0, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D);
        }
        List<Double> values = new ArrayList<Double>();
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        double sum = 0.0D;
        for (VelocityObservationSample sample : samples) {
            double value = sample.getMagnitude();
            values.add(value);
            min = Math.min(min, value);
            max = Math.max(max, value);
            sum += value;
        }
        Collections.sort(values);
        double mean = sum / values.size();
        int middle = values.size() / 2;
        double median = values.size() % 2 == 0
                ? (values.get(middle - 1) + values.get(middle)) / 2.0D
                : values.get(middle);
        double squared = 0.0D;
        for (Double value : values) {
            double difference = value - mean;
            squared += difference * difference;
        }
        return new VelocityAnalysisStatistics(values.size(), min, max, mean, median,
                Math.sqrt(squared / values.size()));
    }

    public String format(VelocityAnalysisResult result) {
        if (result == null) { return "Velocity analysis: no result supplied."; }
        StringBuilder out = new StringBuilder("Velocity analysis\n");
        out.append("Validation: ").append(result.getValidation() != null
                && result.getValidation().isValid() ? "valid" : "invalid").append('\n');
        if (!result.hasAnalysis()) {
            if (result.getValidation() != null) {
                for (VelocityAnalysisIssue issue : result.getValidation().getIssues()) {
                    out.append("- ").append(issue.getCode()).append(": ")
                            .append(issue.getMessage()).append('\n');
                }
            }
            return out.append("No analysis was produced.").toString();
        }
        VelocityAnalysisStatistics stats = result.getStatistics();
        out.append("Observations: ").append(stats.getCount()).append('\n');
        out.append("Intervals: ").append(result.getIntervals().size()).append('\n');
        out.append("Magnitude min/max/mean/median: ").append(stats.getMinimum())
                .append(" / ").append(stats.getMaximum()).append(" / ")
                .append(stats.getMean()).append(" / ").append(stats.getMedian()).append('\n');
        out.append("Magnitude population standard deviation: ")
                .append(stats.getPopulationStandardDeviation()).append('\n');
        out.append("Vector changes are descriptive only; no cheat verdict is produced.");
        return out.toString();
    }
}
