package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.UUID;

/** Main write facade enforcing enablement, consent, authorization and input validation. */
public final class BurnoutRiskIndicatorService {
    private final BurnoutSettings settings;
    private final ConsentService consent;
    private final BurnoutAccessAuthorizer authorizer;
    private final ObservationRepository observations;
    private final CheckInRepository checkIns;
    private final ObservationValidator validator;
    private final RiskAssessmentService assessmentService;
    private final BurnoutClock clock;

    public BurnoutRiskIndicatorService(BurnoutSettings settings, ConsentService consent,
                                       BurnoutAccessAuthorizer authorizer,
                                       ObservationRepository observations,
                                       CheckInRepository checkIns,
                                       ObservationValidator validator,
                                       RiskAssessmentService assessmentService,
                                       BurnoutClock clock) {
        this.settings = settings;
        this.consent = consent;
        this.authorizer = authorizer;
        this.observations = observations;
        this.checkIns = checkIns;
        this.validator = validator;
        this.assessmentService = assessmentService;
        this.clock = clock;
    }

    public WellbeingConsent grantConsent(BurnoutSubject subject, String requesterId) {
        requireEnabled();
        requireWrite(requesterId, subject);
        return consent.grant(subject, clock.now());
    }

    public WellbeingConsent revokeConsent(BurnoutSubject subject, String requesterId) {
        requireWrite(requesterId, subject);
        WellbeingConsent revoked = consent.revoke(subject, clock.now());
        observations.deleteBySubject(subject);
        checkIns.deleteBySubject(subject);
        // Remove prior assessment snapshots for this subject as well.
        assessmentService.deleteSubjectHistory(subject);
        return revoked;
    }

    public boolean record(BurnoutSubject subject, String requesterId,
                          BurnoutSignalType type, BurnoutSignalSource source, double value) {
        requireEnabled();
        requireWrite(requesterId, subject);
        requireConsent(subject);
        BurnoutObservation observation = new BurnoutObservation(UUID.randomUUID().toString(),
                subject, type, source, value, clock.now());
        ObservationValidation result = validator.validate(observation);
        if (!result.isValid()) throw new IllegalArgumentException(result.getErrors().toString());
        return observations.add(observation);
    }

    public boolean checkIn(BurnoutSubject subject, String requesterId, int stressRating) {
        requireEnabled();
        requireWrite(requesterId, subject);
        requireConsent(subject);
        long now = clock.now();
        WellbeingCheckIn checkIn = new WellbeingCheckIn(UUID.randomUUID().toString(),
                subject, stressRating, now);
        boolean saved = checkIns.add(checkIn);
        if (saved) {
            record(subject, requesterId, BurnoutSignalType.SELF_REPORTED_STRESS,
                    BurnoutSignalSource.SELF_REPORT, stressRating);
        }
        return saved;
    }

    public RiskAssessment assess(BurnoutSubject subject, String requesterId, AssessmentPeriod period) {
        requireEnabled();
        if (!authorizer.canRead(requesterId, subject)) {
            throw new SecurityException("Assessment access is denied.");
        }
        requireConsent(subject);
        return assessmentService.assess(subject, period);
    }

    private void requireEnabled() {
        if (!settings.isEnabled()) throw new IllegalStateException("Burnout indicator is disabled.");
    }

    private void requireWrite(String requesterId, BurnoutSubject subject) {
        if (!authorizer.canWrite(requesterId, subject)) {
            throw new SecurityException("Write access is denied.");
        }
    }

    private void requireConsent(BurnoutSubject subject) {
        if (!consent.hasActiveConsent(subject)) {
            throw new SecurityException("Active wellbeing consent is required.");
        }
    }
}
