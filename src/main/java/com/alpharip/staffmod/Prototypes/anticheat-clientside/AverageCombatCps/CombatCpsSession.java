package com.alpharip.staffmod.averagecombatcps;
/** Caller-defined combat session; no game-state detection is performed here. */
public final class CombatCpsSession{
 private final String id;private final long startedAtMillis,endedAtMillis;private final CombatCpsSample sample;
 public CombatCpsSession(String id,long start,long end,CombatCpsSample sample){this.id=id;startedAtMillis=start;endedAtMillis=end;this.sample=sample;}
 public String getId(){return id;}public long getStartedAtMillis(){return startedAtMillis;}public long getEndedAtMillis(){return endedAtMillis;}public CombatCpsSample getSample(){return sample;}public long getElapsedMillis(){return endedAtMillis-startedAtMillis;}
}