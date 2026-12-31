package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** One logical control value derived from a raw frame and mapping. */
public final class GamepadInput {
 private final GamepadControl control;private final double value;private final boolean pressed;
 public GamepadInput(GamepadControl control,double value,boolean pressed){this.control=control;this.value=value;this.pressed=pressed;}
 public GamepadControl getControl(){return control;} public double getValue(){return value;} public boolean isPressed(){return pressed;}
}
