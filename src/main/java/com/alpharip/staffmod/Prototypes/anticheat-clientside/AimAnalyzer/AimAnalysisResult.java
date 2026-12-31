package com.alpharip.staffmod.Prototypes.AimAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable output from one aim analysis request. */
public final class AimAnalysisResult {
    private final List<AimSample> samples;
    private final List<AimRotationDelta> deltas;
    private final List<AimAnomaly> anomalies;
    private final AimStatistics statistics;
    private final AimTrend trend;
    public AimAnalysisResult(List<AimSample> samples, List<AimRotationDelta> deltas,
                             List<AimAnomaly> anomalies, AimStatistics statistics, AimTrend trend) {
        this.samples=immutable(samples); this.deltas=immutable(deltas); this.anomalies=immutable(anomalies);
        this.statistics=statistics; this.trend=trend;
    }
    private static <T> List<T> immutable(List<T> values) {
        return Collections.unmodifiableList(new ArrayList<T>(values));
    }
    public List<AimSample> getSamples(){return samples;} public List<AimRotationDelta> getDeltas(){return deltas;}
    public List<AimAnomaly> getAnomalies(){return anomalies;} public AimStatistics getStatistics(){return statistics;}
    public AimTrend getTrend(){return trend;}
}