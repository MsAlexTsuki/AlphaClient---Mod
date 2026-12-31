package com.alpharip.staffmod.clickdistributionanalyzer;

/** Histogram interval; the final bucket includes its upper edge. */
public final class DistributionBucket {private final double lower,upper;private final int count;private final boolean includesUpper;public DistributionBucket(double l,double u,int c,boolean i){lower=l;upper=u;count=c;includesUpper=i;}public double getLowerBound(){return lower;}public double getUpperBound(){return upper;}public int getCount(){return count;}public boolean includesUpperBound(){return includesUpper;}}
