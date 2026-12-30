package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
public final class FpsSettingsFormatter {
 public String format(BackgroundFpsSettings s){if(s==null)return "FPS settings unavailable";return "Background FPS limit: "+s.getBackgroundFps()+" | Foreground target: "+s.getForegroundFps()+" | Enabled: "+s.isEnabled();}
 public String format(FpsPolicyResult r){if(r==null)return "FPS policy unavailable";return r.getDecision()+" ("+r.getTargetFps()+" FPS)";}
}