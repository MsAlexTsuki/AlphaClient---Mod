package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Pairwise speed-change observation; deceleration is a positive rate of speed loss. */
public final class AimDecelerationObservation {
 private final AimVelocitySample previous,current; private final double elapsedSeconds,previousSpeed,currentSpeed,speedDelta,decelerationRate;
 private final AimDecelerationType type;
 public AimDecelerationObservation(AimVelocitySample previous,AimVelocitySample current,double steadyDelta){
  if(previous==null||current==null||!previous.getSourceId().equals(current.getSourceId())||current.getTimestampMillis()<=previous.getTimestampMillis()||Double.isNaN(steadyDelta)||Double.isInfinite(steadyDelta)||steadyDelta<0)throw new IllegalArgumentException("Invalid sample pair");
  this.previous=previous;this.current=current;elapsedSeconds=(current.getTimestampMillis()-previous.getTimestampMillis())/1000.0D;
  previousSpeed=previous.getSpeed();currentSpeed=current.getSpeed();speedDelta=currentSpeed-previousSpeed;
  decelerationRate=(previousSpeed-currentSpeed)/elapsedSeconds;
  type=speedDelta < -steadyDelta?AimDecelerationType.DECELERATING:(speedDelta>steadyDelta?AimDecelerationType.ACCELERATING:AimDecelerationType.STEADY);
 }
 public AimVelocitySample getPrevious(){return previous;} public AimVelocitySample getCurrent(){return current;}
 public double getElapsedSeconds(){return elapsedSeconds;} public double getPreviousSpeed(){return previousSpeed;} public double getCurrentSpeed(){return currentSpeed;}
 public double getSpeedDelta(){return speedDelta;} public double getDecelerationRate(){return decelerationRate;} public AimDecelerationType getType(){return type;}
}