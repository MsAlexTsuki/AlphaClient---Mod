package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Configurable workload thresholds and minimum evidence requirements. */
public final class RiskThresholds {
    private final double weeklyHours;
    private final double consecutiveDays;
    private final double nightShifts;
    private final double missedBreaks;
    private final double moderateScore;
    private final double highScore;
    private final int minimumDistinctSignals;

    public RiskThresholds(double weeklyHours, double consecutiveDays, double nightShifts,
                          double missedBreaks, double moderateScore, double highScore,
                          int minimumDistinctSignals) {
        this.weeklyHours = weeklyHours;
        this.consecutiveDays = consecutiveDays;
        this.nightShifts = nightShifts;
        this.missedBreaks = missedBreaks;
        this.moderateScore = moderateScore;
        this.highScore = highScore;
        this.minimumDistinctSignals = minimumDistinctSignals;
    }

    public static RiskThresholds defaults() {
        return new RiskThresholds(45.0D, 6.0D, 3.0D, 3.0D, 35.0D, 65.0D, 2);
    }

    public double getWeeklyHours() { return weeklyHours; }
    public double getConsecutiveDays() { return consecutiveDays; }
    public double getNightShifts() { return nightShifts; }
    public double getMissedBreaks() { return missedBreaks; }
    public double getModerateScore() { return moderateScore; }
    public double getHighScore() { return highScore; }
    public int getMinimumDistinctSignals() { return minimumDistinctSignals; }
}
