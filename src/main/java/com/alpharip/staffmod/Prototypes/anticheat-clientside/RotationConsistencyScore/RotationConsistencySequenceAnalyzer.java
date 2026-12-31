package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationConsistencySequenceAnalyzer {
 public List<RotationConsistencyChange> analyze(List<RotationConsistencySample> samples){List<RotationConsistencyChange> out=new ArrayList<RotationConsistencyChange>();if(samples!=null)for(int i=1;i<samples.size();i++){RotationConsistencySample a=samples.get(i-1),b=samples.get(i);out.add(new RotationConsistencyChange(a.getIndex(),b.getIndex(),a.getValue(),b.getValue()));}return Collections.unmodifiableList(out);}
}