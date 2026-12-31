package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable output of the validation-gated vector analysis. */
public final class VelocityAnalysisResult {
    private final VelocityAnalysisValidation validation;
    private final List<VelocityObservationSample> samples;
    private final List<VelocityInterval> intervals;
    private final VelocityAnalysisStatistics statistics;

    public VelocityAnalysisResult(VelocityAnalysisValidation validation,
            List<VelocityObservationSample> samples, List<VelocityInterval> intervals,
            VelocityAnalysisStatistics statistics) {
        this.validation = validation;
        this.samples = Collections.unmodifiableList(
                new ArrayList<VelocityObservationSample>(samples));
        this.intervals = Collections.unmodifiableList(
                new ArrayList<VelocityInterval>(intervals));
        this.statistics = statistics;
    }
    public VelocityAnalysisValidation getValidation() { return validation; }
    public List<VelocityObservationSample> getSamples() { return samples; }
    public List<VelocityInterval> getIntervals() { return intervals; }
    public VelocityAnalysisStatistics getStatistics() { return statistics; }
    public boolean hasAnalysis() { return validation != null && validation.isValid(); }
}
