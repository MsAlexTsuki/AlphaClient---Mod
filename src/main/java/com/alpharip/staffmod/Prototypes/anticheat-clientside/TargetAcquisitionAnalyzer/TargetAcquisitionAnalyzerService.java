package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded, validated reaction-time collection and descriptive statistics. */
public final class TargetAcquisitionAnalyzerService {
    private final TargetAcquisitionAnalyzer analyzer;
    private final List<Double> samples = new ArrayList<Double>();
    private final int maximumSamples;

    public TargetAcquisitionAnalyzerService(int maximumSamples) {
        this(new TargetAcquisitionAnalyzer(), maximumSamples);
    }

    public TargetAcquisitionAnalyzerService(
            TargetAcquisitionAnalyzer analyzer,
            int maximumSamples) {
        if (analyzer == null || maximumSamples < 1) {
            throw new IllegalArgumentException("Analyzer and positive sample capacity are required.");
        }
        this.analyzer = analyzer;
        this.maximumSamples = maximumSamples;
    }

    public synchronized boolean record(double reactionTimeMillis) {
        if (!finite(reactionTimeMillis) || reactionTimeMillis < 0.0D) {
            return false;
        }
        samples.add(Double.valueOf(reactionTimeMillis));
        while (samples.size() > maximumSamples) {
            samples.remove(0);
        }
        rebuildAnalyzer();
        return true;
    }

    public synchronized TargetAcquisitionStatistics statistics() {
        if (samples.isEmpty()) {
            return new TargetAcquisitionStatistics(0, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D);
        }

        List<Double> sorted = new ArrayList<Double>(samples);
        Collections.sort(sorted);
        double mean = analyzer.getMean();
        double variance = 0.0D;
        for (Double value : samples) {
            double difference = value.doubleValue() - mean;
            variance += difference * difference;
        }
        variance /= samples.size();

        return new TargetAcquisitionStatistics(
                samples.size(),
                sorted.get(0).doubleValue(),
                sorted.get(sorted.size() - 1).doubleValue(),
                mean,
                median(sorted),
                Math.sqrt(variance));
    }

    public synchronized List<Double> samples() {
        return Collections.unmodifiableList(new ArrayList<Double>(samples));
    }

    public synchronized void clear() {
        samples.clear();
        analyzer.clear();
    }

    private void rebuildAnalyzer() {
        analyzer.clear();
        for (Double value : samples) {
            analyzer.addValue(value.doubleValue());
        }
    }

    private double median(List<Double> sorted) {
        int middle = sorted.size() / 2;
        if (sorted.size() % 2 == 1) {
            return sorted.get(middle).doubleValue();
        }
        return (sorted.get(middle - 1).doubleValue()
                + sorted.get(middle).doubleValue()) / 2.0D;
    }

    private boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
