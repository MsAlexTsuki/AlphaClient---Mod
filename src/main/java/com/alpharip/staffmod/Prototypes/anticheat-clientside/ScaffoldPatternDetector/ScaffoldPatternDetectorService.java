package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validates placement samples and calculates descriptive scaffold-pattern metrics. */
public final class ScaffoldPatternDetectorService {
    private final ScaffoldPatternDetector detector;
    private final int maximumSamples;

    public ScaffoldPatternDetectorService(int maximumSamples) {
        this(new ScaffoldPatternDetector(), maximumSamples);
    }

    public ScaffoldPatternDetectorService(ScaffoldPatternDetector detector, int maximumSamples) {
        if (detector == null || maximumSamples < 2) {
            throw new IllegalArgumentException("Detector and sample capacity of at least two are required.");
        }
        this.detector = detector;
        this.maximumSamples = maximumSamples;
    }

    public synchronized boolean record(ScaffoldPatternDetector.PlacementSample sample) {
        if (!valid(sample)) {
            return false;
        }
        List<ScaffoldPatternDetector.PlacementSample> existing = detector.getSamples();
        if (!existing.isEmpty()
                && sample.getTimestampMillis()
                < existing.get(existing.size() - 1).getTimestampMillis()) {
            return false;
        }

        detector.add(sample);
        while (detector.getSamples().size() > maximumSamples) {
            List<ScaffoldPatternDetector.PlacementSample> retained =
                    new ArrayList<ScaffoldPatternDetector.PlacementSample>(detector.getSamples());
            detector.clear();
            for (int index = 1; index < retained.size(); index++) {
                detector.add(retained.get(index));
            }
        }
        return true;
    }

    public synchronized ScaffoldPatternAnalysis analyze() {
        List<ScaffoldPatternDetector.PlacementSample> samples = detector.getSamples();
        if (samples.isEmpty()) {
            return new ScaffoldPatternAnalysis(0, 0.0D, 0.0D, 0.0D, 0.0D);
        }

        List<Long> intervals = new ArrayList<Long>();
        int sameColumn = 0;
        double distanceTotal = 0.0D;

        for (int index = 0; index < samples.size(); index++) {
            ScaffoldPatternDetector.PlacementSample current = samples.get(index);
            double dx = current.getPlayerX() - (current.getBlockX() + 0.5D);
            double dy = current.getPlayerY() - (current.getBlockY() + 0.5D);
            double dz = current.getPlayerZ() - (current.getBlockZ() + 0.5D);
            distanceTotal += Math.sqrt(dx * dx + dy * dy + dz * dz);

            if (index > 0) {
                ScaffoldPatternDetector.PlacementSample previous = samples.get(index - 1);
                intervals.add(Long.valueOf(
                        current.getTimestampMillis() - previous.getTimestampMillis()));
                if (current.getBlockX() == previous.getBlockX()
                        && current.getBlockZ() == previous.getBlockZ()) {
                    sameColumn++;
                }
            }
        }

        Collections.sort(intervals);
        double total = 0.0D;
        for (Long interval : intervals) {
            total += interval.longValue();
        }
        double mean = intervals.isEmpty() ? 0.0D : total / intervals.size();
        double median = median(intervals);
        double sameColumnRatio = intervals.isEmpty()
                ? 0.0D : (double) sameColumn / (double) intervals.size();

        return new ScaffoldPatternAnalysis(
                samples.size(),
                mean,
                median,
                sameColumnRatio,
                distanceTotal / samples.size());
    }

    public synchronized void clear() {
        detector.clear();
    }

    private boolean valid(ScaffoldPatternDetector.PlacementSample sample) {
        return sample != null
                && sample.getTimestampMillis() >= 0L
                && finite(sample.getPlayerX())
                && finite(sample.getPlayerY())
                && finite(sample.getPlayerZ());
    }

    private boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }

    private double median(List<Long> sorted) {
        if (sorted.isEmpty()) {
            return 0.0D;
        }
        int middle = sorted.size() / 2;
        if (sorted.size() % 2 == 1) {
            return sorted.get(middle).doubleValue();
        }
        return (sorted.get(middle - 1).doubleValue()
                + sorted.get(middle).doubleValue()) / 2.0D;
    }
}
