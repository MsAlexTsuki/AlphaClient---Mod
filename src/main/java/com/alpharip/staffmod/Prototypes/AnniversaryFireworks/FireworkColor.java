package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

public final class FireworkColor {
 private final float red,green,blue;
 public FireworkColor(float r,float g,float b){red=check(r);green=check(g);blue=check(b);}
 private static float check(float v){if(Float.isNaN(v)||v<0||v>1)throw new IllegalArgumentException("RGB channel must be 0..1");return v;}
 public float getRed(){return red;} public float getGreen(){return green;} public float getBlue(){return blue;}
}
