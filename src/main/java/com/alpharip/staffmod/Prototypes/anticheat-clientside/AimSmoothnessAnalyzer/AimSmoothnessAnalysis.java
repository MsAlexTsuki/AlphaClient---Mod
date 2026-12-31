package com.alpharip.staffmod.aimsmoothnessanalyzer; import java.util.*;
public final class AimSmoothnessAnalysis {private final List<AimSmoothnessSample> samples;private final AimSmoothnessAssessment assessment;
 public AimSmoothnessAnalysis(List<AimSmoothnessSample> s,AimSmoothnessAssessment a){samples=Collections.unmodifiableList(new ArrayList<AimSmoothnessSample>(s));assessment=a;}
 public List<AimSmoothnessSample> getSamples(){return samples;}public AimSmoothnessAssessment getAssessment(){return assessment;}}