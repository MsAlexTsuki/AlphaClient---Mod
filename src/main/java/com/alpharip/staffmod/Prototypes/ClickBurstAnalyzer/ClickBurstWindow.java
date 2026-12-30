package com.alpharip.staffmod.clickburstanalyzer;

/** One qualifying high-rate interval window; not a cheat verdict. */
public final class ClickBurstWindow {
 private final int startIndex,endIndex,count; private final long start,end; private final double cps;
 public ClickBurstWindow(int si,int ei,int count,long start,long end,double cps){startIndex=si;endIndex=ei;this.count=count;this.start=start;this.end=end;this.cps=cps;}
 public int getStartIndex(){return startIndex;} public int getEndIndex(){return endIndex;} public int getClickCount(){return count;} public long getStartMillis(){return start;} public long getEndMillis(){return end;} public long getDurationMillis(){return Math.max(0L,end-start);} public double getCps(){return cps;}
}
