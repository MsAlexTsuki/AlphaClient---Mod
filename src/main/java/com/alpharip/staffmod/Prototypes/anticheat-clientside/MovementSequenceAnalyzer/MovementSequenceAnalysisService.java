package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Validation and analysis facade with injectable collaborators. */
public final class MovementSequenceAnalysisService {
 private final MovementSequenceValidator validator;private final MovementSequenceAnalysisEngine engine;
 public MovementSequenceAnalysisService(){this(new MovementSequenceValidator(),new MovementSequenceAnalysisEngine());}
 public MovementSequenceAnalysisService(MovementSequenceValidator validator,MovementSequenceAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public MovementSequenceAnalysisResult analyze(MovementSequenceSnapshot snapshot,MovementSequenceSettings settings){MovementSequenceValidation v=validator.validate(snapshot,settings);return new MovementSequenceAnalysisResult(v,v.isValid()?engine.analyze(snapshot,settings):null);}
}