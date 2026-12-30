package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

/** Service facade for validating and summarizing immutable hit-accuracy snapshots. */
public final class HitAccuracyAnalysisService {
    private final HitAccuracyAnalysisEngine engine = new HitAccuracyAnalysisEngine();

    public HitAccuracyAnalysisResult analyze(HitAccuracySnapshot snapshot) {
        return engine.analyze(snapshot);
    }
}
