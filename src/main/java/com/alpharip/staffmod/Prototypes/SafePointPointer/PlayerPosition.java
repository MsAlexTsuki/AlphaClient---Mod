package com.alpharip.staffmod.SafePointPointer;
/** Validated player position, world identity, and view yaw supplied by a client adapter. */
public final class PlayerPosition {
 private final String world; private final double x,y,z,yaw;
 public PlayerPosition(String world,double x,double y,double z,double yaw){if(world==null||world.trim().isEmpty())throw new IllegalArgumentException("world is required");if(!finite(x)||!finite(y)||!finite(z)||!finite(yaw))throw new IllegalArgumentException("position and yaw must be finite");this.world=world.trim();this.x=x;this.y=y;this.z=z;this.yaw=yaw;}
 private static boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
 public String getWorld(){return world;} public double getX(){return x;} public double getY(){return y;} public double getZ(){return z;} public double getYaw(){return yaw;}
}
