package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Compares the two newest assessments for one subject. */
public final class RiskTrendAnalyzer {
    public RiskTrend analyze(List<RiskAssessment> assessments) {
        List<RiskAssessment> ordered = new ArrayList<RiskAssessment>(assessments);
        Collections.sort(ordered, Comparator.comparingLong(RiskAssessment::getAssessedAt));
        if (ordered.size() < 2) return null;
        RiskAssessment previous = ordered.get(ordered.size() - 2);
        RiskAssessment current = ordered.get(ordered.size() - 1);
        if (previous.getBand() == RiskBand.INSUFFICIENT_DATA
                || current.getBand() == RiskBand.INSUFFICIENT_DATA) return null;
        return new RiskTrend(previous.getScore(), current.getScore());
    }
}
