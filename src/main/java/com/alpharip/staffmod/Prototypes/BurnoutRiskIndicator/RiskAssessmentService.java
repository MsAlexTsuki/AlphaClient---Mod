package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.List;

/** Coordinates consent, validation, observation retrieval and score calculation. */
public final class RiskAssessmentService {
    private final ObservationRepository observations;
    private final RiskAssessmentRepository assessments;
    private final ConsentService consent;
    private final BurnoutScoreCalculator calculator;
    private final RiskThresholds thresholds;
    private final BurnoutClock clock;

    public RiskAssessmentService(ObservationRepository observations, RiskAssessmentRepository assessments,
                                 ConsentService consent, BurnoutScoreCalculator calculator,
                                 RiskThresholds thresholds, BurnoutClock clock) {
        this.observations = observations;
        this.assessments = assessments;
        this.consent = consent;
        this.calculator = calculator;
        this.thresholds = thresholds;
        this.clock = clock;
    }

    public int deleteSubjectHistory(BurnoutSubject subject) {
        return assessments.deleteBySubject(subject);
    }

    public RiskAssessment assess(BurnoutSubject subject, AssessmentPeriod period) {
        if (!consent.hasActiveConsent(subject)) {
            throw new SecurityException("Active wellbeing consent is required.");
        }
        List<BurnoutObservation> values = observations.findBySubject(subject);
        RiskAssessment result = calculator.calculate(subject, period, values, thresholds, clock.now());
        assessments.add(result);
        return result;
    }
}
