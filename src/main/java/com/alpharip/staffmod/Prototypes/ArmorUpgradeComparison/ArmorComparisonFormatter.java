package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.Locale;
public final class ArmorComparisonFormatter {
    public String format(ArmorComparisonResult r){
        if(r==null)return "No comparison result.";
        if(r.getStatus()!=ArmorComparisonStatus.SUCCESS)return r.getMessage();
        return String.format(Locale.ROOT,"Current: %.2f | Candidate: %.2f | Difference: %+.2f | Recommendation: %s",
            r.getCurrentScore(),r.getCandidateScore(),r.getScoreDifference(),recommend(r).name());
    }
    public ArmorComparisonRecommendation recommend(ArmorComparisonResult r){
        if(r==null||r.getStatus()!=ArmorComparisonStatus.SUCCESS)return ArmorComparisonRecommendation.EQUIVALENT;
        if(r.getScoreDifference()>0.000001)return ArmorComparisonRecommendation.UPGRADE;
        if(r.getScoreDifference()<-0.000001)return ArmorComparisonRecommendation.DOWNGRADE;
        return ArmorComparisonRecommendation.EQUIVALENT;
    }
}