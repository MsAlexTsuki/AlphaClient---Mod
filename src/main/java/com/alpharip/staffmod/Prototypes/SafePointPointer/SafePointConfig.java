package com.alpharip.staffmod.SafePointPointer;
/** Local presentation and feature settings. */
public final class SafePointConfig {
 private boolean enabled=true,showCoordinates=true,showDistance=true; private int hudX=8,hudY=8;
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized boolean isShowCoordinates(){return showCoordinates;} public synchronized void setShowCoordinates(boolean v){showCoordinates=v;}
 public synchronized boolean isShowDistance(){return showDistance;} public synchronized void setShowDistance(boolean v){showDistance=v;}
 public synchronized int getHudX(){return hudX;} public synchronized int getHudY(){return hudY;}
 public synchronized void setHudPosition(int x,int y){hudX=Math.max(0,x);hudY=Math.max(0,y);}
}
