package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable result for one filtered aim-change analysis. */
public final class AimChangeAnalysisResult {
 private final List<AimChangeSample> samples; private final List<AimChangeObservation> observations; private final List<AimChangeAnomaly> anomalies;
 private final AimChangeStatistics statistics; private final AimChangeTrend trend;
 public AimChangeAnalysisResult(List<AimChangeSample> samples,List<AimChangeObservation> observations,List<AimChangeAnomaly> anomalies,AimChangeStatistics statistics,AimChangeTrend trend){
  this.samples=copy(samples);this.observations=copy(observations);this.anomalies=copy(anomalies);this.statistics=statistics;this.trend=trend;
 }
 private static <T> List<T> copy(List<T> in){return Collections.unmodifiableList(new ArrayList<T>(in));}
 public List<AimChangeSample> getSamples(){return samples;} public List<AimChangeObservation> getObservations(){return observations;} public List<AimChangeAnomaly> getAnomalies(){return anomalies;}
 public AimChangeStatistics getStatistics(){return statistics;} public AimChangeTrend getTrend(){return trend;}
}