package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Change between two assessments; positive score delta means the indicator increased. */
public final class RiskTrend {
    private final double previousScore;
    private final double currentScore;
    private final double delta;

    public RiskTrend(double previousScore, double currentScore) {
        this.previousScore = previousScore;
        this.currentScore = currentScore;
        this.delta = currentScore - previousScore;
    }

    public double getPreviousScore() { return previousScore; }
    public double getCurrentScore() { return currentScore; }
    public double getDelta() { return delta; }
    public boolean isIncreasing() { return delta > 0.0D; }
}
