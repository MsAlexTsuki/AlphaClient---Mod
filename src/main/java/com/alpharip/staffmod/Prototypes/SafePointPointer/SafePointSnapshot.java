package com.alpharip.staffmod.SafePointPointer;
/** Immutable navigation result for HUD and other consumers. */
public final class SafePointSnapshot {
 private final SafePoint target; private final double bearing,distance,horizontalDistance,relativeBearing;
 public SafePointSnapshot(SafePoint target,double bearing,double distance,double horizontal,double relative){if(target==null)throw new IllegalArgumentException("target");this.target=target;this.bearing=bearing;this.distance=distance;this.horizontalDistance=horizontal;this.relativeBearing=relative;}
 public SafePoint getTarget(){return target;} public double getBearingDegrees(){return bearing;} public double getDistance(){return distance;} public double getHorizontalDistance(){return horizontalDistance;}
 /** Zero means the destination is directly ahead of the player's current view. */
 public double getRelativeBearingDegrees(){return relativeBearing;}
}
