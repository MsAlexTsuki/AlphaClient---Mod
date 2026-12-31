package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
/** Immutable caller-supplied position and timestamp observation. */
public final class SpeedPositionSample {
 private final long timestampMillis;private final double x,y,z;
 public SpeedPositionSample(long timestampMillis,double x,double y,double z){this.timestampMillis=timestampMillis;this.x=x;this.y=y;this.z=z;}
 public long getTimestampMillis(){return timestampMillis;}public double getX(){return x;}public double getY(){return y;}public double getZ(){return z;}
 public boolean hasFiniteCoordinates(){return finite(x)&&finite(y)&&finite(z);}
 private static boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
}