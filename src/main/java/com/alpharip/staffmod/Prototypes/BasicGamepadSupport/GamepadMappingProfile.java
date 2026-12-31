package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

import java.util.Collections; import java.util.EnumMap; import java.util.Map;
/** Caller-defined mapping from logical controls to raw button/axis slots. */
public final class GamepadMappingProfile {
 public static final class Binding {
  private final boolean axis; private final int index; private final double direction;
  private Binding(boolean axis,int index,double direction){this.axis=axis;this.index=index;this.direction=direction;}
  public static Binding button(int index){return new Binding(false,index,1.0D);}
  public static Binding axis(int index,double direction){return new Binding(true,index,direction);}
  public boolean isAxis(){return axis;} public int getIndex(){return index;} public double getDirection(){return direction;}
 }
 private final String id; private final Map<GamepadControl,Binding> bindings;
 public GamepadMappingProfile(String id,Map<GamepadControl,Binding> bindings){
  this.id=id;EnumMap<GamepadControl,Binding> copy=new EnumMap<GamepadControl,Binding>(GamepadControl.class);if(bindings!=null)copy.putAll(bindings);this.bindings=Collections.unmodifiableMap(copy);
 }
 public String getId(){return id;} public Map<GamepadControl,Binding> getBindings(){return bindings;} public Binding getBinding(GamepadControl control){return bindings.get(control);}
}
