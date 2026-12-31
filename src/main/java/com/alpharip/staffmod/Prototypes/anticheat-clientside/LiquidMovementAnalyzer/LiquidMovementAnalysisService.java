package com.alpharip.staffmod.staffops.ideas;
public final class LiquidMovementAnalysisService {
 private final LiquidMovementValidator validator;private final LiquidMovementAnalysisEngine engine;private final LiquidMovementSettings settings;
 public LiquidMovementAnalysisService(){this(new LiquidMovementValidator(),new LiquidMovementAnalysisEngine(),new LiquidMovementSettings());}
 public LiquidMovementAnalysisService(LiquidMovementValidator validator,LiquidMovementAnalysisEngine engine,LiquidMovementSettings settings){this.validator=validator;this.engine=engine;this.settings=settings;}
 public LiquidMovementAnalysisResult analyze(LiquidMovementSnapshot snapshot){LiquidMovementValidation v=validator.validate(snapshot,settings);return new LiquidMovementAnalysisResult(v,v.isValid()?engine.analyze(snapshot):null);}
}