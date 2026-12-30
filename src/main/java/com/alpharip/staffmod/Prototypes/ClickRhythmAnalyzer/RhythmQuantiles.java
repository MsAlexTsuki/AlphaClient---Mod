package com.alpharip.staffmod.clickrhythmanalyzer;
/** Interpolated interval quartiles and interquartile range. */
public final class RhythmQuantiles {
 private final double minimum,firstQuartile,median,thirdQuartile,maximum;
 public RhythmQuantiles(double min,double q1,double median,double q3,double max){minimum=min;firstQuartile=q1;this.median=median;thirdQuartile=q3;maximum=max;}
 public double getMinimum(){return minimum;} public double getFirstQuartile(){return firstQuartile;} public double getMedian(){return median;} public double getThirdQuartile(){return thirdQuartile;} public double getMaximum(){return maximum;} public double getInterquartileRange(){return thirdQuartile-firstQuartile;}
}
