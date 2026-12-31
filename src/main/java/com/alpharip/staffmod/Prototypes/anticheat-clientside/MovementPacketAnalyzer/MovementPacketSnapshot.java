package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable, insertion-ordered copy of supplied position samples. */
public final class MovementPacketSnapshot {
 private final List<MovementPacketAnalyzer.PositionSample> samples;
 public MovementPacketSnapshot(List<MovementPacketAnalyzer.PositionSample> values) {
  this.samples=Collections.unmodifiableList(new ArrayList<MovementPacketAnalyzer.PositionSample>(values==null?Collections.<MovementPacketAnalyzer.PositionSample>emptyList():values));
 }
 public List<MovementPacketAnalyzer.PositionSample> getSamples(){return samples;}
 public int size(){return samples.size();}
 public boolean isEmpty(){return samples.isEmpty();}
}