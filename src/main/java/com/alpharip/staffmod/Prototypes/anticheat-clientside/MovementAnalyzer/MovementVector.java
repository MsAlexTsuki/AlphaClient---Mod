package com.alpharip.staffmod.staffops.ideas;
public final class MovementVector {
 private final double x,y,z;public MovementVector(double x,double y,double z){this.x=x;this.y=y;this.z=z;}
 public double getX(){return x;}public double getY(){return y;}public double getZ(){return z;}
 public double horizontalLength(){return Math.sqrt(x*x+z*z);}public double length(){return Math.sqrt(x*x+y*y+z*z);}
}