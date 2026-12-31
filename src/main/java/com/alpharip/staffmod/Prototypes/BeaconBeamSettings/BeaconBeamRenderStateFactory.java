package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
/** Converts a valid settings snapshot into renderer-neutral decision data. */
public final class BeaconBeamRenderStateFactory {
 private final BeaconBeamSettingsValidator validator=new BeaconBeamSettingsValidator();
 public BeaconBeamRenderState create(BeaconBeamSettingsSnapshot s){if(s==null)return null;BeaconBeamConfiguration c=s.toConfiguration();if(!validator.validate(c).isValid())return null;return new BeaconBeamRenderState(c.shouldRender(),c.getThickness(),s.getRevision());}
}