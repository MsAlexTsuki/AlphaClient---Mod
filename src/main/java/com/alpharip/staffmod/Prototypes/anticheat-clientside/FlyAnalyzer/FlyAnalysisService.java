package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

/** Service facade for reviewing immutable flight-observation snapshots. */
public final class FlyAnalysisService {
    private final FlyAnalysisEngine engine = new FlyAnalysisEngine();

    public FlyAnalysisResult analyze(FlyObservationSnapshot snapshot) {
        return analyze(snapshot, new FlyAnalysisSettings());
    }

    public FlyAnalysisResult analyze(FlyObservationSnapshot snapshot, FlyAnalysisSettings settings) {
        return engine.analyze(snapshot, settings);
    }
}
