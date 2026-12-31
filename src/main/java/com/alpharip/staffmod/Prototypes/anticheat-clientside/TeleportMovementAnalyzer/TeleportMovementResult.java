package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable output of one validation-gated descriptive analysis. */
public final class TeleportMovementResult {
    private final TeleportMovementValidation validation;
    private final List<TeleportMovementSample> samples;
    private final List<TeleportMovementDelta> deltas;
    private final TeleportMovementStatistics statistics;

    public TeleportMovementResult(TeleportMovementValidation validation,
                                  List<TeleportMovementSample> samples,
                                  List<TeleportMovementDelta> deltas,
                                  TeleportMovementStatistics statistics) {
        this.validation = validation;
        this.samples = Collections.unmodifiableList(
                new ArrayList<TeleportMovementSample>(samples));
        this.deltas = Collections.unmodifiableList(
                new ArrayList<TeleportMovementDelta>(deltas));
        this.statistics = statistics;
    }

    public TeleportMovementValidation getValidation() { return validation; }
    public List<TeleportMovementSample> getSamples() { return samples; }
    public List<TeleportMovementDelta> getDeltas() { return deltas; }
    public TeleportMovementStatistics getStatistics() { return statistics; }
    public boolean hasAnalysis() { return validation != null && validation.isValid(); }
}
