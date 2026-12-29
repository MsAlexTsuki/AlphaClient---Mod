package com.alpharip.staffmod.aimsmoothnessanalyzer; public final class AimSmoothnessAssessment {
 private final AimSmoothnessClassification classification;private final AimSmoothnessMetrics metrics;
 public AimSmoothnessAssessment(AimSmoothnessClassification c,AimSmoothnessMetrics m){classification=c;metrics=m;}
 public AimSmoothnessClassification getClassification(){return classification;}public AimSmoothnessMetrics getMetrics(){return metrics;}}