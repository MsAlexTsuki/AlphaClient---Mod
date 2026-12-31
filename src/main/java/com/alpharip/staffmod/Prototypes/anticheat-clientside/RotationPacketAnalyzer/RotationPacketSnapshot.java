package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy in original insertion order. */
public final class RotationPacketSnapshot {
 private final List<RotationPacketAnalyzer.RotationSample> samples;
 public RotationPacketSnapshot(List<RotationPacketAnalyzer.RotationSample> values){List<RotationPacketAnalyzer.RotationSample> c=new ArrayList<RotationPacketAnalyzer.RotationSample>();if(values!=null)c.addAll(values);samples=Collections.unmodifiableList(c);}
 public List<RotationPacketAnalyzer.RotationSample> getSamples(){return samples;} public int size(){return samples.size();}
}