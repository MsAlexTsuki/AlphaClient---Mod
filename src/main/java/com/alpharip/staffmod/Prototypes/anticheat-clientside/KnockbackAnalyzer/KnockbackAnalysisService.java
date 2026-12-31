package com.alpharip.staffmod.staffops.ideas;

/** Coordinates validation and descriptive response analysis. */
public final class KnockbackAnalysisService {private final KnockbackValidator validator;private final KnockbackAnalysisEngine engine;private final KnockbackAnalysisSettings settings;
 public KnockbackAnalysisService(KnockbackValidator validator,KnockbackAnalysisEngine engine,KnockbackAnalysisSettings settings){this.validator=validator;this.engine=engine;this.settings=settings;}
 public static KnockbackAnalysisService createDefault(){return new KnockbackAnalysisService(new KnockbackValidator(),new KnockbackAnalysisEngine(),new KnockbackAnalysisSettings());}
 public KnockbackAnalysisResult analyze(KnockbackSnapshot snapshot){KnockbackValidation v=validator.validate(snapshot,settings);return new KnockbackAnalysisResult(v,v.isValid()?engine.analyze(snapshot):null);}
}
