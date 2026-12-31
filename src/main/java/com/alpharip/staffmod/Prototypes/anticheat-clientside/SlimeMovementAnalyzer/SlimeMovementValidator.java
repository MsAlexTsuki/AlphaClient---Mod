package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without altering the legacy collector's finite-value filter. */
public final class SlimeMovementValidator {
 public SlimeMovementValidation validate(SlimeMovementSnapshot snapshot,SlimeMovementSettings settings){
  List<SlimeMovementValidation.Issue> out=new ArrayList<SlimeMovementValidation.Issue>();
  if(snapshot==null)out.add(new SlimeMovementValidation.Issue("MISSING_SNAPSHOT","Snapshot is required.",-1));
  if(settings==null)out.add(new SlimeMovementValidation.Issue("MISSING_SETTINGS","Settings are required.",-1));
  if(snapshot!=null&&settings!=null){if(settings.getMaximumSamples()<=0)out.add(new SlimeMovementValidation.Issue("INVALID_LIMIT","Maximum samples must be positive.",-1));
   if(snapshot.size()>settings.getMaximumSamples())out.add(new SlimeMovementValidation.Issue("SAMPLE_LIMIT_EXCEEDED","Snapshot exceeds the configured analysis limit.",-1));
   for(int i=0;i<snapshot.size();i++){Double v=snapshot.getValues().get(i);if(v==null)out.add(new SlimeMovementValidation.Issue("NULL_VALUE","Observation is null.",i));else if(Double.isNaN(v)||Double.isInfinite(v))out.add(new SlimeMovementValidation.Issue("NON_FINITE_VALUE","Observation must be finite.",i));}
  }return new SlimeMovementValidation(out);
 }
}