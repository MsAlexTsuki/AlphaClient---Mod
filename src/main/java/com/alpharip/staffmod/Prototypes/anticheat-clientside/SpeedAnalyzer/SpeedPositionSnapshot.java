package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy preserving caller-provided sample order. */
public final class SpeedPositionSnapshot {
 private final List<SpeedPositionSample> samples;
 public SpeedPositionSnapshot(List<SpeedPositionSample> values){List<SpeedPositionSample> c=new ArrayList<SpeedPositionSample>();if(values!=null)c.addAll(values);samples=Collections.unmodifiableList(c);}
 public List<SpeedPositionSample> getSamples(){return samples;}public int size(){return samples.size();}
}