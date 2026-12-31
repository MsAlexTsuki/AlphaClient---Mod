package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
/** Descriptive aggregate values; no threshold is judged as safe or unsafe. */
public final class DetectionThresholdProfileStatistics {
 private final int profileCount; private final double minimum,maximum,average; private final boolean hasValues;
 public DetectionThresholdProfileStatistics(int count,double min,double max,double average,boolean hasValues){profileCount=count;minimum=min;maximum=max;this.average=average;this.hasValues=hasValues;}
 public int getProfileCount(){return profileCount;} public boolean hasValues(){return hasValues;}
 public double getMinimum(){return minimum;} public double getMaximum(){return maximum;} public double getAverage(){return average;}
}
