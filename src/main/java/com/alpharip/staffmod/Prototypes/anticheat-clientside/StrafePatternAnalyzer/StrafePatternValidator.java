package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without changing the legacy collector's acceptance behavior. */
public final class StrafePatternValidator {
 public StrafePatternValidation validate(StrafePatternSnapshot snapshot,StrafePatternSettings settings){
  List<StrafePatternValidation.Issue> issues=new ArrayList<StrafePatternValidation.Issue>();
  if(snapshot==null)issues.add(new StrafePatternValidation.Issue("MISSING_SNAPSHOT","Observation snapshot is required.",-1));
  if(settings==null)issues.add(new StrafePatternValidation.Issue("MISSING_SETTINGS","Analysis settings are required.",-1));
  if(snapshot!=null&&settings!=null){
   if(settings.getMaximumObservations()<=0)issues.add(new StrafePatternValidation.Issue("INVALID_LIMIT","Maximum observations must be positive.",-1));
   if(snapshot.size()>settings.getMaximumObservations())issues.add(new StrafePatternValidation.Issue("LIMIT_EXCEEDED","Observation count exceeds the configured maximum.",-1));
   for(int i=0;i<snapshot.size();i++){Double value=snapshot.getValues().get(i);if(value==null)issues.add(new StrafePatternValidation.Issue("NULL_OBSERVATION","Observation is null.",i));else if(Double.isNaN(value)||Double.isInfinite(value))issues.add(new StrafePatternValidation.Issue("NON_FINITE_OBSERVATION","Observation must be finite.",i));}
  }return new StrafePatternValidation(issues);
 }
}