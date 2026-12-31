package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

/** Calculates descriptive hit/miss totals using the source percentage formula. */
public final class HitAccuracyAnalysisEngine {
    public HitAccuracyAnalysisResult analyze(HitAccuracySnapshot snapshot) {
        HitAccuracyValidation validation = new HitAccuracyValidator().validate(snapshot);
        if (!validation.isValid()) {
            return new HitAccuracyAnalysisResult(validation, null);
        }

        long attempts = snapshot.getAttempts();
        long hits = snapshot.getHits();
        long misses = attempts - hits;
        // Keep the original expression and its Java numeric semantics.
        double accuracy = attempts == 0L ? 0.0 : (double) hits * 100.0 / attempts;
        HitAccuracyStatistics statistics =
                new HitAccuracyStatistics(attempts, hits, misses, accuracy);
        return new HitAccuracyAnalysisResult(validation, statistics);
    }
}
