package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Optional inclusive value bounds and adjacent-step magnitude bounds. */
public final class MovementSequenceQuery {
 private final Double minimum,maximum,minimumStep,maximumStep;
 public MovementSequenceQuery(Double minimum,Double maximum,Double minimumStep,Double maximumStep){
  check(minimum,"Minimum");check(maximum,"Maximum");check(minimumStep,"Minimum step");check(maximumStep,"Maximum step");
  if(minimum!=null&&maximum!=null&&minimum>maximum)throw new IllegalArgumentException("Minimum exceeds maximum.");
  if(minimumStep!=null&&minimumStep<0||maximumStep!=null&&maximumStep<0)throw new IllegalArgumentException("Step bounds cannot be negative.");
  if(minimumStep!=null&&maximumStep!=null&&minimumStep>maximumStep)throw new IllegalArgumentException("Minimum step exceeds maximum step.");
  this.minimum=minimum;this.maximum=maximum;this.minimumStep=minimumStep;this.maximumStep=maximumStep;
 }
 private static void check(Double v,String name){if(v!=null&&(Double.isNaN(v)||Double.isInfinite(v)))throw new IllegalArgumentException(name+" must be finite.");}
 public Double getMinimum(){return minimum;}public Double getMaximum(){return maximum;}public Double getMinimumStep(){return minimumStep;}public Double getMaximumStep(){return maximumStep;}
}