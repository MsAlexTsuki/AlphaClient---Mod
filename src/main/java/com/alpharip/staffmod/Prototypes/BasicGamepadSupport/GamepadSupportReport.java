package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Plain-text diagnostic formatter for a processed logical input snapshot. */
public final class GamepadSupportReport {
 public String format(GamepadInputSnapshot snapshot){
  StringBuilder out=new StringBuilder("Gamepad Input Snapshot\n");
  out.append("Device: ").append(snapshot.getDeviceId()).append("\nProfile: ").append(snapshot.getProfileId()).append("\nTimestamp: ").append(snapshot.getTimestamp()).append('\n');
  for(GamepadInput input:snapshot.getInputs().values())out.append("- ").append(input.getControl()).append(": ").append(input.getValue()).append(" (pressed=").append(input.isPressed()).append(")\n");
  return out.toString();
 }
}
