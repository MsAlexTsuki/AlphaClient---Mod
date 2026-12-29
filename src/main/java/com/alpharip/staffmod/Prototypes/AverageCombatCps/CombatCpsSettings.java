package com.alpharip.staffmod.averagecombatcps;
/** Immutable analysis bounds and local history settings. */
public final class CombatCpsSettings{
 private final long minimumDurationMillis;private final int minimumSessions,historyLimit;
 public CombatCpsSettings(long duration,int sessions,int history){minimumDurationMillis=duration;minimumSessions=sessions;historyLimit=history;}
 public static CombatCpsSettings defaults(){return new CombatCpsSettings(1000L,1,100);}
 public long getMinimumDurationMillis(){return minimumDurationMillis;}public int getMinimumSessions(){return minimumSessions;}public int getHistoryLimit(){return historyLimit;}
}