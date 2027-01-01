package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Personal dashboard model without display names or staff-ranking fields. */
public final class BurnoutDashboardSnapshot {
    private final RiskAssessment latest;
    private final RiskTrend trend;
    private final List<BurnoutRecommendation> recommendations;

    public BurnoutDashboardSnapshot(RiskAssessment latest, RiskTrend trend,
                                    List<BurnoutRecommendation> recommendations) {
        this.latest = latest;
        this.trend = trend;
        this.recommendations = Collections.unmodifiableList(
                new ArrayList<BurnoutRecommendation>(recommendations));
    }

    public RiskAssessment getLatest() { return latest; }
    public RiskTrend getTrend() { return trend; }
    public List<BurnoutRecommendation> getRecommendations() { return recommendations; }
}
