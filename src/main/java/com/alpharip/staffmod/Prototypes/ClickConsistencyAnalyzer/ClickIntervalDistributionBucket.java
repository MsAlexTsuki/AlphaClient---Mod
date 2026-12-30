package com.alpharip.staffmod.clickconsistencianalyzer;

/** Interval count for one inclusive duration range. */
public final class ClickIntervalDistributionBucket {
 private final long lowerMillis,upperMillis;private final int count;
 public ClickIntervalDistributionBucket(long lower,long upper,int count){lowerMillis=lower;upperMillis=upper;this.count=count;}
 public long getLowerMillis(){return lowerMillis;}public long getUpperMillis(){return upperMillis;}public int getCount(){return count;}
}
