package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
import java.util.ArrayList;import java.util.List;
/** Validates finite thickness within the range already defined by the source setter. */
public final class BeaconBeamSettingsValidator {
 public BeaconBeamSettingsValidation validate(BeaconBeamConfiguration c){
  List<BeaconBeamSettingsIssue> issues=new ArrayList<BeaconBeamSettingsIssue>();
  if(c==null)issues.add(new BeaconBeamSettingsIssue("CONFIGURATION_REQUIRED","A beacon beam configuration is required."));
  else{float t=c.getThickness();if(Float.isNaN(t)||Float.isInfinite(t))issues.add(new BeaconBeamSettingsIssue("THICKNESS_NOT_FINITE","Thickness must be finite."));
   else if(t<0.05f||t>1.0f)issues.add(new BeaconBeamSettingsIssue("THICKNESS_OUT_OF_RANGE","Thickness must be between 0.05 and 1.0 inclusive."));}
  return new BeaconBeamSettingsValidation(issues);
 }
}