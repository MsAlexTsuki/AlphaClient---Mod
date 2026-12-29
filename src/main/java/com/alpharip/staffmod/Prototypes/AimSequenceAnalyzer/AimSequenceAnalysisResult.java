package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable analysis output. */
public final class AimSequenceAnalysisResult {
 private final List<AimSequencePoint> points;private final List<AimSequenceDelta> deltas;private final AimSequenceStatistics statistics;private final AimSequenceTrend trend;
 public AimSequenceAnalysisResult(List<AimSequencePoint> points,List<AimSequenceDelta> deltas,AimSequenceStatistics statistics,AimSequenceTrend trend){this.points=Collections.unmodifiableList(new ArrayList<AimSequencePoint>(points));this.deltas=Collections.unmodifiableList(new ArrayList<AimSequenceDelta>(deltas));this.statistics=statistics;this.trend=trend;}
 public List<AimSequencePoint> getPoints(){return points;}public List<AimSequenceDelta> getDeltas(){return deltas;}public AimSequenceStatistics getStatistics(){return statistics;}public AimSequenceTrend getTrend(){return trend;}
}