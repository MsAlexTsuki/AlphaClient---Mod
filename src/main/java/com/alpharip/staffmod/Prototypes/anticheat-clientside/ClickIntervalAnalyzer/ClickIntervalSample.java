package com.alpharip.staffmod.clickintervalanalyzer;
/** One elapsed duration between adjacent supplied timestamps. */
public final class ClickIntervalSample {
 private final int startIndex,endIndex; private final long startMillis,endMillis,durationMillis;
 public ClickIntervalSample(int startIndex,long startMillis,long endMillis){this.startIndex=startIndex;this.endIndex=startIndex+1;this.startMillis=startMillis;this.endMillis=endMillis;this.durationMillis=endMillis-startMillis;}
 public int getStartIndex(){return startIndex;} public int getEndIndex(){return endIndex;} public long getStartMillis(){return startMillis;} public long getEndMillis(){return endMillis;} public long getDurationMillis(){return durationMillis;}
}