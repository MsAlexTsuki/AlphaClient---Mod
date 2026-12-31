package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.List;

/** Explicit-input scalar analysis; does not collect or interpret Minecraft aim data. */
public final class AimAccelerationAnalyzerService {
    private final AimAccelerationRepository repository;
    private final AimAccelerationSettings settings;
    private final AimAccelerationClock clock;
    public AimAccelerationAnalyzerService(AimAccelerationRepository repository, AimAccelerationSettings settings, AimAccelerationClock clock) {
        if (repository == null || settings == null || clock == null) { throw new IllegalArgumentException("Dependencies are required"); }
        this.repository = repository; this.settings = settings; this.clock = clock;
    }
    public AimAccelerationSampleResult record(String sourceId, long timestamp, double value) {
        if (!settings.isEnabled()) { return new AimAccelerationSampleResult(AimAccelerationSampleResult.Status.DISABLED, null, "Analyzer disabled"); }
        String error = AimAccelerationValidator.validate(sourceId, timestamp, value);
        if (error != null) { return new AimAccelerationSampleResult(AimAccelerationSampleResult.Status.INVALID, null, error); }
        AimAccelerationSample sample = new AimAccelerationSample(sourceId, timestamp, value);
        if (!repository.add(sample, settings.getMaximumSamples())) {
            return new AimAccelerationSampleResult(AimAccelerationSampleResult.Status.STORAGE_REJECTED, null, "Repository rejected sample");
        }
        return new AimAccelerationSampleResult(AimAccelerationSampleResult.Status.ACCEPTED, sample, "Accepted");
    }
    public AimAccelerationAnalysisResult analyzeLatest() {
        List<AimAccelerationSample> window = AimAccelerationWindow.latest(repository.snapshot(), settings.getWindowSize());
        AimAccelerationStatistics stats = AimAccelerationStatistics.calculate(window);
        AimAccelerationTrend trend = trend(window);
        AimAccelerationAnomaly anomaly = null;
        if (window.size() > 1) {
            AimAccelerationSample previous = window.get(window.size() - 2), current = window.get(window.size() - 1);
            if (Math.abs(current.getValue() - previous.getValue()) >= settings.getSuddenChangeThreshold()) {
                anomaly = new AimAccelerationAnomaly(current.getTimestamp(), previous.getValue(), current.getValue());
            }
        }
        return new AimAccelerationAnalysisResult(window, stats, trend, anomaly);
    }
    private AimAccelerationTrend trend(List<AimAccelerationSample> samples) {
        if (samples.size() < 2) { return AimAccelerationTrend.INSUFFICIENT_DATA; }
        double first = samples.get(0).getValue(), last = samples.get(samples.size() - 1).getValue();
        if (last > first) { return AimAccelerationTrend.INCREASING; }
        if (last < first) { return AimAccelerationTrend.DECREASING; }
        return AimAccelerationTrend.STABLE;
    }
    public List<AimAccelerationSample> query(AimAccelerationQuery query) {
        return AimAccelerationFilter.apply(repository.snapshot(), query);
    }
    public AimAccelerationSummary summarize() { return new AimAccelerationSummary(repository.snapshot()); }
    public void clear() { repository.clear(); }
    public long currentTimeMillis() { return clock.currentTimeMillis(); }
}
