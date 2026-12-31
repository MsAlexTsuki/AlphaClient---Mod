package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

/** Service facade for reviewing immutable break-duration snapshots. */
public final class FastBreakAnalysisService {
    private final FastBreakAnalyzerEngine engine = new FastBreakAnalyzerEngine();

    public FastBreakResult analyze(FastBreakSnapshot snapshot, FastBreakAnalysisSettings settings) {
        return engine.analyze(snapshot, settings);
    }
}
