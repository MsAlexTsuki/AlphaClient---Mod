package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Coordinates polling and mapping without owning a hardware backend or game lifecycle. */
public final class GamepadSupportService {
 private final GamepadInputSource source;private final GamepadValidator validator=new GamepadValidator();private final GamepadMapper mapper=new GamepadMapper();
 private GamepadSettings settings;private GamepadMappingProfile profile;
 public GamepadSupportService(GamepadInputSource source,GamepadSettings settings,GamepadMappingProfile profile){
  if(source==null)throw new IllegalArgumentException("source");this.source=source;this.settings=settings;this.profile=profile;
 }
 public synchronized void configure(GamepadSettings settings,GamepadMappingProfile profile){this.settings=settings;this.profile=profile;}
 public synchronized GamepadServiceResult poll(long now){
  if(settings==null||!settings.isEnabled())return new GamepadServiceResult(false,"DISABLED","Gamepad processing is disabled.",null,null);
  if(!source.isAvailable())return new GamepadServiceResult(false,"UNAVAILABLE","The configured input source is unavailable.",null,null);
  GamepadRawState state=source.poll();GamepadValidation v=validator.validate(state,settings,profile);
  if(!v.isValid())return new GamepadServiceResult(false,"INVALID_INPUT","The frame or configuration failed validation.",v,null);
  if(settings.getMaximumFrameAgeMillis()>0&&now>=state.getTimestamp()&&now-state.getTimestamp()>settings.getMaximumFrameAgeMillis())
   return new GamepadServiceResult(false,"STALE_FRAME","The supplied input frame is too old.",v,null);
  return new GamepadServiceResult(true,"OK","Input frame mapped successfully.",v,mapper.map(state,settings,profile));
 }
}
