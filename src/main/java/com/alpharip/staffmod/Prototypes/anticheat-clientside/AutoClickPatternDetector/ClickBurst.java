package com.alpharip.staffmod.autoclickpatterndetector;
/** Contiguous run of short intervals. */
public final class ClickBurst{
 private final int startIndex,count;private final long duration,min,max;
 public ClickBurst(int start,int count,long duration,long min,long max){startIndex=start;this.count=count;this.duration=duration;this.min=min;this.max=max;}
 public int getStartIndex(){return startIndex;}public int getCount(){return count;}public long getDurationMillis(){return duration;}public long getMinimumIntervalMillis(){return min;}public long getMaximumIntervalMillis(){return max;}
}