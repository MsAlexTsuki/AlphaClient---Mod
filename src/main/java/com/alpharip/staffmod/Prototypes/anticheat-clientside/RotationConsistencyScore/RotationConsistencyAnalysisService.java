package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
public final class RotationConsistencyAnalysisService {
 private final RotationConsistencyValidator validator;private final RotationConsistencyAnalysisEngine engine;
 public RotationConsistencyAnalysisService(){this(new RotationConsistencyValidator(),new RotationConsistencyAnalysisEngine());}
 public RotationConsistencyAnalysisService(RotationConsistencyValidator v,RotationConsistencyAnalysisEngine e){if(v==null||e==null)throw new IllegalArgumentException("Collaborators are required.");validator=v;engine=e;}
 public RotationConsistencyResult analyze(RotationConsistencySnapshot snapshot,RotationConsistencySettings settings){return engine.analyze(snapshot,validator.validate(snapshot,settings));}
}