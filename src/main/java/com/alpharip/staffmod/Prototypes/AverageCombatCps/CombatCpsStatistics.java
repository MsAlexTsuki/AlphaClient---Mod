package com.alpharip.staffmod.averagecombatcps;
/** Immutable aggregate statistics; overall CPS uses total clicks / total duration. */
public final class CombatCpsStatistics{
 private final int sessions;private final long clicks,duration,minClicks,maxClicks;private final double overall,meanSession,medianSession,minCps,maxCps;
 public CombatCpsStatistics(int n,long c,long d,long minC,long maxC,double o,double mean,double median,double min,double max){sessions=n;clicks=c;duration=d;minClicks=minC;maxClicks=maxC;overall=o;meanSession=mean;medianSession=median;minCps=min;maxCps=max;}
 public int getSessionCount(){return sessions;}public long getTotalClicks(){return clicks;}public long getTotalDurationMillis(){return duration;}public long getMinimumSessionClicks(){return minClicks;}public long getMaximumSessionClicks(){return maxClicks;}public double getOverallCps(){return overall;}public double getMeanSessionCps(){return meanSession;}public double getMedianSessionCps(){return medianSession;}public double getMinimumSessionCps(){return minCps;}public double getMaximumSessionCps(){return maxCps;}
}