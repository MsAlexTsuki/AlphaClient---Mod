package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationConsistencyWindowSelector {
 public List<RotationConsistencySample> select(List<RotationConsistencySample> samples,RotationConsistencyWindow window){if(samples==null||window==null)throw new IllegalArgumentException("Samples and window are required.");List<RotationConsistencySample> out=new ArrayList<RotationConsistencySample>();for(RotationConsistencySample s:samples)if(s.getIndex()>=window.getStartInclusive()&&s.getIndex()<window.getEndExclusive())out.add(s);return Collections.unmodifiableList(out);}
}