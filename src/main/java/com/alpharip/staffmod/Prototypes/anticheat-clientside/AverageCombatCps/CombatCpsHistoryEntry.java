package com.alpharip.staffmod.averagecombatcps;
/** Timestamped record of a completed aggregate analysis. */
public final class CombatCpsHistoryEntry{
 private final long recordedAtMillis;private final CombatCpsResult result;
 public CombatCpsHistoryEntry(long at,CombatCpsResult r){recordedAtMillis=at;result=r;}
 public long getRecordedAtMillis(){return recordedAtMillis;}public CombatCpsResult getResult(){return result;}
}