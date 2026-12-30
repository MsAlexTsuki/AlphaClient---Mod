package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
/** Pure policy: selects a target cap but does not change the Minecraft renderer. */
public final class FpsPolicy {
 public FpsPolicyResult evaluate(BackgroundFpsSettings s,FpsWindowState state){if(s==null||state==null)throw new IllegalArgumentException("Settings and window state are required");if(!s.isEnabled())return new FpsPolicyResult(FpsLimitDecision.DISABLED,s.getForegroundFps(),state);if(state==FpsWindowState.UNFOCUSED)return new FpsPolicyResult(FpsLimitDecision.BACKGROUND_CAP,s.getBackgroundFps(),state);if(state==FpsWindowState.FOCUSED)return new FpsPolicyResult(FpsLimitDecision.FOREGROUND_CAP,s.getForegroundFps(),state);return new FpsPolicyResult(FpsLimitDecision.UNKNOWN_WINDOW_STATE,s.getForegroundFps(),state);}
}