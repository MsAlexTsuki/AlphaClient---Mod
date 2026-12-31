package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Deterministic test source; it does not read physical controllers. */
public final class InMemoryGamepadInputSource implements GamepadInputSource {
 private GamepadDeviceDescriptor device;private GamepadRawState state;private boolean available=true;
 public synchronized void setDevice(GamepadDeviceDescriptor device){this.device=device;}
 public synchronized void setState(GamepadRawState state){this.state=state;}
 public synchronized void setAvailable(boolean available){this.available=available;}
 public synchronized GamepadDeviceDescriptor getDevice(){return device;}
 public synchronized GamepadRawState poll(){return state;}
 public synchronized boolean isAvailable(){return available;}
}
