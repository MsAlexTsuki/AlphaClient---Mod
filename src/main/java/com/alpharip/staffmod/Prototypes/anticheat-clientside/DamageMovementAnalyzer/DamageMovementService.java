package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
import java.util.List;
/** Service facade for validation and descriptive sequence analysis. */
public final class DamageMovementService {
 private final DamageMovementEngine engine=new DamageMovementEngine();
 public DamageMovementAnalysis analyze(List<Double> samples,DamageMovementSettings settings){return engine.analyze(samples,settings);}
}
