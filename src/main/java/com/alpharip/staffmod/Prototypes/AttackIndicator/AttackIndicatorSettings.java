package com.alpharip.staffmod.prototypes.attackindicator;
public final class AttackIndicatorSettings {
 private boolean hudEnabled=true;private String prefix="Attack: ";private int x=6,y=138;
 public boolean isHudEnabled(){return hudEnabled;}public void setHudEnabled(boolean v){hudEnabled=v;}
 public String getPrefix(){return prefix;}public void setPrefix(String v){if(v==null||v.length()>24)throw new IllegalArgumentException("prefix must contain 0-24 characters");prefix=v;}
 public int getX(){return x;}public int getY(){return y;}public void setPosition(int x,int y){if(x<0||y<0)throw new IllegalArgumentException("coordinates must be non-negative");this.x=x;this.y=y;}
}