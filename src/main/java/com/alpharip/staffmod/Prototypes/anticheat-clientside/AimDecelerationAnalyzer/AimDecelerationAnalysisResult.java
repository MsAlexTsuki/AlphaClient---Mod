package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable result containing source samples, pairwise observations, anomalies, and statistics. */
public final class AimDecelerationAnalysisResult {
 private final List<AimVelocitySample> samples;private final List<AimDecelerationObservation> observations;private final List<AimDecelerationAnomaly> anomalies;
 private final AimDecelerationStatistics statistics;private final AimDecelerationTrend trend;
 public AimDecelerationAnalysisResult(List<AimVelocitySample> samples,List<AimDecelerationObservation> observations,List<AimDecelerationAnomaly> anomalies,AimDecelerationStatistics statistics,AimDecelerationTrend trend){
  this.samples=copy(samples);this.observations=copy(observations);this.anomalies=copy(anomalies);this.statistics=statistics;this.trend=trend;}
 private static <T> List<T> copy(List<T> l){return Collections.unmodifiableList(new ArrayList<T>(l));}
 public List<AimVelocitySample> getSamples(){return samples;}public List<AimDecelerationObservation> getObservations(){return observations;}public List<AimDecelerationAnomaly> getAnomalies(){return anomalies;}
 public AimDecelerationStatistics getStatistics(){return statistics;}public AimDecelerationTrend getTrend(){return trend;}
}