package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

/** Service facade for reviewing immutable placement timestamp snapshots. */
public final class FastPlaceAnalysisService {
    private final FastPlaceAnalyzerEngine engine = new FastPlaceAnalyzerEngine();

    public FastPlaceResult analyze(FastPlaceSnapshot snapshot, FastPlaceAnalysisSettings settings) {
        return engine.analyze(snapshot, settings);
    }
}
