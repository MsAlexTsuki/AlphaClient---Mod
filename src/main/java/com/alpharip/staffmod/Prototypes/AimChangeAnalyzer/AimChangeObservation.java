package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Classified scalar change with its source and timestamp. */
public final class AimChangeObservation {
 private final AimChangeSample sample; private final AimChangeDirection direction; private final AimChangeClassification classification; private final double magnitude;
 public AimChangeObservation(AimChangeSample sample,double neutralThreshold){
  if(sample==null||Double.isNaN(neutralThreshold)||Double.isInfinite(neutralThreshold)||neutralThreshold<0)throw new IllegalArgumentException("Invalid observation input");
  this.sample=sample;double v=sample.getValue();this.magnitude=Math.abs(v);
  this.direction=v>0?AimChangeDirection.POSITIVE:(v<0?AimChangeDirection.NEGATIVE:AimChangeDirection.ZERO);
  this.classification=magnitude<=neutralThreshold?AimChangeClassification.NEUTRAL:(v>0?AimChangeClassification.POSITIVE_CHANGE:AimChangeClassification.NEGATIVE_CHANGE);
 }
 public AimChangeSample getSample(){return sample;} public AimChangeDirection getDirection(){return direction;}
 public AimChangeClassification getClassification(){return classification;} public double getMagnitude(){return magnitude;}
}