package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
/** Configuration for sample-count and optional stability-based calibration. */
public final class DetectionCalibrationSettings {
 private final long minimumSamples; private final int maximumSamples; private final double maximumStandardDeviation;
 public DetectionCalibrationSettings(){this(30L,10000,-1.0D);}
 public DetectionCalibrationSettings(long minimumSamples,int maximumSamples,double maximumStandardDeviation){this.minimumSamples=minimumSamples;this.maximumSamples=maximumSamples;this.maximumStandardDeviation=maximumStandardDeviation;}
 public long getMinimumSamples(){return minimumSamples;} public int getMaximumSamples(){return maximumSamples;} public double getMaximumStandardDeviation(){return maximumStandardDeviation;}
 public boolean hasStabilityLimit(){return maximumStandardDeviation>=0.0D;}
}
