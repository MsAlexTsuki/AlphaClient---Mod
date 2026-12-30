package com.alpharip.staffmod.averagecombatcps;
/** Compact immutable summary of one validated session. */
public final class CombatCpsSessionSummary{
 private final String id;private final long start,end,clicks;private final double cps;
 public CombatCpsSessionSummary(CombatCpsSession s){id=s.getId();start=s.getStartedAtMillis();end=s.getEndedAtMillis();clicks=s.getSample().getClickCount();cps=s.getSample().getAverageCps();}
 public String getId(){return id;}public long getStartedAtMillis(){return start;}public long getEndedAtMillis(){return end;}public long getClicks(){return clicks;}public double getAverageCps(){return cps;}
}