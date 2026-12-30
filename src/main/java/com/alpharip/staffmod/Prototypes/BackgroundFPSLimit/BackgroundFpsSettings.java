package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
/** Thread-safe mutable settings retaining the original 1..240 FPS clamp and 30 FPS default. */
public final class BackgroundFpsSettings {
 private boolean enabled=true; private int backgroundFps=30,foregroundFps=240;
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized int getBackgroundFps(){return backgroundFps;} public synchronized void setBackgroundFps(int v){backgroundFps=clamp(v);}
 public synchronized int getForegroundFps(){return foregroundFps;} public synchronized void setForegroundFps(int v){foregroundFps=clamp(v);}
 private int clamp(int v){return Math.max(1,Math.min(240,v));}
}