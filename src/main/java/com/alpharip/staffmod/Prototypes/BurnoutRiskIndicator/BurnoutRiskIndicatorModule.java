package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Composition root for a fully local prototype. Replace adapters only through approved integration work. */
public final class BurnoutRiskIndicatorModule {
    private final BurnoutSettings settings;
    private final ConsentService consent;
    private final ObservationRepository observations;
    private final RiskAssessmentRepository assessments;
    private final CheckInRepository checkIns;
    private final BurnoutAccessAuthorizer authorizer;
    private final BurnoutRiskIndicatorService service;
    private final BurnoutDashboardService dashboard;
    private final AggregateReportService aggregateReports;
    private final DataRetentionService retention;
    private final BurnoutDiagnostics diagnostics;

    public BurnoutRiskIndicatorModule() {
        this(BurnoutSettings.defaults(), new DenyAllBurnoutAccessAuthorizer(),
                new SystemBurnoutClock());
    }

    public BurnoutRiskIndicatorModule(BurnoutSettings settings,
                                      BurnoutAccessAuthorizer authorizer,
                                      BurnoutClock clock) {
        java.util.List<String> errors = new BurnoutSettingsValidator().validate(settings);
        if (!errors.isEmpty()) throw new IllegalArgumentException(errors.toString());
        if (authorizer == null || clock == null) {
            throw new IllegalArgumentException("Authorizer and clock are required.");
        }
        this.settings = settings;
        this.authorizer = authorizer;
        this.consent = new ConsentService();
        this.observations = new InMemoryObservationRepository();
        this.assessments = new InMemoryRiskAssessmentRepository();
        this.checkIns = new InMemoryCheckInRepository();
        BurnoutScoreCalculator calculator = new BurnoutScoreCalculator();
        RiskAssessmentService assessmentService = new RiskAssessmentService(
                observations, assessments, consent, calculator, settings.getThresholds(), clock);
        this.service = new BurnoutRiskIndicatorService(settings, consent, authorizer,
                observations, checkIns, new ObservationValidator(), assessmentService, clock);
        this.dashboard = new BurnoutDashboardService(assessments, authorizer,
                new RiskTrendAnalyzer(), new RecommendationEngine());
        this.aggregateReports = new AggregateReportService(
                assessments, settings.getMinimumAggregateGroupSize());
        this.retention = new DataRetentionService(observations, assessments, checkIns);
        this.diagnostics = new BurnoutDiagnostics();
    }

    public BurnoutRiskIndicatorService getService() { return service; }
    public BurnoutDashboardService getDashboard() { return dashboard; }
    public AggregateReportService getAggregateReports() { return aggregateReports; }
    public DataRetentionService getRetention() { return retention; }
    public BurnoutDiagnostics getDiagnostics() { return diagnostics; }
    public BurnoutSettings getSettings() { return settings; }
    public ConsentService getConsent() { return consent; }
    public ObservationRepository getObservations() { return observations; }
    public RiskAssessmentRepository getAssessments() { return assessments; }
    public CheckInRepository getCheckIns() { return checkIns; }
    public BurnoutAccessAuthorizer getAuthorizer() { return authorizer; }
}
