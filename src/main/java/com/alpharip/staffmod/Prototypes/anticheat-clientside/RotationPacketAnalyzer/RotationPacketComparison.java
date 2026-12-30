package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
/** Descriptive comparison between two analyses. */
public final class RotationPacketComparison {
 private final int firstCount,secondCount;private final double yawMeanDelta,pitchMeanDelta;
 public RotationPacketComparison(RotationPacketAnalysis a,RotationPacketAnalysis b){firstCount=a.getObservations().size();secondCount=b.getObservations().size();yawMeanDelta=b.getYaw().mean-a.getYaw().mean;pitchMeanDelta=b.getPitch().mean-a.getPitch().mean;}
 public int getFirstCount(){return firstCount;}public int getSecondCount(){return secondCount;}public double getYawMeanDelta(){return yawMeanDelta;}public double getPitchMeanDelta(){return pitchMeanDelta;}
}