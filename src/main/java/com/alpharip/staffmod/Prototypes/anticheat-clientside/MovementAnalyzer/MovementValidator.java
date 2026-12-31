package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.List;
public final class MovementValidator {
 public MovementValidation validate(MovementSnapshot snapshot,MovementSettings settings){
  List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");
  if(settings!=null&&settings.getMaximumSamples()<=0)issues.add("Maximum sample count must be positive.");
  if(snapshot!=null&&settings!=null&&settings.getMaximumSamples()>0&&snapshot.size()>settings.getMaximumSamples())issues.add("Snapshot exceeds configured sample limit.");
  long previous=Long.MIN_VALUE;int i=0;
  if(snapshot!=null)for(MovementAnalyzer.Sample s:snapshot.getSamples()){
   if(s==null){issues.add("Sample "+i+" is null.");i++;continue;}
   if(!Double.isFinite(s.getX())||!Double.isFinite(s.getY())||!Double.isFinite(s.getZ()))issues.add("Sample "+i+" contains non-finite coordinates.");
   if(settings!=null&&settings.isMonotonicTimestampRequired()&&i>0&&s.getTimestampMillis()<previous)issues.add("Sample "+i+" timestamp precedes the previous sample.");
   previous=s.getTimestampMillis();i++;
  }return new MovementValidation(issues);
 }
}