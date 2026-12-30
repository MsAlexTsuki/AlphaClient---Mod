package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
import java.util.ArrayList;import java.util.List;
public final class RotationValidator {
 public RotationValidationResult validate(RotationSnapshot snapshot,RotationAnalysisSettings settings){
  List<RotationValidationIssue> out=new ArrayList<RotationValidationIssue>();
  if(snapshot==null)out.add(new RotationValidationIssue("MISSING_SNAPSHOT","Snapshot is required.",-1));
  if(settings==null)out.add(new RotationValidationIssue("MISSING_SETTINGS","Analysis settings are required.",-1));
  if(snapshot!=null&&settings!=null){
   if(settings.getMaximumSamples()<=0)out.add(new RotationValidationIssue("INVALID_SAMPLE_LIMIT","Maximum samples must be positive.",-1));
   if(!Double.isFinite(settings.getMaximumDeltaMagnitude())||settings.getMaximumDeltaMagnitude()<0)out.add(new RotationValidationIssue("INVALID_MAGNITUDE_LIMIT","Maximum delta magnitude must be finite and non-negative.",-1));
   if(snapshot.size()>settings.getMaximumSamples())out.add(new RotationValidationIssue("SAMPLE_LIMIT_EXCEEDED","Snapshot exceeds the configured analysis sample limit.",-1));
   for(int i=0;i<snapshot.size();i++){RotationAnalyzer.Delta d=snapshot.getDeltas().get(i);if(!Float.isFinite(d.getYawDelta())||!Float.isFinite(d.getPitchDelta()))out.add(new RotationValidationIssue("NON_FINITE_DELTA","Yaw and pitch deltas must be finite for analysis.",i));}
  }
  return new RotationValidationResult(out);
 }
}