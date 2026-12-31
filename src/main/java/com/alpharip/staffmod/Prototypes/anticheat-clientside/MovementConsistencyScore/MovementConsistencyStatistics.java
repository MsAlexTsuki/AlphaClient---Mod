package com.alpharip.staffmod.staffops.ideas;

/** Immutable descriptive measures; no universal consistency score is implied. */
public final class MovementConsistencyStatistics {
    private final int count;
    private final double mean, minimum, maximum, median, variance, standardDeviation;
    private final double meanAbsoluteDeviation, coefficientOfVariation;
    private final int rising, falling, equal;
    public MovementConsistencyStatistics(int count, double mean, double minimum, double maximum,
            double median, double variance, double standardDeviation, double meanAbsoluteDeviation,
            double coefficientOfVariation, int rising, int falling, int equal) {
        this.count=count; this.mean=mean; this.minimum=minimum; this.maximum=maximum;
        this.median=median; this.variance=variance; this.standardDeviation=standardDeviation;
        this.meanAbsoluteDeviation=meanAbsoluteDeviation; this.coefficientOfVariation=coefficientOfVariation;
        this.rising=rising; this.falling=falling; this.equal=equal;
    }
    public int getCount(){return count;} public double getMean(){return mean;}
    public double getMinimum(){return minimum;} public double getMaximum(){return maximum;}
    public double getMedian(){return median;} public double getVariance(){return variance;}
    public double getStandardDeviation(){return standardDeviation;}
    public double getMeanAbsoluteDeviation(){return meanAbsoluteDeviation;}
    public double getCoefficientOfVariation(){return coefficientOfVariation;}
    public int getRisingTransitions(){return rising;} public int getFallingTransitions(){return falling;}
    public int getEqualTransitions(){return equal;}
}
