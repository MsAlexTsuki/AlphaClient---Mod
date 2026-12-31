package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Adapter boundary for a future platform-specific gamepad backend. */
public interface GamepadInputSource { GamepadDeviceDescriptor getDevice(); GamepadRawState poll(); boolean isAvailable(); }
