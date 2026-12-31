package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
/** Validation and optional descriptive profile. */
public final class MovementPatternAnalysisResult {
 private final MovementPatternValidation validation;private final MovementPatternProfile profile;
 public MovementPatternAnalysisResult(MovementPatternValidation validation,MovementPatternProfile profile){this.validation=validation;this.profile=profile;}
 public MovementPatternValidation getValidation(){return validation;}public boolean hasProfile(){return validation!=null&&validation.isValid()&&profile!=null;}public MovementPatternProfile getProfile(){return profile;}
}