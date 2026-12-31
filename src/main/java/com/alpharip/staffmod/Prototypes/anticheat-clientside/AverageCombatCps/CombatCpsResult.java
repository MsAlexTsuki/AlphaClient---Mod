package com.alpharip.staffmod.averagecombatcps;
/** Typed aggregate result with validation message and optional statistics. */
public final class CombatCpsResult{
 private final boolean valid;private final String message;private final CombatCpsClassification classification;private final CombatCpsStatistics statistics;
 public CombatCpsResult(boolean v,String m,CombatCpsClassification c,CombatCpsStatistics s){valid=v;message=m;classification=c;statistics=s;}
 public boolean isValid(){return valid;}public String getMessage(){return message;}public CombatCpsClassification getClassification(){return classification;}public CombatCpsStatistics getStatistics(){return statistics;}
}