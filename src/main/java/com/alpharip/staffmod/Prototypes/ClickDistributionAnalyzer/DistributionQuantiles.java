package com.alpharip.staffmod.clickdistributionanalyzer;

/** Five-number summary and interquartile range. */
public final class DistributionQuantiles {private final double min,q1,median,q3,max;public DistributionQuantiles(double a,double b,double c,double d,double e){min=a;q1=b;median=c;q3=d;max=e;}public double getMinimum(){return min;}public double getQ1(){return q1;}public double getMedian(){return median;}public double getQ3(){return q3;}public double getMaximum(){return max;}public double getInterquartileRange(){return q3-q1;}}
