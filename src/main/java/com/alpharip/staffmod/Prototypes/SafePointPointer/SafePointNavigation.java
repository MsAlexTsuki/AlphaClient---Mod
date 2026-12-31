package com.alpharip.staffmod.SafePointPointer;
/** Pure coordinate calculations preserving the original +X-based bearing convention. */
public final class SafePointNavigation {
 private SafePointNavigation(){}
 public static double bearingDegrees(SafePoint t,double px,double pz,String world){requireWorld(t,world);return normalize(Math.toDegrees(Math.atan2(t.getZ()-pz,t.getX()-px)));}
 public static double distance(SafePoint t,double px,double py,double pz,String world){requireWorld(t,world);double dx=t.getX()-px,dy=t.getY()-py,dz=t.getZ()-pz;return Math.sqrt(dx*dx+dy*dy+dz*dz);}
 public static double horizontalDistance(SafePoint t,double px,double pz,String world){requireWorld(t,world);double dx=t.getX()-px,dz=t.getZ()-pz;return Math.sqrt(dx*dx+dz*dz);}
 public static double relativeBearing(double bearing,double yaw){return normalizeSigned(bearing-(90.0+yaw));}
 public static double normalize(double d){return ((d%360.0)+360.0)%360.0;}
 public static double normalizeSigned(double d){double n=normalize(d);return n>180.0?n-360.0:n;}
 private static void requireWorld(SafePoint t,String world){if(t==null)throw new IllegalStateException("No safe point selected");if(world==null||!t.getWorld().equals(world))throw new IllegalArgumentException("Safe point belongs to another world");}
}
