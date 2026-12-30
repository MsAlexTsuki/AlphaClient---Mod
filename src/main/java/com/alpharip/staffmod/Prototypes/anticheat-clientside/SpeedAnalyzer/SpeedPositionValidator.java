package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates the new multi-sample analysis input without changing the original scalar method. */
public final class SpeedPositionValidator {
 public SpeedValidation validate(SpeedPositionSnapshot snapshot,SpeedAnalysisSettings settings){
  List<SpeedValidation.Issue> out=new ArrayList<SpeedValidation.Issue>();
  if(snapshot==null)out.add(new SpeedValidation.Issue("MISSING_SNAPSHOT","Position snapshot is required.",-1));
  if(settings==null)out.add(new SpeedValidation.Issue("MISSING_SETTINGS","Analysis settings are required.",-1));
  if(snapshot!=null&&settings!=null){
   if(settings.getMaximumSamples()<=0)out.add(new SpeedValidation.Issue("INVALID_SAMPLE_LIMIT","Maximum samples must be positive.",-1));
   if(snapshot.size()>settings.getMaximumSamples())out.add(new SpeedValidation.Issue("SAMPLE_LIMIT_EXCEEDED","Snapshot exceeds the configured sample limit.",-1));
   for(int i=0;i<snapshot.size();i++){SpeedPositionSample s=snapshot.getSamples().get(i);if(s==null)out.add(new SpeedValidation.Issue("NULL_SAMPLE","Position sample is null.",i));else if(!s.hasFiniteCoordinates())out.add(new SpeedValidation.Issue("NON_FINITE_POSITION","Position coordinates must be finite for analysis.",i));}
  }return new SpeedValidation(out);
 }
}