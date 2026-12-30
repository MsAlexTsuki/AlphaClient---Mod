package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
/** Formats stored values and review diagnostics without assigning policy meaning. */
public final class DetectionThresholdProfileReportFormatter {
 public String format(DetectionThresholdProfiles profiles){
  if(profiles==null)return "Detection threshold profiles: no registry supplied.";
  StringBuilder out=new StringBuilder("Detection threshold profiles\n");
  for(java.util.Map.Entry<String,Double> e:profiles.snapshot().entrySet())out.append("- ").append(e.getKey()).append(": ").append(e.getValue()).append('\n');
  return out.toString();
 }
 public String format(DetectionThresholdProfileResult result){
  if(result==null)return "Detection threshold review: no result supplied.";
  StringBuilder out=new StringBuilder("Detection threshold profile review\nValid: ").append(result.isValid()).append('\n');
  if(!result.isValid()){for(String m:result.getValidation().getMessages())out.append("- ").append(m).append('\n');return out.toString();}
  DetectionThresholdProfileStatistics s=result.getStatistics();
  out.append("Profiles: ").append(s.getProfileCount()).append('\n');
  if(s.hasValues())out.append("Minimum: ").append(s.getMinimum()).append('\n').append("Maximum: ").append(s.getMaximum()).append('\n').append("Average: ").append(s.getAverage()).append('\n');
  return out.append("Threshold interpretation and safe ranges are detector-specific and are not defined by this registry.").toString();
 }
}
