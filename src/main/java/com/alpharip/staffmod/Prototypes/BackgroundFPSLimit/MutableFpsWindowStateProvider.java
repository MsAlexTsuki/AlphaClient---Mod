package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
public final class MutableFpsWindowStateProvider implements FpsWindowStateProvider {
 private volatile FpsWindowState state=FpsWindowState.UNKNOWN;
 public FpsWindowState getState(){return state;} public void setState(FpsWindowState state){if(state==null)throw new IllegalArgumentException("state");this.state=state;}
}