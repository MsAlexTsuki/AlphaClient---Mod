package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationWindowSelector {
 public List<RotationSample> select(List<RotationSample> samples,RotationTimeWindow window){if(samples==null||window==null)throw new IllegalArgumentException("Samples and window are required.");List<RotationSample> out=new ArrayList<RotationSample>();for(RotationSample s:samples)if(window.contains(s.getTimestampMillis()))out.add(s);return Collections.unmodifiableList(out);}
}