package com.alpharip.staffmod.averagecombatcps;
/** Optional history filter by result classification and minimum session count. */
public final class CombatCpsQuery{
 private final CombatCpsClassification classification;private final Integer minimumSessions;
 public CombatCpsQuery(CombatCpsClassification c,Integer n){classification=c;minimumSessions=n;}
 public CombatCpsClassification getClassification(){return classification;}public Integer getMinimumSessions(){return minimumSessions;}
}