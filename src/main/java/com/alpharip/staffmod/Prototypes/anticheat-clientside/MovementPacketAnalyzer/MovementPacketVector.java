package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
/** Immutable displacement between two consecutive supplied positions. */
public final class MovementPacketVector {
 private final double dx,dy,dz,distance,horizontalDistance; private final long elapsedMillis;
 public MovementPacketVector(double dx,double dy,double dz,long elapsedMillis){
  this.dx=dx;this.dy=dy;this.dz=dz;this.elapsedMillis=elapsedMillis;
  this.distance=Math.sqrt(dx*dx+dy*dy+dz*dz);this.horizontalDistance=Math.sqrt(dx*dx+dz*dz);
 }
 public double getDx(){return dx;} public double getDy(){return dy;} public double getDz(){return dz;}
 public long getElapsedMillis(){return elapsedMillis;} public double getDistance(){return distance;}
 public double getHorizontalDistance(){return horizontalDistance;}
 public double getSpeedPerSecond(){return elapsedMillis>0?distance*1000.0/elapsedMillis:Double.NaN;}
}