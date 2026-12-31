package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalTrendPoint {
 private final long periodStartMillis;private final AppealReversalStatistics statistics;
 public AppealReversalTrendPoint(long t,AppealReversalStatistics s){periodStartMillis=t;statistics=s;}
 public long getPeriodStartMillis(){return periodStartMillis;}public AppealReversalStatistics getStatistics(){return statistics;}
}