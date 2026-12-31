package com.alpharip.staffmod.clickrhythmanalyzer;
/** Elapsed-time interval between two adjacent timestamps. */
public final class RhythmInterval {
 private final int index;private final long startMillis,endMillis,durationMillis;
 public RhythmInterval(int index,long start,long end){this.index=index;startMillis=start;endMillis=end;durationMillis=end-start;}
 public int getIndex(){return index;} public long getStartMillis(){return startMillis;} public long getEndMillis(){return endMillis;} public long getDurationMillis(){return durationMillis;}
}
