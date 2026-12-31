package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

import java.util.Collections;import java.util.EnumMap;import java.util.Map;
/** Immutable logical-control state produced from one raw frame. */
public final class GamepadInputSnapshot {
 private final String deviceId,profileId;private final long timestamp;private final Map<GamepadControl,GamepadInput> inputs;
 public GamepadInputSnapshot(String deviceId,String profileId,long timestamp,Map<GamepadControl,GamepadInput> inputs){
  this.deviceId=deviceId;this.profileId=profileId;this.timestamp=timestamp;EnumMap<GamepadControl,GamepadInput> c=new EnumMap<GamepadControl,GamepadInput>(GamepadControl.class);c.putAll(inputs);this.inputs=Collections.unmodifiableMap(c);
 }
 public String getDeviceId(){return deviceId;}public String getProfileId(){return profileId;}public long getTimestamp(){return timestamp;}
 public Map<GamepadControl,GamepadInput> getInputs(){return inputs;}public GamepadInput get(GamepadControl control){return inputs.get(control);}
}
