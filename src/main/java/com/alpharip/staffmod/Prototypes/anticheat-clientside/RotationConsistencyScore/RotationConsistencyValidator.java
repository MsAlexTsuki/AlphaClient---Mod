package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.List;
public final class RotationConsistencyValidator {
 public RotationConsistencyValidation validate(RotationConsistencySnapshot snapshot,RotationConsistencySettings settings){
  List<RotationConsistencyIssue> issues=new ArrayList<RotationConsistencyIssue>();
  if(snapshot==null)issues.add(new RotationConsistencyIssue("MISSING_SNAPSHOT","A snapshot is required.",-1));
  if(settings==null)issues.add(new RotationConsistencyIssue("MISSING_SETTINGS","Analysis settings are required.",-1));
  if(snapshot!=null&&settings!=null){
   if(settings.getMaximumSamples()<=0)issues.add(new RotationConsistencyIssue("INVALID_SAMPLE_LIMIT","Maximum sample count must be positive.",-1));
   if(snapshot.size()>settings.getMaximumSamples())issues.add(new RotationConsistencyIssue("SAMPLE_LIMIT_EXCEEDED","Snapshot exceeds the configured analysis limit.",-1));
   for(int i=0;i<snapshot.size();i++){Double v=snapshot.getValues().get(i);if(v==null||Double.isNaN(v)||Double.isInfinite(v))issues.add(new RotationConsistencyIssue("NON_FINITE_VALUE","Analysis values must be finite.",i));}
  }
  return new RotationConsistencyValidation(issues);
 }
}