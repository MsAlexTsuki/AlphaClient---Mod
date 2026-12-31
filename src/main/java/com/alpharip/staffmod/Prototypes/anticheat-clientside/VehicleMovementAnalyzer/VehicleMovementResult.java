package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable output containing validation and descriptive sequence analysis. */
public final class VehicleMovementResult {
    private final VehicleMovementValidation validation;
    private final List<VehicleMovementSample> samples;
    private final List<VehicleMovementDelta> deltas;
    private final VehicleMovementStatistics statistics;

    public VehicleMovementResult(VehicleMovementValidation validation,
                                 List<VehicleMovementSample> samples,
                                 List<VehicleMovementDelta> deltas,
                                 VehicleMovementStatistics statistics) {
        this.validation = validation;
        this.samples = Collections.unmodifiableList(
                new ArrayList<VehicleMovementSample>(samples));
        this.deltas = Collections.unmodifiableList(
                new ArrayList<VehicleMovementDelta>(deltas));
        this.statistics = statistics;
    }

    public VehicleMovementValidation getValidation() { return validation; }
    public List<VehicleMovementSample> getSamples() { return samples; }
    public List<VehicleMovementDelta> getDeltas() { return deltas; }
    public VehicleMovementStatistics getStatistics() { return statistics; }
    public boolean hasAnalysis() { return validation != null && validation.isValid(); }
}
