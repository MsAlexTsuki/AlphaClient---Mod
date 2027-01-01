package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

/** Immutable aggregate agreement statistics. */
public final class CalibrationAgreementSummary {
    private final int valid, invalid;
    private final double mean, median, minimum;
    public CalibrationAgreementSummary(int valid, int invalid, double mean, double median, double minimum) {
        this.valid = valid; this.invalid = invalid; this.mean = mean; this.median = median; this.minimum = minimum;
    }
    public int getValidAssessments() { return valid; }
    public int getInvalidAssessments() { return invalid; }
    public double getMeanAgreement() { return mean; }
    public double getMedianAgreement() { return median; }
    public double getMinimumAgreement() { return minimum; }
}