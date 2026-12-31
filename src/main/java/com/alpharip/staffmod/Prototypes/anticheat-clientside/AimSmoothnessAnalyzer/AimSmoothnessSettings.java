package com.alpharip.staffmod.aimsmoothnessanalyzer;
public final class AimSmoothnessSettings {private final int maxSamples;private final double tolerance;
 public AimSmoothnessSettings(int m,double t){maxSamples=Math.max(2,Math.min(100000,m));tolerance=Double.isNaN(t)||Double.isInfinite(t)?0:Math.max(0,t);}
 public static AimSmoothnessSettings defaults(){return new AimSmoothnessSettings(2048,0.000001D);}
 public int getMaxSamples(){return maxSamples;}public double getTolerance(){return tolerance;}}