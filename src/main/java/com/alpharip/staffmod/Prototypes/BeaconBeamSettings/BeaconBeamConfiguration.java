package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
/** Immutable value object for the two settings defined by the original idea. */
public final class BeaconBeamConfiguration {
 private final boolean hidden;private final float thickness;
 public BeaconBeamConfiguration(boolean hidden,float thickness){this.hidden=hidden;this.thickness=thickness;}
 public boolean isHidden(){return hidden;}public float getThickness(){return thickness;}public boolean shouldRender(){return !hidden;}
}