package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Descriptive device identity supplied by an input backend; no hardware probing occurs here. */
public final class GamepadDeviceDescriptor {
 private final String id,name; private final int buttonCount,axisCount;
 public GamepadDeviceDescriptor(String id,String name,int buttonCount,int axisCount){this.id=id;this.name=name;this.buttonCount=buttonCount;this.axisCount=axisCount;}
 public String getId(){return id;} public String getName(){return name;} public int getButtonCount(){return buttonCount;} public int getAxisCount(){return axisCount;}
}
