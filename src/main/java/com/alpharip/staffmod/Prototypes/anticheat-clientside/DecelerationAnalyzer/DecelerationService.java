package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
import java.util.List;
/** Coordinates validation and discrete sequence analysis. */
public final class DecelerationService {
 private final DecelerationEngine engine=new DecelerationEngine();
 public DecelerationAnalysis analyze(List<Double> observations,DecelerationSettings settings){return engine.analyze(observations,settings);}
}
