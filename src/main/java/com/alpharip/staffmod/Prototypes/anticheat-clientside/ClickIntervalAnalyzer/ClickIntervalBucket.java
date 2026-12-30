package com.alpharip.staffmod.clickintervalanalyzer;
public final class ClickIntervalBucket {
 private final double lowerMillis,upperMillis; private final int count; private final boolean includesUpperBound;
 public ClickIntervalBucket(double lower,double upper,int count,boolean includesUpper){this.lowerMillis=lower;this.upperMillis=upper;this.count=count;this.includesUpperBound=includesUpper;}
 public double getLowerMillis(){return lowerMillis;} public double getUpperMillis(){return upperMillis;} public int getCount(){return count;} public boolean includesUpperBound(){return includesUpperBound;}
}