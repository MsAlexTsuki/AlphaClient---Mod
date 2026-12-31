package com.alpharip.staffmod.clickburstanalyzer;

/** Count of clicks in a half-open timeline bucket. */
public final class ClickBurstDistributionBucket {
 private final long start,end; private final int count;
 public ClickBurstDistributionBucket(long start,long end,int count){this.start=start;this.end=end;this.count=count;}
 public long getStartMillis(){return start;} public long getEndMillis(){return end;} public int getClickCount(){return count;}
}
