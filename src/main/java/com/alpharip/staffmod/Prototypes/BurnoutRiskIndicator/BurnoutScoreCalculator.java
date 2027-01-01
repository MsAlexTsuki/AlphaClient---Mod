package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Deterministic weighted scoring over structured signals; no predictive model is used. */
public final class BurnoutScoreCalculator {
    public RiskAssessment calculate(BurnoutSubject subject, AssessmentPeriod period,
                                    List<BurnoutObservation> observations,
                                    RiskThresholds thresholds, long assessedAt) {
        Map<BurnoutSignalType, Double> latest = new EnumMap<BurnoutSignalType, Double>(BurnoutSignalType.class);
        for (BurnoutObservation observation : observations) {
            if (observation.getObservedAt() >= period.getStart()
                    && observation.getObservedAt() <= period.getEnd()) {
                Double current = latest.get(observation.getType());
                if (current == null || observation.getValue() > current.doubleValue()) {
                    latest.put(observation.getType(), observation.getValue());
                }
            }
        }

        List<RiskFactor> factors = new ArrayList<RiskFactor>();
        double total = 0.0D;
        for (Map.Entry<BurnoutSignalType, Double> entry : latest.entrySet()) {
            double limit = thresholdFor(entry.getKey(), thresholds);
            double score = entry.getKey() == BurnoutSignalType.SELF_REPORTED_STRESS
                    ? Math.max(0.0D, (entry.getValue() - 1.0D) / 4.0D * 100.0D)
                    : Math.min(100.0D, entry.getValue() / limit * 100.0D);
            total += score;
            factors.add(new RiskFactor(entry.getKey(), entry.getValue(), score,
                    explanation(entry.getKey(), entry.getValue(), limit)));
        }

        int distinct = latest.size();
        if (distinct < thresholds.getMinimumDistinctSignals()) {
            return new RiskAssessment(subject, period, RiskBand.INSUFFICIENT_DATA,
                    0.0D, factors, distinct, assessedAt);
        }
        double score = factors.isEmpty() ? 0.0D : total / factors.size();
        RiskBand band = score >= thresholds.getHighScore() ? RiskBand.HIGH
                : score >= thresholds.getModerateScore() ? RiskBand.MODERATE : RiskBand.LOW;
        return new RiskAssessment(subject, period, band, score, factors, distinct, assessedAt);
    }

    private double thresholdFor(BurnoutSignalType type, RiskThresholds thresholds) {
        switch (type) {
            case WEEKLY_HOURS: return thresholds.getWeeklyHours();
            case CONSECUTIVE_DAYS: return thresholds.getConsecutiveDays();
            case NIGHT_SHIFTS: return thresholds.getNightShifts();
            case MISSED_BREAKS: return thresholds.getMissedBreaks();
            case SELF_REPORTED_STRESS: return 5.0D;
            default: throw new IllegalArgumentException("Unsupported signal type.");
        }
    }

    private String explanation(BurnoutSignalType type, double value, double limit) {
        if (type == BurnoutSignalType.SELF_REPORTED_STRESS) {
            return "Optional self-reported stress rating on a 1-5 scale.";
        }
        return type.name() + " observed at " + value + " against configured reference " + limit + ".";
    }
}
