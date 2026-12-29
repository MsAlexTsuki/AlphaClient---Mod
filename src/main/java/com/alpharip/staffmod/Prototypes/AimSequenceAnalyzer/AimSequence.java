package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable ordered sequence view. */
public final class AimSequence {
 private final List<AimSequencePoint> points;
 public AimSequence(List<AimSequencePoint> points){if(points==null)throw new IllegalArgumentException("Points required");this.points=Collections.unmodifiableList(new ArrayList<AimSequencePoint>(points));}
 public List<AimSequencePoint> getPoints(){return points;} public int size(){return points.size();} public boolean isEmpty(){return points.isEmpty();}
}