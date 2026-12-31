package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
/** Immutable point-in-time settings copy with a local revision number. */
public final class BeaconBeamSettingsSnapshot {
 private final boolean hidden;private final float thickness;private final long revision;
 public BeaconBeamSettingsSnapshot(boolean hidden,float thickness,long revision){this.hidden=hidden;this.thickness=thickness;this.revision=revision;}
 public boolean isHidden(){return hidden;}public float getThickness(){return thickness;}public boolean shouldRender(){return !hidden;}public long getRevision(){return revision;}
 public BeaconBeamConfiguration toConfiguration(){return new BeaconBeamConfiguration(hidden,thickness);}
}