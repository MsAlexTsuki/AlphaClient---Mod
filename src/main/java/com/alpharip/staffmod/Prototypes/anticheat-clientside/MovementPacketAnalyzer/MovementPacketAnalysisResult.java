package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
/** Validation plus optional statistics. */
public final class MovementPacketAnalysisResult {
 private final MovementPacketValidation validation; private final MovementPacketStatistics statistics;
 public MovementPacketAnalysisResult(MovementPacketValidation v,MovementPacketStatistics s){validation=v;statistics=s;}
 public MovementPacketValidation getValidation(){return validation;}
 public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}
 public MovementPacketStatistics getStatistics(){return statistics;}
}