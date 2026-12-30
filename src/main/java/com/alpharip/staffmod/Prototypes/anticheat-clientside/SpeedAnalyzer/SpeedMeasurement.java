package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
/** One measured interval between consecutive position observations. */
public final class SpeedMeasurement {
 private final int fromIndex,toIndex;private final long elapsedMillis;private final double distanceBlocks,speedBlocksPerSecond;
 public SpeedMeasurement(int fromIndex,int toIndex,long elapsedMillis,double distanceBlocks,double speedBlocksPerSecond){this.fromIndex=fromIndex;this.toIndex=toIndex;this.elapsedMillis=elapsedMillis;this.distanceBlocks=distanceBlocks;this.speedBlocksPerSecond=speedBlocksPerSecond;}
 public int getFromIndex(){return fromIndex;}public int getToIndex(){return toIndex;}public long getElapsedMillis(){return elapsedMillis;}public double getDistanceBlocks(){return distanceBlocks;}public double getSpeedBlocksPerSecond(){return speedBlocksPerSecond;}
}