package com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator;
public final class HitDelayAnalysisService {
 private final HitDelayAnalysisEngine engine=new HitDelayAnalysisEngine();
 public HitDelayAnalysisResult analyze(HitDelaySnapshot snapshot){return engine.analyze(snapshot);}
}