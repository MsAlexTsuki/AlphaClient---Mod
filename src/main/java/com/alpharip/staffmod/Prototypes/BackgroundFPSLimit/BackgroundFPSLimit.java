package com.alpharip.staffmod.staffops.ideas;
/** Compatibility copy of the original settings holder and clamping behavior. */
public class BackgroundFPSLimit {
 private boolean enabled=true; private int fps=30;
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized int getFps(){return fps;} public synchronized void setFps(int v){fps=Math.max(1,Math.min(240,v));}
}