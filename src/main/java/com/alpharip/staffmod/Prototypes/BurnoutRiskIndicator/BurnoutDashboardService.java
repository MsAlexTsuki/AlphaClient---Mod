package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.List;

/** Builds a private subject dashboard only after the host authorizes the requester. */
public final class BurnoutDashboardService {
    private final RiskAssessmentRepository assessments;
    private final BurnoutAccessAuthorizer authorizer;
    private final RiskTrendAnalyzer trends;
    private final RecommendationEngine recommendations;

    public BurnoutDashboardService(RiskAssessmentRepository assessments,
                                   BurnoutAccessAuthorizer authorizer,
                                   RiskTrendAnalyzer trends,
                                   RecommendationEngine recommendations) {
        this.assessments = assessments;
        this.authorizer = authorizer;
        this.trends = trends;
        this.recommendations = recommendations;
    }

    public BurnoutDashboardSnapshot get(String requesterId, BurnoutSubject subject) {
        if (!authorizer.canRead(requesterId, subject)) {
            throw new SecurityException("Access to this personal wellbeing data is denied.");
        }
        List<RiskAssessment> history = assessments.findBySubject(subject);
        if (history.isEmpty()) return new BurnoutDashboardSnapshot(null, null,
                java.util.Collections.<BurnoutRecommendation>emptyList());
        RiskAssessment latest = history.get(0);
        for (RiskAssessment candidate : history) {
            if (candidate.getAssessedAt() > latest.getAssessedAt()) latest = candidate;
        }
        return new BurnoutDashboardSnapshot(latest, trends.analyze(history),
                recommendations.recommend(latest));
    }
}
