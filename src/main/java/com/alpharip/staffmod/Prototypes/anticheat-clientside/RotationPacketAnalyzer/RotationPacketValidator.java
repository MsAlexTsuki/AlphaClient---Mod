package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without changing what the legacy collector accepts. */
public final class RotationPacketValidator {
 public RotationPacketValidation validate(RotationPacketSnapshot s,RotationPacketSettings settings){
  List<RotationPacketValidation.Issue> out=new ArrayList<RotationPacketValidation.Issue>();
  if(s==null)out.add(new RotationPacketValidation.Issue("MISSING_SNAPSHOT","Snapshot is required.",-1));
  if(settings==null)out.add(new RotationPacketValidation.Issue("MISSING_SETTINGS","Settings are required.",-1));
  if(s!=null&&settings!=null){if(settings.getMaximumSamples()<=0)out.add(new RotationPacketValidation.Issue("INVALID_LIMIT","Maximum samples must be positive.",-1));
   if(s.size()>settings.getMaximumSamples())out.add(new RotationPacketValidation.Issue("LIMIT_EXCEEDED","Snapshot exceeds the analysis limit.",-1));
   for(int i=0;i<s.size();i++){RotationPacketAnalyzer.RotationSample x=s.getSamples().get(i);if(x==null)out.add(new RotationPacketValidation.Issue("NULL_SAMPLE","Sample is null.",i));else if(Float.isNaN(x.yaw)||Float.isInfinite(x.yaw)||Float.isNaN(x.pitch)||Float.isInfinite(x.pitch))out.add(new RotationPacketValidation.Issue("NON_FINITE_ROTATION","Yaw and pitch must be finite for analysis.",i));}
  }return new RotationPacketValidation(out);
 }
}