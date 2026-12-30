package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
/** Coordinates validation and descriptive movement-packet analysis. */
public final class MovementPacketAnalysisService {
 private final MovementPacketValidator validator; private final MovementPacketAnalysisEngine engine;
 public MovementPacketAnalysisService(){this(new MovementPacketValidator(),new MovementPacketAnalysisEngine());}
 public MovementPacketAnalysisService(MovementPacketValidator v,MovementPacketAnalysisEngine e){if(v==null||e==null)throw new IllegalArgumentException("Dependencies are required.");validator=v;engine=e;}
 public MovementPacketAnalysisResult analyze(MovementPacketSnapshot snapshot,MovementPacketSettings settings){
  MovementPacketValidation result=validator.validate(snapshot,settings);
  return new MovementPacketAnalysisResult(result,result.isValid()?engine.analyze(snapshot):null);
 }
}