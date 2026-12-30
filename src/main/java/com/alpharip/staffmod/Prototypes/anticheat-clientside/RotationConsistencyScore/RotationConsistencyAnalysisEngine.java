package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.List;
public final class RotationConsistencyAnalysisEngine {
 public RotationConsistencyResult analyze(RotationConsistencySnapshot snapshot,RotationConsistencyValidation validation){
  List<RotationConsistencySample> samples=new ArrayList<RotationConsistencySample>();
  if(validation.isValid())for(int i=0;i<snapshot.size();i++)samples.add(new RotationConsistencySample(i,snapshot.getValues().get(i)));
  RotationConsistencyStatistics stats=new RotationConsistencyStatisticsCalculator().calculate(samples);
  List<RotationConsistencyChange> changes=new RotationConsistencySequenceAnalyzer().analyze(samples);
  return new RotationConsistencyResult(validation,samples,stats,changes);
 }
}