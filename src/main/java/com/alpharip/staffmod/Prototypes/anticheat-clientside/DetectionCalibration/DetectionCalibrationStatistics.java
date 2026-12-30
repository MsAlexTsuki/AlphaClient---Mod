package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
/** Immutable descriptive statistics for one calibration sample set. */
public final class DetectionCalibrationStatistics {
 private final long count; private final double minimum,maximum,mean,median,sampleStandardDeviation,variance;
 public DetectionCalibrationStatistics(long count,double minimum,double maximum,double mean,double median,double variance,double sampleStandardDeviation){this.count=count;this.minimum=minimum;this.maximum=maximum;this.mean=mean;this.median=median;this.variance=variance;this.sampleStandardDeviation=sampleStandardDeviation;}
 public long getCount(){return count;} public double getMinimum(){return minimum;} public double getMaximum(){return maximum;} public double getMean(){return mean;} public double getMedian(){return median;} public double getVariance(){return variance;} public double getSampleStandardDeviation(){return sampleStandardDeviation;}
}
