package com.alpharip.staffmod.staffops.ideas;
import com.alpharip.staffmod.Prototypes.BeaconBeamSettings.BeaconBeamSettingsService;
import com.alpharip.staffmod.Prototypes.BeaconBeamSettings.BeaconBeamSettingsSnapshot;
/** Compatibility facade preserving the original beacon beam settings API. */
public class BeaconBeamSettings {
 private final BeaconBeamSettingsService service=new BeaconBeamSettingsService();
 public boolean isHidden(){return service.isHidden();}
 public void setHidden(boolean v){service.setHidden(v);}
 public float getThickness(){return service.getThickness();}
 public void setThickness(float v){service.setThickness(v);}
 public boolean shouldRender(){return !isHidden();}
 public BeaconBeamSettingsSnapshot snapshot(){return service.snapshot();}
 public BeaconBeamSettingsService getService(){return service;}
}