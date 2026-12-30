package com.alpharip.staffmod.staffops.ideas;

/** Coordinates structural validation and descriptive analysis. */
public final class KnockbackMovementAnalysisService {private final KnockbackMovementValidator validator;private final KnockbackMovementAnalysisEngine engine;private final KnockbackMovementSettings settings;
 public KnockbackMovementAnalysisService(KnockbackMovementValidator validator,KnockbackMovementAnalysisEngine engine,KnockbackMovementSettings settings){this.validator=validator;this.engine=engine;this.settings=settings;}
 public static KnockbackMovementAnalysisService createDefault(){return new KnockbackMovementAnalysisService(new KnockbackMovementValidator(),new KnockbackMovementAnalysisEngine(),new KnockbackMovementSettings());}
 public KnockbackMovementAnalysisResult analyze(KnockbackMovementSnapshot snapshot){KnockbackMovementValidation v=validator.validate(snapshot,settings);return new KnockbackMovementAnalysisResult(v,v.isValid()?engine.analyze(snapshot):null);}
}
