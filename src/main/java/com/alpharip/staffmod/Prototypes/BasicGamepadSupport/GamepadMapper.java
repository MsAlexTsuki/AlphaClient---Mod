package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

import java.util.EnumMap;import java.util.Map;
/** Converts raw button/axis slots into logical controls using only an explicit profile. */
public final class GamepadMapper {
 private final GamepadAxisProcessor processor=new GamepadAxisProcessor();
 public GamepadInputSnapshot map(GamepadRawState state,GamepadSettings settings,GamepadMappingProfile profile){
  Map<GamepadControl,GamepadInput> result=new EnumMap<GamepadControl,GamepadInput>(GamepadControl.class);
  for(Map.Entry<GamepadControl,GamepadMappingProfile.Binding> e:profile.getBindings().entrySet()){
   GamepadMappingProfile.Binding b=e.getValue();double value;boolean pressed;
   if(b.isAxis()){boolean invert=e.getKey()==GamepadControl.LOOK_Y&&settings.isInvertLookY();value=processor.process(state.getAxis(b.getIndex())*b.getDirection(),settings.getDeadzone(),settings.getSensitivity(),invert);pressed=Math.abs(value)>0.0D;}
   else{pressed=state.isButtonPressed(b.getIndex());value=pressed?1.0D:0.0D;}
   result.put(e.getKey(),new GamepadInput(e.getKey(),value,pressed));
  }
  return new GamepadInputSnapshot(state.getDeviceId(),profile.getId(),state.getTimestamp(),result);
 }
}
