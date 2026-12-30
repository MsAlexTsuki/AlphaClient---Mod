package com.alpharip.staffmod.clickconsistencianalyzer;

/** Whole-session descriptive timing statistics. */
public final class ClickConsistencyStatistics {
 private final int clickCount,intervalCount;private final long elapsedMillis;private final double averageCps;
 public ClickConsistencyStatistics(int clicks,int intervals,long elapsed,double cps){clickCount=clicks;intervalCount=intervals;elapsedMillis=elapsed;averageCps=cps;}
 public int getClickCount(){return clickCount;}public int getIntervalCount(){return intervalCount;}public long getElapsedMillis(){return elapsedMillis;}public double getAverageCps(){return averageCps;}
}
