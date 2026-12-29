package com.alpharip.staffmod.averagecombatcps;
/** Immutable click count and CPS measurement for a caller-defined time bucket. */
public final class CombatCpsTimelinePoint{
 private final long bucketStartMillis,clicks,durationMillis;private final double cps;
 public CombatCpsTimelinePoint(long start,long clicks,long duration){bucketStartMillis=start;this.clicks=clicks;durationMillis=duration;cps=duration<=0?0:clicks*1000.0D/duration;}
 public long getBucketStartMillis(){return bucketStartMillis;}public long getClicks(){return clicks;}public long getDurationMillis(){return durationMillis;}public double getCps(){return cps;}
}