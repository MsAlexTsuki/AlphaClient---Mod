package com.alpharip.staffmod.SafePointPointer;
/** Immutable player-selected destination. */
public final class SafePoint {
 private final String world; private final int x,y,z;
 public SafePoint(String world,int x,int y,int z){if(world==null||world.trim().isEmpty())throw new IllegalArgumentException("world is required");this.world=world.trim();this.x=x;this.y=y;this.z=z;}
 public String getWorld(){return world;} public int getX(){return x;} public int getY(){return y;} public int getZ(){return z;}
}
