package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathSettings {
 private final int maximumPaths,maximumPoints;private final long minimumSegmentMillis;private final double unitsPerSecond;private final boolean smooth;
 public CameraPathSettings(int maximumPaths,int maximumPoints,long minimumSegmentMillis,double unitsPerSecond,boolean smooth){
  if(maximumPaths<1||maximumPoints<2||minimumSegmentMillis<1||!finite(unitsPerSecond)||unitsPerSecond<=0)throw new IllegalArgumentException("Invalid settings.");
  this.maximumPaths=maximumPaths;this.maximumPoints=maximumPoints;this.minimumSegmentMillis=minimumSegmentMillis;this.unitsPerSecond=unitsPerSecond;this.smooth=smooth;
 }
 public static CameraPathSettings defaults(){return new CameraPathSettings(128,500,100,4.0,true);}
 public int getMaximumPaths(){return maximumPaths;}public int getMaximumPoints(){return maximumPoints;}
 public long getMinimumSegmentMillis(){return minimumSegmentMillis;}public double getUnitsPerSecond(){return unitsPerSecond;}public boolean isSmooth(){return smooth;}
 private static boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
}