package com.alpharip.staffmod.clickrhythmanalyzer;
/** Immutable operation result with optional analysis and validation details. */
public final class RhythmResult {
 private final RhythmResultCode code;private final String message;private final RhythmAnalysis analysis;private final RhythmValidationResult validation;
 public RhythmResult(RhythmResultCode c,String m,RhythmAnalysis a,RhythmValidationResult v){code=c;message=m;analysis=a;validation=v;}
 public RhythmResultCode getCode(){return code;} public String getMessage(){return message;} public RhythmAnalysis getAnalysis(){return analysis;} public RhythmValidationResult getValidation(){return validation;} public boolean isAccepted(){return code==RhythmResultCode.ACCEPTED;}
}
