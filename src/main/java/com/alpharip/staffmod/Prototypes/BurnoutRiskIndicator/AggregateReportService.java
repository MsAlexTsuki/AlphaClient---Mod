package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.List;

/** Builds group totals only when the minimum cohort size is met. */
public final class AggregateReportService {
    private final RiskAssessmentRepository repository;
    private final int minimumGroupSize;
    private final BurnoutAccessAuthorizer authorizer;

    public AggregateReportService(RiskAssessmentRepository repository, int minimumGroupSize,
                                  BurnoutAccessAuthorizer authorizer) {
        if (repository == null || minimumGroupSize < 5 || authorizer == null) {
            throw new IllegalArgumentException("Repository, minimum cohort of at least five and authorizer are required.");
        }
        this.repository = repository;
        this.minimumGroupSize = minimumGroupSize;
        this.authorizer = authorizer;
    }

    public AggregateWellbeingReport buildLatestPerSubject(String requesterId) {
        if (!authorizer.canViewAggregate(requesterId)) {
            throw new SecurityException("Aggregate wellbeing access is denied.");
        }
        List<RiskAssessment> all = repository.findAll();
        java.util.Map<String, RiskAssessment> latest = new java.util.LinkedHashMap<String, RiskAssessment>();
        for (RiskAssessment value : all) {
            String id = value.getSubject().getId();
            RiskAssessment old = latest.get(id);
            if (old == null || value.getAssessedAt() > old.getAssessedAt()) latest.put(id, value);
        }
        int low = 0, moderate = 0, high = 0, count = 0;
        double total = 0.0D;
        for (RiskAssessment value : latest.values()) {
            if (value.getBand() == RiskBand.INSUFFICIENT_DATA) continue;
            count++;
            total += value.getScore();
            if (value.getBand() == RiskBand.LOW) low++;
            if (value.getBand() == RiskBand.MODERATE) moderate++;
            if (value.getBand() == RiskBand.HIGH) high++;
        }
        if (count < minimumGroupSize) return null;
        return new AggregateWellbeingReport(count, low, moderate, high, total / count);
    }
}
