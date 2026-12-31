package com.alpharip.staffmod.clickintervalanalyzer;
public final class ClickIntervalQuantiles {
 private final double minimum,firstQuartile,median,thirdQuartile,maximum;
 public ClickIntervalQuantiles(double minimum,double firstQuartile,double median,double thirdQuartile,double maximum){this.minimum=minimum;this.firstQuartile=firstQuartile;this.median=median;this.thirdQuartile=thirdQuartile;this.maximum=maximum;}
 public double getMinimum(){return minimum;} public double getFirstQuartile(){return firstQuartile;} public double getMedian(){return median;} public double getThirdQuartile(){return thirdQuartile;} public double getMaximum(){return maximum;} public double getInterquartileRange(){return thirdQuartile-firstQuartile;}
}