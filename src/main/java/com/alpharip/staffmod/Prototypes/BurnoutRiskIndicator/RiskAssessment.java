package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable, explainable assessment snapshot. It must not be used for discipline or diagnosis. */
public final class RiskAssessment {
    private final BurnoutSubject subject;
    private final AssessmentPeriod period;
    private final RiskBand band;
    private final double score;
    private final List<RiskFactor> factors;
    private final int distinctSignals;
    private final long assessedAt;

    public RiskAssessment(BurnoutSubject subject, AssessmentPeriod period, RiskBand band,
                          double score, List<RiskFactor> factors, int distinctSignals, long assessedAt) {
        if (subject == null || period == null || band == null || Double.isNaN(score)
                || score < 0.0D || score > 100.0D || factors == null
                || distinctSignals < 0 || assessedAt < 0L) {
            throw new IllegalArgumentException("Invalid assessment.");
        }
        this.subject = subject;
        this.period = period;
        this.band = band;
        this.score = score;
        this.factors = Collections.unmodifiableList(new ArrayList<RiskFactor>(factors));
        this.distinctSignals = distinctSignals;
        this.assessedAt = assessedAt;
    }

    public BurnoutSubject getSubject() { return subject; }
    public AssessmentPeriod getPeriod() { return period; }
    public RiskBand getBand() { return band; }
    public double getScore() { return score; }
    public List<RiskFactor> getFactors() { return factors; }
    public int getDistinctSignals() { return distinctSignals; }
    public long getAssessedAt() { return assessedAt; }
}
