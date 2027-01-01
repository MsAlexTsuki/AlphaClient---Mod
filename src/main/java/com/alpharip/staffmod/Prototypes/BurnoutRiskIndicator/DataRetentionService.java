package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Explicitly invoked cleanup; no background deletion thread is created. */
public final class DataRetentionService {
    private final ObservationRepository observations;
    private final RiskAssessmentRepository assessments;
    private final CheckInRepository checkIns;

    public DataRetentionService(ObservationRepository observations,
                                RiskAssessmentRepository assessments,
                                CheckInRepository checkIns) {
        this.observations = observations;
        this.assessments = assessments;
        this.checkIns = checkIns;
    }

    public int purge(DataRetentionPolicy policy, long now) {
        long cutoff = policy.cutoff(now);
        return observations.deleteBefore(cutoff)
                + assessments.deleteBefore(cutoff)
                + checkIns.deleteBefore(cutoff);
    }
}
