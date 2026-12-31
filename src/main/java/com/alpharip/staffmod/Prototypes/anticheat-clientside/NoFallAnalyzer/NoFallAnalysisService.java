package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Validation and analysis orchestration with injectable collaborators. */
public final class NoFallAnalysisService {
 private final NoFallValidator validator;private final NoFallAnalysisEngine engine;
 public NoFallAnalysisService(){this(new NoFallValidator(),new NoFallAnalysisEngine());}
 public NoFallAnalysisService(NoFallValidator validator,NoFallAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public NoFallAnalysisResult analyze(NoFallSnapshot snapshot,NoFallSettings settings){NoFallValidation v=validator.validate(snapshot,settings);return new NoFallAnalysisResult(v,v.isValid()?engine.analyze(snapshot,settings):null);}
}