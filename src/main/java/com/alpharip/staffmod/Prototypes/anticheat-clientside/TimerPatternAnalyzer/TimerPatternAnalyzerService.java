package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded interval collection and descriptive timing-pattern analysis. */
public final class TimerPatternAnalyzerService {
    private final TimerPatternAnalyzer analyzer;
    private final List<Long> samples = new ArrayList<Long>();
    private final int maximumSamples;

    public TimerPatternAnalyzerService(int maximumSamples) {
        this(new TimerPatternAnalyzer(), maximumSamples);
    }

    public TimerPatternAnalyzerService(TimerPatternAnalyzer analyzer, int maximumSamples) {
        if (analyzer == null || maximumSamples < 2) {
            throw new IllegalArgumentException("Analyzer and sample capacity of at least two are required.");
        }
        this.analyzer = analyzer;
        this.maximumSamples = maximumSamples;
    }

    public synchronized boolean recordInterval(long intervalMillis) {
        if (intervalMillis < 0L) {
            return false;
        }
        samples.add(Long.valueOf(intervalMillis));
        while (samples.size() > maximumSamples) {
            samples.remove(0);
        }
        rebuildAnalyzer();
        return true;
    }

    public synchronized TimerPatternStatistics statistics() {
        if (samples.isEmpty()) {
            return new TimerPatternStatistics(0, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D);
        }

        List<Long> sorted = new ArrayList<Long>(samples);
        Collections.sort(sorted);
        double mean = analyzer.getAverageIntervalMillis();
        double variance = 0.0D;
        for (Long sample : samples) {
            double difference = sample.longValue() - mean;
            variance += difference * difference;
        }
        variance /= samples.size();
        double standardDeviation = Math.sqrt(variance);
        double coefficient = mean == 0.0D ? 0.0D : standardDeviation / mean;

        return new TimerPatternStatistics(
                samples.size(),
                sorted.get(0).doubleValue(),
                sorted.get(sorted.size() - 1).doubleValue(),
                mean,
                median(sorted),
                standardDeviation,
                coefficient);
    }

    public synchronized List<Long> samples() {
        return Collections.unmodifiableList(new ArrayList<Long>(samples));
    }

    public synchronized void clear() {
        samples.clear();
        analyzer.clear();
    }

    private void rebuildAnalyzer() {
        analyzer.clear();
        for (Long sample : samples) {
            analyzer.recordInterval(sample.longValue());
        }
    }

    private double median(List<Long> sorted) {
        int middle = sorted.size() / 2;
        if (sorted.size() % 2 == 1) {
            return sorted.get(middle).doubleValue();
        }
        return (sorted.get(middle - 1).doubleValue()
                + sorted.get(middle).doubleValue()) / 2.0D;
    }
}
