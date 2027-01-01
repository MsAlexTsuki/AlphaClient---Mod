package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Small application-facing facade; UI widgets can bind to these explicit operations. */
public final class BurnoutRiskIndicatorController {
    private final BurnoutRiskIndicatorModule module;

    public BurnoutRiskIndicatorController(BurnoutRiskIndicatorModule module) {
        if (module == null) throw new IllegalArgumentException("Module is required.");
        this.module = module;
    }

    public WellbeingConsent optIn(BurnoutSubject subject, String requesterId) {
        return module.getService().grantConsent(subject, requesterId);
    }

    public WellbeingConsent optOut(BurnoutSubject subject, String requesterId) {
        return module.getService().revokeConsent(subject, requesterId);
    }

    public boolean recordWorkload(BurnoutSubject subject, String requesterId,
                                  BurnoutSignalType type, BurnoutSignalSource source, double value) {
        return module.getService().record(subject, requesterId, type, source, value);
    }

    public boolean submitCheckIn(BurnoutSubject subject, String requesterId, int stressRating) {
        return module.getService().checkIn(subject, requesterId, stressRating);
    }

    public RiskAssessment assess(BurnoutSubject subject, String requesterId, AssessmentPeriod period) {
        return module.getService().assess(subject, requesterId, period);
    }

    public BurnoutDashboardSnapshot dashboard(String requesterId, BurnoutSubject subject) {
        return module.getDashboard().get(requesterId, subject);
    }
}
