package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

/** Service facade for reviewing immutable first-hit observation snapshots. */
public final class FirstHitReactionTimeAnalysisService {
    private final FirstHitReactionTimeAnalyzer analyzer = new FirstHitReactionTimeAnalyzer();

    public FirstHitReactionTimeResult analyze(FirstHitReactionTimeSnapshot snapshot) {
        return analyzer.analyze(snapshot);
    }
}
