package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Immutable caller-supplied signed angular-velocity observation. */
public final class AimVelocitySample {
 private final String sourceId; private final long timestampMillis; private final double velocity;
 public AimVelocitySample(String sourceId,long timestampMillis,double velocity){this.sourceId=sourceId;this.timestampMillis=timestampMillis;this.velocity=velocity;}
 public String getSourceId(){return sourceId;} public long getTimestampMillis(){return timestampMillis;} public double getVelocity(){return velocity;}
 public double getSpeed(){return Math.abs(velocity);}
}