package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable analysis output; descriptive differences are not cheat findings. */
public final class StrafePatternResult {
 private final StrafePatternValidation validation;private final List<StrafePatternSample> samples;private final List<StrafePatternDelta> deltas;private final StrafePatternStatistics statistics;
 public StrafePatternResult(StrafePatternValidation validation,List<StrafePatternSample> samples,List<StrafePatternDelta> deltas,StrafePatternStatistics statistics){this.validation=validation;this.samples=Collections.unmodifiableList(new ArrayList<StrafePatternSample>(samples));this.deltas=Collections.unmodifiableList(new ArrayList<StrafePatternDelta>(deltas));this.statistics=statistics;}
 public StrafePatternValidation getValidation(){return validation;}public List<StrafePatternSample> getSamples(){return samples;}public List<StrafePatternDelta> getDeltas(){return deltas;}public StrafePatternStatistics getStatistics(){return statistics;}
}