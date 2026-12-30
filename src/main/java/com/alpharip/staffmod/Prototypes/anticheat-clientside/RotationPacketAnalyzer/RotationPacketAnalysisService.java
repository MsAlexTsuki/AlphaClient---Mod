package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validation-gated analysis orchestration and readable report formatting. */
public final class RotationPacketAnalysisService {
 private final RotationPacketValidator validator=new RotationPacketValidator();
 public RotationPacketAnalysis analyze(RotationPacketSnapshot snapshot,RotationPacketSettings settings){
  RotationPacketValidation v=validator.validate(snapshot,settings);List<RotationPacketAnalysis.Observation> o=new ArrayList<RotationPacketAnalysis.Observation>();List<RotationPacketAnalysis.Delta>d=new ArrayList<RotationPacketAnalysis.Delta>();
  if(v.isValid()){for(int i=0;i<snapshot.size();i++)o.add(new RotationPacketAnalysis.Observation(i,snapshot.getSamples().get(i)));for(int i=1;i<o.size();i++)d.add(new RotationPacketAnalysis.Delta(o.get(i-1),o.get(i)));}
  return new RotationPacketAnalysis(v,o,d);
 }
 public String format(RotationPacketAnalysis a){StringBuilder b=new StringBuilder("Rotation packet analysis\nValid: ").append(a.getValidation().isValid()).append("\nSamples: ").append(a.getObservations().size()).append("\nAdjacent pairs: ").append(a.getDeltas().size());
  append(b,"Yaw",a.getYaw());append(b,"Pitch",a.getPitch());append(b,"Raw delta magnitude",a.getMagnitude());for(RotationPacketValidation.Issue i:a.getValidation().getIssues())b.append("\n").append(i.code).append(" [").append(i.index).append("]: ").append(i.message);return b.append("\nDescriptive data only; not a cheat verdict.").toString();}
 private void append(StringBuilder b,String n,RotationPacketAnalysis.Distribution d){b.append("\n").append(n).append(": count=").append(d.count).append(", min=").append(d.min).append(", max=").append(d.max).append(", mean=").append(d.mean).append(", median=").append(d.median);}
}