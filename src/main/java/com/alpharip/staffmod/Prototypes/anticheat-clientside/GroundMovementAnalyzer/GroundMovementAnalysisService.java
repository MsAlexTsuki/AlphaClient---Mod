package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

/** Service facade for descriptive analysis of immutable ground-movement snapshots. */
public final class GroundMovementAnalysisService {
    private final GroundMovementAnalysisEngine engine = new GroundMovementAnalysisEngine();

    public GroundMovementAnalysisResult analyze(GroundMovementSnapshot snapshot) {
        return analyze(snapshot, new GroundMovementAnalysisSettings());
    }

    public GroundMovementAnalysisResult analyze(GroundMovementSnapshot snapshot,
            GroundMovementAnalysisSettings settings) {
        return engine.analyze(snapshot, settings);
    }
}
