package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
/** Coordinates validation and profile generation. */
public final class MovementPatternAnalysisService {
 private final MovementPatternValidator validator;private final MovementPatternAnalysisEngine engine;
 public MovementPatternAnalysisService(){this(new MovementPatternValidator(),new MovementPatternAnalysisEngine());}
 public MovementPatternAnalysisService(MovementPatternValidator validator,MovementPatternAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public MovementPatternAnalysisResult analyze(MovementPatternSnapshot snapshot,MovementPatternSettings settings){MovementPatternValidation v=validator.validate(snapshot,settings);return new MovementPatternAnalysisResult(v,v.isValid()?engine.analyze(snapshot,settings):null);}
}