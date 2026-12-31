package com.alpharip.staffmod.clickrhythmanalyzer;
/** One histogram bucket with explicit upper-edge inclusion metadata. */
public final class RhythmBucket {
 private final double lowerMillis,upperMillis;private final int count;private final boolean includesUpperBound;
 public RhythmBucket(double lower,double upper,int count,boolean includesUpper){lowerMillis=lower;upperMillis=upper;this.count=count;includesUpperBound=includesUpper;}
 public double getLowerMillis(){return lowerMillis;} public double getUpperMillis(){return upperMillis;} public int getCount(){return count;} public boolean includesUpperBound(){return includesUpperBound;}
}
