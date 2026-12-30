package com.alpharip.staffmod.clickburstanalyzer;

/** Session-level totals. */
public final class ClickBurstStatistics {
 private final int clicks,intervals; private final long elapsed; private final double cps;
 public ClickBurstStatistics(int clicks,int intervals,long elapsed,double cps){this.clicks=clicks;this.intervals=intervals;this.elapsed=elapsed;this.cps=cps;}
 public int getClickCount(){return clicks;} public int getIntervalCount(){return intervals;} public long getElapsedMillis(){return elapsed;} public double getAverageCps(){return cps;}
}
