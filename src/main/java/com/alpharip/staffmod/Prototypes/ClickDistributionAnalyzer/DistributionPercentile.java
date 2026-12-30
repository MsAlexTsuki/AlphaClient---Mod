package com.alpharip.staffmod.clickdistributionanalyzer;

/** One percentile position and its interpolated value. */
public final class DistributionPercentile {private final double percentile,value;public DistributionPercentile(double p,double v){percentile=p;value=v;}public double getPercentile(){return percentile;}public double getValue(){return value;}}
