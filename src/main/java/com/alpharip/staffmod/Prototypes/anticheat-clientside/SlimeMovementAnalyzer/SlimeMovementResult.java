package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable analysis result. */
public final class SlimeMovementResult {
 private final SlimeMovementValidation validation;private final List<SlimeMovementSample> samples;private final List<SlimeMovementDelta>deltas;private final SlimeMovementStatistics statistics;
 public SlimeMovementResult(SlimeMovementValidation v,List<SlimeMovementSample>s,List<SlimeMovementDelta>d){validation=v;samples=Collections.unmodifiableList(new ArrayList<SlimeMovementSample>(s));deltas=Collections.unmodifiableList(new ArrayList<SlimeMovementDelta>(d));statistics=new SlimeMovementStatistics(samples);}
 public SlimeMovementValidation getValidation(){return validation;}public List<SlimeMovementSample> getSamples(){return samples;}public List<SlimeMovementDelta> getDeltas(){return deltas;}public SlimeMovementStatistics getStatistics(){return statistics;}
}