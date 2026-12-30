package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

/** Service facade for analyzing a collector snapshot. */
public final class DetectionEventCorrelationService {
    private final DetectionEventCorrelationAnalyzer analyzer =
            new DetectionEventCorrelationAnalyzer();

    public DetectionEventCorrelationResult analyze(DetectionEventCorrelator correlator,
            DetectionEventCorrelationSettings settings) {
        if (correlator == null) {
            return analyzer.analyze(null, settings);
        }
        return analyzer.analyze(correlator.snapshot(), settings);
    }
}
