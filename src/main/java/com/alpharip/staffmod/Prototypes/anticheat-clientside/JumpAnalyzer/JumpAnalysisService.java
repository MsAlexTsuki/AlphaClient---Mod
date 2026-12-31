package com.alpharip.staffmod.staffops.ideas;

/** Coordinates structural validation and descriptive jump analysis. */
public final class JumpAnalysisService {
 private final JumpValidator validator;private final JumpAnalysisEngine engine;private final JumpAnalysisSettings settings;
 public JumpAnalysisService(JumpValidator validator,JumpAnalysisEngine engine,JumpAnalysisSettings settings){this.validator=validator;this.engine=engine;this.settings=settings;}
 public static JumpAnalysisService createDefault(){return new JumpAnalysisService(new JumpValidator(),new JumpAnalysisEngine(),new JumpAnalysisSettings());}
 public JumpAnalysisResult analyze(JumpSnapshot snapshot){JumpValidation v=validator.validate(snapshot,settings);return new JumpAnalysisResult(v,v.isValid()?engine.analyze(snapshot):null);}
}
