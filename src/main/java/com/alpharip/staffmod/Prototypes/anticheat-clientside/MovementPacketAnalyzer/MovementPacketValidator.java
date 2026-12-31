package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
import java.util.ArrayList; import java.util.List;
/** Validates analysis inputs without changing or rejecting recorded samples. */
public final class MovementPacketValidator {
 public MovementPacketValidation validate(MovementPacketSnapshot snapshot,MovementPacketSettings settings){
  List<String> issues=new ArrayList<String>();
  if(snapshot==null)issues.add("Snapshot is missing.");
  if(settings==null)issues.add("Settings are missing.");
  if(snapshot==null||settings==null)return new MovementPacketValidation(issues);
  if(settings.getMaximumSamples()<=0)issues.add("Maximum sample count must be positive.");
  if(settings.getMaximumSamples()>0&&snapshot.size()>settings.getMaximumSamples())issues.add("Snapshot exceeds the configured analysis sample limit.");
  long previous=Long.MIN_VALUE; boolean first=true;
  for(int i=0;i<snapshot.size();i++){
   MovementPacketAnalyzer.PositionSample s=snapshot.getSamples().get(i);
   if(s==null){issues.add("Sample "+i+" is null.");continue;}
   if(!Double.isFinite(s.x)||!Double.isFinite(s.y)||!Double.isFinite(s.z))issues.add("Sample "+i+" contains a non-finite coordinate.");
   if(settings.isMonotonicTimestampRequired()&&!first&&s.timestampMillis<previous)issues.add("Timestamps are not monotonic at sample "+i+".");
   previous=s.timestampMillis; first=false;
  }
  return new MovementPacketValidation(issues);
 }
}