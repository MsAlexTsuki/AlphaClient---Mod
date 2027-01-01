package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathInterpolator {
 public CameraPathSample interpolate(CameraPathPoint a,CameraPathPoint b,double progress,int segment,long elapsed,CameraPathInterpolation mode){
  if(a==null||b==null||mode==null||Double.isNaN(progress)||Double.isInfinite(progress))throw new IllegalArgumentException("Invalid interpolation input.");
  double t=Math.max(0,Math.min(1,progress));if(mode==CameraPathInterpolation.SMOOTH_STEP)t=t*t*(3-2*t);
  return new CameraPathSample(lerp(a.getX(),b.getX(),t),lerp(a.getY(),b.getY(),t),lerp(a.getZ(),b.getZ(),t),
   angle(a.getYaw(),b.getYaw(),t),angle(a.getPitch(),b.getPitch(),t),segment,elapsed);
 }
 private double lerp(double a,double b,double t){return a+(b-a)*t;}
 private double angle(double a,double b,double t){double d=((b-a+540)%360)-180;return a+d*t;}
}