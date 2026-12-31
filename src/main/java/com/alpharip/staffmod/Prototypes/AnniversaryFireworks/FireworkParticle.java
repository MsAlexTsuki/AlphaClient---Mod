package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

public final class FireworkParticle {
 private final double x,y,z,motionX,motionY,motionZ; private final FireworkColor color; private final int lifetimeTicks;
 public FireworkParticle(double x,double y,double z,double mx,double my,double mz,FireworkColor color,int life){
  if(color==null||life<1)throw new IllegalArgumentException("color and positive lifetime required");
  this.x=x;this.y=y;this.z=z;motionX=mx;motionY=my;motionZ=mz;this.color=color;lifetimeTicks=life;
 }
 public double getX(){return x;} public double getY(){return y;} public double getZ(){return z;}
 public double getMotionX(){return motionX;} public double getMotionY(){return motionY;} public double getMotionZ(){return motionZ;}
 public FireworkColor getColor(){return color;} public int getLifetimeTicks(){return lifetimeTicks;}
}
