package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Formats a sensitivity value and optional profile mapping without assigning detection semantics. */
public final class DetectionSensitivityReportFormatter {
 public String format(DetectionSensitivitySnapshot snapshot){
  if(snapshot==null)return "Detection sensitivity: no value supplied.";
  return "Detection sensitivity\nNormalized value: "+snapshot.getValue()+"\nAllowed range: [0.0, 1.0]\nInterpretation: this is a normalized configuration value, not a probability or cheat score.";
 }
 public String format(DetectionSensitivityProfile profile){
  if(profile==null)return "Detection sensitivity profile: no profile supplied.";
  return "Detection sensitivity profile\nName: "+profile.getName()+"\nSensitivity: "+profile.getSensitivity().getValue()+"\nMapped threshold: "+profile.resolveThreshold()+"\nConfigured threshold range: ["+profile.getThresholdRange().getMinimum()+", "+profile.getThresholdRange().getMaximum()+"]\nMapping: linear interpolation; semantics depend on the caller.";
 }
}
