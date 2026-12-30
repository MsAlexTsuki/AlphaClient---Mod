package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
public final class FpsPolicyResult {
 private final FpsLimitDecision decision; private final int targetFps; private final FpsWindowState state;
 public FpsPolicyResult(FpsLimitDecision d,int fps,FpsWindowState s){if(d==null||s==null||fps<1||fps>240)throw new IllegalArgumentException("Invalid policy result");decision=d;targetFps=fps;state=s;}
 public FpsLimitDecision getDecision(){return decision;} public int getTargetFps(){return targetFps;} public FpsWindowState getWindowState(){return state;}
}