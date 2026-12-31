package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

import java.util.ArrayList;import java.util.List;import java.util.Map;
/** Validates only caller-supplied settings, profile bindings and raw frame values. */
public final class GamepadValidator {
 public GamepadValidation validate(GamepadRawState state,GamepadSettings settings,GamepadMappingProfile profile){
  List<GamepadIssue> out=new ArrayList<GamepadIssue>();
  if(state==null)out.add(new GamepadIssue("STATE_REQUIRED","A raw gamepad state is required."));
  if(settings==null)out.add(new GamepadIssue("SETTINGS_REQUIRED","Gamepad settings are required."));
  if(profile==null)out.add(new GamepadIssue("PROFILE_REQUIRED","A mapping profile is required."));
  if(settings!=null){
   if(!finite(settings.getDeadzone())||settings.getDeadzone()<0||settings.getDeadzone()>=1)out.add(new GamepadIssue("INVALID_DEADZONE","Deadzone must be finite and in [0, 1)."));
   if(!finite(settings.getSensitivity())||settings.getSensitivity()<=0)out.add(new GamepadIssue("INVALID_SENSITIVITY","Sensitivity must be finite and positive."));
   if(settings.getMaximumFrameAgeMillis()<0)out.add(new GamepadIssue("INVALID_FRAME_AGE","Maximum frame age cannot be negative."));
  }
  if(state!=null){
   if(state.getDeviceId()==null||state.getDeviceId().trim().isEmpty())out.add(new GamepadIssue("DEVICE_ID_REQUIRED","Raw state must identify its device."));
   if(state.getTimestamp()<0)out.add(new GamepadIssue("INVALID_TIMESTAMP","Frame timestamp cannot be negative."));
   for(int i=0;i<state.getAxisCount();i++)if(!finite(state.getAxis(i)))out.add(new GamepadIssue("NON_FINITE_AXIS","Axis "+i+" is not finite."));
  }
  if(profile!=null&&state!=null){
   if(profile.getId()==null||profile.getId().trim().isEmpty())out.add(new GamepadIssue("PROFILE_ID_REQUIRED","Mapping profile must have an ID."));
   for(Map.Entry<GamepadControl,GamepadMappingProfile.Binding> e:profile.getBindings().entrySet()){
    GamepadMappingProfile.Binding b=e.getValue();
    if(b==null||b.getIndex()<0)out.add(new GamepadIssue("INVALID_BINDING","A mapping has an invalid slot index."));
    else if(b.isAxis()&&b.getIndex()>=state.getAxisCount())out.add(new GamepadIssue("AXIS_OUT_OF_RANGE","Mapping for "+e.getKey()+" references a missing axis."));
    else if(!b.isAxis()&&b.getIndex()>=state.getButtonCount())out.add(new GamepadIssue("BUTTON_OUT_OF_RANGE","Mapping for "+e.getKey()+" references a missing button."));
    if(b!=null&&(!finite(b.getDirection())||b.getDirection()==0.0D))out.add(new GamepadIssue("INVALID_DIRECTION","Mapping direction must be finite and non-zero."));
   }
  }
  return new GamepadValidation(out);
 }
 private boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
}
