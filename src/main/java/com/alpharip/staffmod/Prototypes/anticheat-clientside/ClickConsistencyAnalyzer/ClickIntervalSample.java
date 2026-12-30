package com.alpharip.staffmod.clickconsistencianalyzer;

/** Elapsed milliseconds between two adjacent supplied click timestamps. */
public final class ClickIntervalSample {
 private final int fromIndex,toIndex;private final long durationMillis;
 public ClickIntervalSample(int fromIndex,int toIndex,long durationMillis){this.fromIndex=fromIndex;this.toIndex=toIndex;this.durationMillis=durationMillis;}
 public int getFromIndex(){return fromIndex;}public int getToIndex(){return toIndex;}public long getDurationMillis(){return durationMillis;}
 public double getCps(){return durationMillis<=0L?0.0D:1000.0D/durationMillis;}
}
