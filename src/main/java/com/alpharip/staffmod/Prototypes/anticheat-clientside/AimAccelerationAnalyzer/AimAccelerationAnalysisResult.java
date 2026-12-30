package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.List;
public final class AimAccelerationAnalysisResult {
    private final List<AimAccelerationSample> samples;
    private final AimAccelerationStatistics statistics;
    private final AimAccelerationTrend trend;
    private final AimAccelerationAnomaly anomaly;
    public AimAccelerationAnalysisResult(List<AimAccelerationSample> samples, AimAccelerationStatistics statistics,
            AimAccelerationTrend trend, AimAccelerationAnomaly anomaly) {
        this.samples = samples; this.statistics = statistics; this.trend = trend; this.anomaly = anomaly;
    }
    public List<AimAccelerationSample> getSamples() { return samples; }
    public AimAccelerationStatistics getStatistics() { return statistics; }
    public AimAccelerationTrend getTrend() { return trend; }
    public AimAccelerationAnomaly getAnomaly() { return anomaly; }
}
