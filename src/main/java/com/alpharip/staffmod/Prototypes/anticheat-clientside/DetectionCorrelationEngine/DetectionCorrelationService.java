package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

/** Service facade for snapshot analysis. */
public final class DetectionCorrelationService {
    private final DetectionCorrelationAnalyzer analyzer =
            new DetectionCorrelationAnalyzer();

    public DetectionCorrelationResult analyze(DetectionCorrelationEngine engine,
            DetectionCorrelationSettings settings) {
        if (engine == null) {
            return analyzer.analyze(null, settings);
        }
        return analyzer.analyze(engine.snapshot(), settings);
    }
}
