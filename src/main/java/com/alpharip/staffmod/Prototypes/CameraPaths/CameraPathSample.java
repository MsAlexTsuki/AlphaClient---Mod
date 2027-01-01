package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathSample {
 private final double x,y,z,yaw,pitch;private final int segment;private final long elapsed;
 public CameraPathSample(double x,double y,double z,double yaw,double pitch,int segment,long elapsed){this.x=x;this.y=y;this.z=z;this.yaw=yaw;this.pitch=pitch;this.segment=segment;this.elapsed=elapsed;}
 public double getX(){return x;}public double getY(){return y;}public double getZ(){return z;}public double getYaw(){return yaw;}public double getPitch(){return pitch;}
 public int getSegment(){return segment;}public long getElapsedMillis(){return elapsed;}
}