package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
public final class RotationAnalysisService {
 private final RotationValidator validator;private final RotationAnalysisEngine engine;
 public RotationAnalysisService(){this(new RotationValidator(),new RotationAnalysisEngine());}
 public RotationAnalysisService(RotationValidator validator,RotationAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Collaborators are required.");this.validator=validator;this.engine=engine;}
 public RotationAnalysisResult analyze(RotationSnapshot snapshot,RotationAnalysisSettings settings){RotationValidationResult v=validator.validate(snapshot,settings);return engine.analyze(snapshot,settings,v);}
}