package com.alpharip.staffmod.averagecombatcps;
/** Immutable pair of caller-recorded combat click count and elapsed combat milliseconds. */
public final class CombatCpsSample{
 private final long clickCount,durationMillis;
 public CombatCpsSample(long clicks,long duration){clickCount=clicks;durationMillis=duration;}
 public long getClickCount(){return clickCount;}public long getDurationMillis(){return durationMillis;}
 public double getAverageCps(){return durationMillis<=0L?0.0D:clickCount*1000.0D/durationMillis;}
}