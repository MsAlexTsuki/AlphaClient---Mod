package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.List;
public final class AimAccelerationSummary {
    private final int sampleCount;
    private final int sourceCount;
    private final double average;
    public AimAccelerationSummary(List<AimAccelerationSample> samples) {
        java.util.Set<String> sources = new java.util.HashSet<String>();
        double sum = 0.0D;
        if (samples != null) {
            for (AimAccelerationSample sample : samples) { sources.add(sample.getSourceId()); sum += sample.getValue(); }
        }
        sampleCount = samples == null ? 0 : samples.size();
        sourceCount = sources.size();
        average = sampleCount == 0 ? 0.0D : sum / sampleCount;
    }
    public int getSampleCount() { return sampleCount; }
    public int getSourceCount() { return sourceCount; }
    public double getAverage() { return average; }
}
