package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
/** Composition root for the background-FPS policy prototype. */
public final class BackgroundFPSLimitPrototype {
 private final BackgroundFpsSettings settings; private final BackgroundFpsEventLog log; private final BackgroundFpsService service;
 public BackgroundFPSLimitPrototype(){this(new BackgroundFpsSettings(),new BackgroundFpsEventLog(200),new SystemFpsClock());}
 public BackgroundFPSLimitPrototype(BackgroundFpsSettings settings,BackgroundFpsEventLog log,FpsClock clock){if(settings==null||log==null||clock==null)throw new IllegalArgumentException("Dependencies are required");this.settings=settings;this.log=log;this.service=new BackgroundFpsService(settings,log,clock);}
 public BackgroundFpsSettings getSettings(){return settings;} public BackgroundFpsEventLog getEventLog(){return log;} public BackgroundFpsService getService(){return service;}
}