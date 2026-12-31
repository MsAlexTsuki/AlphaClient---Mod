package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
/** Inclusive optional numeric range for selecting observations. */
public final class MovementPatternQuery {
 private final Double minimum,maximum;
 public MovementPatternQuery(Double minimum,Double maximum){
  if(minimum!=null&&(Double.isNaN(minimum)||Double.isInfinite(minimum)))throw new IllegalArgumentException("Minimum must be finite.");
  if(maximum!=null&&(Double.isNaN(maximum)||Double.isInfinite(maximum)))throw new IllegalArgumentException("Maximum must be finite.");
  if(minimum!=null&&maximum!=null&&minimum>maximum)throw new IllegalArgumentException("Minimum exceeds maximum.");this.minimum=minimum;this.maximum=maximum;
 }
 public Double getMinimum(){return minimum;}public Double getMaximum(){return maximum;}
}