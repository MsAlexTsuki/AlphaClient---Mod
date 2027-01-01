package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathPoint {
 private final double x,y,z,yaw,pitch; private final long holdMillis;
 public CameraPathPoint(double x,double y,double z,double yaw,double pitch,long holdMillis){
  if(!finite(x)||!finite(y)||!finite(z)||!finite(yaw)||!finite(pitch)||holdMillis<0)throw new IllegalArgumentException("Invalid camera keyframe.");
  this.x=x;this.y=y;this.z=z;this.yaw=yaw;this.pitch=pitch;this.holdMillis=holdMillis;
 }
 public double getX(){return x;} public double getY(){return y;} public double getZ(){return z;}
 public double getYaw(){return yaw;} public double getPitch(){return pitch;} public long getHoldMillis(){return holdMillis;}
 public double distanceTo(CameraPathPoint p){if(p==null)throw new IllegalArgumentException("point");double a=p.x-x,b=p.y-y,c=p.z-z;return Math.sqrt(a*a+b*b+c*c);}
 private static boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
}