package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
/** Facade for configurable analysis of immutable observation snapshots. */
public final class IceMovementAnalysisService {
 private final IceMovementAnalysisEngine engine=new IceMovementAnalysisEngine();
 public IceMovementAnalysisResult analyze(IceMovementSnapshot snapshot){return analyze(snapshot,IceMovementAnalysisSettings.defaults());}
 public IceMovementAnalysisResult analyze(IceMovementSnapshot snapshot,IceMovementAnalysisSettings settings){return engine.analyze(snapshot,settings);}
}