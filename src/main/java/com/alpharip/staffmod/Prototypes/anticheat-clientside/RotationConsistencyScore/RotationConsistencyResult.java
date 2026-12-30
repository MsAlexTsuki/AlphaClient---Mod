package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationConsistencyResult {
 private final RotationConsistencyValidation validation;private final List<RotationConsistencySample> samples;private final RotationConsistencyStatistics statistics;private final List<RotationConsistencyChange> changes;
 public RotationConsistencyResult(RotationConsistencyValidation v,List<RotationConsistencySample>s,RotationConsistencyStatistics st,List<RotationConsistencyChange> c){validation=v;samples=Collections.unmodifiableList(new ArrayList<RotationConsistencySample>(s));statistics=st;changes=Collections.unmodifiableList(new ArrayList<RotationConsistencyChange>(c));}
 public RotationConsistencyValidation getValidation(){return validation;}public List<RotationConsistencySample> getSamples(){return samples;}public RotationConsistencyStatistics getStatistics(){return statistics;}public List<RotationConsistencyChange> getChanges(){return changes;}
}