package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class MovementSnapshot {
 private final List<MovementAnalyzer.Sample> samples;
 public MovementSnapshot(List<MovementAnalyzer.Sample> samples){this.samples=Collections.unmodifiableList(new ArrayList<MovementAnalyzer.Sample>(samples==null?Collections.<MovementAnalyzer.Sample>emptyList():samples));}
 public List<MovementAnalyzer.Sample> getSamples(){return samples;}public int size(){return samples.size();}public boolean isEmpty(){return samples.isEmpty();}
}