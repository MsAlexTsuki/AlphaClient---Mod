package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

/** Converts a validated observation snapshot into a descriptive summary. */
public final class FirstHitReactionTimeAnalyzer {
    public FirstHitReactionTimeResult analyze(FirstHitReactionTimeSnapshot snapshot) {
        FirstHitReactionTimeValidation validation =
                new FirstHitReactionTimeValidator().validate(snapshot);
        if (!validation.isValid()) return new FirstHitReactionTimeResult(validation, null);

        FirstHitReactionTimeStatistics statistics = new FirstHitReactionTimeStatistics(
                snapshot.hasObservation(), snapshot.hasFirstHit(),
                snapshot.getObservationStartMillis(), snapshot.getFirstHitReactionMillis());
        return new FirstHitReactionTimeResult(validation, statistics);
    }
}
