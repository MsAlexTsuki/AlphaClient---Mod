package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Half-open sample-index window and selector. */
public final class RotationPacketWindow {
 private final int start,end;public RotationPacketWindow(int startInclusive,int endExclusive){if(startInclusive<0||endExclusive<startInclusive)throw new IllegalArgumentException("Invalid window");start=startInclusive;end=endExclusive;}
 public int getStartInclusive(){return start;}public int getEndExclusive(){return end;}
 public List<RotationPacketAnalysis.Observation> select(List<RotationPacketAnalysis.Observation> values){List<RotationPacketAnalysis.Observation> out=new ArrayList<RotationPacketAnalysis.Observation>();for(RotationPacketAnalysis.Observation x:values)if(x.index>=start&&x.index<end)out.add(x);return Collections.unmodifiableList(out);}
}