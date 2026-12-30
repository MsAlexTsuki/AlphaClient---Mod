package com.alpharip.staffmod.staffops.ideas;
public final class MovementTransition {
 private final int fromIndex,toIndex;private final long elapsedMillis;private final MovementVector displacement;private final double distance,horizontalDistance,verticalDelta,speed;
 public MovementTransition(int from,int to,long elapsed,MovementVector d,double distance,double horizontal,double vertical,double speed){fromIndex=from;toIndex=to;elapsedMillis=elapsed;displacement=d;this.distance=distance;horizontalDistance=horizontal;verticalDelta=vertical;this.speed=speed;}
 public int getFromIndex(){return fromIndex;}public int getToIndex(){return toIndex;}public long getElapsedMillis(){return elapsedMillis;}public MovementVector getDisplacement(){return displacement;}
 public double getDistance(){return distance;}public double getHorizontalDistance(){return horizontalDistance;}public double getVerticalDelta(){return verticalDelta;}public double getSpeedPerSecond(){return speed;}
}