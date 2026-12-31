package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Original caller-fed rotation sample collector, expanded with analysis entry points. */
public class RotationPacketAnalyzer {
 public static final class RotationSample { public final long timestampMillis; public final float yaw,pitch; public RotationSample(long t,float y,float p){timestampMillis=t;yaw=y;pitch=p;} }
 private final List<RotationSample> samples=new ArrayList<RotationSample>();
 public void recordRotation(long timestampMillis,float yaw,float pitch){samples.add(new RotationSample(timestampMillis,yaw,pitch));}
 public List<RotationSample> getSamples(){return Collections.unmodifiableList(new ArrayList<RotationSample>(samples));}
 public void clear(){samples.clear();}
 public RotationPacketSnapshot createSnapshot(){return new RotationPacketSnapshot(getSamples());}
 public RotationPacketAnalysis analyze(RotationPacketSettings settings){return new RotationPacketAnalysisService().analyze(createSnapshot(),settings);}
}