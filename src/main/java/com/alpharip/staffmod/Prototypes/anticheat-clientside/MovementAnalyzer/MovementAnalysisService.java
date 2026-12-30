package com.alpharip.staffmod.staffops.ideas;
public final class MovementAnalysisService {
 private final MovementValidator validator;private final MovementAnalysisEngine engine;private final MovementSettings settings;
 public MovementAnalysisService(){this(new MovementValidator(),new MovementAnalysisEngine(),new MovementSettings());}
 public MovementAnalysisService(MovementValidator v,MovementAnalysisEngine e,MovementSettings s){validator=v;engine=e;settings=s;}
 public MovementAnalysisResult analyze(MovementSnapshot snapshot){MovementValidation validation=validator.validate(snapshot,settings);return engine.analyze(snapshot==null?new MovementSnapshot(null):snapshot,validation);}
}