package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** One explainable signal contribution to an assessment. */
public final class RiskFactor {
    private final BurnoutSignalType type;
    private final double observedValue;
    private final double score;
    private final String explanation;

    public RiskFactor(BurnoutSignalType type, double observedValue, double score, String explanation) {
        if (type == null || Double.isNaN(score) || score < 0.0D || score > 100.0D
                || explanation == null) throw new IllegalArgumentException("Invalid risk factor.");
        this.type = type;
        this.observedValue = observedValue;
        this.score = score;
        this.explanation = explanation;
    }

    public BurnoutSignalType getType() { return type; }
    public double getObservedValue() { return observedValue; }
    public double getScore() { return score; }
    public String getExplanation() { return explanation; }
}
