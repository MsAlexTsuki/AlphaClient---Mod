package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Produces practical workload suggestions, never medical advice or a diagnosis. */
public final class RecommendationEngine {
    public List<BurnoutRecommendation> recommend(RiskAssessment assessment) {
        List<BurnoutRecommendation> result = new ArrayList<BurnoutRecommendation>();
        if (assessment == null || assessment.getBand() == RiskBand.INSUFFICIENT_DATA) {
            result.add(new BurnoutRecommendation("MORE_DATA", "More information needed",
                    "No conclusion is available. Add only the optional workload data you consent to share."));
            return Collections.unmodifiableList(result);
        }
        for (RiskFactor factor : assessment.getFactors()) {
            if (factor.getScore() < 70.0D) continue;
            switch (factor.getType()) {
                case WEEKLY_HOURS:
                    result.add(new BurnoutRecommendation("REVIEW_HOURS", "Review weekly workload",
                            "Consider reducing or redistributing scheduled hours."));
                    break;
                case CONSECUTIVE_DAYS:
                    result.add(new BurnoutRecommendation("ADD_RECOVERY", "Review consecutive shifts",
                            "Consider adding recovery time between work periods."));
                    break;
                case NIGHT_SHIFTS:
                    result.add(new BurnoutRecommendation("REVIEW_NIGHTS", "Review night-shift rotation",
                            "Consider a more balanced rotation and adequate recovery."));
                    break;
                case MISSED_BREAKS:
                    result.add(new BurnoutRecommendation("PROTECT_BREAKS", "Protect break time",
                            "Review whether planned breaks can be taken reliably."));
                    break;
                case SELF_REPORTED_STRESS:
                    result.add(new BurnoutRecommendation("CHECK_IN", "Consider a supportive check-in",
                            "If useful, discuss workload or support needs with someone you trust."));
                    break;
                default:
                    break;
            }
        }
        if (assessment.getBand() == RiskBand.HIGH && result.isEmpty()) {
            result.add(new BurnoutRecommendation("REVIEW_SUPPORT", "Review available support",
                    "Consider a voluntary workload review and practical support options."));
        }
        return Collections.unmodifiableList(result);
    }
}
