package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Local processing options. Axis meanings and bindings remain profile-defined. */
public final class GamepadSettings {
 private final boolean enabled,invertLookY; private final double deadzone,sensitivity; private final int maximumFrameAgeMillis;
 public GamepadSettings(boolean enabled,double deadzone,double sensitivity,boolean invertLookY,int maximumFrameAgeMillis){
  this.enabled=enabled;this.deadzone=deadzone;this.sensitivity=sensitivity;this.invertLookY=invertLookY;this.maximumFrameAgeMillis=maximumFrameAgeMillis;
 }
 public boolean isEnabled(){return enabled;} public double getDeadzone(){return deadzone;} public double getSensitivity(){return sensitivity;}
 public boolean isInvertLookY(){return invertLookY;} public int getMaximumFrameAgeMillis(){return maximumFrameAgeMillis;}
 public static GamepadSettings defaults(){return new GamepadSettings(true,0.15D,1.0D,false,250);}
}
