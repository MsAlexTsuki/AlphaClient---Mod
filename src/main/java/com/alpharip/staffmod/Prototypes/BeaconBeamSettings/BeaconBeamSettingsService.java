package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
/** Synchronized process-local settings owner; no Minecraft renderer dependency. */
public final class BeaconBeamSettingsService {
 private boolean hidden;private float thickness=1.0f;private long revision;private final BeaconBeamSettingsValidator validator=new BeaconBeamSettingsValidator();
 public synchronized boolean isHidden(){return hidden;}public synchronized float getThickness(){return thickness;}public synchronized boolean shouldRender(){return !hidden;}
 public synchronized void setHidden(boolean v){if(hidden!=v){hidden=v;revision++;}}
 /** Retains the original Math.max/Math.min clamp expression and float edge behavior. */
 public synchronized void setThickness(float v){float next=Math.max(0.05f,Math.min(1.0f,v));if(Float.floatToIntBits(thickness)!=Float.floatToIntBits(next)){thickness=next;revision++;}}
 public synchronized BeaconBeamSettingsSnapshot snapshot(){return new BeaconBeamSettingsSnapshot(hidden,thickness,revision);}
 /** Invalid configurations do not mutate current settings. */
 public synchronized BeaconBeamSettingsResult apply(BeaconBeamConfiguration c){
  BeaconBeamSettingsValidation v=validator.validate(c);if(!v.isValid())return new BeaconBeamSettingsResult(false,"VALIDATION_FAILED","Settings were not changed.",v,snapshot());
  boolean changed=hidden!=c.isHidden()||Float.floatToIntBits(thickness)!=Float.floatToIntBits(c.getThickness());hidden=c.isHidden();thickness=c.getThickness();if(changed)revision++;
  return new BeaconBeamSettingsResult(true,"APPLIED",changed?"Settings updated.":"Settings already matched.",v,snapshot());
 }
}